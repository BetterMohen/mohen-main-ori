package p000a;

import android.util.Base64;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import kotlin.UByte;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: renamed from: a.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0000a {
    /* JADX INFO: renamed from: a */
    public static String m0a() {
        ArrayList arrayList = new ArrayList();
        int[] iArr = {109, 111, 104, 101, 110, 100, 101, 115, 107, 101, Imgproc.COLOR_YUV2RGBA_YVYU, 115, 105, 110, 103, 108, 101};
        int iNextInt = new Random(System.currentTimeMillis()).nextInt(100) + 10;
        for (int i = 0; i < 17; i++) {
            arrayList.add(Integer.valueOf(iNextInt % 2 == 0 ? iArr[i] : iArr[i]));
        }
        Iterator it = arrayList.iterator();
        String str = "";
        while (it.hasNext()) {
            str = str + ((char) ((Integer) it.next()).intValue());
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                String hexString = Integer.toHexString(b & UByte.MAX_VALUE);
                if (hexString.length() == 1) {
                    sb.append(LatexConstant.Num_0);
                }
                sb.append(hexString);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public static String m1a(String str) {
        try {
            SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(m0a().getBytes(StandardCharsets.UTF_8)));
            byte[] bArrDecode = Base64.decode(str, 0);
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(2, secretKeyGenerateSecret);
            return new String(cipher.doFinal(bArrDecode));
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m2b(String str) {
        try {
            SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(m0a().getBytes(StandardCharsets.UTF_8)));
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(1, secretKeyGenerateSecret);
            return Base64.encodeToString(cipher.doFinal(str.getBytes(StandardCharsets.UTF_8)), 0);
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }
}
