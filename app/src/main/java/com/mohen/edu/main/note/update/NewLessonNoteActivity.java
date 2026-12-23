package com.mohen.edu.main.note.update;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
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
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.PermissionManager;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NewLessonNoteActivity extends NoteParentActivity {
    private IHttpService iHttpService;
    private List<NewNotePage> submitPages;
    private int deletePosition = -1;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.note.update.NewLessonNoteActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.arg1 == 0) {
                if (message.what == 8) {
                    NewLessonNoteActivity.this.ivNoteSource.setImageBitmap(BitmapFactory.decodeFile(ContentParser.getQuestionSourcePath(NewLessonNoteActivity.this.getCurPage().getContent(), NewLessonNoteActivity.this.getMyInfo().getUserId())));
                    return;
                }
                if (message.what == 4) {
                    try {
                        NewLessonNoteActivity.this.surface.load(ContentParser.getMyLocusPath(NewLessonNoteActivity.this.getCurPage().getContent(), NewLessonNoteActivity.this.getMyInfo().getUserId()));
                        NewLessonNoteActivity.this.initPenSettings();
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
                return;
            }
            if (message.arg1 == 1) {
                if (message.what == 8) {
                    NewLessonNoteActivity newLessonNoteActivity = NewLessonNoteActivity.this;
                    newLessonNoteActivity.parentToast(newLessonNoteActivity.getString(R.string.load_note_bitmap_fail));
                } else if (message.what == 4) {
                    NewLessonNoteActivity newLessonNoteActivity2 = NewLessonNoteActivity.this;
                    newLessonNoteActivity2.parentToast(newLessonNoteActivity2.getString(R.string.load_note_locus_fail));
                }
            }
        }
    };
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.note.update.NewLessonNoteActivity.2
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                NewLessonNoteActivity newLessonNoteActivity = NewLessonNoteActivity.this;
                newLessonNoteActivity.unbindService(newLessonNoteActivity.conn);
            }
            NewLessonNoteActivity.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                NewLessonNoteActivity.this.iHttpService.registorCallback(NewLessonNoteActivity.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            NewLessonNoteActivity.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new ICallback.Stub() { // from class: com.mohen.edu.main.note.update.NewLessonNoteActivity.3
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i == 22) {
                MoHenApplication.moHenSelf.showToast("上传数据失败，下一次使用时一并上传:" + str);
                if (NewLessonNoteActivity.this.exitDialog != null && NewLessonNoteActivity.this.exitDialog.isShowing()) {
                    NewLessonNoteActivity.this.exitDialog.dismiss();
                }
                NewLessonNoteActivity.this.finish();
                return;
            }
            if (i == 34) {
                NewLessonNoteActivity.this.mNoteThrumbAdatper.deleteFail(NewLessonNoteActivity.this.deletePosition);
            } else {
                if (i != 98) {
                    return;
                }
                MoHenApplication.moHenSelf.showToast("请求失败:" + str);
            }
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i == 22) {
                Log.d("johnson", "submit result is " + str);
                NewLessonNoteActivity.this.mManager.updateNotePageSyncStatus((NewNotePage) NewLessonNoteActivity.this.submitPages.get(0), 1, MoHenApplication.moHenSelf.getMyInfo().getUserId());
                NewLessonNoteActivity.this.submitPages.remove(0);
                if (NewLessonNoteActivity.this.submitPages.size() != 0) {
                    NewLessonNoteActivity newLessonNoteActivity = NewLessonNoteActivity.this;
                    newLessonNoteActivity.submitPage((NewNotePage) newLessonNoteActivity.submitPages.get(0));
                    return;
                } else {
                    if (NewLessonNoteActivity.this.exitDialog != null && NewLessonNoteActivity.this.exitDialog.isShowing()) {
                        NewLessonNoteActivity.this.exitDialog.dismiss();
                    }
                    NewLessonNoteActivity.this.finish();
                    return;
                }
            }
            if (i == 34) {
                NewLessonNoteActivity.this.deletePageSuccess();
                return;
            }
            if (i != 98) {
                return;
            }
            List<NewNotePage> list = NotePageParser.parserLesson(str, NewLessonNoteActivity.this.getMyInfo().getUserId());
            if (list == null || list.size() == 0) {
                MoHenApplication.moHenSelf.showToast("没有更多的笔记信息");
                return;
            }
            MoHenApplication.moHenSelf.showToast("请求笔记成功");
            Iterator<NewNotePage> it = list.iterator();
            while (it.hasNext()) {
                NewLessonNoteActivity.this.mManager.updateNewNotePage(it.next());
            }
            NewLessonNoteActivity.this.setNeedCheckFromServer(true);
            if (list.size() < 20) {
                NewLessonNoteActivity.this.setNeedCheckFromServer(false);
            }
            NewLessonNoteActivity.this.updateResource();
            NewLessonNoteActivity newLessonNoteActivity2 = NewLessonNoteActivity.this;
            newLessonNoteActivity2.loadNextPage(newLessonNoteActivity2.getCurPage());
        }
    };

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
        setMode(NoteParentActivity.Mode.LESSON);
        setLastItemTime(getIntent().getLongExtra("lastTime", 0L));
        init();
    }

    private void recordAction() {
        ActionEntity actionEntity = new ActionEntity();
        actionEntity.setName("课堂笔记");
        actionEntity.setV1(1);
        actionEntity.setV2(NoteContentParser.getNoteProcessTime(System.currentTimeMillis()));
        actionEntity.setType(305);
        actionEntity.setSid(this.mCollection.getCurCourseId());
        actionEntity.setKid(this.mCollection.getCurKnowledgeId());
        actionEntity.setCfg("");
        this.mCollection.addAction(actionEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void submitPage(NewNotePage newNotePage) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("ClassSpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("subAnswer"));
        serviceIntent.putExtra("key", Configure.transferUrl(getMyInfo().getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("id", Configure.transferUrl(ContentParser.parserBmpId(newNotePage.getContent())));
        serviceIntent.putExtra("cfg", "");
        serviceIntent.putExtra("file", ContentParser.getMyLocusPath(newNotePage.getContent(), getMyInfo().getUserId()));
        serviceIntent.putExtra("type", 0);
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 22);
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
        ServerFileProcessor.loadNotePic(new ServerFileProcessor.ServerFileListener() { // from class: com.mohen.edu.main.note.update.NewLessonNoteActivity.4
            @Override // com.mohen.edu.main.core.ServerFileProcessor.ServerFileListener
            public void loadSuccess(int i, int i2, String str, Object obj, int i3) {
                Message message = new Message();
                message.what = 8;
                message.arg1 = 0;
                NewLessonNoteActivity.this.mHandler.sendMessage(message);
            }

            @Override // com.mohen.edu.main.core.ServerFileProcessor.ServerFileListener
            public void loadFail(int i, int i2, String str, Object obj, int i3) {
                Message message = new Message();
                message.what = 8;
                message.arg1 = 1;
                NewLessonNoteActivity.this.mHandler.sendMessage(message);
            }
        }, getMyInfo(), newNotePage.getId(), newNotePage.getContent(), -1, 0);
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void loadPageLocus(NewNotePage newNotePage) {
        if (newNotePage.getSync() == 0) {
            File file = new File(ContentParser.getMyLocusPath(getCurPage().getContent(), getMyInfo().getUserId()));
            if (file.exists()) {
                try {
                    this.surface.load(file.getPath());
                    initPenSettings();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            return;
        }
        if (ContentParser.parserSubmitAnswerExist(newNotePage.getContent())) {
            ServerFileProcessor.loadMyLocus(new ServerFileProcessor.ServerFileListener() { // from class: com.mohen.edu.main.note.update.NewLessonNoteActivity.5
                @Override // com.mohen.edu.main.core.ServerFileProcessor.ServerFileListener
                public void loadSuccess(int i, int i2, String str, Object obj, int i3) {
                    Message message = new Message();
                    message.what = 4;
                    message.arg1 = 0;
                    NewLessonNoteActivity.this.mHandler.sendMessage(message);
                }

                @Override // com.mohen.edu.main.core.ServerFileProcessor.ServerFileListener
                public void loadFail(int i, int i2, String str, Object obj, int i3) {
                    Message message = new Message();
                    message.what = 4;
                    message.arg1 = 1;
                    NewLessonNoteActivity.this.mHandler.sendMessage(message);
                }
            }, getMyInfo(), newNotePage.getContent(), -1, 0);
        }
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void loadNextPage(NewNotePage newNotePage) {
        if (this.isNoteThrumbExpand) {
            hide();
        }
        if (isNeedCheckFromServer()) {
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
            MoHenApplication.moHenSelf.showToast("正在向后台请求更多的笔记数据");
            setNeedCheckFromServer(false);
            loadMore(getCurPage());
            return;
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
        String myLocusPath = ContentParser.getMyLocusPath(getCurPage().getContent(), getMyInfo().getUserId());
        if (strokeData == null || strokeData.length == 0) {
            return;
        }
        File file = new File(myLocusPath);
        if (file.exists()) {
            file.delete();
        }
        FileUtil.saveByteToFile(strokeData, myLocusPath);
        this.mManager.updateNotePageSyncStatus(getCurPage(), 0, MoHenApplication.moHenSelf.getMyInfo().getUserId());
        getCurPage().setSync(0);
    }

    @Override // com.mohen.edu.main.note.update.NoteParentActivity
    void loadMore(NewNotePage newNotePage) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("ClassSpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getMyDoc"));
        serviceIntent.putExtra("key", Configure.transferUrl(getMyInfo().getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("type", Configure.transferUrl(LatexConstant.Num_8));
        serviceIntent.putExtra("top", LatexConstant.Num_0);
        serviceIntent.putExtra("startID", newNotePage.getId());
        serviceIntent.putExtra("subid", CourseHelper.getInstance(this).getCourseId(CourseHelper.getInstance(this).getCurCourse()));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 98);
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
