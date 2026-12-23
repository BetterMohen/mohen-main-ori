package com.mohen.edu.main.view;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.asm.Opcodes;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.mohen.edu.main.util.DataUtils;
import com.mohen.secret.MoHenSecret;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class PasswordManagerDialog extends Dialog {
    private EditText etPassword;
    private OnPasswordDialogListener listener;

    public interface OnPasswordDialogListener {
        void onCancel();

        void onConfirm(String str);
    }

    public PasswordManagerDialog(Context context) {
        super(context);
        init(context);
    }

    public PasswordManagerDialog(Context context, String str) {
        super(context);
        init(context, str);
    }

    private void init(Context context) {
        init(context, MoHenSecret.executeEncrypt(context, DataUtils.generateSixDigitPwd()));
    }

    private void init(Context context, String str) {
        requestWindowFeature(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        int iDp = dp(20);
        linearLayout.setPadding(iDp, iDp, iDp, iDp);
        linearLayout.setBackground(makeRoundBackground(-1, dp(16)));
        setContentView(linearLayout);
        ImageView imageView = new ImageView(context);
        int iDp2 = dp(Opcodes.IF_ICMPNE);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(iDp2, iDp2));
        Bitmap bitmapGenerateBitmap = generateBitmap(str, 400, 400);
        if (bitmapGenerateBitmap != null) {
            imageView.setImageBitmap(bitmapGenerateBitmap);
        }
        linearLayout.addView(imageView);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dp(300), -2);
        layoutParams.leftMargin = dp(24);
        linearLayout2.setLayoutParams(layoutParams);
        linearLayout.addView(linearLayout2);
        TextView textView = new TextView(context);
        textView.setText("请使用手机端软件扫码获取密码");
        textView.setTextColor(-13421773);
        textView.setTextSize(2, 16.0f);
        textView.setGravity(17);
        linearLayout2.addView(textView);
        EditText editText = new EditText(context);
        this.etPassword = editText;
        editText.setHint("请输入密码");
        this.etPassword.setTextSize(2, 14.0f);
        this.etPassword.setTextColor(-13421773);
        this.etPassword.setHintTextColor(-6710887);
        this.etPassword.setSingleLine(true);
        this.etPassword.setInputType(129);
        this.etPassword.setPadding(dp(12), 0, dp(12), 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-657931);
        gradientDrawable.setCornerRadius(dp(8));
        gradientDrawable.setStroke(dp(1), -2236963);
        this.etPassword.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, dp(44));
        layoutParams2.topMargin = dp(16);
        linearLayout2.addView(this.etPassword, layoutParams2);
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, dp(44));
        layoutParams3.topMargin = dp(20);
        linearLayout2.addView(linearLayout3, layoutParams3);
        TextView textViewMakeButton = makeButton(context, "取消", -6381922);
        linearLayout3.addView(textViewMakeButton, new LinearLayout.LayoutParams(0, -1, 1.0f));
        linearLayout3.addView(new View(context), new LinearLayout.LayoutParams(dp(12), -1));
        TextView textViewMakeButton2 = makeButton(context, "确定", -11751600);
        linearLayout3.addView(textViewMakeButton2, new LinearLayout.LayoutParams(0, -1, 1.0f));
        textViewMakeButton.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.view.PasswordManagerDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PasswordManagerDialog.this.dismiss();
                if (PasswordManagerDialog.this.listener != null) {
                    PasswordManagerDialog.this.listener.onCancel();
                }
            }
        });
        textViewMakeButton2.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.view.PasswordManagerDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String strTrim = PasswordManagerDialog.this.etPassword.getText().toString().trim();
                PasswordManagerDialog.this.dismiss();
                if (PasswordManagerDialog.this.listener != null) {
                    PasswordManagerDialog.this.listener.onConfirm(strTrim);
                }
            }
        });
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 17;
            window.setAttributes(attributes);
        }
    }

    public void setOnPasswordDialogListener(OnPasswordDialogListener onPasswordDialogListener) {
        this.listener = onPasswordDialogListener;
    }

    public EditText getPasswordEditText() {
        return this.etPassword;
    }

    private GradientDrawable makeRoundBackground(int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(i2);
        return gradientDrawable;
    }

    private TextView makeButton(Context context, String str, int i) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setTextSize(2, 15.0f);
        textView.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(dp(22));
        textView.setBackground(gradientDrawable);
        return textView;
    }

    private Bitmap generateBitmap(String str, int i, int i2) {
        QRCodeWriter qRCodeWriter = new QRCodeWriter();
        new HashMap().put(EncodeHintType.CHARACTER_SET, "utf-8");
        try {
            BitMatrix bitMatrixEncode = qRCodeWriter.encode(str, BarcodeFormat.QR_CODE, i, i2);
            int[] iArr = new int[i * i2];
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < i; i4++) {
                    if (bitMatrixEncode.get(i4, i3)) {
                        iArr[(i3 * i) + i4] = -16777216;
                    } else {
                        iArr[(i3 * i) + i4] = -1;
                    }
                }
            }
            return Bitmap.createBitmap(iArr, 0, i, i, i2, Bitmap.Config.RGB_565);
        } catch (WriterException e) {
            e.printStackTrace();
            return null;
        }
    }

    private int dp(int i) {
        return (int) TypedValue.applyDimension(1, i, getContext().getResources().getDisplayMetrics());
    }
}
