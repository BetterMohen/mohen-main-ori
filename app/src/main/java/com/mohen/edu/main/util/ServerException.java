package com.mohen.edu.main.util;

import android.content.res.Resources;
import com.mohen.edu.main.R;
import com.mohen.edu.main.response.UserInfo;

/* JADX INFO: loaded from: classes2.dex */
public class ServerException {
    public static final String VALIDITY = "validity";

    public static String checkUserInfoValidity(Resources resources, UserInfo userInfo) {
        if (userInfo.getUserGrade() == null) {
            return resources.getString(R.string.exception_userinfo_grade);
        }
        if (userInfo.getUserName() == null) {
            return resources.getString(R.string.exception_userinfo_name);
        }
        if (userInfo.getUserNumber() == null) {
            return resources.getString(R.string.exception_userinfo_num);
        }
        if (userInfo.getUserIcon() == null) {
            return resources.getString(R.string.exception_userinfo_photo);
        }
        return userInfo.getUserKey() == null ? resources.getString(R.string.exception_userinfo_key) : VALIDITY;
    }
}
