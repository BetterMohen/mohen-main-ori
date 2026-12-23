package com.mohen.edu.main.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PixelFormat;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.jni.HardwareProperties;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.UByte;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes2.dex */
public class ScreenShotFromBuffer {
    private int deepth;
    private int height;
    private Context mContext;
    private int width;
    private byte[] imageDesc = null;
    private byte[] arrayOfByte = null;

    public ScreenShotFromBuffer(Context context) {
        this.mContext = context;
        initImageDesc(context);
    }

    private void initImageDesc(Context context) {
        if (this.imageDesc == null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            defaultDisplay.getMetrics(displayMetrics);
            this.height = displayMetrics.heightPixels;
            this.width = displayMetrics.widthPixels;
            int pixelFormat = defaultDisplay.getPixelFormat();
            PixelFormat pixelFormat2 = new PixelFormat();
            PixelFormat.getPixelFormatInfo(pixelFormat, pixelFormat2);
            int i = pixelFormat2.bytesPerPixel;
            this.deepth = i;
            byte[] bArr = new byte[this.height * this.width * i];
            this.arrayOfByte = bArr;
            int length = bArr.length;
            this.imageDesc = new byte[16];
            byte[] bArrIntToByte = ByteUtil.intToByte(16);
            for (int i2 = 0; i2 < 4; i2++) {
                this.imageDesc[i2] = bArrIntToByte[i2];
            }
            byte[] bArrIntToByte2 = ByteUtil.intToByte(this.width);
            for (int i3 = 0; i3 < 4; i3++) {
                this.imageDesc[i3 + 4] = bArrIntToByte2[i3];
            }
            byte[] bArrIntToByte3 = ByteUtil.intToByte(this.height);
            for (int i4 = 0; i4 < 4; i4++) {
                this.imageDesc[i4 + 8] = bArrIntToByte3[i4];
            }
            byte[] bArrIntToByte4 = ByteUtil.intToByte(length);
            for (int i5 = 0; i5 < 4; i5++) {
                this.imageDesc[i5 + 12] = bArrIntToByte4[i5];
            }
        }
    }

    public Bitmap getScreenBitmap() throws Exception {
        InputStream asRoot = readAsRoot(new File("/dev/graphics/fb0"));
        DataInputStream dataInputStream = new DataInputStream(asRoot);
        dataInputStream.readFully(this.arrayOfByte);
        asRoot.close();
        dataInputStream.close();
        int[] iArr = new int[this.width * this.height];
        int i = 0;
        while (true) {
            int i2 = this.width;
            int i3 = this.height;
            int i4 = this.deepth;
            if (i < i2 * i3 * i4) {
                byte[] bArr = this.arrayOfByte;
                int i5 = bArr[i] & UByte.MAX_VALUE;
                int i6 = bArr[i + 1] & UByte.MAX_VALUE;
                iArr[i / i4] = ((bArr[i + 2] & UByte.MAX_VALUE) << 16) | (i6 << 8) | i5 | (-16777216);
                i += i4;
            } else {
                return Bitmap.createBitmap(iArr, i2, i3, Bitmap.Config.ARGB_4444);
            }
        }
    }

    private static InputStream readAsRoot(File file) {
        try {
            Process processExec = Runtime.getRuntime().exec("su");
            Runtime.getRuntime().exec("adb shell chmod 777 /dev/graphics/fb0");
            byte[] bytes = ("cat " + file.getAbsolutePath() + StringUtils.LF).getBytes();
            OutputStream outputStream = processExec.getOutputStream();
            outputStream.write(bytes);
            outputStream.flush();
            outputStream.close();
            return processExec.getInputStream();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public Bitmap getScreenFromHW() {
        if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) {
            HuaWeiC5ScreenCapUtil.capScreen(this.mContext);
            return BitmapFactory.decodeFile(HuaWeiC5ScreenCapUtil.CAP_VALUE);
        }
        byte[] bArrNative_screencap = new HardwareProperties().native_screencap();
        return BitmapFactory.decodeByteArray(bArrNative_screencap, 0, bArrNative_screencap.length);
    }
}
