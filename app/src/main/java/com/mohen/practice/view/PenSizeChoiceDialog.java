package com.mohen.practice.view;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.mohen.practice.R;

/* JADX INFO: loaded from: classes2.dex */
public class PenSizeChoiceDialog extends Dialog {
    public static final int TYPE_BIG = 2;
    public static final int TYPE_MIDDLE = 1;
    public static final int TYPE_SMALL = 0;
    private static PenSizeChoiceDialog mPenSizeDilaog;
    private PenSizeChoiceCallback mCallback;
    private Context mContext;
    private RelativeLayout rlPenSizeBigLayout;
    private RelativeLayout rlPenSizeMiddleLayout;
    private RelativeLayout rlPenSizeSmallLayout;

    public interface PenSizeChoiceCallback {
        void choosePenSize(int type);
    }

    public void setPenSizeChoiceCallback(PenSizeChoiceCallback mCallback) {
        this.mCallback = mCallback;
    }

    public PenSizeChoiceDialog(Context context) {
        super(context);
    }

    public PenSizeChoiceDialog(Context context, int theme) {
        super(context, theme);
        this.mContext = context;
    }

    public static PenSizeChoiceDialog createDialog(Context context) {
        return createDialog(context, false);
    }

    public static PenSizeChoiceDialog createDialog(Context context, boolean cancel) {
        PenSizeChoiceDialog penSizeChoiceDialog = new PenSizeChoiceDialog(context, R.style.CustomDialog);
        mPenSizeDilaog = penSizeChoiceDialog;
        penSizeChoiceDialog.setContentView(R.layout.pen_size_choice_layout);
        mPenSizeDilaog.getWindow().getAttributes().gravity = 17;
        mPenSizeDilaog.setCancelable(cancel);
        return mPenSizeDilaog;
    }

    public void initView() {
        this.rlPenSizeSmallLayout = (RelativeLayout) findViewById(R.id.rlPenSizeSmallLayout);
        this.rlPenSizeMiddleLayout = (RelativeLayout) findViewById(R.id.rlPenSizeMiddleLayout);
        this.rlPenSizeBigLayout = (RelativeLayout) findViewById(R.id.rlPenSizeBigLayout);
        this.rlPenSizeSmallLayout.setOnClickListener(new MyClickLisnter());
        this.rlPenSizeMiddleLayout.setOnClickListener(new MyClickLisnter());
        this.rlPenSizeBigLayout.setOnClickListener(new MyClickLisnter());
    }

    private class MyClickLisnter implements View.OnClickListener {
        private MyClickLisnter() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PenSizeChoiceDialog.this.switchChooseWhenSelect(view.getId());
            if (PenSizeChoiceDialog.this.mCallback != null) {
                int i = 0;
                if (view.getId() != R.id.rlPenSizeSmallLayout) {
                    if (view.getId() == R.id.rlPenSizeMiddleLayout) {
                        i = 1;
                    } else if (view.getId() == R.id.rlPenSizeBigLayout) {
                        i = 2;
                    }
                }
                PenSizeChoiceDialog.this.mCallback.choosePenSize(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchChooseWhenSelect(int id) {
        this.rlPenSizeSmallLayout.setBackgroundResource(R.drawable.pen_size_choice_background_nor);
        this.rlPenSizeMiddleLayout.setBackgroundResource(R.drawable.pen_size_choice_background_nor);
        this.rlPenSizeBigLayout.setBackgroundResource(R.drawable.pen_size_choice_background_nor);
        if (id == R.id.rlPenSizeSmallLayout) {
            this.rlPenSizeSmallLayout.setBackgroundResource(R.drawable.pen_size_choice_background_sel);
        } else if (id == R.id.rlPenSizeMiddleLayout) {
            this.rlPenSizeMiddleLayout.setBackgroundResource(R.drawable.pen_size_choice_background_sel);
        } else if (id == R.id.rlPenSizeBigLayout) {
            this.rlPenSizeBigLayout.setBackgroundResource(R.drawable.pen_size_choice_background_sel);
        }
    }

    public void setCurPenSizeChoose(int type) {
        this.rlPenSizeSmallLayout.setBackgroundResource(R.drawable.pen_size_choice_background_nor);
        this.rlPenSizeMiddleLayout.setBackgroundResource(R.drawable.pen_size_choice_background_nor);
        this.rlPenSizeBigLayout.setBackgroundResource(R.drawable.pen_size_choice_background_nor);
        if (type == 0) {
            this.rlPenSizeSmallLayout.setBackgroundResource(R.drawable.pen_size_choice_background_sel);
        } else if (type == 1) {
            this.rlPenSizeMiddleLayout.setBackgroundResource(R.drawable.pen_size_choice_background_sel);
        } else if (type == 2) {
            this.rlPenSizeBigLayout.setBackgroundResource(R.drawable.pen_size_choice_background_sel);
        }
    }
}
