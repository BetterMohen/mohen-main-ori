package com.mohen.edu.main.error.note;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewCourse;
import com.mohen.edu.main.database.entity.NewNotePage;
import com.mohen.edu.main.database.entity.UserAction;
import com.mohen.edu.main.lesson.note.LessonNoteChoiceEntity;
import com.mohen.edu.main.lesson.note.LessonNoteEntity;
import com.mohen.edu.main.note.update.CourseHelper;
import com.mohen.edu.main.note.update.NewScreenNoteActivity;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CaptureNoteActivity extends BaseActivity implements AdapterView.OnItemClickListener, CaptureNoteRootHelper.GetRootListener {
    public static final int TYPE_DIRECT = 0;
    public static final int TYPE_SAVE = 1;
    protected GridViewAdapter adapter;
    protected List<NewCourse> courseList;
    protected NewCourse curClickCourse;
    protected GridView gridview;
    private IHttpService iHttpService;
    protected LinearLayout llNoteMainLayout;
    private CaptureNoteRootHelper mCaptureHelper;
    protected DbManager mManager;
    protected RelativeLayout rl_title;
    private String rootId;
    protected TextView tvTitle;
    private UserInfo userInfo;
    protected List<LessonNoteEntity> lessons = new ArrayList();
    protected List<LessonNoteChoiceEntity> gridData = new ArrayList();
    private int type = 0;
    private String saveUUID = "";
    private boolean isSavingRecord = false;
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.error.note.CaptureNoteActivity.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                CaptureNoteActivity captureNoteActivity = CaptureNoteActivity.this;
                captureNoteActivity.unbindService(captureNoteActivity.conn);
            }
            CaptureNoteActivity.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                CaptureNoteActivity.this.iHttpService.registorCallback(CaptureNoteActivity.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            CaptureNoteActivity.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new ICallback.Stub() { // from class: com.mohen.edu.main.error.note.CaptureNoteActivity.2
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i != 36) {
                return;
            }
            for (int i2 = 0; i2 < CaptureNoteActivity.this.lessons.size(); i2++) {
                CaptureNoteActivity.this.lessons.get(i2).setLoading(false);
            }
            CaptureNoteActivity.this.adapter.refresh(CaptureNoteActivity.this.lessons);
            CaptureNoteActivity.this.parentToast("获取数据失败，请检查网络设置");
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i != 36) {
                return;
            }
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    NewNotePage newNotePage = new NewNotePage();
                    newNotePage.setBackUpOne("");
                    newNotePage.setBackUpTwo("");
                    newNotePage.setBackUpThree("");
                    newNotePage.setContent(jSONObject.toString());
                    newNotePage.setCourse(CaptureNoteActivity.this.curClickCourse.getName());
                    newNotePage.setId(jSONObject.getString("_id"));
                    newNotePage.setNote(CaptureNoteActivity.this.curClickCourse.getName());
                    newNotePage.setNoteId(CaptureNoteActivity.this.mManager.getCaptureNoteRootId(CaptureNoteActivity.this.curClickCourse.getId(), CaptureNoteActivity.this.userInfo.getUserId()));
                    newNotePage.setNoteUUID("");
                    newNotePage.setPageNumber(0);
                    newNotePage.setSingleType(2);
                    newNotePage.setSync(1);
                    newNotePage.setType(10);
                    newNotePage.setUserId(CaptureNoteActivity.this.userInfo.getUserId());
                    newNotePage.setUuid(jSONObject.getString("uuid"));
                    CaptureNoteActivity.this.mManager.updateNewNotePage(newNotePage);
                }
                for (int i3 = 0; i3 < CaptureNoteActivity.this.lessons.size(); i3++) {
                    CaptureNoteActivity.this.lessons.get(i3).setLoading(false);
                }
                CaptureNoteActivity.this.adapter.refresh(CaptureNoteActivity.this.lessons);
                CaptureNoteActivity.this.startEditScreenNotePage();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.lesson_note_layout);
        UserInfo myInfo = getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
        } else {
            init();
        }
    }

    protected void init() {
        this.type = getIntent().getIntExtra("type", 0);
        this.llNoteMainLayout = (LinearLayout) findViewById(R.id.llNoteMainLayout);
        this.rl_title = (RelativeLayout) findViewById(R.id.rl_title);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.llNoteMainLayout.setBackgroundResource(R.drawable.lesson_note_backgorund);
            this.rl_title.setBackgroundColor(Color.parseColor("#4cc389"));
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.llNoteMainLayout.setBackgroundResource(R.drawable.lesson_note_backgorund_eyes);
            this.rl_title.setBackgroundColor(Color.parseColor("#6f6f6f"));
        }
        TextView textView = (TextView) findViewById(R.id.tv_title_name);
        this.tvTitle = textView;
        int i = this.type;
        if (i == 1) {
            this.saveUUID = getIntent().getStringExtra("uuid");
            this.tvTitle.setText(getString(R.string.capture_note_title) + getString(R.string.shot_capture_add_title_desc));
        } else if (i == 0) {
            textView.setText(getString(R.string.capture_note_title));
        }
        GridView gridView = (GridView) findViewById(R.id.gv_courses);
        this.gridview = gridView;
        gridView.setOnItemClickListener(this);
        this.mManager = DbManager.getInstance(this);
        CaptureNoteRootHelper captureNoteRootHelper = new CaptureNoteRootHelper(this);
        this.mCaptureHelper = captureNoteRootHelper;
        captureNoteRootHelper.setGetRootListener(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.type = intent.getIntExtra("type", 0);
        TextView textView = (TextView) findViewById(R.id.tv_title_name);
        this.tvTitle = textView;
        int i = this.type;
        if (i == 1) {
            this.saveUUID = intent.getStringExtra("uuid");
            this.tvTitle.setText(getString(R.string.capture_note_title) + getString(R.string.shot_capture_add_title_desc));
        } else if (i == 0) {
            textView.setText(getString(R.string.capture_note_title));
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.lessons.clear();
        this.courseList = this.mManager.getCourseList(this);
        for (int i = 0; i < this.courseList.size(); i++) {
            List<NewNotePage> listQueryNotePages = this.mManager.queryNotePages(10, this.courseList.get(i).getName(), 0L, getMyInfo().getUserId());
            this.lessons.add(new LessonNoteEntity(this.courseList.get(i).getName(), listQueryNotePages.size(), newGetLastChangedDate(listQueryNotePages), false));
        }
        GridViewAdapter gridViewAdapter = this.adapter;
        if (gridViewAdapter == null) {
            GridViewAdapter gridViewAdapter2 = new GridViewAdapter(this.lessons);
            this.adapter = gridViewAdapter2;
            this.gridview.setAdapter((ListAdapter) gridViewAdapter2);
            return;
        }
        gridViewAdapter.refresh(this.lessons);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.curClickCourse = this.courseList.get(i);
        CourseHelper.getInstance(this).setCurCourse(this.curClickCourse.getName());
        this.mCaptureHelper.checkNoteRoot(this.courseList.get(i).getName(), this.courseList.get(i).getId(), this.userInfo.getUserKey(), this.userInfo.getUserId(), i);
    }

    private void dealWithClick(String str, int i) {
        int i2 = this.type;
        if (i2 == 0) {
            if (isAnyCourseNoteLoading()) {
                ((BaseActivity) this.mContext).parentToast("one course note is loading, please wait~");
                return;
            }
            this.lessons.get(i).setLoading(true);
            this.adapter.refresh(this.lessons);
            syncCapturePages(str);
            return;
        }
        if (i2 != 1 || this.isSavingRecord) {
            return;
        }
        this.isSavingRecord = true;
        NewCourse newCourse = this.courseList.get(i);
        NewNotePage newNotePage = new NewNotePage();
        newNotePage.setBackUpOne("");
        newNotePage.setBackUpTwo("");
        newNotePage.setBackUpThree("");
        newNotePage.setContent("");
        newNotePage.setCourse(newCourse.getName());
        newNotePage.setId("");
        newNotePage.setNote(newCourse.getName());
        newNotePage.setNoteId(str);
        newNotePage.setNoteUUID("");
        newNotePage.setPageNumber(0);
        newNotePage.setSingleType(2);
        newNotePage.setSync(0);
        newNotePage.setType(10);
        newNotePage.setUserId(getMyInfo().getUserId());
        newNotePage.setUuid(this.saveUUID);
        newNotePage.setTime(System.currentTimeMillis());
        this.mManager.updateNewNotePage(newNotePage);
        startEditScreenNotePage();
        this.isSavingRecord = false;
    }

    private void syncCapturePages(String str) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("MySpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getPages"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("id", Configure.transferUrl(str));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 36);
        bindService(serviceIntent, this.conn, 1);
    }

    private boolean isAnyCourseNoteLoading() {
        for (int i = 0; i < this.lessons.size(); i++) {
            if (this.lessons.get(i).isLoading()) {
                return true;
            }
        }
        return false;
    }

    protected class GridViewAdapter extends BaseAdapter {
        private List<LessonNoteEntity> lessons;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        public GridViewAdapter(List<LessonNoteEntity> list) {
            this.lessons = list;
        }

        public void refresh(List<LessonNoteEntity> list) {
            this.lessons = list;
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.lessons.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.lessons.get(i);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View viewInflate;
            ViewHelper viewHelper;
            if (view == null) {
                viewHelper = new ViewHelper();
                viewInflate = LayoutInflater.from(CaptureNoteActivity.this).inflate(R.layout.lesson_note_grid_item, viewGroup, false);
                viewHelper.courseItem = (RelativeLayout) viewInflate.findViewById(R.id.course_background);
                viewHelper.ivPageNumberIcon = (ImageView) viewInflate.findViewById(R.id.ivPageNumberIcon);
                viewHelper.ivLastChangeDateIcon = (ImageView) viewInflate.findViewById(R.id.ivLastChangeDateIcon);
                viewHelper.tvCourseName = (TextView) viewInflate.findViewById(R.id.tvCourseName);
                viewHelper.tvPageNumber = (TextView) viewInflate.findViewById(R.id.tvPageNumber);
                viewHelper.tvLastChangedDate = (TextView) viewInflate.findViewById(R.id.tvLastChangedDate);
                viewHelper.loading = (ProgressBar) viewInflate.findViewById(R.id.loadingProgress);
                viewInflate.setTag(viewHelper);
            } else {
                viewInflate = view;
                viewHelper = (ViewHelper) view.getTag();
            }
            if (this.lessons.get(i).isLoading()) {
                viewHelper.loading.setVisibility(0);
            } else {
                viewHelper.loading.setVisibility(8);
            }
            viewHelper.courseItem.setBackgroundResource(CaptureNoteActivity.this.getCourseBackground(this.lessons.get(i).getCourseName()));
            viewHelper.tvCourseName.setText(this.lessons.get(i).getCourseName());
            viewHelper.tvPageNumber.setText(CaptureNoteActivity.this.getString(R.string.lesson_note_course_total_page, new Object[]{this.lessons.get(i).getPageNumber() + ""}));
            String lastChangedDate = this.lessons.get(i).getLastChangedDate();
            if (!lastChangedDate.equalsIgnoreCase("")) {
                viewHelper.tvLastChangedDate.setText(lastChangedDate);
            }
            if (ProtectedEyesUtils.getUIMode() == 0) {
                viewHelper.tvCourseName.setTextColor(Color.parseColor("#eca015"));
                viewHelper.ivPageNumberIcon.setImageResource(R.drawable.classnotes_page);
                viewHelper.ivLastChangeDateIcon.setImageResource(R.drawable.classnotes_time);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                viewHelper.tvCourseName.setTextColor(Color.parseColor("#e9e4e4"));
                viewHelper.ivPageNumberIcon.setImageResource(R.drawable.classnotes_page_eyes);
                viewHelper.ivLastChangeDateIcon.setImageResource(R.drawable.classnotes_time_eyes);
            }
            return viewInflate;
        }

        class ViewHelper {
            RelativeLayout courseItem;
            ImageView ivLastChangeDateIcon;
            ImageView ivPageNumberIcon;
            ProgressBar loading;
            TextView tvCourseName;
            TextView tvLastChangedDate;
            TextView tvPageNumber;

            ViewHelper() {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCourseBackground(String str) {
        int i = 0;
        if (ProtectedEyesUtils.getUIMode() == 0) {
            String[] stringArray = this.mContext.getResources().getStringArray(R.array.course_array);
            TypedArray typedArrayObtainTypedArray = this.mContext.getResources().obtainTypedArray(R.array.lesson_note_course_background);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr = new int[length];
            for (int i2 = 0; i2 < length; i2++) {
                iArr[i2] = typedArrayObtainTypedArray.getResourceId(i2, 0);
            }
            typedArrayObtainTypedArray.recycle();
            while (i < stringArray.length) {
                if (str.equalsIgnoreCase(stringArray[i])) {
                    return iArr[i];
                }
                i++;
            }
            return R.drawable.classnotes_icon_default;
        }
        if (ProtectedEyesUtils.getUIMode() != 1) {
            return R.drawable.classnotes_icon_default;
        }
        String[] stringArray2 = this.mContext.getResources().getStringArray(R.array.course_array);
        TypedArray typedArrayObtainTypedArray2 = this.mContext.getResources().obtainTypedArray(R.array.lesson_note_course_background_eyes);
        int length2 = typedArrayObtainTypedArray2.length();
        int[] iArr2 = new int[length2];
        for (int i3 = 0; i3 < length2; i3++) {
            iArr2[i3] = typedArrayObtainTypedArray2.getResourceId(i3, 0);
        }
        typedArrayObtainTypedArray2.recycle();
        while (i < stringArray2.length) {
            if (str.equalsIgnoreCase(stringArray2[i])) {
                return iArr2[i];
            }
            i++;
        }
        return R.drawable.classnotes_icon_default_eyes;
    }

    private String newGetLastChangedDate(List<NewNotePage> list) {
        int i;
        boolean z;
        if (list.size() == 0) {
            return "";
        }
        int i2 = 0;
        while (true) {
            if (i2 >= list.size()) {
                z = false;
                break;
            }
            if (!list.get(i2).getContent().equalsIgnoreCase("")) {
                z = true;
                break;
            }
            i2++;
        }
        if (!z) {
            return "";
        }
        int i3 = ContentParser.parserDate(list.get(0).getContent());
        for (i = 1; i < list.size(); i++) {
            if (ContentParser.parserDate(list.get(i).getContent()) > i3) {
                i3 = ContentParser.parserDate(list.get(i).getContent());
            }
        }
        return DateUtil.transferDateString(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startEditScreenNotePage() {
        this.gridData.clear();
        List<NewNotePage> listQueryNotePages = this.mManager.queryNotePages(10, CourseHelper.getInstance(this).getCurCourse(), 0L, getMyInfo().getUserId());
        int i = 0;
        while (i < listQueryNotePages.size()) {
            LessonNoteChoiceEntity lessonNoteChoiceEntity = new LessonNoteChoiceEntity();
            int i2 = i + 1;
            lessonNoteChoiceEntity.setNumber(i2);
            lessonNoteChoiceEntity.setDate(DateUtil.transferDateString(ContentParser.parserDate(listQueryNotePages.get(i).getContent())));
            lessonNoteChoiceEntity.setKnowledge(ContentParser.parserKnowledgeInfo(listQueryNotePages.get(i).getContent()));
            lessonNoteChoiceEntity.setBitmapPath(ContentParser.getQuestionSourcePath(listQueryNotePages.get(i).getContent(), this.userInfo.getUserId()));
            lessonNoteChoiceEntity.setNoteId(ContentParser.parserBmpId(listQueryNotePages.get(i).getContent()));
            lessonNoteChoiceEntity.setContent(listQueryNotePages.get(i).getContent());
            this.gridData.add(lessonNoteChoiceEntity);
            i = i2;
        }
        if (this.gridData.size() == 0) {
            parentToast("该科目下没有截屏笔记");
            for (int i3 = 0; i3 < this.lessons.size(); i3++) {
                this.lessons.get(i3).setLoading(false);
                this.adapter.refresh(this.lessons);
            }
            return;
        }
        if (listQueryNotePages.size() == 0) {
            MoHenApplication.moHenSelf.showToast(getString(R.string.capture_note_no_resource));
            return;
        }
        Intent intent = new Intent();
        intent.setClass(this, NewScreenNoteActivity.class);
        startActivity(intent);
    }

    @Override // com.mohen.edu.main.error.note.CaptureNoteRootHelper.GetRootListener
    public void getRootSuccess(String str, int i) {
        this.rootId = str;
        dealWithClick(str, i);
    }

    @Override // com.mohen.edu.main.error.note.CaptureNoteRootHelper.GetRootListener
    public void getRootFail(String str, int i) {
        parentToast("获取截屏笔记根目录失败，请检查网络设置");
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
            contentValues.put("name", "截屏笔记");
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
