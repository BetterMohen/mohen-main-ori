package com.mohen.edu.main;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.itextpdf.text.pdf.PdfBoolean;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.action.ActionCFG;
import com.mohen.edu.main.action.ActionCollection;
import com.mohen.edu.main.action.ActionEntity;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.bean.PhotoBean;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.core.ServerFileProcessor;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewPhoto;
import com.mohen.edu.main.database.entity.UserAction;
import com.mohen.edu.main.response.JSONDataFlag;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.CdnUtils;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.FileComparator;
import com.mohen.edu.main.util.MD5Utils;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.UpgradeConfig;
import com.mohen.edu.main.util.UriUtils;
import com.mohen.practice.activity.SingleCropImageActivity;
import com.mohen.practice.crop.CropImage;
import com.mohen.practice.crop.CropImageView;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.assist.ImageScaleType;
import com.nostra13.universalimageloader.core.display.RoundedBitmapDisplayer;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SyncPhotoActivity extends BaseActivity implements View.OnClickListener, AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener, ServerFileProcessor.ServerFileListener {
    public static final int _OPERATION_DELETE = 1;
    public static final int _OPERATION_SYNC = 0;
    public static final int _STATUS_LOCAL = 0;
    public static final int _STATUS_SYNC = 1;
    private ImageView btnCancelPhoto;
    private ImageView btnDeletePhoto;
    private ImageView btnSyncPhoto;
    private GridView gvLocalPhotoView;
    private GridView gvSyncPhotoView;
    private IHttpService iHttpService;
    private ImageView ivCameraButton;
    private ImageView ivSwitchLeftOff;
    private ImageView ivSwitchLeftOn;
    private ImageView ivSwitchRightOff;
    private ImageView ivSwitchRightOn;
    private String localUUID;
    private ActionCollection mCollection;
    private SyncPhotoAdapter mLocalPhotoAdapter;
    private DbManager mManager;
    private DisplayImageOptions mOptions;
    private SyncPhotoAdapter mSyncPhotoAdapter;
    private ProgressBar pbProgress;
    private ProgressBar pbSubmitProgress;
    private ProgressBar pbSubmitProgressEyes;
    private List<PhotoBean> photoData;
    private RelativeLayout rlOperationProgressArea;
    private RelativeLayout rlSyncPhotoAll;
    private long startTime;
    private String tempUUID;
    private TextView tvSubmitInfo;
    private String userId;
    private UserInfo userInfo;
    private int curStatus = 0;
    private List<PhotoBean> submitPhotoList = new ArrayList();
    private List<PhotoBean> deletePhotoList = new ArrayList();
    private List<PhotoBean> syncPhotoList = new ArrayList();
    private List<PhotoBean> checkedPhotoList = new ArrayList();
    private String rootID = null;
    private boolean isInit = false;
    private int submitNumber = 0;
    private int progress = 0;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.SyncPhotoActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == -1) {
                SyncPhotoActivity syncPhotoActivity = SyncPhotoActivity.this;
                syncPhotoActivity.parentToast(syncPhotoActivity.getString(R.string.submit_photo_fail));
                SyncPhotoActivity.this.rlOperationProgressArea.setVisibility(8);
                return;
            }
            if (message.what == 0) {
                if (SyncPhotoActivity.this.submitPhotoList.size() == 0) {
                    if (ProtectedEyesUtils.getUIMode() == 0) {
                        SyncPhotoActivity.this.pbSubmitProgress.setProgress(100);
                    } else if (ProtectedEyesUtils.getUIMode() == 1) {
                        SyncPhotoActivity.this.pbSubmitProgressEyes.setProgress(100);
                    }
                    SyncPhotoActivity.this.tvSubmitInfo.setText(SyncPhotoActivity.this.submitNumber + "/" + SyncPhotoActivity.this.submitNumber);
                    SyncPhotoActivity.this.mHandler.sendEmptyMessageDelayed(1, 1000L);
                    return;
                }
                if (ProtectedEyesUtils.getUIMode() == 0) {
                    SyncPhotoActivity.this.pbSubmitProgress.setProgress((SyncPhotoActivity.this.submitNumber - SyncPhotoActivity.this.submitPhotoList.size()) * SyncPhotoActivity.this.progress);
                } else if (ProtectedEyesUtils.getUIMode() == 1) {
                    SyncPhotoActivity.this.pbSubmitProgressEyes.setProgress((SyncPhotoActivity.this.submitNumber - SyncPhotoActivity.this.submitPhotoList.size()) * SyncPhotoActivity.this.progress);
                }
                SyncPhotoActivity.this.tvSubmitInfo.setText((SyncPhotoActivity.this.submitNumber - SyncPhotoActivity.this.submitPhotoList.size()) + "/" + SyncPhotoActivity.this.submitNumber);
                return;
            }
            if (message.what == 1) {
                SyncPhotoActivity syncPhotoActivity2 = SyncPhotoActivity.this;
                syncPhotoActivity2.parentToast(syncPhotoActivity2.getString(R.string.submit_photo_success));
                SyncPhotoActivity.this.rlOperationProgressArea.setVisibility(8);
                SyncPhotoActivity.this.btnSyncPhoto.setEnabled(true);
                return;
            }
            if (message.what == 2) {
                SyncPhotoActivity syncPhotoActivity3 = SyncPhotoActivity.this;
                syncPhotoActivity3.parentToast(syncPhotoActivity3.getString(R.string.load_fail_sync_photo));
            } else if (message.what == 3) {
                SyncPhotoActivity syncPhotoActivity4 = SyncPhotoActivity.this;
                syncPhotoActivity4.parentToast(syncPhotoActivity4.getString(R.string.bitmap_downloading_pls_wait));
            }
        }
    };
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.SyncPhotoActivity.4
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                SyncPhotoActivity syncPhotoActivity = SyncPhotoActivity.this;
                syncPhotoActivity.unbindService(syncPhotoActivity.conn);
            }
            SyncPhotoActivity.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                SyncPhotoActivity.this.iHttpService.registorCallback(SyncPhotoActivity.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            SyncPhotoActivity.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new AnonymousClass5();

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
        return false;
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_submit_photo);
        UserInfo myInfo = getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
        } else {
            initView();
            getSubmitPhotoRoot();
        }
    }

    private void initView() {
        this.mManager = DbManager.getInstance(this);
        this.userId = this.userInfo.getUserId();
        this.rlSyncPhotoAll = (RelativeLayout) findViewById(R.id.rlSyncPhotoAll);
        this.rlOperationProgressArea = (RelativeLayout) findViewById(R.id.rlOperationProgressArea);
        this.pbSubmitProgress = (ProgressBar) findViewById(R.id.pbSubmitProgress);
        this.pbSubmitProgressEyes = (ProgressBar) findViewById(R.id.pbSubmitProgressEyes);
        this.tvSubmitInfo = (TextView) findViewById(R.id.tvSubmitInfo);
        this.gvLocalPhotoView = (GridView) findViewById(R.id.gvLocalPhotoView);
        this.gvSyncPhotoView = (GridView) findViewById(R.id.gvSyncPhotoView);
        this.pbProgress = (ProgressBar) findViewById(R.id.loadingProgress);
        ImageView imageView = (ImageView) findViewById(R.id.ivCameraButton);
        this.ivCameraButton = imageView;
        imageView.setOnClickListener(this);
        this.ivSwitchLeftOn = (ImageView) findViewById(R.id.ivSwtichLeftOn);
        this.ivSwitchLeftOff = (ImageView) findViewById(R.id.ivSwitchLeftOff);
        this.ivSwitchRightOn = (ImageView) findViewById(R.id.ivSwitchRightOn);
        this.ivSwitchRightOff = (ImageView) findViewById(R.id.ivSwitchRightOff);
        this.ivSwitchLeftOff.setOnClickListener(this);
        this.ivSwitchRightOff.setOnClickListener(this);
        ImageView imageView2 = (ImageView) findViewById(R.id.btnSyncPhoto);
        this.btnSyncPhoto = imageView2;
        imageView2.setOnClickListener(this);
        ImageView imageView3 = (ImageView) findViewById(R.id.btnDeletePhoto);
        this.btnDeletePhoto = imageView3;
        imageView3.setOnClickListener(this);
        ImageView imageView4 = (ImageView) findViewById(R.id.btnCancelPhoto);
        this.btnCancelPhoto = imageView4;
        imageView4.setOnClickListener(this);
        initDisplayOptions();
        init();
    }

    private void initDisplayOptions() {
        this.mOptions = new DisplayImageOptions.Builder().showImageOnLoading(R.drawable.photo_submit_default).showImageForEmptyUri(R.drawable.photo_submit_default).showImageOnFail(R.drawable.photo_submit_default).imageScaleType(ImageScaleType.EXACTLY).displayer(new RoundedBitmapDisplayer(2)).cacheInMemory(true).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void init() {
        this.mCollection = ActionCollection.getInstance();
        int i = 1;
        this.ivCameraButton.setEnabled(true);
        this.btnSyncPhoto.setVisibility(0);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.rlSyncPhotoAll.setBackgroundColor(Color.parseColor("#ededed"));
            this.ivCameraButton.setImageResource(R.drawable.camera_button);
            this.btnSyncPhoto.setImageResource(R.drawable.photo_choice_submit_nor);
            this.btnDeletePhoto.setImageResource(R.drawable.photo_choice_delete_nor);
            this.btnCancelPhoto.setImageResource(R.drawable.photo_choice_cancel);
            this.ivSwitchLeftOn.setImageResource(R.drawable.switch_left_on);
            this.ivSwitchLeftOff.setImageResource(R.drawable.switch_left_off);
            this.ivSwitchRightOn.setImageResource(R.drawable.switch_right_on);
            this.ivSwitchRightOff.setImageResource(R.drawable.switch_right_off);
            this.pbSubmitProgress.setVisibility(0);
            this.pbSubmitProgressEyes.setVisibility(8);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.rlSyncPhotoAll.setBackgroundColor(Color.parseColor("#d6d5d1"));
            this.ivCameraButton.setImageResource(R.drawable.camera_button_eyes);
            this.btnSyncPhoto.setImageResource(R.drawable.photo_choice_submit_nor_eyes);
            this.btnDeletePhoto.setImageResource(R.drawable.photo_choice_delete_nor_eyes);
            this.btnCancelPhoto.setImageResource(R.drawable.photo_choice_cancel_eyes);
            this.ivSwitchLeftOn.setImageResource(R.drawable.switch_left_on_eyes);
            this.ivSwitchLeftOff.setImageResource(R.drawable.switch_left_off_eyes);
            this.ivSwitchRightOn.setImageResource(R.drawable.switch_right_on_eyes);
            this.ivSwitchRightOff.setImageResource(R.drawable.switch_right_off_eyes);
            this.pbSubmitProgress.setVisibility(8);
            this.pbSubmitProgressEyes.setVisibility(0);
        }
        this.curStatus = 0;
        this.ivSwitchLeftOn.setVisibility(0);
        this.ivSwitchLeftOff.setVisibility(8);
        this.ivSwitchRightOn.setVisibility(8);
        this.ivSwitchRightOff.setVisibility(0);
        this.gvLocalPhotoView.setVisibility(0);
        this.gvSyncPhotoView.setVisibility(8);
        List<NewPhoto> listQueryAllNewPhoto = this.mManager.queryAllNewPhoto(this.userId);
        ArrayList arrayList = new ArrayList();
        this.photoData = arrayList;
        arrayList.clear();
        int i2 = 0;
        while (i2 < listQueryAllNewPhoto.size()) {
            if (!new File(listQueryAllNewPhoto.get(i2).getPath()).exists()) {
                this.mManager.deleteNewPhotoInfo(listQueryAllNewPhoto.get(i2).getUuid(), MoHenApplication.moHenSelf.getMyInfo().getUserId());
            } else {
                this.photoData.add(new PhotoBean(listQueryAllNewPhoto.get(i2).getPhotoId(), listQueryAllNewPhoto.get(i2).getPath(), false, new File(listQueryAllNewPhoto.get(i2).getPath()), null, null, getFileMD5(listQueryAllNewPhoto.get(i2).getPath()), listQueryAllNewPhoto.get(i2).getUuid(), listQueryAllNewPhoto.get(i2).getSync() == i ? i : 0, listQueryAllNewPhoto.get(i2).getSyncTime()));
            }
            i2++;
            i = 1;
        }
        Collections.sort(this.photoData, new FileComparator());
        SyncPhotoAdapter syncPhotoAdapter = this.mLocalPhotoAdapter;
        if (syncPhotoAdapter == null) {
            this.mLocalPhotoAdapter = new SyncPhotoAdapter(this, this.photoData);
            this.gvLocalPhotoView.setOnItemLongClickListener(this);
            this.gvLocalPhotoView.setAdapter((ListAdapter) this.mLocalPhotoAdapter);
            return;
        }
        syncPhotoAdapter.updateSyncPhoto(this.photoData);
    }

    private void SwitchOn() {
        this.ivCameraButton.setEnabled(true);
        this.btnSyncPhoto.setVisibility(0);
        this.curStatus = 0;
        this.ivSwitchLeftOn.setVisibility(0);
        this.ivSwitchLeftOff.setVisibility(8);
        this.ivSwitchRightOn.setVisibility(8);
        this.ivSwitchRightOff.setVisibility(0);
        this.gvLocalPhotoView.setVisibility(0);
        this.gvSyncPhotoView.setVisibility(8);
        setLocalGridViewData();
    }

    private void SwitchOff() {
        this.ivCameraButton.setEnabled(false);
        this.btnSyncPhoto.setVisibility(8);
        this.curStatus = 1;
        this.ivSwitchLeftOn.setVisibility(8);
        this.ivSwitchLeftOff.setVisibility(0);
        this.ivSwitchRightOn.setVisibility(0);
        this.ivSwitchRightOff.setVisibility(8);
        this.btnDeletePhoto.setEnabled(false);
        this.btnCancelPhoto.setVisibility(8);
        this.gvLocalPhotoView.setVisibility(8);
        this.gvSyncPhotoView.setVisibility(0);
        this.pbProgress.setVisibility(0);
        if (this.rootID == null) {
            getSubmitPhotoRoot();
        } else {
            getSyncPhotoData();
        }
    }

    private void switchOperationProgress() {
        this.rlOperationProgressArea.setVisibility(0);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.pbSubmitProgress.setProgress(0);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.pbSubmitProgressEyes.setProgress(0);
        }
        this.tvSubmitInfo.setText("0/" + this.submitNumber);
        this.progress = 100 / this.submitNumber;
    }

    private void getSubmitPhotoRoot() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("MySpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getPhotoNoteRoot"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 48);
        bindService(serviceIntent, this.conn, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getSyncPhotoData() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("MySpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getChild"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("pid", this.rootID);
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 49);
        bindService(serviceIntent, this.conn, 1);
    }

    private void submitPhotoToServer(PhotoBean photoBean, String str) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("MySpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("upload"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("pid", this.rootID);
        serviceIntent.putExtra("upload_uuid", photoBean.getUuid());
        serviceIntent.putExtra("filename", str + ".jpg");
        serviceIntent.putExtra("MD5", str);
        serviceIntent.putExtra("file", photoBean.getFile().getAbsolutePath());
        serviceIntent.putExtra("_uuid", photoBean.getUuid());
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 50);
        bindService(serviceIntent, this.conn, 1);
    }

    private void deleteSyncPhotoFromServer(String str) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("MySpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("deleteNode"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("ids", Configure.transferUrl(str));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 34);
        bindService(serviceIntent, this.conn, 1);
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.ivCameraButton) {
            this.startTime = System.currentTimeMillis();
            this.btnSyncPhoto.setEnabled(true);
            this.btnDeletePhoto.setEnabled(true);
            if (ProtectedEyesUtils.getUIMode() == 0) {
                this.btnSyncPhoto.setImageResource(R.drawable.photo_choice_submit_nor);
                this.btnDeletePhoto.setImageResource(R.drawable.photo_choice_delete_nor);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                this.btnSyncPhoto.setImageResource(R.drawable.photo_choice_submit_nor_eyes);
                this.btnDeletePhoto.setImageResource(R.drawable.photo_choice_delete_nor_eyes);
            }
            this.mLocalPhotoAdapter.setIsNeedViewCheckBox(false, 1);
            this.mLocalPhotoAdapter.notifyDataSetChanged();
            this.btnCancelPhoto.setVisibility(8);
            this.checkedPhotoList.clear();
            PermissionManager.checkPhotoPermission(this, new PermissionManager.PermissionManagerCallback() { // from class: com.mohen.edu.main.SyncPhotoActivity.2
                @Override // com.mohen.edu.main.util.PermissionManager.PermissionManagerCallback
                public void goOnDirect() {
                    if (DevicesModel.getDeviceStyle() == 43 || DevicesModel.getDeviceStyle() == 48 || DevicesModel.getDeviceStyle() == 49) {
                        SyncPhotoActivity.this.callTakePictureM10();
                    } else {
                        SyncPhotoActivity.this.callTakePicture();
                    }
                }
            });
            return;
        }
        if (view.getId() == R.id.btnDeletePhoto) {
            SyncPhotoAdapter syncPhotoAdapter = this.mSyncPhotoAdapter;
            if (syncPhotoAdapter != null) {
                syncPhotoAdapter.rebackCheckStatus();
            }
            SyncPhotoAdapter syncPhotoAdapter2 = this.mLocalPhotoAdapter;
            if (syncPhotoAdapter2 != null) {
                syncPhotoAdapter2.rebackCheckStatus();
            }
            int i = this.curStatus;
            if (i == 0) {
                if (!isSelectAnyPhoto()) {
                    if (ProtectedEyesUtils.getUIMode() == 0) {
                        this.btnDeletePhoto.setImageResource(R.drawable.photo_choice_delete_sel);
                        this.btnSyncPhoto.setImageResource(R.drawable.photo_choice_submit_nor);
                    } else if (ProtectedEyesUtils.getUIMode() == 1) {
                        this.btnDeletePhoto.setImageResource(R.drawable.photo_choice_delete_sel_eyes);
                        this.btnSyncPhoto.setImageResource(R.drawable.photo_choice_submit_nor_eyes);
                    }
                    this.btnCancelPhoto.setVisibility(0);
                    this.mLocalPhotoAdapter.setIsNeedViewCheckBox(true, 1);
                    this.mLocalPhotoAdapter.notifyDataSetChanged();
                    this.btnSyncPhoto.setEnabled(false);
                    return;
                }
                if (ProtectedEyesUtils.getUIMode() == 0) {
                    this.btnDeletePhoto.setImageResource(R.drawable.photo_choice_delete_nor);
                } else if (ProtectedEyesUtils.getUIMode() == 1) {
                    this.btnDeletePhoto.setImageResource(R.drawable.photo_choice_delete_nor_eyes);
                }
                for (int i2 = 0; i2 < this.checkedPhotoList.size(); i2++) {
                    this.checkedPhotoList.get(i2).getFile().delete();
                    if (this.checkedPhotoList.get(i2).getUuid().equals("")) {
                        this.mManager.deleteNewPhotoById(this.checkedPhotoList.get(i2).getId(), MoHenApplication.moHenSelf.getMyInfo().getUserId());
                    } else {
                        this.mManager.deleteNewPhotoInfo(this.checkedPhotoList.get(i2).getUuid(), MoHenApplication.moHenSelf.getMyInfo().getUserId());
                    }
                }
                this.mLocalPhotoAdapter.setIsNeedViewCheckBox(false, 1);
                setLocalGridViewData();
                this.btnCancelPhoto.setVisibility(8);
                this.checkedPhotoList.clear();
                this.btnSyncPhoto.setEnabled(true);
                return;
            }
            if (i == 1) {
                if (!isSelectAnyPhoto()) {
                    if (ProtectedEyesUtils.getUIMode() == 0) {
                        this.btnDeletePhoto.setImageResource(R.drawable.photo_choice_delete_sel);
                        this.btnSyncPhoto.setImageResource(R.drawable.photo_choice_submit_nor);
                    } else if (ProtectedEyesUtils.getUIMode() == 1) {
                        this.btnDeletePhoto.setImageResource(R.drawable.photo_choice_delete_sel_eyes);
                        this.btnSyncPhoto.setImageResource(R.drawable.photo_choice_submit_nor_eyes);
                    }
                    this.btnCancelPhoto.setVisibility(0);
                    this.mSyncPhotoAdapter.setIsNeedViewCheckBox(true, 1);
                    this.mSyncPhotoAdapter.notifyDataSetChanged();
                    this.btnSyncPhoto.setEnabled(false);
                    return;
                }
                if (ProtectedEyesUtils.getUIMode() == 0) {
                    this.btnDeletePhoto.setImageResource(R.drawable.photo_choice_delete_nor);
                } else if (ProtectedEyesUtils.getUIMode() == 1) {
                    this.btnDeletePhoto.setImageResource(R.drawable.photo_choice_delete_nor_eyes);
                }
                StringBuilder sb = new StringBuilder();
                for (int i3 = 0; i3 < this.checkedPhotoList.size(); i3++) {
                    this.deletePhotoList.add(this.checkedPhotoList.get(i3));
                    if (i3 != this.checkedPhotoList.size() - 1) {
                        sb.append(this.checkedPhotoList.get(i3).getId() + LatexConstant.COMMA);
                    } else {
                        sb.append(this.checkedPhotoList.get(i3).getId());
                    }
                }
                deleteSyncPhotoFromServer(sb.toString());
                this.mSyncPhotoAdapter.setIsNeedViewCheckBox(false, 1);
                setSyncGridViewData();
                this.btnCancelPhoto.setVisibility(8);
                this.checkedPhotoList.clear();
                this.btnSyncPhoto.setEnabled(true);
                return;
            }
            return;
        }
        if (view.getId() == R.id.btnSyncPhoto) {
            SyncPhotoAdapter syncPhotoAdapter3 = this.mSyncPhotoAdapter;
            if (syncPhotoAdapter3 != null) {
                syncPhotoAdapter3.rebackCheckStatus();
            }
            SyncPhotoAdapter syncPhotoAdapter4 = this.mLocalPhotoAdapter;
            if (syncPhotoAdapter4 != null) {
                syncPhotoAdapter4.rebackCheckStatus();
            }
            if (!isSelectAnyPhoto()) {
                if (ProtectedEyesUtils.getUIMode() == 0) {
                    this.btnSyncPhoto.setImageResource(R.drawable.photo_choice_submit_sel);
                    this.btnDeletePhoto.setImageResource(R.drawable.photo_choice_delete_nor);
                } else if (ProtectedEyesUtils.getUIMode() == 1) {
                    this.btnSyncPhoto.setImageResource(R.drawable.photo_choice_submit_sel_eyes);
                    this.btnDeletePhoto.setImageResource(R.drawable.photo_choice_delete_nor_eyes);
                }
                this.btnCancelPhoto.setVisibility(0);
                this.mLocalPhotoAdapter.setIsNeedViewCheckBox(true, 0);
                this.mLocalPhotoAdapter.notifyDataSetChanged();
                this.btnDeletePhoto.setEnabled(false);
                return;
            }
            if (ProtectedEyesUtils.getUIMode() == 0) {
                this.btnSyncPhoto.setImageResource(R.drawable.photo_choice_submit_nor);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                this.btnSyncPhoto.setImageResource(R.drawable.photo_choice_submit_nor_eyes);
            }
            this.submitPhotoList.clear();
            submitCheckedPhoto();
            this.mLocalPhotoAdapter.setIsNeedViewCheckBox(false, 0);
            this.mLocalPhotoAdapter.notifyDataSetChanged();
            this.btnCancelPhoto.setVisibility(8);
            this.checkedPhotoList.clear();
            this.btnDeletePhoto.setEnabled(true);
            this.btnSyncPhoto.setEnabled(false);
            return;
        }
        if (view.getId() == R.id.btnCancelPhoto) {
            int i4 = this.curStatus;
            if (i4 == 0) {
                this.btnSyncPhoto.setEnabled(true);
                this.btnDeletePhoto.setEnabled(true);
                if (ProtectedEyesUtils.getUIMode() == 0) {
                    this.btnSyncPhoto.setImageResource(R.drawable.photo_choice_submit_nor);
                    this.btnDeletePhoto.setImageResource(R.drawable.photo_choice_delete_nor);
                } else if (ProtectedEyesUtils.getUIMode() == 1) {
                    this.btnSyncPhoto.setImageResource(R.drawable.photo_choice_submit_nor_eyes);
                    this.btnDeletePhoto.setImageResource(R.drawable.photo_choice_delete_nor_eyes);
                }
                this.btnCancelPhoto.setVisibility(8);
                this.checkedPhotoList.clear();
                this.mLocalPhotoAdapter.setIsNeedViewCheckBox(false, 1);
                this.mLocalPhotoAdapter.notifyDataSetChanged();
                return;
            }
            if (i4 == 1) {
                this.btnSyncPhoto.setEnabled(true);
                this.btnDeletePhoto.setEnabled(true);
                if (ProtectedEyesUtils.getUIMode() == 0) {
                    this.btnSyncPhoto.setImageResource(R.drawable.photo_choice_submit_nor);
                    this.btnDeletePhoto.setImageResource(R.drawable.photo_choice_delete_nor);
                } else if (ProtectedEyesUtils.getUIMode() == 1) {
                    this.btnSyncPhoto.setImageResource(R.drawable.photo_choice_submit_nor_eyes);
                    this.btnDeletePhoto.setImageResource(R.drawable.photo_choice_delete_nor_eyes);
                }
                this.btnCancelPhoto.setVisibility(8);
                this.checkedPhotoList.clear();
                this.mSyncPhotoAdapter.setIsNeedViewCheckBox(false, 1);
                this.mSyncPhotoAdapter.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (view.getId() == R.id.ivSwitchLeftOff) {
            SwitchOn();
        } else if (view.getId() == R.id.ivSwitchRightOff) {
            SwitchOff();
        }
    }

    private void callHuaWeiTakePicture() {
        this.localUUID = Configure.getRandomString();
        CropImage.activity().setGuidelines(CropImageView.Guidelines.ON).setCropShape(CropImageView.CropShape.RECTANGLE).setCropMenuCropButtonTitle("Done").setRequestedSize(400, 400).setImageCallback(new CropImage.ImageCallback() { // from class: com.mohen.edu.main.SyncPhotoActivity.3
            @Override // com.mohen.practice.crop.CropImage.ImageCallback
            public void setImage(Bitmap bitmap) {
                BitmapUtil.saveBitmap(ContentParser.getLocalPhotoPath(SyncPhotoActivity.this.localUUID), bitmap);
                SyncPhotoActivity.this.achieveCapturePhoto();
            }
        }).start(this, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callTakePicture() {
        Intent intent = new Intent();
        intent.setAction("android.media.action.IMAGE_CAPTURE");
        intent.addCategory("android.intent.category.DEFAULT");
        this.tempUUID = Configure.getRandomString();
        File file = new File(ContentParser.getLocalTempPhotoPath(this.tempUUID));
        Log.d("johnson", "temp file is " + file.getPath());
        if (!file.exists()) {
            file.delete();
        }
        intent.putExtra("output", UriUtils.getUri(this.mContext, intent, file));
        startActivityForResult(intent, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callTakePictureM10() {
        String randomString = Configure.getRandomString();
        this.tempUUID = randomString;
        String localTempPhotoPath = ContentParser.getLocalTempPhotoPath(randomString);
        Intent intent = new Intent(this, (Class<?>) SinglePhotoForM10Activity.class);
        intent.putExtra(JSONDataFlag.JSON_FLAG_FILENAME, localTempPhotoPath);
        intent.putExtra("requestCode", 0);
        startActivityForResult(intent, 0);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (iArr == null || iArr.length == 0 || i != 10002) {
            return;
        }
        if (iArr[0] == -1 && iArr[1] == -1) {
            MoHenApplication.moHenSelf.showToast("用户未授权");
            return;
        }
        if (iArr[0] == 0 && iArr[1] == -1) {
            MoHenApplication.moHenSelf.showToast("用户未授予读写存在空间权限");
            return;
        }
        if (iArr[0] == -1 && iArr[1] == 0) {
            MoHenApplication.moHenSelf.showToast("用户未授予拍照权限");
        } else if (iArr[0] == 0 && iArr[1] == 0) {
            callTakePicture();
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        Log.d("johnson", "photo onActivityResult " + this.tempUUID);
        if (i2 != -1) {
            if (i2 == 0) {
                Log.d("johnson", "onActivityResult RESULT_CANCELED");
                String str = Build.MODEL;
                if (Build.VERSION.RELEASE.equals("4.4.2") && str.equals("GSP57-101-H1200-B005") && i == 1 && intent.getExtras() != null) {
                    achieveCapturePhoto();
                    return;
                }
                return;
            }
            return;
        }
        if (i != 0) {
            if (i == 1) {
                if (intent != null) {
                    achieveCapturePhoto();
                    return;
                }
                return;
            } else {
                if (i == 101) {
                    achieveCapturePhoto();
                    return;
                }
                return;
            }
        }
        if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 37 || DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33 || DevicesModel.getDeviceStyle() == 34 || DevicesModel.getDeviceStyle() == 38 || DevicesModel.getDeviceStyle() == 39 || DevicesModel.getDeviceStyle() == 41 || DevicesModel.getDeviceStyle() == -1 || DevicesModel.getDeviceStyle() == 42 || DevicesModel.getDeviceStyle() == 46 || DevicesModel.getDeviceStyle() == 43 || DevicesModel.getDeviceStyle() == 49 || DevicesModel.getDeviceStyle() == 48) {
            this.localUUID = Configure.getRandomString();
            Intent intent2 = new Intent(this, (Class<?>) SingleCropImageActivity.class);
            intent2.putExtra("path", ContentParser.getLocalTempPhotoPath(this.tempUUID));
            intent2.putExtra("savePath", ContentParser.getLocalPhotoPath(this.localUUID));
            startActivityForResult(intent2, 101);
            return;
        }
        cropImageUri();
    }

    private void cropImageUri() {
        Log.d("johnson", "cropImageUri");
        Intent intent = new Intent("com.android.camera.action.CROP");
        Uri uri = UriUtils.getUri(this.mContext, intent, new File(ContentParser.getLocalTempPhotoPath(this.tempUUID)));
        this.localUUID = Configure.getRandomString();
        Uri uri2 = UriUtils.getUri(this.mContext, intent, new File(ContentParser.getLocalPhotoPath(this.localUUID)));
        intent.setDataAndType(uri, "image/*");
        intent.putExtra("crop", PdfBoolean.TRUE);
        intent.putExtra("scale", true);
        intent.putExtra("output", uri2);
        intent.putExtra("return-data", false);
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        intent.putExtra("noFaceDetection", true);
        if (Build.VERSION.SDK_INT >= 29) {
            this.mContext.grantUriPermission(this.mContext.getPackageName(), uri, 1);
            this.mContext.grantUriPermission(this.mContext.getPackageName(), uri2, 1);
            intent.setFlags(1);
        }
        startActivityForResult(intent, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void achieveCapturePhoto() {
        removeTemp();
        this.mManager.insertNewPhotoRecord(new NewPhoto(Configure.getRandomUUID(), "", this.userId, ContentParser.getLocalPhotoPath(this.localUUID), "", "", new MD5Utils().getFileMD5(ContentParser.getLocalPhotoPath(this.localUUID)), "", 0, Configure.getCurDate() + " " + Configure.getCurTime(), ""));
        setLocalGridViewData();
        ActionEntity actionEntity = new ActionEntity();
        actionEntity.setName(ActionCFG.PhotoType._NAME);
        actionEntity.setV1(1);
        actionEntity.setV2(getSpendTime());
        actionEntity.setType(308);
        actionEntity.setSid(this.mCollection.getCurCourseId());
        actionEntity.setKid(this.mCollection.getCurKnowledgeId());
        actionEntity.setCfg("");
        this.mCollection.addAction(actionEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLocalGridViewData() {
        List<NewPhoto> listQueryAllNewPhoto = this.mManager.queryAllNewPhoto(this.userId);
        this.photoData.clear();
        for (int i = 0; i < listQueryAllNewPhoto.size(); i++) {
            List<PhotoBean> list = this.photoData;
            String photoId = listQueryAllNewPhoto.get(i).getPhotoId();
            String path = listQueryAllNewPhoto.get(i).getPath();
            File file = new File(listQueryAllNewPhoto.get(i).getPath());
            String fileMD5 = getFileMD5(listQueryAllNewPhoto.get(i).getPath());
            String uuid = listQueryAllNewPhoto.get(i).getUuid();
            boolean z = true;
            if (listQueryAllNewPhoto.get(i).getSync() != 1) {
                z = false;
            }
            list.add(new PhotoBean(photoId, path, false, file, null, null, fileMD5, uuid, z, listQueryAllNewPhoto.get(i).getSyncTime()));
        }
        Collections.sort(this.photoData, new FileComparator());
        SyncPhotoAdapter syncPhotoAdapter = this.mLocalPhotoAdapter;
        if (syncPhotoAdapter == null) {
            this.mLocalPhotoAdapter = new SyncPhotoAdapter(this, this.photoData);
            this.gvLocalPhotoView.setOnItemLongClickListener(this);
            this.gvLocalPhotoView.setAdapter((ListAdapter) this.mLocalPhotoAdapter);
            return;
        }
        syncPhotoAdapter.updateSyncPhoto(this.photoData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSyncGridViewData() {
        SyncPhotoAdapter syncPhotoAdapter = this.mSyncPhotoAdapter;
        if (syncPhotoAdapter == null) {
            SyncPhotoAdapter syncPhotoAdapter2 = new SyncPhotoAdapter(this, this.syncPhotoList);
            this.mSyncPhotoAdapter = syncPhotoAdapter2;
            this.gvSyncPhotoView.setAdapter((ListAdapter) syncPhotoAdapter2);
        } else {
            syncPhotoAdapter.updateSyncPhoto(this.syncPhotoList);
        }
        this.btnDeletePhoto.setEnabled(true);
    }

    private boolean isSelectAnyPhoto() {
        return this.checkedPhotoList.size() != 0;
    }

    private void submitCheckedPhoto() {
        if (!isSelectAnyPhoto()) {
            parentToast(getString(R.string.choose_sync_photo));
            return;
        }
        for (int i = 0; i < this.checkedPhotoList.size(); i++) {
            this.submitPhotoList.add(this.checkedPhotoList.get(i));
        }
        this.submitNumber = this.submitPhotoList.size();
        switchOperationProgress();
        executeSubmit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeSubmit() {
        if (this.submitPhotoList.size() != 0) {
            submitPhotoToServer(this.submitPhotoList.get(0), getFileMD5(this.submitPhotoList.get(0)));
        }
    }

    private String getFileMD5(PhotoBean photoBean) {
        return new MD5Utils().getFileMD5(photoBean.getPath());
    }

    private String getFileMD5(String str) {
        return new MD5Utils().getFileMD5(str);
    }

    private void removeTemp() {
        File[] fileArrListFiles = new File(Configure.TEMP_PHOTO_METE).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return;
        }
        for (File file : fileArrListFiles) {
            file.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isLocalIdExist(String str) {
        for (int i = 0; i < this.photoData.size(); i++) {
            if (str.equalsIgnoreCase(this.photoData.get(i).getId())) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        Log.d("johnson", "click onItemClick");
        Intent intent = new Intent();
        intent.setClass(this, ViewSinglePhotoActivity.class);
        int i2 = this.curStatus;
        if (i2 == 0) {
            intent.putExtra("path", this.photoData.get(i).getPath());
            intent.putExtra("url", this.photoData.get(i).getUrl());
            intent.putExtra("status", this.curStatus);
            intent.putExtra("isExist", false);
        } else if (i2 == 1) {
            Log.d("johnson", "click id is " + this.syncPhotoList.get(i).getPath());
            if (isLocalIdExist(this.syncPhotoList.get(i).getId())) {
                intent.putExtra("path", this.mManager.getNewPhotoPathById(this.syncPhotoList.get(i).getId(), MoHenApplication.moHenSelf.getMyInfo().getUserId()));
                intent.putExtra("url", this.syncPhotoList.get(i).getUrl());
                intent.putExtra("status", this.curStatus);
                intent.putExtra("isExist", true);
            } else {
                intent.putExtra("path", this.syncPhotoList.get(i).getPath());
                intent.putExtra("url", this.syncPhotoList.get(i).getUrl());
                intent.putExtra("status", this.curStatus);
                intent.putExtra("isExist", false);
            }
        }
        startActivity(intent);
    }

    class SyncPhotoAdapter extends BaseAdapter implements View.OnClickListener {
        private Context mContext;
        private LayoutInflater mInflater;
        private List<PhotoBean> showPhotoData;
        private boolean isNeedViewCheckBox = false;
        private int operation = 1;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }

        public SyncPhotoAdapter(Context context, List<PhotoBean> list) {
            this.mContext = context;
            this.showPhotoData = list;
        }

        public void updateSyncPhoto(List<PhotoBean> list) {
            this.showPhotoData = list;
            notifyDataSetChanged();
            this.isNeedViewCheckBox = false;
            this.operation = 1;
        }

        public void rebackCheckStatus() {
            for (int i = 0; i < this.showPhotoData.size(); i++) {
                this.showPhotoData.get(i).setChecked(false);
            }
        }

        public void setIsNeedViewCheckBox(boolean z, int i) {
            this.isNeedViewCheckBox = z;
            this.operation = i;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.showPhotoData.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.showPhotoData.get(i);
        }

        @Override // android.widget.Adapter
        public View getView(final int i, View view, ViewGroup viewGroup) {
            ViewHolder viewHolder;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
            this.mInflater = layoutInflaterFrom;
            if (view == null) {
                view = layoutInflaterFrom.inflate(R.layout.sync_photo_adapter_item, (ViewGroup) null);
                viewHolder = new ViewHolder();
                viewHolder.rlPhotoBackground = (RelativeLayout) view.findViewById(R.id.rlPhotoBackground);
                viewHolder.ivPhotoItem = (ImageView) view.findViewById(R.id.ivPhotoItem);
                viewHolder.ivSyncSign = (ImageView) view.findViewById(R.id.ivSyncSign);
                viewHolder.ckCheckSign = (CheckBox) view.findViewById(R.id.ckCheckSign);
                view.setTag(viewHolder);
            } else {
                viewHolder = (ViewHolder) view.getTag();
            }
            if (ProtectedEyesUtils.getUIMode() != 0) {
                if (ProtectedEyesUtils.getUIMode() == 1) {
                    viewHolder.ivSyncSign.setImageResource(R.drawable.photo_sync_sign_eyes);
                    viewHolder.ckCheckSign.setButtonDrawable(R.drawable.photo_checkbox_seletor_eyes);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(0.0f);
                    viewHolder.ivPhotoItem.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
            } else {
                viewHolder.ivSyncSign.setImageResource(R.drawable.photo_sync_sign);
                viewHolder.ckCheckSign.setButtonDrawable(R.drawable.photo_checkbox_seletor);
            }
            if (MoHenApplication.moHenSelf.getFunctionRelatedHardware()) {
                viewHolder.rlPhotoBackground.setBackground(null);
            } else {
                viewHolder.rlPhotoBackground.setBackgroundResource(R.drawable.photo_item_background);
            }
            viewHolder.rlPhotoBackground.setBackgroundResource(R.drawable.photo_item_background);
            if (SyncPhotoActivity.this.curStatus == 0) {
                if (this.showPhotoData.get(i).isSync()) {
                    viewHolder.ivSyncSign.setVisibility(0);
                    if (!this.isNeedViewCheckBox || this.operation == 0) {
                        viewHolder.ckCheckSign.setChecked(false);
                        viewHolder.ckCheckSign.setVisibility(8);
                    } else {
                        viewHolder.ckCheckSign.setVisibility(0);
                        if (this.showPhotoData.get(i).isChecked()) {
                            viewHolder.ckCheckSign.setChecked(true);
                        } else {
                            viewHolder.ckCheckSign.setChecked(false);
                        }
                    }
                } else {
                    viewHolder.ivSyncSign.setVisibility(8);
                    if (this.isNeedViewCheckBox) {
                        viewHolder.ckCheckSign.setVisibility(0);
                        if (this.showPhotoData.get(i).isChecked()) {
                            viewHolder.ckCheckSign.setChecked(true);
                        } else {
                            viewHolder.ckCheckSign.setChecked(false);
                        }
                    } else {
                        viewHolder.ckCheckSign.setChecked(false);
                        viewHolder.ckCheckSign.setVisibility(8);
                    }
                }
                viewHolder.ckCheckSign.setOnClickListener(this);
                ImageLoader.getInstance().displayImage("file://" + this.showPhotoData.get(i).getPath(), viewHolder.ivPhotoItem, SyncPhotoActivity.this.mOptions);
            } else {
                viewHolder.ivSyncSign.setVisibility(8);
                if (this.isNeedViewCheckBox) {
                    viewHolder.ckCheckSign.setVisibility(0);
                    if (this.showPhotoData.get(i).isChecked()) {
                        viewHolder.ckCheckSign.setChecked(true);
                    } else {
                        viewHolder.ckCheckSign.setChecked(false);
                    }
                } else {
                    viewHolder.ckCheckSign.setChecked(false);
                    viewHolder.ckCheckSign.setVisibility(8);
                }
                if (SyncPhotoActivity.this.isLocalIdExist(this.showPhotoData.get(i).getId())) {
                    ImageLoader.getInstance().displayImage("file://" + SyncPhotoActivity.this.mManager.getNewPhotoPathById(this.showPhotoData.get(i).getId(), MoHenApplication.moHenSelf.getMyInfo().getUserId()), viewHolder.ivPhotoItem, SyncPhotoActivity.this.mOptions);
                } else {
                    Log.d("johnson", "showPhoto url is " + this.showPhotoData.get(i).getUrl());
                    ImageLoader.getInstance().displayImage(this.showPhotoData.get(i).getUrl(), viewHolder.ivPhotoItem, SyncPhotoActivity.this.mOptions);
                }
            }
            viewHolder.ivPhotoItem.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.SyncPhotoActivity.SyncPhotoAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Log.d("johnson", "click photo item");
                    if (DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 26) {
                        if (SyncPhotoActivity.this.mManager.getNewPhotoPathById(((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).getId(), MoHenApplication.moHenSelf.getMyInfo().getUserId()).equals("")) {
                            ServerFileProcessor.loadSyncPhoto(SyncPhotoActivity.this, new NewPhoto("", ((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).getId(), SyncPhotoActivity.this.userId, ContentParser.getLocalPhotoPath(Configure.getRandomString()), ((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).getUrl(), ((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).getBigUrl(), ((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).getMd5(), "", 1, "", ((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).getSyncTime()), SyncPhotoActivity.this.userInfo, 0);
                            SyncPhotoActivity.this.mHandler.sendEmptyMessage(3);
                            return;
                        }
                        String newPhotoPathByUuid = ((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).getId().equals("") ? SyncPhotoActivity.this.mManager.getNewPhotoPathByUuid(((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).getUuid(), MoHenApplication.moHenSelf.getMyInfo().getUserId()) : SyncPhotoActivity.this.mManager.getNewPhotoPathById(((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).getId(), MoHenApplication.moHenSelf.getMyInfo().getUserId());
                        Intent intent = new Intent();
                        intent.setClass(SyncPhotoAdapter.this.mContext, ViewPictureActivity.class);
                        intent.putExtra("path", newPhotoPathByUuid);
                        SyncPhotoActivity.this.startActivity(intent);
                        return;
                    }
                    try {
                        Intent intent2 = new Intent(UpgradeConfig._INSTALL_ACTION);
                        intent2.addCategory("android.intent.category.DEFAULT");
                        intent2.addFlags(268435456);
                        if (SyncPhotoActivity.this.mManager.getNewPhotoPathById(((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).getId(), MoHenApplication.moHenSelf.getMyInfo().getUserId()).equals("")) {
                            Log.d("johnson", "will load cloud url is " + ((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).getUrl());
                            ServerFileProcessor.loadSyncPhoto(SyncPhotoActivity.this, new NewPhoto("", ((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).getId(), SyncPhotoActivity.this.userId, ContentParser.getLocalPhotoPath(Configure.getRandomString()), ((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).getUrl(), ((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).getBigUrl(), ((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).getMd5(), "", 1, "", ((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).getSyncTime()), SyncPhotoActivity.this.userInfo, 0);
                            SyncPhotoActivity.this.mHandler.sendEmptyMessage(3);
                            return;
                        }
                        String newPhotoPathByUuid2 = ((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).getId().equals("") ? SyncPhotoActivity.this.mManager.getNewPhotoPathByUuid(((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).getUuid(), MoHenApplication.moHenSelf.getMyInfo().getUserId()) : SyncPhotoActivity.this.mManager.getNewPhotoPathById(((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).getId(), MoHenApplication.moHenSelf.getMyInfo().getUserId());
                        Log.d("johnson", "path is " + newPhotoPathByUuid2);
                        if (DevicesModel.getDeviceStyle() == 42) {
                            Intent intent3 = new Intent();
                            intent3.setClass(SyncPhotoAdapter.this.mContext, ViewPictureActivity.class);
                            intent3.putExtra("path", newPhotoPathByUuid2);
                            SyncPhotoActivity.this.startActivity(intent3);
                            return;
                        }
                        intent2.setDataAndType(UriUtils.getUri(SyncPhotoAdapter.this.mContext, intent2, new File(newPhotoPathByUuid2)), "image/*");
                        SyncPhotoActivity.this.startActivity(intent2);
                    } catch (Exception e) {
                        e.printStackTrace();
                        SyncPhotoActivity.this.parentToast("开启图片预览异常，请确认系统是否安装了打开图片的软件");
                    }
                }
            });
            viewHolder.ckCheckSign.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.SyncPhotoActivity.SyncPhotoAdapter.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    ((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).setChecked(!((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).isChecked());
                    if (SyncPhotoActivity.this.curStatus != 0) {
                        if (SyncPhotoActivity.this.curStatus != 1 || i >= SyncPhotoActivity.this.syncPhotoList.size()) {
                            return;
                        }
                        if (((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).isChecked()) {
                            SyncPhotoActivity.this.checkedPhotoList.add((PhotoBean) SyncPhotoActivity.this.syncPhotoList.get(i));
                            return;
                        } else {
                            SyncPhotoActivity.this.checkedPhotoList.remove(SyncPhotoActivity.this.syncPhotoList.get(i));
                            return;
                        }
                    }
                    if (i < SyncPhotoAdapter.this.showPhotoData.size()) {
                        if (((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i)).isChecked()) {
                            SyncPhotoActivity.this.checkedPhotoList.add((PhotoBean) SyncPhotoAdapter.this.showPhotoData.get(i));
                        } else {
                            SyncPhotoActivity.this.checkedPhotoList.remove(SyncPhotoAdapter.this.showPhotoData.get(i));
                        }
                    }
                }
            });
            return view;
        }

        class ViewHolder {
            private CheckBox ckCheckSign;
            private ImageView ivPhotoItem;
            private ImageView ivSyncSign;
            private RelativeLayout rlPhotoBackground;

            ViewHolder() {
            }
        }
    }

    /* JADX INFO: renamed from: com.mohen.edu.main.SyncPhotoActivity$5, reason: invalid class name */
    class AnonymousClass5 extends ICallback.Stub {
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        AnonymousClass5() {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i != 34) {
                switch (i) {
                    case 48:
                        if (!SyncPhotoActivity.this.isInit) {
                            SyncPhotoActivity.this.isInit = true;
                        } else {
                            Log.d("johnson", "SyncPhoto message is " + str);
                            SyncPhotoActivity.this.gvLocalPhotoView.setVisibility(4);
                            SyncPhotoActivity.this.gvSyncPhotoView.setVisibility(4);
                            SyncPhotoActivity.this.pbProgress.setVisibility(8);
                            SyncPhotoActivity.this.parentToast(SyncPhotoActivity.this.getString(R.string.get_server_photo_sync_root_fail) + LatexConstant.Colon + str);
                        }
                        break;
                    case 49:
                        SyncPhotoActivity.this.gvLocalPhotoView.setVisibility(4);
                        SyncPhotoActivity.this.gvSyncPhotoView.setVisibility(4);
                        SyncPhotoActivity.this.pbProgress.setVisibility(8);
                        SyncPhotoActivity.this.parentToast(SyncPhotoActivity.this.getString(R.string.get_server_sync_photo_list_fail) + LatexConstant.Colon + str);
                        SyncPhotoActivity.this.btnDeletePhoto.setEnabled(true);
                        break;
                    case 50:
                        SyncPhotoActivity.this.btnSyncPhoto.setEnabled(true);
                        SyncPhotoActivity.this.mHandler.sendEmptyMessage(-1);
                        break;
                }
            }
            SyncPhotoActivity.this.deletePhotoList.clear();
            Toast.makeText(SyncPhotoActivity.this, SyncPhotoActivity.this.getString(R.string.photo_delete_fail) + LatexConstant.Colon + str, 0).show();
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            String syncPhotoUrl;
            String syncPhotoUrl2;
            if (i == 34) {
                for (int i2 = 0; i2 < SyncPhotoActivity.this.deletePhotoList.size(); i2++) {
                    Log.d("johnson", "record exist is " + SyncPhotoActivity.this.mManager.isPhotoRecordExist(((PhotoBean) SyncPhotoActivity.this.deletePhotoList.get(i2)).getId(), MoHenApplication.moHenSelf.getMyInfo().getUserId()) + ", id is " + ((PhotoBean) SyncPhotoActivity.this.deletePhotoList.get(i2)).getId());
                    if (SyncPhotoActivity.this.mManager.isPhotoRecordExist(((PhotoBean) SyncPhotoActivity.this.deletePhotoList.get(i2)).getId(), MoHenApplication.moHenSelf.getMyInfo().getUserId())) {
                        Log.d("johnson", "will reback photo info");
                        SyncPhotoActivity.this.mManager.rebackNewPhotoSyncStatus(((PhotoBean) SyncPhotoActivity.this.deletePhotoList.get(i2)).getId(), 0, "", "", MoHenApplication.moHenSelf.getMyInfo().getUserId());
                    }
                    SyncPhotoActivity.this.syncPhotoList.remove(SyncPhotoActivity.this.deletePhotoList.get(i2));
                }
                SyncPhotoActivity.this.deletePhotoList.clear();
                SyncPhotoActivity.this.setSyncGridViewData();
            }
            String str2 = "updateDate";
            try {
                switch (i) {
                    case 48:
                        SyncPhotoActivity.this.rootID = new JSONObject(str).getString("_id");
                        if (!SyncPhotoActivity.this.isInit) {
                            SyncPhotoActivity.this.isInit = true;
                        } else {
                            SyncPhotoActivity.this.getSyncPhotoData();
                        }
                        break;
                    case 49:
                        SyncPhotoActivity.this.syncPhotoList.clear();
                        final JSONArray jSONArray = new JSONArray(str);
                        int i3 = 0;
                        while (i3 < jSONArray.length()) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i3);
                            final String string = jSONObject.getString("_id");
                            final String string2 = jSONObject.getString("MD5");
                            final String string3 = jSONObject.getString("uuid");
                            final String strTranferDateFormat = SyncPhotoActivity.this.tranferDateFormat(jSONObject.getString(str2));
                            jSONObject.getString("fid");
                            if (CdnUtils.isUseOldDownload()) {
                                syncPhotoUrl = SyncPhotoActivity.this.getSyncPhotoUrl(string);
                                SyncPhotoActivity.this.syncPhotoList.add(new PhotoBean(string, null, false, null, syncPhotoUrl, SyncPhotoActivity.this.getBigSyncPhotoUrl(string), string2, string3, true, strTranferDateFormat));
                            } else {
                                final int i4 = i3;
                                CdnUtils.getSyncPhotoAllUrl(string, SyncPhotoActivity.this.userInfo.getUserKey(), new CdnUtils.CdnAllUrlCallback() { // from class: com.mohen.edu.main.SyncPhotoActivity.5.1
                                    @Override // com.mohen.edu.main.util.CdnUtils.CdnAllUrlCallback
                                    public void getCdnAllUrlFail(String str3) {
                                    }

                                    @Override // com.mohen.edu.main.util.CdnUtils.CdnAllUrlCallback
                                    public void getCdnAllUrlSuccess(final String str3, final String str4) {
                                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.SyncPhotoActivity.5.1.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                SyncPhotoActivity.this.syncPhotoList.add(new PhotoBean(string, null, false, null, str3, str4, string2, string3, true, strTranferDateFormat));
                                                if (i4 == jSONArray.length() - 1) {
                                                    SyncPhotoActivity.this.setSyncGridViewData();
                                                }
                                            }
                                        });
                                    }
                                });
                                syncPhotoUrl = null;
                            }
                            Log.d("johnson", "getSyncPhotoUrl 2 url is " + syncPhotoUrl);
                            i3++;
                            str2 = str2;
                        }
                        SyncPhotoActivity.this.gvSyncPhotoView.setVisibility(0);
                        SyncPhotoActivity.this.pbProgress.setVisibility(8);
                        SyncPhotoActivity.this.setSyncGridViewData();
                        break;
                    case 50:
                        Log.d("johnson", "submit photo success " + str);
                        try {
                            JSONObject jSONObject2 = new JSONObject(str);
                            final String string4 = jSONObject2.getString("_uuid");
                            JSONObject jSONObject3 = jSONObject2.getJSONObject("data");
                            final String string5 = jSONObject3.getString("_id");
                            final String strTranferDateFormat2 = SyncPhotoActivity.this.tranferDateFormat(jSONObject3.getString("updateDate"));
                            if (CdnUtils.isUseOldDownload()) {
                                syncPhotoUrl2 = SyncPhotoActivity.this.getSyncPhotoUrl(string5);
                                SyncPhotoActivity.this.getBigSyncPhotoUrl(string5);
                                SyncPhotoActivity.this.mManager.refreshNewPhotoAfterSync(string4, 1, string5, syncPhotoUrl2, strTranferDateFormat2, MoHenApplication.moHenSelf.getMyInfo().getUserId());
                                SyncPhotoActivity.this.setLocalGridViewData();
                            } else {
                                CdnUtils.getSyncPhotoAllUrl(string5, SyncPhotoActivity.this.userInfo.getUserKey(), new CdnUtils.CdnAllUrlCallback() { // from class: com.mohen.edu.main.SyncPhotoActivity.5.2
                                    @Override // com.mohen.edu.main.util.CdnUtils.CdnAllUrlCallback
                                    public void getCdnAllUrlFail(String str3) {
                                    }

                                    @Override // com.mohen.edu.main.util.CdnUtils.CdnAllUrlCallback
                                    public void getCdnAllUrlSuccess(final String str3, String str4) {
                                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.SyncPhotoActivity.5.2.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                SyncPhotoActivity.this.mManager.refreshNewPhotoAfterSync(string4, 1, string5, str3, strTranferDateFormat2, MoHenApplication.moHenSelf.getMyInfo().getUserId());
                                                SyncPhotoActivity.this.setLocalGridViewData();
                                            }
                                        });
                                    }
                                });
                                syncPhotoUrl2 = null;
                            }
                            Log.d("johnson", "getSyncPhotoUrl 1 url is " + syncPhotoUrl2);
                            break;
                        } catch (Exception unused) {
                        }
                        if (SyncPhotoActivity.this.submitPhotoList.size() != 0) {
                            SyncPhotoActivity.this.submitPhotoList.remove(0);
                            SyncPhotoActivity.this.executeSubmit();
                        }
                        SyncPhotoActivity.this.mHandler.sendEmptyMessage(0);
                        break;
                }
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getSyncPhotoUrl(String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", Configure.transferUrl("MySpace"));
        requestParams.put("mode", Configure.transferUrl("download"));
        requestParams.put("key", Configure.transferUrl(this.userInfo.getUserKey()));
        requestParams.put("rid", Configure.transferUrl(Configure.getRandomString()));
        requestParams.put("id", Configure.transferUrl(str));
        requestParams.put("type", Configure.transferUrl("1"));
        return ImportantUrl.getActualAddressPreURL() + "?" + requestParams.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getBigSyncPhotoUrl(String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", Configure.transferUrl("MySpace"));
        requestParams.put("mode", Configure.transferUrl("download"));
        requestParams.put("key", Configure.transferUrl(this.userInfo.getUserKey()));
        requestParams.put("rid", Configure.transferUrl(Configure.getRandomString()));
        requestParams.put("id", Configure.transferUrl(str));
        return ImportantUrl.getActualAddressPreURL() + "?" + requestParams.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String tranferDateFormat(String str) {
        StringBuilder sb = new StringBuilder();
        String[] strArrSplit = str.contains("T") ? str.split("T") : null;
        if (strArrSplit != null) {
            sb.append(strArrSplit[0]);
            sb.append(" ");
            if (strArrSplit[1].length() > 9) {
                sb.append(strArrSplit[1].subSequence(0, 8));
            }
        } else {
            sb.append("");
        }
        return sb.toString();
    }

    public int getSpendTime() {
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.startTime) / 1000);
        if (iCurrentTimeMillis <= 0) {
            return 0;
        }
        return iCurrentTimeMillis;
    }

    @Override // com.mohen.edu.main.core.ServerFileProcessor.ServerFileListener
    public void loadSuccess(int i, int i2, String str, Object obj, int i3) {
        if (i == 0) {
            try {
                if (DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 26) {
                    this.mManager.insertNewPhotoRecord((NewPhoto) obj);
                    Intent intent = new Intent();
                    intent.setClass(this.mContext, ViewPictureActivity.class);
                    intent.putExtra("path", str);
                    startActivity(intent);
                } else {
                    this.mManager.insertNewPhotoRecord((NewPhoto) obj);
                    Intent intent2 = new Intent(UpgradeConfig._INSTALL_ACTION);
                    intent2.addCategory("android.intent.category.DEFAULT");
                    intent2.addFlags(268435456);
                    intent2.setDataAndType(UriUtils.getUri(this.mContext, intent2, new File(str)), "image/*");
                    startActivity(intent2);
                }
            } catch (Exception e) {
                e.printStackTrace();
                parentToast("开启图片预览异常，请确认系统是否安装了打开图片的软件");
            }
        }
    }

    @Override // com.mohen.edu.main.core.ServerFileProcessor.ServerFileListener
    public void loadFail(int i, int i2, String str, Object obj, int i3) {
        this.mHandler.sendEmptyMessage(2);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("time", DateUtil.getCurrentDetailTime());
            ContentValues contentValues = new ContentValues();
            contentValues.put("v1", (Integer) 1);
            contentValues.put("v2", Integer.valueOf(this.spendTime));
            contentValues.put("name", ActionCFG.PhotoType._NAME);
            contentValues.put("type", (Integer) 308);
            contentValues.put("kid", this.kid);
            contentValues.put("sid", this.sid);
            contentValues.put("cfg", jSONObject.toString());
            getContentResolver().insert(UserAction.CONTENT_URI, contentValues);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
