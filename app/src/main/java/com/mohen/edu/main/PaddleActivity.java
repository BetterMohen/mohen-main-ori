package com.mohen.edu.main;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.client.MoHenHttpClient;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.MatUtils;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.StringUtil;
import com.mohen.edu.main.util.UriUtils;
import com.mohen.practice.activity.CaptureActivity;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.UUID;
import org.opencv.android.Utils;
import org.opencv.core.Mat;
import org.opencv.core.MatOfPoint;
import org.opencv.core.Point;
import org.opencv.core.Rect;
import org.opencv.core.Scalar;
import org.opencv.core.Size;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;
import org.opencv.utils.Converters;

/* JADX INFO: loaded from: classes.dex */
public class PaddleActivity extends BaseActivity {
    public static final String BROADCST_KEY = "com.mohen.edu.main.ocrResult";
    public static final int MSG_CHECK_BOTTOM = 6;
    public static final int MSG_CHECK_BOTTOM_2 = 8;
    public static final int MSG_CHECK_TOP = 5;
    public static final int MSG_CHECK_TOP_2 = 7;
    public static final int MSG_FIND_EDGES = 3;
    public static final int MSG_GET_PAPER = 2;
    public static final int MSG_OVER = 9;
    public static final int MSG_OVER_FAIL = 10;
    public static final int MSG_REBACK_PAPER = 4;
    public static final int MSG_SCAN_CODER = 1;
    public static final int MSG_START = 0;
    public static final String PATH = Environment.getExternalStorageDirectory() + "/Documents/";
    public static final int REQUESTCODE_CROP_PICTURE = 20;
    public static final int REQUESTCODE_SCAN_CODER = 30;
    public static final int REQUESTCODE_TAKE_PICTURE = 10;
    public static final String TAG = "paddle";
    private Mat bottomMat;
    private Button btnBottom;
    private Button btnPhoto;
    private Button btnScan;
    private Button btnSubmit;
    private Button btnTop;
    private ImageView ivImage;
    private LinearLayout llStatus;
    private IntentFilter mIntentFilter;
    private PaddleBroadcastReceiver mReceiver;
    private RelativeLayout rlSubmit;
    private Mat topMat;
    private TextView tvStatus;
    private int PAGE_WIDTH = 793;
    private int PAGE_HEIGHT = 1122;
    private int OFFSET_X = 25;
    private int OFFSET_Y = 35;
    private int SIGN_SIZE = 21;
    private String photoFile = null;
    private StringBuilder statusBuilder = new StringBuilder();
    private JSONObject sidObject = null;
    private String topText = null;
    private String bottomText = null;
    private CHECK_PROCEED curCheckProceed = CHECK_PROCEED.INIT;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.PaddleActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                PaddleActivity.this.updateStatus(message, "开始");
                return;
            }
            if (message.what == 1) {
                PaddleActivity.this.updateStatus(message, "扫码条形码完成");
                return;
            }
            if (message.what == 2) {
                PaddleActivity.this.updateStatus(message, "获取试卷信息完成");
                PaddleActivity.this.btnPhoto.setEnabled(true);
                return;
            }
            if (message.what == 3) {
                PaddleActivity.this.updateStatus(message, "寻找标识区域完成");
                Mat mat = (Mat) message.obj;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(mat.cols(), mat.rows(), Bitmap.Config.ARGB_8888);
                Utils.matToBitmap(mat, bitmapCreateBitmap);
                PaddleActivity.this.ivImage.setImageBitmap(bitmapCreateBitmap);
                return;
            }
            if (message.what == 4) {
                PaddleActivity.this.updateStatus(message, "还原试卷完成");
                Mat mat2 = (Mat) message.obj;
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(mat2.cols(), mat2.rows(), Bitmap.Config.ARGB_8888);
                Utils.matToBitmap(mat2, bitmapCreateBitmap2);
                PaddleActivity.this.ivImage.setImageBitmap(bitmapCreateBitmap2);
                return;
            }
            if (message.what == 5) {
                if (message.arg1 == 0) {
                    PaddleActivity.this.updateStatus(message, "顶端标识文本校验成功");
                    return;
                } else {
                    PaddleActivity.this.updateStatus(message, "顶端标识文本校验失败");
                    return;
                }
            }
            if (message.what == 6) {
                if (message.arg1 == 0) {
                    PaddleActivity.this.updateStatus(message, "底部标识文本校验成功");
                    return;
                } else {
                    PaddleActivity.this.updateStatus(message, "底部标识文本校验失败");
                    return;
                }
            }
            if (message.what == 7) {
                if (message.arg1 == 0) {
                    PaddleActivity.this.updateStatus(message, "顶端标识文本校验成功");
                    return;
                } else {
                    PaddleActivity.this.updateStatus(message, "顶端标识文本校验失败");
                    return;
                }
            }
            if (message.what == 8) {
                if (message.arg1 == 0) {
                    PaddleActivity.this.updateStatus(message, "底部标识文本校验成功");
                    return;
                } else {
                    PaddleActivity.this.updateStatus(message, "底部标识文本校验失败");
                    return;
                }
            }
            if (message.what == 9) {
                PaddleActivity.this.updateStatus(message, "试卷检查完成，可以提交了");
            } else if (message.what == 10) {
                PaddleActivity.this.updateStatus(message, "试卷未通过检查，可能是图片模糊或其他原因，建议重拍");
            }
        }
    };

    private enum CHECK_PROCEED {
        INIT,
        CHECK_TOP,
        CHECK_BOTTOM,
        CHECK_TOP_2,
        CHECK_BOTTOM_2
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateStatus(Message message, String str) {
        this.llStatus.setVisibility(0);
        this.statusBuilder.append("--" + str);
        this.tvStatus.setText(this.statusBuilder.toString());
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_paddle_layout);
        initView();
        init();
        if (!MoHenApplication.moHenSelf.checkApplicationIsInstalled("com.mohen.paddle")) {
            this.statusBuilder.append("检查到系统未安装OCR识别插件，请到应用商城下载安装插件");
            this.tvStatus.setText(this.statusBuilder.toString());
            this.btnScan.setEnabled(false);
        } else {
            this.btnScan.setEnabled(true);
        }
        this.btnPhoto.setEnabled(false);
    }

    private void initView() {
        this.btnScan = (Button) findViewById(R.id.btnScan);
        this.btnPhoto = (Button) findViewById(R.id.btnPhoto);
        this.ivImage = (ImageView) findViewById(R.id.ivImage);
        this.rlSubmit = (RelativeLayout) findViewById(R.id.rlSubmit);
        this.btnSubmit = (Button) findViewById(R.id.btnSubmit);
        this.llStatus = (LinearLayout) findViewById(R.id.llStatus);
        this.tvStatus = (TextView) findViewById(R.id.tvStatus);
        this.btnTop = (Button) findViewById(R.id.btnTop);
        this.btnBottom = (Button) findViewById(R.id.btnBottom);
    }

    private void init() {
        StringBuilder sb = new StringBuilder();
        this.statusBuilder = sb;
        sb.append("处理进度:");
        this.mReceiver = new PaddleBroadcastReceiver();
        IntentFilter intentFilter = new IntentFilter();
        this.mIntentFilter = intentFilter;
        intentFilter.addAction("com.mohen.edu.main.ocrResult");
        this.btnScan.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.PaddleActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PermissionManager.checkPhotoPermission(PaddleActivity.this, new PermissionManager.PermissionManagerCallback() { // from class: com.mohen.edu.main.PaddleActivity.2.1
                    @Override // com.mohen.edu.main.util.PermissionManager.PermissionManagerCallback
                    public void goOnDirect() {
                        PaddleActivity.this.mHandler.sendEmptyMessage(0);
                        PaddleActivity.this.startActivityForResult(new Intent(PaddleActivity.this, (Class<?>) CaptureActivity.class), 30);
                    }
                });
            }
        });
        this.btnPhoto.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.PaddleActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PaddleActivity.this.statusBuilder = new StringBuilder();
                PaddleActivity.this.callTakePicture();
            }
        });
        this.btnTop.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.PaddleActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Imgcodecs.imwrite("/sdcard/mohen/top_x.png", MatUtils.rotate180ByX(Imgcodecs.imread("/sdcard/mohen/top.png")));
            }
        });
        this.btnBottom.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.PaddleActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Imgcodecs.imwrite("/sdcard/mohen/top_y.png", MatUtils.rotate180ByY(Imgcodecs.imread("/sdcard/mohen/top.png")));
            }
        });
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        registerReceiver(this.mReceiver, this.mIntentFilter);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        unregisterReceiver(this.mReceiver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callTakePicture() {
        try {
            this.photoFile = UUID.randomUUID().toString();
            Log.d(TAG, "photoTempName is " + this.photoFile);
            Intent intent = new Intent();
            intent.setAction("android.media.action.IMAGE_CAPTURE");
            intent.addCategory("android.intent.category.DEFAULT");
            for (File file : new File(PATH).listFiles()) {
                file.delete();
            }
            File file2 = new File(PATH + this.photoFile);
            Log.d(TAG, "file is " + file2.getPath());
            intent.putExtra("output", UriUtils.getUri(this, intent, file2));
            intent.putExtra("return-data", false);
            startActivityForResult(intent, 10);
        } catch (Exception e) {
            e.printStackTrace();
            Log.d(TAG, "error info is " + e.getMessage());
            if (e.getMessage().contains("No Activity found")) {
                Toast.makeText(this, "相机异常，请联系工作人员", 0).show();
            }
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 10) {
                Intent intent2 = new Intent(this, (Class<?>) MyCropImageActivity.class);
                intent2.putExtra("type", 1);
                StringBuilder sb = new StringBuilder();
                String str = PATH;
                intent2.putExtra("path", sb.append(str).append(this.photoFile).toString());
                intent2.putExtra("savePath", str + this.photoFile + "_crop");
                startActivityForResult(intent2, 20);
                return;
            }
            if (i == 20) {
                Log.d(TAG, "crop achieve");
                ImageView imageView = this.ivImage;
                StringBuilder sb2 = new StringBuilder();
                String str2 = PATH;
                imageView.setImageBitmap(BitmapFactory.decodeFile(sb2.append(str2).append(this.photoFile).append("_crop").toString()));
                new MyThread(str2 + this.photoFile + "_crop").start();
                return;
            }
            if (i == 30) {
                this.mHandler.sendEmptyMessage(1);
                String stringExtra = intent.getStringExtra("result");
                Log.d(TAG, "scan result is " + stringExtra);
                getPaperInfoByScanResult(stringExtra);
            }
        }
    }

    class PaddleBroadcastReceiver extends BroadcastReceiver {
        PaddleBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Log.d(PaddleActivity.TAG, "receive broadcast " + intent.getAction().toString());
            if (intent.getAction().toString().equalsIgnoreCase("com.mohen.edu.main.ocrResult") && intent.getBooleanExtra("success", false)) {
                JSONObject object = JSONObject.parseObject(intent.getStringExtra("result"));
                String string = object.getString("result");
                Log.d(PaddleActivity.TAG, "result is " + string + "length is " + string.trim().length());
                Log.d(PaddleActivity.TAG, "array is " + object.getJSONArray("pos").toString());
                if (PaddleActivity.this.curCheckProceed != CHECK_PROCEED.CHECK_TOP) {
                    if (PaddleActivity.this.curCheckProceed != CHECK_PROCEED.CHECK_BOTTOM) {
                        if (PaddleActivity.this.curCheckProceed != CHECK_PROCEED.CHECK_TOP_2) {
                            if (PaddleActivity.this.curCheckProceed == CHECK_PROCEED.CHECK_BOTTOM_2) {
                                Message message = new Message();
                                if (!PaddleActivity.this.isValidText(string)) {
                                    message.what = 10;
                                } else {
                                    message.what = 9;
                                }
                                PaddleActivity.this.mHandler.sendMessage(message);
                                return;
                            }
                            return;
                        }
                        Message message2 = new Message();
                        if (!PaddleActivity.this.isValidText(string)) {
                            message2.what = 10;
                        } else {
                            message2.what = 7;
                            message2.arg1 = 0;
                            PaddleActivity.this.checkBottomBYOnlyXRotate();
                        }
                        PaddleActivity.this.mHandler.sendMessage(message2);
                        return;
                    }
                    Message message3 = new Message();
                    if (!PaddleActivity.this.isValidText(string)) {
                        message3.what = 10;
                    } else {
                        message3.what = 9;
                    }
                    PaddleActivity.this.mHandler.sendMessage(message3);
                    return;
                }
                Message message4 = new Message();
                message4.what = 5;
                if (!PaddleActivity.this.isValidText(string)) {
                    message4.arg1 = -1;
                    PaddleActivity.this.checkBottomBYOnlyXRotate();
                } else {
                    message4.arg1 = 0;
                    PaddleActivity.this.checkBottomBYXYRotate();
                }
                PaddleActivity.this.mHandler.sendMessage(message4);
            }
        }
    }

    class MyThread extends Thread {
        private String file;

        public MyThread(String str) {
            this.file = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            Log.d(PaddleActivity.TAG, "MyThread run");
            PaddleActivity.this.findEdges(this.file);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void findEdges(String str) {
        ArrayList arrayList;
        JSONObject jSONObject = this.sidObject.getJSONObject("exam").getJSONArray("Pages").getJSONObject(0).getJSONObject("deCodeInfo");
        int iIntValue = jSONObject.getJSONObject("pageSize").getInteger("Width").intValue();
        int iIntValue2 = jSONObject.getJSONObject("pageSize").getInteger("Height").intValue();
        JSONArray jSONArray = jSONObject.getJSONObject("mainFrameCode").getJSONArray("list");
        int iIntValue3 = jSONArray.getJSONObject(0).getInteger("X").intValue();
        int iIntValue4 = jSONArray.getJSONObject(0).getInteger("Y").intValue();
        int iIntValue5 = jSONArray.getJSONObject(1).getInteger("X").intValue();
        int iIntValue6 = (iIntValue2 - jSONArray.getJSONObject(1).getInteger("Y").intValue()) - jSONArray.getJSONObject(1).getInteger("Height").intValue();
        int iIntValue7 = (iIntValue - jSONArray.getJSONObject(2).getInteger("X").intValue()) - jSONArray.getJSONObject(2).getInteger("Width").intValue();
        int iIntValue8 = jSONArray.getJSONObject(2).getInteger("Y").intValue();
        int iIntValue9 = (iIntValue - jSONArray.getJSONObject(3).getInteger("X").intValue()) - jSONArray.getJSONObject(3).getInteger("Width").intValue();
        int iIntValue10 = (iIntValue2 - jSONArray.getJSONObject(3).getInteger("Y").intValue()) - jSONArray.getJSONObject(3).getInteger("Height").intValue();
        int iIntValue11 = jSONArray.getJSONObject(0).getInteger("Width").intValue();
        int iIntValue12 = jSONArray.getJSONObject(2).getInteger("X").intValue() - jSONArray.getJSONObject(0).getInteger("X").intValue();
        int iIntValue13 = jSONArray.getJSONObject(1).getInteger("Y").intValue() - jSONArray.getJSONObject(0).getInteger("Y").intValue();
        Log.d(TAG, "ltMarginX = " + iIntValue3 + ", ltMarginY = " + iIntValue4);
        Log.d(TAG, "lbMarginX = " + iIntValue5 + ", lbMarginY = " + iIntValue6);
        Log.d(TAG, "rtMarginX = " + iIntValue7 + ", rtMarginY = " + iIntValue8);
        Log.d(TAG, "rbMarginX = " + iIntValue9 + ", rbMarginY = " + iIntValue10);
        Log.d(TAG, "signSize = " + iIntValue11);
        Log.d(TAG, "X distance = " + iIntValue12 + ", Y distance = " + iIntValue13);
        JSONArray jSONArray2 = jSONObject.getJSONArray("userInfo");
        int iIntValue14 = jSONArray2.getJSONObject(0).getInteger("X").intValue() + jSONArray2.getJSONObject(0).getInteger("Width").intValue() + 5;
        int iIntValue15 = jSONArray2.getJSONObject(1).getInteger("X").intValue() - 60;
        int iIntValue16 = jSONObject.getJSONArray("idCodeList").getJSONObject(0).getInteger("Y").intValue() - 10;
        int iIntValue17 = jSONObject.getJSONArray("idCodeList").getJSONObject(0).getInteger("Height").intValue() + iIntValue16 + 20;
        Log.d(TAG, "top x = " + iIntValue14 + ", end x = " + iIntValue15 + ", y = " + iIntValue16 + ", end y = " + iIntValue17);
        JSONArray jSONArray3 = jSONObject.getJSONObject("subFrameCode").getJSONArray("list");
        int iIntValue18 = jSONArray3.getJSONObject(2).getInteger("X").intValue() + jSONArray3.getJSONObject(2).getInteger("Width").intValue();
        int iIntValue19 = jSONObject.getJSONArray("idCodeList").getJSONObject(2).getInteger("X").intValue() - 20;
        int iIntValue20 = jSONObject.getJSONArray("idCodeList").getJSONObject(1).getInteger("Y").intValue() - 10;
        int iIntValue21 = jSONObject.getJSONArray("idCodeList").getJSONObject(1).getInteger("Height").intValue() + iIntValue20 + 20;
        Log.d(TAG, "bottom x = " + iIntValue18 + ", end x = " + iIntValue19 + ", y = " + iIntValue20 + ", end y = " + iIntValue21);
        Mat matImread = Imgcodecs.imread(str);
        Mat mat = new Mat();
        double d = iIntValue;
        double d2 = iIntValue2;
        Imgproc.resize(matImread, mat, new Size(d, d2));
        Imgcodecs.imwrite("/sdcard/mohen/resizeSource.png", mat);
        Mat mat2 = new Mat(mat.height() + (this.OFFSET_Y * 2), mat.width() + (this.OFFSET_X * 2), matImread.type(), new Scalar(255.0d, 255.0d, 255.0d));
        mat.copyTo(mat2.submat(new Rect(this.OFFSET_X, this.OFFSET_Y, mat.width(), mat.height())));
        Imgcodecs.imwrite("/sdcard/mohen/src.png", mat2);
        Mat matDeleteShadow = MatUtils.deleteShadow(mat2);
        Mat mat3 = new Mat();
        Imgproc.threshold(matDeleteShadow, mat3, 0.0d, 255.0d, 8);
        Imgcodecs.imwrite("/sdcard/mohen/binary.png", mat3);
        ArrayList arrayList2 = new ArrayList();
        Mat mat4 = new Mat();
        ArrayList arrayList3 = new ArrayList();
        Imgproc.findContours(mat3, arrayList2, mat4, 1, 2);
        int i = 0;
        while (i < arrayList2.size()) {
            double dContourArea = Imgproc.contourArea((Mat) arrayList2.get(i));
            if (dContourArea <= 100.0d || dContourArea >= 900.0d) {
                arrayList = arrayList2;
            } else {
                Rect rectBoundingRect = Imgproc.boundingRect((MatOfPoint) arrayList2.get(i));
                int i2 = rectBoundingRect.width;
                int i3 = rectBoundingRect.height;
                arrayList = arrayList2;
                if (i2 > 10 && i2 < 30 && i3 > 10 && i3 < 30) {
                    arrayList3.add(rectBoundingRect);
                }
            }
            i++;
            arrayList2 = arrayList;
        }
        Rect rectFindLeftTopRect = MatUtils.findLeftTopRect(arrayList3, iIntValue, iIntValue2);
        Rect rectFindLeftBottomRect = MatUtils.findLeftBottomRect(arrayList3, iIntValue, iIntValue2);
        Rect rectFindRightTopRect = MatUtils.findRightTopRect(arrayList3, iIntValue, iIntValue2);
        Rect rectFindRightBottomRect = MatUtils.findRightBottomRect(arrayList3, iIntValue, iIntValue2);
        Log.d(TAG, "ltRect x = " + rectFindLeftTopRect.x + ", y = " + rectFindLeftTopRect.y);
        Log.d(TAG, "lbRect x = " + rectFindLeftBottomRect.x + ", y = " + rectFindLeftBottomRect.y);
        Log.d(TAG, "rtRect x = " + rectFindRightTopRect.x + ", y = " + rectFindRightTopRect.y);
        Log.d(TAG, "rbRect x = " + rectFindRightBottomRect.x + ", y = " + rectFindRightBottomRect.y);
        Imgproc.rectangle(mat2, new Point(rectFindLeftTopRect.x, rectFindLeftTopRect.y), new Point(rectFindLeftTopRect.x + rectFindLeftTopRect.width, rectFindLeftTopRect.y + rectFindLeftTopRect.height), new Scalar(255.0d, 255.0d, 0.0d), 2, 8, 0);
        Imgproc.rectangle(mat2, new Point(rectFindLeftBottomRect.x, rectFindLeftBottomRect.y), new Point(rectFindLeftBottomRect.x + rectFindLeftBottomRect.width, rectFindLeftBottomRect.y + rectFindLeftBottomRect.height), new Scalar(255.0d, 255.0d, 0.0d), 2, 8, 0);
        Imgproc.rectangle(mat2, new Point(rectFindRightTopRect.x, rectFindRightTopRect.y), new Point(rectFindRightTopRect.x + rectFindRightTopRect.width, rectFindRightTopRect.y + rectFindRightTopRect.height), new Scalar(255.0d, 255.0d, 0.0d), 2, 8, 0);
        Imgproc.rectangle(mat2, new Point(rectFindRightBottomRect.x, rectFindRightBottomRect.y), new Point(rectFindRightBottomRect.x + rectFindRightBottomRect.width, rectFindRightBottomRect.y + rectFindRightBottomRect.height), new Scalar(255.0d, 255.0d, 0.0d), 2, 8, 0);
        Message message = new Message();
        message.what = 3;
        message.obj = mat2;
        this.mHandler.sendMessage(message);
        float f = (rectFindRightTopRect.x - rectFindLeftTopRect.x) / iIntValue12;
        float f2 = (rectFindLeftBottomRect.y - rectFindLeftTopRect.y) / iIntValue13;
        Log.d(TAG, "xscale = " + f + ", yscale = " + f2);
        Point point = new Point(rectFindLeftTopRect.x - ((int) (iIntValue3 * f)), rectFindLeftTopRect.y - ((int) (iIntValue4 * f2)));
        Point point2 = new Point(rectFindLeftBottomRect.x - ((int) (iIntValue5 * f)), rectFindLeftBottomRect.y + rectFindLeftBottomRect.height + ((int) (iIntValue6 * f2)));
        Point point3 = new Point(rectFindRightTopRect.x + rectFindLeftTopRect.width + ((int) (iIntValue7 * f)), rectFindRightTopRect.y - ((int) (iIntValue8 * f2)));
        Point point4 = new Point(rectFindRightBottomRect.x + rectFindRightBottomRect.width + ((int) (iIntValue9 * f)), rectFindRightBottomRect.y + rectFindRightBottomRect.height + ((int) (iIntValue10 * f2)));
        Log.d(TAG, "lt point x = " + point.x + ", y = " + point.y);
        Log.d(TAG, "lb point x = " + point2.x + ", y = " + point2.y);
        Log.d(TAG, "rt point x = " + point3.x + ", y = " + point3.y);
        Log.d(TAG, "rb point x = " + point4.x + ", y = " + point4.y);
        Mat mat5 = new Mat();
        Imgproc.warpPerspective(mat2, mat5, Imgproc.getPerspectiveTransform(Converters.vector_Point_to_Mat(Arrays.asList(new Point(0.0d, 0.0d), new Point(d, 0.0d), new Point(0.0d, d2), new Point(d, d2)), 5), Converters.vector_Point_to_Mat(Arrays.asList(point, point3, point2, point4), 5)), new Size(d, d2), 17, 1, new Scalar(0.0d));
        Message message2 = new Message();
        message2.what = 4;
        message2.obj = mat5;
        this.mHandler.sendMessage(message2);
        Imgcodecs.imwrite("/sdcard/mohen/dst.png", mat5);
        Mat matImread2 = Imgcodecs.imread("/sdcard/mohen/dst.png");
        Mat matRotate180ByY = MatUtils.rotate180ByY(MatUtils.rotate180ByX(new Mat(matImread2, new Rect(iIntValue14, iIntValue16, iIntValue15 - iIntValue14, iIntValue17 - iIntValue16))));
        this.topMat = matRotate180ByY;
        Imgcodecs.imwrite("/sdcard/mohen/top.png", matRotate180ByY);
        Mat matRotate180ByY2 = MatUtils.rotate180ByY(MatUtils.rotate180ByX(new Mat(matImread2, new Rect(iIntValue18, iIntValue20, iIntValue19 - iIntValue18, iIntValue21 - iIntValue20))));
        this.bottomMat = matRotate180ByY2;
        Imgcodecs.imwrite("/sdcard/mohen/bottom.png", matRotate180ByY2);
        checkTopBYXYRotate();
    }

    private void checkTopBYXYRotate() {
        this.curCheckProceed = CHECK_PROCEED.CHECK_TOP;
        Intent intent = new Intent("com.mohen.paddle.doOcr");
        intent.setComponent(new ComponentName("com.mohen.paddle", "com.mohen.paddle.PaddleBroadcast"));
        intent.putExtra("data", BitmapUtil.scaleBitmapToSend("/sdcard/mohen/top.png"));
        intent.setPackage("com.mohen.paddle");
        sendBroadcast(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkBottomBYXYRotate() {
        this.curCheckProceed = CHECK_PROCEED.CHECK_BOTTOM;
        Intent intent = new Intent("com.mohen.paddle.doOcr");
        intent.setComponent(new ComponentName("com.mohen.paddle", "com.mohen.paddle.PaddleBroadcast"));
        intent.putExtra("data", BitmapUtil.scaleBitmapToSend("/sdcard/mohen/bottom.png"));
        intent.setPackage("com.mohen.paddle");
        sendBroadcast(intent);
    }

    private void checkTopBYOnlyXRotate() {
        this.curCheckProceed = CHECK_PROCEED.CHECK_TOP_2;
        Intent intent = new Intent("com.mohen.paddle.doOcr");
        intent.setComponent(new ComponentName("com.mohen.paddle", "com.mohen.paddle.PaddleBroadcast"));
        intent.putExtra("data", BitmapUtil.scaleBitmapToSend("/sdcard/mohen/top.png"));
        intent.setPackage("com.mohen.paddle");
        sendBroadcast(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkBottomBYOnlyXRotate() {
        this.curCheckProceed = CHECK_PROCEED.CHECK_BOTTOM_2;
        Intent intent = new Intent("com.mohen.paddle.doOcr");
        intent.setComponent(new ComponentName("com.mohen.paddle", "com.mohen.paddle.PaddleBroadcast"));
        intent.putExtra("data", BitmapUtil.scaleBitmapToSend("/sdcard/mohen/bottom.png"));
        intent.setPackage("com.mohen.paddle");
        sendBroadcast(intent);
    }

    private void rotateByX() {
        this.topMat = MatUtils.rotate180ByY(this.topMat);
        this.bottomMat = MatUtils.rotate180ByY(this.bottomMat);
        Imgcodecs.imwrite("/sdcard/mohen/top.png", this.topMat);
        Imgcodecs.imwrite("/sdcard/mohen/bottom.png", this.bottomMat);
        checkTopBYOnlyXRotate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isValidText(String str) {
        String strTrim = str.trim();
        if (strTrim.length() != 13) {
            return false;
        }
        for (int i = 0; i < strTrim.length(); i++) {
            if (!StringUtil.isChinese(strTrim.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private void getPaperInfoByScanResult(String str) {
        MoHenHttpClient.okHttpGet("https://wlxx.mo-hen.com/home/mpcmd.ashx", getPaperInfoByScanResultParams(str), new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.PaddleActivity.6
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str2, String str3) {
                JSONObject object = JSONObject.parseObject(str2);
                Log.d(PaddleActivity.TAG, "get paper info is " + object.toString());
                if (object.getInteger("result").intValue() == -1) {
                    Message message = new Message();
                    message.what = 2;
                    message.arg1 = -1;
                    message.obj = object.getString("data");
                    PaddleActivity.this.mHandler.sendMessage(message);
                    return;
                }
                PaddleActivity.this.sidObject = object.getJSONObject("data");
                FileUtil.saveByteToFile(object.toString().getBytes(), "/sdcard/mohen/sid.txt");
                Message message2 = new Message();
                message2.what = 2;
                message2.arg1 = 0;
                message2.obj = object.getJSONObject("data");
                PaddleActivity.this.mHandler.sendMessage(message2);
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str2, String str3) {
                Message message = new Message();
                message.what = 2;
                message.arg1 = -1;
                message.obj = str2.toString();
                PaddleActivity.this.mHandler.sendMessage(message);
            }
        });
    }

    private RequestParams getPaperInfoByScanResultParams(String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.add("cmd", "MySpace");
        requestParams.add("mode", "getPDFTSimpleiInfo");
        requestParams.add("type", LatexConstant.Num_2);
        requestParams.add("sid", str);
        return requestParams;
    }
}
