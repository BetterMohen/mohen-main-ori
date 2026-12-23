package com.mohen.practice.entity;

import android.provider.BaseColumns;

/* JADX INFO: loaded from: classes2.dex */
public class PracticeLimitTimeEntity implements BaseColumns {
    public static final String CREATE_TABLE = "create table if not exists practice_limit_time(user_id text,practice_id text,type integer,limitTime integer,limitStartTime text,limitEndTime text,start text,server_start text);";
    public static final String TABLE_NAME = "practice_limit_time";
    public static final int TYPE_LIMIT_BY_END_TIME = 1;
    public static final int TYPE_LIMIT_BY_SPEND_TIME = 0;
    public static final int TYPE_NOT_LIMIT_TIME = -1;
    public static final String _LIMIT = "limitTime";
    public static final String _LIMIT_END_TIME = "limitEndTime";
    public static final String _LIMIT_START_TIME = "limitStartTime";
    public static final String _PRACTICE_ID = "practice_id";
    public static final String _SERVER_START = "server_start";
    public static final String _START = "start";
    public static final String _TYPE = "type";
    public static final String _USER_ID = "user_id";
    private int limit;
    private String limitEnd;
    private String limitStart;
    private String practiceId;
    private String serverStart;
    private String start;
    private int type;
    private String userId;

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPracticeId() {
        return this.practiceId;
    }

    public void setPracticeId(String practiceId) {
        this.practiceId = practiceId;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public int getLimit() {
        return this.limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getLimitStart() {
        return this.limitStart;
    }

    public void setLimitStart(String limitStart) {
        this.limitStart = limitStart;
    }

    public String getLimitEnd() {
        return this.limitEnd;
    }

    public void setLimitEnd(String limitEnd) {
        this.limitEnd = limitEnd;
    }

    public String getStart() {
        return this.start;
    }

    public void setStart(String start) {
        this.start = start;
    }

    public String getServerStart() {
        return this.serverStart;
    }

    public void setServerStart(String serverStart) {
        this.serverStart = serverStart;
    }
}
