package com.mohen.edu.main.person.note;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Color;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.itextpdf.text.pdf.codec.wmf.MetaDo;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewNotePage;
import com.mohen.edu.main.database.entity.NewPersonNotePage;
import com.mohen.edu.main.note.NoteItem;
import com.mohen.edu.main.note.update.NewPersonNoteActivity;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.EditTextUtil;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.ToolsUtil;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import org.opencv.videoio.Videoio;

/* JADX INFO: loaded from: classes.dex */
public class PersonNoteOneCourseActivity extends BaseActivity implements AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener, View.OnClickListener, TextWatcher {
    private GridViewAdapter adapter;
    private View[] choiceView;
    private String course;
    private String courseId;
    private Dialog createNoteDialog;
    private Dialog deleteDialog;
    private EditText etInput;
    private GridView gridview;
    private IHttpService iHttpService;
    private ImageView ivBack;
    private ImageView ivCancel;
    private ImageView ivDelete;
    private LinearLayout llNoteMain;
    private NoteItem mClickNoteItem;
    private NewPersonNotePage mCurPageItem;
    private DbManager mManager;
    private SubmitRunnable mSubmitRunnable;
    private List<NoteItem> noteList;
    private RelativeLayout rl_title;
    String str;
    private TextView tvTitle;
    private UserInfo userInfo;
    private List<NoteItem> singles = new ArrayList();
    private List<NoteItem> localDeleteCache = new ArrayList();
    private List<NoteItem> syncDeleteCache = new ArrayList();
    private int noteChoiceType = -1;
    public Object lockObject = new Object();
    private boolean endCreate = true;
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.person.note.PersonNoteOneCourseActivity.4
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                PersonNoteOneCourseActivity personNoteOneCourseActivity = PersonNoteOneCourseActivity.this;
                personNoteOneCourseActivity.unbindService(personNoteOneCourseActivity.conn);
            }
            PersonNoteOneCourseActivity.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                PersonNoteOneCourseActivity.this.iHttpService.registorCallback(PersonNoteOneCourseActivity.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            PersonNoteOneCourseActivity.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new ICallback.Stub() { // from class: com.mohen.edu.main.person.note.PersonNoteOneCourseActivity.5
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i == 33) {
                if (PersonNoteOneCourseActivity.this.createNoteDialog != null && PersonNoteOneCourseActivity.this.createNoteDialog.isShowing()) {
                    PersonNoteOneCourseActivity.this.createNoteDialog.dismiss();
                }
                PersonNoteOneCourseActivity.this.parentToast("创建笔记本失败:" + str);
                return;
            }
            if (i == 34) {
                PersonNoteOneCourseActivity.this.syncDeleteCache.clear();
                PersonNoteOneCourseActivity.this.deleteAchieve();
                PersonNoteOneCourseActivity.this.parentToast("删除笔记失败:" + str);
                PersonNoteOneCourseActivity.this.deleteDialog.dismiss();
                return;
            }
            if (i != 36) {
                return;
            }
            for (int i2 = 0; i2 < PersonNoteOneCourseActivity.this.singles.size(); i2++) {
                ((NoteItem) PersonNoteOneCourseActivity.this.singles.get(i2)).setShowProgress(false);
            }
            PersonNoteOneCourseActivity.this.adapter.refresh(PersonNoteOneCourseActivity.this.singles);
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i == 33) {
                try {
                    Log.d("johnson", "submit note result is " + str);
                    if (PersonNoteOneCourseActivity.this.createNoteDialog != null && PersonNoteOneCourseActivity.this.createNoteDialog.isShowing()) {
                        PersonNoteOneCourseActivity.this.createNoteDialog.dismiss();
                    }
                    JSONObject jSONObject = new JSONObject(str);
                    NoteItem noteItem = new NoteItem(PersonNoteOneCourseActivity.this.courseId, PersonNoteOneCourseActivity.this.course, jSONObject.getString("name"), 0, jSONObject.getInt("cfg"), jSONObject.getString("_id"), jSONObject.getString("uuid"), 1, false, false, false);
                    PersonNoteOneCourseActivity.this.updateSingles(noteItem);
                    PersonNoteOneCourseActivity.this.mManager.insertPersonNote(noteItem, PersonNoteOneCourseActivity.this.getMyInfo().getUserId());
                    PersonNoteOneCourseActivity.this.endCreate = true;
                    PersonNoteOneCourseActivity.this.singles.add(PersonNoteOneCourseActivity.this.singles.size() - 1, noteItem);
                    PersonNoteOneCourseActivity.this.adapter.refresh(PersonNoteOneCourseActivity.this.singles);
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (i == 34) {
                for (int i2 = 0; i2 < PersonNoteOneCourseActivity.this.syncDeleteCache.size(); i2++) {
                    PersonNoteOneCourseActivity personNoteOneCourseActivity = PersonNoteOneCourseActivity.this;
                    personNoteOneCourseActivity.deleteLocalNotes((NoteItem) personNoteOneCourseActivity.syncDeleteCache.get(i2));
                }
                PersonNoteOneCourseActivity.this.deleteAchieve();
                PersonNoteOneCourseActivity.this.deleteDialog.dismiss();
                return;
            }
            if (i != 36) {
                return;
            }
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                    NewNotePage newNotePage = new NewNotePage();
                    newNotePage.setBackUpOne("");
                    newNotePage.setBackUpTwo("");
                    newNotePage.setBackUpThree("");
                    newNotePage.setContent(jSONObject2.toString());
                    newNotePage.setCourse(PersonNoteOneCourseActivity.this.mClickNoteItem.getCourse());
                    newNotePage.setId(jSONObject2.getString("_id"));
                    newNotePage.setNote(PersonNoteOneCourseActivity.this.mClickNoteItem.getNoteName());
                    newNotePage.setNoteId(PersonNoteOneCourseActivity.this.mClickNoteItem.getPid());
                    newNotePage.setNoteUUID(PersonNoteOneCourseActivity.this.mClickNoteItem.getUuid());
                    newNotePage.setPageNumber(0);
                    newNotePage.setSingleType(PersonNoteOneCourseActivity.this.mClickNoteItem.getSingleNoteType());
                    newNotePage.setSync(1);
                    newNotePage.setType(14);
                    newNotePage.setUserId(PersonNoteOneCourseActivity.this.userInfo.getUserId());
                    newNotePage.setUuid(jSONObject2.getString("uuid"));
                    PersonNoteOneCourseActivity.this.mManager.checkNewNotePage(newNotePage);
                }
                for (int i4 = 0; i4 < PersonNoteOneCourseActivity.this.singles.size(); i4++) {
                    ((NoteItem) PersonNoteOneCourseActivity.this.singles.get(i4)).setShowProgress(false);
                }
                PersonNoteOneCourseActivity.this.adapter.refresh(PersonNoteOneCourseActivity.this.singles);
                PersonNoteOneCourseActivity personNoteOneCourseActivity2 = PersonNoteOneCourseActivity.this;
                personNoteOneCourseActivity2.loadLocalPersonNote(personNoteOneCourseActivity2.mClickNoteItem.getUuid());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    };

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.person_note_one_course_layout);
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
        this.llNoteMain = (LinearLayout) findViewById(R.id.llNoteMainLayout);
        this.rl_title = (RelativeLayout) findViewById(R.id.rl_title);
        this.tvTitle = (TextView) findViewById(R.id.tv_title_name);
        GridView gridView = (GridView) findViewById(R.id.gv_courses);
        this.gridview = gridView;
        gridView.setOnItemClickListener(this);
        this.gridview.setOnItemLongClickListener(this);
        this.ivDelete = (ImageView) findViewById(R.id.ivDelete);
        this.ivCancel = (ImageView) findViewById(R.id.ivCancel);
        this.ivBack = (ImageView) findViewById(R.id.ivBack);
        this.ivDelete.setOnClickListener(this);
        this.ivCancel.setOnClickListener(this);
        this.ivBack.setOnClickListener(this);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.llNoteMain.setBackgroundResource(R.drawable.lesson_note_backgorund);
            this.rl_title.setBackgroundColor(Color.parseColor("#27dfad"));
            this.ivDelete.setImageResource(R.drawable.person_note_item_delete);
            this.ivCancel.setImageResource(R.drawable.person_note_item_cancel);
            this.ivBack.setImageResource(R.drawable.practice_back);
            return;
        }
        if (ProtectedEyesUtils.getUIMode() == 1) {
            this.llNoteMain.setBackgroundResource(R.drawable.lesson_note_backgorund_eyes);
            this.rl_title.setBackgroundColor(Color.parseColor("#58605c"));
            this.ivDelete.setImageResource(R.drawable.person_note_item_delete_eyes);
            this.ivCancel.setImageResource(R.drawable.person_note_item_cancel_eyes);
            this.ivBack.setImageResource(R.drawable.practice_back_eyes);
        }
    }

    private void init() {
        this.mManager = DbManager.getInstance(this);
        this.noteList = (List) getIntent().getSerializableExtra("data");
        this.course = getIntent().getStringExtra("course");
        this.courseId = getIntent().getStringExtra("courseId");
        this.tvTitle.setText(this.course);
        createDialog();
        initDeleteDialog();
        for (int i = 0; i < this.noteList.size(); i++) {
            this.singles.add(this.noteList.get(i));
        }
        GridViewAdapter gridViewAdapter = new GridViewAdapter(this.singles);
        this.adapter = gridViewAdapter;
        this.gridview.setAdapter((ListAdapter) gridViewAdapter);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        for (int i = 0; i < this.singles.size(); i++) {
            this.singles.get(i).setPageNumber(this.mManager.getPersonNotePagesNumber(14, this.course, this.singles.get(i).getUuid(), getMyInfo().getUserId()));
        }
        GridViewAdapter gridViewAdapter = this.adapter;
        if (gridViewAdapter == null) {
            GridViewAdapter gridViewAdapter2 = new GridViewAdapter(this.singles);
            this.adapter = gridViewAdapter2;
            this.gridview.setAdapter((ListAdapter) gridViewAdapter2);
            return;
        }
        gridViewAdapter.refresh(this.singles);
    }

    private void initDeleteDialog() {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.note_delete_dialog_layout, (ViewGroup) null);
        this.deleteDialog = new Dialog(this, R.style.CustomDialog);
        int i = MoHenApplication.getWindowScreenSize()[0];
        if (i <= 1280) {
            this.deleteDialog.setContentView(viewInflate, new ViewGroup.LayoutParams(400, 259));
        } else if (i <= 2000) {
            this.deleteDialog.setContentView(viewInflate, new ViewGroup.LayoutParams(Videoio.CAP_UNICAP, 390));
        } else {
            this.deleteDialog.setContentView(viewInflate, new ViewGroup.LayoutParams(744, Videoio.CV_CAP_PROP_XI_CC_MATRIX_02));
        }
        this.deleteDialog.setCanceledOnTouchOutside(false);
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(R.id.rlAddCompositionDialog);
        final ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.loadingProgress);
        RelativeLayout relativeLayout2 = (RelativeLayout) viewInflate.findViewById(R.id.rlCancel);
        RelativeLayout relativeLayout3 = (RelativeLayout) viewInflate.findViewById(R.id.rlSure);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            relativeLayout.setBackgroundResource(R.drawable.note_delete_dialog_background);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            relativeLayout.setBackgroundResource(R.drawable.note_delete_dialog_background_eyes);
        }
        relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.person.note.PersonNoteOneCourseActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PersonNoteOneCourseActivity.this.deleteDialog.dismiss();
            }
        });
        relativeLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.person.note.PersonNoteOneCourseActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                progressBar.setVisibility(0);
                for (int i2 = 0; i2 < PersonNoteOneCourseActivity.this.singles.size(); i2++) {
                    ((NoteItem) PersonNoteOneCourseActivity.this.singles.get(i2)).setNeedCheck(false);
                }
                PersonNoteOneCourseActivity.this.adapter.refresh(PersonNoteOneCourseActivity.this.singles);
                PersonNoteOneCourseActivity.this.ivDelete.setVisibility(8);
                PersonNoteOneCourseActivity.this.ivCancel.setVisibility(8);
                PersonNoteOneCourseActivity.this.executeDeleteNotes();
            }
        });
        this.deleteDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.mohen.edu.main.person.note.PersonNoteOneCourseActivity.3
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                progressBar.setVisibility(8);
            }
        });
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        if (i == this.singles.size() - 1) {
            this.createNoteDialog.show();
            return;
        }
        if (isAnyCourseNoteLoading()) {
            parentToast(getString(R.string.pls_wait_when_other_person_note_request));
            return;
        }
        this.mClickNoteItem = this.singles.get(i);
        if (ToolsUtil.networkIsAvaliable(this)) {
            this.singles.get(i).setShowProgress(true);
            this.adapter.refresh(this.singles);
            if (this.mClickNoteItem.getPid().equals("")) {
                parentToast("当前笔记本未同步，请等待笔记本同步");
                syncOnePersonNote(this.mClickNoteItem);
                return;
            } else {
                requestPersonNoteData(this.mClickNoteItem);
                return;
            }
        }
        parentToast("请检测网络设置");
    }

    private void syncLocalPersonNotePage(NoteItem noteItem) {
        List<NewPersonNotePage> listQueryPersonNotePagesByParent = this.mManager.queryPersonNotePagesByParent(noteItem, 0, this.userInfo.getUserId());
        if (listQueryPersonNotePagesByParent.size() == 0) {
            loadLocalPersonNote(this.mClickNoteItem.getUuid());
        } else {
            this.mSubmitRunnable = new SubmitRunnable(listQueryPersonNotePagesByParent);
            new Thread(this.mSubmitRunnable).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadLocalPersonNote(String str) {
        startPersonNotePageActivity(this.mManager.queryAllPersonNotePages(str, this.userInfo.getUserId()));
    }

    private void syncOnePersonNote(NoteItem noteItem) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("MySpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("newNote"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("name", Configure.transferUrl(noteItem.getNoteName()));
        serviceIntent.putExtra("type", Configure.transferUrl(noteItem.getSingleNoteType() + ""));
        serviceIntent.putExtra("subid", Configure.transferUrl(MoHenApplication.getCourseId(noteItem.getCourse(), this.mManager.getCourseList(this))));
        serviceIntent.putExtra("uuid", Configure.transferUrl(noteItem.getUuid()));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 33);
        bindService(serviceIntent, this.conn, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeDeleteNotes() {
        this.localDeleteCache.clear();
        this.syncDeleteCache.clear();
        for (int i = 0; i < this.singles.size(); i++) {
            if (this.singles.get(i).isSelected()) {
                if (this.singles.get(i).getSync() == 0) {
                    this.localDeleteCache.add(this.singles.get(i));
                    deleteLocalNotes(this.singles.get(i));
                } else {
                    this.syncDeleteCache.add(this.singles.get(i));
                }
            }
        }
        this.adapter.refresh(this.singles);
        if (this.syncDeleteCache.size() != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < this.syncDeleteCache.size(); i2++) {
                sb.append(this.syncDeleteCache.get(i2).getPid() + LatexConstant.COMMA);
            }
            deleteSyncedNotes(sb.toString().substring(0, sb.toString().length() - 1));
            return;
        }
        deleteAchieve();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteAchieve() {
        for (int i = 0; i < this.localDeleteCache.size(); i++) {
            this.singles.remove(this.localDeleteCache.get(i));
        }
        for (int i2 = 0; i2 < this.syncDeleteCache.size(); i2++) {
            this.singles.remove(this.syncDeleteCache.get(i2));
        }
        for (int i3 = 0; i3 < this.singles.size(); i3++) {
            this.singles.get(i3).setSelected(false);
        }
        this.adapter.refresh(this.singles);
    }

    private void deleteSyncedNotes(String str) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("MySpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("deleteNode"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("ids", Configure.transferUrl(str));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 34);
        bindService(serviceIntent, this.conn, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteLocalNotes(NoteItem noteItem) {
        List<PersonNoteSinglePageEntity> listQueryAllPersonNotePages = this.mManager.queryAllPersonNotePages(noteItem.getUuid(), this.userInfo.getUserId());
        for (int i = 0; i < listQueryAllPersonNotePages.size(); i++) {
            deletePersonNoteFile(ContentParser.getPersonNoteLocusPath(listQueryAllPersonNotePages.get(i).getUuid()));
            deletePersonNoteFile(ContentParser.getPersonNoteLocusThrumb(listQueryAllPersonNotePages.get(i).getUuid()));
            this.mManager.deletePersonNotePage(listQueryAllPersonNotePages.get(i));
        }
        this.mManager.deletePersonNote(noteItem);
    }

    private void requestPersonNoteData(NoteItem noteItem) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("MySpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getPages"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("id", Configure.transferUrl(noteItem.getPid()));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 36);
        bindService(serviceIntent, this.conn, 1);
    }

    class GridViewAdapter extends BaseAdapter {
        private List<NoteItem> singles;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        public GridViewAdapter(List<NoteItem> list) {
            this.singles = list;
            if (PersonNoteOneCourseActivity.this.isExistAddNewNoteBook(list)) {
                return;
            }
            this.singles.add(new NoteItem(PersonNoteOneCourseActivity.this.courseId, PersonNoteOneCourseActivity.this.course, "none", 0, 0, "", "", 0, false, false, false));
        }

        public void refresh(List<NoteItem> list) {
            this.singles = list;
            if (!PersonNoteOneCourseActivity.this.isExistAddNewNoteBook(list)) {
                this.singles.add(new NoteItem(PersonNoteOneCourseActivity.this.courseId, PersonNoteOneCourseActivity.this.course, "none", 0, 0, "", "", 0, false, false, false));
            }
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.singles.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.singles.get(i);
        }

        @Override // android.widget.Adapter
        public View getView(final int i, View view, ViewGroup viewGroup) {
            ViewHelper viewHelper = new ViewHelper();
            View viewInflate = LayoutInflater.from(PersonNoteOneCourseActivity.this).inflate(R.layout.person_note_one_course_grid_item, viewGroup, false);
            viewHelper.courseItem = (RelativeLayout) viewInflate.findViewById(R.id.course_background);
            viewHelper.rlNumberArea = (RelativeLayout) viewInflate.findViewById(R.id.rlNumberArea);
            viewHelper.tvPageNumber = (TextView) viewInflate.findViewById(R.id.tvPageNumber);
            viewHelper.tvNoteName = (TextView) viewInflate.findViewById(R.id.tvNoteName);
            viewHelper.cbNoteCheck = (CheckBox) viewInflate.findViewById(R.id.cbNoteCheck);
            viewHelper.loading = (ProgressBar) viewInflate.findViewById(R.id.loadingProgress);
            viewInflate.setTag(viewHelper);
            if (i == this.singles.size() - 1) {
                viewHelper.rlNumberArea.setVisibility(8);
                viewHelper.cbNoteCheck.setVisibility(8);
                viewHelper.tvNoteName.setVisibility(8);
                viewHelper.tvPageNumber.setVisibility(8);
                viewHelper.loading.setVisibility(8);
                if (ProtectedEyesUtils.getUIMode() == 0) {
                    viewHelper.courseItem.setBackgroundResource(R.drawable.notes_new);
                } else if (ProtectedEyesUtils.getUIMode() == 1) {
                    viewHelper.courseItem.setBackgroundResource(R.drawable.notes_new_eyes);
                }
            } else {
                viewHelper.rlNumberArea.setVisibility(0);
                viewHelper.tvNoteName.setVisibility(0);
                viewHelper.tvPageNumber.setVisibility(0);
                if (this.singles.get(i).isShowProgress()) {
                    viewHelper.loading.setVisibility(0);
                } else {
                    viewHelper.loading.setVisibility(8);
                }
                viewHelper.courseItem.setBackgroundResource(PersonNoteOneCourseActivity.this.getNoteBackground(this.singles.get(i).getSingleNoteType()));
                viewHelper.tvPageNumber.setText(this.singles.get(i).getPageNumber() + "");
                viewHelper.tvNoteName.setText(this.singles.get(i).getNoteName());
                if (this.singles.get(i).isNeedCheck()) {
                    viewHelper.cbNoteCheck.setVisibility(0);
                } else {
                    viewHelper.cbNoteCheck.setVisibility(8);
                }
                if (this.singles.get(i).isSelected()) {
                    viewHelper.cbNoteCheck.setChecked(true);
                } else {
                    viewHelper.cbNoteCheck.setChecked(false);
                }
                if (ProtectedEyesUtils.getUIMode() == 0) {
                    viewHelper.rlNumberArea.setBackgroundResource(R.drawable.person_note_page_number_background);
                    viewHelper.cbNoteCheck.setButtonDrawable(R.drawable.checkbox_seletor);
                } else if (ProtectedEyesUtils.getUIMode() == 1) {
                    viewHelper.rlNumberArea.setBackgroundResource(R.drawable.person_note_page_number_background_eyes);
                    viewHelper.cbNoteCheck.setButtonDrawable(R.drawable.checkbox_seletor_eyes);
                }
            }
            viewHelper.cbNoteCheck.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.mohen.edu.main.person.note.PersonNoteOneCourseActivity.GridViewAdapter.1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    if (z) {
                        ((NoteItem) GridViewAdapter.this.singles.get(i)).setSelected(true);
                    } else {
                        ((NoteItem) GridViewAdapter.this.singles.get(i)).setSelected(false);
                    }
                }
            });
            return viewInflate;
        }

        class ViewHelper {
            CheckBox cbNoteCheck;
            RelativeLayout courseItem;
            ProgressBar loading;
            RelativeLayout rlNumberArea;
            TextView tvNoteName;
            TextView tvPageNumber;

            ViewHelper() {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getNoteBackground(int i) {
        if (ProtectedEyesUtils.getUIMode() == 0) {
            if (i == 2) {
                return R.drawable.notes_space;
            }
            if (i == 0) {
                return R.drawable.notes_english;
            }
            if (i == 1) {
                return R.drawable.notes_tiaotge;
            }
            return i == 3 ? R.drawable.notes_tianzige : R.drawable.notes_space;
        }
        if (ProtectedEyesUtils.getUIMode() != 1 || i == 2) {
            return R.drawable.notes_space_eyes;
        }
        if (i == 0) {
            return R.drawable.notes_english_eyes;
        }
        if (i == 1) {
            return R.drawable.notes_tiaotge_eyes;
        }
        return i == 3 ? R.drawable.notes_tianzige_eyes : R.drawable.notes_space_eyes;
    }

    private boolean isAnyCourseNoteLoading() {
        for (int i = 0; i < this.singles.size(); i++) {
            if (this.singles.get(i).isShowProgress()) {
                return true;
            }
        }
        return false;
    }

    private void createDialog() {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.dailog_add_person_note, (ViewGroup) null);
        this.createNoteDialog = new Dialog(this, R.style.CustomDialog);
        int i = MoHenApplication.getWindowScreenSize()[0];
        if (i <= 1280) {
            this.createNoteDialog.setContentView(viewInflate, new ViewGroup.LayoutParams(Videoio.CV_CAP_PROP_XI_DEBOUNCE_T0, 308));
        } else if (i <= 2000) {
            this.createNoteDialog.setContentView(viewInflate, new ViewGroup.LayoutParams(MetaDo.META_CREATEPENINDIRECT, Videoio.CV_CAP_PROP_XI_IMAGE_DATA_BIT_DEPTH));
        } else {
            this.createNoteDialog.setContentView(viewInflate, new ViewGroup.LayoutParams(953, 575));
        }
        this.createNoteDialog.setCanceledOnTouchOutside(true);
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(R.id.rlAddPersonNoteDialogAll);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.ivBlankNote);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.ivLineNote);
        ImageView imageView3 = (ImageView) viewInflate.findViewById(R.id.ivRectNote);
        ImageView imageView4 = (ImageView) viewInflate.findViewById(R.id.ivEnglishNote);
        RelativeLayout relativeLayout2 = (RelativeLayout) viewInflate.findViewById(R.id.rlCancel);
        RelativeLayout relativeLayout3 = (RelativeLayout) viewInflate.findViewById(R.id.rlSure);
        viewInflate.findViewById(R.id.cancel_add_note).setOnClickListener(this);
        imageView.setOnClickListener(this);
        imageView2.setOnClickListener(this);
        imageView3.setOnClickListener(this);
        imageView4.setOnClickListener(this);
        relativeLayout2.setOnClickListener(this);
        relativeLayout3.setOnClickListener(this);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            relativeLayout.setBackgroundResource(R.drawable.add_person_note_dailog_background);
            imageView.setImageResource(R.drawable.notes_icon_space);
            imageView2.setImageResource(R.drawable.notes_icon_tiao);
            imageView3.setImageResource(R.drawable.notes_icon_tian);
            imageView4.setImageResource(R.drawable.notes_icon_english);
            imageView.setBackgroundResource(R.drawable.person_note_choice);
            imageView2.setBackgroundResource(R.drawable.person_note_choice);
            imageView3.setBackgroundResource(R.drawable.person_note_choice);
            imageView4.setBackgroundResource(R.drawable.person_note_choice);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            relativeLayout.setBackgroundResource(R.drawable.add_person_note_dailog_background_eyes);
            imageView.setImageResource(R.drawable.notes_icon_space_eyes);
            imageView2.setImageResource(R.drawable.notes_icon_tiao_eyes);
            imageView3.setImageResource(R.drawable.notes_icon_tian_eyes);
            imageView4.setImageResource(R.drawable.notes_icon_english_eyes);
            imageView.setBackgroundResource(R.drawable.person_note_choice_eyes);
            imageView2.setBackgroundResource(R.drawable.person_note_choice_eyes);
            imageView3.setBackgroundResource(R.drawable.person_note_choice_eyes);
            imageView4.setBackgroundResource(R.drawable.person_note_choice_eyes);
        }
        this.choiceView = new View[]{viewInflate.findViewById(R.id.ivBlankNote), viewInflate.findViewById(R.id.ivLineNote), viewInflate.findViewById(R.id.ivRectNote), viewInflate.findViewById(R.id.ivEnglishNote)};
        EditText editText = (EditText) viewInflate.findViewById(R.id.et_input_note);
        this.etInput = editText;
        editText.addTextChangedListener(this);
        if (DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21) {
            this.etInput.setTextSize(12.0f);
        }
        this.createNoteDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.mohen.edu.main.person.note.PersonNoteOneCourseActivity.6
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                PersonNoteOneCourseActivity.this.etInput.setText("");
            }
        });
    }

    class SubmitRunnable implements Runnable {
        private List<NewPersonNotePage> needSubmitPages;

        public SubmitRunnable(List<NewPersonNotePage> list) {
            this.needSubmitPages = list;
        }

        public SubmitRunnable() {
            this.needSubmitPages = new ArrayList();
        }

        public synchronized void addSubmitPage(NewPersonNotePage newPersonNotePage) {
            if (!this.needSubmitPages.contains(newPersonNotePage)) {
                this.needSubmitPages.add(newPersonNotePage);
            }
        }

        public synchronized void removeSubmitPage(NewPersonNotePage newPersonNotePage) {
            for (int i = 0; i < this.needSubmitPages.size(); i++) {
                if (newPersonNotePage.getId().equals(this.needSubmitPages.get(i).getId()) || newPersonNotePage.getUuid().equals(this.needSubmitPages.get(i).getUuid())) {
                    this.needSubmitPages.remove(i);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    if (this.needSubmitPages.size() == 0) {
                        synchronized (PersonNoteOneCourseActivity.this.lockObject) {
                            PersonNoteOneCourseActivity.this.lockObject.wait();
                        }
                    } else {
                        PersonNoteOneCourseActivity.this.mCurPageItem = this.needSubmitPages.get(0);
                        synchronized (PersonNoteOneCourseActivity.this.lockObject) {
                            PersonNoteOneCourseActivity.this.lockObject.wait();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
        }
    }

    private void startPersonNotePageActivity(List<PersonNoteSinglePageEntity> list) {
        Intent intent = new Intent();
        intent.setClass(this, NewPersonNoteActivity.class);
        intent.putExtra("item", this.mClickNoteItem);
        intent.putExtra("position", 0);
        startActivity(intent);
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
        for (int i2 = 0; i2 < this.singles.size(); i2++) {
            this.singles.get(i2).setNeedCheck(true);
        }
        this.adapter.refresh(this.singles);
        this.ivDelete.setVisibility(0);
        this.ivCancel.setVisibility(0);
        return false;
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.btn_ok) {
            if (this.etInput.getText().toString().equals("")) {
                parentToast("请输入要创建的笔记本名");
                return;
            }
            if (this.noteChoiceType == -1) {
                parentToast("请选择笔记本类型");
                return;
            }
            List<NoteItem> listQueryPersonNote = this.mManager.queryPersonNote(this.course, this.userInfo.getUserId());
            Log.d("johnson", "curNoteItem size is " + listQueryPersonNote.size());
            for (int i = 0; i < listQueryPersonNote.size(); i++) {
                Log.d("johnson", "exeist note " + listQueryPersonNote.get(i).getNoteName());
                if (listQueryPersonNote.get(i).getNoteName().equals(this.etInput.getText().toString())) {
                    parentToast("存在同名的笔记本，请重新命名");
                    return;
                }
            }
            syncOnePersonNote(new NoteItem(this.courseId, this.course, this.etInput.getText().toString(), 0, this.noteChoiceType, "", Configure.getRandomUUID(), 0, false, false, false));
            return;
        }
        if (view.getId() == R.id.btn_cancel) {
            this.createNoteDialog.dismiss();
            return;
        }
        if (view.getId() == R.id.rlCancel) {
            this.createNoteDialog.dismiss();
            return;
        }
        if (view.getId() == R.id.rlSure) {
            if (this.etInput.getText().toString().equals("")) {
                parentToast("请输入要创建的笔记本名");
                return;
            }
            if (this.noteChoiceType == -1) {
                parentToast("请选择笔记本类型");
                return;
            }
            if (this.endCreate) {
                List<NoteItem> listQueryPersonNote2 = this.mManager.queryPersonNote(this.course, this.userInfo.getUserId());
                Log.d("johnson", "curNoteItem size is " + listQueryPersonNote2.size());
                for (int i2 = 0; i2 < listQueryPersonNote2.size(); i2++) {
                    Log.d("johnson", "exeist note " + listQueryPersonNote2.get(i2).getNoteName());
                    if (listQueryPersonNote2.get(i2).getNoteName().equals(this.etInput.getText().toString())) {
                        parentToast("存在同名的笔记本，请重新命名");
                        return;
                    }
                }
                NoteItem noteItem = new NoteItem(this.courseId, this.course, this.etInput.getText().toString(), 0, this.noteChoiceType, "", Configure.getRandomUUID(), 0, false, false, false);
                this.endCreate = false;
                syncOnePersonNote(noteItem);
                return;
            }
            return;
        }
        if (view.getId() == R.id.cancel_add_note) {
            this.createNoteDialog.dismiss();
            return;
        }
        if (view.getId() == R.id.ivBlankNote) {
            switchNoteChoice(view);
            return;
        }
        if (view.getId() == R.id.ivLineNote) {
            switchNoteChoice(view);
            return;
        }
        if (view.getId() == R.id.ivRectNote) {
            switchNoteChoice(view);
            return;
        }
        if (view.getId() == R.id.ivEnglishNote) {
            switchNoteChoice(view);
            return;
        }
        if (view.getId() == R.id.ivDelete) {
            if (isSelectAnyNoteDelete()) {
                this.deleteDialog.show();
                return;
            } else {
                parentToast("please choose note book you want delete");
                return;
            }
        }
        if (view.getId() == R.id.ivCancel) {
            for (int i3 = 0; i3 < this.singles.size(); i3++) {
                this.singles.get(i3).setNeedCheck(false);
                this.singles.get(i3).setSelected(false);
            }
            this.adapter.refresh(this.singles);
            this.ivDelete.setVisibility(8);
            this.ivCancel.setVisibility(8);
            return;
        }
        if (view.getId() == R.id.ivBack) {
            finish();
        }
    }

    private void switchNoteChoice(View view) {
        int i = 0;
        while (true) {
            View[] viewArr = this.choiceView;
            if (i >= viewArr.length) {
                break;
            }
            viewArr[i].setSelected(false);
            i++;
        }
        view.setSelected(true);
        if (view.getId() == R.id.ivBlankNote) {
            this.noteChoiceType = 2;
            return;
        }
        if (view.getId() == R.id.ivLineNote) {
            this.noteChoiceType = 1;
        } else if (view.getId() == R.id.ivRectNote) {
            this.noteChoiceType = 3;
        } else if (view.getId() == R.id.ivEnglishNote) {
            this.noteChoiceType = 0;
        }
    }

    private boolean isSelectAnyNoteDelete() {
        for (int i = 0; i < this.singles.size(); i++) {
            if (this.singles.get(i).isSelected()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSingles(NoteItem noteItem) {
        for (int i = 0; i < this.singles.size(); i++) {
            if (noteItem.getNoteName().equals(this.singles.get(i).getNoteName())) {
                this.singles.set(i, noteItem);
            }
        }
    }

    private void deletePersonNoteFile(String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isExistAddNewNoteBook(List<NoteItem> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getNoteName().equals("none")) {
                return true;
            }
        }
        return false;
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
}
