package com.mohen.edu.main.util;

import com.itextpdf.text.pdf.Barcode128;
import com.itextpdf.text.pdf.BidiOrder;
import com.itextpdf.text.pdf.PdfWriter;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.UByte;

/* JADX INFO: loaded from: classes2.dex */
public class MD5Utils {
    protected static char[] hexDigits = {'0', '1', PdfWriter.VERSION_1_2, PdfWriter.VERSION_1_3, PdfWriter.VERSION_1_4, PdfWriter.VERSION_1_5, PdfWriter.VERSION_1_6, PdfWriter.VERSION_1_7, '8', '9', 'a', 'b', Barcode128.CODE_AB_TO_C, Barcode128.CODE_AC_TO_B, Barcode128.CODE_BC_TO_A, Barcode128.FNC1_INDEX};
    protected static MessageDigest messagedigest;
    int scale = 819200;
    byte[] tmp = new byte[819200];
    String _md5 = "";
    int pos = 0;

    public String getFileMD5(String str) {
        String md5 = "";
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(str));
            byte[] bArr = new byte[this.scale];
            while (true) {
                int i = fileInputStream.read(bArr, 0, this.scale);
                if (i <= 0) {
                    md5 = getMD5();
                    fileInputStream.close();
                    return md5;
                }
                push(bArr, 0, i);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return md5;
        } catch (IOException e2) {
            e2.printStackTrace();
            return md5;
        }
    }

    private void push(byte[] bArr, int i, int i2) {
        while (true) {
            int i3 = this.scale;
            int i4 = this.pos;
            if (i2 < i3 - i4) {
                System.arraycopy(bArr, i, this.tmp, i4, i2);
                this.pos += i2;
                return;
            }
            int i5 = i3 - i4;
            System.arraycopy(bArr, i, this.tmp, i4, i5);
            this.pos = 0;
            i += i5;
            i2 -= i5;
            try {
                this._md5 = _getMD5((this._md5 + _getMD5(this.tmp)).getBytes("UTF8"));
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            this.tmp = new byte[this.scale];
        }
    }

    private String getMD5() {
        if (this.pos != 0) {
            try {
                this._md5 = _getMD5((this._md5 + _getMD5(this.tmp)).getBytes("UTF8"));
                this.tmp = new byte[this.scale];
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        return this._md5;
    }

    private String _getMD5(byte[] bArr) {
        MessageDigest messageDigest = null;
        try {
            messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
        } catch (NoSuchAlgorithmException unused) {
        }
        BigInteger bigInteger = new BigInteger(1, messageDigest.digest());
        StringBuilder sb = new StringBuilder();
        String upperCase = bigInteger.toString(16).toUpperCase();
        if (upperCase.length() != 32) {
            for (int i = 0; i < 32 - upperCase.length(); i++) {
                sb.append(LatexConstant.Num_0);
            }
        }
        sb.append(bigInteger.toString(16).toUpperCase());
        return sb.toString();
    }

    public String getStrMD5(String str) {
        try {
            return _getMD5(new String(str.getBytes("UTF-8"), "UTF-8").getBytes());
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }

    static {
        messagedigest = null;
        try {
            messagedigest = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
    }

    public static String getFileMD5String(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            messagedigest.update(fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, file.length()));
            fileInputStream.close();
            return bufferToHex(messagedigest.digest());
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return "";
        } catch (IOException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static String bufferToHex(byte[] bArr) {
        return bufferToHex(bArr, 0, bArr.length);
    }

    private static String bufferToHex(byte[] bArr, int i, int i2) {
        StringBuffer stringBuffer = new StringBuffer(i2 * 2);
        int i3 = i2 + i;
        while (i < i3) {
            char[] cArr = hexDigits;
            char c = cArr[(bArr[i] & 240) >> 4];
            char c2 = cArr[bArr[i] & BidiOrder.B];
            stringBuffer.append(c);
            stringBuffer.append(c2);
            i++;
        }
        return stringBuffer.toString();
    }

    public static String bytes2HexString(byte[] bArr) {
        messagedigest.update(bArr);
        return bufferToHex(messagedigest.digest());
    }

    public static String stringToMD5(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b : bArrDigest) {
                int i = b & UByte.MAX_VALUE;
                if (i < 16) {
                    sb.append(LatexConstant.Num_0);
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String bytesToMD5(byte[] bArr) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(bArr);
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b : bArrDigest) {
                int i = b & UByte.MAX_VALUE;
                if (i < 16) {
                    sb.append(LatexConstant.Num_0);
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }
}
