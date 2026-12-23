package com.mohen.edu.main.note.update;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.action.ActionCollection;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewNotePage;
import com.mohen.edu.main.note.AnimationHelper;
import com.mohen.edu.main.note.FontAttr;
import com.mohen.edu.main.note.NoteItem;
import com.mohen.edu.main.note.NotePenSettingsView;
import com.mohen.edu.main.note.NoteThrumbAdapter;
import com.mohen.edu.main.note.NoteThrumbEntity;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.view.CloseFingerWirte;
import com.mohen.ink.InkInputMode;
import com.mohen.ink.InkView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class NoteParentActivity extends BaseActivity implements View.OnClickListener, AnimationHelper.NoteThrumbListener, NoteThrumbAdapter.ThrumbItemDeleteListener {
    public static final int GET_PAGE = 20;
    protected Button btnExpand;
    protected Button btnLess;
    protected CloseFingerWirte cfwWorkSpace;
    private Dialog clearDialog;
    protected String curCourse;
    protected Dialog exitDialog;
    protected FontAttr fontAttr;
    protected ImageView ivNextPage;
    protected ImageView ivNoteBack;
    protected ImageView ivNoteSource;
    protected ImageView ivNoteThrumbExpand;
    protected ImageView ivNoteThrumbHide;
    protected ImageView ivPreviousPage;
    protected ListView lvNoteThrumb;
    protected AnimationHelper mAnimHelper;
    protected NoteItem mBelongNote;
    protected ActionCollection mCollection;
    protected DbManager mManager;
    protected NoteThrumbAdapter mNoteThrumbAdatper;
    protected Mode mode;
    protected ImageView noteClear;
    protected ImageView notePen;
    protected ImageView notePenAdjust;
    protected TextView noteTitle;
    protected ImageView noteWiser;
    protected List<NewNotePage> pages;
    protected NotePenSettingsView penSettingsParent;
    protected PopupWindow penSettingsWindow;
    protected RelativeLayout rlNoteThrumbLayout;
    protected RelativeLayout rlNoteThrumbLayoutActual;
    protected RelativeLayout rlTopToolsBar;
    protected InkView surface;
    protected List<NoteThrumbEntity> thrumbs;
    protected TextView tvPageInfo;
    protected boolean isNoteThrumbExpand = false;
    protected int pauseColor = -16777216;
    protected float strokeWidth = 2.0f;
    protected boolean needCheckFromServer = true;
    protected long lastItemTime = 0;
    protected boolean hasLoadSurface = false;
    protected int curIndex = 0;
    protected boolean isExiting = false;
    protected float scale = 1.0f;

    public enum Mode {
        LESSON,
        SCREEN,
        PERSON
    }

    abstract boolean deletePage(NewNotePage newNotePage);

    abstract void exit();

    abstract void loadMore(NewNotePage newNotePage);

    abstract void loadNextPage(NewNotePage newNotePage);

    abstract void loadPage(NewNotePage newNotePage);

    abstract void loadPageImage(NewNotePage newNotePage);

    abstract void loadPageLocus(NewNotePage newNotePage);

    abstract void loadPreviousPage(NewNotePage newNotePage);

    abstract void newPage();

    abstract void savePage();

    abstract void saveThrumb(NewNotePage newNotePage, int i, int i2);

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_note_parent_layout);
        initView();
        initSelectPenWindow();
        initExitDialog();
        initClearDialog();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (this.hasLoadSurface) {
            return;
        }
        loadPage(getCurPage());
        this.hasLoadSurface = true;
    }

    protected void initView() {
        this.rlTopToolsBar = (RelativeLayout) findViewById(R.id.rlTopToolsBar);
        this.noteTitle = (TextView) findViewById(R.id.tvNoteTitle);
        this.noteClear = (ImageView) findViewById(R.id.ivNoteClear);
        this.notePenAdjust = (ImageView) findViewById(R.id.ivNotePenAdjust);
        this.ivNoteBack = (ImageView) findViewById(R.id.ivNoteBack);
        this.notePen = (ImageView) findViewById(R.id.ivNotePen);
        this.noteWiser = (ImageView) findViewById(R.id.ivNoteWiser);
        this.btnExpand = (Button) findViewById(R.id.btnExpand);
        this.btnLess = (Button) findViewById(R.id.btnLess);
        this.noteClear.setOnClickListener(this);
        this.notePenAdjust.setOnClickListener(this);
        this.ivNoteBack.setOnClickListener(this);
        this.notePen.setOnClickListener(this);
        this.noteWiser.setOnClickListener(this);
        this.btnExpand.setOnClickListener(this);
        this.btnLess.setOnClickListener(this);
        this.ivNoteSource = (ImageView) findViewById(R.id.ivNoteSource);
        this.cfwWorkSpace = (CloseFingerWirte) findViewById(R.id.cfwNoteWorkspace);
        InkView inkView = (InkView) findViewById(R.id.surface);
        this.surface = inkView;
        inkView.setUserId(getMyInfo().getUserId());
        initPenSettings();
        this.rlNoteThrumbLayout = (RelativeLayout) findViewById(R.id.rlNoteThrumb);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.rlNoteThrumbActual);
        this.rlNoteThrumbLayoutActual = relativeLayout;
        this.lvNoteThrumb = (ListView) relativeLayout.findViewById(R.id.lvNoteThrumbList);
        ImageView imageView = (ImageView) this.rlNoteThrumbLayout.findViewById(R.id.ivNoteThrumbOperation);
        this.ivNoteThrumbExpand = imageView;
        imageView.setImageResource(R.drawable.thrumb_expand);
        this.ivNoteThrumbExpand.setOnClickListener(this);
        ImageView imageView2 = (ImageView) this.rlNoteThrumbLayoutActual.findViewById(R.id.ivNoteThrumbOperation);
        this.ivNoteThrumbHide = imageView2;
        imageView2.setImageResource(R.drawable.thrumb_hide);
        this.ivNoteThrumbHide.setOnClickListener(this);
        this.ivPreviousPage = (ImageView) findViewById(R.id.ivPreviousPage);
        this.ivNextPage = (ImageView) findViewById(R.id.ivNextPage);
        this.ivPreviousPage.setOnClickListener(this);
        this.ivNextPage.setOnClickListener(this);
        this.tvPageInfo = (TextView) findViewById(R.id.tvPageInfo);
        int dimension = ((int) (getResources().getDimension(R.dimen.note_toolbar_height) - getResources().getDimension(R.dimen.note_pen_icon_size))) / 2;
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.rlTopToolsBar.setBackgroundColor(Color.parseColor("#4cc389"));
            this.ivNoteBack.setImageResource(R.drawable.practice_back);
            this.noteClear.setImageResource(R.drawable.note_clear_icon);
            this.notePenAdjust.setImageResource(R.drawable.note_pen_adjust_icon);
            this.ivPreviousPage.setImageResource(R.drawable.page_left);
            this.ivNextPage.setImageResource(R.drawable.page_right);
            this.ivNoteThrumbExpand.setImageResource(R.drawable.thrumb_expand);
            this.ivNoteThrumbHide.setImageResource(R.drawable.thrumb_hide);
            ((ImageView) this.rlNoteThrumbLayout.findViewById(R.id.ivRopeIcon1)).setImageResource(R.drawable.note_thrumb_rope);
            ((ImageView) this.rlNoteThrumbLayout.findViewById(R.id.ivRopeIcon2)).setImageResource(R.drawable.note_thrumb_rope);
            ((ImageView) this.rlNoteThrumbLayoutActual.findViewById(R.id.ivRopeIcon1)).setImageResource(R.drawable.note_thrumb_rope);
            ((ImageView) this.rlNoteThrumbLayoutActual.findViewById(R.id.ivRopeIcon2)).setImageResource(R.drawable.note_thrumb_rope);
            ((RelativeLayout) this.rlNoteThrumbLayout.findViewById(R.id.rlNoteThrumbListArea)).setBackgroundResource(R.drawable.note_thrumb_list_background);
            ((RelativeLayout) this.rlNoteThrumbLayoutActual.findViewById(R.id.rlNoteThrumbListArea)).setBackgroundResource(R.drawable.note_thrumb_list_background);
            BitmapUtil.rebackImageLayer(this.ivNoteSource);
            return;
        }
        if (ProtectedEyesUtils.getUIMode() == 1) {
            this.rlTopToolsBar.setBackgroundColor(Color.parseColor("#58605c"));
            this.ivNoteBack.setImageResource(R.drawable.practice_back_eyes);
            this.noteClear.setImageResource(R.drawable.note_clear_icon_eyes);
            this.notePenAdjust.setImageResource(R.drawable.note_pen_adjust_icon_eyes);
            this.ivPreviousPage.setImageResource(R.drawable.page_left_eyes);
            this.ivNextPage.setImageResource(R.drawable.page_right_eyes);
            this.ivNoteThrumbExpand.setImageResource(R.drawable.thrumb_expand_eyes);
            this.ivNoteThrumbHide.setImageResource(R.drawable.thrumb_hide_eyes);
            ((ImageView) this.rlNoteThrumbLayout.findViewById(R.id.ivRopeIcon1)).setImageResource(R.drawable.note_thrumb_rope_eyes);
            ((ImageView) this.rlNoteThrumbLayout.findViewById(R.id.ivRopeIcon2)).setImageResource(R.drawable.note_thrumb_rope_eyes);
            ((ImageView) this.rlNoteThrumbLayoutActual.findViewById(R.id.ivRopeIcon1)).setImageResource(R.drawable.note_thrumb_rope_eyes);
            ((ImageView) this.rlNoteThrumbLayoutActual.findViewById(R.id.ivRopeIcon2)).setImageResource(R.drawable.note_thrumb_rope_eyes);
            ((RelativeLayout) this.rlNoteThrumbLayout.findViewById(R.id.rlNoteThrumbListArea)).setBackgroundResource(R.drawable.note_thrumb_list_background_eyes);
            ((RelativeLayout) this.rlNoteThrumbLayoutActual.findViewById(R.id.rlNoteThrumbListArea)).setBackgroundResource(R.drawable.note_thrumb_list_background_eyes);
            BitmapUtil.setImageLayer(this.ivNoteSource);
        }
    }

    protected void init() {
        switchToPen();
        this.fontAttr = FontAttr.getDefaultFontAttr();
        AnimationHelper animationHelper = new AnimationHelper(this);
        this.mAnimHelper = animationHelper;
        animationHelper.setNoteThrumbListener(this);
        this.mManager = DbManager.getInstance(this);
        this.mCollection = ActionCollection.getInstance();
        this.thrumbs = new ArrayList();
        if (getMode() == Mode.LESSON) {
            this.curCourse = getIntent().getStringExtra("course");
            this.pages = this.mManager.queryNotePages(12, CourseHelper.getInstance(this).getCurCourse(), this.lastItemTime, getMyInfo().getUserId());
        } else if (getMode() == Mode.SCREEN) {
            this.pages = this.mManager.queryNotePages(10, CourseHelper.getInstance(this).getCurCourse(), 0L, getMyInfo().getUserId());
        } else if (getMode() == Mode.PERSON) {
            this.pages = this.mManager.queryPersonNotePages(14, this.mBelongNote.getPid(), this.mBelongNote.getUuid(), getMyInfo().getUserId());
        }
        if (this.pages.size() < 20) {
            setNeedCheckFromServer(false);
        }
        refreshPageInfo();
        updateThrumbResource();
    }

    protected void updateThrumbResource() {
        this.thrumbs.clear();
        for (int i = 0; i < this.pages.size(); i++) {
            if (getMode() == Mode.LESSON) {
                if (i == this.curIndex) {
                    this.thrumbs.add(new NoteThrumbEntity(i + 1, ContentParser.getQuestionSourcePath(this.pages.get(i).getContent(), getMyInfo().getUserId()), null, true, false));
                } else {
                    this.thrumbs.add(new NoteThrumbEntity(i + 1, ContentParser.getQuestionSourcePath(this.pages.get(i).getContent(), getMyInfo().getUserId()), null, false, false));
                }
            } else if (getMode() == Mode.SCREEN) {
                if (i == this.curIndex) {
                    this.thrumbs.add(new NoteThrumbEntity(i + 1, ContentParser.getCaptureNoteBackground(this.pages.get(i).getUuid()), null, true, false));
                } else {
                    this.thrumbs.add(new NoteThrumbEntity(i + 1, ContentParser.getCaptureNoteBackground(this.pages.get(i).getUuid()), null, false, false));
                }
            } else if (getMode() == Mode.PERSON) {
                if (i == this.curIndex) {
                    this.thrumbs.add(new NoteThrumbEntity(i + 1, ContentParser.getPersonNoteLocusThrumb(this.pages.get(i).getUuid()), null, true, false));
                } else {
                    this.thrumbs.add(new NoteThrumbEntity(i + 1, ContentParser.getPersonNoteLocusThrumb(this.pages.get(i).getUuid()), null, false, false));
                }
            }
        }
        NoteThrumbAdapter noteThrumbAdapter = this.mNoteThrumbAdatper;
        if (noteThrumbAdapter == null) {
            if (getMode() == Mode.LESSON) {
                NoteThrumbAdapter noteThrumbAdapter2 = new NoteThrumbAdapter(this, this.thrumbs, true);
                this.mNoteThrumbAdatper = noteThrumbAdapter2;
                noteThrumbAdapter2.setDeleteItemListener(this);
                this.lvNoteThrumb.setAdapter((ListAdapter) this.mNoteThrumbAdatper);
                this.lvNoteThrumb.setOnItemClickListener(new MyOnItemClickListener(this.lvNoteThrumb, this.mNoteThrumbAdatper, this.thrumbs));
                return;
            }
            NoteThrumbAdapter noteThrumbAdapter3 = new NoteThrumbAdapter(this, this.thrumbs, true);
            this.mNoteThrumbAdatper = noteThrumbAdapter3;
            noteThrumbAdapter3.setDeleteItemListener(this);
            this.lvNoteThrumb.setAdapter((ListAdapter) this.mNoteThrumbAdatper);
            this.lvNoteThrumb.setOnItemClickListener(new MyOnItemClickListener(this.lvNoteThrumb, this.mNoteThrumbAdatper, this.thrumbs));
            return;
        }
        noteThrumbAdapter.updateResource(this.thrumbs);
    }

    private class MyOnItemClickListener implements AdapterView.OnItemClickListener {
        private ListView lvNoteThrumb;
        private NoteThrumbAdapter mAdapter;
        private List<NoteThrumbEntity> thrumbs;

        public MyOnItemClickListener(ListView listView, NoteThrumbAdapter noteThrumbAdapter, List<NoteThrumbEntity> list) {
            this.lvNoteThrumb = listView;
            this.mAdapter = noteThrumbAdapter;
            this.thrumbs = list;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            for (int i2 = 0; i2 < this.thrumbs.size(); i2++) {
                this.thrumbs.get(i2).setChecked(false);
                View childAt = this.lvNoteThrumb.getChildAt(i2);
                if (childAt != null) {
                    if (NoteParentActivity.this.isModify()) {
                        NoteParentActivity.this.savePage();
                    }
                    NoteParentActivity.this.updateNoteThrumbItemView(childAt, i2, this.thrumbs, false);
                }
            }
            for (int i3 = 0; i3 < this.thrumbs.size(); i3++) {
                if (i3 == i) {
                    this.thrumbs.get(i3).setChecked(true);
                    NoteParentActivity.this.updateNoteThrumbItemView(view, i3, this.thrumbs, true);
                }
            }
            this.mAdapter.updateResource(this.thrumbs);
            NoteParentActivity.this.curIndex = i;
            NoteParentActivity noteParentActivity = NoteParentActivity.this;
            noteParentActivity.loadPage(noteParentActivity.getCurPage());
            NoteParentActivity.this.refreshPageInfo();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateNoteThrumbItemView(View view, int i, List<NoteThrumbEntity> list, boolean z) {
        ImageView imageView = (ImageView) view.findViewById(R.id.ivThrumb);
        TextView textView = (TextView) view.findViewById(R.id.tvPageNumber);
        if (z) {
            imageView.setBackgroundResource(R.drawable.note_thrumb_item_sel);
            textView.setTextColor(Color.parseColor("#f5cf89"));
        } else {
            imageView.setBackgroundResource(R.drawable.note_thrumb_item_nor);
            textView.setTextColor(-16777216);
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        hideAllBar();
    }

    public Mode getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: com.mohen.edu.main.note.update.NoteParentActivity$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$mohen$edu$main$note$update$NoteParentActivity$Mode;

        static {
            int[] iArr = new int[Mode.values().length];
            $SwitchMap$com$mohen$edu$main$note$update$NoteParentActivity$Mode = iArr;
            try {
                iArr[Mode.LESSON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$mohen$edu$main$note$update$NoteParentActivity$Mode[Mode.SCREEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$mohen$edu$main$note$update$NoteParentActivity$Mode[Mode.PERSON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public void setMode(Mode mode) {
        NoteItem noteItem;
        this.mode = mode;
        int i = AnonymousClass4.$SwitchMap$com$mohen$edu$main$note$update$NoteParentActivity$Mode[this.mode.ordinal()];
        if (i == 1) {
            this.noteTitle.setText(R.string.class_note_title);
            return;
        }
        if (i == 2) {
            this.noteTitle.setText(R.string.capture_note_title);
        } else if (i == 3 && (noteItem = this.mBelongNote) != null) {
            this.noteTitle.setText(noteItem.getNoteName());
        }
    }

    public void initSelectPenWindow() {
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.note_pen_adjust_view_layout, (ViewGroup) null);
        this.penSettingsWindow = new PopupWindow(viewInflate, (int) getResources().getDimension(R.dimen.note_pen_settings_width), (int) getResources().getDimension(R.dimen.note_pen_settings_height));
        this.penSettingsParent = (NotePenSettingsView) viewInflate.findViewById(R.id.fsv_root);
        this.penSettingsWindow.setTouchable(true);
        this.penSettingsWindow.setOutsideTouchable(true);
        this.penSettingsWindow.setBackgroundDrawable(new BitmapDrawable(getResources(), (Bitmap) null));
        this.penSettingsWindow.setAnimationStyle(R.style.note_pen_select_animation);
        this.penSettingsWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.mohen.edu.main.note.update.NoteParentActivity.1
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                Log.d("johnson", "penSettings onDismiss");
                NoteParentActivity.this.notePenAdjust.setSelected(false);
                NoteParentActivity noteParentActivity = NoteParentActivity.this;
                noteParentActivity.fontAttr = noteParentActivity.penSettingsParent.getFontAttr();
                NoteParentActivity.this.surface.setStrokeColor(NoteParentActivity.this.fontAttr.getColor());
                NoteParentActivity.this.surface.setStrokeWidth(NoteParentActivity.this.fontAttr.getThickness());
                if (DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 32) {
                    NoteParentActivity.this.surface.setStrokeWidth(NoteParentActivity.this.fontAttr.getThickness() + 20);
                }
                NoteParentActivity noteParentActivity2 = NoteParentActivity.this;
                noteParentActivity2.pauseColor = noteParentActivity2.fontAttr.getColor();
                NoteParentActivity noteParentActivity3 = NoteParentActivity.this;
                noteParentActivity3.strokeWidth = noteParentActivity3.fontAttr.getThickness();
            }
        });
    }

    protected void initExitDialog() {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.note_exit_dialog_layout, (ViewGroup) null);
        Dialog dialog = new Dialog(this, R.style.CustomDialog);
        this.exitDialog = dialog;
        dialog.setContentView(viewInflate, new ViewGroup.LayoutParams(-2, -2));
        this.exitDialog.setCanceledOnTouchOutside(false);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.ivMoSign);
        imageView.setBackgroundResource(R.drawable.mo_run);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            ((LinearLayout) viewInflate.findViewById(R.id.llNoteExitDialogAll)).setBackgroundResource(R.drawable.note_exit_dialog_background);
            imageView.setBackgroundResource(R.drawable.mo_run);
            ((ProgressBar) viewInflate.findViewById(R.id.pbProgress)).setVisibility(0);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            ((LinearLayout) viewInflate.findViewById(R.id.llNoteExitDialogAll)).setBackgroundResource(R.drawable.note_exit_dialog_background_eyes);
            imageView.setBackgroundResource(R.drawable.mo_run_eyes);
            ((ProgressBar) viewInflate.findViewById(R.id.pbProgressEyes)).setVisibility(0);
        }
        ((AnimationDrawable) imageView.getBackground()).start();
    }

    protected void initClearDialog() {
        this.clearDialog = new AlertDialog.Builder(this.mContext).setTitle(this.mContext.getString(R.string.clear_person_note_title)).setMessage(this.mContext.getString(R.string.clear_person_note_message)).setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() { // from class: com.mohen.edu.main.note.update.NoteParentActivity.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (NoteParentActivity.this.surface != null) {
                    NoteParentActivity.this.surface.clear();
                }
                NoteParentActivity.this.hideAllBar();
            }
        }).setNegativeButton(R.string.no, new DialogInterface.OnClickListener() { // from class: com.mohen.edu.main.note.update.NoteParentActivity.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                NoteParentActivity.this.clearDialog.dismiss();
                NoteParentActivity.this.hideAllBar();
            }
        }).create();
    }

    protected void expand() {
        updateThrumbResource();
        this.mAnimHelper.expandAnimation(this.rlNoteThrumbLayout, this.rlNoteThrumbLayoutActual);
        this.isNoteThrumbExpand = true;
    }

    protected void hide() {
        this.mAnimHelper.hideAnimation(this.rlNoteThrumbLayout, this.rlNoteThrumbLayoutActual);
        this.isNoteThrumbExpand = false;
    }

    public boolean isNeedCheckFromServer() {
        return this.needCheckFromServer;
    }

    public void setNeedCheckFromServer(boolean z) {
        this.needCheckFromServer = z;
    }

    public long getLastItemTime() {
        return this.lastItemTime;
    }

    public void setLastItemTime(long j) {
        this.lastItemTime = j;
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.ivNoteThrumbOperation) {
            if (isModify()) {
                savePage();
            }
            if (this.isNoteThrumbExpand) {
                hide();
                return;
            } else {
                expand();
                return;
            }
        }
        if (view.getId() == R.id.ivPreviousPage) {
            loadPreviousPage(getCurPage());
            return;
        }
        if (view.getId() == R.id.ivNextPage) {
            loadNextPage(getCurPage());
            return;
        }
        if (view.getId() == R.id.ivNoteBack) {
            exit();
            return;
        }
        if (view.getId() == R.id.ivNotePenAdjust) {
            Log.d("johnson", "on click");
            if (this.notePenAdjust.isSelected()) {
                return;
            }
            this.notePenAdjust.setSelected(true);
            this.penSettingsParent.initFontView(this.fontAttr);
            this.penSettingsWindow.showAtLocation(view, 53, 5, 72);
            return;
        }
        if (view.getId() == R.id.ivNoteClear) {
            this.clearDialog.show();
            return;
        }
        if (view.getId() == R.id.ivNotePen) {
            switchToPen();
            return;
        }
        if (view.getId() == R.id.ivNoteWiser) {
            switchToWiser();
            return;
        }
        if (view.getId() == R.id.btnExpand) {
            this.scale += 0.1f;
            this.ivNoteSource.setPivotX(0.0f);
            this.ivNoteSource.setPivotY(0.0f);
            this.ivNoteSource.setScaleX(this.scale);
            this.ivNoteSource.setScaleY(this.scale);
            return;
        }
        if (view.getId() == R.id.btnLess) {
            this.scale -= 0.1f;
            this.ivNoteSource.setPivotX(0.0f);
            this.ivNoteSource.setPivotY(0.0f);
            this.ivNoteSource.setScaleX(this.scale);
            this.ivNoteSource.setScaleY(this.scale);
        }
    }

    public NewNotePage getCurPage() {
        Log.d("johnson", "pages size is " + this.pages.size());
        NewNotePage newNotePage = this.pages.get(0);
        for (int i = 0; i < this.pages.size(); i++) {
            if (i == this.curIndex) {
                return this.pages.get(i);
            }
        }
        return newNotePage;
    }

    @Override // com.mohen.edu.main.note.AnimationHelper.NoteThrumbListener
    public void expandStart() {
        this.rlNoteThrumbLayoutActual.setVisibility(8);
    }

    @Override // com.mohen.edu.main.note.AnimationHelper.NoteThrumbListener
    public void expandFinish() {
        this.rlNoteThrumbLayoutActual.setVisibility(0);
        this.rlNoteThrumbLayout.setVisibility(8);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.ivNoteThrumbExpand.setImageResource(R.drawable.thrumb_expand);
        } else {
            this.ivNoteThrumbExpand.setImageResource(R.drawable.thrumb_expand_eyes);
        }
    }

    @Override // com.mohen.edu.main.note.AnimationHelper.NoteThrumbListener
    public void hideStart() {
        this.rlNoteThrumbLayoutActual.setVisibility(8);
        this.rlNoteThrumbLayout.setVisibility(0);
    }

    @Override // com.mohen.edu.main.note.AnimationHelper.NoteThrumbListener
    public void hideFinish() {
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.ivNoteThrumbHide.setImageResource(R.drawable.thrumb_hide);
        } else {
            this.ivNoteThrumbHide.setImageResource(R.drawable.thrumb_hide_eyes);
        }
    }

    protected void hideAllBar() {
        if (Build.VERSION.SDK_INT >= 19) {
            getWindow().getDecorView().setSystemUiVisibility(5126);
        } else {
            getWindow().getDecorView().setSystemUiVisibility(1030);
        }
    }

    protected void refreshPageInfo() {
        if (this.pages != null) {
            this.tvPageInfo.setText(getString(R.string.lesson_note_page_info, new Object[]{(this.curIndex + 1) + "", this.pages.size() + ""}));
        }
    }

    protected boolean isModify() {
        return this.surface.isModify();
    }

    protected void updateResource() {
        int i = 0;
        if (getMode() == Mode.LESSON) {
            this.pages = this.mManager.queryNotePages(12, CourseHelper.getInstance(this).getCurCourse(), 0L, getMyInfo().getUserId());
            this.thrumbs.clear();
            while (i < this.pages.size()) {
                if (i == this.curIndex) {
                    this.thrumbs.add(new NoteThrumbEntity(i + 1, ContentParser.getQuestionSourcePath(this.pages.get(i).getContent(), getMyInfo().getUserId()), null, true, false));
                } else {
                    this.thrumbs.add(new NoteThrumbEntity(i + 1, ContentParser.getQuestionSourcePath(this.pages.get(i).getContent(), getMyInfo().getUserId()), null, false, false));
                }
                i++;
            }
        } else if (getMode() == Mode.SCREEN) {
            this.pages = this.mManager.queryNotePages(10, CourseHelper.getInstance(this).getCurCourse(), 0L, getMyInfo().getUserId());
            this.thrumbs.clear();
            while (i < this.pages.size()) {
                if (i == this.curIndex) {
                    this.thrumbs.add(new NoteThrumbEntity(i + 1, ContentParser.getCaptureNoteBackground(this.pages.get(i).getUuid()), null, true, false));
                } else {
                    this.thrumbs.add(new NoteThrumbEntity(i + 1, ContentParser.getCaptureNoteBackground(this.pages.get(i).getUuid()), null, false, false));
                }
                i++;
            }
        } else if (getMode() == Mode.PERSON) {
            this.pages = this.mManager.queryPersonNotePages(14, this.mBelongNote.getPid(), this.mBelongNote.getUuid(), getMyInfo().getUserId());
            this.thrumbs.clear();
            while (i < this.pages.size()) {
                if (i == this.curIndex) {
                    this.thrumbs.add(new NoteThrumbEntity(i + 1, ContentParser.getPersonNoteLocusThrumb(this.pages.get(i).getUuid()), null, true, false));
                } else {
                    this.thrumbs.add(new NoteThrumbEntity(i + 1, ContentParser.getPersonNoteLocusThrumb(this.pages.get(i).getUuid()), null, false, false));
                }
                i++;
            }
        }
        this.mNoteThrumbAdatper.updateResource(this.thrumbs);
        refreshPageInfo();
    }

    protected void initPenSettings() {
        InkView inkView = this.surface;
        if (inkView != null) {
            inkView.setStrokeColor(this.pauseColor);
            this.surface.setStrokeWidth(this.strokeWidth);
            if (DevicesModel.getDeviceStyle() == 47) {
                this.surface.setStrokeWidth(20.0f);
            } else if (DevicesModel.getDeviceStyle() == 32) {
                this.surface.setStrokeWidth(20.0f);
            }
        }
    }

    protected void switchToPen() {
        InkView.setMode(InkInputMode.INKING);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.notePen.setImageResource(R.drawable.new_note_pen_sel);
            this.noteWiser.setImageResource(R.drawable.new_note_wiper_nor);
        } else {
            this.notePen.setImageResource(R.drawable.new_note_pen_sel_eyes);
            this.noteWiser.setImageResource(R.drawable.new_note_wiper_nor_eyes);
        }
    }

    protected void switchToWiser() {
        InkView.setMode(InkInputMode.ERASING);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.noteWiser.setImageResource(R.drawable.new_note_wiper_sel);
            this.notePen.setImageResource(R.drawable.new_note_pen_nor);
        } else {
            this.noteWiser.setImageResource(R.drawable.new_note_wiper_sel_eyes);
            this.notePen.setImageResource(R.drawable.new_note_pen_nor_eyes);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            exit();
        }
        return super.onKeyDown(i, keyEvent);
    }
}
