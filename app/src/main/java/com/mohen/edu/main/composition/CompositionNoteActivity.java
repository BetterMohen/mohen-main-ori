package com.mohen.edu.main.composition;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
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
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewCompositionData;
import com.mohen.edu.main.database.entity.NewCompositionPage;
import com.mohen.edu.main.database.entity.NoteContentParser;
import com.mohen.edu.main.note.NoteItem;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.opencv.videoio.Videoio;

/* JADX INFO: loaded from: classes.dex */
public class CompositionNoteActivity extends BaseActivity implements AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener, View.OnClickListener {
    private GridViewAdapter adapter;
    private TextView btnGetCompositionButton;
    private TextView btnPostCompositionButton;
    private ImageView cancelButton;
    private TypedArray compositionNoteCovers;
    private ImageView deleteButton;
    private Dialog deleteDialog;
    private GridView gridview;
    private IHttpService iHttpService;
    public EditText input;
    protected List<NoteItem> listNotes;
    private LinearLayout llCompositionNoteAll;
    private DbManager mManager;
    private RelativeLayout titleLayout;
    private TextView titleName;
    private UserInfo userInfo;
    protected List<NoteItem> deleteSyncCacheNotes = new ArrayList();
    protected List<NoteItem> deleteLocalCacheNotes = new ArrayList();
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.composition.CompositionNoteActivity.4
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                CompositionNoteActivity compositionNoteActivity = CompositionNoteActivity.this;
                compositionNoteActivity.unbindService(compositionNoteActivity.conn);
            }
            CompositionNoteActivity.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                CompositionNoteActivity.this.iHttpService.registorCallback(CompositionNoteActivity.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            CompositionNoteActivity.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new ICallback.Stub() { // from class: com.mohen.edu.main.composition.CompositionNoteActivity.5
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i != 34) {
                return;
            }
            CompositionNoteActivity.this.deleteSyncCacheNotes.clear();
            CompositionNoteActivity.this.deleteAchieve();
            CompositionNoteActivity.this.parentToast("删除笔记本失败:" + str);
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i != 34) {
                return;
            }
            for (int i2 = 0; i2 < CompositionNoteActivity.this.deleteSyncCacheNotes.size(); i2++) {
                CompositionNoteActivity compositionNoteActivity = CompositionNoteActivity.this;
                compositionNoteActivity.deleteLocalNotes(compositionNoteActivity.deleteSyncCacheNotes.get(i2));
            }
            CompositionNoteActivity.this.deleteAchieve();
        }
    };

    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.composition_note);
        UserInfo myInfo = getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
            return;
        }
        this.listNotes = new ArrayList();
        this.llCompositionNoteAll = (LinearLayout) findViewById(R.id.llCompositionNoteAll);
        this.titleLayout = (RelativeLayout) findViewById(R.id.rl_title);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.llCompositionNoteAll.setBackgroundResource(R.drawable.composition_note_background);
            this.titleLayout.setBackgroundColor(Color.parseColor("#4cc389"));
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.llCompositionNoteAll.setBackgroundResource(R.drawable.composition_note_background_eyes);
            this.titleLayout.setBackgroundColor(Color.parseColor("#6F6F6F"));
        }
        this.titleName = (TextView) findViewById(R.id.tv_title_name);
        this.mManager = DbManager.getInstance(this);
        this.deleteButton = (ImageView) findViewById(R.id.btn_title_delete);
        this.cancelButton = (ImageView) findViewById(R.id.btn_title_cancel);
        this.btnGetCompositionButton = (TextView) findViewById(R.id.btn_title_get_composition);
        this.btnPostCompositionButton = (TextView) findViewById(R.id.btn_title_post_composition);
        this.deleteButton.setOnClickListener(this);
        this.cancelButton.setOnClickListener(this);
        this.btnGetCompositionButton.setOnClickListener(this);
        this.btnPostCompositionButton.setOnClickListener(this);
        this.gridview = (GridView) findViewById(R.id.gv_courses);
        GridViewAdapter gridViewAdapter = new GridViewAdapter();
        this.adapter = gridViewAdapter;
        this.gridview.setAdapter((ListAdapter) gridViewAdapter);
        this.gridview.setOnItemClickListener(this);
        this.gridview.setOnItemLongClickListener(this);
        initDeleteDialog();
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.compositionNoteCovers = this.mContext.getResources().obtainTypedArray(R.array.composition_book_cover);
            this.deleteButton.setImageResource(R.drawable.btn_delete);
            this.cancelButton.setImageResource(R.drawable.btn_cancel);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.compositionNoteCovers = this.mContext.getResources().obtainTypedArray(R.array.composition_book_cover_eyes);
            this.deleteButton.setImageResource(R.drawable.btn_delete_eyes);
            this.cancelButton.setImageResource(R.drawable.btn_cancel_eyes);
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Log.d("johnson", "onResume");
        GridViewAdapter gridViewAdapter = this.adapter;
        if (gridViewAdapter != null) {
            gridViewAdapter.notifyDataSetChanged();
        }
    }

    public void setTitleName(String str) {
        this.titleName.setText(str);
    }

    public void setTitleNameSize(float f) {
        this.titleName.setTextSize(f);
    }

    public void setTitleNameColor(int i) {
        this.titleName.setTextColor(i);
    }

    public void setTitleBackground(int i) {
        this.titleLayout.setBackgroundResource(i);
    }

    public void setTitleBackgroundColor(int i) {
        this.titleLayout.setBackgroundColor(i);
    }

    public void resetNotesList(List<NoteItem> list) {
        this.listNotes = list;
        this.adapter.notifyDataSetChanged();
    }

    public void removeNotesListItem(List<NoteItem> list) {
        Iterator<NoteItem> it = list.iterator();
        while (it.hasNext()) {
            this.listNotes.remove(it.next());
        }
        this.adapter.notifyDataSetChanged();
    }

    public void addNotesListItem(NoteItem noteItem) {
        this.listNotes.add(noteItem);
        this.adapter.notifyDataSetChanged();
    }

    public void refreshAdapter() {
        this.adapter.notifyDataSetChanged();
    }

    public void setCompositionButtonVisibility(int i) {
        this.btnGetCompositionButton.setVisibility(i);
        this.btnPostCompositionButton.setVisibility(i);
    }

    public boolean isNoteSeleted(int i) {
        Log.d("ntoes activity ", "isnoteselectd " + i);
        return ((CheckBox) this.gridview.getChildAt(i).findViewById(R.id.checkbox)).isChecked();
    }

    public void resumeState() {
        this.adapter.setCheckBoxVisibilty(false);
        this.deleteButton.setVisibility(8);
        this.cancelButton.setVisibility(8);
    }

    public String getEditTextInput() {
        return this.input.getText().toString().trim();
    }

    class GridViewAdapter extends BaseAdapter {
        private boolean isVisibility = false;

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        GridViewAdapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return CompositionNoteActivity.this.listNotes.size() + 1;
        }

        @Override // android.widget.Adapter
        public View getView(final int i, View view, ViewGroup viewGroup) {
            ViewHelper viewHelper = new ViewHelper();
            View viewInflate = LayoutInflater.from(CompositionNoteActivity.this).inflate(R.layout.gridview_item_composition_note, viewGroup, false);
            viewHelper.container = (RelativeLayout) viewInflate.findViewById(R.id.course_background);
            viewHelper.rlCompositionNumberDesc = (RelativeLayout) viewInflate.findViewById(R.id.rlCompositionNumberDesc);
            viewHelper.tvCompositionNumber = (TextView) viewInflate.findViewById(R.id.tvCompositionNumber);
            viewHelper.compositionShade = (ImageView) viewInflate.findViewById(R.id.ivCompositionShade);
            viewHelper.courseName = (TextView) viewInflate.findViewById(R.id.tv_course);
            viewHelper.checkBox = (CheckBox) viewInflate.findViewById(R.id.checkbox);
            viewHelper.loading = (ProgressBar) viewInflate.findViewById(R.id.loadingProgress);
            viewInflate.setTag(viewHelper);
            if (ProtectedEyesUtils.getUIMode() == 0) {
                viewHelper.rlCompositionNumberDesc.setBackgroundResource(R.drawable.composition_number_background);
                viewHelper.compositionShade.setImageResource(R.drawable.composition_shade);
                viewHelper.checkBox.setButtonDrawable(R.drawable.checkbox_seletor);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                viewHelper.rlCompositionNumberDesc.setBackgroundResource(R.drawable.composition_number_background_eyes);
                viewHelper.compositionShade.setImageResource(R.drawable.composition_shade_eyes);
                viewHelper.checkBox.setButtonDrawable(R.drawable.checkbox_seletor_eyes);
            }
            if (i == CompositionNoteActivity.this.listNotes.size()) {
                if (ProtectedEyesUtils.getUIMode() == 0) {
                    viewHelper.container.setBackgroundResource(R.drawable.composition_note_add);
                } else if (ProtectedEyesUtils.getUIMode() == 1) {
                    viewHelper.container.setBackgroundResource(R.drawable.composition_note_add_eyes);
                }
                viewHelper.rlCompositionNumberDesc.setVisibility(8);
                viewHelper.compositionShade.setVisibility(8);
                viewHelper.courseName.setText("");
                viewHelper.checkBox.setVisibility(8);
            } else {
                viewHelper.rlCompositionNumberDesc.setVisibility(0);
                viewHelper.compositionShade.setVisibility(0);
                viewHelper.container.setBackgroundResource(CompositionNoteActivity.this.getCompositionNoteCover(i));
                viewHelper.tvCompositionNumber.setText(CompositionNoteActivity.this.mManager.getCompositionData(CompositionNoteActivity.this.listNotes.get(i).getUuid(), MoHenApplication.moHenSelf.getMyInfo().getUserId()).size() + "");
                viewHelper.courseName.setText(CompositionNoteActivity.this.listNotes.get(i).getNoteName());
                if (CompositionNoteActivity.this.listNotes.get(i).isShowProgress()) {
                    viewHelper.loading.setVisibility(0);
                } else {
                    viewHelper.loading.setVisibility(8);
                }
                if (this.isVisibility) {
                    viewHelper.checkBox.setVisibility(0);
                } else {
                    viewHelper.checkBox.setVisibility(8);
                }
            }
            if (i != CompositionNoteActivity.this.listNotes.size()) {
                if (CompositionNoteActivity.this.listNotes.get(i).isSelected()) {
                    viewHelper.checkBox.setChecked(true);
                } else {
                    viewHelper.checkBox.setChecked(false);
                }
            }
            viewHelper.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.mohen.edu.main.composition.CompositionNoteActivity.GridViewAdapter.1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    if (z) {
                        CompositionNoteActivity.this.listNotes.get(i).setSelected(true);
                    } else {
                        CompositionNoteActivity.this.listNotes.get(i).setSelected(false);
                    }
                }
            });
            return viewInflate;
        }

        public void setCheckBoxVisibilty(boolean z) {
            this.isVisibility = z;
            notifyDataSetChanged();
        }

        class ViewHelper {
            CheckBox checkBox;
            ImageView compositionShade;
            RelativeLayout container;
            TextView courseName;
            ProgressBar loading;
            RelativeLayout rlCompositionNumberDesc;
            TextView tvCompositionNumber;

            ViewHelper() {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCompositionNoteCover(int i) {
        int uIMode = ProtectedEyesUtils.getUIMode();
        int i2 = R.drawable.composition_book_one;
        if (uIMode == 0) {
            TypedArray typedArray = this.compositionNoteCovers;
            if (typedArray == null) {
                return R.drawable.composition_book_one;
            }
            return this.compositionNoteCovers.getResourceId(i % typedArray.length(), R.drawable.composition_book_one);
        }
        if (ProtectedEyesUtils.getUIMode() == 1) {
            TypedArray typedArray2 = this.compositionNoteCovers;
            i2 = R.drawable.composition_book_one_eyes;
            if (typedArray2 != null) {
                return this.compositionNoteCovers.getResourceId(i % typedArray2.length(), R.drawable.composition_book_one_eyes);
            }
        }
        return i2;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.adapter.setCheckBoxVisibilty(true);
        this.deleteButton.setVisibility(0);
        this.cancelButton.setVisibility(0);
        return true;
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_title_cancel /* 2131230981 */:
                this.adapter.setCheckBoxVisibilty(false);
                this.deleteButton.setVisibility(4);
                this.cancelButton.setVisibility(4);
                break;
            case R.id.btn_title_delete /* 2131230982 */:
                if (isSelectAnyNoteDelete()) {
                    this.deleteDialog.show();
                } else {
                    parentToast("请选择你要删除的作文本");
                }
                break;
        }
    }

    private void initDeleteDialog() {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.note_delete_dialog_layout, (ViewGroup) null);
        this.deleteDialog = new Dialog(this, R.style.CustomDialog);
        int i = MoHenApplication.getWindowScreenSize()[0];
        if (i <= 1280) {
            this.deleteDialog.setContentView(viewInflate, new ViewGroup.LayoutParams(400, 259));
        } else if (i <= 2000) {
            this.deleteDialog.setContentView(viewInflate, new ViewGroup.LayoutParams(Videoio.CAP_UNICAP, 388));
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
        relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.composition.CompositionNoteActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CompositionNoteActivity.this.deleteDialog.dismiss();
            }
        });
        relativeLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.composition.CompositionNoteActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                progressBar.setVisibility(0);
                for (int i2 = 0; i2 < CompositionNoteActivity.this.listNotes.size(); i2++) {
                    CompositionNoteActivity.this.listNotes.get(i2).setNeedCheck(false);
                }
                CompositionNoteActivity.this.adapter.setCheckBoxVisibilty(false);
                CompositionNoteActivity.this.deleteButton.setVisibility(8);
                CompositionNoteActivity.this.cancelButton.setVisibility(8);
                CompositionNoteActivity.this.executeDeleteNotes();
            }
        });
        this.deleteDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.mohen.edu.main.composition.CompositionNoteActivity.3
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                progressBar.setVisibility(8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeDeleteNotes() {
        this.deleteLocalCacheNotes.clear();
        this.deleteSyncCacheNotes.clear();
        for (int i = 0; i < this.listNotes.size(); i++) {
            if (this.listNotes.get(i).isSelected()) {
                if (this.listNotes.get(i).getSync() == 0) {
                    this.deleteLocalCacheNotes.add(this.listNotes.get(i));
                    deleteLocalNotes(this.listNotes.get(i));
                } else {
                    this.deleteSyncCacheNotes.add(this.listNotes.get(i));
                }
            }
        }
        this.adapter.setCheckBoxVisibilty(false);
        this.deleteButton.setVisibility(4);
        this.cancelButton.setVisibility(4);
        if (this.deleteSyncCacheNotes.size() == 0) {
            deleteAchieve();
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < this.deleteSyncCacheNotes.size(); i2++) {
            sb.append(this.deleteSyncCacheNotes.get(i2).getPid() + LatexConstant.COMMA);
        }
        deleteSyncedNotes(sb.toString().substring(0, sb.toString().length() - 1));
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
        List<NewCompositionData> listQueryCompositionByParentId = this.mManager.queryCompositionByParentId(noteItem.getUuid(), this.userInfo.getUserId());
        for (int i = 0; i < listQueryCompositionByParentId.size(); i++) {
            List<NewCompositionPage> compositionPageData = this.mManager.getCompositionPageData(listQueryCompositionByParentId.get(i).getUuid(), this.userInfo.getUserId());
            for (int i2 = 0; i2 < compositionPageData.size(); i2++) {
                deleteCompositionFile(Configure.COMPOSITION_METE + compositionPageData.get(i2).getUuid() + NoteContentParser._FORMAT_PART_LOCUS);
                deleteCompositionFile(Configure.COMPOSITION_METE + compositionPageData.get(i2).getUuid() + NoteContentParser._FORMAT_PART_BACKGROUND);
                deleteCompositionFile(Configure.COMPOSITION_METE + compositionPageData.get(i2).getUuid() + NoteContentParser._FORMAT_PART_ALL);
                this.mManager.deleteOneCompositionPage(compositionPageData.get(i2));
            }
            this.mManager.deleteOneCompositionData(listQueryCompositionByParentId.get(i));
        }
        this.mManager.deleteOneCompositionBook(noteItem);
    }

    private void deleteCompositionFile(String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteAchieve() {
        for (int i = 0; i < this.deleteLocalCacheNotes.size(); i++) {
            this.listNotes.remove(this.deleteLocalCacheNotes.get(i));
        }
        for (int i2 = 0; i2 < this.deleteSyncCacheNotes.size(); i2++) {
            this.listNotes.remove(this.deleteSyncCacheNotes.get(i2));
        }
        this.adapter.notifyDataSetChanged();
        if (this.deleteDialog.isShowing()) {
            this.deleteDialog.dismiss();
        }
    }

    private boolean isSelectAnyNoteDelete() {
        for (int i = 0; i < this.listNotes.size(); i++) {
            if (this.listNotes.get(i).isSelected()) {
                return true;
            }
        }
        return false;
    }
}
