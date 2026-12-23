package com.mohen.edu.main.note.update;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.widget.Toast;
import com.mohen.edu.main.R;
import com.mohen.edu.main.action.ActionEntity;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ServerFileProcessor;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.database.entity.NewNotePage;
import com.mohen.edu.main.database.entity.NoteContentParser;
import com.mohen.edu.main.note.NoteItem;
import com.mohen.edu.main.person.note.PersonNoteHelper;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.CdnUtils;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.MD5Utils;
import com.mohen.edu.main.util.PermissionManager;
import java.io.File;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class NewPersonNoteActivity extends NoteParentActivity {
    public static final int thrumb_height = 96;
    public static final int thrumb_width = 156;
    private IHttpService iHttpService;
    private List<NewNotePage> submitPages;
    private PersonNoteHelper mHelper = new PersonNoteHelper();
    private int deletePosition = -1;
    private boolean isLoading = false;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.note.update.NewPersonNoteActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                try {
                    String str = (String) message.obj;
                    FileUtil.getBytesFromFile(str);
                    NewPersonNoteActivity.this.surface.load(str);
                    NewPersonNoteActivity.this.initPenSettings();
                    Log.d("johnson", "load server locus success end");
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (message.what == 1) {
                NewPersonNoteActivity newPersonNoteActivity = NewPersonNoteActivity.this;
                newPersonNoteActivity.parentToast(newPersonNoteActivity.getString(R.string.load_person_note_locus_fail));
                Log.d("johnson", "load server locus fail end");
            }
        }
    };
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.note.update.NewPersonNoteActivity.2
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                NewPersonNoteActivity newPersonNoteActivity = NewPersonNoteActivity.this;
                newPersonNoteActivity.unbindService(newPersonNoteActivity.conn);
            }
            NewPersonNoteActivity.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                NewPersonNoteActivity.this.iHttpService.registorCallback(NewPersonNoteActivity.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            NewPersonNoteActivity.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new ICallback.Stub() { // from class: com.mohen.edu.main.note.update.NewPersonNoteActivity.3
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i == 34) {
                NewPersonNoteActivity.this.mNoteThrumbAdatper.deleteFail(NewPersonNoteActivity.this.deletePosition);
                return;
            }
            if (i != 35) {
                return;
            }
            MoHenApplication.moHenSelf.showToast("上传数据失败，下一次使用时一并上传:" + str);
            if (NewPersonNoteActivity.this.exitDialog != null && NewPersonNoteActivity.this.exitDialog.isShowing()) {
                NewPersonNoteActivity.this.exitDialog.dismiss();
            }
            NewPersonNoteActivity.this.finish();
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i == 34) {
                NewPersonNoteActivity.this.deletePageSuccess();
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
                NewPersonNoteActivity.this.mManager.updatePersonNotePageStatusAfterSync(string, string2, str, MoHenApplication.moHenSelf.getMyInfo().getUserId());
                NewPersonNoteActivity.this.submitPages.remove(0);
                if (NewPersonNoteActivity.this.submitPages.size() != 0) {
                    NewPersonNoteActivity newPersonNoteActivity = NewPersonNoteActivity.this;
                    newPersonNoteActivity.submitPage((NewNotePage) newPersonNoteActivity.submitPages.get(0));
                } else {
                    if (NewPersonNoteActivity.this.exitDialog != null && NewPersonNoteActivity.this.exitDialog.isShowing()) {
                        NewPersonNoteActivity.this.exitDialog.dismiss();
                    }
                    NewPersonNoteActivity.this.finish();
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    };

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void loadMore(NewNotePage newNotePage) {
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity, com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        NoteContentParser.setNoteStartTime(System.currentTimeMillis());
        this.mBelongNote = (NoteItem) getIntent().getSerializableExtra("item");
        Log.d("johnson", "choose note is " + this.mBelongNote.getNoteName());
        setMode(NoteParentActivity.Mode.PERSON);
        init();
        Log.d("johnson", "content is " + this.pages.size());
        if (this.pages.size() == 0) {
            newPage();
            updateResource();
        }
    }

    private void recordAction() {
        ActionEntity actionEntity = new ActionEntity();
        actionEntity.setName("个人笔记");
        actionEntity.setV1(1);
        actionEntity.setV2(NoteContentParser.getNoteProcessTime(System.currentTimeMillis()));
        actionEntity.setType(305);
        actionEntity.setSid(this.mCollection.getCurCourseId());
        actionEntity.setKid(this.mCollection.getCurKnowledgeId());
        actionEntity.setCfg("");
        this.mCollection.addAction(actionEntity);
    }

    private Drawable getSvgBackground(int i) {
        if (i == 0) {
            return getResources().getDrawable(R.drawable.person_note_page_background_english);
        }
        if (i == 1) {
            return getResources().getDrawable(R.drawable.person_note_page_background_line);
        }
        if (i == 2) {
            return getResources().getDrawable(R.drawable.blank_note_background);
        }
        if (i != 3) {
            return null;
        }
        return getResources().getDrawable(R.drawable.person_note_page_background_tian);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void submitPage(NewNotePage newNotePage) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("MySpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("uploadNote"));
        serviceIntent.putExtra("key", Configure.transferUrl(getMyInfo().getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("pid", Configure.transferUrl(newNotePage.getNoteId()));
        serviceIntent.putExtra("id", Configure.transferUrl(newNotePage.getId()));
        serviceIntent.putExtra("MD5", Configure.transferUrl(new MD5Utils().getFileMD5(ContentParser.getPersonNoteLocusPath(newNotePage.getUuid()))));
        serviceIntent.putExtra("file", ContentParser.getPersonNoteLocusPath(newNotePage.getUuid()));
        serviceIntent.putExtra("uuid", Configure.transferUrl(newNotePage.getUuid()));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 35);
        bindService(serviceIntent, this.conn, 1);
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void loadPage(NewNotePage newNotePage) {
        this.surface.clear();
        loadPageImage(newNotePage);
        loadPageLocus(newNotePage);
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void loadPageImage(NewNotePage newNotePage) {
        this.ivNoteSource.setBackground(getSvgBackground(newNotePage.getSingleType()));
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void loadPageLocus(final NewNotePage newNotePage) {
        if (newNotePage.getSync() == 0) {
            this.isLoading = true;
            File file = new File(ContentParser.getPersonNoteLocusPath(newNotePage.getUuid()));
            Log.d("johnson", "load locus file " + file.getPath());
            if (file.exists()) {
                try {
                    this.surface.load(file.getPath());
                    initPenSettings();
                    this.isLoading = false;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            Log.d("johnson", "load page end");
            this.isLoading = false;
            return;
        }
        this.isLoading = true;
        if (CdnUtils.isUseOldDownload()) {
            executeDownload(this.mHelper.getDownloadFileUrl(newNotePage.getId(), getMyInfo().getUserKey()), newNotePage);
        } else {
            CdnUtils.getSyncPhotoUrl(newNotePage.getId(), getMyInfo().getUserKey(), false, new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.note.update.NewPersonNoteActivity.4
                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlSuccess(String str) {
                    NewPersonNoteActivity.this.executeDownload(str, newNotePage);
                }

                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlFail(final String str) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.note.update.NewPersonNoteActivity.4.1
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
        ServerFileProcessor.loadPersonNoteLocus(new ServerFileProcessor.ServerFileListener() { // from class: com.mohen.edu.main.note.update.NewPersonNoteActivity.5
            @Override // com.mohen.edu.main.core.ServerFileProcessor.ServerFileListener
            public void loadSuccess(int i, int i2, String str2, Object obj, int i3) {
                Message message = new Message();
                message.what = 0;
                message.obj = str2;
                NewPersonNoteActivity.this.mHandler.sendMessage(message);
                NewPersonNoteActivity.this.isLoading = false;
            }

            @Override // com.mohen.edu.main.core.ServerFileProcessor.ServerFileListener
            public void loadFail(int i, int i2, String str2, Object obj, int i3) {
                Message message = new Message();
                message.what = 1;
                NewPersonNoteActivity.this.mHandler.sendMessage(message);
                NewPersonNoteActivity.this.isLoading = false;
            }
        }, str, this.mHelper.parserLocusMd5(newNotePage.getContent()), newNotePage.getUuid(), 0);
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void loadNextPage(NewNotePage newNotePage) {
        Log.d("johnson", "loadNextPage start");
        if (this.isLoading) {
            return;
        }
        saveThrumb(newNotePage, 156, 96);
        if (this.isNoteThrumbExpand) {
            hide();
        }
        if (this.curIndex < this.pages.size() - 1) {
            if (isModify()) {
                savePage();
            }
            this.curIndex++;
            updateResource();
            loadPage(getCurPage());
            return;
        }
        if (isModify()) {
            savePage();
        }
        newPage();
        this.curIndex++;
        updateResource();
        loadPage(getCurPage());
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void loadPreviousPage(NewNotePage newNotePage) {
        if (this.isLoading) {
            return;
        }
        saveThrumb(newNotePage, 156, 96);
        if (this.isNoteThrumbExpand) {
            hide();
        }
        if (this.curIndex > 0) {
            if (isModify()) {
                savePage();
            }
            this.curIndex--;
            updateResource();
            loadPage(getCurPage());
            return;
        }
        MoHenApplication.moHenSelf.showToast("已经是第一页");
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void newPage() {
        NewNotePage newNotePage = new NewNotePage();
        newNotePage.setUserId(getMyInfo().getUserId());
        newNotePage.setPageNumber(0);
        newNotePage.setUuid(Configure.getRandomUUID());
        newNotePage.setId("");
        newNotePage.setCourse(CourseHelper.getInstance(this).getCurCourse());
        newNotePage.setNote(this.mBelongNote.getNoteName());
        newNotePage.setType(14);
        newNotePage.setSingleType(this.mBelongNote.getSingleNoteType());
        newNotePage.setNoteId(this.mBelongNote.getPid());
        newNotePage.setNoteUUID(this.mBelongNote.getUuid());
        newNotePage.setSync(0);
        this.mManager.checkNewNotePage(newNotePage);
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void saveThrumb(NewNotePage newNotePage, int i, int i2) {
        if (this.surface != null) {
            this.surface.saveThumb(ContentParser.getPersonNoteLocusThrumb(newNotePage.getUuid()));
        }
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void savePage() {
        byte[] strokeData = this.surface.getStrokeData();
        String personNoteLocusPath = ContentParser.getPersonNoteLocusPath(getCurPage().getUuid());
        if (strokeData != null && strokeData.length != 0) {
            File file = new File(personNoteLocusPath);
            if (file.exists()) {
                file.delete();
            }
            FileUtil.saveByteToFile(strokeData, personNoteLocusPath);
            this.mManager.updateNotePageSyncStatus(getCurPage(), 0, MoHenApplication.moHenSelf.getMyInfo().getUserId());
            getCurPage().setSync(0);
            return;
        }
        if (strokeData == null || strokeData.length != 0) {
            return;
        }
        File file2 = new File(personNoteLocusPath);
        if (file2.exists()) {
            file2.delete();
        }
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

    @Override // com.mohen.edu.main.note.NoteThrumbAdapter.ThrumbItemDeleteListener
    public void deleteItem(int i) {
        setDeletePosition(i);
        deletePage(this.pages.get(i));
    }

    private void deletePageInfo(NewNotePage newNotePage) {
        this.mManager.deleteNotePage(newNotePage);
        File file = new File(ContentParser.getPersonNoteLocusPath(newNotePage.getUuid()));
        if (file.exists()) {
            file.delete();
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

    public void setDeletePosition(int i) {
        this.deletePosition = i;
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void exit() {
        saveThrumb(getCurPage(), 156, 96);
        savePage();
        recordAction();
        finish();
    }
}
