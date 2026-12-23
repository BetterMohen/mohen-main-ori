package com.mohen.edu.main.database.entity;

import com.mohen.edu.main.core.Configure;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class NoteContentParser {
    public static final String _FORMAT_BACKGROUND = ".back";
    public static final String _FORMAT_COMPOSITION = ".composition";
    public static final String _FORMAT_COMPOSITION_SHARE = ".share";
    public static final String _FORMAT_LOCUS = ".locus";
    public static final String _FORMAT_PART_ALL = ".part.all";
    public static final String _FORMAT_PART_BACKGROUND = ".part.back";
    public static final String _FORMAT_PART_LOCUS = ".part.locus";
    public static final String _FORMAT_SPLICE = ".splice";
    public static final String _FORMAT_THRUMB = ".thrumb";
    private static long noteStartTime;

    public static String getPersonNoteLocusName(String str) {
        return Configure.PERSON_NOTE_METE + str + _FORMAT_LOCUS;
    }

    public static String getPersonNoteThrumbName(String str) {
        return Configure.PERSON_NOTE_METE + str + _FORMAT_THRUMB;
    }

    public static String getNoteBackgroundName(String str, int i) {
        if (i == 10) {
            return Configure.CAPTURE_NOTE_METE + str + _FORMAT_BACKGROUND;
        }
        if (i == 20) {
            return Configure.GOOD_NOTE_METE + str + _FORMAT_BACKGROUND;
        }
        return i == 12 ? Configure.LESSON_NOTE_METE + str + _FORMAT_BACKGROUND : "";
    }

    public static String getNoteThrumbName(String str, int i) {
        if (i == 10) {
            return Configure.CAPTURE_NOTE_METE + str + _FORMAT_THRUMB;
        }
        if (i == 20) {
            return Configure.GOOD_NOTE_METE + str + _FORMAT_THRUMB;
        }
        return i == 12 ? Configure.LESSON_NOTE_METE + str + _FORMAT_THRUMB : "";
    }

    public static String getNoteLocusName(String str, int i) {
        if (i == 10) {
            return Configure.CAPTURE_NOTE_METE + str + _FORMAT_LOCUS;
        }
        if (i == 20) {
            return Configure.GOOD_NOTE_METE + str + _FORMAT_LOCUS;
        }
        return i == 12 ? Configure.LESSON_NOTE_METE + str + _FORMAT_LOCUS : "";
    }

    public static String getNoteSpliceName(String str, int i) {
        if (i == 10) {
            return Configure.CAPTURE_NOTE_METE + str + _FORMAT_SPLICE;
        }
        if (i == 20) {
            return Configure.GOOD_NOTE_METE + str + _FORMAT_SPLICE;
        }
        return i == 12 ? Configure.LESSON_NOTE_METE + str + _FORMAT_SPLICE : "";
    }

    public static String getCompositionName(String str, String str2) {
        return str + str2 + _FORMAT_COMPOSITION;
    }

    public static String getPartCompositionBackgroundName(String str, String str2, int i) {
        return str + str2 + "_" + (i + 1) + _FORMAT_PART_BACKGROUND;
    }

    public static String getPartCompositionLocusName(String str, String str2, int i) {
        return str + str2 + "_" + (i + 1) + _FORMAT_PART_LOCUS;
    }

    public static String getRandomUUID() {
        return UUID.randomUUID().toString();
    }

    public static long getNoteStartTime() {
        return noteStartTime;
    }

    public static void setNoteStartTime(long j) {
        noteStartTime = j;
    }

    public static int getNoteProcessTime(long j) {
        if (getNoteStartTime() == 0) {
            return 0;
        }
        return (int) ((j - getNoteStartTime()) / 1000);
    }
}
