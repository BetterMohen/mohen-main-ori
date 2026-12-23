package com.mohen.edu.main.view.htextview;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CharacterUtils {
    public static List<CharacterDiffResult> diff(CharSequence charSequence, CharSequence charSequence2) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            for (int i2 = 0; i2 < charSequence2.length(); i2++) {
                if (!hashSet.contains(Integer.valueOf(i2)) && cCharAt == charSequence2.charAt(i2)) {
                    hashSet.add(Integer.valueOf(i2));
                    CharacterDiffResult characterDiffResult = new CharacterDiffResult();
                    characterDiffResult.c = cCharAt;
                    characterDiffResult.fromIndex = i;
                    characterDiffResult.moveIndex = i2;
                    arrayList.add(characterDiffResult);
                    break;
                }
            }
        }
        return arrayList;
    }

    public static int needMove(int i, List<CharacterDiffResult> list) {
        for (CharacterDiffResult characterDiffResult : list) {
            if (characterDiffResult.fromIndex == i) {
                return characterDiffResult.moveIndex;
            }
        }
        return -1;
    }

    public static boolean stayHere(int i, List<CharacterDiffResult> list) {
        Iterator<CharacterDiffResult> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().moveIndex == i) {
                return true;
            }
        }
        return false;
    }

    public static float getOffset(int i, int i2, float f, float f2, float f3, float[] fArr, float[] fArr2) {
        for (int i3 = 0; i3 < i2; i3++) {
            f2 += fArr[i3];
        }
        for (int i4 = 0; i4 < i; i4++) {
            f3 += fArr2[i4];
        }
        return f3 + ((f2 - f3) * f);
    }
}
