package com.mohen.edu.main.composition;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.itextpdf.text.pdf.codec.TIFFConstants;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NoteContentParser;
import com.mohen.edu.main.database.entity.UserAction;
import com.mohen.edu.main.note.NoteItem;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.EditTextUtil;
import com.mohen.edu.main.util.InputManagerUtil;
import com.mohen.edu.main.util.Logger;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import org.opencv.videoio.Videoio;

/* JADX INFO: loaded from: classes.dex */
public class CompositionEnterActivity extends CompositionNoteActivity implements CompositionEnterHelper.CompositionEnterCallback, TextWatcher {
    public static final String Composition_root_name = "composition_root";
    private Dialog addBookDialog;
    private NoteItem curCreateNoteItem;
    private EditText etInput;
    private IHttpService iHttpService;
    private PostUnit mCurPostUnit;
    private CompositionEnterHelper mEnterHelper;
    private DbManager mManager;
    private PostRunnable mPostRunnable;
    String str;
    private String submitCompositionBook;
    private UserInfo userInfo;
    private int noteType = 16;
    private List<NoteItem> curCompositionBookList = new ArrayList();
    public Object lockObject = new Object();
    private boolean endCreate = true;
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.composition.CompositionEnterActivity.1
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            CompositionEnterActivity.this.iHttpService = null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                CompositionEnterActivity compositionEnterActivity = CompositionEnterActivity.this;
                compositionEnterActivity.unbindService(compositionEnterActivity.conn);
            }
            CompositionEnterActivity.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                CompositionEnterActivity.this.iHttpService.registorCallback(CompositionEnterActivity.this.iCallback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    };
    private ICallback.Stub iCallback = new ICallback.Stub() { // from class: com.mohen.edu.main.composition.CompositionEnterActivity.2
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
            Logger.debug("login onstart");
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            CompositionEnterActivity.this.parentToast(str);
            if (i != 54) {
                return;
            }
            CompositionEnterActivity.this.addBookDialog.cancel();
            CompositionEnterActivity.this.endCreate = true;
            CompositionEnterActivity.this.parentToast("请检查网络设置");
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i != 54) {
                return;
            }
            try {
                CompositionEnterActivity.this.endCreate = true;
                CompositionEnterActivity.this.curCreateNoteItem.setPid(new JSONObject(str).getString("_id"));
                CompositionEnterActivity.this.curCreateNoteItem.setSync(1);
                CompositionEnterActivity compositionEnterActivity = CompositionEnterActivity.this;
                compositionEnterActivity.addNotesListItem(compositionEnterActivity.curCreateNoteItem);
                CompositionEnterActivity.this.mManager.insertCompositionBook(CompositionEnterActivity.this.curCreateNoteItem, CompositionEnterActivity.this.userInfo.getUserId());
                CompositionEnterActivity.this.addBookDialog.cancel();
                InputManagerUtil.checkSoftInput(CompositionEnterActivity.this.mContext);
                CompositionEnterActivity.this.etInput.setText("");
            } catch (Exception unused) {
            }
        }
    };

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.mohen.edu.main.composition.CompositionNoteActivity, com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UserInfo myInfo = getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
            return;
        }
        setTitleName(getString(R.string.compisition_note_title));
        setCompositionButtonVisibility(4);
        this.mManager = DbManager.getInstance(this);
        refreshCompositionBook();
        createAddNoteDialog();
        this.mPostRunnable = new PostRunnable(new ArrayList());
        new Thread(this.mPostRunnable).start();
        CompositionEnterHelper compositionEnterHelper = new CompositionEnterHelper(this, this.userInfo.getUserKey(), this.userInfo.getUserId());
        this.mEnterHelper = compositionEnterHelper;
        compositionEnterHelper.setCompositionEnterCallback(this);
        this.mEnterHelper.initCompositionEnter();
    }

    public void setCompositionType(int i) {
        this.noteType = i;
    }

    private void refreshCompositionBook() {
        this.curCompositionBookList.clear();
        List<NoteItem> listQueryAllCompositionBook = this.mManager.queryAllCompositionBook(this.userInfo.getUserId(), this.noteType);
        this.curCompositionBookList = listQueryAllCompositionBook;
        if (listQueryAllCompositionBook == null || listQueryAllCompositionBook.size() == 0) {
            return;
        }
        resetNotesList(this.curCompositionBookList);
    }

    @Override // com.mohen.edu.main.composition.CompositionNoteActivity, com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
    }

    @Override // com.mohen.edu.main.composition.CompositionNoteActivity, android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        super.onItemClick(adapterView, view, i, j);
        if (i == this.listNotes.size()) {
            this.addBookDialog.show();
            return;
        }
        if (this.endCreate) {
            NoteItem noteItem = this.listNotes.get(i);
            Intent intent = new Intent();
            intent.putExtra("syncId", this.mManager.getCompositionBookId(noteItem.getUuid(), this.userInfo.getUserId()));
            intent.putExtra("localId", noteItem.getUuid());
            intent.putExtra("type", this.noteType);
            intent.putExtra("compositionBookName", noteItem.getNoteName());
            intent.setClass(this, NewCompositionListActivity.class);
            startActivity(intent);
            return;
        }
        MoHenApplication.moHenSelf.showToast("正在同步新建的作文本信息，请等待信息同步完成后再打开");
    }

    private void createAddNoteDialog() {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.dialog_add_composition_note_new, (ViewGroup) null);
        this.addBookDialog = new Dialog(this, R.style.CustomDialog);
        int i = MoHenApplication.getWindowScreenSize()[0];
        if (i <= 1280) {
            this.addBookDialog.setContentView(viewInflate, new ViewGroup.LayoutParams(516, TIFFConstants.TIFFTAG_HOSTCOMPUTER));
        } else if (i <= 2000) {
            this.addBookDialog.setContentView(viewInflate, new ViewGroup.LayoutParams(774, Videoio.CV_CAP_PROP_XI_IMAGE_IS_COLOR));
        } else {
            this.addBookDialog.setContentView(viewInflate, new ViewGroup.LayoutParams(964, 590));
        }
        this.addBookDialog.setCanceledOnTouchOutside(true);
        ((TextView) viewInflate.findViewById(R.id.tvCreateTitle)).setText("新建作文本");
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(R.id.rlNewCompositionDialog);
        viewInflate.findViewById(R.id.btn_ok).setOnClickListener(new MyViewClickListener());
        viewInflate.findViewById(R.id.btn_cancel).setOnClickListener(new MyViewClickListener());
        RelativeLayout relativeLayout2 = (RelativeLayout) viewInflate.findViewById(R.id.rlCancel);
        RelativeLayout relativeLayout3 = (RelativeLayout) viewInflate.findViewById(R.id.rlSure);
        relativeLayout2.setOnClickListener(new MyViewClickListener());
        relativeLayout3.setOnClickListener(new MyViewClickListener());
        viewInflate.findViewById(R.id.cancel_add_note).setOnClickListener(new MyViewClickListener());
        if (ProtectedEyesUtils.getUIMode() == 0) {
            relativeLayout.setBackgroundResource(R.drawable.new_composition_note_background);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            relativeLayout.setBackgroundResource(R.drawable.new_composition_note_background_eyes);
        }
        EditText editText = (EditText) viewInflate.findViewById(R.id.et_input_note);
        this.etInput = editText;
        editText.setHint(R.string.input_composition_note_name_hint);
        this.etInput.addTextChangedListener(this);
        if (DevicesModel.getDeviceStyle() == 16) {
            this.etInput.setTextSize(12.0f);
        } else if (DevicesModel.getDeviceStyle() == 21) {
            this.etInput.setTextSize(12.0f);
        }
    }

    private class MyViewClickListener implements View.OnClickListener {
        private MyViewClickListener() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() == R.id.btn_ok) {
                if (CompositionEnterActivity.this.etInput.getText().toString().trim().equals("")) {
                    CompositionEnterActivity compositionEnterActivity = CompositionEnterActivity.this;
                    compositionEnterActivity.parentToast(compositionEnterActivity.getString(R.string.input_create_composition_book_name));
                    return;
                }
                NoteItem noteItem = new NoteItem();
                String compositionRootId = CompositionEnterActivity.this.mManager.getCompositionRootId(CompositionEnterActivity.this.userInfo.getUserId());
                if (compositionRootId.equals("")) {
                    Toast.makeText(CompositionEnterActivity.this.mContext, "作文根目录为空，请确认是否连接到后台.", 0).show();
                    return;
                }
                noteItem.setParentId(compositionRootId);
                noteItem.setCourse(CompositionEnterActivity.this.getString(R.string.course_chinese));
                noteItem.setNoteName(CompositionEnterActivity.this.etInput.getText().toString());
                noteItem.setPid("");
                noteItem.setUuid(NoteContentParser.getRandomUUID());
                noteItem.setSingleNoteType(CompositionEnterActivity.this.noteType);
                noteItem.setSync(0);
                noteItem.setShowProgress(false);
                noteItem.setNeedCheck(false);
                noteItem.setSelected(false);
                CompositionEnterActivity.this.addNotesListItem(noteItem);
                CompositionEnterActivity.this.mManager.insertCompositionBook(noteItem, CompositionEnterActivity.this.userInfo.getUserId());
                CompositionEnterActivity.this.submitCompositionBook = noteItem.getUuid();
                CompositionEnterActivity.this.endCreate = false;
                CompositionEnterActivity.this.submitCreateCompositionBook(noteItem.getNoteName(), noteItem.getSingleNoteType(), noteItem.getParentId(), noteItem.getUuid());
                CompositionEnterActivity.this.addBookDialog.cancel();
                InputManagerUtil.checkSoftInput(CompositionEnterActivity.this.mContext);
                CompositionEnterActivity.this.etInput.setText("");
                return;
            }
            if (view.getId() == R.id.btn_cancel) {
                CompositionEnterActivity.this.addBookDialog.cancel();
                InputManagerUtil.checkSoftInput(CompositionEnterActivity.this.mContext);
                return;
            }
            if (view.getId() == R.id.rlCancel) {
                CompositionEnterActivity.this.addBookDialog.cancel();
                InputManagerUtil.checkSoftInput(CompositionEnterActivity.this.mContext);
                return;
            }
            if (view.getId() == R.id.rlSure) {
                if (!CompositionEnterActivity.this.etInput.getText().toString().trim().equals("")) {
                    if (CompositionEnterActivity.this.endCreate) {
                        NoteItem noteItem2 = new NoteItem();
                        String compositionRootId2 = CompositionEnterActivity.this.mManager.getCompositionRootId(CompositionEnterActivity.this.userInfo.getUserId());
                        if (compositionRootId2.equals("")) {
                            Toast.makeText(CompositionEnterActivity.this.mContext, "作文根目录为空，请确认是否连接到后台.", 0).show();
                            return;
                        }
                        noteItem2.setParentId(compositionRootId2);
                        noteItem2.setCourse(CompositionEnterActivity.this.getString(R.string.course_chinese));
                        noteItem2.setNoteName(CompositionEnterActivity.this.etInput.getText().toString());
                        noteItem2.setPid("");
                        noteItem2.setUuid(NoteContentParser.getRandomUUID());
                        noteItem2.setSingleNoteType(CompositionEnterActivity.this.noteType);
                        noteItem2.setSync(0);
                        noteItem2.setShowProgress(false);
                        noteItem2.setNeedCheck(false);
                        noteItem2.setSelected(false);
                        CompositionEnterActivity.this.curCreateNoteItem = noteItem2;
                        CompositionEnterActivity.this.endCreate = false;
                        CompositionEnterActivity compositionEnterActivity2 = CompositionEnterActivity.this;
                        compositionEnterActivity2.submitCreateCompositionBook(compositionEnterActivity2.curCreateNoteItem.getNoteName(), CompositionEnterActivity.this.curCreateNoteItem.getSingleNoteType(), CompositionEnterActivity.this.curCreateNoteItem.getParentId(), CompositionEnterActivity.this.curCreateNoteItem.getUuid());
                        return;
                    }
                    return;
                }
                CompositionEnterActivity compositionEnterActivity3 = CompositionEnterActivity.this;
                compositionEnterActivity3.parentToast(compositionEnterActivity3.getString(R.string.input_create_composition_book_name));
                return;
            }
            if (view.getId() == R.id.cancel_add_note) {
                CompositionEnterActivity.this.addBookDialog.cancel();
                InputManagerUtil.checkSoftInput(CompositionEnterActivity.this.mContext);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void submitCreateCompositionBook(String str, int i, String str2, String str3) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("MySpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("newNote"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("name", Configure.transferUrl(str));
        serviceIntent.putExtra("type", Configure.transferUrl(i + ""));
        serviceIntent.putExtra("subid", Configure.transferUrl(str2));
        serviceIntent.putExtra("uuid", Configure.transferUrl(str3));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 54);
        bindService(serviceIntent, this.conn, 1);
    }

    private void checkUnSyncCompositionBook() {
        List<NoteItem> listQueryAllCompositionBook = this.mManager.queryAllCompositionBook(this.userInfo.getUserId(), this.noteType);
        if (listQueryAllCompositionBook.size() != 0) {
            for (int i = 0; i < listQueryAllCompositionBook.size(); i++) {
                if (listQueryAllCompositionBook.get(i).getParentId().equals("")) {
                    DbManager dbManager = this.mManager;
                    dbManager.updateCompositionBookParentId(dbManager.getCompositionRootId(this.userInfo.getUserId()), listQueryAllCompositionBook.get(i).getUuid(), this.userInfo.getUserId());
                    if (listQueryAllCompositionBook.get(i).getSync() == 0) {
                        this.submitCompositionBook = listQueryAllCompositionBook.get(i).getUuid();
                        this.mPostRunnable.addPostItem(new PostUnit(this.mManager.getCompositionRootId(this.userInfo.getUserId()), listQueryAllCompositionBook.get(i).getUuid(), listQueryAllCompositionBook.get(i).getNoteName(), 16));
                    }
                } else if (listQueryAllCompositionBook.get(i).getSync() == 0) {
                    this.submitCompositionBook = listQueryAllCompositionBook.get(i).getUuid();
                    this.mPostRunnable.addPostItem(new PostUnit(listQueryAllCompositionBook.get(i).getParentId(), listQueryAllCompositionBook.get(i).getUuid(), listQueryAllCompositionBook.get(i).getNoteName(), 16));
                }
            }
        }
        if (this.mPostRunnable.needPostList.size() != 0) {
            synchronized (this.lockObject) {
                this.lockObject.notifyAll();
            }
            return;
        }
        refreshCompositionBook();
    }

    class PostUnit {
        private String name;
        private String noteId;
        private int noteType;
        private String uuid;

        public PostUnit(String str, String str2, String str3, int i) {
            this.noteId = str;
            this.uuid = str2;
            this.name = str3;
            this.noteType = i;
        }
    }

    class PostRunnable implements Runnable {
        private List<PostUnit> needPostList;

        public PostRunnable(List<PostUnit> list) {
            this.needPostList = list;
        }

        public synchronized void addPostItem(PostUnit postUnit) {
            if (!this.needPostList.contains(postUnit)) {
                this.needPostList.add(postUnit);
            }
        }

        public synchronized void removePostItem(PostUnit postUnit) {
            if (this.needPostList.contains(postUnit)) {
                this.needPostList.remove(postUnit);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    if (this.needPostList.size() == 0) {
                        synchronized (CompositionEnterActivity.this.lockObject) {
                            CompositionEnterActivity.this.lockObject.wait();
                        }
                    } else {
                        CompositionEnterActivity.this.mCurPostUnit = this.needPostList.get(0);
                        CompositionEnterActivity compositionEnterActivity = CompositionEnterActivity.this;
                        compositionEnterActivity.submitCompositionBook = compositionEnterActivity.mCurPostUnit.uuid;
                        CompositionEnterActivity compositionEnterActivity2 = CompositionEnterActivity.this;
                        compositionEnterActivity2.submitCreateCompositionBook(compositionEnterActivity2.mCurPostUnit.name, CompositionEnterActivity.this.mCurPostUnit.noteType, CompositionEnterActivity.this.mCurPostUnit.noteId, CompositionEnterActivity.this.mCurPostUnit.uuid);
                        synchronized (CompositionEnterActivity.this.lockObject) {
                            CompositionEnterActivity.this.lockObject.wait();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
        }
    }

    @Override // com.mohen.edu.main.composition.CompositionEnterHelper.CompositionEnterCallback
    public void checkSuccess() {
        checkUnSyncCompositionBook();
    }

    @Override // com.mohen.edu.main.composition.CompositionEnterHelper.CompositionEnterCallback
    public void checkFail() {
        parentToast("获取作文本根目录失败");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String string = this.etInput.getText().toString();
        String strStringFilter = EditTextUtil.stringFilter(string.toString());
        this.str = strStringFilter;
        if (string.equals(strStringFilter)) {
            return;
        }
        this.etInput.setText(this.str);
        this.etInput.setSelection(this.str.length());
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
            contentValues.put("name", "作文本");
            contentValues.put("type", (Integer) 305);
            contentValues.put("kid", this.kid);
            contentValues.put("sid", this.sid);
            contentValues.put("cfg", jSONObject.toString());
            getContentResolver().insert(UserAction.CONTENT_URI, contentValues);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
