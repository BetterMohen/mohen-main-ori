package com.mohen.edu.main.timer;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.widget.Toast;
import com.alibaba.fastjson.JSONObject;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.client.MoHenHttpClient;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewPhoto;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.CdnUtils;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.MD5Utils;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class SyncPhotoTimer {
    private NewPhoto curSubmitPhoto;
    private Context mContext;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.timer.SyncPhotoTimer.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            Toast.makeText(SyncPhotoTimer.this.mContext, "帐号验证错误，请重新登录", 1).show();
        }
    };
    private DbManager mManager;
    private Task mTask;
    private String rootId;
    private Timer timer;

    public void init(Context context) {
        Log.d("johnson", "SyncPhotoTimer init");
        this.timer = new Timer();
        this.mTask = new Task();
        this.mContext = context;
        this.mManager = DbManager.getInstance(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getSubmitRoot() {
        Log.d("johnson", "SyncPhotoTimer getSubmitRoot");
        UserInfo myInfo = ((BaseActivity) this.mContext).getMyInfo();
        if (myInfo == null) {
            return;
        }
        MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), getSubmitRootParams(myInfo.getUserKey()), new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.timer.SyncPhotoTimer.2
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str, String str2) {
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str, String str2) {
                try {
                    JSONObject object = JSONObject.parseObject(str);
                    int iIntValue = object.getInteger("result").intValue();
                    if (iIntValue == 0) {
                        SyncPhotoTimer.this.rootId = object.getJSONObject("data").getString("_id");
                        SyncPhotoTimer.this.findUnsyncPhoto();
                    } else if (iIntValue == -1 && object.getString("data").equalsIgnoreCase("帐号验证错误，请重新登录")) {
                        SyncPhotoTimer.this.mHandler.sendEmptyMessage(0);
                        MoHenApplication.moHenSelf.executeLogout();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    private RequestParams getSubmitRootParams(String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "MySpace");
        requestParams.put("mode", "getPhotoNoteRoot");
        requestParams.put("key", str);
        requestParams.put("rid", Configure.getRandomString());
        return requestParams;
    }

    class Task extends TimerTask {
        Task() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            SyncPhotoTimer.this.getSubmitRoot();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void findUnsyncPhoto() {
        Log.d("johnson", "findUnsyncPhoto");
        try {
            List<NewPhoto> listQueryUnsyncPhotos = this.mManager.queryUnsyncPhotos(((BaseActivity) this.mContext).getMyInfo().getUserId());
            Log.d("johnson", "get unsync photo size is " + listQueryUnsyncPhotos.size());
            if (listQueryUnsyncPhotos.size() != 0) {
                NewPhoto newPhoto = listQueryUnsyncPhotos.get(0);
                this.curSubmitPhoto = newPhoto;
                submitPhoto(newPhoto);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void submitPhoto(NewPhoto newPhoto) {
        File file = new File(newPhoto.getPath());
        if (file.exists()) {
            byte[] bytesFromFile = FileUtil.getBytesFromFile(file);
            new RequestParams().put("file", (InputStream) new ByteArrayInputStream(bytesFromFile));
            MoHenHttpClient.okHttpPostMimeType(ImportantUrl.getActualAddressPreURL() + "?" + getSubmitPhotoParams(newPhoto), bytesFromFile, file.getName(), "application/octet-stream", new AnonymousClass3(newPhoto));
        }
    }

    /* JADX INFO: renamed from: com.mohen.edu.main.timer.SyncPhotoTimer$3, reason: invalid class name */
    class AnonymousClass3 implements MoHenHttpClient.OkHttpCallBack {
        final /* synthetic */ NewPhoto val$photo;

        AnonymousClass3(NewPhoto newPhoto) {
            this.val$photo = newPhoto;
        }

        @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
        public void onResponse(String str, String str2) {
            try {
                JSONObject object = JSONObject.parseObject(str);
                if (object.getInteger("result").intValue() == 0) {
                    final String string = object.getJSONObject("data").getString("_id");
                    final String string2 = object.getJSONObject("data").getString("createDate");
                    final String string3 = object.getString("_uuid");
                    Log.d("johnson", "uuid is " + string3 + ", photo uuid is " + this.val$photo.getUuid());
                    if (string3.equalsIgnoreCase(this.val$photo.getUuid())) {
                        if (CdnUtils.isUseOldDownload()) {
                            SyncPhotoTimer.this.mManager.refreshNewPhotoAfterSync(string3, 1, string, FileUtil.getFileUrl(string, ((BaseActivity) SyncPhotoTimer.this.mContext).getMyInfo().getUserKey()), string2, ((BaseActivity) SyncPhotoTimer.this.mContext).getMyInfo().getUserId());
                            SyncPhotoTimer.this.curSubmitPhoto = null;
                            SyncPhotoTimer.this.findUnsyncPhoto();
                        } else {
                            CdnUtils.getSyncPhotoUrl(string, ((BaseActivity) SyncPhotoTimer.this.mContext).getMyInfo().getUserKey(), true, new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.timer.SyncPhotoTimer.3.1
                                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                                public void getCdnUrlSuccess(final String str3) {
                                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.timer.SyncPhotoTimer.3.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            SyncPhotoTimer.this.mManager.refreshNewPhotoAfterSync(string3, 1, string, str3, string2, ((BaseActivity) SyncPhotoTimer.this.mContext).getMyInfo().getUserId());
                                            SyncPhotoTimer.this.curSubmitPhoto = null;
                                            SyncPhotoTimer.this.findUnsyncPhoto();
                                        }
                                    });
                                }

                                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                                public void getCdnUrlFail(final String str3) {
                                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.timer.SyncPhotoTimer.3.1.2
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Toast.makeText(MoHenApplication.getContext(), str3, 0).show();
                                        }
                                    });
                                }
                            });
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
        public void onFailure(String str, String str2) {
            Log.d("johnson", "submit photo fail, error is " + str);
        }
    }

    private RequestParams getSubmitPhotoParams(NewPhoto newPhoto) {
        String fileMD5 = new MD5Utils().getFileMD5(newPhoto.getPath());
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "MySpace");
        requestParams.put("mode", "upload");
        requestParams.put("key", ((BaseActivity) this.mContext).getMyInfo().getUserKey());
        requestParams.put("rid", Configure.getRandomString());
        requestParams.put("pid", this.rootId);
        requestParams.put("upload_uuid", newPhoto.getUuid());
        requestParams.put("filename", fileMD5 + ".jpg");
        requestParams.put("MD5", fileMD5);
        requestParams.put("_uuid", newPhoto.getUuid());
        return requestParams;
    }

    public void start(long j) {
        Task task;
        try {
            Timer timer = this.timer;
            if (timer == null || (task = this.mTask) == null) {
                return;
            }
            timer.schedule(task, 0L, j);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stop() {
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
            this.timer = null;
        }
        Task task = this.mTask;
        if (task != null) {
            task.cancel();
            this.mTask = null;
        }
    }
}
