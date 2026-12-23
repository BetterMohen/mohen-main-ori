package com.mohen.practice.utils;

import android.content.Context;
import com.mohen.practice.cfg.Config;
import com.mohen.practice.cfg.PracticeHelper;
import com.mohen.practice.entity.PrintTiRectUnit;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class SubjectiveAnswerFileUtil {
    public static int getAnswerFileType(Context mContext, String uid, PrintTiRectUnit mRectUnit, String practiceInfo) {
        int i = Config.isPad(mContext) ? 1 : 6;
        File file = new File(PracticeHelper.getAnswerPhotoPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        File file2 = new File(PracticeHelper.getAnswerLocusPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        File file3 = new File(PracticeHelper.getAnswerExpandLocusPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        File file4 = new File(PracticeHelper.getAnswerAudioPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        File file5 = new File(PracticeHelper.getAnswerInputPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        if (file4.exists()) {
            return 3;
        }
        if (file3.exists()) {
            return 2;
        }
        if (file2.exists()) {
            return 1;
        }
        if (file.exists()) {
            return 4;
        }
        if (file5.exists()) {
            return 6;
        }
        return i;
    }

    public static void checkKeepLocus(String uid, PrintTiRectUnit mRectUnit, String practiceInfo) {
        deleteFile(PracticeHelper.getAnswerAudioPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerPhotoPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerExpandLocusPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerExpandLocusThrumb(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerInputPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
    }

    public static void checkKeepExpandLocus(String uid, PrintTiRectUnit mRectUnit, String practiceInfo) {
        deleteFile(PracticeHelper.getAnswerAudioPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerPhotoPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerLocusPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerInputPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
    }

    public static void checkKeepAudio(String uid, PrintTiRectUnit mRectUnit, String practiceInfo) {
        deleteFile(PracticeHelper.getAnswerPhotoPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerExpandLocusPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerExpandLocusThrumb(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerLocusPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerInputPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
    }

    public static void checkKeepPhoto(String uid, PrintTiRectUnit mRectUnit, String practiceInfo) {
        deleteFile(PracticeHelper.getAnswerAudioPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerExpandLocusPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerExpandLocusThrumb(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerLocusPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerInputPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
    }

    public static void checkChooseInput(String uid, PrintTiRectUnit mRectUnit, String practiceInfo) {
        deleteFile(PracticeHelper.getAnswerAudioPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerExpandLocusPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerExpandLocusThrumb(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerLocusPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerExpandLocusPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerExpandLocusThrumb(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
    }

    public static void deleteAnswer(String uid, PrintTiRectUnit mRectUnit, String practiceInfo) {
        deleteFile(PracticeHelper.getAnswerLocusPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerAudioPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerPhotoPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerExpandLocusPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerExpandLocusThrumb(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerInputPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
    }

    public static void deleteLocus(String uid, PrintTiRectUnit mRectUnit, String practiceInfo) {
        deleteFile(PracticeHelper.getAnswerLocusPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
    }

    public static void deleteExpandLocus(String uid, PrintTiRectUnit mRectUnit, String practiceInfo) {
        deleteFile(PracticeHelper.getAnswerExpandLocusPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        deleteFile(PracticeHelper.getAnswerExpandLocusThrumb(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
    }

    private static void deleteFile(String file) {
        File file2 = new File(file);
        if (file2.exists()) {
            file2.delete();
        }
    }

    public static boolean isExistAnswer(String uid, PrintTiRectUnit mRectUnit, String practiceInfo) {
        if (new File(PracticeHelper.getAnswerLocusPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo)).exists()) {
            return true;
        }
        return new File(PracticeHelper.getAnswerExpandLocusThrumb(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo)).exists() || new File(PracticeHelper.getAnswerExpandLocusPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo)).exists() || new File(PracticeHelper.getAnswerInputPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo)).exists() || new File(PracticeHelper.getAnswerAudioPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo)).exists() || new File(PracticeHelper.getAnswerPhotoPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo)).exists();
    }

    public static boolean isExistLocus(String uid, PrintTiRectUnit mRectUnit, String practiceInfo) {
        return new File(PracticeHelper.getAnswerLocusPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo)).exists();
    }

    public static boolean isExistExpandLocus(String uid, PrintTiRectUnit mRectUnit, String practiceInfo) {
        return new File(PracticeHelper.getAnswerExpandLocusThrumb(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo)).exists();
    }

    public static boolean isExistInput(String uid, PrintTiRectUnit mRectUnit, String practiceInfo) {
        return new File(PracticeHelper.getAnswerInputPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo)).exists();
    }

    public static boolean isExistRecord(String uid, PrintTiRectUnit mRectUnit, String practiceInfo) {
        return new File(PracticeHelper.getAnswerAudioPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo)).exists();
    }

    public static boolean isExistPhoto(String uid, PrintTiRectUnit mRectUnit, String practiceInfo) {
        return new File(PracticeHelper.getAnswerPhotoPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo)).exists();
    }

    public static void changeLocusToExpand(String uid, PrintTiRectUnit mRectUnit, String practiceInfo) {
        File file = new File(PracticeHelper.getAnswerLocusPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        FileUtil.copy(file.getAbsolutePath(), new File(PracticeHelper.getAnswerExpandLocusPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo)).getAbsolutePath());
        if (file.exists()) {
            file.delete();
        }
    }

    public static boolean isAllowCapture(PrintTiRectUnit mRectUnit) {
        return mRectUnit.getHeight() > 50;
    }

    public static boolean isCompositionType(PrintTiRectUnit mRectUnit) {
        return mRectUnit.getBackStyle() == 2;
    }
}
