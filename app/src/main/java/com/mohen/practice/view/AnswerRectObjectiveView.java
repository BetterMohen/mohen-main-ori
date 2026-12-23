package com.mohen.practice.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.mohen.practice.MyApplication;
import com.mohen.practice.R;
import com.mohen.practice.activity.PracticeMainActivity;
import com.mohen.practice.cfg.Config;
import com.mohen.practice.cfg.PracticeHelper;
import com.mohen.practice.entity.PaperCorrectRectUnit;
import com.mohen.practice.entity.PrintTiRectUnit;
import java.lang.reflect.Method;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AnswerRectObjectiveView extends LinearLayout implements View.OnClickListener {
    public static final int MSG_LOAD_ANSWER = 0;
    public static final int OPERATION_EDITTEXT_ID = 13301;
    private String answerCfg;
    private Bitmap bitmap;
    private EditText etObjectiveInput;
    private ChoiceAlertDialog mChoiceDialog;
    private Context mContext;
    private Handler mHandler;
    private PracticeMainActivity mInstance;
    private PrintTiRectUnit mRectUnit;
    private PaperCorrectRectUnit mUnit;
    private String practiceInfo;
    private int practiceStatus;
    private String uid;

    private void updateViewStatus() {
    }

    public AnswerRectObjectiveView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.mHandler = new Handler() { // from class: com.mohen.practice.view.AnswerRectObjectiveView.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                if (msg.what == 0) {
                    if (AnswerRectObjectiveView.this.practiceStatus != 0 && AnswerRectObjectiveView.this.practiceStatus != 1) {
                        if (AnswerRectObjectiveView.this.mUnit != null) {
                            AnswerRectObjectiveView answerRectObjectiveView = AnswerRectObjectiveView.this;
                            answerRectObjectiveView.setCorrectResult(answerRectObjectiveView.mUnit.getAnswer(), AnswerRectObjectiveView.this.mUnit.getRightAnswer());
                            return;
                        }
                        return;
                    }
                    AnswerRectObjectiveView answerRectObjectiveView2 = AnswerRectObjectiveView.this;
                    answerRectObjectiveView2.setTempAnswer(answerRectObjectiveView2.answerCfg);
                }
            }
        };
        init(context);
    }

    public AnswerRectObjectiveView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mHandler = new Handler() { // from class: com.mohen.practice.view.AnswerRectObjectiveView.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                if (msg.what == 0) {
                    if (AnswerRectObjectiveView.this.practiceStatus != 0 && AnswerRectObjectiveView.this.practiceStatus != 1) {
                        if (AnswerRectObjectiveView.this.mUnit != null) {
                            AnswerRectObjectiveView answerRectObjectiveView = AnswerRectObjectiveView.this;
                            answerRectObjectiveView.setCorrectResult(answerRectObjectiveView.mUnit.getAnswer(), AnswerRectObjectiveView.this.mUnit.getRightAnswer());
                            return;
                        }
                        return;
                    }
                    AnswerRectObjectiveView answerRectObjectiveView2 = AnswerRectObjectiveView.this;
                    answerRectObjectiveView2.setTempAnswer(answerRectObjectiveView2.answerCfg);
                }
            }
        };
        init(context);
    }

    public AnswerRectObjectiveView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mHandler = new Handler() { // from class: com.mohen.practice.view.AnswerRectObjectiveView.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                if (msg.what == 0) {
                    if (AnswerRectObjectiveView.this.practiceStatus != 0 && AnswerRectObjectiveView.this.practiceStatus != 1) {
                        if (AnswerRectObjectiveView.this.mUnit != null) {
                            AnswerRectObjectiveView answerRectObjectiveView = AnswerRectObjectiveView.this;
                            answerRectObjectiveView.setCorrectResult(answerRectObjectiveView.mUnit.getAnswer(), AnswerRectObjectiveView.this.mUnit.getRightAnswer());
                            return;
                        }
                        return;
                    }
                    AnswerRectObjectiveView answerRectObjectiveView2 = AnswerRectObjectiveView.this;
                    answerRectObjectiveView2.setTempAnswer(answerRectObjectiveView2.answerCfg);
                }
            }
        };
        init(context);
    }

    public AnswerRectObjectiveView(Context context, ChoiceAlertDialog mChoiceDialog, String uid, String practiceInfo, Bitmap bitmap, PrintTiRectUnit mRectUnit, PracticeMainActivity mInstance) {
        super(context);
        this.mHandler = new Handler() { // from class: com.mohen.practice.view.AnswerRectObjectiveView.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                if (msg.what == 0) {
                    if (AnswerRectObjectiveView.this.practiceStatus != 0 && AnswerRectObjectiveView.this.practiceStatus != 1) {
                        if (AnswerRectObjectiveView.this.mUnit != null) {
                            AnswerRectObjectiveView answerRectObjectiveView = AnswerRectObjectiveView.this;
                            answerRectObjectiveView.setCorrectResult(answerRectObjectiveView.mUnit.getAnswer(), AnswerRectObjectiveView.this.mUnit.getRightAnswer());
                            return;
                        }
                        return;
                    }
                    AnswerRectObjectiveView answerRectObjectiveView2 = AnswerRectObjectiveView.this;
                    answerRectObjectiveView2.setTempAnswer(answerRectObjectiveView2.answerCfg);
                }
            }
        };
        this.mInstance = mInstance;
        this.mChoiceDialog = mChoiceDialog;
        this.uid = uid;
        this.practiceInfo = practiceInfo;
        this.bitmap = bitmap;
        this.mRectUnit = mRectUnit;
        init(context);
    }

    public static int getObjectiveWidth() {
        return MyApplication.getDeviceStyle() == 22 ? 120 : 80;
    }

    public static int getObjectiveHeight() {
        return MyApplication.getDeviceStyle() == 22 ? 54 : 36;
    }

    public void iShouldDo(int practiceStatus, String answerCfg, PaperCorrectRectUnit mUnit) {
        this.practiceStatus = practiceStatus;
        this.answerCfg = answerCfg;
        this.mUnit = mUnit;
        updateViewStatus();
        this.mHandler.sendEmptyMessageDelayed(0, 10L);
    }

    private void init(Context context) {
        this.mContext = context;
        setOrientation(1);
    }

    public void addView() {
        EditText editText = new EditText(this.mContext);
        this.etObjectiveInput = editText;
        editText.setLayoutParams(new LinearLayout.LayoutParams((int) (this.mRectUnit.getWidth() * MyApplication.getPracticeScale()), (int) (this.mRectUnit.getHeight() * MyApplication.getPracticeScale())));
        this.etObjectiveInput.setId(OPERATION_EDITTEXT_ID);
        this.etObjectiveInput.setPadding(0, 0, 0, 0);
        this.etObjectiveInput.setGravity(17);
        if (Config.isPad(this.mContext)) {
            if (MyApplication.getDeviceStyle() == 7) {
                this.etObjectiveInput.setTextSize(14.0f);
            } else {
                this.etObjectiveInput.setTextSize(16.0f);
            }
        } else {
            this.etObjectiveInput.setTextSize(12.0f);
        }
        this.etObjectiveInput.setSingleLine(true);
        this.etObjectiveInput.setTextColor(-16777216);
        if (MyApplication.getUiMode() == 0) {
            this.etObjectiveInput.setBackgroundResource(R.drawable.answer_rect_objective_input);
        } else if (MyApplication.getUiMode() == 1) {
            this.etObjectiveInput.setBackgroundResource(R.drawable.answer_rect_objective_input_eyes);
        }
        this.etObjectiveInput.setFocusable(true);
        this.etObjectiveInput.setFocusableInTouchMode(true);
        this.etObjectiveInput.setCursorVisible(true);
        setEidtTextInputSign();
        this.etObjectiveInput.setOnTouchListener(new View.OnTouchListener() { // from class: com.mohen.practice.view.AnswerRectObjectiveView.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                AnswerRectObjectiveView.this.mChoiceDialog.setChoiceCallback(new ChoiceAlertDialog.ChoiceCallback() { // from class: com.mohen.practice.view.AnswerRectObjectiveView.2.1
                    @Override // com.mohen.practice.view.ChoiceAlertDialog.ChoiceCallback
                    public void chooseAnswer(String answer) {
                        AnswerRectObjectiveView.this.setAnswer(answer);
                    }
                });
                AnswerRectObjectiveView.this.mChoiceDialog.show();
                AnswerRectObjectiveView.this.mChoiceDialog.loadChoice(AnswerRectObjectiveView.this.getAnswer());
                return false;
            }
        });
        this.etObjectiveInput.addTextChangedListener(new EditTextChanged());
        addView(this.etObjectiveInput);
    }

    public void setCorrectResult(String myAnswer, String rightAnswer) {
        EditText editText = this.etObjectiveInput;
        if (editText != null) {
            editText.setText(myAnswer.toUpperCase());
        }
    }

    public PrintTiRectUnit getmRectUnit() {
        return this.mRectUnit;
    }

    public void setTempAnswer(String cfg) {
        if (cfg == null || cfg.equals("")) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(cfg);
            for (int i = 0; i < jSONArray.length(); i++) {
                if (jSONArray.getJSONObject(i).getString("name").equals(PracticeHelper.SUBMIT_LOCUS_SIGN)) {
                    JSONObject jSONObject = new JSONObject(jSONArray.getJSONObject(i).getString("cfg"));
                    if (this.mRectUnit.getTiId() == jSONObject.getInt("id") && this.mRectUnit.getRectId() == jSONObject.getInt("index") && this.mRectUnit.getSid() == jSONObject.getInt("sid")) {
                        setAnswer(jSONObject.getString("answer"));
                        return;
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void cancelEdit() {
        this.etObjectiveInput.setEnabled(false);
    }

    public String getAnswer() {
        return this.etObjectiveInput.getText().toString().toUpperCase();
    }

    public void setAnswer(String answer) {
        EditText editText = this.etObjectiveInput;
        if (editText != null) {
            editText.setText(answer.toUpperCase());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        v.getId();
    }

    class EditTextChanged implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence arg0, int arg1, int arg2, int arg3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence arg0, int arg1, int arg2, int arg3) {
        }

        EditTextChanged() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable arg0) {
            ((PracticeMainActivity) AnswerRectObjectiveView.this.mContext).saveTempAnswer();
        }
    }

    private void setEidtTextInputSign() {
        if (Build.VERSION.SDK_INT <= 10) {
            this.etObjectiveInput.setInputType(0);
            return;
        }
        ((AppCompatActivity) this.mContext).getWindow().setSoftInputMode(3);
        try {
            Method method = EditText.class.getMethod("setShowSoftInputOnFocus", Boolean.TYPE);
            method.setAccessible(true);
            method.invoke(this.etObjectiveInput, false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
