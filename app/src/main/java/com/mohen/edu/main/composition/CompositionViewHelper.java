package com.mohen.edu.main.composition;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import android.widget.Toast;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.core.ServerFileProcessor;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewCompositionPage;
import com.mohen.edu.main.database.entity.NoteContentParser;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.CdnUtils;
import com.mohen.edu.main.util.Logger;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.RichFile;
import com.mohen.edu.main.util.ToolsUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CompositionViewHelper implements ServerFileProcessor.ServerFileListener {
    private String dataId;
    private String dataName;
    private String dataUUID;
    private IHttpService iHttpService;
    private CompositionViewCallback mCallback;
    private Context mContext;
    private DbManager mManager;
    private String userId;
    private String userKey;
    private List<NewCompositionPage> pages = new ArrayList();
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.composition.CompositionViewHelper.2
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            CompositionViewHelper.this.iHttpService = null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                CompositionViewHelper.this.mContext.unbindService(CompositionViewHelper.this.conn);
            }
            CompositionViewHelper.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                CompositionViewHelper.this.iHttpService.registorCallback(CompositionViewHelper.this.iCallback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    };
    private ICallback.Stub iCallback = new ICallback.Stub() { // from class: com.mohen.edu.main.composition.CompositionViewHelper.3
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
            Logger.debug("login onstart");
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i != 64) {
                return;
            }
            CompositionViewHelper.this.mCallback.viewCheckSuccess(CompositionViewHelper.this.dataId, CompositionViewHelper.this.dataUUID, CompositionViewHelper.this.dataName);
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i != 64) {
                return;
            }
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    String string = jSONObject.getString("_id");
                    String string2 = jSONObject.getString("uuid");
                    String string3 = jSONObject.getString("MD5");
                    NewCompositionPage newCompositionPage = new NewCompositionPage();
                    newCompositionPage.setNoteId(CompositionViewHelper.this.dataUUID);
                    newCompositionPage.setId(string);
                    newCompositionPage.setLocalCreateTime("");
                    newCompositionPage.setMd5(string3);
                    newCompositionPage.setName(CompositionViewHelper.this.mManager.getCompositionDataName(string2, MoHenApplication.moHenSelf.getMyInfo().getUserId()));
                    newCompositionPage.setPreviousId("");
                    newCompositionPage.setSync(1);
                    newCompositionPage.setSyncCreateTime(jSONObject.getString("updateDate"));
                    newCompositionPage.setUid(CompositionViewHelper.this.userId);
                    newCompositionPage.setUuid(string2);
                    newCompositionPage.setBackground(0);
                    if (!CompositionViewHelper.this.mManager.isCompositionPageExist(string2, CompositionViewHelper.this.userId)) {
                        CompositionViewHelper.this.mManager.insertOneCompositionPage(newCompositionPage);
                    }
                    CompositionViewHelper.this.pages.add(newCompositionPage);
                }
                CompositionViewHelper.this.checkCompositionFile();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    public interface CompositionViewCallback {
        void viewCheckFail(String str, String str2, String str3);

        void viewCheckSuccess(String str, String str2, String str3);
    }

    public CompositionViewHelper(Context context, String str, String str2, String str3, String str4, String str5) {
        this.mContext = context;
        this.userKey = str;
        this.userId = str2;
        this.dataId = str3;
        this.dataUUID = str4;
        this.dataName = str5;
        this.mManager = DbManager.getInstance(context);
    }

    public void setCompositionViewCallback(CompositionViewCallback compositionViewCallback) {
        this.mCallback = compositionViewCallback;
    }

    public void initCompositionPage() {
        if (ToolsUtil.networkIsAvaliable(this.mContext)) {
            if (this.dataId.equals("")) {
                String compositionDataId = this.mManager.getCompositionDataId(this.dataUUID, MoHenApplication.moHenSelf.getMyInfo().getUserId());
                this.dataId = compositionDataId;
                if (compositionDataId.equals("")) {
                    this.mCallback.viewCheckFail(this.dataId, this.dataUUID, this.dataName);
                    return;
                } else {
                    getCompositionSyncPages();
                    return;
                }
            }
            getCompositionSyncPages();
            return;
        }
        this.mCallback.viewCheckFail(this.dataId, this.dataUUID, this.dataName);
    }

    private void getCompositionSyncPages() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("MySpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getPages"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userKey));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("id", this.dataId);
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 64);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkCompositionFile() {
        if (this.pages.size() == 0) {
            this.mCallback.viewCheckSuccess(this.dataId, this.dataUUID, this.dataName);
            return;
        }
        for (final int i = 0; i < this.pages.size(); i++) {
            String str = Configure.COMPOSITION_METE + this.pages.get(i).getUuid() + NoteContentParser._FORMAT_PART_ALL;
            if (!new File(str).exists()) {
                if (CdnUtils.isUseOldDownload()) {
                    ServerFileProcessor.loadCompositionPageFile(this, getDownloadFileUrl(this.pages.get(i).getId(), this.userKey), this.pages.get(i).getMd5(), this.pages.get(i).getUuid(), this.pages.get(i).getUuid(), 0);
                } else {
                    CdnUtils.getSyncPhotoUrl(this.pages.get(i).getId(), this.userKey, false, new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.composition.CompositionViewHelper.1
                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlSuccess(String str2) {
                            CompositionViewHelper compositionViewHelper = CompositionViewHelper.this;
                            ServerFileProcessor.loadCompositionPageFile(compositionViewHelper, str2, ((NewCompositionPage) compositionViewHelper.pages.get(i)).getMd5(), ((NewCompositionPage) CompositionViewHelper.this.pages.get(i)).getUuid(), ((NewCompositionPage) CompositionViewHelper.this.pages.get(i)).getUuid(), 0);
                        }

                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlFail(final String str2) {
                            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.composition.CompositionViewHelper.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    Toast.makeText(CompositionViewHelper.this.mContext, str2, 0).show();
                                }
                            });
                        }
                    });
                }
            } else {
                if (this.mManager.isCompositionPageSync(this.pages.get(i).getUuid(), this.pages.get(i).getUid())) {
                    String strDecodeFile = new RichFile().DecodeFile(str, Configure.COMPOSITION_METE);
                    Log.d("johnson", "path cfg is " + strDecodeFile);
                    parserFileCFG(strDecodeFile, this.pages.get(i).getUuid());
                }
                if (i == this.pages.size() - 1) {
                    this.mCallback.viewCheckSuccess(this.dataId, this.dataUUID, this.dataName);
                }
            }
        }
    }

    public String getDownloadFileUrl(String str, String str2) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", Configure.transferUrl("MySpace"));
        requestParams.put("mode", Configure.transferUrl("download"));
        requestParams.put("key", Configure.transferUrl(str2));
        requestParams.put("rid", Configure.transferUrl(Configure.getRandomString()));
        requestParams.put("id", Configure.transferUrl(str));
        return ImportantUrl.getActualAddressPreURL() + "?" + requestParams.toString();
    }

    @Override // com.mohen.edu.main.core.ServerFileProcessor.ServerFileListener
    public void loadSuccess(int i, int i2, String str, Object obj, int i3) {
        String str2 = (String) obj;
        String strDecodeFile = new RichFile().DecodeFile(Configure.COMPOSITION_METE + str2 + NoteContentParser._FORMAT_PART_ALL, Configure.COMPOSITION_METE);
        parserFileCFG(strDecodeFile, str2);
        Log.d("johnson", "loadSuccess cfg is " + strDecodeFile);
        for (int i4 = 0; i4 < this.pages.size(); i4++) {
            List<NewCompositionPage> list = this.pages;
            if (str2.equals(list.get(list.size() - 1).getUuid())) {
                this.mCallback.viewCheckSuccess(this.dataId, this.dataUUID, this.dataName);
            }
        }
    }

    @Override // com.mohen.edu.main.core.ServerFileProcessor.ServerFileListener
    public void loadFail(int i, int i2, String str, Object obj, int i3) {
        this.mCallback.viewCheckFail(this.dataId, this.dataUUID, this.dataName);
    }

    private void parserFileCFG(String str, String str2) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                if (jSONArray.getJSONObject(i).getString("name").endsWith(NoteContentParser._FORMAT_PART_BACKGROUND)) {
                    this.mManager.updateOneCompositionPageBackgroundSign(1, str2, MoHenApplication.moHenSelf.getMyInfo().getUserId());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
