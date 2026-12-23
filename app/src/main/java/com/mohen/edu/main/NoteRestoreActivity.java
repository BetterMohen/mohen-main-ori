package com.mohen.edu.main;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.TextView;
import com.mohen.edu.main.adapter.NoteRestoreAdapter;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewCourse;
import com.mohen.edu.main.database.entity.NewNotePage;
import com.mohen.edu.main.database.entity.NewPhoto;
import com.mohen.edu.main.database.entity.NoteRestoreEntity;
import com.mohen.edu.main.error.note.CaptureNoteRootHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NoteRestoreActivity extends BaseActivity {
    public static final int TYPE_CAPTURE_NOTE = 2;
    public static final int TYPE_CLASS_NOTE = 0;
    public static final int TYPE_COMPOSITION = 3;
    public static final int TYPE_PERSON_NOTE = 1;
    public static final int TYPE_PHOTO = 4;
    private Button btnClearDirtyData;
    private Button btnClearSyncs;
    private Button btnManualSubmit;
    private int curType = 2;
    private LinearLayout llOperation;
    private ListView lvList;
    private DbManager mManager;
    private NoteRestoreAdapter mRestoreAdatper;
    private RadioButton rbCaptureNote;
    private RadioButton rbClassNote;
    private RadioButton rbComposition;
    private RadioButton rbPersonNote;
    private RadioButton rbPhoto;
    private TextView tvAllPages;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_note_restore);
        Log.d("johnson", "NoteRestoreActivity onCreate");
        this.mManager = DbManager.getInstance(this);
        initView();
        loadData(0);
    }

    private void initView() {
        this.rbClassNote = (RadioButton) findViewById(R.id.rbClassNote);
        this.rbPersonNote = (RadioButton) findViewById(R.id.rbPersonNote);
        this.rbCaptureNote = (RadioButton) findViewById(R.id.rbCaptureNote);
        this.rbComposition = (RadioButton) findViewById(R.id.rbComposition);
        this.rbPhoto = (RadioButton) findViewById(R.id.rbPhoto);
        this.rbClassNote.setOnCheckedChangeListener(new MyOnCheckedListener());
        this.rbPersonNote.setOnCheckedChangeListener(new MyOnCheckedListener());
        this.rbCaptureNote.setOnCheckedChangeListener(new MyOnCheckedListener());
        this.rbComposition.setOnCheckedChangeListener(new MyOnCheckedListener());
        this.rbPhoto.setOnCheckedChangeListener(new MyOnCheckedListener());
        this.llOperation = (LinearLayout) findViewById(R.id.llOperation);
        this.lvList = (ListView) findViewById(R.id.lvList);
        this.tvAllPages = (TextView) findViewById(R.id.tvAllPages);
        Button button = (Button) findViewById(R.id.btnClearSyncs);
        this.btnClearSyncs = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.NoteRestoreActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int i = 0;
                if (NoteRestoreActivity.this.curType == 2) {
                    List<NewNotePage> listQueryNotePages = NoteRestoreActivity.this.mManager.queryNotePages(10, NoteRestoreActivity.this.getMyInfo().getUserId());
                    while (i < listQueryNotePages.size()) {
                        NoteRestoreActivity.this.mManager.clearSyncStatus(listQueryNotePages.get(i));
                        i++;
                    }
                    MoHenApplication.moHenSelf.showToast("执行完成");
                    return;
                }
                if (NoteRestoreActivity.this.curType == 4) {
                    List<NewPhoto> listQueryAllNewPhoto = NoteRestoreActivity.this.mManager.queryAllNewPhoto(NoteRestoreActivity.this.getMyInfo().getUserId());
                    while (i < listQueryAllNewPhoto.size()) {
                        if (listQueryAllNewPhoto.get(i).getUuid() != null && !listQueryAllNewPhoto.get(i).getUuid().equals("")) {
                            NoteRestoreActivity.this.mManager.clearPhotoSyncStatus(listQueryAllNewPhoto.get(i).getUuid(), NoteRestoreActivity.this.getMyInfo().getUserId());
                        }
                        i++;
                    }
                    MoHenApplication.moHenSelf.showToast("执行完成");
                }
            }
        });
        Button button2 = (Button) findViewById(R.id.btnClearDirtyData);
        this.btnClearDirtyData = button2;
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.NoteRestoreActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int i = 0;
                if (NoteRestoreActivity.this.curType == 2) {
                    List<NewNotePage> listQueryNotePages = NoteRestoreActivity.this.mManager.queryNotePages(10, NoteRestoreActivity.this.getMyInfo().getUserId());
                    while (i < listQueryNotePages.size()) {
                        if (!new File(ContentParser.getCaptureNoteBackground(listQueryNotePages.get(i).getUuid())).exists()) {
                            NoteRestoreActivity.this.mManager.deleteNotePage(listQueryNotePages.get(i));
                        }
                        i++;
                    }
                    MoHenApplication.moHenSelf.showToast("执行完成");
                    return;
                }
                if (NoteRestoreActivity.this.curType == 1) {
                    List<NewNotePage> listQueryNotePages2 = NoteRestoreActivity.this.mManager.queryNotePages(14, NoteRestoreActivity.this.getMyInfo().getUserId());
                    while (i < listQueryNotePages2.size()) {
                        if (!new File(ContentParser.getPersonNoteLocusPath(listQueryNotePages2.get(i).getUuid())).exists()) {
                            NoteRestoreActivity.this.mManager.deleteNotePage(listQueryNotePages2.get(i));
                        }
                        i++;
                    }
                    MoHenApplication.moHenSelf.showToast("执行完成");
                }
            }
        });
        Button button3 = (Button) findViewById(R.id.btnManualSubmit);
        this.btnManualSubmit = button3;
        button3.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.NoteRestoreActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (NoteRestoreActivity.this.curType == 2) {
                    List<NewNotePage> listQueryUnsyncNotePages = NoteRestoreActivity.this.mManager.queryUnsyncNotePages(10, NoteRestoreActivity.this.getMyInfo().getUserId());
                    NoteRestoreActivity.this.updatePid(listQueryUnsyncNotePages, 0);
                    Log.d("johnson", "click munal submit, pages size is " + listQueryUnsyncNotePages.size());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePid(final List<NewNotePage> list, final int i) {
        Log.d("johnson", "updatePid order is " + i + ", pages size is " + list.size());
        if (i >= list.size()) {
            MoHenApplication.moHenSelf.showToast("纠正完成");
            return;
        }
        Log.d("johnson", "will updatePid " + i);
        CaptureNoteRootHelper captureNoteRootHelper = new CaptureNoteRootHelper(this);
        List<NewCourse> courseList = this.mManager.getCourseList(this);
        NewCourse newCourse = null;
        for (int i2 = 0; i2 < courseList.size(); i2++) {
            if (list.get(i).getCourse().equals(courseList.get(i2).getName())) {
                newCourse = courseList.get(i2);
                break;
            }
        }
        captureNoteRootHelper.setGetRootListener(new CaptureNoteRootHelper.GetRootListener() { // from class: com.mohen.edu.main.NoteRestoreActivity.4
            @Override // com.mohen.edu.main.error.note.CaptureNoteRootHelper.GetRootListener
            public void getRootFail(String str, int i3) {
            }

            @Override // com.mohen.edu.main.error.note.CaptureNoteRootHelper.GetRootListener
            public void getRootSuccess(String str, int i3) {
                Log.d("johnson", "getRootSuccess rootId is " + str);
                NoteRestoreActivity.this.mManager.updateUnsyncCpatureNotePid((NewNotePage) list.get(i), str, NoteRestoreActivity.this.getMyInfo().getUserId());
                NoteRestoreActivity.this.updatePid(list, i + 1);
            }
        });
        captureNoteRootHelper.checkNoteRoot(newCourse.getName(), newCourse.getId(), getMyInfo().getUserKey(), getMyInfo().getUserId(), 0);
    }

    private class MyOnCheckedListener implements CompoundButton.OnCheckedChangeListener {
        private MyOnCheckedListener() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.getId() == R.id.rbClassNote) {
                if (z) {
                    Log.d("johnson", "choose class note");
                    NoteRestoreActivity.this.curType = 0;
                    return;
                }
                return;
            }
            if (compoundButton.getId() == R.id.rbPersonNote) {
                if (z) {
                    Log.d("johnson", "choose person note");
                    NoteRestoreActivity.this.curType = 1;
                    NoteRestoreActivity.this.loadData(1);
                    return;
                }
                return;
            }
            if (compoundButton.getId() == R.id.rbCaptureNote) {
                if (z) {
                    Log.d("johnson", "choose capture note");
                    NoteRestoreActivity.this.curType = 2;
                    NoteRestoreActivity.this.loadData(2);
                    return;
                }
                return;
            }
            if (compoundButton.getId() == R.id.rbComposition) {
                if (z) {
                    Log.d("johnson", "choose composition");
                    NoteRestoreActivity.this.curType = 3;
                    return;
                }
                return;
            }
            if (compoundButton.getId() == R.id.rbPhoto && z) {
                Log.d("johnson", "choose photo");
                NoteRestoreActivity.this.curType = 4;
                NoteRestoreActivity.this.loadData(4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadData(int i) {
        if (getMyInfo() == null) {
            MoHenApplication.moHenSelf.showToast("不存在用户登录信息，请登录后再查看");
            return;
        }
        if (i == 2) {
            List<NewNotePage> listQueryNotePages = this.mManager.queryNotePages(10, getMyInfo().getUserId());
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i2 < listQueryNotePages.size()) {
                NoteRestoreEntity noteRestoreEntity = new NoteRestoreEntity();
                int i5 = i2 + 1;
                noteRestoreEntity.setOrder(i5);
                noteRestoreEntity.setCourse(listQueryNotePages.get(i2).getCourse());
                noteRestoreEntity.setSyncStatus(listQueryNotePages.get(i2).getSync());
                String uuid = listQueryNotePages.get(i2).getUuid();
                File file = new File(ContentParser.getCaptureNoteBackground(uuid));
                File file2 = new File(ContentParser.getCaptureNoteLocus(uuid));
                if (file.exists()) {
                    noteRestoreEntity.setExistPic(true);
                    i3++;
                } else {
                    noteRestoreEntity.setExistPic(false);
                }
                if (file2.exists()) {
                    noteRestoreEntity.setExistLocus(true);
                    i4++;
                } else {
                    noteRestoreEntity.setExistLocus(false);
                }
                arrayList.add(noteRestoreEntity);
                i2 = i5;
            }
            NoteRestoreAdapter noteRestoreAdapter = this.mRestoreAdatper;
            if (noteRestoreAdapter == null) {
                NoteRestoreAdapter noteRestoreAdapter2 = new NoteRestoreAdapter(this, arrayList, 2);
                this.mRestoreAdatper = noteRestoreAdapter2;
                this.lvList.setAdapter((ListAdapter) noteRestoreAdapter2);
            } else {
                noteRestoreAdapter.updateData(arrayList, 2);
            }
            this.llOperation.setVisibility(0);
            this.tvAllPages.setText("找到" + listQueryNotePages.size() + "个记录，" + i3 + "个存在图片，" + i4 + "个存在笔迹。");
            return;
        }
        if (i == 4) {
            List<NewPhoto> listQueryAllNewPhoto = this.mManager.queryAllNewPhoto(getMyInfo().getUserId());
            ArrayList arrayList2 = new ArrayList();
            int i6 = 0;
            int i7 = 0;
            while (i6 < listQueryAllNewPhoto.size()) {
                NoteRestoreEntity noteRestoreEntity2 = new NoteRestoreEntity();
                int i8 = i6 + 1;
                noteRestoreEntity2.setOrder(i8);
                noteRestoreEntity2.setPath(listQueryAllNewPhoto.get(i6).getPath());
                noteRestoreEntity2.setSyncStatus(listQueryAllNewPhoto.get(i6).getSync());
                if (new File(listQueryAllNewPhoto.get(i6).getPath()).exists()) {
                    noteRestoreEntity2.setExistPic(true);
                    i7++;
                } else {
                    noteRestoreEntity2.setExistPic(false);
                }
                arrayList2.add(noteRestoreEntity2);
                i6 = i8;
            }
            NoteRestoreAdapter noteRestoreAdapter3 = this.mRestoreAdatper;
            if (noteRestoreAdapter3 == null) {
                NoteRestoreAdapter noteRestoreAdapter4 = new NoteRestoreAdapter(this, arrayList2, 4);
                this.mRestoreAdatper = noteRestoreAdapter4;
                this.lvList.setAdapter((ListAdapter) noteRestoreAdapter4);
            } else {
                noteRestoreAdapter3.updateData(arrayList2, 4);
            }
            this.llOperation.setVisibility(0);
            this.tvAllPages.setText("找到" + arrayList2.size() + "个记录，" + i7 + "个存在图片。");
            return;
        }
        if (i == 1) {
            List<NewNotePage> listQueryNotePages2 = this.mManager.queryNotePages(14, getMyInfo().getUserId());
            ArrayList arrayList3 = new ArrayList();
            int i9 = 0;
            int i10 = 0;
            while (i9 < listQueryNotePages2.size()) {
                NoteRestoreEntity noteRestoreEntity3 = new NoteRestoreEntity();
                int i11 = i9 + 1;
                noteRestoreEntity3.setOrder(i11);
                noteRestoreEntity3.setCourse(listQueryNotePages2.get(i9).getCourse());
                noteRestoreEntity3.setSyncStatus(listQueryNotePages2.get(i9).getSync());
                if (new File(ContentParser.getPersonNoteLocusPath(listQueryNotePages2.get(i9).getUuid())).exists()) {
                    noteRestoreEntity3.setExistLocus(true);
                    i10++;
                } else {
                    noteRestoreEntity3.setExistLocus(false);
                }
                arrayList3.add(noteRestoreEntity3);
                i9 = i11;
            }
            NoteRestoreAdapter noteRestoreAdapter5 = this.mRestoreAdatper;
            if (noteRestoreAdapter5 == null) {
                NoteRestoreAdapter noteRestoreAdapter6 = new NoteRestoreAdapter(this, arrayList3, 2);
                this.mRestoreAdatper = noteRestoreAdapter6;
                this.lvList.setAdapter((ListAdapter) noteRestoreAdapter6);
            } else {
                noteRestoreAdapter5.updateData(arrayList3, 2);
            }
            this.llOperation.setVisibility(0);
            this.tvAllPages.setText("找到" + listQueryNotePages2.size() + "个记录，" + i10 + "个存在笔迹。");
        }
    }
}
