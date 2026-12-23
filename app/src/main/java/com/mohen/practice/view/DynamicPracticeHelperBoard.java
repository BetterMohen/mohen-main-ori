package com.mohen.practice.view;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.alibaba.fastjson.asm.Opcodes;
import com.itextpdf.text.pdf.codec.TIFFConstants;
import com.mohen.practice.R;
import com.mohen.practice.activity.PracticeDetailActivity;
import com.mohen.practice.adapter.MyAttachFileAdapter;
import com.mohen.practice.cfg.MediaHelper;
import com.mohen.practice.entity.AttachFileUnit;
import com.mohen.practice.utils.MD5Utils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.opencv.features2d.FeatureDetector;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicPracticeHelperBoard {
    private TextView allPosition;
    private TextView curPosition;
    private ImageView ivAttachSign;
    private LinearLayout llAttachLayout;
    private ListView lvAttachList;
    private MyAttachFileAdapter mAttachFileAdapter;
    private View mBoardView;
    private Context mContext;
    private LayoutInflater mInflater;
    private PracticeDetailActivity mInstance;
    private WindowManager.LayoutParams mParams;
    private WindowManager mWindowManager;
    private String practiceInfo;
    private String uid;
    private boolean boardStatus = false;
    private int tiOrder = 0;
    private int curPlayAudioTiOrder = 0;
    private int curPlayAudioListOrder = 0;
    private List<Boolean> fileWholeSign = new ArrayList();
    private Handler mHandler = new Handler() { // from class: com.mohen.practice.view.DynamicPracticeHelperBoard.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (DynamicPracticeHelperBoard.this.mAttachFileAdapter != null) {
                DynamicPracticeHelperBoard.this.mAttachFileAdapter.notifyDataSetChanged();
            }
        }
    };
    private MediaHelper mMediaHelper = MediaHelper.getInstance();

    public void checkAchieve(int attachIndex) {
    }

    public DynamicPracticeHelperBoard(Context mContext, PracticeDetailActivity mInstance) {
        this.mContext = mContext;
        this.mInstance = mInstance;
    }

    public void init() {
        this.mWindowManager = (WindowManager) this.mContext.getSystemService("window");
        this.mParams = new WindowManager.LayoutParams();
        if (Build.VERSION.SDK_INT >= 26) {
            this.mParams.type = 2038;
        } else {
            this.mParams.type = FeatureDetector.PYRAMID_STAR;
        }
        this.mParams.flags = 40;
        this.mParams.format = -3;
        this.mParams.width = TIFFConstants.TIFFTAG_DOTRANGE;
        this.mParams.height = Opcodes.INVOKESTATIC;
        this.mParams.gravity = 53;
        this.mParams.y = 72;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        this.mInflater = layoutInflaterFrom;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.dynamic_practice_board_layout, (ViewGroup) null);
        this.mBoardView = viewInflate;
        this.llAttachLayout = (LinearLayout) viewInflate.findViewById(R.id.llAttachLayout);
        this.ivAttachSign = (ImageView) this.mBoardView.findViewById(R.id.ivAttachSign);
        this.curPosition = (TextView) this.mBoardView.findViewById(R.id.tvCurPosition);
        this.allPosition = (TextView) this.mBoardView.findViewById(R.id.tvAllPosition);
        this.lvAttachList = (ListView) this.mBoardView.findViewById(R.id.lvAttachList);
        this.llAttachLayout.setBackgroundResource(R.drawable.attach_background);
        this.ivAttachSign.setImageResource(R.drawable.attach_icon);
        this.curPosition.setTextColor(Color.parseColor("#4FA8FF"));
    }

    public void updateData(List<AttachFileUnit> attachs, int curTiOrder, int allTiNumber) {
        this.curPosition.setText((curTiOrder + 1) + "");
        this.allPosition.setText("/" + allTiNumber + "");
        this.tiOrder = curTiOrder;
        updateAdapter(attachs);
        new CheckFileWholeThread(attachs).start();
    }

    private void updateAdapter(List<AttachFileUnit> attachs) {
        MyAttachFileAdapter myAttachFileAdapter = this.mAttachFileAdapter;
        if (myAttachFileAdapter == null) {
            MyAttachFileAdapter myAttachFileAdapter2 = new MyAttachFileAdapter(this.mContext, attachs, this.mMediaHelper);
            this.mAttachFileAdapter = myAttachFileAdapter2;
            myAttachFileAdapter2.setInfo(this.uid, this.practiceInfo, this.curPlayAudioTiOrder, this.curPlayAudioListOrder, this.tiOrder, this.fileWholeSign);
            this.lvAttachList.setAdapter((ListAdapter) this.mAttachFileAdapter);
            return;
        }
        myAttachFileAdapter.setInfo(this.uid, this.practiceInfo, this.curPlayAudioTiOrder, this.curPlayAudioListOrder, this.tiOrder, this.fileWholeSign);
        this.mAttachFileAdapter.updateData(attachs);
    }

    public void open() {
        View view;
        try {
            WindowManager windowManager = this.mWindowManager;
            if (windowManager == null || (view = this.mBoardView) == null) {
                return;
            }
            windowManager.addView(view, this.mParams);
            setBoardStatus(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void reEnter() {
        View view;
        try {
            WindowManager windowManager = this.mWindowManager;
            if (windowManager == null || (view = this.mBoardView) == null) {
                return;
            }
            windowManager.addView(view, this.mParams);
            setBoardStatus(true);
            this.mMediaHelper.setMediaPlayer(null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void hide() {
        View view;
        try {
            WindowManager windowManager = this.mWindowManager;
            if (windowManager == null || (view = this.mBoardView) == null) {
                return;
            }
            windowManager.removeView(view);
            setBoardStatus(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void exit() {
        if (this.mMediaHelper.getMediaPlayer() != null) {
            this.mMediaHelper.stop();
            this.mMediaHelper.release();
        }
    }

    public boolean isBoardStatus() {
        return this.boardStatus;
    }

    public void setBoardStatus(boolean boardStatus) {
        this.boardStatus = boardStatus;
    }

    class CheckFileWholeThread extends Thread {
        private List<AttachFileUnit> attachs;

        public CheckFileWholeThread(List<AttachFileUnit> attachs) {
            this.attachs = attachs;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            try {
                DynamicPracticeHelperBoard.this.fileWholeSign.clear();
                for (int i = 0; i < this.attachs.size(); i++) {
                    if (!new File(this.attachs.get(i).getPath()).exists()) {
                        DynamicPracticeHelperBoard.this.fileWholeSign.add(false);
                    } else if (new MD5Utils().getFileMD5(this.attachs.get(i).getPath()).equalsIgnoreCase(this.attachs.get(i).getMd5())) {
                        DynamicPracticeHelperBoard.this.fileWholeSign.add(true);
                    } else {
                        DynamicPracticeHelperBoard.this.fileWholeSign.add(false);
                    }
                }
                DynamicPracticeHelperBoard.this.mHandler.sendEmptyMessage(0);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
