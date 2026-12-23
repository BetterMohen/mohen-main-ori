package com.mohen.practice.entity;

import android.provider.BaseColumns;

/* JADX INFO: loaded from: classes2.dex */
public class PracticeTimeEntity implements BaseColumns {
    public static final String CREATE_TABLE = "create table if not exists practice_time(user_id text,practice_id text,limitTime integer,start text);";
    public static final String TABLE_NAME = "practice_time";
    public static final int TYPE_LIMIT_BY_END_TIME = 1;
    public static final int TYPE_LIMIT_BY_SPEND_TIME = 0;
    public static final String _LIMIT = "limitTime";
    public static final String _PRACTICE_ID = "practice_id";
    public static final String _START = "start";
    public static final String _USER_ID = "user_id";
    private int limit;
    private String practiceId;
    private String start;
    private String userId;

    public String getPracticeId() {
        return this.practiceId;
    }

    public int getLimit() {
        return this.limit;
    }

    public String getStart() {
        return this.start;
    }

    public void setPracticeId(String practiceId) {
        this.practiceId = practiceId;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public void setStart(String start) {
        this.start = start;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
