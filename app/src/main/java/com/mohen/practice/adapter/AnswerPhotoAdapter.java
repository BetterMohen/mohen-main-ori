package com.mohen.practice.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.mohen.practice.R;
import com.mohen.practice.activity.PracticeMainActivity;
import com.mohen.practice.entity.AnswerPhoto;
import com.mohen.practice.entity.PrintTiRectUnit;
import com.mohen.practice.utils.BitmapUtil;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.assist.ImageScaleType;
import com.nostra13.universalimageloader.core.display.RoundedBitmapDisplayer;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AnswerPhotoAdapter extends BaseAdapter {
    private boolean isCombine;
    private Context mContext;
    private DeleteCallBack mDeleteCallback;
    private LayoutInflater mInflater;
    private PracticeMainActivity mInstance;
    private DisplayImageOptions mOptions;
    private PrintTiRectUnit mRectUnit;
    private List<AnswerPhoto> photos;
    private String practiceInfo;
    private boolean showDelete = false;
    private boolean showRePhoto;
    private String uid;

    public interface DeleteCallBack {
        void deletePhoto();
    }

    @Override // android.widget.Adapter
    public long getItemId(int arg0) {
        return arg0;
    }

    public AnswerPhotoAdapter(Context mContext, List<AnswerPhoto> photos, String uid, PrintTiRectUnit mRectUnit, String practiceInfo, PracticeMainActivity mInstance, boolean isCombine, DeleteCallBack mCallback, boolean showRePhoto) {
        this.mContext = mContext;
        this.photos = photos;
        this.uid = uid;
        this.mRectUnit = mRectUnit;
        this.practiceInfo = practiceInfo;
        this.mInstance = mInstance;
        this.isCombine = isCombine;
        this.mDeleteCallback = mCallback;
        this.showRePhoto = showRePhoto;
        initDisplayOptions();
    }

    public void updateAnswerPhoto(List<AnswerPhoto> photos) {
        this.photos = photos;
        notifyDataSetChanged();
    }

    public void setShowDelete(boolean show) {
        this.showDelete = show;
        notifyDataSetChanged();
    }

    public void setRePhotoValue(boolean show) {
        this.showRePhoto = show;
        notifyDataSetChanged();
    }

    public boolean getShowDelete() {
        return this.showDelete;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshGridView() {
        notifyDataSetChanged();
    }

    private void initDisplayOptions() {
        this.mOptions = new DisplayImageOptions.Builder().showImageOnLoading(R.drawable.photo_submit_default).showImageForEmptyUri(R.drawable.photo_submit_default).showImageOnFail(R.drawable.photo_submit_default).imageScaleType(ImageScaleType.EXACTLY).displayer(new RoundedBitmapDisplayer(2)).cacheInMemory(false).build();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.photos.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int arg0) {
        return this.photos.get(arg0);
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup arg2) {
        ViewHolder viewHolder;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        this.mInflater = layoutInflaterFrom;
        if (convertView == null) {
            convertView = layoutInflaterFrom.inflate(R.layout.answer_photo_item, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.ivImage = (ImageView) convertView.findViewById(R.id.ivImage);
            viewHolder.ivDelete = (ImageView) convertView.findViewById(R.id.ivDelete);
            viewHolder.ivRePhoto = (ImageView) convertView.findViewById(R.id.ivRePhoto);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }
        viewHolder.ivDelete.setImageResource(R.drawable.photo_delete_answer);
        viewHolder.ivRePhoto.setImageResource(R.drawable.photo_re_capture);
        BitmapUtil.rebackImageLayer(viewHolder.ivImage);
        if (this.showDelete) {
            viewHolder.ivDelete.setVisibility(0);
        } else {
            viewHolder.ivDelete.setVisibility(8);
        }
        if (!this.showRePhoto) {
            viewHolder.ivRePhoto.setVisibility(8);
        } else {
            viewHolder.ivRePhoto.setVisibility(0);
        }
        ImageLoader.getInstance().displayImage("file://" + this.photos.get(position).getPath(), viewHolder.ivImage, this.mOptions);
        viewHolder.ivRePhoto.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.practice.adapter.AnswerPhotoAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                AnswerPhotoAdapter.this.setShowDelete(false);
                if (AnswerPhotoAdapter.this.mInstance == null || AnswerPhotoAdapter.this.mRectUnit == null) {
                    return;
                }
                AnswerPhotoAdapter.this.mInstance.callTakePicture(AnswerPhotoAdapter.this.mRectUnit, true, ((AnswerPhoto) AnswerPhotoAdapter.this.photos.get(position)).getPath());
            }
        });
        viewHolder.ivDelete.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.practice.adapter.AnswerPhotoAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                File file = new File(((AnswerPhoto) AnswerPhotoAdapter.this.photos.get(position)).getPath());
                if (file.exists()) {
                    file.delete();
                }
                AnswerPhotoAdapter.this.refreshGridView();
                if (AnswerPhotoAdapter.this.mDeleteCallback != null) {
                    AnswerPhotoAdapter.this.mDeleteCallback.deletePhoto();
                }
            }
        });
        return convertView;
    }

    class ViewHolder {
        private ImageView ivDelete;
        private ImageView ivImage;
        private ImageView ivRePhoto;

        ViewHolder() {
        }
    }
}
