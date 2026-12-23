package com.mohen.edu.main.composition;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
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
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.itextpdf.text.pdf.codec.TIFFConstants;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewCompositionData;
import com.mohen.edu.main.database.entity.NewCompositionPage;
import com.mohen.edu.main.database.entity.NoteContentParser;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.Logger;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import org.opencv.videoio.Videoio;

/* JADX INFO: loaded from: classes.dex */
public class NewCompositionListActivity extends BaseActivity implements CompositionListHelper.CompositionListCallback, CompositionViewHelper.CompositionViewCallback {
    private Dialog addCompositionDialog;
    private String compositionBookName;
    private TypedArray compositionShades;
    private Dialog deleteDialog;
    private EditText etInput;
    private IHttpService iHttpService;
    private ImageView ivAddComposition;
    private ImageView ivCancel;
    private ImageView ivCompositionPartBackground;
    private ImageView ivDelete;
    private String localId;
    private ListView lvCompositionListView;
    private CompositionDataAdapter mAdapter;
    private NewCompositionData mCurComposition;
    private NewCompositionData mCurCreateNewCompositionData;
    private PostUnit mCurPostUnit;
    private CompositionListHelper mListHelper;
    private DbManager mManager;
    private PostRunnable mPostRunnable;
    private CompositionViewHelper mViewHelper;
    private int noteType;
    private RelativeLayout rlToolsLayout;
    private String syncId;
    private TextView tvCompositionBookName;
    private UserInfo userInfo;
    private List<NewCompositionData> compositionList = new ArrayList();
    public Object lockObject = new Object();
    private List<NewCompositionData> deleteSyncCache = new ArrayList();
    private List<NewCompositionData> deleteLocalCache = new ArrayList();
    private boolean endCreate = true;
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.composition.NewCompositionListActivity.1
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            NewCompositionListActivity.this.iHttpService = null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                NewCompositionListActivity newCompositionListActivity = NewCompositionListActivity.this;
                newCompositionListActivity.unbindService(newCompositionListActivity.conn);
            }
            NewCompositionListActivity.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                NewCompositionListActivity.this.iHttpService.registorCallback(NewCompositionListActivity.this.iCallback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    };
    private ICallback.Stub iCallback = new ICallback.Stub() { // from class: com.mohen.edu.main.composition.NewCompositionListActivity.2
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
            Logger.debug("login onstart");
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            NewCompositionListActivity.this.parentToast(str);
            if (i != 34) {
                if (i != 54) {
                    return;
                }
                NewCompositionListActivity.this.endCreate = true;
            } else {
                NewCompositionListActivity.this.deleteSyncCache.clear();
                NewCompositionListActivity.this.deleteAchieve();
                NewCompositionListActivity.this.parentToast("删除失败:" + str);
            }
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i == 34) {
                Log.d("johnson", "delete sync note success");
                for (int i2 = 0; i2 < NewCompositionListActivity.this.deleteSyncCache.size(); i2++) {
                    NewCompositionListActivity newCompositionListActivity = NewCompositionListActivity.this;
                    newCompositionListActivity.deleteLocalCompositionData((NewCompositionData) newCompositionListActivity.deleteSyncCache.get(i2));
                }
                NewCompositionListActivity.this.deleteAchieve();
                return;
            }
            if (i != 54) {
                return;
            }
            try {
                NewCompositionListActivity.this.endCreate = true;
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("_id");
                String string2 = jSONObject.getString("updateDate");
                String string3 = jSONObject.getString("uuid");
                NewCompositionListActivity.this.mCurCreateNewCompositionData.setId(string);
                NewCompositionListActivity.this.mCurCreateNewCompositionData.setSyncCreateTime(string2);
                NewCompositionListActivity.this.mCurCreateNewCompositionData.setUuid(string3);
                NewCompositionListActivity.this.mCurCreateNewCompositionData.setSync(1);
                NewCompositionListActivity.this.mManager.insertLocalCompostionData(NewCompositionListActivity.this.mCurCreateNewCompositionData);
                NewCompositionListActivity.this.compositionList.add(NewCompositionListActivity.this.mCurCreateNewCompositionData);
                NewCompositionListActivity.this.mAdapter.notifyDataSetChanged();
                NewCompositionListActivity.this.etInput.setText("");
                NewCompositionListActivity.this.addCompositionDialog.cancel();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    @Override // com.mohen.edu.main.composition.CompositionListHelper.CompositionListCallback
    public void checkFail() {
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.composition_list_layout);
        UserInfo myInfo = getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
            return;
        }
        this.mManager = DbManager.getInstance(this);
        initView();
        createAddNoteDialog();
        initDeleteDialog();
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.compositionShades = getResources().obtainTypedArray(R.array.composition_title_shapes);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.compositionShades = getResources().obtainTypedArray(R.array.composition_title_shapes_eyes);
        }
    }

    private void initView() {
        this.compositionBookName = getIntent().getStringExtra("compositionBookName");
        this.noteType = getIntent().getIntExtra("type", 16);
        this.syncId = getIntent().getStringExtra("syncId");
        String stringExtra = getIntent().getStringExtra("localId");
        this.localId = stringExtra;
        if (this.mManager.isCompositionBookExist(stringExtra, this.userInfo.getUserId())) {
            this.syncId = this.mManager.getCompositionBookId(this.localId, this.userInfo.getUserId());
        }
        this.rlToolsLayout = (RelativeLayout) findViewById(R.id.rlToolsLayout);
        this.ivCompositionPartBackground = (ImageView) findViewById(R.id.ivCompositionPartBackground);
        this.lvCompositionListView = (ListView) findViewById(R.id.lvCompositionListView);
        ImageView imageView = (ImageView) findViewById(R.id.ivAddComposition);
        this.ivAddComposition = imageView;
        imageView.setOnClickListener(new MyClickListener());
        TextView textView = (TextView) findViewById(R.id.tvCompositionBookName);
        this.tvCompositionBookName = textView;
        textView.setText(this.compositionBookName);
        this.ivDelete = (ImageView) findViewById(R.id.btn_title_delete);
        this.ivCancel = (ImageView) findViewById(R.id.btn_title_cancel);
        this.ivDelete.setOnClickListener(new MyClickListener());
        this.ivCancel.setOnClickListener(new MyClickListener());
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.rlToolsLayout.setBackgroundColor(Color.parseColor("#4cc389"));
            this.ivCompositionPartBackground.setImageResource(R.drawable.composition_list_part_background);
            this.ivAddComposition.setImageResource(R.drawable.create_composition);
            this.ivDelete.setImageResource(R.drawable.person_note_item_delete);
            this.ivCancel.setImageResource(R.drawable.person_note_item_cancel);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.rlToolsLayout.setBackgroundColor(Color.parseColor("#6F6F6F"));
            this.ivCompositionPartBackground.setImageResource(R.drawable.composition_list_part_background_eyes);
            this.ivAddComposition.setImageResource(R.drawable.create_composition_eyes);
            this.ivDelete.setImageResource(R.drawable.person_note_item_delete_eyes);
            this.ivCancel.setImageResource(R.drawable.person_note_item_cancel_eyes);
        }
        refreshCompositionList();
        this.mPostRunnable = new PostRunnable(new ArrayList());
        new Thread(this.mPostRunnable).start();
        CompositionListHelper compositionListHelper = new CompositionListHelper(this, this.userInfo.getUserKey(), this.userInfo.getUserId(), this.syncId, this.localId);
        this.mListHelper = compositionListHelper;
        compositionListHelper.setCompositionListCallback(this);
        this.mListHelper.initCompositionList();
    }

    private void refreshCompositionList() {
        this.compositionList.clear();
        this.compositionList = this.mManager.queryCompositionByParentId(this.localId, this.userInfo.getUserId());
        Log.d("johnson", "refresh composition list size is " + this.compositionList.size());
        CompositionDataAdapter compositionDataAdapter = this.mAdapter;
        if (compositionDataAdapter != null) {
            compositionDataAdapter.updateCompositionList(this.compositionList);
            this.mAdapter.notifyDataSetChanged();
            return;
        }
        CompositionDataAdapter compositionDataAdapter2 = new CompositionDataAdapter(this, this.compositionList);
        this.mAdapter = compositionDataAdapter2;
        this.lvCompositionListView.setAdapter((ListAdapter) compositionDataAdapter2);
        this.lvCompositionListView.setOnItemClickListener(new MyOnItemClickListener());
        this.lvCompositionListView.setOnItemLongClickListener(new MyOnItemClickListener());
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        refreshCompositionList();
    }

    private class MyOnItemClickListener implements AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener {
        private MyOnItemClickListener() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (NewCompositionListActivity.this.endCreate) {
                NewCompositionData newCompositionData = (NewCompositionData) NewCompositionListActivity.this.compositionList.get(i);
                NewCompositionListActivity newCompositionListActivity = NewCompositionListActivity.this;
                NewCompositionListActivity newCompositionListActivity2 = NewCompositionListActivity.this;
                newCompositionListActivity.mViewHelper = new CompositionViewHelper(newCompositionListActivity2, newCompositionListActivity2.userInfo.getUserKey(), NewCompositionListActivity.this.userInfo.getUserId(), newCompositionData.getId(), newCompositionData.getUuid(), newCompositionData.getName());
                NewCompositionListActivity.this.mViewHelper.setCompositionViewCallback(NewCompositionListActivity.this);
                NewCompositionListActivity.this.mViewHelper.initCompositionPage();
                return;
            }
            MoHenApplication.moHenSelf.showToast("正在同步新建的作文集，请等待作文集同步完成之后再打开");
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
            NewCompositionListActivity.this.mAdapter.setVisible(true);
            NewCompositionListActivity.this.mAdapter.notifyDataSetChanged();
            NewCompositionListActivity.this.ivDelete.setVisibility(0);
            NewCompositionListActivity.this.ivCancel.setVisibility(0);
            return false;
        }
    }

    private void createAddNoteDialog() {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.dialog_add_composition_note, (ViewGroup) null);
        this.addCompositionDialog = new Dialog(this, R.style.CustomDialog);
        int i = MoHenApplication.getWindowScreenSize()[0];
        if (i <= 1280) {
            this.addCompositionDialog.setContentView(viewInflate, new ViewGroup.LayoutParams(516, TIFFConstants.TIFFTAG_HOSTCOMPUTER));
        } else if (i <= 2000) {
            this.addCompositionDialog.setContentView(viewInflate, new ViewGroup.LayoutParams(774, Videoio.CV_CAP_PROP_XI_IMAGE_IS_COLOR));
        } else {
            this.addCompositionDialog.setContentView(viewInflate, new ViewGroup.LayoutParams(963, 590));
        }
        this.addCompositionDialog.setCanceledOnTouchOutside(true);
        EditText editText = (EditText) viewInflate.findViewById(R.id.et_input_note);
        this.etInput = editText;
        editText.setHint(R.string.input_composition_name_hint);
        if (DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21) {
            this.etInput.setTextSize(12.0f);
        }
        ((TextView) viewInflate.findViewById(R.id.tvCreateTitle)).setText("创建作文");
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(R.id.rlNewCompositionDialog);
        RelativeLayout relativeLayout2 = (RelativeLayout) viewInflate.findViewById(R.id.rlCancel);
        RelativeLayout relativeLayout3 = (RelativeLayout) viewInflate.findViewById(R.id.rlSure);
        relativeLayout2.setOnClickListener(new MyClickListener());
        relativeLayout3.setOnClickListener(new MyClickListener());
        viewInflate.findViewById(R.id.cancel_add_note).setOnClickListener(new MyClickListener());
        if (ProtectedEyesUtils.getUIMode() == 0) {
            relativeLayout.setBackgroundResource(R.drawable.new_composition_background);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            relativeLayout.setBackgroundResource(R.drawable.new_composition_background_eyes);
        }
    }

    class CompositionDataAdapter extends BaseAdapter {
        private List<NewCompositionData> compositionList;
        private boolean isVisible;
        private Context mContext;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        public CompositionDataAdapter(Context context, List<NewCompositionData> list) {
            this.mContext = context;
            this.compositionList = list;
        }

        public void updateCompositionList(List<NewCompositionData> list) {
            this.compositionList = list;
        }

        public void setVisible(boolean z) {
            this.isVisible = z;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.compositionList.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.compositionList.get(i);
        }

        @Override // android.widget.Adapter
        public View getView(final int i, View view, ViewGroup viewGroup) {
            View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.new_composition_item_layout, viewGroup, false);
            ViewHelper viewHelper = new ViewHelper();
            viewHelper.rlCompositionListAll = (RelativeLayout) viewInflate.findViewById(R.id.rlCompositionListAll);
            viewHelper.rlCompositionTitle = (RelativeLayout) viewInflate.findViewById(R.id.rlCompositionTitle);
            viewHelper.tvCompositionTtile = (TextView) viewInflate.findViewById(R.id.tvCompositionTtile);
            viewHelper.tvCompositionName = (TextView) viewInflate.findViewById(R.id.tvCompositionName);
            viewHelper.tvCreateTime = (TextView) viewInflate.findViewById(R.id.tvCreateTime);
            viewHelper.ivSyncSign = (ImageView) viewInflate.findViewById(R.id.ivSyncSign);
            viewHelper.checkBox = (CheckBox) viewInflate.findViewById(R.id.cbCheckBox);
            viewInflate.setTag(viewHelper);
            viewHelper.rlCompositionTitle.setBackgroundResource(NewCompositionListActivity.this.getCompositionTitleShade(i));
            viewHelper.tvCompositionTtile.setText(this.compositionList.get(i).getName().substring(0, 1));
            viewHelper.tvCompositionName.setText(this.compositionList.get(i).getName());
            viewHelper.tvCreateTime.setText(this.compositionList.get(i).getLocalCreateTime());
            this.compositionList.get(i).getSync();
            if (ProtectedEyesUtils.getUIMode() == 0) {
                viewHelper.rlCompositionListAll.setBackgroundResource(R.drawable.composition_list_background);
                viewHelper.checkBox.setButtonDrawable(R.drawable.checkbox_seletor);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                viewHelper.rlCompositionListAll.setBackgroundResource(R.drawable.composition_list_background_eyes);
                viewHelper.checkBox.setButtonDrawable(R.drawable.checkbox_seletor_eyes);
            }
            if (this.isVisible) {
                viewHelper.checkBox.setVisibility(0);
            } else {
                viewHelper.checkBox.setVisibility(4);
            }
            if (this.compositionList.get(i).isSelected()) {
                viewHelper.checkBox.setChecked(true);
            } else {
                viewHelper.checkBox.setChecked(false);
            }
            viewHelper.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.mohen.edu.main.composition.NewCompositionListActivity.CompositionDataAdapter.1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    if (z) {
                        ((NewCompositionData) CompositionDataAdapter.this.compositionList.get(i)).setSelected(true);
                    } else {
                        ((NewCompositionData) CompositionDataAdapter.this.compositionList.get(i)).setSelected(false);
                    }
                }
            });
            return viewInflate;
        }

        class ViewHelper {
            CheckBox checkBox;
            ImageView ivSyncSign;
            RelativeLayout rlCompositionListAll;
            RelativeLayout rlCompositionTitle;
            TextView tvCompositionName;
            TextView tvCompositionTtile;
            TextView tvCreateTime;

            ViewHelper() {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCompositionTitleShade(int i) {
        TypedArray typedArray = this.compositionShades;
        if (typedArray == null) {
            return R.drawable.composition_title_shape_blue;
        }
        return this.compositionShades.getResourceId(i % typedArray.length(), R.drawable.composition_title_shape_blue);
    }

    private class MyClickListener implements View.OnClickListener {
        private MyClickListener() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() == R.id.ivAddComposition) {
                NewCompositionListActivity.this.addCompositionDialog.show();
                return;
            }
            if (view.getId() == R.id.btn_ok) {
                if (NewCompositionListActivity.this.etInput.getText().toString().trim().equals("")) {
                    NewCompositionListActivity newCompositionListActivity = NewCompositionListActivity.this;
                    newCompositionListActivity.parentToast(newCompositionListActivity.getString(R.string.input_create_composition_name));
                    return;
                }
                NewCompositionData newCompositionData = new NewCompositionData();
                newCompositionData.setId("");
                newCompositionData.setUid(NewCompositionListActivity.this.userInfo.getUserId());
                newCompositionData.setLocalCreateTime(DateUtil.getCurrentDetailTime());
                newCompositionData.setMd5("");
                newCompositionData.setName(NewCompositionListActivity.this.etInput.getText().toString());
                newCompositionData.setNoteId(NewCompositionListActivity.this.localId);
                newCompositionData.setNumber(1);
                newCompositionData.setSync(0);
                newCompositionData.setSyncCreateTime("");
                newCompositionData.setUuid(NoteContentParser.getRandomUUID());
                NewCompositionListActivity.this.mCurCreateNewCompositionData = newCompositionData;
                NewCompositionListActivity.this.endCreate = false;
                NewCompositionListActivity newCompositionListActivity2 = NewCompositionListActivity.this;
                newCompositionListActivity2.submitCreateComposition(newCompositionListActivity2.mCurCreateNewCompositionData.getName(), NewCompositionListActivity.this.mCurCreateNewCompositionData.getUuid());
                return;
            }
            if (view.getId() == R.id.btn_cancel) {
                NewCompositionListActivity.this.etInput.setText("");
                NewCompositionListActivity.this.addCompositionDialog.cancel();
                return;
            }
            if (view.getId() == R.id.rlCancel) {
                NewCompositionListActivity.this.etInput.setText("");
                NewCompositionListActivity.this.addCompositionDialog.cancel();
                return;
            }
            if (view.getId() == R.id.rlSure) {
                if (!NewCompositionListActivity.this.etInput.getText().toString().trim().equals("")) {
                    if (NewCompositionListActivity.this.endCreate) {
                        NewCompositionData newCompositionData2 = new NewCompositionData();
                        newCompositionData2.setId("");
                        newCompositionData2.setUid(NewCompositionListActivity.this.userInfo.getUserId());
                        newCompositionData2.setLocalCreateTime(DateUtil.getCurrentDetailTime());
                        newCompositionData2.setMd5("");
                        newCompositionData2.setName(NewCompositionListActivity.this.etInput.getText().toString());
                        newCompositionData2.setNoteId(NewCompositionListActivity.this.localId);
                        newCompositionData2.setNumber(1);
                        newCompositionData2.setSync(0);
                        newCompositionData2.setSyncCreateTime("");
                        newCompositionData2.setUuid(NoteContentParser.getRandomUUID());
                        NewCompositionListActivity.this.mCurCreateNewCompositionData = newCompositionData2;
                        NewCompositionListActivity.this.endCreate = false;
                        NewCompositionListActivity newCompositionListActivity3 = NewCompositionListActivity.this;
                        newCompositionListActivity3.submitCreateComposition(newCompositionListActivity3.mCurCreateNewCompositionData.getName(), NewCompositionListActivity.this.mCurCreateNewCompositionData.getUuid());
                        return;
                    }
                    return;
                }
                NewCompositionListActivity newCompositionListActivity4 = NewCompositionListActivity.this;
                newCompositionListActivity4.parentToast(newCompositionListActivity4.getString(R.string.input_create_composition_name));
                return;
            }
            if (view.getId() == R.id.cancel_add_note) {
                NewCompositionListActivity.this.etInput.setText("");
                NewCompositionListActivity.this.addCompositionDialog.cancel();
                return;
            }
            if (view.getId() == R.id.btn_title_cancel) {
                NewCompositionListActivity.this.mAdapter.setVisible(false);
                NewCompositionListActivity.this.mAdapter.notifyDataSetChanged();
                NewCompositionListActivity.this.ivDelete.setVisibility(4);
                NewCompositionListActivity.this.ivCancel.setVisibility(4);
                return;
            }
            if (view.getId() == R.id.btn_title_delete) {
                if (NewCompositionListActivity.this.isSelectAnyNoteDelete()) {
                    NewCompositionListActivity.this.deleteDialog.show();
                } else {
                    NewCompositionListActivity.this.parentToast("请选择你要删除的作文");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void submitCreateComposition(String str, String str2) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("MySpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("newNote"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("name", Configure.transferUrl(str));
        serviceIntent.putExtra("type", Configure.transferUrl("16"));
        serviceIntent.putExtra("subid", Configure.transferUrl(this.syncId));
        serviceIntent.putExtra("uuid", Configure.transferUrl(str2));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 54);
        bindService(serviceIntent, this.conn, 1);
    }

    private void checkUnSyncCompostionData() {
        List<NewCompositionData> listQueryCompositionByParentId = this.mManager.queryCompositionByParentId(this.localId, this.userInfo.getUserId());
        for (int i = 0; i < listQueryCompositionByParentId.size(); i++) {
            if (listQueryCompositionByParentId.get(i).getSync() == 0) {
                this.mPostRunnable.addPostItem(new PostUnit(this.localId, listQueryCompositionByParentId.get(i).getUuid(), listQueryCompositionByParentId.get(i).getName(), 16));
            }
        }
        if (this.mPostRunnable.needPostList.size() != 0) {
            synchronized (this.lockObject) {
                this.lockObject.notifyAll();
            }
        }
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
                        synchronized (NewCompositionListActivity.this.lockObject) {
                            NewCompositionListActivity.this.lockObject.wait();
                        }
                    } else {
                        NewCompositionListActivity.this.mCurPostUnit = this.needPostList.get(0);
                        NewCompositionListActivity newCompositionListActivity = NewCompositionListActivity.this;
                        newCompositionListActivity.submitCreateComposition(newCompositionListActivity.mCurPostUnit.name, NewCompositionListActivity.this.mCurPostUnit.uuid);
                        synchronized (NewCompositionListActivity.this.lockObject) {
                            NewCompositionListActivity.this.lockObject.wait();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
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
        final ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.loadingProgress);
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(R.id.rlAddCompositionDialog);
        RelativeLayout relativeLayout2 = (RelativeLayout) viewInflate.findViewById(R.id.rlCancel);
        RelativeLayout relativeLayout3 = (RelativeLayout) viewInflate.findViewById(R.id.rlSure);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            relativeLayout.setBackgroundResource(R.drawable.note_delete_dialog_background);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            relativeLayout.setBackgroundResource(R.drawable.note_delete_dialog_background_eyes);
        }
        relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.composition.NewCompositionListActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NewCompositionListActivity.this.deleteDialog.dismiss();
            }
        });
        relativeLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.composition.NewCompositionListActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                progressBar.setVisibility(0);
                NewCompositionListActivity.this.mAdapter.setVisible(false);
                NewCompositionListActivity.this.mAdapter.notifyDataSetChanged();
                NewCompositionListActivity.this.ivDelete.setVisibility(4);
                NewCompositionListActivity.this.ivCancel.setVisibility(4);
                NewCompositionListActivity.this.executeDeleteComposition();
            }
        });
        this.deleteDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.mohen.edu.main.composition.NewCompositionListActivity.5
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                progressBar.setVisibility(8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isSelectAnyNoteDelete() {
        for (int i = 0; i < this.compositionList.size(); i++) {
            if (this.compositionList.get(i).isSelected()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeDeleteComposition() {
        Log.d("johnson", "executeDeleteComposition");
        this.deleteLocalCache.clear();
        this.deleteSyncCache.clear();
        for (int i = 0; i < this.compositionList.size(); i++) {
            if (this.compositionList.get(i).isSelected()) {
                if (this.compositionList.get(i).getSync() == 0) {
                    this.deleteLocalCache.add(this.compositionList.get(i));
                    deleteLocalCompositionData(this.compositionList.get(i));
                } else if (this.compositionList.get(i).getSync() == 1) {
                    this.deleteSyncCache.add(this.compositionList.get(i));
                }
            }
        }
        this.mAdapter.setVisible(false);
        this.ivDelete.setVisibility(4);
        this.ivCancel.setVisibility(4);
        if (this.deleteSyncCache.size() == 0) {
            deleteAchieve();
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < this.deleteSyncCache.size(); i2++) {
            sb.append(this.deleteSyncCache.get(i2).getId() + LatexConstant.COMMA);
        }
        deleteSyncCompositionData(sb.toString().substring(0, sb.toString().length() - 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteLocalCompositionData(NewCompositionData newCompositionData) {
        Log.d("johnson", "deleteLocalCompositionData");
        List<NewCompositionPage> compositionPageData = this.mManager.getCompositionPageData(newCompositionData.getUuid(), this.userInfo.getUserId());
        for (int i = 0; i < compositionPageData.size(); i++) {
            deleteCompositionFile(Configure.COMPOSITION_METE + compositionPageData.get(i).getUuid() + NoteContentParser._FORMAT_PART_LOCUS);
            deleteCompositionFile(Configure.COMPOSITION_METE + compositionPageData.get(i).getUuid() + NoteContentParser._FORMAT_PART_BACKGROUND);
            deleteCompositionFile(Configure.COMPOSITION_METE + compositionPageData.get(i).getUuid() + NoteContentParser._FORMAT_PART_ALL);
            this.mManager.deleteOneCompositionPage(compositionPageData.get(i));
        }
        this.mManager.deleteOneCompositionData(newCompositionData);
    }

    private void deleteCompositionFile(String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    private void deleteSyncCompositionData(String str) {
        Log.d("johnson", "deleteSyncCompositionData");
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
    public void deleteAchieve() {
        Log.d("johnson", "deleteAchieve");
        for (int i = 0; i < this.deleteLocalCache.size(); i++) {
            this.compositionList.remove(this.deleteLocalCache.get(i));
        }
        for (int i2 = 0; i2 < this.deleteSyncCache.size(); i2++) {
            this.compositionList.remove(this.deleteSyncCache.get(i2));
        }
        this.mAdapter.notifyDataSetChanged();
        if (this.deleteDialog.isShowing()) {
            this.deleteDialog.dismiss();
        }
    }

    @Override // com.mohen.edu.main.composition.CompositionListHelper.CompositionListCallback
    public void checkSuccess() {
        refreshCompositionList();
        checkUnSyncCompostionData();
    }

    @Override // com.mohen.edu.main.composition.CompositionViewHelper.CompositionViewCallback
    public void viewCheckSuccess(String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.putExtra("type", this.noteType);
        intent.putExtra("localId", str2);
        intent.putExtra("syncId", str);
        intent.putExtra("name", str3);
        intent.setClass(this, CompositionViewActivity.class);
        startActivity(intent);
    }

    @Override // com.mohen.edu.main.composition.CompositionViewHelper.CompositionViewCallback
    public void viewCheckFail(String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.putExtra("type", this.noteType);
        intent.putExtra("localId", str2);
        intent.putExtra("syncId", str);
        intent.putExtra("name", str3);
        intent.setClass(this, CompositionViewActivity.class);
        startActivity(intent);
    }
}
