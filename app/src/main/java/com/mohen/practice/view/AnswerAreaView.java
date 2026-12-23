package com.mohen.practice.view;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mohen.practice.R;
import com.mohen.practice.entity.PaperAnswerEntity;

/* JADX INFO: loaded from: classes2.dex */
public class AnswerAreaView extends LinearLayout implements View.OnClickListener, View.OnLongClickListener {
    public static final int LAYOUT_ID = 2;
    public static final int ORDER_ID = 1;
    public static final int THRUMB_ID = 3;
    private PaperAnswerEntity entity;
    private ImageView ivThrumb;
    private LinearLayout llViewLayout;
    private Context mContext;
    private TextView tvOrder;

    @Override // android.view.View.OnClickListener
    public void onClick(View arg0) {
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        return false;
    }

    public AnswerAreaView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init(context);
    }

    public AnswerAreaView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    public AnswerAreaView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public AnswerAreaView(Context context, PaperAnswerEntity entity) {
        super(context);
        this.entity = entity;
        init(context);
    }

    private void init(Context context) {
        this.mContext = context;
        setOrientation(0);
    }

    public void addAllView() {
        this.tvOrder = new TextView(this.mContext);
        this.tvOrder.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.tvOrder.setText(this.entity.getOrder());
        this.tvOrder.setId(1);
        addView(this.tvOrder);
        LinearLayout linearLayout = new LinearLayout(this.mContext);
        this.llViewLayout = linearLayout;
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(this.entity.getWidth(), this.entity.getHeight()));
        this.llViewLayout.setBackgroundResource(R.drawable.answer_background);
        this.llViewLayout.setOrientation(0);
        this.llViewLayout.setId(2);
        addView(this.llViewLayout);
        this.ivThrumb = new ImageView(this.mContext);
        this.ivThrumb.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.ivThrumb.setScaleType(ImageView.ScaleType.FIT_START);
        this.ivThrumb.setId(3);
        this.ivThrumb.setOnClickListener(this);
        this.ivThrumb.setOnLongClickListener(this);
        this.llViewLayout.addView(this.ivThrumb);
    }

    public void setThrumb(String file) {
        ImageView imageView = this.ivThrumb;
        if (imageView != null) {
            imageView.setImageURI(Uri.parse("file://" + file));
        }
    }
}
