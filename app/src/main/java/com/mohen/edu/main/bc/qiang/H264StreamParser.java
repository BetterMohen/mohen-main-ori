package com.mohen.edu.main.bc.qiang;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.util.Log;
import com.itextpdf.text.pdf.ByteBuffer;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.IOException;
import java.io.InputStream;
import java.net.DatagramPacket;
import java.util.ArrayList;
import java.util.List;
import kotlin.UByte;
import org.mozilla.thirdparty.com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes.dex */
public class H264StreamParser {
    private static final String TAG = "H264StreamParser";
    private static final byte[] NAL_START_CODE = {0, 0, 1};
    private static final byte[] SPS_NAL = {0, 0, 0, 1};
    private static final byte[] TEST_CODE = {105, 99, 101, ByteBuffer.ZERO, 49};

    public static List<byte[]> extractSPSandPPS(byte[] bArr) throws IOException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < bArr.length - 4 && arrayList.size() != 2; i++) {
            if (startsWithCode(bArr, i, 4)) {
                int i2 = i + 4;
                byte b = bArr[i2];
                String hexString = Integer.toHexString(bArr[i2] & UByte.MAX_VALUE);
                if (hexString.equals("67") || hexString.equals("68")) {
                    int iFindNALStartCode = findNALStartCode(bArr, i2) - i;
                    byte[] bArr2 = new byte[iFindNALStartCode];
                    Log.i(TAG, "get the type " + hexString + " length: " + iFindNALStartCode);
                    System.arraycopy(bArr, i, bArr2, 0, iFindNALStartCode);
                    printRtpPacket(bArr2, 0);
                    arrayList.add(bArr2);
                }
            }
        }
        return arrayList;
    }

    public static List<byte[]> extractSPSAndPPS(InputStream inputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[131072];
        do {
            int i = inputStream.read(bArr);
            if (i == -1) {
                break;
            }
            for (int i2 = 0; i2 <= i - 4 && arrayList.size() != 2; i2++) {
                if (startsWithCode(bArr, i2, 4)) {
                    int i3 = bArr[i2 + 4] & 31;
                    Log.i(TAG, "nalUnitType: " + i3);
                    if (i3 == 7 || i3 == 8) {
                        int i4 = ((bArr[i2 + 5] & 255) << 8) | (bArr[i2 + 6] & 255);
                        byte[] bArr2 = new byte[i4];
                        Log.i(TAG, "get the type " + i3 + " length: " + i4);
                        System.arraycopy(bArr, i2 + 7, bArr2, 0, i4);
                        arrayList.add(bArr2);
                    }
                }
            }
        } while (arrayList.size() != 2);
        return arrayList;
    }

    public static String findNalType(byte[] bArr) {
        String hexString = "";
        for (int i = 0; i < bArr.length - 3; i++) {
            if (startsWithCode(bArr, i, 3)) {
                int i2 = i + 3;
                int i3 = bArr[i2] & 31;
                hexString = Integer.toHexString(bArr[i2] & UByte.MAX_VALUE);
                if (hexString.equals("67") || hexString.equals("68")) {
                    Log.i(TAG, "type: " + hexString);
                    Log.i(TAG, "nalUnitType: " + i3);
                    printRtpPacket(bArr, 0);
                }
            }
        }
        return hexString;
    }

    public static boolean findSPSBuffer(byte[] bArr) {
        for (int i = 0; i < bArr.length - 4; i++) {
            if (startsWithCode(bArr, i, 4)) {
                int i2 = bArr[i + 4] & 31;
                Log.i(TAG, "nalUnitType: " + i2);
                if (i2 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void findAllStartCode(byte[] bArr, int i) {
        for (int i2 = 0; i2 < bArr.length - 4; i2++) {
            if (startsWithCode(bArr, i2, i)) {
                Log.i(TAG, "find the start code at: " + i2);
            }
        }
    }

    public static boolean startsWithCode(byte[] bArr, int i, int i2) {
        if (i2 == 3) {
            int i3 = 0;
            while (true) {
                byte[] bArr2 = NAL_START_CODE;
                if (i3 >= bArr2.length) {
                    return true;
                }
                if (bArr[i + i3] != bArr2[i3]) {
                    return false;
                }
                i3++;
            }
        } else if (i2 == 4) {
            int i4 = 0;
            while (true) {
                byte[] bArr3 = SPS_NAL;
                if (i4 >= bArr3.length) {
                    return true;
                }
                if (bArr[i + i4] != bArr3[i4]) {
                    return false;
                }
                i4++;
            }
        } else {
            if (i2 != 5) {
                return false;
            }
            int i5 = 0;
            while (true) {
                byte[] bArr4 = TEST_CODE;
                if (i5 >= bArr4.length) {
                    return true;
                }
                if (bArr[i + i5] != bArr4[i5]) {
                    return false;
                }
                i5++;
            }
        }
    }

    public static void printRtpPacket(byte[] bArr, int i) {
        ArrayList arrayList = new ArrayList();
        while (i < bArr.length) {
            String hexString = Integer.toHexString(bArr[i] & UByte.MAX_VALUE);
            if (hexString.length() == 1) {
                hexString = LatexConstant.Num_0 + hexString;
            }
            arrayList.add(hexString);
            i++;
        }
        Log.i(TAG, "rtpBuffer: " + H264StreamParser$$ExternalSyntheticBackport0.m(" ", arrayList));
    }

    public static boolean isNotEmptyAndNonZero(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            for (byte b : bArr) {
                if (b != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    private static int findNALStartCode(byte[] bArr, int i) {
        while (i < bArr.length - 3) {
            if (startsWithCode(bArr, i, 3)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static List<byte[]> extractNalUnits(byte[] bArr) {
        int iFindNALStartCode;
        int i;
        int iFindNALStartCode2;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < bArr.length - 4 && (iFindNALStartCode = findNALStartCode(bArr, i2)) != -1 && (iFindNALStartCode2 = findNALStartCode(bArr, (i = iFindNALStartCode + 4))) != -1) {
            int i3 = iFindNALStartCode2 - iFindNALStartCode;
            byte[] bArr2 = new byte[i3];
            System.arraycopy(bArr, i, bArr2, 0, i3);
            arrayList.add(bArr2);
            i2 = iFindNALStartCode2 + 1;
        }
        return arrayList;
    }

    public static List<byte[]> sTAPSplit(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        int i = 1;
        while (i < bArr.length) {
            int i2 = ((bArr[i] & 255) << 8) | (bArr[i + 1] & 255);
            byte[] bArr2 = new byte[i2 + 4];
            if (i2 == 0) {
                break;
            }
            System.arraycopy(SPS_NAL, 0, bArr2, 0, 4);
            System.arraycopy(bArr, i + 2, bArr2, 4, i2);
            arrayList.add(bArr2);
            i = i + i2 + 1 + 1;
        }
        return arrayList;
    }

    public static void getMediaCodecList() {
        for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
            if (!mediaCodecInfo.isEncoder()) {
                for (String str : mediaCodecInfo.getSupportedTypes()) {
                    str.equalsIgnoreCase(MimeTypes.VIDEO_H264);
                }
            }
        }
    }

    private static int readSampleData(InputStream inputStream, java.nio.ByteBuffer byteBuffer) {
        try {
            byteBuffer.clear();
            int iRemaining = byteBuffer.remaining();
            byte[] bArr = new byte[iRemaining];
            int i = inputStream.read(bArr);
            if (i == -1) {
                return -1;
            }
            int i2 = i + 0;
            while (i2 < iRemaining) {
                int i3 = inputStream.read(bArr, i2, iRemaining - i2);
                if (i3 == -1) {
                    break;
                }
                i2 += i3;
            }
            if (i2 > 0) {
                byteBuffer.put(bArr, 0, i2);
            }
            byteBuffer.flip();
            return i2;
        } catch (IOException e) {
            e.printStackTrace();
            return -1;
        }
    }

    public static List<byte[]> getTSBuffer(DatagramPacket datagramPacket) {
        ArrayList arrayList = new ArrayList();
        int length = datagramPacket.getLength();
        byte[] data = datagramPacket.getData();
        for (int i = 12; i < length; i += 188) {
            byte[] bArr = new byte[188];
            System.arraycopy(data, i, bArr, 0, 188);
            arrayList.add(bArr);
        }
        return arrayList;
    }
}
