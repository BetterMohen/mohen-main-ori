package com.mohen.edu.main.vote;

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
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.cal.AdapterOfViewPagerCard;
import com.mohen.edu.main.cal.CardGridItem;
import com.mohen.edu.main.cal.OnCellItemClick;
import com.mohen.edu.main.cal.ViewPagerOfCardCalendar;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.SyncServerTimeUtils;
import com.mohen.edu.main.view.XListView;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public class VoteListMainActivity extends BaseActivity implements XListView.IXListViewListener, View.OnClickListener {
    private IHttpService iHttpService;
    private LayoutInflater inflater;
    private LinearLayout llVoteMainListAll;
    private XListView mListView;
    private VoteListAdapter mVoteListAdapter;
    private PopupWindow popupWindow;
    private RelativeLayout rlTopToolsBar;
    private String selectDate;
    private TextView tvDateSwitch;
    private UserInfo userInfo;
    private final int LIMIT_COUNT = 15;
    private List<String> items = new ArrayList();
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.vote.VoteListMainActivity.2
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            VoteListMainActivity.this.iHttpService = null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                VoteListMainActivity voteListMainActivity = VoteListMainActivity.this;
                voteListMainActivity.unbindService(voteListMainActivity.conn);
            }
            VoteListMainActivity.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                VoteListMainActivity.this.iHttpService.registorCallback(VoteListMainActivity.this.iCallback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    };
    private ICallback.Stub iCallback = new ICallback.Stub() { // from class: com.mohen.edu.main.vote.VoteListMainActivity.3
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i == 88) {
                MoHenApplication.moHenSelf.showToast(str);
            }
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i == 88) {
                try {
                    VoteListMainActivity.this.items.clear();
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        VoteListMainActivity.this.items.add(jSONArray.getJSONObject(i2).toString());
                    }
                    VoteListMainActivity.this.refreshAdapter();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    };

    @Override // com.mohen.edu.main.view.XListView.IXListViewListener
    public void onLoadMore() {
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.vote_main_list_layout);
        UserInfo myInfo = getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
        } else {
            new SyncServerTimeUtils(this, new SyncServerTimeUtils.SyncCallback() { // from class: com.mohen.edu.main.vote.VoteListMainActivity.1
                @Override // com.mohen.edu.main.util.SyncServerTimeUtils.SyncCallback
                public void startGetServerTime() {
                }

                @Override // com.mohen.edu.main.util.SyncServerTimeUtils.SyncCallback
                public void getServerTimeSuccess() {
                    MoHenApplication.moHenSelf.showToast("同步时间成功");
                    VoteListMainActivity.this.init();
                }

                @Override // com.mohen.edu.main.util.SyncServerTimeUtils.SyncCallback
                public void getServerTimeFail(String str) {
                    MoHenApplication.moHenSelf.showToast("同步后台时间失败，使用平板日期加载试题");
                    VoteListMainActivity.this.init();
                }
            }).getServerTime(this.userInfo.getUserKey());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void init() {
        this.llVoteMainListAll = (LinearLayout) findViewById(R.id.llVoteMainListAll);
        this.rlTopToolsBar = (RelativeLayout) findViewById(R.id.rlTopToolsBar);
        XListView xListView = (XListView) findViewById(R.id.xListView);
        this.mListView = xListView;
        xListView.setPullLoadEnable(true);
        this.mListView.setXListViewListener(this);
        TextView textView = (TextView) findViewById(R.id.tvDateSwitch);
        this.tvDateSwitch = textView;
        textView.setOnClickListener(this);
        String curDate = Configure.getCurDate();
        this.selectDate = curDate;
        this.tvDateSwitch.setText(curDate);
        this.inflater = getLayoutInflater();
        createPopWindow();
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.llVoteMainListAll.setBackgroundColor(Color.parseColor("#f0f0f0"));
            this.rlTopToolsBar.setBackgroundColor(Color.parseColor("#A6D5FF"));
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.llVoteMainListAll.setBackgroundResource(R.drawable.new_login_background_eyes);
            this.rlTopToolsBar.setBackgroundColor(Color.parseColor("#6F6F6F"));
        }
        getCurrentVoteList(this.selectDate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshAdapter() {
        VoteListAdapter voteListAdapter = this.mVoteListAdapter;
        if (voteListAdapter == null) {
            this.mVoteListAdapter = new VoteListAdapter(this, this.items);
            resetXListViewFooterView(this.items.size(), this.mListView);
            this.mListView.setAdapter((ListAdapter) this.mVoteListAdapter);
            return;
        }
        voteListAdapter.refresh(this.items);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        String str = this.selectDate;
        if (str == null || str.equalsIgnoreCase("")) {
            return;
        }
        getCurrentVoteList(this.selectDate);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        Log.d("johnson", "vote list main activity onPause");
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override // com.mohen.edu.main.view.XListView.IXListViewListener
    public void onRefresh() {
        getCurrentVoteList(this.selectDate);
        this.mListView.stopRefresh();
        this.mListView.stopLoadMore();
        this.mListView.setRefreshTime(getString(R.string.vote_refresh_desc));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getCurrentVoteList(String str) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("Vote"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getVotes"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("type", Configure.transferUrl(LatexConstant.Num_0));
        serviceIntent.putExtra("len", Configure.transferUrl("15"));
        serviceIntent.putExtra("date", Configure.transferUrl(DateUtil.transferDateOfYear(str) + ""));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 88);
        bindService(serviceIntent, this.conn, 1);
    }

    private void resetXListViewFooterView(int i, XListView xListView) {
        if (i < 15) {
            xListView.setFooterDividersEnabled(false);
            xListView.setPullLoadEnable(false);
        } else {
            xListView.setFooterDividersEnabled(true);
            xListView.setPullLoadEnable(true);
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.tvDateSwitch) {
            this.popupWindow.showAsDropDown(view, (int) getResources().getDimension(R.dimen.calendar_background_layout_x), 0);
        }
    }

    private void createPopWindow() {
        View viewInflate = this.inflater.inflate(R.layout.popup_date, (ViewGroup) null);
        ((AdapterOfViewPagerCard) ((ViewPagerOfCardCalendar) viewInflate.findViewById(R.id.calendarCard)).getAdapter()).setOnCellItemClick(new OnCellItemClick() { // from class: com.mohen.edu.main.vote.VoteListMainActivity.4
            @Override // com.mohen.edu.main.cal.OnCellItemClick
            public void onCellClick(View view, CardGridItem cardGridItem) {
                Date date = new Date(cardGridItem.getDate().getTimeInMillis());
                VoteListMainActivity.this.selectDate = new SimpleDateFormat("yyyy-MM-dd").format(date);
                VoteListMainActivity.this.tvDateSwitch.setText(VoteListMainActivity.this.selectDate);
                VoteListMainActivity.this.popupWindow.dismiss();
            }
        });
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) getResources().getDimension(R.dimen.calendar_background_width), (int) getResources().getDimension(R.dimen.calendar_background_height));
        this.popupWindow = popupWindow;
        popupWindow.setTouchable(true);
        this.popupWindow.setOutsideTouchable(true);
        this.popupWindow.setBackgroundDrawable(new BitmapDrawable(getResources(), (Bitmap) null));
        this.popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.mohen.edu.main.vote.VoteListMainActivity.5
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                VoteListMainActivity voteListMainActivity = VoteListMainActivity.this;
                voteListMainActivity.getCurrentVoteList(voteListMainActivity.selectDate);
            }
        });
    }
}
