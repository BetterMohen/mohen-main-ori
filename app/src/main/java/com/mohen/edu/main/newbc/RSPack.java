package com.mohen.edu.main.newbc;

import android.util.Log;
import com.itextpdf.text.pdf.BidiOrder;
import com.itextpdf.text.pdf.codec.TIFFConstants;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.UByte;
import org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.ts.PsExtractor;

/* JADX INFO: loaded from: classes.dex */
public class RSPack {
    public static byte flag = -87;
    static GenericGF field = new GenericGF(TIFFConstants.TIFFTAG_PAGENAME, 256, 1);
    static ReedSolomonDecoder rsd = new ReedSolomonDecoder(field);

    public static boolean DeCode(List<ReceiveDataBean> list, List<byte[]> list2) {
        byte b;
        byte b2;
        int i = 0;
        int length = list2.get(0).length;
        int i2 = list2.get(0)[1];
        int i3 = (list2.get(0)[2] >> 4) & 15;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList3.add(null);
        }
        for (int i5 = 0; i5 < list2.size(); i5++) {
            arrayList3.set(list2.get(i5)[2] & BidiOrder.B, list2.get(i5));
        }
        int i6 = 0;
        while (true) {
            if (i6 >= list.size()) {
                b = 0;
                b2 = 0;
                break;
            }
            if (list.get(i6).getData() != null) {
                b2 = list.get(i6).getData()[0];
                b = list.get(i6).getData()[1];
                break;
            }
            i6++;
        }
        Log.d("johnson", "### len = " + length);
        if (length == 0) {
            return false;
        }
        for (int i7 = 0; i7 < list.size(); i7++) {
            if (list.get(i7).getData() == null) {
                list.get(i7).setData(new byte[length]);
                list.get(i7).getData()[0] = b2;
                list.get(i7).getData()[1] = b;
                byte[] bytes = DataUtils.getBytes(list.get(i7).getSequence());
                list.get(i7).getData()[2] = bytes[1];
                list.get(i7).getData()[3] = bytes[0];
                arrayList.add(Integer.valueOf(i7));
                arrayList2.add(Integer.valueOf(i7));
            }
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            if (arrayList3.get(i8) == null) {
                arrayList2.add(Integer.valueOf(i2 + i8));
            }
        }
        int size = arrayList2.size();
        int[] iArr = new int[size];
        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
            iArr[i9] = ((Integer) arrayList2.get(i9)).intValue();
        }
        int i10 = 4;
        while (i10 < length) {
            int i11 = i2 + i3;
            int[] iArr2 = new int[i11];
            for (int i12 = i; i12 < i2; i12++) {
                if (list.get(i12).getData() != null) {
                    iArr2[i12] = list.get(i12).getData()[i10] & UByte.MAX_VALUE;
                } else {
                    iArr2[i12] = i;
                }
            }
            for (int i13 = i; i13 < i3; i13++) {
                if (arrayList3.get(i13) != null) {
                    iArr2[i13 + i2] = ((byte[]) arrayList3.get(i13))[i10] & UByte.MAX_VALUE;
                }
            }
            boolean zDecode = rsd.Decode(iArr2, i3, iArr);
            if (!zDecode) {
                StringBuilder sb = new StringBuilder();
                for (int i14 = 0; i14 < i11; i14++) {
                    sb.append(iArr2[i14] + LatexConstant.COMMA);
                }
                Log.d("johnson", "### buffer is " + sb.toString());
                StringBuilder sb2 = new StringBuilder();
                for (int i15 = 0; i15 < size; i15++) {
                    sb2.append(iArr[i15] + LatexConstant.COMMA);
                }
                Log.d("johnson", "### eraseArray is " + sb2.toString());
                return zDecode;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                list.get(iIntValue).getData()[i10] = (byte) iArr2[iIntValue];
            }
            i10++;
            i = 0;
        }
        return true;
    }

    public static byte[] MakeRSHeader(int i, byte b, int i2, int i3) {
        return new byte[]{flag, b, (byte) (((i2 << 4) & PsExtractor.VIDEO_STREAM_MASK) + (i3 & 15)), (byte) (i % 256)};
    }
}
