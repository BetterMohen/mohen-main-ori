package com.mohen.edu.main.vote;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.Logger;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import org.mozilla.thirdparty.com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;

/* JADX INFO: loaded from: classes2.dex */
public class VoteResultActivity extends BaseActivity implements View.OnClickListener {
    private String content;
    private IHttpService iHttpService;
    private ImageView ivVoteBack;
    private ImageView ivVoteResult;
    private ImageView ivVoteSubject;
    private ListView lvVoteResultList;
    private VoteReulstItemAdapter mResultAdapter;
    private RelativeLayout rlTitleArea;
    private RelativeLayout rlVoteResultAll;
    private TextView tvVoteCount;
    private TextView tvVoteSubject;
    private UserInfo userInfo;
    private String voteId;
    private List<VoteResultItemEntity> items = new ArrayList();
    private long updateTime = AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS;
    int time = 0;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.vote.VoteResultActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                VoteResultActivity.this.time++;
                Log.d("johnson", "update vote content");
                VoteResultActivity.this.getVoteContent();
                VoteResultActivity.this.mHandler.sendEmptyMessageDelayed(0, VoteResultActivity.this.updateTime);
            }
        }
    };
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.vote.VoteResultActivity.2
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            VoteResultActivity.this.iHttpService = null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                VoteResultActivity voteResultActivity = VoteResultActivity.this;
                voteResultActivity.unbindService(voteResultActivity.conn);
            }
            VoteResultActivity.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                VoteResultActivity.this.iHttpService.registorCallback(VoteResultActivity.this.iCallback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    };
    private ICallback.Stub iCallback = new ICallback.Stub() { // from class: com.mohen.edu.main.vote.VoteResultActivity.3
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
            Logger.debug("login onstart");
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i != 86) {
                return;
            }
            VoteResultActivity.this.parserContent(str);
        }
    };

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_vote_result_layout);
        UserInfo myInfo = getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
        } else {
            initView();
            init();
        }
    }

    private void initView() {
        this.rlVoteResultAll = (RelativeLayout) findViewById(R.id.rlVoteResultAll);
        this.rlTitleArea = (RelativeLayout) findViewById(R.id.rlTitleArea);
        this.ivVoteSubject = (ImageView) findViewById(R.id.ivVoteSubject);
        this.ivVoteResult = (ImageView) findViewById(R.id.ivVoteResult);
        this.tvVoteSubject = (TextView) findViewById(R.id.tvVoteSubject);
        this.tvVoteCount = (TextView) findViewById(R.id.tvVoteResult);
        this.lvVoteResultList = (ListView) findViewById(R.id.lvVoteItems);
        ImageView imageView = (ImageView) findViewById(R.id.ivBack);
        this.ivVoteBack = imageView;
        imageView.setOnClickListener(this);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.rlVoteResultAll.setBackgroundColor(-1);
            this.rlTitleArea.setBackgroundColor(Color.parseColor("#5da5e7"));
            this.ivVoteSubject.setImageResource(R.drawable.vote_subject_icon);
            this.ivVoteResult.setImageResource(R.drawable.vote_result_icon);
            this.ivVoteBack.setImageResource(R.drawable.vote_back_icon);
            this.tvVoteSubject.setTextColor(Color.parseColor("#333333"));
            this.tvVoteCount.setTextColor(Color.parseColor("#333333"));
            return;
        }
        if (ProtectedEyesUtils.getUIMode() == 1) {
            this.rlVoteResultAll.setBackgroundResource(R.drawable.new_login_background_eyes);
            this.rlTitleArea.setBackgroundColor(Color.parseColor("#6F6F6F"));
            this.ivVoteSubject.setImageResource(R.drawable.vote_subject_icon_eyes);
            this.ivVoteResult.setImageResource(R.drawable.vote_result_icon_eyes);
            this.ivVoteBack.setImageResource(R.drawable.vote_back_icon_eyes);
            this.tvVoteSubject.setTextColor(Color.parseColor("#3D392B"));
            this.tvVoteCount.setTextColor(Color.parseColor("#3D392B"));
        }
    }

    private void init() {
        String stringExtra = getIntent().getStringExtra("content");
        this.content = stringExtra;
        parserContent(stringExtra);
        this.mHandler.sendEmptyMessageDelayed(0, this.updateTime);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.content = intent.getStringExtra("content");
        Log.d("johnson", "onNewIntent " + this.content);
        parserContent(this.content);
        this.mHandler.sendEmptyMessageDelayed(0, this.updateTime);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.mHandler.removeMessages(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parserContent(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.voteId = jSONObject.getString("_id");
            String string = jSONObject.getString("name");
            String string2 = jSONObject.getString("txt");
            int i = jSONObject.getInt("status");
            if (i == 2) {
                this.mHandler.removeMessages(0);
            }
            int i2 = jSONObject.getInt("count_set");
            String string3 = jSONObject.getString("cDate");
            JSONArray jSONArray = jSONObject.getJSONArray("items");
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                arrayList.add(new VoteItemEntity(jSONArray.getJSONObject(i3).getInt("index"), jSONArray.getJSONObject(i3).getString("name"), jSONArray.getJSONObject(i3).getString("txt"), jSONArray.getJSONObject(i3).getString("fid"), jSONArray.getJSONObject(i3).getString("MD5"), jSONArray.getJSONObject(i3).getInt("mycount"), jSONArray.getJSONObject(i3).getInt("count")));
            }
            updateView(new VoteEntity(this.voteId, string, string2, i2, i, string3, arrayList));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateView(VoteEntity voteEntity) {
        this.tvVoteSubject.setText(voteEntity.getSubject());
        int count = 0;
        for (int i = 0; i < voteEntity.getVoteItemList().size(); i++) {
            count += voteEntity.getVoteItemList().get(i).getCount();
        }
        this.tvVoteCount.setText(getString(R.string.vote_result_describe, new Object[]{count + ""}));
        this.items.clear();
        for (int i2 = 0; i2 < voteEntity.getVoteItemList().size(); i2++) {
            VoteItemEntity voteItemEntity = voteEntity.getVoteItemList().get(i2);
            if (voteItemEntity.getName().equals("")) {
                if (count == 0) {
                    this.items.add(new VoteResultItemEntity(voteItemEntity.getDescribe(), voteItemEntity.getCount(), 0, "0%", voteItemEntity.getMyVoteCount() != 0));
                } else {
                    this.items.add(new VoteResultItemEntity(voteItemEntity.getDescribe(), voteItemEntity.getCount(), (voteItemEntity.getCount() * 100) / count, ((voteItemEntity.getCount() * 100) / count) + "%", voteItemEntity.getMyVoteCount() != 0));
                }
            } else if (count == 0) {
                this.items.add(new VoteResultItemEntity(voteItemEntity.getName(), voteItemEntity.getCount(), 0, "0%", voteItemEntity.getMyVoteCount() != 0));
            } else {
                this.items.add(new VoteResultItemEntity(voteItemEntity.getName(), voteItemEntity.getCount(), (voteItemEntity.getCount() * 100) / count, ((voteItemEntity.getCount() * 100) / count) + "%", voteItemEntity.getMyVoteCount() != 0));
            }
        }
        updateAdapter();
    }

    private void updateAdapter() {
        VoteReulstItemAdapter voteReulstItemAdapter = this.mResultAdapter;
        if (voteReulstItemAdapter == null) {
            VoteReulstItemAdapter voteReulstItemAdapter2 = new VoteReulstItemAdapter(this, this.items);
            this.mResultAdapter = voteReulstItemAdapter2;
            this.lvVoteResultList.setAdapter((ListAdapter) voteReulstItemAdapter2);
            return;
        }
        voteReulstItemAdapter.refresh(this.items);
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.ivBack) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getVoteContent() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("Vote"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getVoteInfo"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("id", Configure.transferUrl(this.voteId));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 86);
        bindService(serviceIntent, this.conn, 1);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }
}
