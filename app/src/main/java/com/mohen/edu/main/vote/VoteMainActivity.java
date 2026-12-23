package com.mohen.edu.main.vote;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.core.ServerFileProcessor;
import com.mohen.edu.main.database.entity.UserAction;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.CdnUtils;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.Logger;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.UpgradeConfig;
import com.mohen.edu.main.util.UriUtils;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class VoteMainActivity extends BaseActivity implements View.OnClickListener, AdapterView.OnItemClickListener, VoteSingleItemAdapter.TellChecking, ServerFileProcessor.ServerFileListener {
    public static final String _KEY_ALL_JSON_STRING = "key";
    public static final String _KEY_CONTENT = "content";
    public static final String _KEY_ID = "id";
    private String curVoteContent;
    private IHttpService iHttpService;
    private ImageView ivAchieveVote;
    private HorizontalListView mListView;
    private VoteSingleItemAdapter mVoteAdapter;
    private VoteEntity mVoteEntity;
    private RelativeLayout rlMiddlePart;
    private RelativeLayout rlTitleArea;
    private TextView tvDescribe;
    private TextView tvSubject;
    private TextView tvVoteInfo;
    private UserInfo userInfo;
    private boolean isChecking = false;
    private List<Boolean> voteStatus = new ArrayList();
    private List<VoteSingleItem> items = new ArrayList();
    private boolean isClickVote = false;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.vote.VoteMainActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                Intent intent = new Intent(VoteMainActivity.this, (Class<?>) VoteResultActivity.class);
                intent.putExtra("content", VoteMainActivity.this.curVoteContent);
                VoteMainActivity.this.startActivity(intent);
                VoteMainActivity.this.finish();
                return;
            }
            if (message.what == 1) {
                VoteMainActivity voteMainActivity = VoteMainActivity.this;
                voteMainActivity.parentToast(voteMainActivity.getString(R.string.vote_load_pic_fail));
            }
        }
    };
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.vote.VoteMainActivity.2
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            VoteMainActivity.this.iHttpService = null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                VoteMainActivity voteMainActivity = VoteMainActivity.this;
                voteMainActivity.unbindService(voteMainActivity.conn);
            }
            VoteMainActivity.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                VoteMainActivity.this.iHttpService.registorCallback(VoteMainActivity.this.iCallback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    };
    private ICallback.Stub iCallback = new ICallback.Stub() { // from class: com.mohen.edu.main.vote.VoteMainActivity.3
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
            Logger.debug("login onstart");
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i == 86) {
                VoteMainActivity.this.parentToast(VoteMainActivity.this.getString(R.string.vote_get_vote_info_fail) + LatexConstant.Colon + str);
            } else {
                if (i != 87) {
                    return;
                }
                VoteMainActivity.this.isClickVote = false;
                VoteMainActivity.this.parentToast(VoteMainActivity.this.getString(R.string.vote_submit_vote_fial) + LatexConstant.Colon + str);
                Log.d("johnson", "message is " + str);
            }
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i == 86) {
                VoteMainActivity.this.parserVoteJsonData(str);
                return;
            }
            if (i != 87) {
                return;
            }
            Log.d("johnson", "vote result is " + str);
            VoteMainActivity.this.isClickVote = false;
            VoteMainActivity voteMainActivity = VoteMainActivity.this;
            voteMainActivity.parentToast(voteMainActivity.getString(R.string.vote_submit_success));
            VoteMainActivity.this.mHandler.sendEmptyMessageDelayed(0, 3000L);
            try {
                JSONArray jSONArray = new JSONObject(str).getJSONArray("items");
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    arrayList.add(new VoteItemEntity(jSONArray.getJSONObject(i2).getInt("index"), jSONArray.getJSONObject(i2).getString("name"), jSONArray.getJSONObject(i2).getString("txt"), jSONArray.getJSONObject(i2).getString("fid"), jSONArray.getJSONObject(i2).getString("MD5"), jSONArray.getJSONObject(i2).getInt("mycount"), jSONArray.getJSONObject(i2).getInt("count")));
                }
                VoteMainActivity.this.mVoteEntity.setVoteItemList(arrayList);
                VoteMainActivity.this.mVoteEntity.setStatus(2);
                VoteMainActivity voteMainActivity2 = VoteMainActivity.this;
                voteMainActivity2.refreshVoteView(voteMainActivity2.mVoteEntity);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_vote_layout);
        UserInfo myInfo = getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
        } else {
            initView();
        }
        if (getIntent().getBooleanExtra("key", false)) {
            parserVoteJsonData(getIntent().getStringExtra("content"));
        } else {
            getNewVoteInfo(getIntent().getStringExtra("id"));
        }
    }

    private void initView() {
        this.rlTitleArea = (RelativeLayout) findViewById(R.id.rlTitleArea);
        this.rlMiddlePart = (RelativeLayout) findViewById(R.id.rlMiddlePart);
        this.mListView = (HorizontalListView) findViewById(R.id.hlItemList);
        TextView textView = (TextView) findViewById(R.id.tvSubject);
        this.tvSubject = textView;
        textView.setSelected(true);
        this.tvDescribe = (TextView) findViewById(R.id.tvDescribe);
        ImageView imageView = (ImageView) findViewById(R.id.ivAchieve);
        this.ivAchieveVote = imageView;
        imageView.setOnClickListener(this);
        this.tvVoteInfo = (TextView) findViewById(R.id.tvAchieveSign);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.rlTitleArea.setBackgroundColor(Color.parseColor("#5da5e7"));
            this.rlMiddlePart.setBackgroundResource(R.drawable.vote_background);
            this.tvSubject.setTextColor(Color.parseColor("#0065C5"));
            this.tvDescribe.setTextColor(Color.parseColor("#0065C5"));
            this.ivAchieveVote.setImageResource(R.drawable.vote_invalid);
            this.tvVoteInfo.setTextColor(Color.parseColor("#5DA5E7"));
            return;
        }
        if (ProtectedEyesUtils.getUIMode() == 1) {
            this.rlTitleArea.setBackgroundColor(Color.parseColor("#6F6F6F"));
            this.rlMiddlePart.setBackgroundResource(R.drawable.vote_background_eyes);
            this.tvSubject.setTextColor(Color.parseColor("#2A2922"));
            this.tvDescribe.setTextColor(Color.parseColor("#3D3D39"));
            this.ivAchieveVote.setImageResource(R.drawable.vote_invalid_eyes);
            this.tvVoteInfo.setTextColor(Color.parseColor("#6F6F6F"));
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        VoteSingleItemAdapter voteSingleItemAdapter = this.mVoteAdapter;
        if (voteSingleItemAdapter != null) {
            voteSingleItemAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:58:0x0209  */
    /* JADX WARN: Code duplicated, block: B:60:0x021d  */
    /* JADX WARN: Code duplicated, block: B:62:0x022d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0257  */
    /* JADX WARN: Code duplicated, block: B:64:0x0280  */
    /* JADX WARN: Code duplicated, block: B:66:0x0290  */
    /* JADX WARN: Code duplicated, block: B:67:0x02b9  */
    public void refreshVoteView(VoteEntity voteEntity) {
        boolean z;
        int i;
        this.tvSubject.setText(voteEntity.getSubject());
        if (voteEntity.getDescribe() != null && !voteEntity.getDescribe().equals("") && !voteEntity.getDescribe().equalsIgnoreCase("null")) {
            this.tvDescribe.setText(voteEntity.getDescribe());
        }
        if (voteEntity.getStatus() == 0) {
            this.tvVoteInfo.setText(getString(R.string.vote_choice_drescribe, new Object[]{LatexConstant.Num_0, voteEntity.getVoteLimit() + ""}));
            if (ProtectedEyesUtils.getUIMode() == 0) {
                this.ivAchieveVote.setImageResource(R.drawable.vote_invalid);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                this.ivAchieveVote.setImageResource(R.drawable.vote_invalid_eyes);
            }
        } else {
            if (voteEntity.getStatus() == 1) {
                if (hasVoted()) {
                    if (ProtectedEyesUtils.getUIMode() == 0) {
                        this.ivAchieveVote.setImageResource(R.drawable.vote_has_voted);
                    } else if (ProtectedEyesUtils.getUIMode() == 1) {
                        this.ivAchieveVote.setImageResource(R.drawable.vote_has_voted_eyes);
                    }
                    this.tvVoteInfo.setText(getString(R.string.vote_choice_drescribe, new Object[]{voteEntity.getVoteLimit() + "", voteEntity.getVoteLimit() + ""}));
                    z = true;
                } else if (getChoiceItemNumber() == voteEntity.getVoteLimit()) {
                    if (ProtectedEyesUtils.getUIMode() == 0) {
                        this.ivAchieveVote.setImageResource(R.drawable.vote_valid);
                    } else if (ProtectedEyesUtils.getUIMode() == 1) {
                        this.ivAchieveVote.setImageResource(R.drawable.vote_valid_eyes);
                    }
                    this.tvVoteInfo.setText(getString(R.string.vote_choice_drescribe, new Object[]{getChoiceItemNumber() + "", voteEntity.getVoteLimit() + ""}));
                } else {
                    if (ProtectedEyesUtils.getUIMode() == 0) {
                        this.ivAchieveVote.setImageResource(R.drawable.vote_invalid);
                    } else if (ProtectedEyesUtils.getUIMode() == 1) {
                        this.ivAchieveVote.setImageResource(R.drawable.vote_invalid_eyes);
                    }
                    this.tvVoteInfo.setText(getString(R.string.vote_choice_drescribe, new Object[]{getChoiceItemNumber() + "", voteEntity.getVoteLimit() + ""}));
                }
            } else if (voteEntity.getStatus() == 2) {
                this.tvVoteInfo.setText(getString(R.string.vote_choice_drescribe, new Object[]{voteEntity.getVoteLimit() + "", voteEntity.getVoteLimit() + ""}));
                if (ProtectedEyesUtils.getUIMode() == 0) {
                    this.ivAchieveVote.setImageResource(R.drawable.vote_end);
                } else if (ProtectedEyesUtils.getUIMode() == 1) {
                    this.ivAchieveVote.setImageResource(R.drawable.vote_end_eyes);
                }
                z = true;
            }
            this.items.clear();
            for (i = 0; i < voteEntity.getVoteItemList().size(); i++) {
                if (voteEntity.getVoteItemList().get(i).getDescribe().equals("")) {
                    if (voteEntity.getVoteItemList().get(i).getMyVoteCount() == 0) {
                        this.items.add(new VoteSingleItem(i + 1, voteEntity.getVoteItemList().get(i).getName(), voteEntity.getVoteItemList().get(i).getPicId(), false));
                    } else {
                        this.items.add(new VoteSingleItem(i + 1, voteEntity.getVoteItemList().get(i).getName(), voteEntity.getVoteItemList().get(i).getPicId(), true));
                    }
                } else if (voteEntity.getVoteItemList().get(i).getMyVoteCount() == 0) {
                    this.items.add(new VoteSingleItem(i + 1, voteEntity.getVoteItemList().get(i).getDescribe(), voteEntity.getVoteItemList().get(i).getPicId(), false));
                } else {
                    this.items.add(new VoteSingleItem(i + 1, voteEntity.getVoteItemList().get(i).getDescribe(), voteEntity.getVoteItemList().get(i).getPicId(), true));
                }
                this.voteStatus.add(false);
            }
            updateAdapter(this.items, z);
        }
        z = false;
        this.items.clear();
        while (i < voteEntity.getVoteItemList().size()) {
            if (voteEntity.getVoteItemList().get(i).getDescribe().equals("")) {
                if (voteEntity.getVoteItemList().get(i).getMyVoteCount() == 0) {
                    this.items.add(new VoteSingleItem(i + 1, voteEntity.getVoteItemList().get(i).getName(), voteEntity.getVoteItemList().get(i).getPicId(), false));
                } else {
                    this.items.add(new VoteSingleItem(i + 1, voteEntity.getVoteItemList().get(i).getName(), voteEntity.getVoteItemList().get(i).getPicId(), true));
                }
            } else if (voteEntity.getVoteItemList().get(i).getMyVoteCount() == 0) {
                this.items.add(new VoteSingleItem(i + 1, voteEntity.getVoteItemList().get(i).getDescribe(), voteEntity.getVoteItemList().get(i).getPicId(), false));
            } else {
                this.items.add(new VoteSingleItem(i + 1, voteEntity.getVoteItemList().get(i).getDescribe(), voteEntity.getVoteItemList().get(i).getPicId(), true));
            }
            this.voteStatus.add(false);
        }
        updateAdapter(this.items, z);
    }

    private void updateAdapter(List<VoteSingleItem> list, boolean z) {
        VoteSingleItemAdapter voteSingleItemAdapter = this.mVoteAdapter;
        if (voteSingleItemAdapter == null) {
            VoteSingleItemAdapter voteSingleItemAdapter2 = new VoteSingleItemAdapter(this, this.userInfo.getUserKey(), list, this, z, this.mVoteEntity.getVoteItemList(), this.mVoteEntity.getId());
            this.mVoteAdapter = voteSingleItemAdapter2;
            this.mListView.setAdapter((ListAdapter) voteSingleItemAdapter2);
            return;
        }
        voteSingleItemAdapter.refresh(list, z);
    }

    private void checkVoteStatus() {
        int i = 0;
        for (int i2 = 0; i2 < this.voteStatus.size(); i2++) {
            if (this.voteStatus.get(i2).booleanValue()) {
                i++;
            }
        }
        if (i < this.mVoteEntity.getVoteLimit() || i > this.mVoteEntity.getVoteLimit()) {
            updateVoteInfo(i);
            if (ProtectedEyesUtils.getUIMode() == 0) {
                this.ivAchieveVote.setImageResource(R.drawable.vote_invalid);
                return;
            } else {
                if (ProtectedEyesUtils.getUIMode() == 1) {
                    this.ivAchieveVote.setImageResource(R.drawable.vote_invalid_eyes);
                    return;
                }
                return;
            }
        }
        updateVoteInfo(i);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.ivAchieveVote.setImageResource(R.drawable.vote_valid);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.ivAchieveVote.setImageResource(R.drawable.vote_valid_eyes);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        String stringExtra = intent.getStringExtra("id");
        if (stringExtra == null || stringExtra.equals("")) {
            finish();
        } else {
            this.voteStatus.clear();
            getNewVoteInfo(stringExtra);
        }
    }

    private void getNewVoteInfo(String str) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("Vote"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getVoteInfo"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("id", Configure.transferUrl(str));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 86);
        bindService(serviceIntent, this.conn, 1);
    }

    private void vote() {
        if (this.isClickVote) {
            return;
        }
        this.isClickVote = true;
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("Vote"));
        serviceIntent.putExtra("mode", Configure.transferUrl("Vote"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("id", Configure.transferUrl(this.mVoteEntity.getId()));
        serviceIntent.putExtra("index", Configure.transferUrl(getVoteItemInfo()));
        serviceIntent.putExtra("count", Configure.transferUrl("1"));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 87);
        bindService(serviceIntent, this.conn, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parserVoteJsonData(String str) {
        this.curVoteContent = str;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("_id");
            String string2 = jSONObject.getString("name");
            String string3 = jSONObject.getString("txt");
            int i = jSONObject.getInt("status");
            int i2 = jSONObject.getInt("count_set");
            String string4 = jSONObject.getString("cDate");
            JSONArray jSONArray = jSONObject.getJSONArray("items");
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                arrayList.add(new VoteItemEntity(jSONArray.getJSONObject(i3).getInt("index"), jSONArray.getJSONObject(i3).getString("name"), jSONArray.getJSONObject(i3).getString("txt"), jSONArray.getJSONObject(i3).getString("fid"), jSONArray.getJSONObject(i3).getString("MD5"), jSONArray.getJSONObject(i3).getInt("mycount"), jSONArray.getJSONObject(i3).getInt("count")));
            }
            VoteEntity voteEntity = new VoteEntity(string, string2, string3, i2, i, string4, arrayList);
            this.mVoteEntity = voteEntity;
            refreshVoteView(voteEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.ivAchieve) {
            if (this.mVoteEntity.getStatus() == 1) {
                if (hasVoted()) {
                    parentToast(getString(R.string.vote_has_voted));
                    return;
                }
                int choiceItemNumber = getChoiceItemNumber();
                if (choiceItemNumber == this.mVoteEntity.getVoteLimit()) {
                    vote();
                    return;
                } else if (choiceItemNumber < this.mVoteEntity.getVoteLimit()) {
                    parentToast(getString(R.string.vote_need_vote_number, new Object[]{this.mVoteEntity.getVoteLimit() + ""}));
                    return;
                } else {
                    if (choiceItemNumber > this.mVoteEntity.getVoteLimit()) {
                        parentToast(getString(R.string.vote_already_vote_number, new Object[]{this.mVoteEntity.getVoteLimit() + ""}));
                        return;
                    }
                    return;
                }
            }
            if (this.mVoteEntity.getStatus() == 2) {
                parentToast(getString(R.string.vote_already_end));
            }
        }
    }

    private void updateVoteInfo(int i) {
        this.tvVoteInfo.setText(getString(R.string.vote_choice_drescribe, new Object[]{i + "", this.mVoteEntity.getVoteLimit() + ""}));
    }

    private String getVoteItemInfo() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.voteStatus.size(); i++) {
            if (this.voteStatus.get(i).booleanValue()) {
                sb.append(this.mVoteEntity.getVoteItemList().get(i).getIndex() + LatexConstant.COMMA);
            }
        }
        Log.d("johnson", "my vote info is " + sb.toString().substring(0, sb.toString().length() - 1));
        return sb.toString().substring(0, sb.toString().length() - 1);
    }

    private int getChoiceItemNumber() {
        int i = 0;
        for (int i2 = 0; i2 < this.voteStatus.size(); i2++) {
            if (this.voteStatus.get(i2).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    private boolean hasVoted() {
        for (int i = 0; i < this.mVoteEntity.getVoteItemList().size(); i++) {
            if (this.mVoteEntity.getVoteItemList().get(i).getMyVoteCount() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, final int i, long j) {
        if (this.isChecking) {
            this.isChecking = false;
            return;
        }
        Log.d("johnson", "click item is " + this.mVoteEntity.getVoteItemList().get(i).getDescribe());
        String picId = this.mVoteEntity.getVoteItemList().get(i).getPicId();
        final String md5 = this.mVoteEntity.getVoteItemList().get(i).getMd5();
        if (picId.equals("000000000000000000000000")) {
            return;
        }
        if (VoteConfig.isVoteItemPictureExist(this.mVoteEntity.getId(), i)) {
            Intent intent = new Intent(UpgradeConfig._INSTALL_ACTION);
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addFlags(268435456);
            intent.setDataAndType(UriUtils.getUri(this.mContext, intent, new File(VoteConfig.getVoteItemPictureName(this.mVoteEntity.getId(), i))), "image/*");
            startActivity(intent);
            return;
        }
        if (CdnUtils.isUseOldDownload()) {
            ServerFileProcessor.loadVotePic(this, getDownloadFileUrl(picId), md5, VoteConfig.getVoteItemPictureName(this.mVoteEntity.getId(), i), this.userInfo, 0);
        } else {
            CdnUtils.getPracticeLocus(picId, this.userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.vote.VoteMainActivity.4
                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlSuccess(String str) {
                    VoteMainActivity voteMainActivity = VoteMainActivity.this;
                    ServerFileProcessor.loadVotePic(voteMainActivity, str, md5, VoteConfig.getVoteItemPictureName(voteMainActivity.mVoteEntity.getId(), i), VoteMainActivity.this.userInfo, 0);
                }

                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlFail(final String str) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.vote.VoteMainActivity.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(MoHenApplication.getContext(), str, 0).show();
                        }
                    });
                }
            });
        }
    }

    @Override // com.mohen.edu.main.vote.VoteSingleItemAdapter.TellChecking
    public void setChecking() {
        this.isChecking = true;
    }

    @Override // com.mohen.edu.main.vote.VoteSingleItemAdapter.TellChecking
    public void changeCheckStatus(int i, boolean z) {
        this.voteStatus.set(i, Boolean.valueOf(z));
        checkVoteStatus();
    }

    private String getDownloadFileUrl(String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", Configure.transferUrl("ClassSpace"));
        requestParams.put("mode", Configure.transferUrl("downloadByFid"));
        requestParams.put("key", Configure.transferUrl(this.userInfo.getUserKey()));
        requestParams.put("rid", Configure.transferUrl(Configure.getRandomString()));
        requestParams.put("id", Configure.transferUrl(str));
        return ImportantUrl.getActualAddressPreURL() + "?" + requestParams.toString();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.mHandler.removeMessages(0);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("time", DateUtil.getCurrentDetailTime());
            ContentValues contentValues = new ContentValues();
            contentValues.put("v1", (Integer) 1);
            contentValues.put("v2", Integer.valueOf(this.spendTime));
            contentValues.put("name", "投票");
            contentValues.put("type", (Integer) 300);
            contentValues.put("kid", this.kid);
            contentValues.put("sid", this.sid);
            contentValues.put("cfg", jSONObject.toString());
            getContentResolver().insert(UserAction.CONTENT_URI, contentValues);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // com.mohen.edu.main.core.ServerFileProcessor.ServerFileListener
    public void loadSuccess(int i, int i2, String str, Object obj, int i3) {
        if (i == 15) {
            Intent intent = new Intent(UpgradeConfig._INSTALL_ACTION);
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addFlags(268435456);
            intent.setDataAndType(UriUtils.getUri(this.mContext, intent, new File(str)), "image/*");
            startActivity(intent);
        }
    }

    @Override // com.mohen.edu.main.core.ServerFileProcessor.ServerFileListener
    public void loadFail(int i, int i2, String str, Object obj, int i3) {
        Log.d("johnson", "load vote file fail");
        this.mHandler.sendEmptyMessage(1);
    }
}
