package com.mohen.edu.main.lesson.note;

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
import com.mohen.edu.main.note.update.CourseHelper;
import com.mohen.edu.main.note.update.NewLessonNoteActivity;
import com.mohen.edu.main.note.update.NotePageParser;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.ToolsUtil;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class LessonNoteActivity extends BaseActivity implements AdapterView.OnItemClickListener {
    protected GridViewAdapter adapter;
    protected List<NewCourse> courseList;
    protected String curCourse;
    protected GridView gridview;
    private IHttpService iHttpService;
    protected LinearLayout llNoteMainLayout;
    protected DbManager mManager;
    protected RelativeLayout rl_title;
    protected TextView tvTitle;
    protected UserInfo userInfo;
    protected List<LessonNoteEntity> lessons = new ArrayList();
    protected List<LessonNoteChoiceEntity> gridData = new ArrayList();
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.lesson.note.LessonNoteActivity.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                LessonNoteActivity lessonNoteActivity = LessonNoteActivity.this;
                lessonNoteActivity.unbindService(lessonNoteActivity.conn);
            }
            LessonNoteActivity.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                LessonNoteActivity.this.iHttpService.registorCallback(LessonNoteActivity.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            LessonNoteActivity.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new ICallback.Stub() { // from class: com.mohen.edu.main.lesson.note.LessonNoteActivity.2
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i != 82) {
                return;
            }
            for (int i2 = 0; i2 < LessonNoteActivity.this.lessons.size(); i2++) {
                LessonNoteActivity.this.lessons.get(i2).setLoading(false);
            }
            LessonNoteActivity.this.adapter.refresh(LessonNoteActivity.this.lessons);
            LessonNoteActivity.this.parentToast("获取数据失败，请检测网络设置");
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i != 82) {
                return;
            }
            for (int i2 = 0; i2 < LessonNoteActivity.this.lessons.size(); i2++) {
                LessonNoteActivity.this.lessons.get(i2).setLoading(false);
            }
            LessonNoteActivity.this.adapter.refresh(LessonNoteActivity.this.lessons);
            List<NewNotePage> list = NotePageParser.parserLesson(str, LessonNoteActivity.this.getMyInfo().getUserId());
            if (list == null || list.size() == 0) {
                MoHenApplication.moHenSelf.showToast("该科目下没有课堂笔记");
                return;
            }
            Iterator<NewNotePage> it = list.iterator();
            while (it.hasNext()) {
                LessonNoteActivity.this.mManager.updateNewNotePage(it.next());
            }
            LessonNoteActivity.this.startViewNewNote();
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
        this.llNoteMainLayout = (LinearLayout) findViewById(R.id.llNoteMainLayout);
        this.rl_title = (RelativeLayout) findViewById(R.id.rl_title);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.llNoteMainLayout.setBackgroundResource(R.drawable.lesson_note_backgorund);
            this.rl_title.setBackgroundColor(Color.parseColor("#4cc389"));
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.rl_title.setBackgroundColor(Color.parseColor("#6f6f6f"));
            this.llNoteMainLayout.setBackgroundResource(R.drawable.lesson_note_backgorund_eyes);
        }
        TextView textView = (TextView) findViewById(R.id.tv_title_name);
        this.tvTitle = textView;
        textView.setText(getString(R.string.class_note_title));
        GridView gridView = (GridView) findViewById(R.id.gv_courses);
        this.gridview = gridView;
        gridView.setOnItemClickListener(this);
        this.mManager = DbManager.getInstance(this);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.lessons.clear();
        this.courseList = this.mManager.getCourseList(this);
        for (int i = 0; i < this.courseList.size(); i++) {
            List<NewNotePage> listQueryNotePages = this.mManager.queryNotePages(12, this.courseList.get(i).getName(), 0L, getMyInfo().getUserId());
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

    private void refreshOneCourseNote(String str) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("ClassSpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getMyDoc"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("type", Configure.transferUrl(LatexConstant.Num_8));
        serviceIntent.putExtra("top", "20");
        serviceIntent.putExtra("subid", str);
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 82);
        bindService(serviceIntent, this.conn, 1);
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
                viewInflate = LayoutInflater.from(LessonNoteActivity.this).inflate(R.layout.lesson_note_grid_item, viewGroup, false);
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
            viewHelper.courseItem.setBackgroundResource(LessonNoteActivity.this.getCourseBackground(this.lessons.get(i).getCourseName()));
            viewHelper.tvCourseName.setText(this.lessons.get(i).getCourseName());
            viewHelper.tvPageNumber.setText(LessonNoteActivity.this.getString(R.string.lesson_note_course_total_page, new Object[]{this.lessons.get(i).getPageNumber() + ""}));
            viewHelper.tvLastChangedDate.setText(this.lessons.get(i).getLastChangedDate());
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
        if (list.size() == 0) {
            return "";
        }
        int i = ContentParser.parserDate(list.get(0).getContent());
        for (int i2 = 1; i2 < list.size(); i2++) {
            if (ContentParser.parserDate(list.get(i2).getContent()) > i) {
                i = ContentParser.parserDate(list.get(i2).getContent());
            }
        }
        return DateUtil.transferDateString(i);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        if (isAnyCourseNoteLoading()) {
            ((BaseActivity) this.mContext).parentToast("已经有科目正在加载笔记，请稍候...~");
            return;
        }
        this.curCourse = this.courseList.get(i).getName();
        CourseHelper.getInstance(this).setCurCourse(this.curCourse);
        if (ToolsUtil.networkIsAvaliable(this)) {
            this.lessons.get(i).setLoading(true);
            this.adapter.refresh(this.lessons);
            refreshOneCourseNote(this.courseList.get(i).getId());
            return;
        }
        parentToast("请检测网络设置");
    }

    private boolean isAnyCourseNoteLoading() {
        for (int i = 0; i < this.lessons.size(); i++) {
            if (this.lessons.get(i).isLoading()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startViewNewNote() {
        this.gridData.clear();
        List<NewNotePage> listQueryNotePages = this.mManager.queryNotePages(12, this.curCourse, 0L, getMyInfo().getUserId());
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
            parentToast("该科目下没有课堂笔记");
            for (int i3 = 0; i3 < this.lessons.size(); i3++) {
                this.lessons.get(i3).setLoading(false);
                this.adapter.refresh(this.lessons);
            }
            return;
        }
        Intent intent = new Intent(this, (Class<?>) NewLessonNoteActivity.class);
        intent.putExtra("lastTime", listQueryNotePages.get(listQueryNotePages.size() - 1).getTime());
        intent.putExtra("course", this.curCourse);
        startActivity(intent);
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
            contentValues.put("name", "课堂笔记");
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
