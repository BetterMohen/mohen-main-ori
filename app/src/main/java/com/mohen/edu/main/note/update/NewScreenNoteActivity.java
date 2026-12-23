package com.mohen.edu.main.note.update;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.widget.Toast;
import com.mohen.edu.main.action.ActionEntity;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ServerFileProcessor;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.database.entity.NewNotePage;
import com.mohen.edu.main.database.entity.NoteContentParser;
import com.mohen.edu.main.person.note.PersonNoteHelper;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.CdnUtils;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.MD5Utils;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.RichFile;
import java.io.File;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class NewScreenNoteActivity extends NoteParentActivity {
    private IHttpService iHttpService;
    private PersonNoteHelper mHelper;
    private List<NewNotePage> submitPages;
    private int deletePosition = -1;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.note.update.NewScreenNoteActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1) {
                NewScreenNoteActivity newScreenNoteActivity = NewScreenNoteActivity.this;
                if (!newScreenNoteActivity.isNoteDataExist(newScreenNoteActivity.getCurPage().getUuid())) {
                    new RichFile().DecodeFile(ContentParser.getCaptureNoteTotal(NewScreenNoteActivity.this.getCurPage().getUuid()), Configure.CAPTURE_NOTE_METE);
                }
                NewScreenNoteActivity newScreenNoteActivity2 = NewScreenNoteActivity.this;
                newScreenNoteActivity2.loadPageImage(newScreenNoteActivity2.getCurPage());
                NewScreenNoteActivity newScreenNoteActivity3 = NewScreenNoteActivity.this;
                newScreenNoteActivity3.loadPageLocus(newScreenNoteActivity3.getCurPage());
                return;
            }
            if (message.what == 0) {
                MoHenApplication.moHenSelf.showToast("下载截屏笔记数据失败");
            }
        }
    };
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.note.update.NewScreenNoteActivity.2
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                NewScreenNoteActivity newScreenNoteActivity = NewScreenNoteActivity.this;
                newScreenNoteActivity.unbindService(newScreenNoteActivity.conn);
            }
            NewScreenNoteActivity.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                NewScreenNoteActivity.this.iHttpService.registorCallback(NewScreenNoteActivity.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            NewScreenNoteActivity.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new ICallback.Stub() { // from class: com.mohen.edu.main.note.update.NewScreenNoteActivity.3
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i == 34) {
                NewScreenNoteActivity.this.mNoteThrumbAdatper.deleteFail(NewScreenNoteActivity.this.deletePosition);
                return;
            }
            if (i != 35) {
                return;
            }
            MoHenApplication.moHenSelf.showToast("上传数据失败，下一次使用时一并上传:" + str);
            if (NewScreenNoteActivity.this.exitDialog != null && NewScreenNoteActivity.this.exitDialog.isShowing()) {
                NewScreenNoteActivity.this.exitDialog.dismiss();
            }
            NewScreenNoteActivity.this.finish();
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i == 34) {
                NewScreenNoteActivity.this.deletePageSuccess();
                return;
            }
            if (i != 35) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("uuid");
                String string2 = jSONObject.getString("_id");
                Log.d("johnson", "uuid is " + string + ", id is " + string2);
                NewScreenNoteActivity.this.mManager.updatePersonNotePageStatusAfterSync(string, string2, str, MoHenApplication.moHenSelf.getMyInfo().getUserId());
                NewScreenNoteActivity.this.submitPages.remove(0);
                if (NewScreenNoteActivity.this.submitPages.size() != 0) {
                    NewScreenNoteActivity newScreenNoteActivity = NewScreenNoteActivity.this;
                    newScreenNoteActivity.submitPage((NewNotePage) newScreenNoteActivity.submitPages.get(0));
                } else {
                    if (NewScreenNoteActivity.this.exitDialog != null && NewScreenNoteActivity.this.exitDialog.isShowing()) {
                        NewScreenNoteActivity.this.exitDialog.dismiss();
                    }
                    NewScreenNoteActivity.this.finish();
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    };

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void loadMore(NewNotePage newNotePage) {
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void newPage() {
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void saveThrumb(NewNotePage newNotePage, int i, int i2) {
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity, com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        NoteContentParser.setNoteStartTime(System.currentTimeMillis());
        setMode(NoteParentActivity.Mode.SCREEN);
        this.mHelper = new PersonNoteHelper();
        init();
    }

    private void recordAction() {
        ActionEntity actionEntity = new ActionEntity();
        actionEntity.setName("截屏笔记");
        actionEntity.setV1(1);
        actionEntity.setV2(NoteContentParser.getNoteProcessTime(System.currentTimeMillis()));
        actionEntity.setType(305);
        actionEntity.setSid(this.mCollection.getCurCourseId());
        actionEntity.setKid(this.mCollection.getCurKnowledgeId());
        actionEntity.setCfg("");
        this.mCollection.addAction(actionEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isNoteDataExist(String str) {
        return new File(ContentParser.getCaptureNoteBackground(str)).exists() && new File(ContentParser.getCaptureNoteLocus(str)).exists();
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void loadPage(final NewNotePage newNotePage) {
        this.surface.clear();
        File file = new File(ContentParser.getCaptureNoteTotal(newNotePage.getUuid()));
        if (newNotePage.getSync() == 0) {
            if (!isNoteDataExist(newNotePage.getUuid())) {
                new RichFile().DecodeFile(ContentParser.getCaptureNoteTotal(newNotePage.getUuid()), Configure.CAPTURE_NOTE_METE);
            }
            loadPageImage(newNotePage);
            loadPageLocus(newNotePage);
            return;
        }
        if (file.exists()) {
            Log.d("johnson", "uuid is " + newNotePage.getUuid() + ", MD5 is " + new MD5Utils().getFileMD5(ContentParser.getCaptureNoteTotal(newNotePage.getUuid())));
            if (this.mHelper.isSameMD5(new MD5Utils().getFileMD5(ContentParser.getCaptureNoteTotal(newNotePage.getUuid())), newNotePage.getContent())) {
                if (isNoteDataExist(newNotePage.getUuid())) {
                    loadPageImage(newNotePage);
                    loadPageLocus(newNotePage);
                    return;
                } else {
                    if (!isNoteDataExist(newNotePage.getUuid())) {
                        new RichFile().DecodeFile(ContentParser.getCaptureNoteTotal(newNotePage.getUuid()), Configure.CAPTURE_NOTE_METE);
                    }
                    loadPageImage(newNotePage);
                    loadPageLocus(newNotePage);
                    return;
                }
            }
            if (CdnUtils.isUseOldDownload()) {
                executeDownload(this.mHelper.getDownloadFileUrl(newNotePage.getId(), getMyInfo().getUserKey()), newNotePage);
                return;
            } else {
                CdnUtils.getSyncPhotoUrl(newNotePage.getId(), getMyInfo().getUserKey(), false, new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.note.update.NewScreenNoteActivity.4
                    @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                    public void getCdnUrlSuccess(String str) {
                        NewScreenNoteActivity.this.executeDownload(str, newNotePage);
                    }

                    @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                    public void getCdnUrlFail(final String str) {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.note.update.NewScreenNoteActivity.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Toast.makeText(MoHenApplication.getContext(), str, 0).show();
                            }
                        });
                    }
                });
                return;
            }
        }
        if (CdnUtils.isUseOldDownload()) {
            executeDownload(this.mHelper.getDownloadFileUrl(newNotePage.getId(), getMyInfo().getUserKey()), newNotePage);
        } else {
            CdnUtils.getSyncPhotoUrl(newNotePage.getId(), getMyInfo().getUserKey(), false, new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.note.update.NewScreenNoteActivity.5
                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlSuccess(String str) {
                    NewScreenNoteActivity.this.executeDownload(str, newNotePage);
                }

                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlFail(final String str) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.note.update.NewScreenNoteActivity.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(MoHenApplication.getContext(), str, 0).show();
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeDownload(String str, NewNotePage newNotePage) {
        ServerFileProcessor.loadCaptureNoteFile(new ServerFileProcessor.ServerFileListener() { // from class: com.mohen.edu.main.note.update.NewScreenNoteActivity.6
            @Override // com.mohen.edu.main.core.ServerFileProcessor.ServerFileListener
            public void loadSuccess(int i, int i2, String str2, Object obj, int i3) {
                NewScreenNoteActivity.this.mHandler.sendEmptyMessage(1);
            }

            @Override // com.mohen.edu.main.core.ServerFileProcessor.ServerFileListener
            public void loadFail(int i, int i2, String str2, Object obj, int i3) {
                NewScreenNoteActivity.this.mHandler.sendEmptyMessage(0);
            }
        }, str, this.mHelper.parserLocusMd5(newNotePage.getContent()), newNotePage.getUuid(), newNotePage.getContent(), 0);
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void loadPageImage(NewNotePage newNotePage) {
        if (new File(ContentParser.getCaptureNoteBackground(newNotePage.getUuid())).exists()) {
            this.ivNoteSource.setImageBitmap(BitmapFactory.decodeFile(ContentParser.getCaptureNoteBackground(newNotePage.getUuid())));
        }
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void loadPageLocus(NewNotePage newNotePage) {
        try {
            File file = new File(ContentParser.getCaptureNoteLocus(newNotePage.getUuid()));
            if (file.exists()) {
                this.surface.load(file.getPath());
                initPenSettings();
            } else {
                this.surface.clear();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void loadNextPage(NewNotePage newNotePage) {
        if (this.isNoteThrumbExpand) {
            hide();
        }
        if (this.curIndex < this.pages.size() - 1) {
            if (isModify()) {
                savePage();
            }
            this.curIndex++;
            loadPage(getCurPage());
            updateThrumbResource();
            refreshPageInfo();
            return;
        }
        MoHenApplication.moHenSelf.showToast("已经是最后一页");
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void loadPreviousPage(NewNotePage newNotePage) {
        if (this.isNoteThrumbExpand) {
            hide();
        }
        if (this.curIndex > 0) {
            if (isModify()) {
                savePage();
            }
            this.curIndex--;
            loadPage(getCurPage());
            updateThrumbResource();
            refreshPageInfo();
            return;
        }
        MoHenApplication.moHenSelf.showToast("已经是第一页");
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void savePage() {
        byte[] strokeData = this.surface.getStrokeData();
        String captureNoteLocus = ContentParser.getCaptureNoteLocus(getCurPage().getUuid());
        if (strokeData == null || strokeData.length == 0) {
            return;
        }
        File file = new File(captureNoteLocus);
        if (file.exists()) {
            file.delete();
        }
        FileUtil.saveByteToFile(strokeData, captureNoteLocus);
        this.mManager.updateNotePageSyncStatus(getCurPage(), 0, MoHenApplication.moHenSelf.getMyInfo().getUserId());
        getCurPage().setSync(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void submitPage(NewNotePage newNotePage) {
        RichFile richFile = new RichFile();
        if (new File(ContentParser.getCaptureNoteBackground(newNotePage.getUuid())).exists()) {
            richFile.addFile(2, ContentParser.getCaptureNoteBackground(newNotePage.getUuid()), ContentParser.getCaptureNoteBackground(newNotePage.getUuid()));
        }
        if (new File(ContentParser.getCaptureNoteLocus(newNotePage.getUuid())).exists()) {
            richFile.addFile(1, ContentParser.getCaptureNoteLocus(newNotePage.getUuid()), ContentParser.getCaptureNoteLocus(newNotePage.getUuid()));
        }
        richFile.outPut(ContentParser.getCaptureNoteTotal(newNotePage.getUuid()));
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("MySpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("uploadNote"));
        serviceIntent.putExtra("key", Configure.transferUrl(getMyInfo().getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("pid", Configure.transferUrl(newNotePage.getNoteId()));
        serviceIntent.putExtra("id", Configure.transferUrl(newNotePage.getId()));
        serviceIntent.putExtra("MD5", Configure.transferUrl(new MD5Utils().getFileMD5(ContentParser.getCaptureNoteTotal(newNotePage.getUuid()))));
        serviceIntent.putExtra("file", ContentParser.getCaptureNoteTotal(newNotePage.getUuid()));
        serviceIntent.putExtra("uuid", Configure.transferUrl(newNotePage.getUuid()));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 35);
        bindService(serviceIntent, this.conn, 1);
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    boolean deletePage(NewNotePage newNotePage) {
        if (newNotePage.getSync() == 1) {
            deleteSyncPage(newNotePage);
            return false;
        }
        if (newNotePage.getSync() != 0) {
            return false;
        }
        deletePageSuccess();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deletePageSuccess() {
        deletePageInfo(this.pages.get(this.deletePosition));
        if (this.pages.size() == 1) {
            this.pages.remove(this.deletePosition);
            finish();
            return;
        }
        if (this.deletePosition == this.curIndex) {
            if (this.deletePosition != 0) {
                this.pages.remove(this.deletePosition);
                this.mNoteThrumbAdatper.deleteSuccess(this.deletePosition);
                this.curIndex--;
                loadPage(getCurPage());
                updateThrumbResource();
                refreshPageInfo();
                return;
            }
            this.pages.remove(this.deletePosition);
            this.mNoteThrumbAdatper.deleteSuccess(this.deletePosition);
            this.curIndex = 0;
            loadPage(getCurPage());
            updateThrumbResource();
            refreshPageInfo();
            return;
        }
        if (this.deletePosition < this.curIndex) {
            this.pages.remove(this.deletePosition);
            this.mNoteThrumbAdatper.deleteSuccess(this.deletePosition);
            this.curIndex--;
            loadPage(getCurPage());
            updateThrumbResource();
            refreshPageInfo();
            return;
        }
        this.pages.remove(this.deletePosition);
        this.mNoteThrumbAdatper.deleteSuccess(this.deletePosition);
        loadPage(getCurPage());
        updateThrumbResource();
        refreshPageInfo();
    }

    private void deletePageInfo(NewNotePage newNotePage) {
        this.mManager.deleteNotePage(newNotePage);
        File file = new File(ContentParser.getCaptureNoteTotal(newNotePage.getUuid()));
        File file2 = new File(ContentParser.getCaptureNoteBackground(newNotePage.getUuid()));
        File file3 = new File(ContentParser.getCaptureNoteLocus(newNotePage.getUuid()));
        if (file.exists()) {
            file.delete();
        }
        if (file2.exists()) {
            file2.delete();
        }
        if (file3.exists()) {
            file3.delete();
        }
    }

    private void deleteSyncPage(NewNotePage newNotePage) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("MySpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("deleteNode"));
        serviceIntent.putExtra("key", Configure.transferUrl(getMyInfo().getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("ids", Configure.transferUrl(newNotePage.getId()));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 34);
        bindService(serviceIntent, this.conn, 1);
    }

    @Override // com.mohen.edu.main.note.NoteThrumbAdapter.ThrumbItemDeleteListener
    public void deleteItem(int i) {
        setDeletePosition(i);
        deletePage(this.pages.get(i));
    }

    public void setDeletePosition(int i) {
        this.deletePosition = i;
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void exit() {
        if (this.surface != null && this.surface.isModify()) {
            savePage();
        }
        recordAction();
        finish();
    }
}
