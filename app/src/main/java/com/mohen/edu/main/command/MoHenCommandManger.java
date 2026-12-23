package com.mohen.edu.main.command;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.util.Log;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.server.TCPReceiver;
import com.mohen.edu.main.util.BroadcastUtil;
import com.mohen.edu.main.util.ByteUtil;
import com.mohen.edu.main.util.IntentUtil;
import com.mohen.edu.main.util.LogUtils;
import com.mohen.edu.main.util.Logger;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.StringUtil;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class MoHenCommandManger {
    public static String CLOSE_PRACTICE = "close practice activity";
    public static final String SAME_SCREEN_CLASS_NAME = "com.mohen.edu.main.sync.write.NewWriteActivity";
    public static final String SAME_SCREEN_PACKAGE_NAME = "com.mohen.edu.main";
    private static MoHenCommandManger instance;
    private List<MoHenCommand> commands;
    private Context mContext;
    private long openPracticeTime = 0;
    private TCPReceiver.ReceiveListener listener = new TCPReceiver.ReceiveListener() { // from class: com.mohen.edu.main.command.MoHenCommandManger.1
        byte[] commands = {1, 8, 109, -76, -16, 50, 51, 123, 18, 30, 29, 7, 9, 23, 104, 101, 26, 28, 120, 126, 125, -6, -9, -8, -57, 112, 108, ByteCompanionObject.MAX_VALUE, 113, -10, 114, 115, 100, 119};

        @Override // com.mohen.edu.main.server.TCPReceiver.ReceiveListener
        public void onReceive(byte[] bArr) {
            MoHenCommandManger.getCommandManager(MoHenCommandManger.this.mContext).decodeCommand(bArr);
        }

        @Override // com.mohen.edu.main.server.TCPReceiver.ReceiveListener
        public byte[] getCommands() {
            return this.commands;
        }
    };

    private MoHenCommandManger(Context context) {
        this.commands = null;
        this.mContext = context;
        ArrayList arrayList = new ArrayList();
        this.commands = arrayList;
        arrayList.add(new LockCommand());
        this.commands.add(new BlackScreenCommand());
        this.commands.add(new RemoteDesktopCommand());
        this.commands.add(new ShotSelfScreenCommand());
        this.commands.add(new QianDaCommand());
        this.commands.add(new OpenNewNote());
        this.commands.add(new OpenPracticeCorrect());
        this.commands.add(new ClassNoteCommand());
        this.commands.add(new ForceAnwserCommand());
        this.commands.add(new ApplyProgramCommand());
        this.commands.add(new VoteCommand());
        this.commands.add(new DebugFromTeacherCommand());
        this.commands.add(new SubmitSysInfoCommand());
        this.commands.add(new TeacherSendCommand());
        this.commands.add(new TeacherForbidCommand());
        this.commands.add(new TeacherNotifyCommand());
        if (DevicesModel.getDeviceStyle() == 41) {
            this.commands.add(new JumpCommand());
        }
        MoHenApplication.registerTCPReciver(this.listener);
    }

    public static MoHenCommandManger getCommandManager(Context context) {
        if (instance == null) {
            instance = new MoHenCommandManger(context);
        }
        return instance;
    }

    public List<MoHenCommand> getCommands() {
        return this.commands;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void decodeCommand(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        detectedCommand(new CommandDecode(bArr));
    }

    private void detectedCommand(CommandDecode commandDecode) {
        byte b = commandDecode.flag;
        Log.d("johnson", "receive command " + ((int) b));
        int i = 0;
        for (int i2 = 0; i2 < this.commands.size(); i2++) {
            final MoHenCommand moHenCommand = this.commands.get(i2);
            int commandInd = moHenCommand.getCommandInd();
            Log.d("johnson", "command int is " + commandInd);
            switch (b) {
                case Configure.COMMAND.OPTION_DEBUG_FROM_TEACHER /* -76 */:
                    if (moHenCommand instanceof DebugFromTeacherCommand) {
                        ((DebugFromTeacherCommand) moHenCommand).open(this.mContext, new String(commandDecode.data));
                        continue;
                    }
                    break;
                case Configure.COMMAND.OPTION_OPEN_RRACTICE_CORRECT /* -57 */:
                    if (moHenCommand instanceof OpenPracticeCorrect) {
                        String str = new String(commandDecode.data, 4, ByteUtil.bytesToInt(commandDecode.data, 0));
                        LogUtils.saveLog("receive command to open practice, id is " + str);
                        ((OpenPracticeCorrect) moHenCommand).setWorkId(str, 1);
                        moHenCommand.open(this.mContext);
                    } else {
                        continue;
                    }
                    break;
                case -16:
                    if (moHenCommand instanceof SubmitSysInfoCommand) {
                        ((SubmitSysInfoCommand) moHenCommand).open(this.mContext);
                    } else {
                        continue;
                    }
                    break;
                case -10:
                    if (i == 0) {
                        parserScoreNotify(new String(commandDecode.data));
                        break;
                    }
                    break;
                case -9:
                    if (moHenCommand instanceof ClassNoteCommand) {
                        ((ClassNoteCommand) moHenCommand).setNoteId(new String(commandDecode.data, 4, ByteUtil.bytesToInt(commandDecode.data, 0)), 0);
                        moHenCommand.open(this.mContext);
                    } else {
                        continue;
                    }
                    break;
                case -8:
                    if (!(moHenCommand instanceof OpenNewNote)) {
                        continue;
                    } else {
                        if (System.currentTimeMillis() - this.openPracticeTime < 1000) {
                            return;
                        }
                        this.openPracticeTime = System.currentTimeMillis();
                        String str2 = new String(commandDecode.data, 4, ByteUtil.bytesToInt(commandDecode.data, 0));
                        LogUtils.saveLog("receive command to open practice, id is " + str2);
                        ((OpenNewNote) moHenCommand).setWorkId(str2, 1);
                        moHenCommand.open(this.mContext);
                    }
                    break;
                case -6:
                    Logger.debug("run shutdown command");
                    if (DevicesModel.isOldSystemBoard()) {
                        this.mContext.sendBroadcast(new Intent("kendroid.action.SHUTDOWN"));
                        continue;
                    } else if (DevicesModel.isOurControlSystem()) {
                        Intent intent = new Intent();
                        intent.setComponent(new ComponentName(Configure.COMPONENT_NAME, Configure.COMPONENT_RECEIVER));
                        intent.setAction("com.mohen.edu.setting.broadcast.SHUTDOWN");
                        this.mContext.sendBroadcast(intent);
                    } else if (DevicesModel.isLingChuangControlSystem() && MoHenApplication.moHenSelf.isControlLing()) {
                        BroadcastUtil.sendBroadcast(this.mContext, Configure.BroadcastKey.LING_CHUANG_ACTION_SHUT_DOWN);
                    }
                    break;
                case 1:
                    if (moHenCommand instanceof StateCommand) {
                        int iBytesToInt = ByteUtil.bytesToInt(commandDecode.data, 0);
                        if (commandInd == 1) {
                            if ((commandInd & iBytesToInt) > 0) {
                                if (IntentUtil.isActivityTop(this.mContext, "ScreenOnlyShowPortraitActivity") || IntentUtil.isActivityTop(this.mContext, "ScreenOnlyShowLandScapeActivity")) {
                                    MoHenApplication.moHenSelf.closeCaptureActivity();
                                    new Handler().postDelayed(new Runnable() { // from class: com.mohen.edu.main.command.MoHenCommandManger.2
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            ((LockCommand) moHenCommand).open(MoHenCommandManger.this.mContext);
                                        }
                                    }, 500L);
                                } else {
                                    ((LockCommand) moHenCommand).open(this.mContext);
                                }
                            } else if (IntentUtil.isActivityTop(this.mContext, "ScreenOnlyShowPortraitActivity") || IntentUtil.isActivityTop(this.mContext, "ScreenOnlyShowLandScapeActivity")) {
                                MoHenApplication.moHenSelf.closeCaptureActivity();
                                new Handler().postDelayed(new Runnable() { // from class: com.mohen.edu.main.command.MoHenCommandManger.3
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        ((LockCommand) moHenCommand).close(MoHenCommandManger.this.mContext);
                                    }
                                }, 500L);
                            } else {
                                ((LockCommand) moHenCommand).close(this.mContext);
                            }
                        } else if (commandInd == 2) {
                            if ((commandInd & iBytesToInt) > 0) {
                                ((RemoteDesktopCommand) moHenCommand).open(this.mContext);
                            } else {
                                ((RemoteDesktopCommand) moHenCommand).close(this.mContext);
                            }
                        } else if (moHenCommand instanceof BlackScreenCommand) {
                            if ((commandInd & iBytesToInt) > 0) {
                                if (MoHenApplication.moHenSelf.isBroadcastTop()) {
                                    MoHenApplication.moHenSelf.closeNewBroadcast();
                                    new Handler().postDelayed(new Runnable() { // from class: com.mohen.edu.main.command.MoHenCommandManger.4
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            ((BlackScreenCommand) moHenCommand).open(MoHenCommandManger.this.mContext);
                                        }
                                    }, 500L);
                                } else if (IntentUtil.isActivityTop(this.mContext, "ScreenOnlyShowPortraitActivity") || IntentUtil.isActivityTop(this.mContext, "ScreenOnlyShowLandScapeActivity")) {
                                    MoHenApplication.moHenSelf.closeCaptureActivity();
                                    new Handler().postDelayed(new Runnable() { // from class: com.mohen.edu.main.command.MoHenCommandManger.5
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            ((BlackScreenCommand) moHenCommand).open(MoHenCommandManger.this.mContext);
                                        }
                                    }, 500L);
                                } else {
                                    ((BlackScreenCommand) moHenCommand).open(this.mContext);
                                }
                            } else {
                                ((BlackScreenCommand) moHenCommand).close(this.mContext);
                            }
                        } else if ((moHenCommand instanceof JumpCommand) && DevicesModel.getDeviceStyle() == 41) {
                            Log.d("johnson", "receive jumpCommand");
                            if ((commandInd & iBytesToInt) > 0) {
                                ((JumpCommand) moHenCommand).open(this.mContext);
                            } else {
                                ((JumpCommand) moHenCommand).close(this.mContext);
                            }
                        }
                    } else {
                        continue;
                    }
                    break;
                case 9:
                    this.mContext.sendBroadcast(new Intent(CLOSE_PRACTICE));
                    continue;
                    break;
                case 18:
                    if (moHenCommand instanceof ShotSelfScreenCommand) {
                        ((ShotSelfScreenCommand) moHenCommand).setNumber(commandDecode.data);
                        moHenCommand.open(this.mContext);
                    } else {
                        continue;
                    }
                    break;
                case 26:
                    if (moHenCommand instanceof QianDaCommand) {
                        if (MoHenApplication.moHenSelf.isBroadcastTop()) {
                            MoHenApplication.moHenSelf.closeNewBroadcast();
                            new Handler().postDelayed(new Runnable() { // from class: com.mohen.edu.main.command.MoHenCommandManger.6
                                @Override // java.lang.Runnable
                                public void run() {
                                    moHenCommand.open(MoHenCommandManger.this.mContext);
                                }
                            }, 500L);
                            return;
                        } else if (IntentUtil.isActivityTop(this.mContext, "ScreenOnlyShowPortraitActivity") || IntentUtil.isActivityTop(this.mContext, "ScreenOnlyShowLandScapeActivity")) {
                            MoHenApplication.moHenSelf.closeCaptureActivity();
                            new Handler().postDelayed(new Runnable() { // from class: com.mohen.edu.main.command.MoHenCommandManger.7
                                @Override // java.lang.Runnable
                                public void run() {
                                    moHenCommand.open(MoHenCommandManger.this.mContext);
                                }
                            }, 500L);
                            return;
                        } else {
                            moHenCommand.open(this.mContext);
                            return;
                        }
                    }
                    continue;
                    break;
                    break;
                case 28:
                    if (moHenCommand instanceof QianDaCommand) {
                        moHenCommand.close(this.mContext);
                        return;
                    }
                    continue;
                    break;
                case 50:
                    if (moHenCommand instanceof TeacherSendCommand) {
                        ((TeacherSendCommand) moHenCommand).open(this.mContext, new String(commandDecode.data));
                    } else {
                        continue;
                    }
                    break;
                case 51:
                    if (moHenCommand instanceof TeacherForbidCommand) {
                        ((TeacherForbidCommand) moHenCommand).open(this.mContext, new String(commandDecode.data));
                    } else {
                        continue;
                    }
                    break;
                case 100:
                    byte b2 = commandDecode.data[0];
                    if (moHenCommand instanceof ApplyProgramCommand) {
                        ((ApplyProgramCommand) moHenCommand).open(this.mContext, b2);
                    } else {
                        continue;
                    }
                    break;
                case 109:
                    if (moHenCommand instanceof ForceAnwserCommand) {
                        int iBytesToInt2 = ByteUtil.bytesToInt(commandDecode.data, 0);
                        int iBytesToInt3 = ByteUtil.bytesToInt(commandDecode.data, 4);
                        String str3 = new String(commandDecode.data, 4, commandDecode.data.length - 4);
                        Logger.debug("Force commit anwser is " + iBytesToInt2 + ", type is " + iBytesToInt3);
                        ((ForceAnwserCommand) moHenCommand).open(this.mContext, str3);
                    } else {
                        continue;
                    }
                    break;
                case 112:
                    if (i == 0) {
                        MoHenApplication.moHenSelf.remind();
                        break;
                    }
                    break;
                case 114:
                    if (ProtectedEyesUtils.getUIMode() != 0) {
                        if (ProtectedEyesUtils.getUIMode() == 1 && i == 0) {
                            MoHenApplication.moHenSelf.showCustomToast(R.drawable.anim_qiangda_eyes, 17, 0, 0, 0);
                            break;
                        }
                    } else if (i == 0) {
                        MoHenApplication.moHenSelf.showCustomToast(R.drawable.anim_qiangda, 17, 0, 0, 0);
                        break;
                    }
                    break;
                case 115:
                    int iBytesToInt4 = ByteUtil.bytesToInt(commandDecode.data, 0);
                    if (iBytesToInt4 == 1) {
                        Configure.setTeacherControl(false);
                        continue;
                    } else if (iBytesToInt4 == 0) {
                        Configure.setTeacherControl(true);
                    }
                    break;
                case 119:
                    if (i == 0) {
                        if (!MoHenApplication.checkActivityIsRunning(this.mContext, "com.mohen.edu.main", SAME_SCREEN_CLASS_NAME)) {
                            Intent intent2 = new Intent();
                            intent2.setClassName("com.mohen.edu.main", SAME_SCREEN_CLASS_NAME);
                            intent2.setFlags(268435456);
                            this.mContext.startActivity(intent2);
                        }
                        break;
                    }
                    break;
                case 120:
                    if (moHenCommand instanceof VoteCommand) {
                        VoteCommand voteCommand = (VoteCommand) moHenCommand;
                        voteCommand.setVoteId(new String(commandDecode.data, 4, ByteUtil.bytesToInt(commandDecode.data, 0)));
                        voteCommand.open(this.mContext);
                    } else {
                        continue;
                    }
                    break;
                case 123:
                    Log.d("johnson", "command OPTION_NOTIFY_REFRESH");
                    if (moHenCommand instanceof TeacherNotifyCommand) {
                        Log.d("johnson", "command is TeacherNotifyCommand");
                        String str4 = new String(commandDecode.data);
                        Log.d("johnson", "info is " + str4);
                        ((TeacherNotifyCommand) moHenCommand).open(this.mContext, str4);
                    } else {
                        continue;
                    }
                    break;
                case 125:
                    log("TCP 连接关闭");
                    Configure.DEBUG_IP = null;
                    cancelAllCommand();
                    return;
                case 126:
                    decodeStartInfo(commandDecode.data);
                    return;
                case 127:
                    if (i == 0) {
                        MoHenApplication.moHenSelf.showToast("用户在另一端登陆，请重新登陆");
                        MoHenApplication.moHenSelf.executeLogout();
                        break;
                    }
                    break;
                default:
                    continue;
                    break;
            }
            i++;
        }
    }

    public void onDestory() {
        MoHenApplication.unRegisterTCPReciver(this.listener);
    }

    private void decodeStartInfo(byte[] bArr) {
        int iBytesToInt = ByteUtil.bytesToInt(bArr, 0);
        try {
            Configure.DEBUG_IP = new String(bArr, 4, iBytesToInt, "utf8");
            int i = iBytesToInt + 4;
            Configure.IS_UDP = bArr[i] == 0;
            int i2 = i + 1;
            Configure.REMOTEDESKTOP_ADDRESS = new String(bArr, i2 + 4, ByteUtil.bytesToInt(bArr, i2), "utf8");
            System.out.println("isudp " + Configure.IS_UDP + ";address " + Configure.REMOTEDESKTOP_ADDRESS);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    public void cancelAllCommand() {
        for (int i = 0; i < this.commands.size(); i++) {
            this.commands.get(i).close(this.mContext);
        }
    }

    class CommandDecode {
        byte[] data;
        byte flag;

        CommandDecode(byte[] bArr) {
            this.flag = bArr[0];
            if (bArr.length >= 1) {
                this.data = Arrays.copyOfRange(bArr, 1, bArr.length);
            }
        }
    }

    private void log(String str) {
        if (StringUtil.isNull(str)) {
            return;
        }
        Log.i(getClass().getSimpleName(), getClass().getSimpleName() + " ---- " + str);
    }

    private void parserScoreNotify(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            MoHenApplication.moHenSelf.showScoreNotify(jSONObject.getJSONObject("info").getInt("score"), jSONObject.getJSONObject("info").getString("name"), jSONObject.getJSONObject("info").getInt("type"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
