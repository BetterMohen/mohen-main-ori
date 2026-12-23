package com.mohen.edu.main;

import android.app.Dialog;
import android.app.csdk.CSDKManager;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.login.AppHelper;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.LoginUtils;
import com.mohen.edu.main.util.ScreenCaptureUtils;
import com.mohen.edu.main.util.SystemUtil;
import com.mohen.edu.main.util.ToolsUtil;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class MoreUserLauncherActivity extends BaseActivity {
    private CSDKManager csdkManager;
    private ImageView ivTab1;
    private ImageView ivTab2;
    private ImageView ivTab3;
    private AppHelper mAppHelper;
    private DbManager mManager;
    private LinearLayout tab1;
    private LinearLayout tab2;
    private LinearLayout tab3;
    private TextView tvClass;
    private TextView tvGrade;
    private TextView tvName;
    private TextView tvNum;
    private TextView tvSchool;
    private TextView tvStudentInfo;
    private TextView tvTab1;
    private TextView tvTab2;
    private TextView tvTab3;
    private ViewPager viewPager;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFlags(1024, 1024);
        if (DevicesModel.getDeviceStyle() != 42) {
            setTheme(R.style.transparentTheme);
        }
        if ((getIntent().getFlags() & 4194304) != 0) {
            finish();
            return;
        }
        requestWindowFeature(1);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        Log.d("johnson", "devices width is " + displayMetrics.widthPixels + ",height is " + displayMetrics.heightPixels);
        FileUtil.saveByteToFile(("devices width is " + displayMetrics.widthPixels + ",height is " + displayMetrics.heightPixels).getBytes(), "/sdcard/mohen/size.txt");
        MoHenApplication.moHenSelf.setWidth(displayMetrics.widthPixels);
        MoHenApplication.moHenSelf.setHeight(displayMetrics.heightPixels);
        Configure.setNewEnterLauncher(true);
        DevicesModel.initSetHome(this);
        Configure.setHasInitWhiteData(false);
        this.mManager = DbManager.getInstance(this);
        if (DevicesModel.getDeviceStyle() == 42) {
            this.csdkManager = new CSDKManager(this);
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.mohen.edu.control", "com.mohen.edu.control.broadcast.SystemReceiver"));
        intent.setAction(Configure.BroadcastKey.MOHEN_START_LAUNCHER);
        sendBroadcast(intent);
        Log.d("johnson", "~~~~~~~isOpenWifi is " + ToolsUtil.networkIsAvaliable(this));
        int intExtra = getIntent().getIntExtra(LoginActivity.LAUNCHER_TYPE, 0);
        if (intExtra != 0) {
            if (intExtra == 1) {
                LoginUtils.setLoginMode(1);
                start(bundle);
                return;
            }
            return;
        }
        if (this.mManager.isExistLoginUserInfo(this)) {
            LoginUtils.setLoginMode(1);
            start(bundle);
        } else {
            executeLogin();
        }
    }

    private void start(Bundle bundle) {
        MoHenApplication.moHenSelf.setFunctionWifiManager(true);
        FileUtil.removeLog();
        if (!DevicesModel.isControlSystem()) {
            try {
                getContentResolver().delete(MyInforActivity.URI_WHITE, "start_time!=0", null);
            } catch (Exception e) {
                e.printStackTrace();
            }
            sendBroadcast(new Intent("com.mohen.edu.store.AutoBroadcast"));
        }
        ScreenCaptureUtils.getInstance(this.mContext);
        createPathIfNeccessary();
        if (getMyInfo() == null) {
            MoHenApplication.moHenSelf.executeLogout();
            return;
        }
        setContentView(R.layout.activity_more_user_launcher);
        initViews();
        setupViewPager();
        setupTabListeners();
        updateTabSelection(0);
        init();
    }

    private void createPathIfNeccessary() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Configure.SHOTSCREEN_PATH);
        arrayList.add(Configure.DOWNLOAD_PATH);
        arrayList.add(Configure.PRACTICE_METE);
        arrayList.add(Configure.CAPTURE_NOTE_METE);
        arrayList.add(Configure.GOOD_NOTE_METE);
        arrayList.add(Configure.LESSON_NOTE_METE);
        arrayList.add(Configure.PERSON_NOTE_METE);
        arrayList.add(Configure.COMPOSITION_METE);
        arrayList.add(Configure.DIARY_METE);
        arrayList.add(Configure.TEMP_PHOTO_METE);
        arrayList.add(Configure.LOCAL_PHOTO_METE);
        arrayList.add(Configure.SYNC_PHOTO_METE);
        arrayList.add(Configure.PHOTO_GALLERY_METE);
        arrayList.add(Configure.VOTE_FILE_METE);
        arrayList.add(Configure.GUIDANCE_METE);
        arrayList.add(Configure.LOG_METE);
        arrayList.add(Configure.BATCH_METE);
        arrayList.add(Configure.SHARE_PATH);
        arrayList.add(Configure.NET_FILE_PATH);
        arrayList.add(Configure.NET_MESSAGE_PATH);
        for (int i = 0; i < arrayList.size(); i++) {
            File file = new File((String) arrayList.get(i));
            if (!file.exists()) {
                file.mkdirs();
            }
        }
    }

    private void executeLogin() {
        startActivity(new Intent(this, (Class<?>) MoreUserLoginActivity.class));
        finish();
    }

    private void initViews() {
        this.tvStudentInfo = (TextView) findViewById(R.id.tvStudentInfo);
        this.viewPager = (ViewPager) findViewById(R.id.viewPager);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.bottomStage);
        if (frameLayout != null) {
            int i = (int) (((double) getResources().getDisplayMetrics().widthPixels) * 0.4d);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            layoutParams.width = i;
            frameLayout.setLayoutParams(layoutParams);
        }
        this.tab1 = (LinearLayout) findViewById(R.id.tab1);
        this.tab2 = (LinearLayout) findViewById(R.id.tab2);
        this.tab3 = (LinearLayout) findViewById(R.id.tab3);
        this.ivTab1 = (ImageView) findViewById(R.id.ivTab1);
        this.ivTab2 = (ImageView) findViewById(R.id.ivTab2);
        this.ivTab3 = (ImageView) findViewById(R.id.ivTab3);
        this.tvTab1 = (TextView) findViewById(R.id.tvTab1);
        this.tvTab2 = (TextView) findViewById(R.id.tvTab2);
        this.tvTab3 = (TextView) findViewById(R.id.tvTab3);
    }

    private void init() {
        this.mAppHelper = new AppHelper(MoHenApplication.moHenSelf.getFunctionApplication());
        this.tvStudentInfo.setText(getMyInfo().getUserName() + " " + getMyInfo().getUserNumber());
    }

    private void setupViewPager() {
        this.viewPager.setAdapter(new LauncherPagerAdapter());
        this.viewPager.setCurrentItem(0);
        this.viewPager.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: com.mohen.edu.main.MoreUserLauncherActivity.1
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                MoreUserLauncherActivity.this.updateTabSelection(i);
            }
        });
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        SystemUtil.hideAllBar(this);
    }

    private void setupTabListeners() {
        this.tab1.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.MoreUserLauncherActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MoreUserLauncherActivity.this.viewPager.setCurrentItem(0);
            }
        });
        this.tab2.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.MoreUserLauncherActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MoreUserLauncherActivity.this.viewPager.setCurrentItem(1);
            }
        });
        this.tab3.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.MoreUserLauncherActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MoreUserLauncherActivity.this.viewPager.setCurrentItem(2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTabSelection(int i) {
        int resId;
        int resId2;
        int resId3;
        int color = Color.parseColor("#1EC8F5");
        int color2 = Color.parseColor("#8A9BB5");
        ImageView imageView = this.ivTab1;
        if (i == 0) {
            resId = getResId("more_icon_switch_select_one", "mipmap");
        } else {
            resId = getResId("more_icon_switch_normal_one", "mipmap");
        }
        imageView.setImageResource(resId);
        this.tvTab1.setTextColor(i == 0 ? color : color2);
        ImageView imageView2 = this.ivTab2;
        if (i == 1) {
            resId2 = getResId("more_icon_switch_select_two", "mipmap");
        } else {
            resId2 = getResId("more_icon_switch_norma_two", "mipmap");
        }
        imageView2.setImageResource(resId2);
        this.tvTab2.setTextColor(i == 1 ? color : color2);
        ImageView imageView3 = this.ivTab3;
        if (i == 2) {
            resId3 = getResId("more_icon_switch_select_three", "mipmap");
        } else {
            resId3 = getResId("more_icon_switch_normal_three", "mipmap");
        }
        imageView3.setImageResource(resId3);
        TextView textView = this.tvTab3;
        if (i != 2) {
            color = color2;
        }
        textView.setTextColor(color);
    }

    private class LauncherPagerAdapter extends PagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return 3;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        private LauncherPagerAdapter() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            View viewCreatePageOne;
            if (i != 0) {
                viewCreatePageOne = i != 1 ? MoreUserLauncherActivity.this.createPageThree() : MoreUserLauncherActivity.this.createPageTwo();
            } else {
                viewCreatePageOne = MoreUserLauncherActivity.this.createPageOne();
            }
            viewGroup.addView(viewCreatePageOne);
            return viewCreatePageOne;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View createPageOne() {
        String[] strArr;
        String[] strArr2;
        String[] strArr3;
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.page_more_launcher_page1, (ViewGroup) null);
        char c = 1;
        char c2 = 2;
        char c3 = 3;
        int[][] iArr = {new int[]{R.id.item1, R.id.ivItemBg, R.id.ivItemIcon, R.id.tvItemLabel}, new int[]{R.id.item2, R.id.ivItemBg, R.id.ivItemIcon, R.id.tvItemLabel}, new int[]{R.id.item3, R.id.ivItemBg, R.id.ivItemIcon, R.id.tvItemLabel}, new int[]{R.id.item4, R.id.ivItemBg, R.id.ivItemIcon, R.id.tvItemLabel}, new int[]{R.id.item5, R.id.ivItemBg, R.id.ivItemIcon, R.id.tvItemLabel}, new int[]{R.id.item6, R.id.ivItemBg, R.id.ivItemIcon, R.id.tvItemLabel}, new int[]{R.id.item7, R.id.ivItemBg, R.id.ivItemIcon, R.id.tvItemLabel}, new int[]{R.id.item8, R.id.ivItemBg, R.id.ivItemIcon, R.id.tvItemLabel}};
        if (Configure.userYouxuePai) {
            strArr = new String[]{"备考中心", "AI导学", "AI助手", "错题本", "成长学习", "学情诊断", "优学派\n同步学", "优学派\n精准学"};
            strArr2 = new String[]{"more_icon_home", "more_icon_guidence", "more_icon_assistant", "more_icon_wrong", "more_icon_grow", "more_icon_diagnose", "more_icon_sync", "more_icon_accurate"};
            strArr3 = new String[]{"more_icon_bg_one", "more_icon_bg_two", "more_icon_bg_three", "more_icon_bg_four", "more_icon_bg_five", "more_icon_bg_six", "more_icon_bg_seven", "more_icon_bg_eight"};
        } else {
            strArr = new String[]{"备考中心", "AI导学", "AI助手", "错题本", "成长学习", "学情诊断", "泰微课视频", ""};
            strArr2 = new String[]{"more_icon_home", "more_icon_guidence", "more_icon_assistant", "more_icon_wrong", "more_icon_grow", "more_icon_diagnose", "more_icon_tai", ""};
            strArr3 = new String[]{"more_icon_bg_one", "more_icon_bg_two", "more_icon_bg_three", "more_icon_bg_four", "more_icon_bg_five", "more_icon_bg_six", "more_icon_bg_two_six", ""};
        }
        int i = Configure.userYouxuePai ? 8 : 7;
        final int i2 = 0;
        while (i2 < i) {
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(iArr[i2][0]);
            ImageView imageView = (ImageView) linearLayout.findViewById(iArr[i2][c]);
            ImageView imageView2 = (ImageView) linearLayout.findViewById(iArr[i2][c2]);
            TextView textView = (TextView) linearLayout.findViewById(iArr[i2][c3]);
            imageView.setImageResource(getResId(strArr3[i2], "mipmap"));
            imageView2.setImageResource(getResId(strArr2[i2], "mipmap"));
            textView.setText(strArr[i2]);
            adjustLabelForMultiLine(imageView2, textView);
            String str = strArr[i2];
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.MoreUserLauncherActivity.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    MoreUserLauncherActivity.this.onModuleClick(1, i2);
                }
            });
            i2++;
            c = 1;
            c2 = 2;
            c3 = 3;
        }
        if (!Configure.userYouxuePai) {
            LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(iArr[7][0]);
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(iArr[6][0]);
            if (linearLayout3 != null) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout3.getLayoutParams();
                layoutParams.weight = 2.0f;
                linearLayout3.setLayoutParams(layoutParams);
            }
        }
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View createPageTwo() {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.page_more_launcher_page2, (ViewGroup) null);
        int[] iArr = {R.id.item1, R.id.item2, R.id.item3, R.id.item4};
        String[] strArr = {"周测考试", "导学练", "收藏本", "共性错题本"};
        String[] strArr2 = {"more_icon_exam", "more_icon_guid_execise", "more_icon_review", "more_icon_common_wrong"};
        String[] strArr3 = {"more_icon_bg_two_one", "more_icon_bg_two_two", "more_icon_bg_two_three", "more_icon_bg_two_four"};
        for (final int i = 0; i < 4; i++) {
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(iArr[i]);
            ImageView imageView = (ImageView) linearLayout.findViewById(R.id.ivItemBg);
            ImageView imageView2 = (ImageView) linearLayout.findViewById(R.id.ivItemIcon);
            TextView textView = (TextView) linearLayout.findViewById(R.id.tvItemLabel);
            imageView.setImageResource(getResId(strArr3[i], "mipmap"));
            imageView2.setImageResource(getResId(strArr2[i], "mipmap"));
            textView.setText(strArr[i]);
            adjustLabelForMultiLine(imageView2, textView);
            String str = strArr[i];
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.MoreUserLauncherActivity.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    MoreUserLauncherActivity.this.onModuleClick(2, i);
                }
            });
        }
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onModuleClick(int i, int i2) {
        if (i == 1) {
            if (i2 == 6) {
                if (Configure.userYouxuePai) {
                    startActivity(new Intent(this, (Class<?>) MicroVideoSyncActivity.class));
                    return;
                } else {
                    startActivity(new Intent(this, (Class<?>) TaiWeiKeActivity.class));
                    return;
                }
            }
            if (i2 == 7) {
                startActivity(new Intent(this, (Class<?>) MicroVideoAccurateActivity.class));
                return;
            }
            String str = "http://139.199.181.166:9001/?mohenId=" + getMyInfo().getUserId() + MoHenApplication.moHenSelf.getVPNServerDomin() + "&module=" + (i2 + 1);
            Intent intent = new Intent(this, (Class<?>) CommonWebViewActivity.class);
            intent.putExtra("url", str);
            startActivity(intent);
            return;
        }
        if (i == 2) {
            if (i2 == 0) {
                startActivity(new Intent(this, (Class<?>) PaperHomeworkActivity.class));
                return;
            }
            if (i2 == 1) {
                MoHenApplication.moHenSelf.startDefineApplication(Configure.ASSI_SYSTEM[0], Configure.ASSI_SYSTEM[1], false);
                return;
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    return;
                }
                startActivity(new Intent(this, (Class<?>) CommonWrongBookActivity.class));
            } else {
                Log.d("johnson", "appHelper is " + AppHelper.isDefineApplication());
                Intent intent2 = new Intent();
                intent2.putExtra("url", this.mAppHelper.getNetAddress());
                intent2.putExtra("isErrorBook", false);
                intent2.setClass(this, PersonalLearningActivity.class);
                startActivity(intent2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View createPageThree() {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.page_more_launcher_page3, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.btnOpenControl);
        textView.setVisibility(8);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.MoreUserLauncherActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MoreUserLauncherActivity.this.onOpenControlClick();
            }
        });
        ((TextView) viewInflate.findViewById(R.id.btnSwitch)).setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.MoreUserLauncherActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MoreUserLauncherActivity.this.showSwitchAccountConfirmDialog();
            }
        });
        this.tvName = (TextView) viewInflate.findViewById(R.id.tvName);
        this.tvNum = (TextView) viewInflate.findViewById(R.id.tvNum);
        this.tvGrade = (TextView) viewInflate.findViewById(R.id.tvGrade);
        this.tvClass = (TextView) viewInflate.findViewById(R.id.tvClass);
        this.tvSchool = (TextView) viewInflate.findViewById(R.id.tvSchool);
        this.tvName.setText(getMyInfo().getUserName());
        this.tvNum.setText(getMyInfo().getUserNumber());
        this.tvGrade.setText(getMyInfo().getUserGradeName());
        this.tvClass.setText(getMyInfo().getUserClassName());
        this.tvSchool.setText(MoHenApplication.moHenSelf.getVPNServerDomin());
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSwitchAccountConfirmDialog() {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setContentView(R.layout.dialog_confirm_switch_account);
        dialog.setCancelable(true);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        TextView textView = (TextView) dialog.findViewById(R.id.btnPositive);
        TextView textView2 = (TextView) dialog.findViewById(R.id.btnNegative);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.MoreUserLauncherActivity.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
                MoreUserLauncherActivity.this.onSwitchAccountConfirmed();
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.MoreUserLauncherActivity.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    private int dp(int i) {
        return (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onOpenControlClick() {
        if (DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 37 || DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 34 || DevicesModel.getDeviceStyle() == 38 || DevicesModel.getDeviceStyle() == 39 || DevicesModel.getDeviceStyle() == 41 || DevicesModel.getDeviceStyle() == 42 || DevicesModel.getDeviceStyle() == 46 || DevicesModel.getDeviceStyle() == 43 || DevicesModel.getDeviceStyle() == 48 || DevicesModel.getDeviceStyle() == 49) {
            Log.d("johnson", "~~~~will open control apps");
            MoHenApplication.moHenSelf.startDefineApplication(Configure.NEW_CONTROL[0], Configure.NEW_CONTROL[1], false);
        } else {
            MoHenApplication.moHenSelf.startDefineApplication(Configure.NEW_APPS[0], Configure.NEW_APPS[1], false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSwitchAccountConfirmed() {
        MoHenApplication.moHenSelf.executeLogout();
    }

    private int getResId(String str, String str2) {
        return getResources().getIdentifier(str, str2, getPackageName());
    }

    private void adjustLabelForMultiLine(final ImageView imageView, final TextView textView) {
        textView.post(new Runnable() { // from class: com.mohen.edu.main.MoreUserLauncherActivity.11
            @Override // java.lang.Runnable
            public void run() {
                if (textView.getLineCount() > 1) {
                    int height = (imageView.getHeight() / 2) - (textView.getHeight() / 2);
                    if (height < 0) {
                        height = 0;
                    }
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
                    layoutParams.topMargin = height;
                    textView.setLayoutParams(layoutParams);
                }
            }
        });
    }
}
