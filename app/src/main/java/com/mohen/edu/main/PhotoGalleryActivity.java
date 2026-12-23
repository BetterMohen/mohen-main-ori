package com.mohen.edu.main;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import com.mohen.edu.main.core.Configure;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class PhotoGalleryActivity extends BaseActivity {
    private static final int REQUEST_STORAGE = 1001;
    private static final int THUMB_CACHE_MAX = 400;
    private View actionBar;
    private Button btnCancel;
    private Button btnConfirm;
    private String currentDate;
    private DetailAdapter detailAdapter;
    private GroupAdapter groupAdapter;
    private GridView gvDetail;
    private ListView lvGroups;
    private int perRowCount;
    private int thumbSizePx;
    private TextView tvBack;
    private TextView tvEmpty;
    private TextView tvTitle;
    private final LinkedHashMap<String, ArrayList<PhotoItem>> grouped = new LinkedHashMap<>();
    private final ArrayList<String> dateList = new ArrayList<>();
    private final HashMap<Long, Bitmap> thumbCache = new HashMap<>();
    private int selectedPosition = -1;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    private static class PhotoItem {
        long dateAdded;
        long id;
        String path;

        PhotoItem(long j, long j2, String str) {
            this.id = j;
            this.dateAdded = j2;
            this.path = str;
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRequestedOrientation(0);
        getWindow().setFlags(1024, 1024);
        setContentView(R.layout.activity_photo_gallery);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.thumbSizePx = dp(120);
        this.perRowCount = Math.max(3, (displayMetrics.widthPixels - (dp(24) * 2)) / (this.thumbSizePx + dp(6)));
        initViews();
        if (hasReadPermission()) {
            loadPhotos();
        } else {
            requestReadPermission();
        }
    }

    private void initViews() {
        this.lvGroups = (ListView) findViewById(R.id.lvGroupsGallery);
        this.gvDetail = (GridView) findViewById(R.id.gvDetailGallery);
        this.tvBack = (TextView) findViewById(R.id.tvBackGallery);
        this.tvTitle = (TextView) findViewById(R.id.tvTitleGallery);
        this.tvEmpty = (TextView) findViewById(R.id.tvEmptyGallery);
        this.actionBar = findViewById(R.id.actionBarGallery);
        this.btnConfirm = (Button) findViewById(R.id.btnConfirmGallery);
        this.btnCancel = (Button) findViewById(R.id.btnCancelGallery);
        this.gvDetail.setNumColumns(this.perRowCount);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-11751600);
        gradientDrawable.setCornerRadius(dp(18));
        this.btnConfirm.setBackground(gradientDrawable);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-6381922);
        gradientDrawable2.setCornerRadius(dp(18));
        this.btnCancel.setBackground(gradientDrawable2);
        this.tvBack.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.PhotoGalleryActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (PhotoGalleryActivity.this.gvDetail.getVisibility() == 0) {
                    PhotoGalleryActivity.this.showGroups();
                } else {
                    PhotoGalleryActivity.this.finish();
                }
            }
        });
        this.lvGroups.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.mohen.edu.main.PhotoGalleryActivity.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                PhotoGalleryActivity photoGalleryActivity = PhotoGalleryActivity.this;
                photoGalleryActivity.showDetail((String) photoGalleryActivity.dateList.get(i));
            }
        });
        this.gvDetail.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.mohen.edu.main.PhotoGalleryActivity.3
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                if (PhotoGalleryActivity.this.selectedPosition == i) {
                    PhotoGalleryActivity.this.selectedPosition = -1;
                } else {
                    PhotoGalleryActivity.this.selectedPosition = i;
                }
                if (PhotoGalleryActivity.this.detailAdapter != null) {
                    PhotoGalleryActivity.this.detailAdapter.notifyDataSetChanged();
                }
                PhotoGalleryActivity.this.actionBar.setVisibility(PhotoGalleryActivity.this.selectedPosition >= 0 ? 0 : 8);
            }
        });
        this.btnConfirm.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.PhotoGalleryActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PhotoGalleryActivity.this.onConfirmSelected();
            }
        });
        this.btnCancel.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.PhotoGalleryActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PhotoGalleryActivity.this.selectedPosition = -1;
                if (PhotoGalleryActivity.this.detailAdapter != null) {
                    PhotoGalleryActivity.this.detailAdapter.notifyDataSetChanged();
                }
                PhotoGalleryActivity.this.actionBar.setVisibility(8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onConfirmSelected() {
        String str;
        if (this.selectedPosition < 0 || (str = this.currentDate) == null) {
            return;
        }
        PhotoItem photoItem = this.grouped.get(str).get(this.selectedPosition);
        Log.d("johnson", "confirm selected: " + photoItem.path);
        Intent intent = new Intent();
        intent.putExtra("path", photoItem.path);
        setResult(-1, intent);
        finish();
    }

    private boolean hasReadPermission() {
        return Build.VERSION.SDK_INT < 23 || checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0;
    }

    private void requestReadPermission() {
        if (Build.VERSION.SDK_INT >= 23) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 1001);
        } else {
            loadPhotos();
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 1001) {
            if (iArr != null && iArr.length > 0 && iArr[0] == 0) {
                loadPhotos();
            } else {
                Toast.makeText(this, "未授予存储权限，可能无法显示图片", 0).show();
                loadPhotos();
            }
        }
    }

    private void loadPhotos() {
        this.executor.execute(new Runnable() { // from class: com.mohen.edu.main.PhotoGalleryActivity.6
            @Override // java.lang.Runnable
            public void run() {
                PhotoGalleryActivity.this.grouped.clear();
                try {
                    File file = new File(Configure.PHOTO_GALLERY_METE);
                    File[] fileArrListFiles = file.exists() ? file.listFiles() : null;
                    if (fileArrListFiles != null) {
                        Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.mohen.edu.main.PhotoGalleryActivity.6.1
                            @Override // java.util.Comparator
                            public int compare(File file2, File file3) {
                                return Long.compare(file3.lastModified(), file2.lastModified());
                            }
                        });
                        for (File file2 : fileArrListFiles) {
                            if (file2.isFile()) {
                                long jLastModified = file2.lastModified();
                                String absolutePath = file2.getAbsolutePath();
                                PhotoItem photoItem = new PhotoItem(absolutePath.hashCode(), jLastModified / 1000, absolutePath);
                                String date = PhotoGalleryActivity.this.formatDate(photoItem.dateAdded);
                                ArrayList arrayList = (ArrayList) PhotoGalleryActivity.this.grouped.get(date);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    PhotoGalleryActivity.this.grouped.put(date, arrayList);
                                }
                                arrayList.add(photoItem);
                            }
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                PhotoGalleryActivity.this.mainHandler.post(new Runnable() { // from class: com.mohen.edu.main.PhotoGalleryActivity.6.2
                    @Override // java.lang.Runnable
                    public void run() {
                        PhotoGalleryActivity.this.onPhotosLoaded();
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPhotosLoaded() {
        this.dateList.clear();
        this.dateList.addAll(this.grouped.keySet());
        if (this.dateList.isEmpty()) {
            this.tvEmpty.setVisibility(0);
            return;
        }
        this.tvEmpty.setVisibility(8);
        GroupAdapter groupAdapter = new GroupAdapter();
        this.groupAdapter = groupAdapter;
        this.lvGroups.setAdapter((ListAdapter) groupAdapter);
        showGroups();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String formatDate(long j) {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(j * 1000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showGroups() {
        this.currentDate = null;
        this.actionBar.setVisibility(8);
        this.tvTitle.setText("相册");
        this.lvGroups.setVisibility(0);
        this.gvDetail.setVisibility(8);
        GroupAdapter groupAdapter = this.groupAdapter;
        if (groupAdapter != null) {
            groupAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDetail(String str) {
        this.currentDate = str;
        this.selectedPosition = -1;
        this.actionBar.setVisibility(8);
        this.tvTitle.setText(str + "  请选择图片");
        this.lvGroups.setVisibility(8);
        this.gvDetail.setVisibility(0);
        DetailAdapter detailAdapter = new DetailAdapter(this.grouped.get(str));
        this.detailAdapter = detailAdapter;
        this.gvDetail.setAdapter((ListAdapter) detailAdapter);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        GridView gridView = this.gvDetail;
        if (gridView != null && gridView.getVisibility() == 0) {
            showGroups();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadThumbInto(final ImageView imageView, final PhotoItem photoItem, final Object obj) {
        Bitmap bitmap = this.thumbCache.get(Long.valueOf(photoItem.id));
        if (bitmap != null && !bitmap.isRecycled()) {
            imageView.setImageBitmap(bitmap);
        } else {
            imageView.setImageBitmap(null);
            this.executor.execute(new Runnable() { // from class: com.mohen.edu.main.PhotoGalleryActivity.7
                @Override // java.lang.Runnable
                public void run() {
                    final Bitmap bitmapDecodeScaled = PhotoGalleryActivity.this.decodeScaled(photoItem.path, PhotoGalleryActivity.this.thumbSizePx);
                    if (bitmapDecodeScaled == null) {
                        return;
                    }
                    if (PhotoGalleryActivity.this.thumbCache.size() > 400) {
                        PhotoGalleryActivity.this.thumbCache.clear();
                    }
                    PhotoGalleryActivity.this.thumbCache.put(Long.valueOf(photoItem.id), bitmapDecodeScaled);
                    PhotoGalleryActivity.this.mainHandler.post(new Runnable() { // from class: com.mohen.edu.main.PhotoGalleryActivity.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Object tag = imageView.getTag();
                            if (obj == null || !obj.equals(tag)) {
                                return;
                            }
                            imageView.setImageBitmap(bitmapDecodeScaled);
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap decodeScaled(String str, int i) {
        if (str != null && str.length() != 0) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            int i2 = 1;
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            if (options.outWidth > 0 && options.outHeight > 0) {
                while (Math.max(options.outWidth, options.outHeight) / i2 > i * 2) {
                    i2 *= 2;
                }
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = i2;
                return BitmapFactory.decodeFile(str, options2);
            }
        }
        return null;
    }

    private class GroupAdapter extends BaseAdapter {
        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        private GroupAdapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return PhotoGalleryActivity.this.dateList.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return PhotoGalleryActivity.this.dateList.get(i);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            String str = (String) PhotoGalleryActivity.this.dateList.get(i);
            ArrayList arrayList = (ArrayList) PhotoGalleryActivity.this.grouped.get(str);
            if (arrayList == null || arrayList.isEmpty()) {
                return new View(PhotoGalleryActivity.this);
            }
            LinearLayout linearLayout = new LinearLayout(PhotoGalleryActivity.this);
            linearLayout.setOrientation(1);
            int iDp = PhotoGalleryActivity.this.dp(12);
            linearLayout.setPadding(iDp, PhotoGalleryActivity.this.dp(10), iDp, PhotoGalleryActivity.this.dp(10));
            LinearLayout linearLayout2 = new LinearLayout(PhotoGalleryActivity.this);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            TextView textView = new TextView(PhotoGalleryActivity.this);
            textView.setText(str);
            textView.setTextColor(-1);
            textView.setTextSize(2, 16.0f);
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            linearLayout2.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
            TextView textView2 = new TextView(PhotoGalleryActivity.this);
            textView2.setText("共 " + arrayList.size() + " 张 ›");
            textView2.setTextColor(-7824982);
            textView2.setTextSize(2, 13.0f);
            linearLayout2.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
            linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
            LinearLayout linearLayout3 = new LinearLayout(PhotoGalleryActivity.this);
            linearLayout3.setOrientation(0);
            int iMin = Math.min(PhotoGalleryActivity.this.perRowCount, arrayList.size());
            for (int i2 = 0; i2 < iMin; i2++) {
                PhotoItem photoItem = (PhotoItem) arrayList.get(i2);
                ImageView imageView = new ImageView(PhotoGalleryActivity.this);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(PhotoGalleryActivity.this.thumbSizePx, PhotoGalleryActivity.this.thumbSizePx);
                layoutParams.rightMargin = PhotoGalleryActivity.this.dp(6);
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                imageView.setBackgroundColor(-13418406);
                imageView.setTag(photoItem);
                linearLayout3.addView(imageView, layoutParams);
                PhotoGalleryActivity.this.loadThumbInto(imageView, photoItem, photoItem);
            }
            if (arrayList.size() > PhotoGalleryActivity.this.perRowCount) {
                TextView textView3 = new TextView(PhotoGalleryActivity.this);
                textView3.setText(LatexConstant.PLUS + (arrayList.size() - PhotoGalleryActivity.this.perRowCount));
                textView3.setTextColor(-7824982);
                textView3.setTextSize(2, 14.0f);
                textView3.setGravity(17);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, PhotoGalleryActivity.this.thumbSizePx);
                layoutParams2.leftMargin = PhotoGalleryActivity.this.dp(4);
                linearLayout3.addView(textView3, layoutParams2);
            }
            linearLayout.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
            return linearLayout;
        }
    }

    private class DetailAdapter extends BaseAdapter {
        private final ArrayList<PhotoItem> data;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        DetailAdapter(ArrayList<PhotoItem> arrayList) {
            this.data = arrayList;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            ArrayList<PhotoItem> arrayList = this.data;
            if (arrayList == null) {
                return 0;
            }
            return arrayList.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            ArrayList<PhotoItem> arrayList = this.data;
            if (arrayList == null) {
                return null;
            }
            return arrayList.get(i);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            ImageView imageView;
            if (view instanceof ImageView) {
                imageView = (ImageView) view;
            } else {
                imageView = new ImageView(PhotoGalleryActivity.this);
                imageView.setLayoutParams(new AbsListView.LayoutParams(-1, PhotoGalleryActivity.this.thumbSizePx));
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                imageView.setBackgroundColor(-13418406);
            }
            PhotoItem photoItem = this.data.get(i);
            imageView.setTag(photoItem);
            PhotoGalleryActivity.this.loadThumbInto(imageView, photoItem, photoItem);
            if (i == PhotoGalleryActivity.this.selectedPosition) {
                imageView.setColorFilter(-1728004097, PorterDuff.Mode.SRC_OVER);
            } else {
                imageView.clearColorFilter();
            }
            return imageView;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int dp(int i) {
        return (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.executor.shutdownNow();
        this.mainHandler.removeCallbacksAndMessages(null);
        this.thumbCache.clear();
    }
}
