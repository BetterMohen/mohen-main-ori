package com.mohen.edu.main.practice;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Color;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.board.BoardItemAdapter;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.svg.SVGEditorEx;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.Logger;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class PracticeBoardView extends FrameLayout implements View.OnClickListener {
    public static final int _CHOOSE_CLASS = 1;
    public static final int _CHOOSE_GRADE = 2;
    public static final int _CHOOSE_GROUP = 0;
    public static final int _PRACTICE_BOARD_CARD = 4;
    public static final int _PRACTICE_BOARD_CARD_DEFAULT = 8;
    public static final int _PRACTICE_BOARD_CARD_END_PRACTICE = 9;
    public static final int _PRACTICE_BOARD_CARD_MULTIPLE = 5;
    public static final int _PRACTICE_BOARD_CARD_ONLY_OBJECTIVE = 6;
    public static final int _PRACTICE_BOARD_DEFAULT = 1;
    public static final int _PRACTICE_BOARD_SCORE = 0;
    public static final int _PRACTICE_BOARD_SCORE_I_DO = 2;
    public static final int _PRACTICE_BOARD_SCORE_LOAD_TEMP = 12;
    public static final int _PRACTICE_BOARD_SCORE_OTHER_DO = 3;
    public static final int _PRACTICE_BOARD_SHARE = 7;
    public static final int _PRACTICE_HOMEWORK_HAS_SUBMIT = 10;
    public static final int _PRACTICE_HOMEWORK_TEMP = 11;
    private ServiceConnection conn;
    private String content;
    private EditText etShareMessageInput;
    private boolean hasCommit;
    private ICallback.Stub iCallback;
    private IHttpService iHttpService;
    private boolean isBoardCardSolid;
    private ImageView ivMarkingAddObjectiveItem;
    private ImageView ivMarkingAddSubjectiveItem;
    private ImageView ivMarkingDeleteItem;
    private ImageView ivShareChooseClass;
    private ImageView ivShareChooseGrade;
    private ImageView ivShareChooseGroup;
    private ImageView ivShareExecute;
    private ListView lvMarkingTable;
    private BoardItemAdapter mBoardItemAdapter;
    private Context mContext;
    private LayoutInflater mInflater;
    private UserInfo myInfo;
    private int practiceBoardType;
    private int practiceType;
    private RelativeLayout rlMarkingScoreBoard;
    private RelativeLayout rlSharePracticeBoard;
    private int scoreType;
    private int shareChooseType;
    private TextView tvMarkingTitle;

    public PracticeBoardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.practiceBoardType = 0;
        this.scoreType = 2;
        this.shareChooseType = 0;
        this.isBoardCardSolid = false;
        this.hasCommit = false;
        this.conn = new ServiceConnection() { // from class: com.mohen.edu.main.practice.PracticeBoardView.2
            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                PracticeBoardView.this.iHttpService = null;
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                if (iBinder != null) {
                    PracticeBoardView.this.mContext.unbindService(PracticeBoardView.this.conn);
                }
                PracticeBoardView.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
                try {
                    PracticeBoardView.this.iHttpService.registorCallback(PracticeBoardView.this.iCallback);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        };
        this.iCallback = new ICallback.Stub() { // from class: com.mohen.edu.main.practice.PracticeBoardView.3
            @Override // com.mohen.edu.main.aidl.ICallback
            public void onProgress(int i2, int i3) throws RemoteException {
            }

            @Override // com.mohen.edu.main.aidl.ICallback
            public void onStart(int i2) throws RemoteException {
                Logger.debug("login onstart");
            }

            @Override // com.mohen.edu.main.aidl.ICallback
            public void onError(int i2, String str) throws RemoteException {
                if (i2 != 72) {
                    return;
                }
                Log.d("johnson", "message is " + str);
            }

            @Override // com.mohen.edu.main.aidl.ICallback
            public void onCompelete(int i2, String str) throws RemoteException {
                if (i2 != 72) {
                    return;
                }
                PracticeBoardView.this.makeDialog();
            }
        };
        init(context);
    }

    public PracticeBoardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.practiceBoardType = 0;
        this.scoreType = 2;
        this.shareChooseType = 0;
        this.isBoardCardSolid = false;
        this.hasCommit = false;
        this.conn = new ServiceConnection() { // from class: com.mohen.edu.main.practice.PracticeBoardView.2
            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                PracticeBoardView.this.iHttpService = null;
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                if (iBinder != null) {
                    PracticeBoardView.this.mContext.unbindService(PracticeBoardView.this.conn);
                }
                PracticeBoardView.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
                try {
                    PracticeBoardView.this.iHttpService.registorCallback(PracticeBoardView.this.iCallback);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        };
        this.iCallback = new ICallback.Stub() { // from class: com.mohen.edu.main.practice.PracticeBoardView.3
            @Override // com.mohen.edu.main.aidl.ICallback
            public void onProgress(int i2, int i3) throws RemoteException {
            }

            @Override // com.mohen.edu.main.aidl.ICallback
            public void onStart(int i2) throws RemoteException {
                Logger.debug("login onstart");
            }

            @Override // com.mohen.edu.main.aidl.ICallback
            public void onError(int i2, String str) throws RemoteException {
                if (i2 != 72) {
                    return;
                }
                Log.d("johnson", "message is " + str);
            }

            @Override // com.mohen.edu.main.aidl.ICallback
            public void onCompelete(int i2, String str) throws RemoteException {
                if (i2 != 72) {
                    return;
                }
                PracticeBoardView.this.makeDialog();
            }
        };
        init(context);
    }

    public PracticeBoardView(Context context) {
        super(context);
        this.practiceBoardType = 0;
        this.scoreType = 2;
        this.shareChooseType = 0;
        this.isBoardCardSolid = false;
        this.hasCommit = false;
        this.conn = new ServiceConnection() { // from class: com.mohen.edu.main.practice.PracticeBoardView.2
            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                PracticeBoardView.this.iHttpService = null;
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                if (iBinder != null) {
                    PracticeBoardView.this.mContext.unbindService(PracticeBoardView.this.conn);
                }
                PracticeBoardView.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
                try {
                    PracticeBoardView.this.iHttpService.registorCallback(PracticeBoardView.this.iCallback);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        };
        this.iCallback = new ICallback.Stub() { // from class: com.mohen.edu.main.practice.PracticeBoardView.3
            @Override // com.mohen.edu.main.aidl.ICallback
            public void onProgress(int i2, int i3) throws RemoteException {
            }

            @Override // com.mohen.edu.main.aidl.ICallback
            public void onStart(int i2) throws RemoteException {
                Logger.debug("login onstart");
            }

            @Override // com.mohen.edu.main.aidl.ICallback
            public void onError(int i2, String str) throws RemoteException {
                if (i2 != 72) {
                    return;
                }
                Log.d("johnson", "message is " + str);
            }

            @Override // com.mohen.edu.main.aidl.ICallback
            public void onCompelete(int i2, String str) throws RemoteException {
                if (i2 != 72) {
                    return;
                }
                PracticeBoardView.this.makeDialog();
            }
        };
        init(context);
    }

    private void init(Context context) {
        this.mContext = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.mInflater = layoutInflaterFrom;
        initView(layoutInflaterFrom.inflate(R.layout.practice_board, this));
    }

    private void initView(View view) {
        this.rlMarkingScoreBoard = (RelativeLayout) view.findViewById(R.id.rlMarkingScoreBoard);
        this.tvMarkingTitle = (TextView) view.findViewById(R.id.tvMarkingTitle);
        ImageView imageView = (ImageView) view.findViewById(R.id.ivMarkingAddObjectiveItem);
        this.ivMarkingAddObjectiveItem = imageView;
        imageView.setOnClickListener(this);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.ivMarkingAddSubjectiveItem);
        this.ivMarkingAddSubjectiveItem = imageView2;
        imageView2.setOnClickListener(this);
        ImageView imageView3 = (ImageView) view.findViewById(R.id.ivMarkingDeleteItem);
        this.ivMarkingDeleteItem = imageView3;
        imageView3.setOnClickListener(this);
        this.lvMarkingTable = (ListView) view.findViewById(R.id.lvMarkingTable);
        this.rlSharePracticeBoard = (RelativeLayout) view.findViewById(R.id.rlSharePracticeBoard);
        this.etShareMessageInput = (EditText) view.findViewById(R.id.etShareMessageInput);
        ImageView imageView4 = (ImageView) view.findViewById(R.id.ivShareExecute);
        this.ivShareExecute = imageView4;
        imageView4.setOnClickListener(this);
        ImageView imageView5 = (ImageView) view.findViewById(R.id.ivShareChooseClass);
        this.ivShareChooseClass = imageView5;
        imageView5.setOnClickListener(this);
        ImageView imageView6 = (ImageView) view.findViewById(R.id.ivShareChooseGroup);
        this.ivShareChooseGroup = imageView6;
        imageView6.setOnClickListener(this);
        ImageView imageView7 = (ImageView) view.findViewById(R.id.ivShareChooseGrade);
        this.ivShareChooseGrade = imageView7;
        imageView7.setOnClickListener(this);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.lvMarkingTable.setBackgroundColor(Color.parseColor("#dcfbec"));
            this.ivMarkingAddObjectiveItem.setImageResource(R.drawable.add_objective_item);
            this.ivMarkingAddSubjectiveItem.setImageResource(R.drawable.add_subjective_item);
            this.ivMarkingDeleteItem.setImageResource(R.drawable.delete_board_item);
            return;
        }
        if (ProtectedEyesUtils.getUIMode() == 1) {
            this.lvMarkingTable.setBackgroundColor(Color.parseColor("#F1F1ED"));
            this.ivMarkingAddObjectiveItem.setImageResource(R.drawable.add_objective_item_eyes);
            this.ivMarkingAddSubjectiveItem.setImageResource(R.drawable.add_subjective_item_eyes);
            this.ivMarkingDeleteItem.setImageResource(R.drawable.delete_board_item_eyes);
        }
    }

    public void setInfo(int i, int i2, String str, UserInfo userInfo, int i3, boolean z, boolean z2, SVGEditorEx sVGEditorEx, boolean z3) {
        this.practiceBoardType = i;
        this.scoreType = i2;
        this.content = str;
        this.myInfo = userInfo;
        this.practiceType = i3;
        this.isBoardCardSolid = z;
        BoardItemAdapter boardItemAdapter = this.mBoardItemAdapter;
        if (boardItemAdapter == null) {
            BoardItemAdapter boardItemAdapter2 = new BoardItemAdapter(this.mContext, this.isBoardCardSolid, z2, ContentParser.parserBmpId(str), this.practiceBoardType, str, sVGEditorEx);
            this.mBoardItemAdapter = boardItemAdapter2;
            this.lvMarkingTable.setAdapter((ListAdapter) boardItemAdapter2);
        } else {
            boardItemAdapter.updateAnswerMap(z2);
        }
        int i4 = this.practiceBoardType;
        if (i4 == 5) {
            this.rlMarkingScoreBoard.setVisibility(0);
            this.rlSharePracticeBoard.setVisibility(8);
            this.ivMarkingAddObjectiveItem.setVisibility(0);
            if (ProtectedEyesUtils.getUIMode() == 0) {
                this.ivMarkingAddSubjectiveItem.setImageResource(R.drawable.add_subjective_item);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                this.ivMarkingAddSubjectiveItem.setImageResource(R.drawable.add_subjective_item_eyes);
            }
            this.tvMarkingTitle.setText("答题卡");
            if (this.isBoardCardSolid) {
                this.ivMarkingAddObjectiveItem.setVisibility(4);
                this.ivMarkingAddSubjectiveItem.setVisibility(4);
                this.ivMarkingDeleteItem.setVisibility(4);
                this.mBoardItemAdapter.loadResult();
            } else {
                this.ivMarkingAddObjectiveItem.setVisibility(0);
                this.ivMarkingAddSubjectiveItem.setVisibility(0);
                this.ivMarkingDeleteItem.setVisibility(0);
                if (new File(ContentParser.getAnswerTotalLocus(str)).exists()) {
                    this.mBoardItemAdapter.loadCacheAnswer(ContentParser.getAnswerTotalLocus(str), false);
                }
            }
        } else if (i4 == 6) {
            this.rlMarkingScoreBoard.setVisibility(0);
            this.rlSharePracticeBoard.setVisibility(8);
            this.ivMarkingAddObjectiveItem.setVisibility(0);
            if (ProtectedEyesUtils.getUIMode() == 0) {
                this.ivMarkingAddSubjectiveItem.setImageResource(R.drawable.add_subjective_item);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                this.ivMarkingAddSubjectiveItem.setImageResource(R.drawable.add_subjective_item_eyes);
            }
            this.tvMarkingTitle.setText("答题卡");
            if (this.isBoardCardSolid) {
                this.ivMarkingAddObjectiveItem.setVisibility(4);
                this.ivMarkingAddSubjectiveItem.setVisibility(4);
                this.ivMarkingDeleteItem.setVisibility(4);
                this.mBoardItemAdapter.loadOnlyObjectiveResult();
            } else {
                this.ivMarkingAddObjectiveItem.setVisibility(0);
                this.ivMarkingAddSubjectiveItem.setVisibility(4);
                this.ivMarkingDeleteItem.setVisibility(0);
            }
        } else if (i4 == 0) {
            this.rlMarkingScoreBoard.setVisibility(0);
            this.rlSharePracticeBoard.setVisibility(8);
            this.ivMarkingAddObjectiveItem.setVisibility(8);
            if (ProtectedEyesUtils.getUIMode() == 0) {
                this.ivMarkingAddSubjectiveItem.setImageResource(R.drawable.add_board_item);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                this.ivMarkingAddSubjectiveItem.setImageResource(R.drawable.add_board_item_eyes);
            }
            this.tvMarkingTitle.setText("评分");
            if (this.isBoardCardSolid) {
                this.ivMarkingAddObjectiveItem.setVisibility(4);
                this.ivMarkingAddSubjectiveItem.setVisibility(4);
                this.ivMarkingDeleteItem.setVisibility(4);
            }
            int i5 = this.scoreType;
            if (i5 == 2) {
                this.mBoardItemAdapter.loadScoreIDoInfo();
            } else if (i5 == 3) {
                this.mBoardItemAdapter.loadScoreOtherDoInfo();
            } else if (i5 == 12) {
                this.mBoardItemAdapter.loadCacheScoreInfo(ContentParser.getFileTotalCorrect(str, userInfo.getUserId()));
            }
        } else if (i4 == 7) {
            this.rlSharePracticeBoard.setVisibility(0);
        } else if (i4 == 8) {
            this.rlMarkingScoreBoard.setVisibility(0);
            this.rlSharePracticeBoard.setVisibility(8);
            this.ivMarkingAddObjectiveItem.setVisibility(0);
            this.tvMarkingTitle.setText("答题卡");
            this.ivMarkingAddObjectiveItem.setVisibility(4);
            this.ivMarkingAddSubjectiveItem.setVisibility(4);
            this.ivMarkingDeleteItem.setVisibility(4);
            if (new File(ContentParser.getAnswerTotalLocus(str)).exists()) {
                this.mBoardItemAdapter.loadCacheAnswer(ContentParser.getAnswerTotalLocus(str), false);
            } else {
                this.mBoardItemAdapter.notifyDataSetChanged();
            }
        } else if (i4 == 9) {
            this.rlMarkingScoreBoard.setVisibility(0);
            this.rlSharePracticeBoard.setVisibility(8);
            this.ivMarkingAddObjectiveItem.setVisibility(0);
            this.tvMarkingTitle.setText("答题卡");
            this.ivMarkingAddObjectiveItem.setVisibility(4);
            this.ivMarkingAddSubjectiveItem.setVisibility(4);
            this.ivMarkingDeleteItem.setVisibility(4);
            this.mBoardItemAdapter.loadCorrectResultFromTeacher();
        } else if (i4 == 10) {
            this.rlMarkingScoreBoard.setVisibility(0);
            this.rlSharePracticeBoard.setVisibility(8);
            this.ivMarkingAddObjectiveItem.setVisibility(0);
            this.tvMarkingTitle.setText("答题卡");
            this.ivMarkingAddObjectiveItem.setVisibility(4);
            this.ivMarkingAddSubjectiveItem.setVisibility(4);
            this.ivMarkingDeleteItem.setVisibility(4);
            if (ContentParser.parserCorrectExist(str)) {
                this.mBoardItemAdapter.loadCorrectResultFromTeacher();
            }
            this.mBoardItemAdapter.initCheckCorrectLocusInfo();
        } else if (i4 == 11) {
            if (this.isBoardCardSolid) {
                this.ivMarkingAddObjectiveItem.setVisibility(4);
                this.ivMarkingAddSubjectiveItem.setVisibility(4);
                this.ivMarkingDeleteItem.setVisibility(4);
            } else {
                this.ivMarkingAddObjectiveItem.setVisibility(0);
                this.ivMarkingAddSubjectiveItem.setVisibility(0);
                this.ivMarkingDeleteItem.setVisibility(0);
            }
            this.rlMarkingScoreBoard.setVisibility(0);
            this.rlSharePracticeBoard.setVisibility(8);
            this.tvMarkingTitle.setText("答题卡");
            this.mBoardItemAdapter.notifyDataSetChanged();
            this.mBoardItemAdapter.initCheckCorrectLocusInfo();
        }
        if (this.hasCommit) {
            this.ivMarkingAddObjectiveItem.setVisibility(8);
            this.ivMarkingAddSubjectiveItem.setVisibility(8);
            this.ivMarkingDeleteItem.setVisibility(8);
        }
        notifyShareChooseChanged();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.ivMarkingAddObjectiveItem) {
            int i = this.practiceBoardType;
            if (i == 5 || i == 6 || i == 11) {
                this.mBoardItemAdapter.addObjectiveItem();
                return;
            }
            return;
        }
        if (view.getId() == R.id.ivMarkingAddSubjectiveItem) {
            int i2 = this.practiceBoardType;
            if (i2 == 5 || i2 == 11) {
                this.mBoardItemAdapter.addSubjectiveItem();
                return;
            } else {
                if (i2 == 0) {
                    this.mBoardItemAdapter.addStarItem();
                    return;
                }
                return;
            }
        }
        if (view.getId() == R.id.ivMarkingDeleteItem) {
            int i3 = this.practiceBoardType;
            if (i3 == 5 || i3 == 6 || i3 == 11) {
                this.mBoardItemAdapter.reduceItem();
                return;
            } else {
                if (i3 == 0) {
                    this.mBoardItemAdapter.reduceItem();
                    return;
                }
                return;
            }
        }
        if (view.getId() == R.id.ivShareExecute) {
            executeSharePractice(this.shareChooseType);
            return;
        }
        if (view.getId() == R.id.ivShareChooseClass) {
            this.shareChooseType = 1;
            notifyShareChooseChanged();
        } else if (view.getId() == R.id.ivShareChooseGroup) {
            this.shareChooseType = 0;
            notifyShareChooseChanged();
        } else if (view.getId() == R.id.ivShareChooseGrade) {
            this.shareChooseType = 2;
            notifyShareChooseChanged();
        }
    }

    private void notifyShareChooseChanged() {
        int i = this.shareChooseType;
        if (i == 0) {
            this.ivShareChooseGroup.setImageResource(R.drawable.choose_group_pre);
            this.ivShareChooseClass.setImageResource(R.drawable.choose_class_nor);
            this.ivShareChooseGrade.setImageResource(R.drawable.choose_grade_nor);
        } else if (i == 1) {
            this.ivShareChooseGroup.setImageResource(R.drawable.choose_group_nor);
            this.ivShareChooseClass.setImageResource(R.drawable.choose_class_pre);
            this.ivShareChooseGrade.setImageResource(R.drawable.choose_grade_nor);
        } else if (i == 2) {
            this.ivShareChooseGroup.setImageResource(R.drawable.choose_group_nor);
            this.ivShareChooseClass.setImageResource(R.drawable.choose_class_nor);
            this.ivShareChooseGrade.setImageResource(R.drawable.choose_grade_pre);
        }
    }

    private void executeSharePractice(int i) {
        if (this.practiceType == 1) {
            FileUtil.saveByteToFile(BitmapUtil.mergeBitmap(ContentParser.getQuestionSourcePath(this.content, this.myInfo.getUserId()), ContentParser.getPracticeThrumb(this.content)), ContentParser.getPracticeShare(this.content));
        }
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("Msg"));
        serviceIntent.putExtra("mode", Configure.transferUrl("PubMsg"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.myInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("cid", "");
        serviceIntent.putExtra("type", i);
        serviceIntent.putExtra("kid", "");
        serviceIntent.putExtra("tag", "");
        serviceIntent.putExtra("info", this.etShareMessageInput.getText().toString());
        int i2 = this.practiceType;
        if (i2 == 1) {
            serviceIntent.putExtra("file", ContentParser.getPracticeShare(this.content));
        } else if (i2 == 2) {
            serviceIntent.putExtra("file", ContentParser.getPracticeRealCapturePhotoPath(this.content, this.myInfo.getUserId()));
        }
        serviceIntent.putExtra("uuid", "");
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 72);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void makeDialog() {
        final Dialog dialog = new Dialog(this.mContext, R.style.practiceShareSuccess);
        dialog.setContentView(R.layout.practice_share_success_dialog);
        ((TextView) dialog.findViewById(R.id.tvIKnow)).setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.practice.PracticeBoardView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    public void notifyNotAllowAdjust() {
        BoardItemAdapter boardItemAdapter = this.mBoardItemAdapter;
        if (boardItemAdapter != null) {
            boardItemAdapter.notifyNotAllowAdjust();
            this.ivMarkingAddObjectiveItem.setVisibility(8);
            this.ivMarkingAddSubjectiveItem.setVisibility(8);
            this.ivMarkingDeleteItem.setVisibility(8);
            this.hasCommit = true;
        }
    }

    public String collectOnlyObjectiveResult() {
        BoardItemAdapter boardItemAdapter = this.mBoardItemAdapter;
        return boardItemAdapter != null ? boardItemAdapter.collectOnlyObjectiveResult() : "";
    }

    public String collectScoreInfo() {
        BoardItemAdapter boardItemAdapter = this.mBoardItemAdapter;
        return boardItemAdapter != null ? boardItemAdapter.collectTotalScore() : "";
    }

    public void collectTotalResult() {
        BoardItemAdapter boardItemAdapter = this.mBoardItemAdapter;
        if (boardItemAdapter != null) {
            boardItemAdapter.collectTotalResult();
        }
    }

    public void setBoardEdit(boolean z) {
        if (this.mBoardItemAdapter != null) {
            if (z) {
                this.ivMarkingAddSubjectiveItem.setVisibility(0);
                this.ivMarkingAddObjectiveItem.setVisibility(0);
                this.ivMarkingDeleteItem.setVisibility(0);
            } else {
                this.ivMarkingAddSubjectiveItem.setVisibility(8);
                this.ivMarkingAddObjectiveItem.setVisibility(8);
                this.ivMarkingDeleteItem.setVisibility(8);
            }
            this.mBoardItemAdapter.setEidt(z);
        }
    }

    public void loadObjectiveCacheAnswer(String str) {
        BoardItemAdapter boardItemAdapter = this.mBoardItemAdapter;
        if (boardItemAdapter != null) {
            boardItemAdapter.loadCacheAnswer(str, false);
        }
    }

    public boolean checkIsAnyItemExpand() {
        BoardItemAdapter boardItemAdapter = this.mBoardItemAdapter;
        if (boardItemAdapter != null) {
            return boardItemAdapter.checkIsAnyExpand();
        }
        return false;
    }
}
