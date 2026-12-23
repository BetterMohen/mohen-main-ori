package com.mohen.edu.main.sync.write;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import com.itextpdf.text.pdf.codec.TIFFConstants;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.note.AnimationHelper;
import com.mohen.edu.main.note.FontAttr;
import com.mohen.edu.main.note.NotePenSettingsView;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.ByteUtil;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.view.CloseFingerWirte;
import com.mohen.ink.InkInputMode;
import com.mohen.ink.InkView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONObject;
import org.mozilla.thirdparty.com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;

/* JADX INFO: loaded from: classes2.dex */
public class NewWriteActivity extends BaseActivity implements MulticastRecvThread.OnHandViewChangeListener, AnimationHelper.NoteThrumbListener, RadioGroup.OnCheckedChangeListener {
    public static final String LogName = "/sdcard/info.txt";
    private static final int _MAX_LENGTH = 65000;
    private Button btnBlack;
    private Button btnBlue;
    private Button btnClear;
    private Button btnLoad;
    private Button btnOnlyReceive;
    private Button btnOnlyWrite;
    private Button btnReback;
    private Button btnRed;
    private Button btnSave;
    private Button btnShowMe;
    private Button btnSlow;
    private Button btnSwitchEraser;
    private Button btnSwitchPen;
    private Button btnThrumb;
    private CloseFingerWirte cfgWorkspace;
    private FontAttr fontAttr;
    private IHttpService iHttpService;
    private ImageView ivBack;
    private ImageView ivClear;
    private ImageView ivNoteThrumbExpand;
    private ImageView ivNoteThrumbHide;
    private ImageView ivPenSettings;
    private ImageView ivRefresh;
    private ListView lvNoteThrumb;
    private AnimationHelper mAnimHelper;
    private GroupMemberAdapter mGroupMemberAdatper;
    private GroupMemberInfo mMemberInfo;
    private MulticastRecvThread mRecvThread;
    private InkView mView;
    private long oldTime;
    private NotePenSettingsView penSettingsParent;
    private PopupWindow penSettingsWindow;
    private ExecutorService pool;
    private RadioGroup rgWriteToolGroup;
    private RelativeLayout rlNoteThrumbLayout;
    private RelativeLayout rlNoteThrumbLayoutActual;
    private TextView tvGroupName;
    private TextView tvGroupOrder;
    private String uniqueId;
    private List<PartDataUnit> partDataList = new ArrayList();
    private boolean isNoteThrumbExpand = false;
    private Handler handler = new Handler() { // from class: com.mohen.edu.main.sync.write.NewWriteActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArrIntToByte;
            super.handleMessage(message);
            int i = message.what;
            if (i == 0) {
                RefreshEntity refreshEntity = (RefreshEntity) message.obj;
                NewWriteActivity.this.updateView(refreshEntity.getData(), refreshEntity.isEraser());
                return;
            }
            if (i == 1) {
                if (System.currentTimeMillis() - NewWriteActivity.this.oldTime > AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS) {
                    NewWriteActivity.this.mView.setAllowEdit(true);
                }
                NewWriteActivity.this.handler.sendEmptyMessageDelayed(1, 800L);
            } else {
                if (i != 2) {
                    return;
                }
                if (((Boolean) message.obj).booleanValue()) {
                    bArrIntToByte = ByteUtil.intToByte(2);
                } else {
                    bArrIntToByte = ByteUtil.intToByte(0);
                }
                byte[] strokeData = NewWriteActivity.this.mView.getStrokeData();
                Log.d("johnson", "data is " + strokeData.length);
                if (strokeData.length == 0) {
                    Log.d("johnson", "eraser will send clear cmd");
                    bArrIntToByte = ByteUtil.intToByte(3);
                }
                NewWriteActivity.this.newPackDatagram(bArrIntToByte, strokeData);
            }
        }
    };
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.sync.write.NewWriteActivity.4
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                NewWriteActivity newWriteActivity = NewWriteActivity.this;
                newWriteActivity.unbindService(newWriteActivity.conn);
            }
            NewWriteActivity.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                NewWriteActivity.this.iHttpService.registorCallback(NewWriteActivity.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            NewWriteActivity.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new ICallback.Stub() { // from class: com.mohen.edu.main.sync.write.NewWriteActivity.5
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i != 85) {
                return;
            }
            NewWriteActivity.this.parentToast("获取小组信息失败，请刷新重新获取小组信息:" + str);
            NewWriteActivity.this.ivRefresh.setVisibility(0);
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            GroupMember groupMember;
            if (i != 85) {
                return;
            }
            NewWriteActivity.this.parentToast("获取小组信息成功!");
            try {
                JSONObject jSONObject = new JSONObject(str);
                SyncWriteConfig.setSYNC_WRITE_HOST(jSONObject.getString("ipgroup"));
                int i2 = jSONObject.getInt("index");
                String string = jSONObject.getString("name");
                NewWriteActivity.this.mMemberInfo.setGroupOrder(i2);
                NewWriteActivity.this.mMemberInfo.setGroupName(string);
                JSONArray jSONArray = jSONObject.getJSONArray("info");
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                    int i4 = jSONObject2.getInt("score");
                    String string2 = jSONObject2.getString("id");
                    int i5 = jSONObject2.getInt("account");
                    String string3 = jSONObject2.getString("number");
                    int i6 = jSONObject2.getInt("index");
                    String string4 = jSONObject2.getString("name");
                    if (i3 == 0) {
                        groupMember = new GroupMember(GroupMember.Role.grouper, i4, string2, i5, string3, i6, string4);
                    } else {
                        groupMember = new GroupMember(GroupMember.Role.member, i4, string2, i5, string3, i6, string4);
                    }
                    NewWriteActivity.this.mMemberInfo.addMember(groupMember);
                }
                NewWriteActivity.this.startJoinGroup();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_sync_layout);
        initView();
        initGroupInfo();
        this.fontAttr = FontAttr.getDefaultFontAttr();
        initSelectPenWindow();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        hideAllBar();
        if (Configure.hideSameScreenOperation) {
            this.btnSwitchPen.setVisibility(8);
            this.btnSwitchEraser.setVisibility(8);
            this.btnSave.setVisibility(8);
            this.btnLoad.setVisibility(8);
            this.btnOnlyWrite.setVisibility(8);
            this.btnOnlyReceive.setVisibility(8);
            this.btnClear.setVisibility(8);
            this.btnShowMe.setVisibility(8);
            this.btnReback.setVisibility(8);
            this.btnThrumb.setVisibility(8);
            this.btnBlack.setVisibility(8);
            this.btnBlue.setVisibility(8);
            this.btnRed.setVisibility(8);
            this.btnSlow.setVisibility(8);
            return;
        }
        this.btnSwitchPen.setVisibility(0);
        this.btnSwitchEraser.setVisibility(0);
        this.btnSave.setVisibility(0);
        this.btnLoad.setVisibility(0);
        this.btnOnlyWrite.setVisibility(0);
        this.btnOnlyReceive.setVisibility(0);
        this.btnClear.setVisibility(0);
        this.btnShowMe.setVisibility(0);
        this.btnReback.setVisibility(0);
        this.btnThrumb.setVisibility(0);
        this.btnBlack.setVisibility(0);
        this.btnBlue.setVisibility(0);
        this.btnRed.setVisibility(0);
        this.btnSlow.setVisibility(0);
    }

    private void initView() {
        Log.d("johnson", "uid length is " + getMyInfo().getUserId().getBytes().length);
        this.cfgWorkspace = (CloseFingerWirte) findViewById(R.id.cfwNoteWorkspace);
        InkView inkView = (InkView) findViewById(R.id.handwriting);
        this.mView = inkView;
        inkView.setUserId(getMyInfo().getUserId());
        this.mView.setStrokeWidth(2.0f);
        this.mView.setStrokeColor(-16777216);
        InkView.setMode(InkInputMode.INKING);
        this.mMemberInfo = new GroupMemberInfo();
        this.ivClear = (ImageView) findViewById(R.id.ivNoteClear);
        this.ivPenSettings = (ImageView) findViewById(R.id.ivNotePenAdjust);
        this.ivClear.setOnClickListener(this);
        this.ivPenSettings.setOnClickListener(this);
        Button button = (Button) findViewById(R.id.btnSwitchPen);
        this.btnSwitchPen = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(R.id.btnSwitchEraser);
        this.btnSwitchEraser = button2;
        button2.setOnClickListener(this);
        Button button3 = (Button) findViewById(R.id.btnSave);
        this.btnSave = button3;
        button3.setOnClickListener(this);
        Button button4 = (Button) findViewById(R.id.btnLoad);
        this.btnLoad = button4;
        button4.setOnClickListener(this);
        this.btnOnlyWrite = (Button) findViewById(R.id.btnOnlyWrite);
        this.btnOnlyReceive = (Button) findViewById(R.id.btnOnlyReceive);
        this.btnOnlyWrite.setOnClickListener(this);
        this.btnOnlyReceive.setOnClickListener(this);
        Button button5 = (Button) findViewById(R.id.btnClear);
        this.btnClear = button5;
        button5.setOnClickListener(this);
        Button button6 = (Button) findViewById(R.id.btnShowMe);
        this.btnShowMe = button6;
        button6.setOnClickListener(this);
        Button button7 = (Button) findViewById(R.id.btnReback);
        this.btnReback = button7;
        button7.setOnClickListener(this);
        Button button8 = (Button) findViewById(R.id.btnThrumb);
        this.btnThrumb = button8;
        button8.setOnClickListener(this);
        Button button9 = (Button) findViewById(R.id.btnBlack);
        this.btnBlack = button9;
        button9.setOnClickListener(this);
        Button button10 = (Button) findViewById(R.id.btnRed);
        this.btnRed = button10;
        button10.setOnClickListener(this);
        Button button11 = (Button) findViewById(R.id.btnBlue);
        this.btnBlue = button11;
        button11.setOnClickListener(this);
        Button button12 = (Button) findViewById(R.id.btnSlow);
        this.btnSlow = button12;
        button12.setOnClickListener(this);
        RadioGroup radioGroup = (RadioGroup) findViewById(R.id.rg_pen_or_wiper);
        this.rgWriteToolGroup = radioGroup;
        radioGroup.setOnCheckedChangeListener(this);
        ImageView imageView = (ImageView) findViewById(R.id.ivNoteBack);
        this.ivBack = imageView;
        imageView.setOnClickListener(this);
        ImageView imageView2 = (ImageView) findViewById(R.id.ivRefresh);
        this.ivRefresh = imageView2;
        imageView2.setOnClickListener(this);
        this.rlNoteThrumbLayout = (RelativeLayout) findViewById(R.id.rlNoteThrumb);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.rlNoteThrumbActual);
        this.rlNoteThrumbLayoutActual = relativeLayout;
        this.lvNoteThrumb = (ListView) relativeLayout.findViewById(R.id.lvNoteThrumbList);
        ImageView imageView3 = (ImageView) this.rlNoteThrumbLayout.findViewById(R.id.ivNoteThrumbOperation);
        this.ivNoteThrumbExpand = imageView3;
        imageView3.setImageResource(R.drawable.group_member_expand);
        this.ivNoteThrumbExpand.setOnClickListener(this);
        ImageView imageView4 = (ImageView) this.rlNoteThrumbLayoutActual.findViewById(R.id.ivNoteThrumbOperation);
        this.ivNoteThrumbHide = imageView4;
        imageView4.setImageResource(R.drawable.group_member_expand);
        this.ivNoteThrumbHide.setOnClickListener(this);
        this.tvGroupOrder = (TextView) this.rlNoteThrumbLayoutActual.findViewById(R.id.tvGroupOrder);
        this.tvGroupName = (TextView) this.rlNoteThrumbLayoutActual.findViewById(R.id.tvGroupName);
        AnimationHelper animationHelper = new AnimationHelper(this);
        this.mAnimHelper = animationHelper;
        animationHelper.setNoteThrumbListener(this);
        GroupMemberAdapter groupMemberAdapter = this.mGroupMemberAdatper;
        if (groupMemberAdapter == null) {
            GroupMemberAdapter groupMemberAdapter2 = new GroupMemberAdapter(this, this.mMemberInfo.getMemberList());
            this.mGroupMemberAdatper = groupMemberAdapter2;
            this.lvNoteThrumb.setAdapter((ListAdapter) groupMemberAdapter2);
            return;
        }
        groupMemberAdapter.refresh(this.mMemberInfo.getMemberList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startJoinGroup() {
        this.uniqueId = Build.SERIAL;
        this.pool = Executors.newFixedThreadPool(10);
        MulticastRecvThread multicastRecvThread = new MulticastRecvThread(SyncWriteConfig.getSYNC_WRITE_HOST(), SyncWriteConfig.SYNC_WRITE_PORT);
        this.mRecvThread = multicastRecvThread;
        multicastRecvThread.setOnHandViewChangeListener(this);
        this.mRecvThread.start();
        this.mView.setOnDrawListener(new InkView.OnDrawListener() { // from class: com.mohen.edu.main.sync.write.NewWriteActivity.2
            @Override // com.mohen.ink.InkView.OnDrawListener
            public void down() {
            }

            @Override // com.mohen.ink.InkView.OnDrawListener
            public void move() {
            }

            @Override // com.mohen.ink.InkView.OnDrawListener
            public void end(boolean z) {
                Message message = new Message();
                message.what = 2;
                message.obj = Boolean.valueOf(z);
                NewWriteActivity.this.handler.sendMessage(message);
            }
        });
        this.handler.sendEmptyMessageDelayed(1, 800L);
    }

    private void initGroupInfo() {
        parentToast("正在获取小组信息...");
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("Group"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getMyGroup"));
        serviceIntent.putExtra("key", Configure.transferUrl(getMyInfo().getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 85);
        bindService(serviceIntent, this.conn, 1);
    }

    @Override // com.mohen.edu.main.sync.write.MulticastRecvThread.OnHandViewChangeListener
    public void update(byte[] bArr) {
        Log.d("johnson", "update ~");
        FileUtil.saveByteToFile(bArr, "/sdcard/receive.txt");
        doParse(bArr);
    }

    private void doParse(byte[] bArr) {
        int iBytesToInt = ByteUtil.bytesToInt(bArr, 5);
        if (this.uniqueId.equals(new String(bArr, 9, iBytesToInt))) {
            return;
        }
        int iBytesToInt2 = ByteUtil.bytesToInt(bArr, iBytesToInt + 9);
        Log.d("johnson", "flag is " + iBytesToInt2);
        if (iBytesToInt2 == 0) {
            parserData(bArr, iBytesToInt, false);
            return;
        }
        if (iBytesToInt2 == 2) {
            parserData(bArr, iBytesToInt, true);
        } else {
            if (iBytesToInt2 != 3) {
                return;
            }
            Log.d("johnson", "doParse update is clear cmd");
            this.mView.clear();
        }
    }

    private void parserData(byte[] bArr, int i, boolean z) {
        if (bArr[0] == 0) {
            int i2 = i + 9 + 4;
            int iBytesToInt = ByteUtil.bytesToInt(bArr, i2);
            byte[] bArr2 = new byte[iBytesToInt];
            System.arraycopy(bArr, i2 + 4, bArr2, 0, iBytesToInt);
            byte[] bArr3 = new byte[2];
            System.arraycopy(bArr, 3, bArr3, 0, 2);
            this.partDataList.add(new PartDataUnit(ByteUtil.bytesToInt(bArr3), bArr2));
            return;
        }
        if (bArr[0] == 1) {
            int i3 = i + 9 + 4;
            int iBytesToInt2 = ByteUtil.bytesToInt(bArr, i3);
            byte[] bArr4 = new byte[iBytesToInt2];
            System.arraycopy(bArr, i3 + 4, bArr4, 0, iBytesToInt2);
            byte[] bArr5 = new byte[2];
            System.arraycopy(bArr, 3, bArr5, 0, 2);
            this.partDataList.add(new PartDataUnit(ByteUtil.bytesToInt(bArr5), bArr4));
            byte[] bArr6 = new byte[2];
            System.arraycopy(bArr, 1, bArr6, 0, 2);
            if (this.partDataList.size() == ByteUtil.bytesToInt(bArr6)) {
                refreshWriteView(z);
            } else {
                this.partDataList.clear();
            }
        }
    }

    private void refreshWriteView(boolean z) {
        int length = 0;
        for (int i = 0; i < this.partDataList.size(); i++) {
            length += this.partDataList.get(i).getData().length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i2 = 0; i2 < this.partDataList.size(); i2++) {
            for (int i3 = 0; i3 < this.partDataList.size(); i3++) {
                if (this.partDataList.get(i3).getOrder() == i2) {
                    System.arraycopy(this.partDataList.get(i3).getData(), 0, bArr, length2, this.partDataList.get(i3).getData().length);
                    length2 += this.partDataList.get(i3).getData().length;
                }
            }
        }
        this.partDataList.clear();
        Message message = new Message();
        message.what = 0;
        message.obj = new RefreshEntity(bArr, z);
        this.handler.sendMessage(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateView(byte[] bArr, boolean z) {
        try {
            this.mView.load(bArr);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void newPackDatagram(byte[] bArr, byte[] bArr2) {
        int length;
        byte[] bArr3;
        int i;
        byte[] bytes = this.uniqueId.getBytes();
        if (bArr2 != null) {
            int length2 = bytes.length + 9 + 4 + 4 + bArr2.length;
            int i2 = _MAX_LENGTH;
            if (length2 > _MAX_LENGTH) {
                if (bArr2.length % (_MAX_LENGTH - (((bytes.length + 9) + 4) + 4)) == 0) {
                    length = bArr2.length / (_MAX_LENGTH - (((bytes.length + 9) + 4) + 4));
                } else {
                    length = (bArr2.length / (_MAX_LENGTH - (((bytes.length + 9) + 4) + 4))) + 1;
                }
                int i3 = 0;
                while (i3 < length) {
                    if (i3 == 0) {
                        if (bArr2.length < i2 - (((bytes.length + 9) + 4) + 4)) {
                            sendSingleData(bArr, bArr2, bytes);
                            return;
                        }
                        int length3 = i2 - (((bytes.length + 9) + 4) + 4);
                        bArr3 = new byte[i2];
                        bArr3[0] = 0;
                        byte[] bArrTwoLengthIntToByte = ByteUtil.twoLengthIntToByte(length);
                        byte[] bArrTwoLengthIntToByte2 = ByteUtil.twoLengthIntToByte(i3);
                        byte[] bArrIntToByte = ByteUtil.intToByte(bytes.length);
                        byte[] bArrIntToByte2 = ByteUtil.intToByte(length3);
                        byte[] bArr4 = new byte[length3];
                        System.arraycopy(bArr2, 0, bArr4, 0, length3);
                        System.arraycopy(bArrTwoLengthIntToByte, 0, bArr3, 1, bArrTwoLengthIntToByte.length);
                        System.arraycopy(bArrTwoLengthIntToByte2, 0, bArr3, 3, bArrTwoLengthIntToByte2.length);
                        System.arraycopy(bArrIntToByte, 0, bArr3, 5, bArrIntToByte.length);
                        System.arraycopy(bytes, 0, bArr3, bArrIntToByte.length + 5, bytes.length);
                        System.arraycopy(bArr, 0, bArr3, bArrIntToByte.length + 5 + bytes.length, bArr.length);
                        System.arraycopy(bArrIntToByte2, 0, bArr3, bArrIntToByte.length + 5 + bytes.length + bArr.length, bArrIntToByte2.length);
                        System.arraycopy(bArr4, 0, bArr3, bArrIntToByte.length + 5 + bytes.length + bArr.length + bArrIntToByte2.length, length3);
                    } else {
                        if (i3 == length - 1) {
                            int length4 = bArr2.length % (_MAX_LENGTH - (((bytes.length + 9) + 4) + 4));
                            bArr3 = new byte[bytes.length + 9 + 4 + 4 + length4];
                            bArr3[0] = 1;
                            byte[] bArrTwoLengthIntToByte3 = ByteUtil.twoLengthIntToByte(length);
                            byte[] bArrTwoLengthIntToByte4 = ByteUtil.twoLengthIntToByte(i3);
                            byte[] bArrIntToByte3 = ByteUtil.intToByte(bytes.length);
                            byte[] bArrIntToByte4 = ByteUtil.intToByte(length4);
                            byte[] bArr5 = new byte[length4];
                            System.arraycopy(bArr2, bArr2.length - length4, bArr5, 0, length4);
                            System.arraycopy(bArrTwoLengthIntToByte3, 0, bArr3, 1, bArrTwoLengthIntToByte3.length);
                            System.arraycopy(bArrTwoLengthIntToByte4, 0, bArr3, 3, bArrTwoLengthIntToByte4.length);
                            System.arraycopy(bArrIntToByte3, 0, bArr3, 5, bArrIntToByte3.length);
                            System.arraycopy(bytes, 0, bArr3, bArrIntToByte3.length + 5, bytes.length);
                            System.arraycopy(bArr, 0, bArr3, bArrIntToByte3.length + 5 + bytes.length, bArr.length);
                            System.arraycopy(bArrIntToByte4, 0, bArr3, bArrIntToByte3.length + 5 + bytes.length + bArr.length, bArrIntToByte4.length);
                            System.arraycopy(bArr5, 0, bArr3, bArrIntToByte3.length + 5 + bytes.length + bArr.length + bArrIntToByte4.length, length4);
                        } else {
                            int length5 = _MAX_LENGTH - (((bytes.length + 9) + 4) + 4);
                            bArr3 = new byte[_MAX_LENGTH];
                            bArr3[0] = 0;
                            byte[] bArrTwoLengthIntToByte5 = ByteUtil.twoLengthIntToByte(length);
                            byte[] bArrTwoLengthIntToByte6 = ByteUtil.twoLengthIntToByte(i3);
                            byte[] bArrIntToByte5 = ByteUtil.intToByte(bytes.length);
                            byte[] bArrIntToByte6 = ByteUtil.intToByte(length5);
                            byte[] bArr6 = new byte[length5];
                            int length6 = bytes.length + 9 + 4 + 4;
                            i = _MAX_LENGTH;
                            System.arraycopy(bArr2, (_MAX_LENGTH - length6) * i3, bArr6, 0, length5);
                            System.arraycopy(bArrTwoLengthIntToByte5, 0, bArr3, 1, bArrTwoLengthIntToByte5.length);
                            System.arraycopy(bArrTwoLengthIntToByte6, 0, bArr3, 3, bArrTwoLengthIntToByte6.length);
                            System.arraycopy(bArrIntToByte5, 0, bArr3, 5, bArrIntToByte5.length);
                            System.arraycopy(bytes, 0, bArr3, bArrIntToByte5.length + 5, bytes.length);
                            System.arraycopy(bArr, 0, bArr3, bArrIntToByte5.length + 5 + bytes.length, bArr.length);
                            System.arraycopy(bArrIntToByte6, 0, bArr3, bArrIntToByte5.length + 5 + bytes.length + bArr.length, bArrIntToByte6.length);
                            System.arraycopy(bArr6, 0, bArr3, bArrIntToByte5.length + 5 + bytes.length + bArr.length + bArrIntToByte6.length, length5);
                        }
                        sendData(bArr3);
                        i3++;
                        i2 = i;
                    }
                    i = _MAX_LENGTH;
                    sendData(bArr3);
                    i3++;
                    i2 = i;
                }
                return;
            }
            sendSingleData(bArr, bArr2, bytes);
        }
    }

    private void sendSingleData(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = new byte[bArr3.length + 9 + 4 + 4 + bArr2.length];
        bArr4[0] = 1;
        byte[] bArrIntToByte = ByteUtil.intToByte(bArr3.length);
        byte[] bArrIntToByte2 = ByteUtil.intToByte(bArr2.length);
        System.arraycopy(new byte[]{0, 1}, 0, bArr4, 1, 2);
        System.arraycopy(new byte[]{0, 0}, 0, bArr4, 3, 2);
        System.arraycopy(bArrIntToByte, 0, bArr4, 5, bArrIntToByte.length);
        System.arraycopy(bArr3, 0, bArr4, bArrIntToByte.length + 5, bArr3.length);
        System.arraycopy(bArr, 0, bArr4, bArrIntToByte.length + 5 + bArr3.length, bArr.length);
        System.arraycopy(bArrIntToByte2, 0, bArr4, bArrIntToByte.length + 5 + bArr3.length + bArr.length, bArrIntToByte2.length);
        System.arraycopy(bArr2, 0, bArr4, bArrIntToByte.length + 5 + bArr3.length + bArr.length + bArrIntToByte2.length, bArr2.length);
        sendData(bArr4);
    }

    private void sendData(byte[] bArr) {
        Log.d("johnson", "will send data ~");
        FileUtil.saveByteToFile(bArr, "/sdcard/send.txt");
        try {
            this.pool.execute(new MulticastSendThread(SyncWriteConfig.getSYNC_WRITE_HOST(), SyncWriteConfig.SYNC_WRITE_PORT, bArr));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    class PartDataUnit {
        byte[] data;
        int order;

        public PartDataUnit(int i, byte[] bArr) {
            this.order = i;
            this.data = bArr;
        }

        public int getOrder() {
            return this.order;
        }

        public void setOrder(int i) {
            this.order = i;
        }

        public byte[] getData() {
            return this.data;
        }

        public void setData(byte[] bArr) {
            this.data = bArr;
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.ivNoteClear) {
            this.mView.clear();
            return;
        }
        if (view.getId() == R.id.ivNotePenAdjust) {
            if (this.ivPenSettings.isSelected()) {
                return;
            }
            this.ivPenSettings.setSelected(true);
            this.penSettingsParent.initFontView(this.fontAttr);
            this.penSettingsWindow.showAtLocation(view, 53, 5, 72);
            return;
        }
        if (view.getId() == R.id.ivNoteThrumbOperation) {
            if (this.isNoteThrumbExpand) {
                hide();
                return;
            } else {
                this.mGroupMemberAdatper.refresh(this.mMemberInfo.getMemberList());
                expand();
                return;
            }
        }
        if (view.getId() == R.id.ivRefresh) {
            initGroupInfo();
            this.ivRefresh.setVisibility(8);
            return;
        }
        if (view.getId() == R.id.ivNoteBack) {
            finish();
            return;
        }
        if (view.getId() == R.id.btnSwitchPen) {
            InkView.setMode(InkInputMode.INKING);
            return;
        }
        if (view.getId() == R.id.btnSwitchEraser) {
            InkView.setMode(InkInputMode.ERASING);
            return;
        }
        if (view.getId() == R.id.btnSave) {
            this.mView.save("/sdcard/stroke");
            return;
        }
        if (view.getId() == R.id.btnLoad) {
            try {
                this.mView.load("/sdcard/stroke");
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (view.getId() == R.id.btnOnlyWrite) {
            this.mView.setStrokeWidth(5.0f);
            return;
        }
        if (view.getId() == R.id.btnOnlyReceive) {
            this.mView.setStrokeWidth(10.0f);
            return;
        }
        if (view.getId() == R.id.btnClear) {
            this.mView.clear();
            return;
        }
        if (view.getId() == R.id.btnShowMe || view.getId() == R.id.btnReback) {
            return;
        }
        if (view.getId() == R.id.btnThrumb) {
            this.mView.saveThumb("/sdcard/thrumb.png");
            return;
        }
        if (view.getId() == R.id.btnBlack) {
            this.mView.setStrokeColor(-16777216);
            return;
        }
        if (view.getId() == R.id.btnRed) {
            this.mView.setStrokeColor(SupportMenu.CATEGORY_MASK);
        } else if (view.getId() == R.id.btnBlue) {
            this.mView.setStrokeColor(-16776961);
        } else {
            view.getId();
        }
    }

    private void expand() {
        this.mAnimHelper.expandAnimation(this.rlNoteThrumbLayout, this.rlNoteThrumbLayoutActual);
        this.isNoteThrumbExpand = true;
    }

    private void hide() {
        this.mAnimHelper.hideAnimation(this.rlNoteThrumbLayout, this.rlNoteThrumbLayoutActual);
        this.isNoteThrumbExpand = false;
    }

    public void initSelectPenWindow() {
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.note_pen_adjust_view_layout, (ViewGroup) null);
        this.penSettingsWindow = new PopupWindow(viewInflate, TIFFConstants.TIFFTAG_TILEOFFSETS, 274);
        this.penSettingsParent = (NotePenSettingsView) viewInflate.findViewById(R.id.fsv_root);
        this.penSettingsWindow.setTouchable(true);
        this.penSettingsWindow.setOutsideTouchable(true);
        this.penSettingsWindow.setBackgroundDrawable(new BitmapDrawable(getResources(), (Bitmap) null));
        this.penSettingsWindow.setAnimationStyle(R.style.note_pen_select_animation);
        this.penSettingsWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.mohen.edu.main.sync.write.NewWriteActivity.3
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                NewWriteActivity.this.ivPenSettings.setSelected(false);
                NewWriteActivity newWriteActivity = NewWriteActivity.this;
                newWriteActivity.fontAttr = newWriteActivity.penSettingsParent.getFontAttr();
                NewWriteActivity.this.mView.setStrokeColor(NewWriteActivity.this.fontAttr.getColor());
                NewWriteActivity.this.mView.setStrokeWidth(NewWriteActivity.this.fontAttr.getThickness());
            }
        });
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override // com.mohen.edu.main.note.AnimationHelper.NoteThrumbListener
    public void expandStart() {
        this.rlNoteThrumbLayoutActual.setVisibility(8);
    }

    @Override // com.mohen.edu.main.note.AnimationHelper.NoteThrumbListener
    public void expandFinish() {
        this.rlNoteThrumbLayoutActual.setVisibility(0);
        if (this.mMemberInfo.getGroupOrder() > 9) {
            this.tvGroupOrder.setTextSize(15.0f);
        } else {
            this.tvGroupOrder.setTextSize(17.0f);
        }
        this.tvGroupOrder.setText(this.mMemberInfo.getGroupOrder() + "");
        this.tvGroupName.setText(this.mMemberInfo.getGroupName());
        this.rlNoteThrumbLayout.setVisibility(8);
        this.ivNoteThrumbExpand.setImageResource(R.drawable.group_member_expand);
    }

    @Override // com.mohen.edu.main.note.AnimationHelper.NoteThrumbListener
    public void hideStart() {
        this.rlNoteThrumbLayoutActual.setVisibility(8);
        this.rlNoteThrumbLayout.setVisibility(0);
    }

    @Override // com.mohen.edu.main.note.AnimationHelper.NoteThrumbListener
    public void hideFinish() {
        this.ivNoteThrumbHide.setImageResource(R.drawable.group_member_expand);
    }

    private void hideAllBar() {
        if (Build.VERSION.SDK_INT >= 19) {
            getWindow().getDecorView().setSystemUiVisibility(5126);
        } else {
            getWindow().getDecorView().setSystemUiVisibility(1030);
        }
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i) {
        if (i == R.id.rbBlackPen) {
            if (MoHenApplication.moHenSelf.getFunctionSupportCapClean()) {
                this.cfgWorkspace.setWiserSolid(false);
            }
            InkView.setMode(InkInputMode.INKING);
        } else if (i == R.id.rbWiper) {
            if (MoHenApplication.moHenSelf.getFunctionSupportCapClean()) {
                this.cfgWorkspace.setWiserSolid(true);
            }
            InkView.setMode(InkInputMode.ERASING);
        }
    }
}
