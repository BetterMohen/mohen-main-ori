package com.mohen.edu.main.command;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ServerFileProcessor;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewNotePage;
import com.mohen.edu.main.note.update.NotePageParser;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.PermissionManager;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ClassNoteCommand extends StateCommand implements ServerFileProcessor.ServerFileListener {
    private int curDate;
    private IHttpService iHttpService;
    private Context mContext;
    private DbManager mManager;
    private String noteId;
    private int practiceOrNote;
    private UserInfo userInfo;
    private int commandInt = -9;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.command.ClassNoteCommand.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 8) {
                MoHenApplication.moHenSelf.showToast(ClassNoteCommand.this.mContext.getString(R.string.load_fail_note_bitmap));
            }
        }
    };
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.command.ClassNoteCommand.2
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                ClassNoteCommand.this.mContext.getApplicationContext().unbindService(ClassNoteCommand.this.conn);
            }
            ClassNoteCommand.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                ClassNoteCommand.this.iHttpService.registorCallback(ClassNoteCommand.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            ClassNoteCommand.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new ICallback.Stub() { // from class: com.mohen.edu.main.command.ClassNoteCommand.3
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            ((BaseActivity) ClassNoteCommand.this.mContext).parentToast(ClassNoteCommand.this.mContext.getString(R.string.practice_get_data_fail) + LatexConstant.Colon + str);
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            Log.d("johnson", "onCompelete:" + str);
            if (i == 21) {
                List<NewNotePage> list = NotePageParser.parserLesson(str, ClassNoteCommand.this.userInfo.getUserId());
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (ClassNoteCommand.this.noteId.equalsIgnoreCase(list.get(i2).getId())) {
                        ClassNoteCommand.this.mManager.updateNewNotePage(NotePageParser.parserSingleLesson(list.get(i2).getContent(), ClassNoteCommand.this.userInfo.getUserId()));
                        ClassNoteCommand classNoteCommand = ClassNoteCommand.this;
                        ServerFileProcessor.loadNotePic(classNoteCommand, classNoteCommand.userInfo, list.get(i2).getId(), list.get(i2).getContent(), -1, 0);
                    }
                }
            }
        }
    };

    enum SERVER_TYPE {
        Teach,
        Service
    }

    @Override // com.mohen.edu.main.command.MoHenCommand
    protected int getCommandInd() {
        return this.commandInt;
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean open(Context context) {
        this.mContext = context;
        UserInfo myInfo = ((BaseActivity) context).getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
        } else {
            this.mContext.sendBroadcast(new Intent(Configure.BroadcastKey.BROADCAST_RECEIVE_CLASS_NOTE));
            this.curDate = DateUtil.transferDateOfYear(Configure.getCurDate());
            this.mManager = DbManager.getInstance(this.mContext);
            Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
            serviceIntent.putExtra("cmd", Configure.transferUrl("ClassSpace"));
            serviceIntent.putExtra("mode", Configure.transferUrl("getMyDoc"));
            serviceIntent.putExtra("key", Configure.transferUrl(this.userInfo.getUserKey()));
            serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
            serviceIntent.putExtra("type", Configure.transferUrl(LatexConstant.Num_8));
            serviceIntent.putExtra("top", LatexConstant.Num_0);
            serviceIntent.putExtra("date", Configure.transferUrl(this.curDate + ""));
            serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 21);
            this.mContext.getApplicationContext().bindService(serviceIntent, this.conn, 1);
        }
        return true;
    }

    public void setNoteId(String str, int i) {
        this.noteId = str;
        this.practiceOrNote = i;
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean close(Context context) {
        return super.close(context);
    }

    @Override // com.mohen.edu.main.core.ServerFileProcessor.ServerFileListener
    public void loadSuccess(int i, int i2, String str, Object obj, int i3) {
        boolean z = obj instanceof String;
    }

    @Override // com.mohen.edu.main.core.ServerFileProcessor.ServerFileListener
    public void loadFail(int i, int i2, String str, Object obj, int i3) {
        if (i == 8) {
            this.mHandler.sendEmptyMessage(8);
        }
    }
}
