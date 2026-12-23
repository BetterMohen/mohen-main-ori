package com.mohen.edu.main.composition;

import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.SinglePhotoForM10Activity;
import com.mohen.edu.main.action.ActionCollection;
import com.mohen.edu.main.action.ActionEntity;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewCompositionPage;
import com.mohen.edu.main.database.entity.NoteContentParser;
import com.mohen.edu.main.note.FontAttr;
import com.mohen.edu.main.note.NotePenSettingsView;
import com.mohen.edu.main.practice.ScrollViewListener;
import com.mohen.edu.main.response.JSONDataFlag;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.Logger;
import com.mohen.edu.main.util.MD5Utils;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.RichFile;
import com.mohen.edu.main.util.ToolsUtil;
import com.mohen.edu.main.util.UriUtils;
import com.mohen.edu.main.view.CloseFingerWirte;
import com.mohen.edu.main.view.MyViewGroup;
import com.mohen.ink.InkInputMode;
import com.mohen.ink.InkView;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CompositionFrameLayout extends FrameLayout implements ScrollViewListener, RadioGroup.OnCheckedChangeListener, View.OnClickListener {
    public static String FILE_ROOT = "";
    private int _COMPOSITION_HEIGHT;
    private int _COMPOSITION_WIDTH;
    private Activity activity;
    private CompositionLayout allComposition;
    private CompositionLayout allCompositionBackground;
    private CloseFingerWirte cfwComposition;
    private int compositionBackground;
    private List<CompositionBlock> compositionBlockList;
    private List<CompositionBlock> compositionCacheBlockList;
    private String compositionName;
    private ServiceConnection conn;
    private int defaultColor;
    private Dialog exitDialog;
    private FontAttr fontAttr;
    private ICallback.Stub iCallback;
    private IHttpService iHttpService;
    private boolean isDeleting;
    private String localId;
    private Object lockObject;
    private ActionCollection mCollection;
    private Context mContext;
    private NewCompositionPage mCurSubmitItem;
    private Handler mHandler;
    private LayoutInflater mInflater;
    private DbManager mManager;
    private SubmitRunnable mSubmitRunnable;
    private MyViewGroup mvgScrollView;
    private int noteType;
    private int pagePosition;
    private NotePenSettingsView penSettingsParent;
    private PopupWindow penSettingsWindow;
    private View rootView;
    private float strokeWidth;
    private String syncId;
    private String userId;
    private String userKey;

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public CompositionFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this._COMPOSITION_WIDTH = 0;
        this._COMPOSITION_HEIGHT = 0;
        this.pagePosition = 0;
        this.defaultColor = -16777216;
        this.strokeWidth = 2.0f;
        this.isDeleting = false;
        this.mHandler = new Handler() { // from class: com.mohen.edu.main.composition.CompositionFrameLayout.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what == 0) {
                    CompositionFrameLayout.this.addCompositionItem(false);
                    CompositionFrameLayout.this.reduceCompositionItem();
                }
            }
        };
        this.conn = new ServiceConnection() { // from class: com.mohen.edu.main.composition.CompositionFrameLayout.3
            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                CompositionFrameLayout.this.iHttpService = null;
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                if (iBinder != null) {
                    CompositionFrameLayout.this.mContext.unbindService(CompositionFrameLayout.this.conn);
                }
                CompositionFrameLayout.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
                try {
                    CompositionFrameLayout.this.iHttpService.registorCallback(CompositionFrameLayout.this.iCallback);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        };
        this.iCallback = new ICallback.Stub() { // from class: com.mohen.edu.main.composition.CompositionFrameLayout.4
            @Override // com.mohen.edu.main.aidl.ICallback
            public void onProgress(int i2, int i3) throws RemoteException {
            }

            @Override // com.mohen.edu.main.aidl.ICallback
            public void onStart(int i2) throws RemoteException {
                Logger.debug("login onstart");
            }

            @Override // com.mohen.edu.main.aidl.ICallback
            public void onError(int i2, String str) throws RemoteException {
                if (i2 == 34) {
                    CompositionFrameLayout.this.isDeleting = false;
                } else {
                    if (i2 != 65) {
                        return;
                    }
                    Log.d("johnson", "submit fail message is " + str);
                    ((BaseActivity) CompositionFrameLayout.this.mContext).parentToast("未能成功同步数据到云端，将在下一次打开时进行数据同步:" + str);
                    CompositionFrameLayout.this.leavePage();
                }
            }

            @Override // com.mohen.edu.main.aidl.ICallback
            public void onCompelete(int i2, String str) throws RemoteException {
                Log.d("johnson", "submit success result is " + str);
                if (i2 == 34) {
                    CompositionFrameLayout.this.isDeleting = false;
                    return;
                }
                if (i2 == 65) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        CompositionFrameLayout.this.mManager.updateOneCompositionPageStatus(jSONObject.getString("uuid"), jSONObject.getString("_id"), jSONObject.getString("updateDate"), CompositionFrameLayout.this.compositionName, 1, MoHenApplication.moHenSelf.getMyInfo().getUserId());
                        CompositionFrameLayout.this.mSubmitRunnable.needSubmitList.remove(CompositionFrameLayout.this.mCurSubmitItem);
                        Log.d("johnson", "after update composition and will notify the next");
                        if (CompositionFrameLayout.this.mSubmitRunnable.needSubmitList.size() == 0) {
                            Log.d("johnson", "submit achieve, will leave page");
                            CompositionFrameLayout.this.leavePage();
                            return;
                        } else {
                            Log.d("johnson", "submit go on");
                            synchronized (CompositionFrameLayout.this.lockObject) {
                                CompositionFrameLayout.this.lockObject.notifyAll();
                            }
                            return;
                        }
                    } catch (Exception unused) {
                        return;
                    }
                }
                switch (i2) {
                    case 68:
                        if (str.equals(LatexConstant.Num_0)) {
                            return;
                        }
                        str.equals("1");
                        return;
                    case 69:
                        if (str.equals(LatexConstant.Num_0)) {
                            return;
                        }
                        str.equals("1");
                        return;
                    case 70:
                        if (str.equals(LatexConstant.Num_0)) {
                            return;
                        }
                        str.equals("1");
                        return;
                    case 71:
                        if (str.equals(LatexConstant.Num_0)) {
                            return;
                        }
                        str.equals("1");
                        return;
                    default:
                        return;
                }
            }
        };
        init(context);
    }

    public CompositionFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this._COMPOSITION_WIDTH = 0;
        this._COMPOSITION_HEIGHT = 0;
        this.pagePosition = 0;
        this.defaultColor = -16777216;
        this.strokeWidth = 2.0f;
        this.isDeleting = false;
        this.mHandler = new Handler() { // from class: com.mohen.edu.main.composition.CompositionFrameLayout.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what == 0) {
                    CompositionFrameLayout.this.addCompositionItem(false);
                    CompositionFrameLayout.this.reduceCompositionItem();
                }
            }
        };
        this.conn = new ServiceConnection() { // from class: com.mohen.edu.main.composition.CompositionFrameLayout.3
            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                CompositionFrameLayout.this.iHttpService = null;
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                if (iBinder != null) {
                    CompositionFrameLayout.this.mContext.unbindService(CompositionFrameLayout.this.conn);
                }
                CompositionFrameLayout.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
                try {
                    CompositionFrameLayout.this.iHttpService.registorCallback(CompositionFrameLayout.this.iCallback);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        };
        this.iCallback = new ICallback.Stub() { // from class: com.mohen.edu.main.composition.CompositionFrameLayout.4
            @Override // com.mohen.edu.main.aidl.ICallback
            public void onProgress(int i2, int i3) throws RemoteException {
            }

            @Override // com.mohen.edu.main.aidl.ICallback
            public void onStart(int i2) throws RemoteException {
                Logger.debug("login onstart");
            }

            @Override // com.mohen.edu.main.aidl.ICallback
            public void onError(int i2, String str) throws RemoteException {
                if (i2 == 34) {
                    CompositionFrameLayout.this.isDeleting = false;
                } else {
                    if (i2 != 65) {
                        return;
                    }
                    Log.d("johnson", "submit fail message is " + str);
                    ((BaseActivity) CompositionFrameLayout.this.mContext).parentToast("未能成功同步数据到云端，将在下一次打开时进行数据同步:" + str);
                    CompositionFrameLayout.this.leavePage();
                }
            }

            @Override // com.mohen.edu.main.aidl.ICallback
            public void onCompelete(int i2, String str) throws RemoteException {
                Log.d("johnson", "submit success result is " + str);
                if (i2 == 34) {
                    CompositionFrameLayout.this.isDeleting = false;
                    return;
                }
                if (i2 == 65) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        CompositionFrameLayout.this.mManager.updateOneCompositionPageStatus(jSONObject.getString("uuid"), jSONObject.getString("_id"), jSONObject.getString("updateDate"), CompositionFrameLayout.this.compositionName, 1, MoHenApplication.moHenSelf.getMyInfo().getUserId());
                        CompositionFrameLayout.this.mSubmitRunnable.needSubmitList.remove(CompositionFrameLayout.this.mCurSubmitItem);
                        Log.d("johnson", "after update composition and will notify the next");
                        if (CompositionFrameLayout.this.mSubmitRunnable.needSubmitList.size() == 0) {
                            Log.d("johnson", "submit achieve, will leave page");
                            CompositionFrameLayout.this.leavePage();
                            return;
                        } else {
                            Log.d("johnson", "submit go on");
                            synchronized (CompositionFrameLayout.this.lockObject) {
                                CompositionFrameLayout.this.lockObject.notifyAll();
                            }
                            return;
                        }
                    } catch (Exception unused) {
                        return;
                    }
                }
                switch (i2) {
                    case 68:
                        if (str.equals(LatexConstant.Num_0)) {
                            return;
                        }
                        str.equals("1");
                        return;
                    case 69:
                        if (str.equals(LatexConstant.Num_0)) {
                            return;
                        }
                        str.equals("1");
                        return;
                    case 70:
                        if (str.equals(LatexConstant.Num_0)) {
                            return;
                        }
                        str.equals("1");
                        return;
                    case 71:
                        if (str.equals(LatexConstant.Num_0)) {
                            return;
                        }
                        str.equals("1");
                        return;
                    default:
                        return;
                }
            }
        };
        init(context);
    }

    public CompositionFrameLayout(Context context) {
        super(context);
        this._COMPOSITION_WIDTH = 0;
        this._COMPOSITION_HEIGHT = 0;
        this.pagePosition = 0;
        this.defaultColor = -16777216;
        this.strokeWidth = 2.0f;
        this.isDeleting = false;
        this.mHandler = new Handler() { // from class: com.mohen.edu.main.composition.CompositionFrameLayout.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what == 0) {
                    CompositionFrameLayout.this.addCompositionItem(false);
                    CompositionFrameLayout.this.reduceCompositionItem();
                }
            }
        };
        this.conn = new ServiceConnection() { // from class: com.mohen.edu.main.composition.CompositionFrameLayout.3
            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                CompositionFrameLayout.this.iHttpService = null;
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                if (iBinder != null) {
                    CompositionFrameLayout.this.mContext.unbindService(CompositionFrameLayout.this.conn);
                }
                CompositionFrameLayout.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
                try {
                    CompositionFrameLayout.this.iHttpService.registorCallback(CompositionFrameLayout.this.iCallback);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        };
        this.iCallback = new ICallback.Stub() { // from class: com.mohen.edu.main.composition.CompositionFrameLayout.4
            @Override // com.mohen.edu.main.aidl.ICallback
            public void onProgress(int i2, int i3) throws RemoteException {
            }

            @Override // com.mohen.edu.main.aidl.ICallback
            public void onStart(int i2) throws RemoteException {
                Logger.debug("login onstart");
            }

            @Override // com.mohen.edu.main.aidl.ICallback
            public void onError(int i2, String str) throws RemoteException {
                if (i2 == 34) {
                    CompositionFrameLayout.this.isDeleting = false;
                } else {
                    if (i2 != 65) {
                        return;
                    }
                    Log.d("johnson", "submit fail message is " + str);
                    ((BaseActivity) CompositionFrameLayout.this.mContext).parentToast("未能成功同步数据到云端，将在下一次打开时进行数据同步:" + str);
                    CompositionFrameLayout.this.leavePage();
                }
            }

            @Override // com.mohen.edu.main.aidl.ICallback
            public void onCompelete(int i2, String str) throws RemoteException {
                Log.d("johnson", "submit success result is " + str);
                if (i2 == 34) {
                    CompositionFrameLayout.this.isDeleting = false;
                    return;
                }
                if (i2 == 65) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        CompositionFrameLayout.this.mManager.updateOneCompositionPageStatus(jSONObject.getString("uuid"), jSONObject.getString("_id"), jSONObject.getString("updateDate"), CompositionFrameLayout.this.compositionName, 1, MoHenApplication.moHenSelf.getMyInfo().getUserId());
                        CompositionFrameLayout.this.mSubmitRunnable.needSubmitList.remove(CompositionFrameLayout.this.mCurSubmitItem);
                        Log.d("johnson", "after update composition and will notify the next");
                        if (CompositionFrameLayout.this.mSubmitRunnable.needSubmitList.size() == 0) {
                            Log.d("johnson", "submit achieve, will leave page");
                            CompositionFrameLayout.this.leavePage();
                            return;
                        } else {
                            Log.d("johnson", "submit go on");
                            synchronized (CompositionFrameLayout.this.lockObject) {
                                CompositionFrameLayout.this.lockObject.notifyAll();
                            }
                            return;
                        }
                    } catch (Exception unused) {
                        return;
                    }
                }
                switch (i2) {
                    case 68:
                        if (str.equals(LatexConstant.Num_0)) {
                            return;
                        }
                        str.equals("1");
                        return;
                    case 69:
                        if (str.equals(LatexConstant.Num_0)) {
                            return;
                        }
                        str.equals("1");
                        return;
                    case 70:
                        if (str.equals(LatexConstant.Num_0)) {
                            return;
                        }
                        str.equals("1");
                        return;
                    case 71:
                        if (str.equals(LatexConstant.Num_0)) {
                            return;
                        }
                        str.equals("1");
                        return;
                    default:
                        return;
                }
            }
        };
        init(context);
    }

    private void init(Context context) {
        this.mContext = context;
        this._COMPOSITION_HEIGHT = MoHenApplication.getWindowScreenSize()[1];
        this.mSubmitRunnable = new SubmitRunnable(new ArrayList());
        this.lockObject = new Object();
        this.mInflater = LayoutInflater.from(context);
        this.mManager = DbManager.getInstance(context);
        this.compositionBlockList = new ArrayList();
        this.compositionCacheBlockList = new ArrayList();
        View viewInflate = this.mInflater.inflate(R.layout.composition_framelayout, this);
        this.rootView = viewInflate;
        MyViewGroup myViewGroup = (MyViewGroup) viewInflate.findViewById(R.id.mvgScrollView);
        this.mvgScrollView = myViewGroup;
        myViewGroup.setEnable(true);
        this.mvgScrollView.setScrollChangeListener(this);
        this.cfwComposition = (CloseFingerWirte) this.rootView.findViewById(R.id.cfwComposition);
        this.allCompositionBackground = (CompositionLayout) this.rootView.findViewById(R.id.allCompositionBackground);
        this.allComposition = (CompositionLayout) this.rootView.findViewById(R.id.allComposition);
        this.allCompositionBackground.setOnePageHeight(this._COMPOSITION_HEIGHT);
        this.allComposition.setOnePageHeight(this._COMPOSITION_HEIGHT);
        initExitDialog();
        initSelectPenWindow();
        this.fontAttr = FontAttr.getDefaultFontAttr();
        choosePen();
        this.mCollection = ActionCollection.getInstance();
        if (DevicesModel.getDeviceStyle() == 47) {
            this.strokeWidth = 20.0f;
        } else if (DevicesModel.getDeviceStyle() == 32) {
            this.strokeWidth = 20.0f;
        }
    }

    public void setCompositionInfo(Activity activity, int i, String str, String str2, String str3, String str4, String str5) {
        this.activity = activity;
        this.noteType = i;
        this.localId = str;
        this.syncId = str2;
        this.compositionName = str3;
        this.userKey = str4;
        this.userId = str5;
        notifyNoteTypeChanged(i);
        loadPageResource();
    }

    private void notifyNoteTypeChanged(int i) {
        if (i == 16) {
            FILE_ROOT = Configure.COMPOSITION_METE;
            this.compositionBackground = R.drawable.composition_background;
        } else if (i == 18) {
            FILE_ROOT = Configure.DIARY_METE;
            this.compositionBackground = R.drawable.line_note_background;
        }
    }

    public void addCompositionItem(boolean z) {
        InkView surface;
        if (this.compositionBlockList.size() > 10) {
            ((BaseActivity) this.mContext).parentToast("已达到作文本最大页数限制，无法继续添加页面");
            return;
        }
        String randomUUID = NoteContentParser.getRandomUUID();
        CompositionBlock compositionBlock = new CompositionBlock();
        this.compositionBlockList.add(compositionBlock);
        compositionBlock.setUuid(randomUUID);
        if (this.compositionCacheBlockList.size() == 0) {
            surface = new InkView(this.mContext);
            surface.setUserId(this.userId);
            surface.setLayoutParams(new ViewGroup.LayoutParams(this._COMPOSITION_WIDTH, this._COMPOSITION_HEIGHT));
            surface.setStrokeColor(this.defaultColor);
            surface.setStrokeWidth(this.strokeWidth);
        } else {
            List<CompositionBlock> list = this.compositionCacheBlockList;
            surface = list.get(list.size() - 1).getSurface();
            surface.setStrokeColor(this.defaultColor);
            surface.setStrokeWidth(this.strokeWidth);
            List<CompositionBlock> list2 = this.compositionCacheBlockList;
            list2.remove(list2.size() - 1);
        }
        this.allComposition.addView(surface);
        compositionBlock.setSurface(surface);
        this.allComposition.setTotalHeight(this.compositionBlockList.size() * this._COMPOSITION_HEIGHT);
        ImageView imageView = new ImageView(this.mContext);
        imageView.setLayoutParams(new RelativeLayout.LayoutParams(this._COMPOSITION_WIDTH, this._COMPOSITION_HEIGHT));
        imageView.setImageResource(this.compositionBackground);
        this.allCompositionBackground.addView(imageView);
        compositionBlock.setmImageView(imageView);
        this.allCompositionBackground.setTotalHeight(this.compositionBlockList.size() * this._COMPOSITION_HEIGHT);
        compositionBlock.setmBackgroundSign(0);
        compositionBlock.setmLocusSign(0);
        if (!z) {
            if (this.compositionBlockList.size() == 1) {
                insertPageRecord(compositionBlock, null);
            } else {
                List<CompositionBlock> list3 = this.compositionBlockList;
                insertPageRecord(compositionBlock, list3.get(list3.size() - 2));
            }
        }
        updateScrollView();
    }

    public void addCompositionItemExist(String str, int i, int i2) {
        InkView surface;
        CompositionBlock compositionBlock = new CompositionBlock();
        this.compositionBlockList.add(compositionBlock);
        compositionBlock.setUuid(str);
        if (this.compositionCacheBlockList.size() == 0) {
            surface = new InkView(this.mContext);
            surface.setUserId(this.userId);
            surface.setLayoutParams(new ViewGroup.LayoutParams(this._COMPOSITION_WIDTH, this._COMPOSITION_HEIGHT));
            surface.setStrokeColor(this.defaultColor);
            surface.setStrokeWidth(this.strokeWidth);
        } else {
            List<CompositionBlock> list = this.compositionCacheBlockList;
            surface = list.get(list.size() - 1).getSurface();
            surface.setStrokeColor(this.defaultColor);
            surface.setStrokeWidth(this.strokeWidth);
            List<CompositionBlock> list2 = this.compositionCacheBlockList;
            list2.remove(list2.size() - 1);
        }
        this.allComposition.addView(surface);
        compositionBlock.setSurface(surface);
        this.allComposition.setTotalHeight(this.compositionBlockList.size() * this._COMPOSITION_HEIGHT);
        ImageView imageView = new ImageView(this.mContext);
        imageView.setLayoutParams(new RelativeLayout.LayoutParams(this._COMPOSITION_WIDTH, this._COMPOSITION_HEIGHT));
        imageView.setImageResource(this.compositionBackground);
        this.allCompositionBackground.addView(imageView);
        compositionBlock.setmImageView(imageView);
        this.allCompositionBackground.setTotalHeight(this.compositionBlockList.size() * this._COMPOSITION_HEIGHT);
        compositionBlock.setmBackgroundSign(i);
        compositionBlock.setmLocusSign(i2);
        this.allComposition.invalidate();
        this.allCompositionBackground.invalidate();
        Log.d("johnson", "surface init width is " + compositionBlock.getSurface().getWidth() + ",height is " + compositionBlock.getSurface().getHeight());
        updateScrollView();
    }

    private void insertPageRecord(CompositionBlock compositionBlock, CompositionBlock compositionBlock2) {
        NewCompositionPage newCompositionPage = new NewCompositionPage();
        newCompositionPage.setNoteId(this.localId);
        newCompositionPage.setUid(this.userId);
        newCompositionPage.setLocalCreateTime(DateUtil.getCurrentDetailTime());
        newCompositionPage.setSyncCreateTime("");
        if (compositionBlock2 == null) {
            newCompositionPage.setPreviousId("");
        } else {
            newCompositionPage.setPreviousId(compositionBlock2.getUuid());
        }
        newCompositionPage.setName(this.compositionName);
        newCompositionPage.setUuid(compositionBlock.getUuid());
        newCompositionPage.setId("");
        newCompositionPage.setMd5("");
        newCompositionPage.setSync(0);
        newCompositionPage.setBackground(compositionBlock.getmBackgroundSign());
        this.mManager.insertOneCompositionPage(newCompositionPage);
    }

    public void reduceCompositionItem() {
        if (this.isDeleting) {
            MoHenApplication.moHenSelf.showToast("正在删除作文，请稍候操作");
            return;
        }
        if (this.compositionBlockList.size() == 1) {
            Context context = this.mContext;
            ((BaseActivity) context).parentToast(context.getString(R.string.can_not_delete_last_composition_page));
            return;
        }
        if (this.pagePosition == this.compositionBlockList.size() - 1) {
            this.mvgScrollView.scrollTheBar(0);
            scrollPage(0.0d);
        }
        List<CompositionBlock> list = this.compositionBlockList;
        this.allComposition.removeView(list.get(list.size() - 1).getSurface());
        CompositionLayout compositionLayout = this.allCompositionBackground;
        List<CompositionBlock> list2 = this.compositionBlockList;
        compositionLayout.removeView(list2.get(list2.size() - 1).getmImageView());
        List<CompositionBlock> list3 = this.compositionBlockList;
        if (list3.get(list3.size() - 1).getmBackgroundSign() == 1) {
            StringBuilder sbAppend = new StringBuilder().append(FILE_ROOT);
            List<CompositionBlock> list4 = this.compositionBlockList;
            File file = new File(sbAppend.append(list4.get(list4.size() - 1).getUuid()).append(NoteContentParser._FORMAT_PART_BACKGROUND).toString());
            if (file.exists()) {
                file.delete();
            }
        }
        List<CompositionBlock> list5 = this.compositionCacheBlockList;
        List<CompositionBlock> list6 = this.compositionBlockList;
        list5.add(list6.get(list6.size() - 1));
        List<CompositionBlock> list7 = this.compositionBlockList;
        deletePageRecord(list7.get(list7.size() - 1));
        List<CompositionBlock> list8 = this.compositionBlockList;
        list8.remove(list8.size() - 1);
        this.allComposition.setTotalHeight(this.compositionBlockList.size() * this._COMPOSITION_HEIGHT);
        this.allComposition.invalidate();
        this.allCompositionBackground.setTotalHeight(this.compositionBlockList.size() * this._COMPOSITION_HEIGHT);
        this.allCompositionBackground.invalidate();
        updateScrollView();
    }

    private void deletePageRecord(CompositionBlock compositionBlock) {
        if (this.mManager.isCompositionPageSync(compositionBlock.getUuid(), MoHenApplication.moHenSelf.getMyInfo().getUserId())) {
            this.isDeleting = true;
            deleteSyncCompositionPage(this.mManager.getCompositionSyncPageId(compositionBlock.getUuid(), MoHenApplication.moHenSelf.getMyInfo().getUserId()));
        }
        this.mManager.deleteOneCompositionPage(compositionBlock, MoHenApplication.moHenSelf.getMyInfo().getUserId());
        if (compositionBlock.getmBackgroundSign() == 1) {
            File file = new File(FILE_ROOT + compositionBlock.getUuid() + NoteContentParser._FORMAT_PART_BACKGROUND);
            if (file.exists()) {
                file.delete();
            }
        }
        if (compositionBlock.getmLocusSign() == 1) {
            File file2 = new File(FILE_ROOT + compositionBlock.getUuid() + NoteContentParser._FORMAT_PART_LOCUS);
            if (file2.exists()) {
                file2.delete();
            }
        }
    }

    public void addBackground() {
        PermissionManager.checkPhotoPermission(this.activity, new PermissionManager.PermissionManagerCallback() { // from class: com.mohen.edu.main.composition.CompositionFrameLayout.2
            @Override // com.mohen.edu.main.util.PermissionManager.PermissionManagerCallback
            public void goOnDirect() {
                if (DevicesModel.getDeviceStyle() == 43 || DevicesModel.getDeviceStyle() == 48 || DevicesModel.getDeviceStyle() == 49) {
                    CompositionFrameLayout.this.callTakePictureM10Pro();
                } else {
                    CompositionFrameLayout.this.callTakePicture();
                }
            }
        });
    }

    public void rebackBackground() {
        if (this.pagePosition < this.compositionBlockList.size()) {
            File file = new File(FILE_ROOT + this.compositionBlockList.get(this.pagePosition).getUuid() + NoteContentParser._FORMAT_PART_BACKGROUND);
            if (file.exists()) {
                file.delete();
            }
            this.compositionBlockList.get(this.pagePosition).setmBackgroundSign(0);
            this.compositionBlockList.get(this.pagePosition).getmImageView().setImageResource(this.compositionBackground);
            if (this.mManager.isCompositionPageSync(this.compositionBlockList.get(this.pagePosition).getUuid(), MoHenApplication.moHenSelf.getMyInfo().getUserId())) {
                this.mManager.updateOneCompositionPageSyncStatus(this.compositionBlockList.get(this.pagePosition).getUuid(), 0, MoHenApplication.moHenSelf.getMyInfo().getUserId());
            }
            this.mManager.updateOneCompositionPageBackgroundSign(0, this.compositionBlockList.get(this.pagePosition).getUuid(), MoHenApplication.moHenSelf.getMyInfo().getUserId());
        }
    }

    public void choosePen() {
        if (MoHenApplication.moHenSelf.getFunctionSupportCapClean()) {
            this.cfwComposition.setWiserSolid(false);
        }
        InkView.setMode(InkInputMode.INKING);
    }

    public void chooseWiser() {
        if (MoHenApplication.moHenSelf.getFunctionSupportCapClean()) {
            this.cfwComposition.setWiserSolid(true);
        }
        InkView.setMode(InkInputMode.ERASING);
    }

    public void adjustPen(View view) {
        this.penSettingsParent.initFontView(this.fontAttr);
        this.penSettingsWindow.showAtLocation(view, 53, 5, 72);
    }

    public void exit() {
        Log.d("johnson", "exit method");
        ActionEntity actionEntity = new ActionEntity();
        actionEntity.setName("作文本");
        actionEntity.setV1(1);
        actionEntity.setV2(NoteContentParser.getNoteProcessTime(System.currentTimeMillis()));
        actionEntity.setType(305);
        actionEntity.setSid(this.mCollection.getCurCourseId());
        actionEntity.setKid(this.mCollection.getCurKnowledgeId());
        actionEntity.setCfg("");
        this.mCollection.addAction(actionEntity);
        save();
        leavePage();
    }

    public void share() {
        Context context = this.mContext;
        ((BaseActivity) context).parentToast(context.getString(R.string.function_not_open));
    }

    public void sayGoodShareMessage() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("Msg"));
        serviceIntent.putExtra("mode", Configure.transferUrl("SetMsg"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userKey));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("id", Configure.transferUrl(this.syncId));
        serviceIntent.putExtra("type", LatexConstant.Num_0);
        serviceIntent.putExtra("set", "1");
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 68);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }

    public void cancelSayGoodShareMessage() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("Msg"));
        serviceIntent.putExtra("mode", Configure.transferUrl("SetMsg"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userKey));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("id", Configure.transferUrl(this.syncId));
        serviceIntent.putExtra("type", LatexConstant.Num_0);
        serviceIntent.putExtra("set", LatexConstant.Num_0);
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 69);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }

    public void saveShareMessage() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("Msg"));
        serviceIntent.putExtra("mode", Configure.transferUrl("SetMsg"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userKey));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("id", Configure.transferUrl(this.syncId));
        serviceIntent.putExtra("type", "1");
        serviceIntent.putExtra("set", "1");
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 70);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }

    public void cancelSaveShareMessage() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("Msg"));
        serviceIntent.putExtra("mode", Configure.transferUrl("SetMsg"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userKey));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("id", Configure.transferUrl(this.syncId));
        serviceIntent.putExtra("type", LatexConstant.Num_0);
        serviceIntent.putExtra("set", LatexConstant.Num_0);
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 71);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }

    private void save() {
        Log.d("johnson", "save method");
        for (int i = 0; i < this.compositionBlockList.size(); i++) {
            String str = FILE_ROOT + this.compositionBlockList.get(i).getUuid() + NoteContentParser._FORMAT_PART_LOCUS;
            Log.d("johnson", "composition name is " + str);
            FileUtil.saveByteToFile(this.compositionBlockList.get(i).getSurface().getStrokeData(), str);
            Log.d("johnson", "save method will save locus");
            this.compositionBlockList.get(i).setmLocusSign(1);
            this.mManager.updateOneCompositionPageSyncStatus(this.compositionBlockList.get(i).getUuid(), 0, MoHenApplication.moHenSelf.getMyInfo().getUserId());
            this.mManager.updateOneCompositionPageLocusMD5(this.compositionBlockList.get(i).getUuid(), new MD5Utils().getFileMD5(str), MoHenApplication.moHenSelf.getMyInfo().getUserId());
        }
    }

    private void syncCompositionPage() {
        Log.d("johnson", "syncCompositionPage method");
        if (!ToolsUtil.networkIsAvaliable(this.mContext)) {
            ((BaseActivity) this.mContext).parentToast("无网络，将在下一次打开时进行数据同步");
            leavePage();
            return;
        }
        if (this.syncId.equals("")) {
            String compositionDataId = this.mManager.getCompositionDataId(this.localId, MoHenApplication.moHenSelf.getMyInfo().getUserId());
            this.syncId = compositionDataId;
            if (compositionDataId.equals("")) {
                ((BaseActivity) this.mContext).parentToast("未能成功同步数据到云端，将在下一次打开时进行数据同步");
                leavePage();
                return;
            }
            return;
        }
        new Thread(this.mSubmitRunnable).start();
        List<NewCompositionPage> noSyncCompositionPage = this.mManager.getNoSyncCompositionPage(this.localId, MoHenApplication.moHenSelf.getMyInfo().getUserId());
        for (int i = 0; i < noSyncCompositionPage.size(); i++) {
            this.mSubmitRunnable.addSubmitItem(noSyncCompositionPage.get(i));
        }
        if (this.mSubmitRunnable.needSubmitList.size() != 0) {
            this.exitDialog.show();
            synchronized (this.lockObject) {
                this.lockObject.notifyAll();
            }
            return;
        }
        leavePage();
    }

    private void updateScrollView() {
        int i = MoHenApplication.getWindowScreenSize()[1];
        this.mvgScrollView.setScrollBarHeight((int) (Math.pow(i, 2.0d) / ((double) (this.compositionBlockList.size() * i))));
    }

    @Override // com.mohen.edu.main.practice.ScrollViewListener
    public void onScrollChanged(double d) {
        double size = 1.0d / ((double) (this.compositionBlockList.size() - 1));
        if (d < 0.0d || d >= size / 2.0d) {
            double d2 = size / 2.0d;
            if (d >= 1.0d - d2) {
                this.pagePosition = this.compositionBlockList.size() - 1;
            } else {
                this.pagePosition = ((int) ((d - d2) / size)) + 1;
            }
        } else {
            this.pagePosition = 0;
        }
        scrollPage(d);
    }

    @Override // com.mohen.edu.main.practice.ScrollViewListener
    public void onScrollEnd() {
        if ((DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) && this.allComposition != null) {
            for (int i = 0; i < this.compositionBlockList.size(); i++) {
            }
        }
    }

    private void scrollPage(double d) {
        int size = this.compositionBlockList.size();
        int i = this._COMPOSITION_HEIGHT;
        int i2 = (int) (((double) ((size * i) - i)) * d);
        this.allComposition.scrollTo(0, i2);
        this.allCompositionBackground.scrollTo(0, i2);
        updateWriteAreaLayout(this.compositionBlockList, i2);
    }

    private void updateWriteAreaLayout(List<CompositionBlock> list, int i) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) {
                this.allComposition.updateReviseLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callTakePicture() {
        Intent intent = new Intent();
        intent.setAction("android.media.action.IMAGE_CAPTURE");
        intent.addCategory("android.intent.category.DEFAULT");
        File file = new File(ContentParser.getCompositionTempPhotoPath(FILE_ROOT, this.localId));
        if (!file.exists()) {
            file.delete();
        }
        intent.putExtra("output", UriUtils.getUri(this.mContext, intent, file));
        intent.putExtra("return-data", false);
        ((CompositionViewActivity) this.mContext).startActivityForResult(intent, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callTakePictureM10Pro() {
        String compositionTempPhotoPath = ContentParser.getCompositionTempPhotoPath(FILE_ROOT, this.localId);
        Intent intent = new Intent(this.mContext, (Class<?>) SinglePhotoForM10Activity.class);
        intent.putExtra(JSONDataFlag.JSON_FLAG_FILENAME, compositionTempPhotoPath);
        intent.putExtra("requestCode", 0);
        ((CompositionViewActivity) this.mContext).startActivityForResult(intent, 0);
    }

    public void setCapturePhoto(String str, String str2, String str3) {
        String str4 = str + this.compositionBlockList.get(this.pagePosition).getUuid() + NoteContentParser._FORMAT_PART_BACKGROUND;
        FileUtil.reNameFile(this.mContext, str + str2 + str3, str4);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.compositionBlockList.get(this.pagePosition).getmImageView().setImageBitmap(BitmapUtil.convertToBitmap(str4));
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.compositionBlockList.get(this.pagePosition).getmImageView().setImageBitmap(BitmapUtil.convert2Gray(BitmapUtil.convertToBitmap(str4)));
        }
        this.compositionBlockList.get(this.pagePosition).setmBackgroundSign(1);
        this.mManager.updateOneCompositionPageBackgroundSign(1, this.compositionBlockList.get(this.pagePosition).getUuid(), MoHenApplication.moHenSelf.getMyInfo().getUserId());
    }

    class SubmitRunnable implements Runnable {
        private List<NewCompositionPage> needSubmitList;

        public SubmitRunnable(List<NewCompositionPage> list) {
            this.needSubmitList = list;
        }

        public synchronized void addSubmitItem(NewCompositionPage newCompositionPage) {
            if (!this.needSubmitList.contains(newCompositionPage)) {
                this.needSubmitList.add(newCompositionPage);
            }
        }

        public synchronized void removeSubmitItem(NewCompositionPage newCompositionPage) {
            for (int i = 0; i < this.needSubmitList.size(); i++) {
                if (newCompositionPage.getUuid().equals(this.needSubmitList.get(i).getUuid())) {
                    this.needSubmitList.remove(newCompositionPage);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    if (this.needSubmitList.size() == 0) {
                        synchronized (CompositionFrameLayout.this.lockObject) {
                            CompositionFrameLayout.this.lockObject.wait();
                        }
                    } else {
                        CompositionFrameLayout.this.mCurSubmitItem = this.needSubmitList.get(0);
                        Log.d("johnson", "will execute submit page " + CompositionFrameLayout.this.mCurSubmitItem.getUuid());
                        CompositionFrameLayout compositionFrameLayout = CompositionFrameLayout.this;
                        compositionFrameLayout.submitOneCompositionPage(compositionFrameLayout.mCurSubmitItem);
                        synchronized (CompositionFrameLayout.this.lockObject) {
                            CompositionFrameLayout.this.lockObject.wait();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void submitOneCompositionPage(NewCompositionPage newCompositionPage) {
        Log.d("johnson", "submit composition page~" + newCompositionPage.getUuid());
        String compositionDataId = this.mManager.getCompositionDataId(newCompositionPage.getNoteId(), MoHenApplication.moHenSelf.getMyInfo().getUserId());
        Log.d("johnson", "compositionDataId is " + compositionDataId);
        if (compositionDataId.equals("")) {
            leavePage();
            return;
        }
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("MySpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("uploadNote"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userKey));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("pid", compositionDataId);
        serviceIntent.putExtra("id", newCompositionPage.getId());
        RichFile richFile = new RichFile();
        String str = FILE_ROOT + newCompositionPage.getUuid() + NoteContentParser._FORMAT_PART_LOCUS;
        String str2 = FILE_ROOT + newCompositionPage.getUuid() + NoteContentParser._FORMAT_PART_BACKGROUND;
        String str3 = FILE_ROOT + newCompositionPage.getUuid() + NoteContentParser._FORMAT_PART_ALL;
        if (newCompositionPage.getBackground() == 1) {
            richFile.addFile(2, str2, str2);
            richFile.addFile(1, str, str);
            richFile.outPut(str3);
            String fileMD5 = new MD5Utils().getFileMD5(str3);
            this.mManager.updateOneCompositionPageMD5(fileMD5, newCompositionPage.getUuid(), MoHenApplication.moHenSelf.getMyInfo().getUserId());
            serviceIntent.putExtra("MD5", fileMD5);
            serviceIntent.putExtra("file", str3);
        } else if (newCompositionPage.getBackground() == 0) {
            richFile.addFile(1, str, str);
            richFile.outPut(str3);
            String fileMD6 = new MD5Utils().getFileMD5(str3);
            this.mManager.updateOneCompositionPageMD5(fileMD6, newCompositionPage.getUuid(), MoHenApplication.moHenSelf.getMyInfo().getUserId());
            serviceIntent.putExtra("MD5", fileMD6);
            serviceIntent.putExtra("file", str3);
        }
        serviceIntent.putExtra("uuid", newCompositionPage.getUuid());
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 65);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }

    private void deleteSyncCompositionPage(String str) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("MySpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("deleteNode"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userKey));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("ids", Configure.transferUrl(str));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 34);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }

    private void initExitDialog() {
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.note_exit_dialog_layout, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.ivMoSign);
        ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.pbProgress);
        ProgressBar progressBar2 = (ProgressBar) viewInflate.findViewById(R.id.pbProgressEyes);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            ((LinearLayout) viewInflate.findViewById(R.id.llNoteExitDialogAll)).setBackgroundResource(R.drawable.note_exit_dialog_background);
            imageView.setBackgroundResource(R.drawable.mo_run);
            progressBar.setVisibility(0);
            progressBar2.setVisibility(8);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            ((LinearLayout) viewInflate.findViewById(R.id.llNoteExitDialogAll)).setBackgroundResource(R.drawable.note_exit_dialog_background_eyes);
            imageView.setBackgroundResource(R.drawable.mo_run_eyes);
            progressBar.setVisibility(8);
            progressBar2.setVisibility(0);
        }
        Dialog dialog = new Dialog(this.mContext, R.style.CustomDialog);
        this.exitDialog = dialog;
        dialog.setContentView(viewInflate, new FrameLayout.LayoutParams(-2, -2));
        this.exitDialog.setCanceledOnTouchOutside(false);
        ((AnimationDrawable) imageView.getBackground()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void leavePage() {
        Log.d("johnson", "leave page");
        if (this.exitDialog.isShowing()) {
            this.exitDialog.dismiss();
        }
        ((BaseActivity) this.mContext).finish();
    }

    public void loadPageResource() {
        Log.d("johnson", "loadPageResource~");
        List<NewCompositionPage> compositionPageData = this.mManager.getCompositionPageData(this.localId, this.userId);
        if (compositionPageData.size() == 0) {
            addCompositionItem(false);
            this.mHandler.sendEmptyMessageDelayed(0, 1000L);
        } else {
            for (int i = 0; i < compositionPageData.size(); i++) {
                int background = compositionPageData.get(i).getBackground();
                int i2 = !compositionPageData.get(i).getMd5().equals("") ? 1 : 0;
                addCompositionItemExist(compositionPageData.get(i).getUuid(), background, i2);
                if (background == 1) {
                    String str = FILE_ROOT + this.compositionBlockList.get(i).getUuid() + NoteContentParser._FORMAT_PART_BACKGROUND;
                    if (new File(str).exists()) {
                        this.compositionBlockList.get(i).getmImageView().setImageBitmap(BitmapUtil.convertToBitmap(str));
                    }
                }
                if (i2 == 1) {
                    try {
                        InkView surface = this.compositionBlockList.get(i).getSurface();
                        File file = new File(FILE_ROOT + this.compositionBlockList.get(i).getUuid() + NoteContentParser._FORMAT_PART_LOCUS);
                        Log.d("johnson", "locus file is " + file.getPath());
                        if (file.exists()) {
                            surface.load(file.getPath());
                            surface.setStrokeColor(this.defaultColor);
                            surface.setStrokeWidth(this.strokeWidth);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            this.mHandler.sendEmptyMessageDelayed(0, 1000L);
        }
        this.compositionBlockList.get(0).getSurface().setStrokeColor(this.defaultColor);
        this.compositionBlockList.get(0).getSurface().setStrokeWidth(this.strokeWidth);
    }

    public void initSelectPenWindow() {
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.note_pen_adjust_view_layout, (ViewGroup) null);
        this.penSettingsWindow = new PopupWindow(viewInflate, (int) getResources().getDimension(R.dimen.note_pen_settings_width), (int) getResources().getDimension(R.dimen.note_pen_settings_height));
        this.penSettingsParent = (NotePenSettingsView) viewInflate.findViewById(R.id.fsv_root);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.btn_gpen);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.btn_ypen);
        SeekBar seekBar = (SeekBar) viewInflate.findViewById(R.id.sb_font_thickness);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.penSettingsParent.setBackgroundResource(R.drawable.note_pen_adjust_background);
            imageView.setBackgroundResource(R.drawable.pen_common);
            imageView2.setBackgroundResource(R.drawable.pen_marker);
            seekBar.setThumb(getResources().getDrawable(R.drawable.seek_bar_sign));
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.penSettingsParent.setBackgroundResource(R.drawable.note_pen_adjust_background_eyes);
            imageView.setBackgroundResource(R.drawable.pen_common_eyes);
            imageView2.setBackgroundResource(R.drawable.pen_marker_eyes);
            seekBar.setThumb(getResources().getDrawable(R.drawable.seek_bar_sign_eyes));
        }
        this.penSettingsWindow.setTouchable(true);
        this.penSettingsWindow.setOutsideTouchable(true);
        this.penSettingsWindow.setBackgroundDrawable(new BitmapDrawable(getResources(), (Bitmap) null));
        this.penSettingsWindow.setAnimationStyle(R.style.note_pen_select_animation);
        this.penSettingsWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.mohen.edu.main.composition.CompositionFrameLayout.5
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                CompositionFrameLayout compositionFrameLayout = CompositionFrameLayout.this;
                compositionFrameLayout.fontAttr = compositionFrameLayout.penSettingsParent.getFontAttr();
                for (int i = 0; i < CompositionFrameLayout.this.compositionBlockList.size(); i++) {
                    ((CompositionBlock) CompositionFrameLayout.this.compositionBlockList.get(i)).getSurface().setStrokeColor(CompositionFrameLayout.this.fontAttr.getColor());
                    ((CompositionBlock) CompositionFrameLayout.this.compositionBlockList.get(i)).getSurface().setStrokeWidth(CompositionFrameLayout.this.fontAttr.getThickness());
                    if (DevicesModel.getDeviceStyle() == 47) {
                        ((CompositionBlock) CompositionFrameLayout.this.compositionBlockList.get(i)).getSurface().setStrokeWidth(CompositionFrameLayout.this.fontAttr.getThickness() + 20);
                    }
                }
                CompositionFrameLayout compositionFrameLayout2 = CompositionFrameLayout.this;
                compositionFrameLayout2.defaultColor = compositionFrameLayout2.fontAttr.getColor();
                CompositionFrameLayout compositionFrameLayout3 = CompositionFrameLayout.this;
                compositionFrameLayout3.strokeWidth = compositionFrameLayout3.fontAttr.getThickness();
            }
        });
    }
}
