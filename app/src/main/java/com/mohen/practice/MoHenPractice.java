package com.mohen.practice;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import com.downloader.Error;
import com.downloader.OnDownloadListener;
import com.downloader.OnProgressListener;
import com.downloader.PRDownloader;
import com.downloader.Progress;
import com.itextpdf.text.pdf.PRStream;
import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.parser.PdfImageObject;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ServerConfigInfo;
import com.mohen.ink.InkView;
import com.mohen.practice.activity.BaseAppcompatActivity;
import com.mohen.practice.activity.OldNewPracticeActivity;
import com.mohen.practice.activity.PracticeDetailActivity;
import com.mohen.practice.activity.PracticeMainActivity;
import com.mohen.practice.cfg.Config;
import com.mohen.practice.cfg.PracticeHelper;
import com.mohen.practice.entity.AttachArea;
import com.mohen.practice.entity.AttachEntity;
import com.mohen.practice.entity.NameObj;
import com.mohen.practice.entity.OCRExam;
import com.mohen.practice.entity.OCRTi;
import com.mohen.practice.entity.ORect;
import com.mohen.practice.entity.OTiRectInfo;
import com.mohen.practice.entity.PaperCorrectQuestionUnit;
import com.mohen.practice.entity.PaperCorrectRectUnit;
import com.mohen.practice.entity.PrintTiRectUnit;
import com.mohen.practice.entity.PrintTiUnit;
import com.mohen.practice.entity.TiArea;
import com.mohen.practice.http.MoHenHttpClient;
import com.mohen.practice.rich.RichFile;
import com.mohen.practice.utils.BitmapUtil;
import com.mohen.practice.utils.DebugUtils;
import com.mohen.practice.utils.FileUtil;
import com.mohen.practice.utils.JsonUtil;
import com.mohen.practice.utils.MD5Utils;
import com.mohen.practice.utils.TimeUtils;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.http.Header;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class MoHenPractice {
    public static final String KEY_ID = "id";
    public static final String KEY_TEST_TYPE = "test_type";
    public static final String KEY_TYPE = "type";
    public static final int MSG_CUT_RECT_BACKGROUND_FAIL = 10;
    public static final int MSG_CUT_RECT_BACKGROUND_SUCCESS = 9;
    public static final int MSG_DOWNLOAD_PDF_FAIL = 12;
    public static final int MSG_DOWNLOAD_PREPARE_ANSWER_FAIL = 13;
    public static final int MSG_DOWNLOAD_SUBMIT_ANSWER_FAIL = 14;
    public static final int MSG_PARSER_BEGIN = 2;
    public static final int MSG_PARSER_OVER = 11;
    public static final int MSG_PARSER_PDF_FAIL = 1;
    public static final int MSG_PARSER_PDF_PICTURE_FAIL = 6;
    public static final int MSG_PARSER_PDF_PICTURE_SUCCESS = 5;
    public static final int MSG_PARSER_PDF_SUCCESS = 0;
    public static final int MSG_PARSER_PRACTICE_INFO_FAIL = 4;
    public static final int MSG_PARSER_PRACTICE_INFO_SUCCESS = 3;
    public static final int MSG_RESET_PICTURE_FAIL = 8;
    public static final int MSG_RESET_PICTURE_SUCCESS = 7;
    public static final int TYPE_DOWNLOAD_ANSWER_FILE = 1;
    public static final int TYPE_DOWNLOAD_PDF = 0;
    public static final int TYPE_DOWNLOAD_SUBMIT_ANSWER = 2;
    public static final int TYPE_HOMEWORK = 0;
    public static final int TYPE_SUITANG_HUGAI = 3;
    public static final int TYPE_SUITANG_LIST = 1;
    public static final int TYPE_SUITANG_SINGLE = 2;
    private static MoHenPractice instance = null;
    private static OCRExam mExam = null;
    private static String md5 = null;
    private static String richFileInfo = null;
    private static boolean stop = false;
    private Context mContext;
    private DownloadCallback mDownloadCallback;
    private GetPracticeInfoCallback mGetPracticeCallback;
    private ParserCallback mParserCallback;
    private PracticeTimeCallback mPracticeTimeCallback;
    private ProgressDialogCallback mProgressCallback;
    private RequestMoreTestCallback mRequestCallback;
    private PracticeShowPenSettingsCallback mShowPenSettingsCallback;
    private SubmitSuccessCallback mSubmitCallback;
    private TimeUtils mTimeUtils;
    private String practiceInfo;
    private String schoolName;
    private String userId;
    private String userKey;
    private String userName;
    private static List<Bitmap> bitmaps = new ArrayList();
    private static BaseAppcompatActivity mInstance = null;
    public static boolean isOpen = false;
    public static PracticeDetailActivity curPractice = null;
    private boolean useFingerWrite = false;
    private String urlHeader = Configure.LIVE_RELEASE_URL;
    private String cdnUrlHeader = Configure.CDN_DOWNLOAD_URL;
    private String practiceTitle = "墨痕练习册";
    private int answerIndex = 0;
    private Handler mHanler = new Handler() { // from class: com.mohen.practice.MoHenPractice.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            switch (msg.what) {
                case 0:
                    if (MoHenPractice.this.mParserCallback != null) {
                        MoHenPractice.this.mParserCallback.parserPDFSuccess();
                    }
                    if (MoHenPractice.this.mProgressCallback != null) {
                        MoHenPractice.this.mProgressCallback.setMessage(MoHenPractice.this.getmContext().getString(R.string.opening_practice_parser_practice_info));
                    }
                    break;
                case 1:
                    if (MoHenPractice.this.mParserCallback != null) {
                        MoHenPractice.this.mParserCallback.parserPDFFail((String) msg.obj);
                    }
                    break;
                case 2:
                    if (MoHenPractice.this.mProgressCallback != null) {
                        MoHenPractice.this.mProgressCallback.setMessage(MoHenPractice.this.getmContext().getString(R.string.opening_practice_parser_pdf));
                    }
                    break;
                case 3:
                    if (MoHenPractice.this.mParserCallback != null) {
                        MoHenPractice.this.mParserCallback.parserPracticeInfoFromPDFSuccess();
                    }
                    if (MoHenPractice.this.mProgressCallback != null) {
                        MoHenPractice.this.mProgressCallback.setMessage(MoHenPractice.this.getmContext().getString(R.string.opening_practice_parser_picture));
                    }
                    break;
                case 4:
                    if (MoHenPractice.this.mParserCallback != null) {
                        MoHenPractice.this.mParserCallback.parserPracticeInfoFromPDFFail((String) msg.obj);
                    }
                    break;
                case 5:
                    if (MoHenPractice.this.mParserCallback != null) {
                        MoHenPractice.this.mParserCallback.parserPDFPictureSuccess();
                    }
                    if (MoHenPractice.this.mProgressCallback != null) {
                        MoHenPractice.this.mProgressCallback.setMessage(MoHenPractice.this.getmContext().getString(R.string.opening_practice_reset_picture));
                    }
                    break;
                case 6:
                    if (MoHenPractice.this.mParserCallback != null) {
                        MoHenPractice.this.mParserCallback.parserPDFPictureFail((String) msg.obj);
                    }
                    break;
                case 7:
                    if (MoHenPractice.this.mParserCallback != null) {
                        MoHenPractice.this.mParserCallback.resetPictureSuccess();
                    }
                    if (MoHenPractice.this.mProgressCallback != null) {
                        MoHenPractice.this.mProgressCallback.setMessage(MoHenPractice.this.getmContext().getString(R.string.opening_practice_cut_background));
                    }
                    break;
                case 8:
                    if (MoHenPractice.this.mParserCallback != null) {
                        MoHenPractice.this.mParserCallback.resetPictureFail((String) msg.obj);
                    }
                    break;
                case 9:
                    if (MoHenPractice.this.mParserCallback != null) {
                        MoHenPractice.this.mParserCallback.cutRectBackgroundSuccess();
                    }
                    break;
                case 10:
                    if (MoHenPractice.this.mParserCallback != null) {
                        MoHenPractice.this.mParserCallback.cutRectBackgroundFail((String) msg.obj);
                    }
                    break;
                case 11:
                    if (MoHenPractice.this.mParserCallback != null) {
                        MoHenPractice.this.mParserCallback.parserOver();
                    }
                    if (MoHenPractice.this.mProgressCallback != null) {
                        MoHenPractice.this.mProgressCallback.dialogDismiss();
                    }
                    MoHenPractice.this.showPractice();
                    break;
                case 12:
                    if (MoHenPractice.this.mProgressCallback != null) {
                        MoHenPractice.this.mProgressCallback.setMessage((String) msg.obj);
                    }
                    break;
            }
        }
    };
    BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.practice.MoHenPractice.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().toString().equalsIgnoreCase(PracticeMainActivity.BROADCAST_SUBMIT_SUCCESS_ACTION)) {
                if (MoHenPractice.this.mSubmitCallback != null) {
                    MoHenPractice.this.mSubmitCallback.submitSuccess(intent.getStringExtra("id"), intent.getStringExtra(ServerConfigInfo.CONFIG_DESC));
                }
            } else if (intent.getAction().toString().equalsIgnoreCase(PracticeMainActivity.BROADCAST_REQUEST_MORE_TEST)) {
                String stringExtra = intent.getStringExtra("knowledge");
                if (MoHenPractice.this.mRequestCallback != null) {
                    MoHenPractice.this.mRequestCallback.executeRequest(stringExtra);
                }
            }
        }
    };

    public interface DownloadCallback {
        void downloadFail(String message);

        void downloadPrepareAnswerFileFail(int index, String message);

        void downloadPrepareAnswerFileProgress(int index, int progress);

        void downloadPrepareAnswerFileSuccess(int index, String path);

        void downloadProgress(int progress);

        void downloadSubmitAnswerFileFail(String message);

        void downloadSubmitAnswerFileProgress(int progress);

        void downloadSubmitAnswerFileSuccess(String path);

        void downloadSuccess(String path);
    }

    public interface GetPracticeInfoCallback {
        void getPracticeFail(String message);

        void getPracticeProgress(int progress);

        void getPracticeSuccess(String json);
    }

    public interface ParserCallback {
        void cutRectBackgroundFail(String message);

        void cutRectBackgroundSuccess();

        void parserOver();

        void parserPDFFail(String message);

        void parserPDFPictureFail(String message);

        void parserPDFPictureSuccess();

        void parserPDFSuccess();

        void parserPracticeInfoFromPDFFail(String message);

        void parserPracticeInfoFromPDFSuccess();

        void resetPictureFail(String message);

        void resetPictureSuccess();
    }

    public interface PracticeShowPenSettingsCallback {
        void callShowPenSettings(View view, InkView mInkView);

        void onPause();
    }

    public interface PracticeTimeCallback {
        void openForbidForNotArriveTime();

        void syncServerTimeFail(String reason);
    }

    public interface ProgressDialogCallback {
        void dialogDismiss();

        void setMessage(String message);
    }

    public interface RequestMoreTestCallback {
        void executeRequest(String knowledge);
    }

    public interface SubmitSuccessCallback {
        void submitSuccess(String id, String comment);
    }

    static /* synthetic */ int access$2108(MoHenPractice moHenPractice) {
        int i = moHenPractice.answerIndex;
        moHenPractice.answerIndex = i + 1;
        return i;
    }

    public static MoHenPractice me() {
        return instance;
    }

    public static MoHenPractice init(Context mContext, int from, String userKey, String userId, int uiMode, int deviceStyle, boolean hideCorrect, boolean isOld, boolean isHang) {
        if (instance == null) {
            instance = new MoHenPractice();
        }
        Log.d("johnson", "MohenPractice init " + deviceStyle);
        instance.setmContext(mContext);
        instance.setUserKey(userKey);
        instance.setUserId(userId);
        instance.initTimeUtils();
        MyApplication.setFrom(from);
        MyApplication.setUseContext(mContext);
        MyApplication.setUserKey(userKey);
        MyApplication.setUserId(userId);
        MyApplication.setUiMode(uiMode);
        MyApplication.setDeviceStyle(deviceStyle);
        MyApplication.setIsOld(isOld);
        MyApplication.setIsHang(isHang);
        Log.d("johnson", "hideCorrect is " + hideCorrect);
        MyApplication.setHideCorrect(hideCorrect);
        instance.initAnswerIndex();
        return instance;
    }

    public static MoHenPractice init(Context mContext, String debugUrl, String baseUrl, String userKey, String userId, String userName, String schoolName, int deviceStyle, boolean userFingerWrite, boolean isOld, boolean isHang) {
        if (instance == null) {
            instance = new MoHenPractice();
        }
        Log.d("johnson", "MohenPractice init " + deviceStyle);
        instance.setmContext(mContext);
        MyApplication.setDebugUrl(debugUrl);
        MyApplication.setBaseUrl(baseUrl);
        MyApplication.setUserKey(userKey);
        MyApplication.setUserId(userId);
        MyApplication.setUserName(userName);
        MyApplication.setSchoolName(schoolName);
        MyApplication.setDeviceStyle(deviceStyle);
        MyApplication.setUseFingerWrite(userFingerWrite);
        MyApplication.setIsOld(isOld);
        MyApplication.setIsHang(isHang);
        return instance;
    }

    public static void updateBaseUrl(String baseUrl) {
        MyApplication.setBaseUrl(baseUrl);
    }

    public static MoHenPractice setDomain(String domain) {
        if (instance == null) {
            instance = new MoHenPractice();
        }
        MyApplication.setDomin(domain);
        return instance;
    }

    public static MoHenPractice setSchoolName(String name) {
        if (instance == null) {
            instance = new MoHenPractice();
        }
        MyApplication.setSchoolName(name);
        return instance;
    }

    public static MoHenPractice setUserName(String name) {
        if (instance == null) {
            instance = new MoHenPractice();
        }
        MyApplication.setUserName(name);
        return instance;
    }

    public MoHenPractice setHeader(String urlHeader) {
        if (instance == null) {
            instance = new MoHenPractice();
        }
        instance.setUrlHeader(urlHeader);
        MyApplication.setUrlHeader(urlHeader);
        return instance;
    }

    public MoHenPractice setCdnHeader(String cdnHeader) {
        if (instance == null) {
            instance = new MoHenPractice();
        }
        instance.setCdnUrlHearder(cdnHeader);
        MyApplication.setCdnUrlHeader(this.cdnUrlHeader);
        return instance;
    }

    public MoHenPractice setTitle(String practiceTitle) {
        if (instance == null) {
            instance = new MoHenPractice();
        }
        if (practiceTitle.equalsIgnoreCase("debug")) {
            DebugUtils.copyAnswerToSdcard(this.mContext);
        }
        instance.setPracticeTitle(practiceTitle);
        MyApplication.setPracticeTitle(practiceTitle);
        return instance;
    }

    public MoHenPractice setFingerWrite(boolean yes) {
        if (instance == null) {
            instance = new MoHenPractice();
        }
        instance.setUseFingerWrite(yes);
        MyApplication.setUseFingerWrite(yes);
        return instance;
    }

    public void setSubmitCallback(SubmitSuccessCallback mCallback) {
        this.mSubmitCallback = mCallback;
    }

    public void setRequestCallback(RequestMoreTestCallback mCallback) {
        this.mRequestCallback = mCallback;
    }

    public void setProgressDialogCallback(ProgressDialogCallback mProgressCallback) {
        this.mProgressCallback = mProgressCallback;
    }

    public void setPracticeTimeCallback(PracticeTimeCallback mPracticeTimeCallback) {
        this.mPracticeTimeCallback = mPracticeTimeCallback;
    }

    public void setPracticeShowPenSettingsCallback(PracticeShowPenSettingsCallback mShowPenSettingsCallback) {
        this.mShowPenSettingsCallback = mShowPenSettingsCallback;
    }

    public void listenSubmitResult() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(PracticeMainActivity.BROADCAST_SUBMIT_SUCCESS_ACTION);
        intentFilter.addAction(PracticeMainActivity.BROADCAST_REQUEST_MORE_TEST);
        this.mContext.registerReceiver(this.mReceiver, intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPractice() {
        try {
            Intent intent = new Intent();
            intent.setFlags(268435456);
            intent.setClass(getmContext(), PracticeDetailActivity.class);
            intent.putExtra("info", getPracticeInfo());
            getmContext().startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initAnswerIndex() {
        this.answerIndex = 0;
    }

    public void setGetPracticeCallback(GetPracticeInfoCallback mCallback) {
        this.mGetPracticeCallback = mCallback;
    }

    public void setDownloadCallback(DownloadCallback mCallback) {
        this.mDownloadCallback = mCallback;
    }

    public void setParserCallback(ParserCallback mCallback) {
        this.mParserCallback = mCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context getmContext() {
        return this.mContext;
    }

    private void setmContext(Context mContext) {
        this.mContext = mContext;
    }

    private void setUserKey(String userKey) {
        this.userKey = userKey;
    }

    private void setUserId(String userId) {
        this.userId = userId;
    }

    private String getUserKey() {
        return this.userKey;
    }

    private String getUserId() {
        return this.userId;
    }

    private String getUrlHeader() {
        return this.urlHeader;
    }

    private void setUrlHeader(String urlHeader) {
        this.urlHeader = urlHeader;
    }

    private void setCdnUrlHearder(String cdnHeader) {
        this.cdnUrlHeader = cdnHeader;
    }

    private String getCdnUrlHeader() {
        return this.cdnUrlHeader;
    }

    private String getPracticeTitle() {
        return this.practiceTitle;
    }

    private void setPracticeTitle(String title) {
        this.practiceTitle = title;
    }

    public boolean isUseFingerWrite() {
        return this.useFingerWrite;
    }

    public void setUseFingerWrite(boolean useFingerWrite) {
        this.useFingerWrite = useFingerWrite;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isStop() {
        return stop;
    }

    public static void setStop(boolean stop2) {
        stop = stop2;
    }

    public static String getMd5() {
        return md5;
    }

    private static void setMd5(String setMd5) {
        md5 = setMd5;
    }

    public static List<Bitmap> getBitmaps() {
        return bitmaps;
    }

    public static OCRExam getmExam() {
        return mExam;
    }

    public static void setmExam(OCRExam mExam2) {
        mExam = mExam2;
    }

    public String getPracticeInfo() {
        return this.practiceInfo;
    }

    public void setPracticeInfo(String practiceInfo) {
        this.practiceInfo = practiceInfo;
    }

    public static String getRichFileInfo() {
        return richFileInfo;
    }

    public static void setRichFileInfo(String richFileInfo2) {
        richFileInfo = richFileInfo2;
    }

    private void initTimeUtils() {
        this.mTimeUtils = new TimeUtils();
    }

    public static BaseAppcompatActivity getPracticeActivity() {
        return mInstance;
    }

    public static void recordPracticeActivity(BaseAppcompatActivity mInstance2) {
        mInstance = mInstance2;
    }

    private void checkExistPractice() {
        BaseAppcompatActivity baseAppcompatActivity = mInstance;
        if (baseAppcompatActivity != null) {
            baseAppcompatActivity.finish();
        }
    }

    public void startNewPractice(boolean isLittleTest) {
        checkExistPractice();
        Log.d("johnson", "start new practice");
        Intent intent = new Intent(getmContext(), (Class<?>) OldNewPracticeActivity.class);
        intent.putExtra("type", 0);
        intent.putExtra(KEY_TEST_TYPE, isLittleTest);
        getmContext().startActivity(intent);
    }

    public void startSuiTangList() {
        checkExistPractice();
        Log.d("johnson", "start suitang list");
        Intent intent = new Intent(getmContext(), (Class<?>) OldNewPracticeActivity.class);
        intent.putExtra("type", 1);
        getmContext().startActivity(intent);
    }

    public void startSuiTangSingle(String id) {
        checkExistPractice();
        Intent intent = new Intent(getmContext(), (Class<?>) OldNewPracticeActivity.class);
        intent.putExtra("type", 2);
        intent.putExtra("id", id);
        getmContext().startActivity(intent);
    }

    public void startSuiTangHuGai(String id) {
        checkExistPractice();
        Intent intent = new Intent(getmContext(), (Class<?>) OldNewPracticeActivity.class);
        intent.putExtra("type", 3);
        intent.putExtra("id", id);
        getmContext().startActivity(intent);
    }

    public void downloadPDFById(String id) {
        ProgressDialogCallback progressDialogCallback = this.mProgressCallback;
        if (progressDialogCallback != null) {
            progressDialogCallback.setMessage(getmContext().getString(R.string.opening_pracitce_get_practice_info));
        }
        RequestParams requestParams = new RequestParams();
        if (MyApplication.getFrom() == 0) {
            requestParams.add("cmd", "ClassSpace");
        } else {
            requestParams.add("cmd", "Space");
        }
        requestParams.add("mode", "getMyDoc");
        requestParams.add("id", id);
        requestParams.add("key", getUserKey());
        MoHenHttpClient.get(getUrlHeader(), requestParams, new AsyncHttpResponseHandler() { // from class: com.mohen.practice.MoHenPractice.3
            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onProgress(int bytesWritten, int totalSize) {
                super.onProgress(bytesWritten, totalSize);
                int i = (bytesWritten * 100) / totalSize;
                if (MoHenPractice.this.mGetPracticeCallback != null) {
                    MoHenPractice.this.mGetPracticeCallback.getPracticeProgress(i);
                }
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
                try {
                    JSONObject jSONObject = new JSONObject(new String(responseBody));
                    if (jSONObject.getInt("result") != 0) {
                        if (MoHenPractice.this.mGetPracticeCallback != null) {
                            MoHenPractice.this.mGetPracticeCallback.getPracticeFail(jSONObject.getString("data"));
                        }
                        Toast.makeText(MoHenPractice.this.mContext, "试题已经删除，无法打开", 0).show();
                        if (MoHenPractice.this.mProgressCallback != null) {
                            MoHenPractice.this.mProgressCallback.dialogDismiss();
                            return;
                        }
                        return;
                    }
                    String string = jSONObject.getString("data");
                    if (MoHenPractice.this.mGetPracticeCallback != null) {
                        MoHenPractice.this.mGetPracticeCallback.getPracticeSuccess(string);
                    }
                    MoHenPractice.this.downloadPDFByInfo(string);
                    MoHenPractice.this.setPracticeInfo(string);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                super.onFailure(statusCode, headers, responseBody, error);
                if (MoHenPractice.this.mGetPracticeCallback != null) {
                    MoHenPractice.this.mGetPracticeCallback.getPracticeFail(error.getMessage());
                }
            }
        });
    }

    public void downloadPDFByInfo(String json) {
        setPracticeInfo(json);
        ProgressDialogCallback progressDialogCallback = this.mProgressCallback;
        if (progressDialogCallback != null) {
            progressDialogCallback.setMessage(getmContext().getString(R.string.opening_practice_download_pdf));
        }
        File file = new File(PracticeHelper.PRACTICE_METE + PracticeHelper.getExerisePDFName(json));
        String exeriseMD5 = PracticeHelper.getExeriseMD5(json);
        if (file.exists()) {
            if (new MD5Utils().getFileMD5(file.getPath()).equalsIgnoreCase(exeriseMD5)) {
                DownloadCallback downloadCallback = this.mDownloadCallback;
                if (downloadCallback != null) {
                    downloadCallback.downloadSuccess(file.getPath());
                }
                downloadPrepareAnswerFile(json);
                return;
            }
            executeDownload(getPracticeFileCDNUrl(PracticeHelper.getExeriseFid(json)), PracticeHelper.PRACTICE_METE, PracticeHelper.getExerisePDFName(json), 0, 0, json);
            return;
        }
        executeDownload(getPracticeFileCDNUrl(PracticeHelper.getExeriseFid(json)), PracticeHelper.PRACTICE_METE, PracticeHelper.getExerisePDFName(json), 0, 0, json);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadPrepareAnswerFile(String json) {
        List<PaperCorrectRectUnit> needDownloadPrepareAnswerFile = getNeedDownloadPrepareAnswerFile(PracticeHelper.parserSupportRightAnswer(json, ""));
        if (needDownloadPrepareAnswerFile.size() == 0) {
            downloadSubmitAnswerFile(json);
            return;
        }
        ProgressDialogCallback progressDialogCallback = this.mProgressCallback;
        if (progressDialogCallback != null) {
            progressDialogCallback.setMessage(getmContext().getString(R.string.opening_practice_download_prepare_answer));
        }
        String practiceFileCDNUrl = getPracticeFileCDNUrl(needDownloadPrepareAnswerFile.get(this.answerIndex).getFid());
        String md6 = needDownloadPrepareAnswerFile.get(this.answerIndex).getMd5();
        String prepareAnswerFilePath = PracticeHelper.getPrepareAnswerFilePath(needDownloadPrepareAnswerFile.get(this.answerIndex).getId(), needDownloadPrepareAnswerFile.get(this.answerIndex).getRectId(), needDownloadPrepareAnswerFile.get(this.answerIndex).getSid(), json);
        File file = new File(PracticeHelper.PRACTICE_METE + prepareAnswerFilePath);
        if (file.exists()) {
            if (new MD5Utils().getFileMD5(file.getPath()).equalsIgnoreCase(md6)) {
                int i = this.answerIndex + 1;
                this.answerIndex = i;
                if (i == needDownloadPrepareAnswerFile.size()) {
                    downloadSubmitAnswerFile(json);
                    return;
                } else {
                    downloadPrepareAnswerFile(json);
                    return;
                }
            }
            executeDownload(practiceFileCDNUrl, PracticeHelper.PRACTICE_METE, prepareAnswerFilePath, 1, needDownloadPrepareAnswerFile.size(), json);
            return;
        }
        executeDownload(practiceFileCDNUrl, PracticeHelper.PRACTICE_METE, prepareAnswerFilePath, 1, needDownloadPrepareAnswerFile.size(), json);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadSubmitAnswerFile(String json) {
        if (PracticeHelper.isSubmitPractice(json)) {
            ProgressDialogCallback progressDialogCallback = this.mProgressCallback;
            if (progressDialogCallback != null) {
                progressDialogCallback.setMessage(getmContext().getString(R.string.opening_practice_download_submit_answer));
            }
            String practiceFileCDNUrl = getPracticeFileCDNUrl(PracticeHelper.getSubmitAnswerFileId(json));
            String submitAnswerFileMD5 = PracticeHelper.getSubmitAnswerFileMD5(json);
            String practiceTotalLocusPath = PracticeHelper.getPracticeTotalLocusPath(this.userId, json);
            File file = new File(PracticeHelper.PRACTICE_METE + practiceTotalLocusPath);
            if (file.exists()) {
                if (new MD5Utils().getFileMD5(file.getPath()).equalsIgnoreCase(submitAnswerFileMD5)) {
                    judgeTime(json);
                    return;
                } else {
                    executeDownload(practiceFileCDNUrl, PracticeHelper.PRACTICE_METE, practiceTotalLocusPath, 2, 0, json);
                    return;
                }
            }
            executeDownload(practiceFileCDNUrl, PracticeHelper.PRACTICE_METE, practiceTotalLocusPath, 2, 0, json);
            return;
        }
        judgeTime(json);
    }

    private void judgeTime(final String json) {
        final String setStartTime = this.mTimeUtils.getSetStartTime(this.practiceInfo);
        if (!setStartTime.equalsIgnoreCase("")) {
            this.mTimeUtils.setSyncTimeCallback(new TimeUtils.SyncTimeCallback() { // from class: com.mohen.practice.MoHenPractice.4
                @Override // com.mohen.practice.utils.TimeUtils.SyncTimeCallback
                public void syncFail(String reason) {
                    if (MoHenPractice.this.mPracticeTimeCallback != null) {
                        MoHenPractice.this.mPracticeTimeCallback.syncServerTimeFail(reason);
                    }
                }

                @Override // com.mohen.practice.utils.TimeUtils.SyncTimeCallback
                public void syncSuccess(String time) {
                    if (MoHenPractice.this.mTimeUtils.isGotTime(time, setStartTime)) {
                        MoHenPractice.this.parser(json);
                    } else if (MoHenPractice.this.mPracticeTimeCallback != null) {
                        MoHenPractice.this.mPracticeTimeCallback.openForbidForNotArriveTime();
                    }
                }
            });
            this.mTimeUtils.syncTime();
        } else {
            parser(json);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parser(final String json) {
        this.mHanler.sendEmptyMessage(2);
        new Thread(new Runnable() { // from class: com.mohen.practice.MoHenPractice.5
            @Override // java.lang.Runnable
            public void run() {
                String str = PracticeHelper.PRACTICE_METE + PracticeHelper.getExerisePDFName(json);
                if (MoHenPractice.isStop()) {
                    return;
                }
                byte[] bArr = MoHenPractice.this.parserPDFFile(str);
                if (MoHenPractice.isStop()) {
                    return;
                }
                String str2 = MoHenPractice.this.parserNewMotFile(bArr, PracticeHelper.SHEET_METE, json);
                if (MoHenPractice.isStop()) {
                    return;
                }
                MoHenPractice.this.parserPicInPDFFile(str, MoHenPractice.getMd5());
                if (MoHenPractice.isStop()) {
                    return;
                }
                OCRExam oCRExamDeserializeOCRExam = JsonUtil.deserializeOCRExam(MoHenPractice.this.getSheetDetailInfo(str2));
                MoHenPractice.setmExam(oCRExamDeserializeOCRExam);
                if (MoHenPractice.isStop()) {
                    return;
                }
                MoHenPractice.this.cutDetailImage(oCRExamDeserializeOCRExam, json);
                if (MoHenPractice.isStop()) {
                    return;
                }
                MoHenPractice.this.cutRectBackground(oCRExamDeserializeOCRExam, json);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] parserPDFFile(String path) {
        try {
            PdfReader pdfReader = new PdfReader(path);
            PdfObject pdfObject = pdfReader.getPdfObject(1);
            if (pdfObject instanceof PRStream) {
                if (PdfName.EMBEDDEDFILE.equals((PdfName) PdfReader.getPdfObject(((PdfDictionary) PdfReader.getPdfObject(pdfObject)).get(PdfName.TYPE)))) {
                    byte[] streamBytes = PdfReader.getStreamBytes((PRStream) pdfObject);
                    pdfReader.close();
                    this.mHanler.sendEmptyMessage(0);
                    return streamBytes;
                }
                pdfReader.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
            Message message = new Message();
            message.what = 1;
            message.obj = e.toString();
            this.mHanler.sendMessage(message);
        }
        Message message2 = new Message();
        message2.what = 1;
        message2.obj = "unknown exception";
        this.mHanler.sendMessage(message2);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parserPicInPDFFile(String path, String md6) {
        try {
            PdfReader pdfReader = new PdfReader(path);
            int numberOfPages = pdfReader.getNumberOfPages();
            int i = 0;
            for (int i2 = 2; i2 <= numberOfPages; i2++) {
                PdfDictionary pdfDictionary = (PdfDictionary) PdfReader.getPdfObject(((PdfDictionary) PdfReader.getPdfObject(pdfReader.getPageN(i2).get(PdfName.RESOURCES))).get(PdfName.XOBJECT));
                if (pdfDictionary != null) {
                    Iterator<PdfName> it = pdfDictionary.getKeys().iterator();
                    while (it.hasNext()) {
                        PdfObject pdfObject = pdfDictionary.get(it.next());
                        if (pdfObject.isIndirect()) {
                            if (PdfName.IMAGE.equals((PdfName) PdfReader.getPdfObject(((PdfDictionary) PdfReader.getPdfObject(pdfObject)).get(PdfName.SUBTYPE)))) {
                                PdfObject pdfObject2 = PdfReader.getPdfObject(pdfObject);
                                if (pdfObject2.isStream()) {
                                    FileUtil.saveByteToFile(new PdfImageObject((PRStream) pdfObject2).getImageAsBytes(), PracticeHelper.SHEET_METE + md6 + "_" + i + PracticeHelper.PAGE_FORMAT);
                                    i++;
                                }
                            }
                        }
                    }
                }
            }
            this.mHanler.sendEmptyMessage(5);
        } catch (Exception e) {
            e.printStackTrace();
            Message message = new Message();
            message.what = 6;
            message.obj = e.toString();
            this.mHanler.sendMessage(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String parserNewMotFile(byte[] data, String savePath, String json) {
        if (data == null) {
            Message message = new Message();
            message.what = 4;
            message.obj = "PDF文件不存在试卷信息";
            this.mHanler.sendMessage(message);
            return "";
        }
        bitmaps.clear();
        setMd5(MD5Utils.bytesToMD5(data));
        String strDecodePDFSheet = new RichFile().DecodePDFSheet(data, savePath, md5, json);
        setRichFileInfo(strDecodePDFSheet);
        FileUtil.saveByteToFile(strDecodePDFSheet.getBytes(), PracticeHelper.MOHEN + "result.txt");
        this.mHanler.sendEmptyMessage(3);
        return strDecodePDFSheet;
    }

    private String parserFile(String path, String savePath, String json) {
        bitmaps.clear();
        setMd5(new MD5Utils().getFileMD5(path));
        String strDecodePDFSheet = new RichFile().DecodePDFSheet(path, savePath, md5, json);
        FileUtil.saveByteToFile(strDecodePDFSheet.getBytes(), "/sdcard/mohen/result.txt");
        return strDecodePDFSheet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getSheetDetailInfo(String info) {
        String string = "";
        try {
            JSONArray jSONArray = new JSONArray(info);
            for (int i = 0; i < jSONArray.length(); i++) {
                if (jSONArray.getJSONObject(i).getString("name").equals("examInfo")) {
                    string = jSONArray.getJSONObject(i).getString("cfg");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        FileUtil.saveByteToFile(string.getBytes(), PracticeHelper.MOHEN + "info.txt");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cutDetailImage(OCRExam exam, String info) {
        try {
            bitmaps.clear();
            int size = exam.getTilist().size();
            for (int i = 0; i < size; i++) {
                int size2 = exam.getTilist().get(i).getRtlist().size();
                if (size2 == 1) {
                    saveCutDetailImage(i, exam.getTilist().get(i).getRtlist().get(0).rt, exam.getTilist().get(i).getRtlist().get(0).PageID);
                } else if (size2 >= 2) {
                    saveCutMoreDetailImage(i, exam.getTilist().get(i).getRtlist());
                }
            }
            this.mHanler.sendEmptyMessage(7);
        } catch (Exception e) {
            e.printStackTrace();
            Message message = new Message();
            message.what = 8;
            message.obj = e.toString();
            this.mHanler.sendMessage(message);
        }
    }

    private void saveCutDetailImage(int order, ORect rect, int pageId) {
        Bitmap bitmapCreateBitmap;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(PracticeHelper.getSheetPagesBitmapPath(md5, pageId));
        if (rect.getWidth() <= 0 || rect.getHeight() <= 0) {
            bitmapCreateBitmap = null;
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, rect.getX(), rect.getY(), rect.getWidth(), rect.getHeight());
            bitmaps.add(bitmapCreateBitmap);
            BitmapUtil.saveBitmap(PracticeHelper.getSheetPartBitmapPath(md5, order), bitmapCreateBitmap);
        }
        if (bitmapDecodeFile != null && bitmapDecodeFile.isRecycled()) {
            bitmapDecodeFile.recycle();
        }
        if (bitmapCreateBitmap == null || !bitmapCreateBitmap.isRecycled()) {
            return;
        }
        bitmapCreateBitmap.recycle();
    }

    private void saveCutMoreDetailImage(int order, List<OTiRectInfo> mInfos) {
        int width = 0;
        int height = 0;
        for (int i = 0; i < mInfos.size(); i++) {
            if (width < mInfos.get(i).rt.getWidth()) {
                width = mInfos.get(i).rt.getWidth();
            }
            height += mInfos.get(i).rt.getHeight();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, BitmapFactory.decodeFile(PracticeHelper.getSheetPagesBitmapPath(md5, mInfos.get(0).getPageID())).getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        ArrayList arrayList = new ArrayList();
        int height2 = 0;
        for (int i2 = 0; i2 < mInfos.size(); i2++) {
            if (mInfos.get(i2).rt.getWidth() > 0 && mInfos.get(i2).rt.getHeight() > 0) {
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(PracticeHelper.getSheetPagesBitmapPath(md5, mInfos.get(i2).getPageID()));
                canvas.drawBitmap(Bitmap.createBitmap(bitmapDecodeFile, mInfos.get(i2).rt.getX(), mInfos.get(i2).rt.getY(), mInfos.get(i2).rt.getWidth(), mInfos.get(i2).rt.getHeight()), 0, height2, (Paint) null);
                height2 += mInfos.get(i2).rt.getHeight();
                arrayList.add(bitmapDecodeFile);
            }
        }
        bitmaps.add(bitmapCreateBitmap);
        BitmapUtil.saveBitmap(PracticeHelper.getSheetPartBitmapPath(md5, order), bitmapCreateBitmap);
        if (bitmapCreateBitmap.isRecycled()) {
            bitmapCreateBitmap.recycle();
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (arrayList.get(i3) != null && !((Bitmap) arrayList.get(i3)).isRecycled()) {
                ((Bitmap) arrayList.get(i3)).recycle();
            }
        }
        arrayList.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cutRectBackground(OCRExam exam, String info) {
        try {
            int size = exam.getTilist().size();
            for (int i = 0; i < size; i++) {
                List<TiArea> tiAreaList = exam.getTilist().get(i).getTiAreaList();
                for (int i2 = 0; i2 < tiAreaList.size(); i2++) {
                    if (tiAreaList.get(i2).getType() == 2) {
                        tiAreaList.get(i2).getRt();
                    }
                }
            }
            this.mHanler.sendEmptyMessage(9);
            this.mHanler.sendEmptyMessage(11);
        } catch (Exception e) {
            e.printStackTrace();
            Message message = new Message();
            message.what = 10;
            message.obj = e.toString();
            this.mHanler.sendMessage(message);
        }
    }

    private void executeDownload(final String url, final String path, final String name, final int type, final int prepareFileSize, final String json) {
        PRDownloader.download(url, path, name).build().setOnProgressListener(new OnProgressListener() { // from class: com.mohen.practice.MoHenPractice.7
            @Override // com.downloader.OnProgressListener
            public void onProgress(Progress progress) {
                int i = type;
                if (i == 0) {
                    if (MoHenPractice.this.mDownloadCallback != null) {
                        MoHenPractice.this.mDownloadCallback.downloadProgress((int) ((progress.currentBytes * 100) / progress.totalBytes));
                        return;
                    }
                    return;
                }
                if (i == 1) {
                    if (MoHenPractice.this.mDownloadCallback != null) {
                        MoHenPractice.this.mDownloadCallback.downloadPrepareAnswerFileProgress(MoHenPractice.this.answerIndex, (int) ((progress.currentBytes * 100) / progress.totalBytes));
                        return;
                    }
                    return;
                }
                if (i != 2 || MoHenPractice.this.mDownloadCallback == null) {
                    return;
                }
                MoHenPractice.this.mDownloadCallback.downloadSubmitAnswerFileProgress((int) ((progress.currentBytes * 100) / progress.totalBytes));
            }
        }).start(new OnDownloadListener() { // from class: com.mohen.practice.MoHenPractice.6
            @Override // com.downloader.OnDownloadListener
            public void onDownloadComplete() {
                int i = type;
                if (i == 0) {
                    if (FileUtil.getFileSize(path + name) == 0) {
                        if (MoHenPractice.this.mDownloadCallback != null) {
                            MoHenPractice.this.mDownloadCallback.downloadFail(MoHenPractice.this.mContext.getString(R.string.download_fail_empty_pdf_file));
                        }
                        Message message = new Message();
                        message.what = 12;
                        message.obj = MoHenPractice.this.mContext.getString(R.string.download_fail_empty_pdf_file);
                        MoHenPractice.this.mHanler.sendMessage(message);
                        return;
                    }
                    if (MoHenPractice.this.mDownloadCallback != null) {
                        MoHenPractice.this.mDownloadCallback.downloadSuccess(path + name);
                    }
                    MoHenPractice.this.downloadPrepareAnswerFile(json);
                    return;
                }
                if (i != 1) {
                    if (i == 2) {
                        if (FileUtil.getFileSize(path + name) == 0) {
                            if (MoHenPractice.this.mDownloadCallback != null) {
                                MoHenPractice.this.mDownloadCallback.downloadFail(MoHenPractice.this.mContext.getString(R.string.download_fail_empty_submit_answer_file));
                            }
                            Message message2 = new Message();
                            message2.what = 12;
                            message2.obj = MoHenPractice.this.mContext.getString(R.string.download_fail_empty_submit_answer_file);
                            MoHenPractice.this.mHanler.sendMessage(message2);
                            return;
                        }
                        if (MoHenPractice.this.mDownloadCallback != null) {
                            MoHenPractice.this.mDownloadCallback.downloadSubmitAnswerFileSuccess(path + name);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (FileUtil.getFileSize(path + name) == 0) {
                    if (MoHenPractice.this.mDownloadCallback != null) {
                        MoHenPractice.this.mDownloadCallback.downloadFail(MoHenPractice.this.mContext.getString(R.string.download_fail_empty_prepare_answer_file));
                    }
                    Message message3 = new Message();
                    message3.what = 12;
                    message3.obj = MoHenPractice.this.mContext.getString(R.string.download_fail_empty_prepare_answer_file);
                    MoHenPractice.this.mHanler.sendMessage(message3);
                    return;
                }
                if (MoHenPractice.this.mDownloadCallback != null) {
                    MoHenPractice.this.mDownloadCallback.downloadPrepareAnswerFileSuccess(MoHenPractice.this.answerIndex, path + name);
                }
                MoHenPractice.access$2108(MoHenPractice.this);
                if (MoHenPractice.this.answerIndex == prepareFileSize) {
                    MoHenPractice.this.downloadSubmitAnswerFile(json);
                } else {
                    MoHenPractice.this.downloadPrepareAnswerFile(json);
                }
            }

            @Override // com.downloader.OnDownloadListener
            public void onError(Error error) {
                int i = type;
                if (i == 0) {
                    if (MoHenPractice.this.mDownloadCallback != null) {
                        MoHenPractice.this.mDownloadCallback.downloadFail(error.toString());
                    }
                    Message message = new Message();
                    message.what = 12;
                    message.obj = MoHenPractice.this.mContext.getString(R.string.download_fail_pdf_file) + error.getResponseCode();
                    MoHenPractice.this.mHanler.sendMessage(message);
                    return;
                }
                if (i == 1) {
                    if (MoHenPractice.this.mDownloadCallback != null) {
                        MoHenPractice.this.mDownloadCallback.downloadPrepareAnswerFileFail(MoHenPractice.this.answerIndex, error.toString());
                    }
                    Message message2 = new Message();
                    message2.what = 13;
                    message2.obj = MoHenPractice.this.mContext.getString(R.string.download_fail_prepare_answer_file) + error.getResponseCode();
                    MoHenPractice.this.mHanler.sendMessage(message2);
                    return;
                }
                if (i == 2) {
                    if (MoHenPractice.this.mDownloadCallback != null) {
                        MoHenPractice.this.mDownloadCallback.downloadSubmitAnswerFileFail(error.toString());
                    }
                    Message message3 = new Message();
                    message3.what = 14;
                    message3.obj = MoHenPractice.this.mContext.getString(R.string.download_fail_submit_answer_file) + error.getResponseCode();
                    MoHenPractice.this.mHanler.sendMessage(message3);
                }
            }
        });
    }

    private String getPracticeFileCDNUrl(String id) {
        String urlHeader;
        if (MyApplication.getFrom() == 0) {
            urlHeader = getUrlHeader();
        } else {
            urlHeader = getCdnUrlHeader() + id + Config.getCdnPracticeFileUrl.file_suffix;
        }
        RequestParams requestParams = new RequestParams();
        if (MyApplication.getFrom() != 0) {
            requestParams.add(Config.getCdnPracticeFileUrl._app, Config.getCdnPracticeFileUrl._app_value);
        }
        if (MyApplication.getFrom() == 1) {
            requestParams.add(Config.getCdnPracticeFileUrl._page, Config.getCdnPracticeFileUrl._page_value);
        }
        if (MyApplication.getFrom() == 0) {
            requestParams.add("cmd", "ClassSpace");
        } else {
            requestParams.add("cmd", "Space");
        }
        requestParams.add("mode", "downloadByFid");
        requestParams.add("key", getUserKey());
        requestParams.add("id", id);
        String str = urlHeader + "?" + requestParams.toString();
        Log.d("johnson", "getPracticeFileCDNUrl is " + str);
        return str;
    }

    private List<PaperCorrectRectUnit> getNeedDownloadPrepareAnswerFile(List<PaperCorrectQuestionUnit> supprots) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < supprots.size(); i++) {
            List<PaperCorrectRectUnit> list = supprots.get(i).getmRectUnits();
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (!list.get(i2).getFid().equals("") && !list.get(i2).getFid().contains("000000000000000000000000")) {
                    arrayList.add(list.get(i2));
                }
            }
        }
        return arrayList;
    }

    public static List<PrintTiUnit> parserTiInfo(OCRExam exam, String tempCfg) {
        ArrayList arrayList = new ArrayList();
        List<OCRTi> tilist = exam.getTilist();
        for (int i = 0; i < tilist.size(); i++) {
            PrintTiUnit printTiUnit = new PrintTiUnit();
            List<OTiRectInfo> rtlist = tilist.get(i).getRtlist();
            List<TiArea> tiAreaList = tilist.get(i).getTiAreaList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            List<AttachArea> attachList = tilist.get(i).getAttachList();
            for (int i2 = 0; i2 < attachList.size(); i2++) {
                AttachEntity attachEntity = new AttachEntity();
                attachEntity.setCfg(attachList.get(i2).getCfg());
                attachEntity.setName(attachList.get(i2).getName());
                attachEntity.setTiId(tilist.get(i).getID());
                attachEntity.setId(attachList.get(i2).getID());
                attachEntity.setType(attachList.get(i2).getType());
                attachEntity.setX(attachList.get(i2).getRt().getX());
                attachEntity.setY(attachList.get(i2).getRt().getY());
                attachEntity.setWidth(attachList.get(i2).getRt().getWidth());
                attachEntity.setHeight(attachList.get(i2).getRt().getHeight());
                attachEntity.setIcon(getAttachIcon(tilist.get(i).getID(), attachList.get(i2).getID()));
                arrayList3.add(attachEntity);
            }
            printTiUnit.setAttachList(arrayList3);
            for (int i3 = 0; i3 < tiAreaList.size(); i3++) {
                PrintTiRectUnit printTiRectUnit = new PrintTiRectUnit();
                printTiRectUnit.setOffsetX(tiAreaList.get(i3).getRt().getX());
                printTiRectUnit.setOffsetY(tiAreaList.get(i3).getRt().getY());
                printTiRectUnit.setWidth(tiAreaList.get(i3).getRt().getWidth());
                printTiRectUnit.setHeight(tiAreaList.get(i3).getRt().getHeight());
                printTiRectUnit.setType(tiAreaList.get(i3).getType());
                printTiRectUnit.setTiId(tilist.get(i).getID());
                printTiRectUnit.setRectId(tiAreaList.get(i3).ID);
                printTiRectUnit.setSid(tiAreaList.get(i3).getSID());
                printTiRectUnit.setBackStyle(tiAreaList.get(i3).getBackStyle());
                setTempSpend(printTiRectUnit, tempCfg);
                arrayList2.add(printTiRectUnit);
            }
            printTiUnit.setTiId(tilist.get(i).getID());
            printTiUnit.setWidth(getPartImageWidth(rtlist));
            printTiUnit.setHeight(getPartImageHeight(rtlist));
            printTiUnit.setRectUnits(arrayList2);
            arrayList.add(printTiUnit);
        }
        return arrayList;
    }

    private static String getAttachIcon(int tiId, int index) {
        try {
            JSONArray jSONArray = new JSONArray(getRichFileInfo());
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject.getString("name").equalsIgnoreCase("AttachFile")) {
                    JSONObject jSONObject2 = new JSONObject(jSONObject.getString("cfg"));
                    if (tiId == jSONObject2.getInt("ID") && index == jSONObject2.getInt("attchID")) {
                        return jSONObject2.getString("icon");
                    }
                }
            }
            return "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static List<PrintTiUnit> parserTiInfo(OCRExam exam, List<List<Object>> allAnswerRectList) {
        ArrayList arrayList = new ArrayList();
        List<OCRTi> tilist = exam.getTilist();
        for (int i = 0; i < tilist.size(); i++) {
            PrintTiUnit printTiUnit = new PrintTiUnit();
            List<OTiRectInfo> rtlist = tilist.get(i).getRtlist();
            List<TiArea> tiAreaList = tilist.get(i).getTiAreaList();
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < tiAreaList.size(); i2++) {
                PrintTiRectUnit printTiRectUnit = new PrintTiRectUnit();
                printTiRectUnit.setOffsetX(tiAreaList.get(i2).getRt().getX());
                printTiRectUnit.setOffsetY(tiAreaList.get(i2).getRt().getY());
                printTiRectUnit.setWidth(tiAreaList.get(i2).getRt().getWidth());
                printTiRectUnit.setHeight(tiAreaList.get(i2).getRt().getHeight());
                printTiRectUnit.setType(tiAreaList.get(i2).getType());
                printTiRectUnit.setTiId(tilist.get(i).getID());
                printTiRectUnit.setRectId(tiAreaList.get(i2).ID);
                printTiRectUnit.setSid(tiAreaList.get(i2).getSID());
                printTiRectUnit.setBackStyle(tiAreaList.get(i2).getBackStyle());
                if (allAnswerRectList == null || allAnswerRectList.size() < tilist.size()) {
                    printTiRectUnit.setCost(0);
                }
                arrayList2.add(printTiRectUnit);
            }
            printTiUnit.setTiId(tilist.get(i).getID());
            printTiUnit.setWidth(getPartImageWidth(rtlist));
            printTiUnit.setHeight(getPartImageHeight(rtlist));
            printTiUnit.setRectUnits(arrayList2);
            List<NameObj> tags = exam.getTilist().get(i).getTags();
            StringBuilder sb = new StringBuilder();
            for (int i3 = 0; i3 < tags.size(); i3++) {
                if (i3 == tags.size() - 1) {
                    sb.append(tags.get(i3).getName());
                } else {
                    sb.append(tags.get(i3).getName() + LatexConstant.COMMA);
                }
            }
            printTiUnit.setKnowledge(sb.toString());
            arrayList.add(printTiUnit);
        }
        return arrayList;
    }

    private static int getPartImageWidth(List<OTiRectInfo> rectInfos) {
        int width = 0;
        for (int i = 0; i < rectInfos.size(); i++) {
            width += rectInfos.get(i).rt.getWidth();
        }
        return width;
    }

    private static int getPartImageHeight(List<OTiRectInfo> rectInfos) {
        int height = 0;
        for (int i = 0; i < rectInfos.size(); i++) {
            height += rectInfos.get(i).rt.getHeight();
        }
        return height;
    }

    private static void setTempSpend(PrintTiRectUnit mRectUnit, String tempCfg) {
        if (tempCfg == null || tempCfg.equals("")) {
            mRectUnit.setCost(0);
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(tempCfg);
            for (int i = 0; i < jSONArray.length(); i++) {
                if (jSONArray.getJSONObject(i).getString("name").equals(PracticeHelper.SUBMIT_LOCUS_SIGN)) {
                    JSONObject jSONObject = new JSONObject(jSONArray.getJSONObject(i).getString("cfg"));
                    if (mRectUnit.getTiId() == jSONObject.getInt("id") && mRectUnit.getRectId() == jSONObject.getInt("index") && mRectUnit.getSid() == jSONObject.getInt("sid")) {
                        mRectUnit.setCost(jSONObject.getInt("cost"));
                        return;
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static boolean isExistRightAnswer() {
        if (getmExam() == null) {
            return false;
        }
        int size = getmExam().getTilist().size();
        for (int i = 0; i < size; i++) {
            for (int i2 = 0; i2 < getmExam().getTilist().get(i).getTiAreaList().size(); i2++) {
                if (!getmExam().getTilist().get(i).getTiAreaList().get(i2).getAnswer().equals("")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static List<PaperCorrectQuestionUnit> parserSupportAnswerInfo(String submitCfg) {
        ArrayList arrayList = new ArrayList();
        int size = getmExam().getTilist().size();
        for (int i = 0; i < size; i++) {
            PaperCorrectQuestionUnit paperCorrectQuestionUnit = new PaperCorrectQuestionUnit();
            paperCorrectQuestionUnit.setId(getmExam().getTilist().get(i).ID);
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < getmExam().getTilist().get(i).getTiAreaList().size(); i2++) {
                PaperCorrectRectUnit paperCorrectRectUnit = new PaperCorrectRectUnit();
                paperCorrectRectUnit.setId(getmExam().getTilist().get(i).getID());
                paperCorrectRectUnit.setId(getmExam().getTilist().get(i).ID);
                paperCorrectRectUnit.setRectId(getmExam().getTilist().get(i).getTiAreaList().get(i2).getID());
                paperCorrectRectUnit.setSid(getmExam().getTilist().get(i).getTiAreaList().get(i2).getSID());
                paperCorrectRectUnit.setScore(0.0d);
                paperCorrectRectUnit.setSetScore(getmExam().getTilist().get(i).getTiAreaList().get(i2).getSetScore());
                paperCorrectRectUnit.setAnswer(getAnswer(submitCfg, paperCorrectRectUnit.getId(), paperCorrectRectUnit.getRectId(), paperCorrectRectUnit.getSid()));
                paperCorrectRectUnit.setRightAnswer(getmExam().getTilist().get(i).getTiAreaList().get(i2).getAnswer());
                paperCorrectRectUnit.setType(getmExam().getTilist().get(i).getTiAreaList().get(i2).getType());
                paperCorrectRectUnit.setMarginLeft(getmExam().getTilist().get(i).getTiAreaList().get(i2).getRt().getX());
                paperCorrectRectUnit.setMarginTop(getmExam().getTilist().get(i).getTiAreaList().get(i2).getRt().getY());
                paperCorrectRectUnit.setWidth(getmExam().getTilist().get(i).getTiAreaList().get(i2).getRt().getWidth());
                paperCorrectRectUnit.setHeight(getmExam().getTilist().get(i).getTiAreaList().get(i2).getRt().getHeight());
                paperCorrectRectUnit.setCorrectLocus(null);
                paperCorrectRectUnit.setFid("");
                paperCorrectRectUnit.setMd5("");
                arrayList2.add(paperCorrectRectUnit);
            }
            paperCorrectQuestionUnit.setmRectUnits(arrayList2);
            arrayList.add(paperCorrectQuestionUnit);
        }
        return arrayList;
    }

    private static String getAnswer(String cfg, int id, int rectId, int sid) {
        if (cfg == null || cfg.equals("")) {
            return "";
        }
        try {
            JSONArray jSONArray = new JSONArray(cfg);
            for (int i = 0; i < jSONArray.length(); i++) {
                if (jSONArray.getJSONObject(i).getString("name").equalsIgnoreCase(PracticeHelper.SUBMIT_LOCUS_SIGN)) {
                    JSONObject jSONObject = new JSONObject(jSONArray.getJSONObject(i).getString("cfg"));
                    if (id == jSONObject.getInt("id") && rectId == jSONObject.getInt("index") && sid == jSONObject.getInt("sid")) {
                        return jSONObject.getString("answer");
                    }
                }
            }
            return "";
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static boolean isIsOpen() {
        return isOpen;
    }

    public static void setIsOpen(boolean isOpen2) {
        isOpen = isOpen2;
    }

    public static PracticeDetailActivity getCurPractice() {
        return curPractice;
    }

    public static void setCurPractice(PracticeDetailActivity curPractice2) {
        curPractice = curPractice2;
    }

    public static void closeCurPractice() {
        try {
            PracticeDetailActivity practiceDetailActivity = curPractice;
            if (practiceDetailActivity != null) {
                practiceDetailActivity.finish();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getFileUrl(String id) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "ClassSpace");
        requestParams.put("mode", "downloadByFid");
        MyApplication myApplication = MyApplication.self;
        requestParams.put("key", MyApplication.getUserKey());
        requestParams.put("rid", Config.getRandomString());
        requestParams.put("id", id);
        String str = MyApplication.getUrlHeader() + "?" + requestParams.toString();
        Log.d("johnson", "file url is " + str);
        return str;
    }

    public void showPenSettings(View view, InkView mInkView) {
        PracticeShowPenSettingsCallback practiceShowPenSettingsCallback = this.mShowPenSettingsCallback;
        if (practiceShowPenSettingsCallback != null) {
            practiceShowPenSettingsCallback.callShowPenSettings(view, mInkView);
        }
    }

    public void onPause() {
        PracticeShowPenSettingsCallback practiceShowPenSettingsCallback = this.mShowPenSettingsCallback;
        if (practiceShowPenSettingsCallback != null) {
            practiceShowPenSettingsCallback.onPause();
        }
    }
}
