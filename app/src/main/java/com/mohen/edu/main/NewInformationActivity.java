package com.mohen.edu.main;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TabHost;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.mohen.edu.main.adapter.PracticeAdapter;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.cal.AdapterOfViewPagerCard;
import com.mohen.edu.main.cal.CardGridItem;
import com.mohen.edu.main.cal.OnCellItemClick;
import com.mohen.edu.main.cal.ViewPagerOfCardCalendar;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewCourse;
import com.mohen.edu.main.database.entity.NewInformationData;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.SyncServerTimeUtils;
import com.mohen.edu.main.view.CircleProgress;
import com.mohen.edu.main.view.XListView;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.mozilla.thirdparty.com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;

/* JADX INFO: loaded from: classes.dex */
public class NewInformationActivity extends BaseActivity implements TabHost.OnTabChangeListener, ViewPager.OnPageChangeListener {
    public static final int _CHANGE_FROM_ME = 1;
    public static final int _CHANGE_TO_ME = 2;
    public static final int _NO_CHANGE = 0;
    private CircleProgress circleProgress;
    private List<NewCourse> courseList;
    private String curCourse;
    private IHttpService iHttpService;
    private LayoutInflater inflater;
    private ImageView ivDateIcon;
    private ImageView ivNoPracticeSign;
    private ImageView ivSaveIcon;
    private LinearLayout llDateArea;
    private LinearLayout llFromDateArea;
    private LinearLayout llNewInformationAll;
    private LinearLayout llTopContainer;
    private TextView mButtonDate;
    private TextView mButtonSave;
    private PracticeAdapter mPracticeAdapter;
    private HorizontalScrollView mScrollView;
    private TabHost mTabHost;
    private ViewPager mViewPager;
    private List<ViewPagerBean> pagerViewBeans;
    private PopupWindow popupWindow;
    private RelativeLayout rlNoPracticeArea;
    private RelativeLayout rlPracticeOperationArea;
    private String selectDate;
    private TextView title;
    private TextView tvTimeDesc;
    private TextView tvToDesc;
    private UserInfo userInfo;
    private List<NewInformationData> curMessages = new ArrayList();
    private List<XListView> xlistViewList = new ArrayList();
    private int NEW_TAB_ITEM_WIDTH = 80;
    private final int LIMIT_COUNT = 20;
    private boolean isRefreshing = false;
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.NewInformationActivity.4
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                NewInformationActivity newInformationActivity = NewInformationActivity.this;
                newInformationActivity.unbindService(newInformationActivity.conn);
            }
            NewInformationActivity.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                NewInformationActivity.this.iHttpService.registorCallback(NewInformationActivity.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            NewInformationActivity.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new ICallback.Stub() { // from class: com.mohen.edu.main.NewInformationActivity.5
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i != 21) {
                return;
            }
            MoHenApplication.moHenSelf.showToast(str);
            if (NewInformationActivity.this.curMessages != null) {
                NewInformationActivity.this.curMessages.clear();
            }
            List<NewInformationData> listQueryAllObjectiveInformation = MoHenApplication.moHenSelf.getFunctionRelatedHardware() ? MoHenApplication.getDatabaseManager().queryAllObjectiveInformation(DateUtil.transferDateOfYear(NewInformationActivity.this.selectDate)) : MoHenApplication.getDatabaseManager().queryAllNewInformationDataByDate(DateUtil.transferDateOfYear(NewInformationActivity.this.selectDate), 0);
            for (int i2 = 0; i2 < listQueryAllObjectiveInformation.size(); i2++) {
                if (NewInformationActivity.this.curCourse.equals(NewInformationActivity.this.mContext.getString(R.string.all_course))) {
                    NewInformationActivity.this.curMessages.add(listQueryAllObjectiveInformation.get(i2));
                } else if (NewInformationActivity.this.curCourse.equals(listQueryAllObjectiveInformation.get(i2).getCourse())) {
                    NewInformationActivity.this.curMessages.add(listQueryAllObjectiveInformation.get(i2));
                }
            }
            ((ViewPagerBean) NewInformationActivity.this.pagerViewBeans.get(NewInformationActivity.this.getCoursePosition())).getAdapter().updatePractices(NewInformationActivity.this.curMessages);
            if (NewInformationActivity.this.curMessages.size() == 0) {
                NewInformationActivity.this.rlNoPracticeArea.setVisibility(0);
            } else {
                NewInformationActivity.this.rlNoPracticeArea.setVisibility(8);
            }
            if (NewInformationActivity.this.isRefreshing) {
                XListView xListView = ((ViewPagerBean) NewInformationActivity.this.pagerViewBeans.get(NewInformationActivity.this.mViewPager.getCurrentItem())).getXListView();
                NewInformationActivity newInformationActivity = NewInformationActivity.this;
                newInformationActivity.resetXListViewFooterView(newInformationActivity.curMessages.size(), xListView);
                xListView.setRefreshTime(Configure.getCurDate() + " " + Configure.getCurTime());
                xListView.stopRefresh();
                NewInformationActivity.this.isRefreshing = false;
            }
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i != 21) {
                return;
            }
            MoHenApplication.getDatabaseManager().deleteNewInformationDataByDate(DateUtil.transferDateOfYear(NewInformationActivity.this.selectDate), 0);
            if (NewInformationActivity.this.curMessages != null) {
                NewInformationActivity.this.curMessages.clear();
            }
            try {
                ArrayList<NewInformationData> arrayListOptInformation = NewInformationData.optInformation(new JSONArray(str), 0, NewInformationActivity.this.userInfo.getUserId());
                if (arrayListOptInformation != null && arrayListOptInformation.size() > 0) {
                    MoHenApplication.getDatabaseManager().insertInformationData(arrayListOptInformation);
                } else {
                    NewInformationActivity newInformationActivity = NewInformationActivity.this;
                    newInformationActivity.parentToast(newInformationActivity.getString(R.string.practice_no_new_message));
                }
                List<NewInformationData> listQueryAllObjectiveInformation = MoHenApplication.moHenSelf.getFunctionRelatedHardware() ? MoHenApplication.getDatabaseManager().queryAllObjectiveInformation(DateUtil.transferDateOfYear(NewInformationActivity.this.selectDate)) : MoHenApplication.getDatabaseManager().queryAllNewInformationDataByDate(DateUtil.transferDateOfYear(NewInformationActivity.this.selectDate), 0);
                for (int i2 = 0; i2 < listQueryAllObjectiveInformation.size(); i2++) {
                    if (NewInformationActivity.this.curCourse.equals(NewInformationActivity.this.mContext.getString(R.string.all_course))) {
                        NewInformationActivity.this.curMessages.add(listQueryAllObjectiveInformation.get(i2));
                    } else if (NewInformationActivity.this.curCourse.equals(listQueryAllObjectiveInformation.get(i2).getCourse())) {
                        NewInformationActivity.this.curMessages.add(listQueryAllObjectiveInformation.get(i2));
                    }
                }
                ((ViewPagerBean) NewInformationActivity.this.pagerViewBeans.get(NewInformationActivity.this.getCoursePosition())).getAdapter().updatePractices(NewInformationActivity.this.curMessages);
                if (NewInformationActivity.this.curMessages.size() == 0) {
                    NewInformationActivity.this.rlNoPracticeArea.setVisibility(0);
                } else {
                    NewInformationActivity.this.rlNoPracticeArea.setVisibility(8);
                }
                if (NewInformationActivity.this.isRefreshing) {
                    XListView xListView = ((ViewPagerBean) NewInformationActivity.this.pagerViewBeans.get(NewInformationActivity.this.mViewPager.getCurrentItem())).getXListView();
                    NewInformationActivity newInformationActivity2 = NewInformationActivity.this;
                    newInformationActivity2.resetXListViewFooterView(newInformationActivity2.curMessages.size(), xListView);
                    xListView.setRefreshTime(Configure.getCurDate() + " " + Configure.getCurTime());
                    xListView.stopRefresh();
                    NewInformationActivity.this.isRefreshing = false;
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    };

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_new_information);
        this.NEW_TAB_ITEM_WIDTH = DevicesModel.getInformationCourseTabWidth(DevicesModel.getDeviceStyle());
        init();
        UserInfo myInfo = getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
            return;
        }
        initCourseList();
        String curDate = Configure.getCurDate();
        this.selectDate = curDate;
        this.mButtonDate.setText(curDate);
        this.curCourse = this.mContext.getString(R.string.all_course);
        initTobHost();
        createPopWindow();
    }

    private void init() {
        this.llNewInformationAll = (LinearLayout) findViewById(R.id.llNewInformationAll);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.include_practice_top);
        this.llTopContainer = linearLayout;
        TextView textView = (TextView) linearLayout.findViewById(R.id.tvPracticeTitle);
        this.title = textView;
        textView.setText("随堂测试");
        RelativeLayout relativeLayout = (RelativeLayout) this.llTopContainer.findViewById(R.id.rlPracticeOperationArea);
        this.rlPracticeOperationArea = relativeLayout;
        relativeLayout.setBackgroundColor(Color.parseColor("#eeeeee"));
        TextView textView2 = (TextView) this.llTopContainer.findViewById(R.id.tvToDesc);
        this.tvToDesc = textView2;
        textView2.setText("日期：");
        TextView textView3 = (TextView) this.llTopContainer.findViewById(R.id.tvTimeDesc);
        this.tvTimeDesc = textView3;
        textView3.setVisibility(8);
        LinearLayout linearLayout2 = (LinearLayout) this.llTopContainer.findViewById(R.id.llFromDateArea);
        this.llFromDateArea = linearLayout2;
        linearLayout2.setVisibility(8);
        LinearLayout linearLayout3 = (LinearLayout) this.llTopContainer.findViewById(R.id.llToDateArea);
        this.llDateArea = linearLayout3;
        linearLayout3.setOnClickListener(this);
        this.mButtonDate = (TextView) this.llTopContainer.findViewById(R.id.btn_to_date);
        this.mTabHost = (TabHost) this.llTopContainer.findViewById(R.id.tab_title);
        this.mViewPager = (ViewPager) findViewById(R.id.pager_video);
        this.rlNoPracticeArea = (RelativeLayout) findViewById(R.id.rlNoPracticeArea);
        this.ivNoPracticeSign = (ImageView) findViewById(R.id.ivNoPracticeSign);
        this.mScrollView = (HorizontalScrollView) this.llTopContainer.findViewById(R.id.scrollview_tab);
        this.circleProgress = (CircleProgress) findViewById(R.id.cpLoadingProgress);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.llNewInformationAll.setBackgroundColor(Color.parseColor("#fafafa"));
            ((RelativeLayout) this.llTopContainer.findViewById(R.id.rlHomeworkTitleArea)).setBackgroundColor(Color.parseColor("#4cc389"));
            ((RelativeLayout) this.llTopContainer.findViewById(R.id.rlPracticeOperationArea)).setBackgroundColor(Color.parseColor("#eeeeee"));
            ((TextView) this.llTopContainer.findViewById(R.id.tvCourseDesc)).setTextColor(Color.parseColor("#666666"));
            ((TextView) this.llTopContainer.findViewById(R.id.btn_to_date)).setTextColor(-16777216);
            ((TextView) this.llTopContainer.findViewById(R.id.tvToDesc)).setTextColor(Color.parseColor("#666666"));
            ((TextView) this.llTopContainer.findViewById(R.id.btn_from_date)).setTextColor(-16777216);
            ((TextView) this.llTopContainer.findViewById(R.id.tvTimeDesc)).setTextColor(Color.parseColor("#666666"));
            ((ImageView) this.llTopContainer.findViewById(R.id.ivToDateIcon)).setImageResource(R.drawable.homework_date_icon);
            ((ImageView) this.llTopContainer.findViewById(R.id.ivFromDateIcon)).setImageResource(R.drawable.homework_date_icon);
            this.ivNoPracticeSign.setImageResource(R.drawable.no_homework_sign);
            return;
        }
        if (ProtectedEyesUtils.getUIMode() == 1) {
            this.llNewInformationAll.setBackgroundColor(Color.parseColor("#D3D2CD"));
            ((RelativeLayout) this.llTopContainer.findViewById(R.id.rlHomeworkTitleArea)).setBackgroundColor(Color.parseColor("#6F6F6F"));
            ((RelativeLayout) this.llTopContainer.findViewById(R.id.rlPracticeOperationArea)).setBackgroundColor(Color.parseColor("#DAD9D3"));
            ((TextView) this.llTopContainer.findViewById(R.id.tvCourseDesc)).setTextColor(Color.parseColor("#3D392B"));
            ((TextView) this.llTopContainer.findViewById(R.id.btn_to_date)).setTextColor(Color.parseColor("#3D392B"));
            ((TextView) this.llTopContainer.findViewById(R.id.tvToDesc)).setTextColor(Color.parseColor("#3D392B"));
            ((TextView) this.llTopContainer.findViewById(R.id.btn_from_date)).setTextColor(Color.parseColor("#3D392B"));
            ((TextView) this.llTopContainer.findViewById(R.id.tvTimeDesc)).setTextColor(Color.parseColor("#3D392B"));
            ((ImageView) this.llTopContainer.findViewById(R.id.ivToDateIcon)).setImageResource(R.drawable.homework_date_icon_eyes);
            ((ImageView) this.llTopContainer.findViewById(R.id.ivFromDateIcon)).setImageResource(R.drawable.homework_date_icon_eyes);
            this.ivNoPracticeSign.setImageResource(R.drawable.no_homework_sign_eyes);
        }
    }

    private void initCourseList() {
        List<NewCourse> courseList = DbManager.getInstance(this).getCourseList(this);
        this.courseList = new ArrayList();
        NewCourse newCourse = new NewCourse();
        newCourse.setName(getString(R.string.all_course));
        newCourse.setColor("");
        newCourse.setId("");
        this.courseList.add(newCourse);
        for (int i = 0; i < courseList.size(); i++) {
            this.courseList.add(courseList.get(i));
        }
    }

    private void initTobHost() {
        this.pagerViewBeans = new ArrayList();
        this.inflater = getLayoutInflater();
        this.mTabHost.setup();
        for (int i = 0; i < this.courseList.size(); i++) {
            TabHost tabHost = this.mTabHost;
            tabHost.addTab(tabHost.newTabSpec(i + "").setIndicator(getTabWidgetItem(this.courseList.get(i).getName(), i)).setContent(android.R.id.tabcontent));
            this.pagerViewBeans.add(getPagerViewBean(i));
        }
        this.mViewPager.setAdapter(new MyPagerAdapter(this.pagerViewBeans));
        this.mTabHost.setOnTabChangedListener(this);
        this.mViewPager.setOnPageChangeListener(this);
        updateTab();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        new SyncServerTimeUtils(this, new SyncServerTimeUtils.SyncCallback() { // from class: com.mohen.edu.main.NewInformationActivity.1
            @Override // com.mohen.edu.main.util.SyncServerTimeUtils.SyncCallback
            public void startGetServerTime() {
            }

            @Override // com.mohen.edu.main.util.SyncServerTimeUtils.SyncCallback
            public void getServerTimeSuccess() {
                MoHenApplication.moHenSelf.showToast("同步时间成功");
                NewInformationActivity.this.getNewestPracticeInfo();
            }

            @Override // com.mohen.edu.main.util.SyncServerTimeUtils.SyncCallback
            public void getServerTimeFail(String str) {
                MoHenApplication.moHenSelf.showToast("同步后台时间失败，使用平板日期加载试题");
                NewInformationActivity.this.getNewestPracticeInfo();
            }
        }).getServerTime(this.userInfo.getUserKey());
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        hideProgress();
        PracticeAdapter.setAllowOpenPractice(true);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        Log.d("johnson", "onWindowFocusChanged " + z);
    }

    public void getNewestPracticeInfo() {
        if (MoHenApplication.moHenSelf.getFunctionRelatedHardware()) {
            this.curMessages = MoHenApplication.getDatabaseManager().queryAllObjectiveInformation(DateUtil.transferDateOfYear(this.selectDate));
        } else {
            this.curMessages = MoHenApplication.getDatabaseManager().queryAllNewInformationDataByDate(DateUtil.transferDateOfYear(this.selectDate), 0);
        }
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("ClassSpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getMyDoc"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("type", Configure.transferUrl(LatexConstant.Num_4));
        serviceIntent.putExtra("top", LatexConstant.Num_0);
        serviceIntent.putExtra("date", Configure.transferUrl(DateUtil.transferDateOfYear(this.selectDate) + ""));
        serviceIntent.putExtra("flag", Configure.transferUrl(LatexConstant.Num_0));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 21);
        bindService(serviceIntent, this.conn, 1);
    }

    private void updateTab() {
        for (int i = 0; i < this.mTabHost.getTabWidget().getChildCount(); i++) {
            View childAt = this.mTabHost.getTabWidget().getChildAt(i);
            childAt.getLayoutParams().width = this.NEW_TAB_ITEM_WIDTH;
            TextView textView = (TextView) childAt.findViewById(R.id.text_tabwidget_title);
            if (ProtectedEyesUtils.getUIMode() == 0) {
                if (this.mTabHost.getCurrentTab() == i) {
                    textView.setTextColor(-1);
                    childAt.setBackgroundResource(R.drawable.homework_course_background);
                } else {
                    textView.setTextColor(Color.parseColor("#333333"));
                    childAt.setBackgroundColor(0);
                }
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                if (this.mTabHost.getCurrentTab() == i) {
                    textView.setTextColor(-1);
                    childAt.setBackgroundResource(R.drawable.homework_course_background_eyes);
                } else {
                    textView.setTextColor(Color.parseColor("#3D392B"));
                    childAt.setBackgroundColor(0);
                }
            }
        }
    }

    private ViewPagerBean getPagerViewBean(int i) {
        List<NewInformationData> listQueryAllNewInformationDataByDate;
        View viewInflate = this.inflater.inflate(R.layout.fragment_new_practice, (ViewGroup) null);
        XListView xListView = (XListView) viewInflate.findViewById(R.id.xlistview_fragment_info);
        this.xlistViewList.add(xListView);
        if (MoHenApplication.moHenSelf.getFunctionRelatedHardware()) {
            listQueryAllNewInformationDataByDate = MoHenApplication.getDatabaseManager().queryAllObjectiveInformation(DateUtil.transferDateOfYear(this.selectDate));
        } else {
            listQueryAllNewInformationDataByDate = MoHenApplication.getDatabaseManager().queryAllNewInformationDataByDate(DateUtil.transferDateOfYear(this.selectDate), 0);
        }
        List<NewInformationData> list = this.curMessages;
        if (list != null) {
            list.clear();
        }
        for (int i2 = 0; i2 < listQueryAllNewInformationDataByDate.size(); i2++) {
            if (this.courseList.get(i).getName().equals(this.mContext.getString(R.string.all_course))) {
                this.curMessages.add(listQueryAllNewInformationDataByDate.get(i2));
            } else if (this.courseList.get(i).getName().equals(listQueryAllNewInformationDataByDate.get(i2).getCourse())) {
                this.curMessages.add(listQueryAllNewInformationDataByDate.get(i2));
            }
        }
        resetXListViewFooterView(this.curMessages.size(), xListView);
        PracticeAdapter practiceAdapter = new PracticeAdapter(this, this.curMessages, this.selectDate, 0);
        this.mPracticeAdapter = practiceAdapter;
        xListView.setAdapter((ListAdapter) practiceAdapter);
        xListView.setXListViewListener(new MXListener(xListView, this.curMessages, this.mPracticeAdapter));
        return new ViewPagerBean(viewInflate, this.mPracticeAdapter, xListView);
    }

    private View getTabWidgetItem(String str, int i) {
        View viewInflate = this.inflater.inflate(R.layout.tabwidget_item, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.text_tabwidget_title)).setText(str);
        return viewInflate;
    }

    class MyPagerAdapter extends PagerAdapter {
        private List<ViewPagerBean> viewPagerBeans;

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        public MyPagerAdapter(List<ViewPagerBean> list) {
            this.viewPagerBeans = list;
        }

        public PracticeAdapter getChildAdapter(int i) {
            return this.viewPagerBeans.get(i).getAdapter();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.viewPagerBeans.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView(this.viewPagerBeans.get(i).getView());
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            viewGroup.addView(this.viewPagerBeans.get(i).getView());
            return this.viewPagerBeans.get(i).getView();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        ViewPager viewPager = this.mViewPager;
        if (viewPager == null || this.mTabHost == null) {
            return;
        }
        this.mTabHost.setCurrentTab(viewPager.getCurrentItem());
        updatePageView(this.courseList.get(i));
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    public void onTabChanged(String str) {
        TabHost tabHost;
        if (isAnyXListViewRefresh()) {
            parentToast(getString(R.string.left_hand_for_refresh));
            return;
        }
        int currentTab = -1;
        if (this.mViewPager != null && (tabHost = this.mTabHost) != null) {
            currentTab = tabHost.getCurrentTab();
            this.mViewPager.setCurrentItem(currentTab);
        }
        this.curCourse = this.courseList.get(currentTab).getName();
        updateTab();
        int dimension = (int) getResources().getDimension(R.dimen.information_course_tabhost_length);
        int childCount = this.mTabHost.getTabWidget().getChildCount();
        int i = this.NEW_TAB_ITEM_WIDTH;
        if (dimension < childCount * i) {
            this.mScrollView.smoothScrollTo(((currentTab + 1) * i) - (dimension / 2), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetXListViewFooterView(int i, XListView xListView) {
        xListView.setFooterDividersEnabled(false);
        xListView.setPullLoadEnable(false);
    }

    class MXListener implements XListView.IXListViewListener {
        private IHttpService iHttpService;
        private PracticeAdapter mPracticeAdapter;
        private XListView mXListView;
        private List<NewInformationData> messages;

        @Override // com.mohen.edu.main.view.XListView.IXListViewListener
        public void onLoadMore() {
        }

        public MXListener(XListView xListView, List<NewInformationData> list, PracticeAdapter practiceAdapter) {
            this.mXListView = xListView;
            this.messages = list;
            this.mPracticeAdapter = practiceAdapter;
        }

        @Override // com.mohen.edu.main.view.XListView.IXListViewListener
        public void onRefresh() {
            NewInformationActivity.this.isRefreshing = true;
            Intent serviceIntent = PermissionManager.getServiceIntent(NewInformationActivity.this.mContext);
            serviceIntent.putExtra("cmd", Configure.transferUrl("ClassSpace"));
            serviceIntent.putExtra("mode", Configure.transferUrl("getMyDoc"));
            serviceIntent.putExtra("key", Configure.transferUrl(NewInformationActivity.this.userInfo.getUserKey()));
            serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
            serviceIntent.putExtra("type", Configure.transferUrl(LatexConstant.Num_4));
            serviceIntent.putExtra("top", LatexConstant.Num_0);
            serviceIntent.putExtra("date", Configure.transferUrl(DateUtil.transferDateOfYear(NewInformationActivity.this.selectDate) + ""));
            serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 21);
            NewInformationActivity newInformationActivity = NewInformationActivity.this;
            newInformationActivity.bindService(serviceIntent, newInformationActivity.conn, 1);
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() != R.id.llToDateArea) {
            return;
        }
        this.popupWindow.showAsDropDown(view, (int) getResources().getDimension(R.dimen.calendar_background_layout_x), 0);
    }

    private void createPopWindow() {
        View viewInflate = this.inflater.inflate(R.layout.popup_date, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.llCalendarPopWindowAll);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            linearLayout.setBackgroundResource(R.drawable.calendar_pop_window_background);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            linearLayout.setBackgroundResource(R.drawable.calendar_pop_window_background_eyes);
        }
        ((AdapterOfViewPagerCard) ((ViewPagerOfCardCalendar) viewInflate.findViewById(R.id.calendarCard)).getAdapter()).setOnCellItemClick(new OnCellItemClick() { // from class: com.mohen.edu.main.NewInformationActivity.2
            @Override // com.mohen.edu.main.cal.OnCellItemClick
            public void onCellClick(View view, CardGridItem cardGridItem) {
                Date date = new Date(cardGridItem.getDate().getTimeInMillis());
                NewInformationActivity.this.selectDate = new SimpleDateFormat("yyyy-MM-dd").format(date);
                NewInformationActivity.this.mButtonDate.setText(NewInformationActivity.this.selectDate);
                NewInformationActivity.this.popupWindow.dismiss();
            }
        });
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) getResources().getDimension(R.dimen.calendar_background_width), (int) getResources().getDimension(R.dimen.calendar_background_height));
        this.popupWindow = popupWindow;
        popupWindow.setTouchable(true);
        this.popupWindow.setOutsideTouchable(true);
        this.popupWindow.setBackgroundDrawable(new BitmapDrawable(getResources(), (Bitmap) null));
        this.popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.mohen.edu.main.NewInformationActivity.3
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                NewInformationActivity.this.updatePageView();
            }
        });
    }

    class ViewPagerBean {
        private PracticeAdapter mPracticeAdapter;
        private View view;
        private XListView xlistview;

        public ViewPagerBean(View view, PracticeAdapter practiceAdapter, XListView xListView) {
            this.view = view;
            this.mPracticeAdapter = practiceAdapter;
            this.xlistview = xListView;
        }

        public View getView() {
            return this.view;
        }

        public PracticeAdapter getAdapter() {
            return this.mPracticeAdapter;
        }

        public XListView getXListView() {
            return this.xlistview;
        }
    }

    public void updatePageView() {
        List<NewInformationData> listQueryAllNewInformationDataByDate;
        if (MoHenApplication.moHenSelf.getFunctionRelatedHardware()) {
            listQueryAllNewInformationDataByDate = MoHenApplication.getDatabaseManager().queryAllObjectiveInformation(DateUtil.transferDateOfYear(this.selectDate));
        } else {
            listQueryAllNewInformationDataByDate = MoHenApplication.getDatabaseManager().queryAllNewInformationDataByDate(DateUtil.transferDateOfYear(this.selectDate), 0);
        }
        PracticeAdapter childAdapter = ((MyPagerAdapter) this.mViewPager.getAdapter()).getChildAdapter(this.mViewPager.getCurrentItem());
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < listQueryAllNewInformationDataByDate.size(); i++) {
            if (this.curCourse.equals(this.mContext.getString(R.string.all_course))) {
                arrayList.add(listQueryAllNewInformationDataByDate.get(i));
            } else if (this.curCourse.equals(listQueryAllNewInformationDataByDate.get(i).getCourse())) {
                arrayList.add(listQueryAllNewInformationDataByDate.get(i));
            }
        }
        childAdapter.updatePractices(arrayList);
        if (arrayList.size() == 0) {
            this.rlNoPracticeArea.setVisibility(0);
        } else {
            this.rlNoPracticeArea.setVisibility(8);
        }
    }

    public void updatePageView(NewCourse newCourse) {
        List<NewInformationData> listQueryAllNewInformationDataByDate;
        if (MoHenApplication.moHenSelf.getFunctionRelatedHardware()) {
            listQueryAllNewInformationDataByDate = MoHenApplication.getDatabaseManager().queryAllObjectiveInformation(DateUtil.transferDateOfYear(this.selectDate));
        } else {
            listQueryAllNewInformationDataByDate = MoHenApplication.getDatabaseManager().queryAllNewInformationDataByDate(DateUtil.transferDateOfYear(this.selectDate), 0);
        }
        PracticeAdapter childAdapter = ((MyPagerAdapter) this.mViewPager.getAdapter()).getChildAdapter(this.mViewPager.getCurrentItem());
        ArrayList arrayList = new ArrayList();
        if (newCourse.getName().equals(this.mContext.getString(R.string.all_course))) {
            arrayList.clear();
            for (int i = 0; i < listQueryAllNewInformationDataByDate.size(); i++) {
                arrayList.add(listQueryAllNewInformationDataByDate.get(i));
            }
            childAdapter.updatePractices(arrayList);
            if (arrayList.size() == 0) {
                this.rlNoPracticeArea.setVisibility(0);
                return;
            } else {
                this.rlNoPracticeArea.setVisibility(8);
                return;
            }
        }
        arrayList.clear();
        for (int i2 = 0; i2 < listQueryAllNewInformationDataByDate.size(); i2++) {
            if (listQueryAllNewInformationDataByDate.get(i2).getCourse().equals(newCourse.getName())) {
                arrayList.add(listQueryAllNewInformationDataByDate.get(i2));
            }
        }
        childAdapter.updatePractices(arrayList);
        if (arrayList.size() == 0) {
            this.rlNoPracticeArea.setVisibility(0);
        } else {
            this.rlNoPracticeArea.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCoursePosition() {
        for (int i = 0; i < this.courseList.size(); i++) {
            if (this.courseList.get(i).getName().equals(this.curCourse)) {
                return i;
            }
        }
        return 0;
    }

    private boolean isAnyXListViewRefresh() {
        for (int i = 0; i < this.xlistViewList.size(); i++) {
            if (this.xlistViewList.get(i) != null && this.xlistViewList.get(i).isOperateRefresh()) {
                return true;
            }
        }
        return false;
    }

    public void showProgress() {
        this.circleProgress.setVisibility(0);
        this.circleProgress.setDuration(AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
        this.circleProgress.startAnim();
    }

    public void hideProgress() {
        this.circleProgress.stopAnim();
        this.circleProgress.setVisibility(8);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.xlistViewList.size() != 0) {
            this.xlistViewList.clear();
        }
    }
}
