package com.mohen.practice.utils;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.mohen.practice.MyApplication;
import com.mohen.practice.cfg.Config;
import com.mohen.practice.http.MoHenHttpClient;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.http.Header;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class TimeUtils {
    public static final int MSG_CIRCLE = 0;
    public static final int MSG_GET_TIME_FAIL = 2;
    public static final int MSG_GET_TIME_SUCCESS = 1;
    private SyncTimeCallback mCallback;
    private Handler mHandler = new Handler() { // from class: com.mohen.practice.utils.TimeUtils.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (msg.what == 0) {
                Message message = new Message();
                message.what = 0;
                message.obj = msg.obj;
                sendMessageDelayed(message, 1000L);
                TimeUtils.this.checkCircle((DateBean) msg.obj);
                return;
            }
            if (msg.what == 1) {
                if (TimeUtils.this.mCallback != null) {
                    TimeUtils.this.mCallback.syncSuccess((String) msg.obj);
                }
            } else {
                if (msg.what != 2 || TimeUtils.this.mCallback == null) {
                    return;
                }
                TimeUtils.this.mCallback.syncFail((String) msg.obj);
            }
        }
    };
    private TimeCircleCallback mTimeCircleCallback;

    public interface SyncTimeCallback {
        void syncFail(String reason);

        void syncSuccess(String time);
    }

    public interface TimeCircleCallback {
        void timeCircleInfo(String now, String end);

        void timeEnd();
    }

    public void setSyncTimeCallback(SyncTimeCallback mCallback) {
        this.mCallback = mCallback;
    }

    public void setTimeCircleCallback(TimeCircleCallback mTimeCircleCallback) {
        this.mTimeCircleCallback = mTimeCircleCallback;
    }

    public void syncServerTime() {
        RequestParams requestParams = new RequestParams();
        requestParams.add("cmd", "School");
        requestParams.add("mode", "getTime");
        requestParams.add("key", MyApplication.getUserKey());
        requestParams.add("rid", Config.getRandomString());
        MoHenHttpClient.get(MyApplication.getUrlHeader(), requestParams, new AsyncHttpResponseHandler() { // from class: com.mohen.practice.utils.TimeUtils.2
            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onProgress(int bytesWritten, int totalSize) {
                super.onProgress(bytesWritten, totalSize);
                int i = (bytesWritten * 100) / totalSize;
            }

            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onStart() {
                super.onStart();
            }

            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onFinish() {
                super.onFinish();
            }

            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                super.onSuccess(statusCode, headers, responseBody);
                Log.d("johnson", "syncTime success " + TimeUtils.this.mCallback);
                try {
                    String string = new JSONObject(new String(responseBody)).getString("data");
                    if (TimeUtils.this.mCallback != null) {
                        TimeUtils.this.mCallback.syncSuccess(string);
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                super.onFailure(statusCode, headers, responseBody, error);
                Log.d("johnson", "sync time fail " + TimeUtils.this.mCallback);
                if (TimeUtils.this.mCallback != null) {
                    TimeUtils.this.mCallback.syncFail(error.getMessage());
                }
            }
        });
    }

    public void syncTime() {
        try {
            RequestParams requestParams = new RequestParams();
            requestParams.add("cmd", "School");
            requestParams.add("mode", "getTime");
            requestParams.add("key", MyApplication.getUserKey());
            requestParams.add("rid", Config.getRandomString());
            String str = MyApplication.getUrlHeader() + "?" + requestParams.toString();
            Log.d("johnson", "getUrl is " + str);
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.connect();
            Log.d("johnson", "urlConnection response " + httpURLConnection.getResponseCode());
            if (httpURLConnection.getResponseCode() == 200) {
                InputStream inputStream = httpURLConnection.getInputStream();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb.append(line);
                    } else {
                        inputStream.close();
                        bufferedReader.close();
                        httpURLConnection.disconnect();
                        String string = new JSONObject(sb.toString()).getString("data");
                        Log.d("johnson", "sync time result is " + sb.toString());
                        Message message = new Message();
                        message.what = 1;
                        message.obj = string;
                        this.mHandler.sendMessage(message);
                        return;
                    }
                }
            } else {
                Message message2 = new Message();
                message2.what = 2;
                message2.obj = "connection response error";
                this.mHandler.sendMessage(message2);
            }
        } catch (Exception e) {
            e.printStackTrace();
            Message message3 = new Message();
            message3.what = 2;
            message3.obj = e.getMessage();
            this.mHandler.sendMessage(message3);
        }
    }

    public boolean isGotTime(String curTime, String startTime) {
        try {
            return DateUtil.serverTimeToDate(curTime).getTime() >= new SimpleDateFormat("yyyy/MM/dd HH:mm:ss").parse(startTime).getTime();
        } catch (ParseException e) {
            e.printStackTrace();
            return true;
        }
    }

    public boolean isExceedTime(String curTime, String limitTime) {
        try {
            return DateUtil.serverTimeToDate(curTime).getTime() > new SimpleDateFormat("yyyy/MM/dd HH:mm:ss").parse(limitTime).getTime();
        } catch (ParseException e) {
            e.printStackTrace();
            return false;
        }
    }

    public String getSetStartTime(String practiceInfo) {
        try {
            String string = new JSONObject(practiceInfo).getJSONObject("examInfo").getString("time");
            return (string == null || string.equalsIgnoreCase("")) ? "" : new JSONObject(string).getString("startTime");
        } catch (Exception unused) {
        }
    }

    public String getSetLimitTime(String practiceInfo) {
        try {
            String string = new JSONObject(practiceInfo).getJSONObject("examInfo").getString("time");
            return (string == null || string.equalsIgnoreCase("")) ? "" : new JSONObject(string).getString("endTime");
        } catch (Exception unused) {
        }
    }

    public void circleTime(String curTime, String limitTime) {
        Log.d("johnson", "circle time");
        try {
            DateBean dateBean = new DateBean(DateUtil.serverTimeToDate(curTime), new SimpleDateFormat("yyyy/MM/dd HH:mm:ss").parse(limitTime));
            Message message = new Message();
            message.obj = dateBean;
            message.what = 0;
            this.mHandler.sendMessageDelayed(message, 1000L);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public void removeCircle() {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeMessages(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkCircle(DateBean mDateBean) {
        TimeCircleCallback timeCircleCallback;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date curTime = mDateBean.getCurTime();
        Date limitTime = mDateBean.getLimitTime();
        curTime.setTime(curTime.getTime() + 1000);
        TimeCircleCallback timeCircleCallback2 = this.mTimeCircleCallback;
        if (timeCircleCallback2 != null) {
            timeCircleCallback2.timeCircleInfo(simpleDateFormat.format(curTime), simpleDateFormat.format(limitTime));
        }
        if (curTime.getTime() <= limitTime.getTime() || (timeCircleCallback = this.mTimeCircleCallback) == null) {
            return;
        }
        timeCircleCallback.timeEnd();
        removeCircle();
    }

    class DateBean {
        private Date curTime;
        private Date limitTime;

        public DateBean(Date curTime, Date limitTime) {
            this.curTime = curTime;
            this.limitTime = limitTime;
        }

        public Date getCurTime() {
            return this.curTime;
        }

        public void setCurTime(Date curTime) {
            this.curTime = curTime;
        }

        public Date getLimitTime() {
            return this.limitTime;
        }

        public void setLimitTime(Date limitTime) {
            this.limitTime = limitTime;
        }
    }
}
