package com.mohen.edu.main.person.note;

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
import android.widget.ListAdapter;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.fastjson.asm.Opcodes;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewCourse;
import com.mohen.edu.main.database.entity.UserAction;
import com.mohen.edu.main.note.NoteItem;
import com.mohen.edu.main.note.update.CourseHelper;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.ToolsUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: loaded from: classes.dex */
public class PersonNoteActivity extends BaseActivity implements AdapterView.OnItemClickListener {
    private GridViewAdapter adapter;
    private List<NewCourse> courseList;
    private String curCourse;
    private GridView gridview;
    private IHttpService iHttpService;
    private NoteItem mCurNoteItem;
    private DbManager mManager;
    private SubmitRunnable mSubmitRunnable;
    private RelativeLayout rlPersonNoteTop;
    private TextView tvTitle;
    private UserInfo userInfo;
    private List<PersonNoteEntity> persons = new ArrayList();
    public Object lockObject = new Object();
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.person.note.PersonNoteActivity.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                PersonNoteActivity personNoteActivity = PersonNoteActivity.this;
                personNoteActivity.unbindService(personNoteActivity.conn);
            }
            PersonNoteActivity.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                PersonNoteActivity.this.iHttpService.registorCallback(PersonNoteActivity.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            PersonNoteActivity.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new ICallback.Stub() { // from class: com.mohen.edu.main.person.note.PersonNoteActivity.2
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i != 32) {
                if (i != 33) {
                    return;
                }
                PersonNoteActivity personNoteActivity = PersonNoteActivity.this;
                personNoteActivity.requestSyncNoteItem(personNoteActivity.curCourse);
                return;
            }
            for (int i2 = 0; i2 < PersonNoteActivity.this.persons.size(); i2++) {
                ((PersonNoteEntity) PersonNoteActivity.this.persons.get(i2)).setLoading(false);
            }
            PersonNoteActivity.this.adapter.refresh(PersonNoteActivity.this.persons);
            PersonNoteActivity.this.parentToast("请求笔记本失败，请检测网络设置");
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i != 32) {
                if (i != 33) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    int i2 = jSONObject.getInt("cfg");
                    String string = jSONObject.getString("name");
                    String string2 = jSONObject.getString("_id");
                    String string3 = jSONObject.getString("uuid");
                    PersonNoteActivity personNoteActivity = PersonNoteActivity.this;
                    PersonNoteActivity.this.mManager.updatePersonNote(new NoteItem(personNoteActivity.getCourseId(personNoteActivity.curCourse), PersonNoteActivity.this.curCourse, string, 0, i2, string2, string3, 1, false, false, false), PersonNoteActivity.this.userInfo.getUserId());
                    PersonNoteActivity.this.mSubmitRunnable.removeSubmitPage(PersonNoteActivity.this.mCurNoteItem);
                    if (PersonNoteActivity.this.mSubmitRunnable.needSubmitNotes.size() == 0) {
                        PersonNoteActivity personNoteActivity2 = PersonNoteActivity.this;
                        personNoteActivity2.requestSyncNoteItem(personNoteActivity2.curCourse);
                    }
                    synchronized (PersonNoteActivity.this.lockObject) {
                        try {
                            PersonNoteActivity.this.lockObject.notifyAll();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            try {
                JSONArray jSONArray = new JSONArray(str);
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    String string4 = jSONArray.getJSONObject(i3).getString("name");
                    String string5 = jSONArray.getJSONObject(i3).getString("_id");
                    int i4 = jSONArray.getJSONObject(i3).getInt("cfg");
                    String string6 = jSONArray.getJSONObject(i3).getString("uuid");
                    if (i4 == 2 || i4 == 0 || i4 == 1 || i4 == 3) {
                        PersonNoteActivity personNoteActivity3 = PersonNoteActivity.this;
                        NoteItem noteItem = new NoteItem(personNoteActivity3.getCourseId(personNoteActivity3.curCourse), PersonNoteActivity.this.curCourse, string4, 0, i4, string5, string6, 1, false, false, false);
                        arrayList.add(noteItem);
                        PersonNoteActivity.this.mManager.updatePersonNote(noteItem, PersonNoteActivity.this.userInfo.getUserId());
                    }
                }
                for (int i5 = 0; i5 < PersonNoteActivity.this.persons.size(); i5++) {
                    ((PersonNoteEntity) PersonNoteActivity.this.persons.get(i5)).setLoading(false);
                }
                PersonNoteActivity.this.adapter.refresh(PersonNoteActivity.this.persons);
                PersonNoteActivity personNoteActivity4 = PersonNoteActivity.this;
                personNoteActivity4.loadNotes(personNoteActivity4.curCourse);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    };

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.person_note_layout);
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
        this.rlPersonNoteTop = (RelativeLayout) findViewById(R.id.rlPersonNoteTop);
        TextView textView = (TextView) findViewById(R.id.tv_title_name);
        this.tvTitle = textView;
        textView.setText(getString(R.string.person_note_title));
        GridView gridView = (GridView) findViewById(R.id.gv_courses);
        this.gridview = gridView;
        gridView.setOnItemClickListener(this);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.rlPersonNoteTop.setBackgroundResource(R.drawable.person_note_part_background);
            this.gridview.setBackgroundColor(Color.parseColor("#e2fdfd"));
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.rlPersonNoteTop.setBackgroundResource(R.drawable.person_note_part_background_eyes);
            this.gridview.setBackgroundColor(Color.parseColor("#d6d6d2"));
        }
    }

    private void init() {
        DbManager dbManager = DbManager.getInstance(this);
        this.mManager = dbManager;
        this.courseList = dbManager.getCourseList(this);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.persons.clear();
        for (int i = 0; i < this.courseList.size(); i++) {
            this.persons.add(new PersonNoteEntity(this.courseList.get(i).getName(), this.mManager.queryPersonNote(this.courseList.get(i).getName(), this.userInfo.getUserId()).size(), false));
        }
        GridViewAdapter gridViewAdapter = this.adapter;
        if (gridViewAdapter == null) {
            GridViewAdapter gridViewAdapter2 = new GridViewAdapter(this.persons);
            this.adapter = gridViewAdapter2;
            this.gridview.setAdapter((ListAdapter) gridViewAdapter2);
            return;
        }
        gridViewAdapter.refresh(this.persons);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        if (isAnyCourseNoteLoading()) {
            parentToast(getString(R.string.pls_wait_when_other_person_note_request));
            return;
        }
        this.curCourse = this.courseList.get(i).getName();
        CourseHelper.getInstance(this).setCurCourse(this.curCourse);
        if (ToolsUtil.networkIsAvaliable(this.mContext)) {
            this.persons.get(i).setLoading(true);
            this.adapter.refresh(this.persons);
            requestSyncNoteItem(this.curCourse);
            return;
        }
        parentToast("当前无网络，请检测网络设置");
    }

    private void syncLocalPersonNote() {
        List<NoteItem> listQueryPersonNote = this.mManager.queryPersonNote(this.curCourse, 0, this.userInfo.getUserId());
        if (listQueryPersonNote.size() == 0) {
            requestSyncNoteItem(this.curCourse);
        } else {
            this.mSubmitRunnable = new SubmitRunnable(listQueryPersonNote);
            new Thread(this.mSubmitRunnable).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncOnePersonNote(NoteItem noteItem) {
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
    public void requestSyncNoteItem(String str) {
        String courseId = MoHenApplication.getCourseId(str, this.mManager.getCourseList(this));
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("MySpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getNotes"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("subid", Configure.transferUrl(courseId));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 32);
        bindService(serviceIntent, this.conn, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadNotes(String str) {
        List<NoteItem> listQueryPersonNote = this.mManager.queryPersonNote(str, this.userInfo.getUserId());
        for (int i = 0; i < listQueryPersonNote.size(); i++) {
            listQueryPersonNote.get(i).setPageNumber(this.mManager.queryAllPersonNotePages(listQueryPersonNote.get(i).getUuid(), this.userInfo.getUserId()).size());
        }
        startSingleCoursePersonNote(listQueryPersonNote);
    }

    class GridViewAdapter extends BaseAdapter {
        private List<PersonNoteEntity> persons;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        public GridViewAdapter(List<PersonNoteEntity> list) {
            this.persons = list;
        }

        public void refresh(List<PersonNoteEntity> list) {
            this.persons = list;
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.persons.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.persons.get(i);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            ViewHelper viewHelper;
            View viewInflate;
            if (view == null) {
                viewHelper = new ViewHelper();
                viewInflate = LayoutInflater.from(PersonNoteActivity.this).inflate(R.layout.person_note_grid_item, viewGroup, false);
                viewHelper.courseItem = (RelativeLayout) viewInflate.findViewById(R.id.course_background);
                viewHelper.tvCourse = (TextView) viewInflate.findViewById(R.id.tvCourse);
                viewHelper.tvPageNumber = (TextView) viewInflate.findViewById(R.id.tvPageNumber);
                viewHelper.loading = (ProgressBar) viewInflate.findViewById(R.id.loadingProgress);
                viewInflate.setTag(viewHelper);
            } else {
                viewHelper = (ViewHelper) view.getTag();
                viewInflate = view;
            }
            if (this.persons.get(i).isLoading()) {
                viewHelper.loading.setVisibility(0);
            } else {
                viewHelper.loading.setVisibility(8);
            }
            viewHelper.courseItem.setBackgroundResource(PersonNoteActivity.this.getCourseBackground(this.persons.get(i).getCourseName()));
            viewHelper.tvCourse.setText(this.persons.get(i).getCourseName());
            viewHelper.tvPageNumber.setText(this.persons.get(i).getNoteNumber() + "");
            if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 10 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 14 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 24 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33 || DevicesModel.getDeviceStyle() == 37) {
                if (this.persons.get(i).getNoteNumber() > 99) {
                    viewHelper.tvPageNumber.setTextSize(9.0f);
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewHelper.tvPageNumber.getLayoutParams();
                    layoutParams.setMargins(Opcodes.IF_ACMPEQ, 0, 0, 75);
                    viewHelper.tvPageNumber.setLayoutParams(layoutParams);
                } else if (this.persons.get(i).getNoteNumber() > 9) {
                    viewHelper.tvPageNumber.setTextSize(11.0f);
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) viewHelper.tvPageNumber.getLayoutParams();
                    layoutParams2.setMargins(Opcodes.IF_ACMPEQ, 0, 0, 70);
                    viewHelper.tvPageNumber.setLayoutParams(layoutParams2);
                } else {
                    viewHelper.tvPageNumber.setTextSize(12.0f);
                    RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) viewHelper.tvPageNumber.getLayoutParams();
                    layoutParams3.setMargins(168, 0, 0, 72);
                    viewHelper.tvPageNumber.setLayoutParams(layoutParams3);
                }
            } else if (DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 25 || DevicesModel.getDeviceStyle() == 34) {
                if (this.persons.get(i).getNoteNumber() > 99) {
                    viewHelper.tvPageNumber.setTextSize(9.0f);
                    RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) viewHelper.tvPageNumber.getLayoutParams();
                    layoutParams4.setMargins(145, 0, 0, 65);
                    viewHelper.tvPageNumber.setLayoutParams(layoutParams4);
                } else if (this.persons.get(i).getNoteNumber() > 9) {
                    viewHelper.tvPageNumber.setTextSize(11.0f);
                    RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) viewHelper.tvPageNumber.getLayoutParams();
                    layoutParams5.setMargins(Opcodes.LCMP, 0, 0, 65);
                    viewHelper.tvPageNumber.setLayoutParams(layoutParams5);
                } else {
                    viewHelper.tvPageNumber.setTextSize(12.0f);
                    RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) viewHelper.tvPageNumber.getLayoutParams();
                    layoutParams6.setMargins(150, 0, 0, 65);
                    viewHelper.tvPageNumber.setLayoutParams(layoutParams6);
                }
            } else if (DevicesModel.getDeviceStyle() == 31) {
                if (this.persons.get(i).getNoteNumber() > 99) {
                    viewHelper.tvPageNumber.setTextSize(9.0f);
                    RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) viewHelper.tvPageNumber.getLayoutParams();
                    layoutParams7.setMargins(Opcodes.IF_ACMPEQ, 0, 0, 77);
                    viewHelper.tvPageNumber.setLayoutParams(layoutParams7);
                } else if (this.persons.get(i).getNoteNumber() > 9) {
                    viewHelper.tvPageNumber.setTextSize(11.0f);
                    RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) viewHelper.tvPageNumber.getLayoutParams();
                    layoutParams8.setMargins(168, 0, 0, 77);
                    viewHelper.tvPageNumber.setLayoutParams(layoutParams8);
                } else {
                    viewHelper.tvPageNumber.setTextSize(12.0f);
                    RelativeLayout.LayoutParams layoutParams9 = (RelativeLayout.LayoutParams) viewHelper.tvPageNumber.getLayoutParams();
                    layoutParams9.setMargins(170, 0, 0, 77);
                    viewHelper.tvPageNumber.setLayoutParams(layoutParams9);
                }
            } else if (DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22) {
                if (this.persons.get(i).getNoteNumber() > 99) {
                    viewHelper.tvPageNumber.setTextSize(12.0f);
                    RelativeLayout.LayoutParams layoutParams10 = (RelativeLayout.LayoutParams) viewHelper.tvPageNumber.getLayoutParams();
                    layoutParams10.setMargins(379, 0, 0, Opcodes.LCMP);
                    viewHelper.tvPageNumber.setLayoutParams(layoutParams10);
                } else if (this.persons.get(i).getNoteNumber() > 9) {
                    viewHelper.tvPageNumber.setTextSize(15.0f);
                    RelativeLayout.LayoutParams layoutParams11 = (RelativeLayout.LayoutParams) viewHelper.tvPageNumber.getLayoutParams();
                    layoutParams11.setMargins(204, 0, 0, 87);
                    viewHelper.tvPageNumber.setLayoutParams(layoutParams11);
                } else {
                    viewHelper.tvPageNumber.setTextSize(16.0f);
                    RelativeLayout.LayoutParams layoutParams12 = (RelativeLayout.LayoutParams) viewHelper.tvPageNumber.getLayoutParams();
                    layoutParams12.setMargins(208, 0, 0, 89);
                    viewHelper.tvPageNumber.setLayoutParams(layoutParams12);
                }
            } else if (DevicesModel.getDeviceStyle() == 42) {
                if (this.persons.get(i).getNoteNumber() > 99) {
                    viewHelper.tvPageNumber.setTextSize(12.0f);
                    RelativeLayout.LayoutParams layoutParams13 = (RelativeLayout.LayoutParams) viewHelper.tvPageNumber.getLayoutParams();
                    layoutParams13.setMargins(204, 0, 0, 93);
                    viewHelper.tvPageNumber.setLayoutParams(layoutParams13);
                } else if (this.persons.get(i).getNoteNumber() > 9) {
                    viewHelper.tvPageNumber.setTextSize(15.0f);
                    RelativeLayout.LayoutParams layoutParams14 = (RelativeLayout.LayoutParams) viewHelper.tvPageNumber.getLayoutParams();
                    layoutParams14.setMargins(110, 0, 0, 47);
                    viewHelper.tvPageNumber.setLayoutParams(layoutParams14);
                } else {
                    viewHelper.tvPageNumber.setTextSize(16.0f);
                    RelativeLayout.LayoutParams layoutParams15 = (RelativeLayout.LayoutParams) viewHelper.tvPageNumber.getLayoutParams();
                    layoutParams15.setMargins(Imgproc.COLOR_YUV2BGRA_YVYU, 0, 0, 50);
                    viewHelper.tvPageNumber.setLayoutParams(layoutParams15);
                }
            } else if (this.persons.get(i).getNoteNumber() > 99) {
                viewHelper.tvPageNumber.setTextSize(12.0f);
                RelativeLayout.LayoutParams layoutParams16 = (RelativeLayout.LayoutParams) viewHelper.tvPageNumber.getLayoutParams();
                layoutParams16.setMargins(204, 0, 0, 93);
                viewHelper.tvPageNumber.setLayoutParams(layoutParams16);
            } else if (this.persons.get(i).getNoteNumber() > 9) {
                viewHelper.tvPageNumber.setTextSize(15.0f);
                RelativeLayout.LayoutParams layoutParams17 = (RelativeLayout.LayoutParams) viewHelper.tvPageNumber.getLayoutParams();
                layoutParams17.setMargins(110, 0, 0, 47);
                viewHelper.tvPageNumber.setLayoutParams(layoutParams17);
            } else {
                viewHelper.tvPageNumber.setTextSize(16.0f);
                RelativeLayout.LayoutParams layoutParams18 = (RelativeLayout.LayoutParams) viewHelper.tvPageNumber.getLayoutParams();
                layoutParams18.setMargins(112, 0, 0, 48);
                viewHelper.tvPageNumber.setLayoutParams(layoutParams18);
            }
            if (ProtectedEyesUtils.getUIMode() == 0) {
                viewHelper.tvPageNumber.setTextColor(Color.parseColor("#6268ff"));
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                viewHelper.tvPageNumber.setTextColor(Color.parseColor("#404040"));
            }
            return viewInflate;
        }

        class ViewHelper {
            RelativeLayout courseItem;
            ProgressBar loading;
            TextView tvCourse;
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
            TypedArray typedArrayObtainTypedArray = this.mContext.getResources().obtainTypedArray(R.array.person_note_course_background);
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
            return R.drawable.notes_default;
        }
        if (ProtectedEyesUtils.getUIMode() != 1) {
            return R.drawable.notes_default;
        }
        String[] stringArray2 = this.mContext.getResources().getStringArray(R.array.course_array);
        TypedArray typedArrayObtainTypedArray2 = this.mContext.getResources().obtainTypedArray(R.array.person_note_course_background_eyes);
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
        return R.drawable.notes_default_eyes;
    }

    private boolean isAnyCourseNoteLoading() {
        for (int i = 0; i < this.persons.size(); i++) {
            if (this.persons.get(i).isLoading()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getCourseId(String str) {
        for (int i = 0; i < this.courseList.size(); i++) {
            if (str.equals(this.courseList.get(i).getName())) {
                return this.courseList.get(i).getId();
            }
        }
        return "";
    }

    class SubmitRunnable implements Runnable {
        private List<NoteItem> needSubmitNotes;

        public SubmitRunnable(List<NoteItem> list) {
            this.needSubmitNotes = list;
        }

        public SubmitRunnable() {
            this.needSubmitNotes = new ArrayList();
        }

        public synchronized void addSubmitPage(NoteItem noteItem) {
            if (!this.needSubmitNotes.contains(noteItem)) {
                this.needSubmitNotes.add(noteItem);
            }
        }

        public synchronized void removeSubmitPage(NoteItem noteItem) {
            for (int i = 0; i < this.needSubmitNotes.size(); i++) {
                if (noteItem.getPid().equals(this.needSubmitNotes.get(i).getPid())) {
                    this.needSubmitNotes.remove(i);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    if (this.needSubmitNotes.size() == 0) {
                        synchronized (PersonNoteActivity.this.lockObject) {
                            PersonNoteActivity.this.lockObject.wait();
                        }
                    } else {
                        PersonNoteActivity.this.mCurNoteItem = this.needSubmitNotes.get(0);
                        PersonNoteActivity personNoteActivity = PersonNoteActivity.this;
                        personNoteActivity.syncOnePersonNote(personNoteActivity.mCurNoteItem);
                        synchronized (PersonNoteActivity.this.lockObject) {
                            PersonNoteActivity.this.lockObject.wait();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
        }
    }

    private void startSingleCoursePersonNote(List<NoteItem> list) {
        Intent intent = new Intent();
        intent.setClass(this, PersonNoteOneCourseActivity.class);
        intent.putExtra("course", this.curCourse);
        intent.putExtra("courseId", getCourseId(this.curCourse));
        intent.putExtra("data", (Serializable) list);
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
            contentValues.put("name", "个人笔记");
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
