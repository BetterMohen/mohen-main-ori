package com.mohen.edu.main.command;

import android.content.Context;
import com.mohen.edu.main.response.UserInfo;

/* JADX INFO: loaded from: classes.dex */
public interface MoHenCommandInterface {
    boolean close(Context context);

    boolean open(Context context);

    boolean open(Context context, UserInfo userInfo);
}
