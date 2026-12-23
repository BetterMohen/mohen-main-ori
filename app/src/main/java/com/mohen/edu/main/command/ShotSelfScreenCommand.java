package com.mohen.edu.main.command;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.graphics.PixelFormat;
import android.os.IBinder;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.util.ByteUtil;
import java.io.DataInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.Arrays;
import kotlin.UByte;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class ShotSelfScreenCommand extends MoHenCommand {
    private int commandInt = 18;
    private byte[][] sendData = null;
    private Intent broadIntent = null;
    private Context mContext = null;
    private Bitmap bitmap = null;
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.command.ShotSelfScreenCommand.1
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            ShotSelfScreenCommand.this.log("dataService disconnect");
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            ShotSelfScreenCommand.this.log("dataService connect");
        }
    };
    private int number = 0;

    @Override // com.mohen.edu.main.command.MoHenCommand
    protected int getCommandInd() {
        return this.commandInt;
    }

    private void detectedTcpData(byte[] bArr) {
        byte b = bArr[0];
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 1, bArr.length);
        if (b != 22) {
            return;
        }
        detectedRequest(bArrCopyOfRange);
    }

    private void sendComplete() {
        close(this.mContext);
    }

    private void detectedRequest(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            sendComplete();
        } else {
            sendUdpData(bArr);
        }
    }

    private void bindService(Context context) {
        context.bindService(new Intent("com.mohen.lshq.server.DataService"), this.conn, 1);
    }

    private void unBindService(Context context) {
        context.unbindService(this.conn);
        MoHenApplication.removeViewFromScreen();
    }

    private void sendUdpData(byte[] bArr) {
        byte[][] bArr2 = this.sendData;
        if (bArr2 != null) {
            if (bArr2.length > 4) {
                int length = bArr.length;
                if (length == 4) {
                    int i = 1;
                    while (true) {
                        byte[][] bArr3 = this.sendData;
                        if (i >= bArr3.length - 1) {
                            break;
                        }
                        MoHenApplication.addDataToUDPSendDataQueue(bArr3[i]);
                        i++;
                    }
                } else {
                    if (length == 5 && bArr[4] == bArr2.length - 2) {
                        sendComplete();
                        return;
                    }
                    for (int i2 = 4; i2 < bArr.length; i2++) {
                        byte b = bArr[i2];
                        byte[][] bArr4 = this.sendData;
                        if (bArr4.length - 1 > b) {
                            MoHenApplication.addDataToUDPSendDataQueue(bArr4[b + 1]);
                        }
                    }
                }
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                byte[][] bArr5 = this.sendData;
                sendDataToTcpQueue(bArr5[bArr5.length - 1]);
            }
        }
    }

    public void setNumber(byte[] bArr) {
        this.number = ByteUtil.bytesToInt(bArr, 0);
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean open(Context context) {
        this.mContext = context;
        if (!super.open(context)) {
            return true;
        }
        bindService(context);
        this.sendData = null;
        new Thread(new Runnable() { // from class: com.mohen.edu.main.command.ShotSelfScreenCommand.2
            @Override // java.lang.Runnable
            public void run() {
                if (ShotSelfScreenCommand.this.sendData == null) {
                    ShotSelfScreenCommand shotSelfScreenCommand = ShotSelfScreenCommand.this;
                    shotSelfScreenCommand.sendData = shotSelfScreenCommand.acquireScreenshot(shotSelfScreenCommand.mContext);
                    if (ShotSelfScreenCommand.this.sendData != null) {
                        ShotSelfScreenCommand shotSelfScreenCommand2 = ShotSelfScreenCommand.this;
                        shotSelfScreenCommand2.sendDataToTcpQueue(shotSelfScreenCommand2.sendData[0]);
                    }
                }
            }
        }).start();
        return true;
    }

    @Override // com.mohen.edu.main.command.MoHenCommand
    protected void restart(Context context) {
        this.sendData = null;
        new Thread(new Runnable() { // from class: com.mohen.edu.main.command.ShotSelfScreenCommand.3
            @Override // java.lang.Runnable
            public void run() {
                if (ShotSelfScreenCommand.this.sendData == null) {
                    ShotSelfScreenCommand shotSelfScreenCommand = ShotSelfScreenCommand.this;
                    shotSelfScreenCommand.sendData = shotSelfScreenCommand.acquireScreenshot(shotSelfScreenCommand.mContext);
                    if (ShotSelfScreenCommand.this.sendData != null) {
                        ShotSelfScreenCommand shotSelfScreenCommand2 = ShotSelfScreenCommand.this;
                        shotSelfScreenCommand2.sendDataToTcpQueue(shotSelfScreenCommand2.sendData[0]);
                    }
                }
            }
        }).start();
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean close(Context context) {
        if (!super.close(context)) {
            return true;
        }
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            bitmap.recycle();
            this.bitmap = null;
        }
        unBindService(context);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[][] acquireScreenshot(Context context) {
        log("deal bitmap start");
        log("stat read ----" + System.currentTimeMillis());
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        defaultDisplay.getMetrics(displayMetrics);
        int i = displayMetrics.heightPixels;
        int i2 = displayMetrics.widthPixels;
        int pixelFormat = defaultDisplay.getPixelFormat();
        PixelFormat pixelFormat2 = new PixelFormat();
        PixelFormat.getPixelFormatInfo(pixelFormat, pixelFormat2);
        int i3 = pixelFormat2.bytesPerPixel;
        int i4 = i * i2;
        int i5 = i4 * i3;
        byte[] bArr = new byte[i5];
        try {
            try {
                InputStream asRoot = readAsRoot(new File("/dev/graphics/fb0"));
                new DataInputStream(asRoot).readFully(bArr);
                asRoot.close();
                int[] iArr = new int[i4];
                for (int i6 = 0; i6 < i5; i6 += i3) {
                    iArr[i6 / i3] = (bArr[i6] & UByte.MAX_VALUE) | ((bArr[i6 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i6 + 2] & UByte.MAX_VALUE) << 16) | (-16777216);
                }
                log("end read ----" + System.currentTimeMillis());
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, i2, i, Bitmap.Config.ARGB_4444);
                this.bitmap = bitmapCreateBitmap;
                if (bitmapCreateBitmap != null) {
                    bitmapCreateBitmap.recycle();
                    this.bitmap = null;
                }
                return null;
            } catch (Exception e) {
                Log.e("mytest", "Exception");
                e.printStackTrace();
                Bitmap bitmap = this.bitmap;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.bitmap = null;
                }
                return null;
            } catch (OutOfMemoryError unused) {
                Bitmap bitmap2 = this.bitmap;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                    this.bitmap = null;
                }
                Bitmap bitmap3 = this.bitmap;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    this.bitmap = null;
                }
                return null;
            }
        } catch (Throwable th) {
            Bitmap bitmap4 = this.bitmap;
            if (bitmap4 != null) {
                bitmap4.recycle();
                this.bitmap = null;
            }
            throw th;
        }
    }

    private static InputStream readAsRoot(File file) throws Exception {
        Process processExec = Runtime.getRuntime().exec("su");
        processExec.getOutputStream().write(("cat " + file.getAbsolutePath() + StringUtils.LF).getBytes());
        return processExec.getInputStream();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendDataToTcpQueue(byte[] bArr) {
        MoHenApplication.sendTCPData(this.mContext, bArr);
    }
}
