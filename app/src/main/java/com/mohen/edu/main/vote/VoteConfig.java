package com.mohen.edu.main.vote;

import com.mohen.edu.main.core.Configure;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class VoteConfig {
    public static String getVoteItemPictureName(String str, int i) {
        return Configure.VOTE_FILE_METE + str + "_" + i;
    }

    public static boolean isVoteItemPictureExist(String str, int i) {
        return new File(getVoteItemPictureName(str, i)).exists();
    }
}
