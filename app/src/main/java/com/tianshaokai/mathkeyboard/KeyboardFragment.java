package com.tianshaokai.mathkeyboard;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.DialogFragment;
import com.itextpdf.text.html.HtmlTags;
import com.mohen.ink.InkInputMode;
import com.mohen.ink.InkView;
import com.mohen.practice.R;
import com.mohen.practice.activity.DrawPicActivity;
import com.mohen.practice.cfg.PracticeHelper;
import com.tianshaokai.mathkeyboard.adapter.LineAnswer;
import com.tianshaokai.mathkeyboard.adapter.LineAnswerAdapter;
import com.tianshaokai.mathkeyboard.manager.Assembles;
import com.tianshaokai.mathkeyboard.manager.ConvertResult;
import com.tianshaokai.mathkeyboard.manager.LateXConfig;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import com.tianshaokai.mathkeyboard.manager.MathFormula;
import com.tianshaokai.mathkeyboard.manager.Parser;
import com.tianshaokai.mathkeyboard.manager.ViewAssembleManager;
import com.tianshaokai.mathkeyboard.utils.Base64Utils;
import com.tianshaokai.mathkeyboard.utils.BitmapUtil;
import com.tianshaokai.mathkeyboard.utils.Config;
import com.tianshaokai.mathkeyboard.utils.FileUtil;
import com.tianshaokai.mathkeyboard.utils.KeyboardPenUtils;
import com.tianshaokai.mathkeyboard.utils.LatexUtil;
import com.tianshaokai.mathkeyboard.utils.NoDoubleClickListener;
import com.tianshaokai.mathkeyboard.utils.RichText;
import com.tianshaokai.mathkeyboard.utils.ViewUtils;
import com.tianshaokai.mathkeyboard.widget.BorderTextView;
import com.tianshaokai.mathkeyboard.widget.CommonCheckBox;
import com.tianshaokai.mathkeyboard.widget.CommonTextView;
import com.tianshaokai.mathkeyboard.widget.EditView;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class KeyboardFragment extends DialogFragment {
    public static final String BROADCAST_NOTIFY_CAPTURE = "broadcast_notify_capture";
    public static final String BROADCAST_NOTIFY_END_CAPTURE = "broadcast_notify_end_capture";
    public static final String TAG = "johnson";
    private Button btnBack;
    private Button btnComma;
    private Button btnDelete;
    private Button btnDivision;
    private Button btnEqual;
    private Button btnLatterA;
    private Button btnLatterB;
    private Button btnLatterC;
    private Button btnLatterD;
    private Button btnLatterE;
    private Button btnLatterF;
    private Button btnLatterG;
    private Button btnLatterH;
    private Button btnLatterI;
    private Button btnLatterJ;
    private Button btnLatterK;
    private Button btnLatterL;
    private Button btnLatterM;
    private Button btnLatterN;
    private Button btnLatterO;
    private Button btnLatterP;
    private Button btnLatterQ;
    private Button btnLatterR;
    private Button btnLatterS;
    private Button btnLatterT;
    private Button btnLatterU;
    private Button btnLatterV;
    private Button btnLatterW;
    private Button btnLatterX;
    private Button btnLatterY;
    private Button btnLatterZ;
    private Button btnLowerUpperCase;
    private Button btnMinus;
    private Button btnMultiplication;
    private Button btnPlus;
    private CheckBox cbChoiceA;
    private CheckBox cbChoiceB;
    private CheckBox cbChoiceC;
    private CheckBox cbChoiceD;
    private CheckBox cbChoiceE;
    private CheckBox cbChoiceF;
    private CheckBox cbChoiceG;
    private CheckBox cbChoiceH;
    private CheckBox cbChoiceI;
    private CheckBox cbChoiceJ;
    private CheckBox cbChoiceRight;
    private CheckBox cbChoiceWrong;
    private CommonCheckBox cbClear;
    private CommonTextView cbEraser;
    private CommonCheckBox cbSet;
    private Dialog dialog;
    private EditView evLatexView;
    private HorizontalScrollView hsvLatex;
    private TextView ivAbsoluteValue;
    private TextView ivCirc;
    private TextView ivDelete1;
    private TextView ivDelete2;
    private TextView ivDelete3;
    private TextView ivEquation;
    private TextView ivEquation_3;
    private TextView ivFraction;
    private TextView ivFraction_aglebra;
    private TextView ivMinute;
    private TextView ivPower;
    private TextView ivPower10;
    private TextView ivPower2;
    private TextView ivPower2_algebra;
    private TextView ivPowerX2;
    private ImageView ivRecordPlay;
    private ImageView ivRecordReset;
    private ImageView ivRecordSign;
    private ImageView ivRecrodStart;
    private TextView ivSecond;
    private TextView ivSqrt;
    private TextView ivSqrt2;
    private TextView ivSqrt2_algebra;
    private TextView ivSubScript;
    private TextView ivSubScriptX1;
    private TextView ivSubScriptX2;
    private ImageView ivToSystemKeyboard;
    private LinearLayout llAll;
    private LinearLayout llDefaultLayout;
    private LinearLayout llGeometryLayout;
    private LinearLayout llLatterKeyBoardLayout;
    private LinearLayout llMathKeyBoardLayout;
    private LinearLayout llObjectiveId;
    private LinearLayout llRecordLayout;
    private LinearLayout llRecrodHint;
    private ListView lvWriteView;
    private InkView mInkView;
    private KeyboardObjectiveCallback mKeyboardObjectiveCallback;
    private KeyboardSubjectiveCallback mKeyboardSubjectiveCallback;
    private KeyboardSwitchToSystemCallback mKeyboardSwitchToSystemCallback;
    private LineAnswerAdapter mLineAnswerAdapter;
    private FragmentListener mListener;
    private String originContent;
    private RelativeLayout rlPenBig;
    private RelativeLayout rlPenMiddle;
    private RelativeLayout rlPenSmall;
    private RelativeLayout rlShowInputLayout;
    private RelativeLayout rlSwitchIcon;
    private RelativeLayout rlWriteLayout;
    private String tempAnswer;
    private List<LineAnswer> tempLineAnswers;
    private String tempThrumb;
    private LinearLayout tlAlgebraLayout;
    private TextView tvAddSubtract;
    private TextView tvAlgebra;
    private TextView tvAlpha;
    private TextView tvAngle;
    private TextView tvApprox;
    private TextView tvArc;
    private TextView tvBecause;
    private TextView tvBeta;
    private TextView tvBracketsLeft;
    private TextView tvBracketsRight;
    private TextView tvCircle;
    private TextView tvColon;
    private TextView tvComma;
    private TextView tvConfirm;
    private TextView tvCong;
    private TextView tvCosine;
    private TextView tvDecimalPoint;
    private TextView tvDefault;
    private TextView tvDelta;
    private TextView tvDivision;
    private TextView tvDoubleLine;
    private TextView tvEqual;
    private TextView tvGeometry;
    private TextView tvGreaterAndEqual;
    private TextView tvGreaterThan;
    private CommonTextView tvInputSwitch;
    private TextView tvLessThan;
    private TextView tvLessThanAndEqual;
    private TextView tvLetter;
    private TextView tvMiddleBracketsLeft;
    private TextView tvMiddleBracketsRight;
    private TextView tvMinus;
    private TextView tvMultiplication;
    private TextView tvNotEqual;
    private TextView tvNum0;
    private TextView tvNum1;
    private TextView tvNum2;
    private TextView tvNum3;
    private TextView tvNum4;
    private TextView tvNum5;
    private TextView tvNum6;
    private TextView tvNum7;
    private TextView tvNum8;
    private TextView tvNum9;
    private TextView tvOutSide;
    private TextView tvPercent;
    private TextView tvPerp;
    private CommonTextView tvPhoto;
    private TextView tvPi;
    private TextView tvPiR2;
    private TextView tvPlus;
    private TextView tvProduct;
    private TextView tvRecord;
    private TextView tvRecordHintText;
    private TextView tvSim;
    private TextView tvSine;
    private TextView tvSum;
    private TextView tvTangent;
    private TextView tvTherefore;
    private TextView tvTheta;
    private TextView tvTriangle;
    private String userId;
    private KeyboardParams keyboardType = KeyboardParams.OBJECTIVE;
    private boolean isOld = true;
    private InputParams inputType = InputParams.HANDWRITE;
    private List<CheckBox> checkBoxs = new ArrayList();
    private List<LineAnswer> lineAnswers = new ArrayList();
    private LineAnswer selectLineAnswer = null;
    private boolean responseDismiss = true;
    private boolean isShowRecord = false;
    private int recordTime = 0;
    private boolean hasMoveUp = false;
    private boolean hasStartRecord = false;
    private long startTime = 0;
    private String[] upperLatter = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z"};
    private String[] lowerLatter = {HtmlTags.f215A, HtmlTags.f216B, "c", "d", "e", "f", "g", "h", HtmlTags.f226I, "j", "k", "l", "m", "n", "o", "p", "q", "r", HtmlTags.f230S, "t", HtmlTags.f234U, "v", "w", "x", "y", "z"};
    private boolean toUpperKeyboard = true;
    private List<Button> latterViewList = new ArrayList();
    private View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tianshaokai.mathkeyboard.KeyboardFragment.5
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            int id = v.getId();
            if (id == R.id.rlPenSmall) {
                InkView.setMode(InkInputMode.INKING);
                KeyboardPenUtils.setPenStrokeSizeSmall(KeyboardFragment.this.mInkView, LatexUtil.getDeviceStyle());
                KeyboardFragment.this.rlPenSmall.setBackgroundResource(R.drawable.keyboard_choice_background_sel);
                KeyboardFragment.this.rlPenMiddle.setBackgroundResource(R.drawable.keyboard_choice_background_nor);
                KeyboardFragment.this.rlPenBig.setBackgroundResource(R.drawable.keyboard_choice_background_nor);
                KeyboardFragment.this.cbEraser.setBackgroundResource(R.drawable.keyboard_choice_background_nor);
            } else if (id == R.id.rlPenMiddle) {
                InkView.setMode(InkInputMode.INKING);
                KeyboardPenUtils.setPenStrokeSizeMiddle(KeyboardFragment.this.mInkView, LatexUtil.getDeviceStyle());
                KeyboardFragment.this.rlPenSmall.setBackgroundResource(R.drawable.keyboard_choice_background_nor);
                KeyboardFragment.this.rlPenMiddle.setBackgroundResource(R.drawable.keyboard_choice_background_sel);
                KeyboardFragment.this.rlPenBig.setBackgroundResource(R.drawable.keyboard_choice_background_nor);
                KeyboardFragment.this.cbEraser.setBackgroundResource(R.drawable.keyboard_choice_background_nor);
            } else if (id == R.id.rlPenBig) {
                InkView.setMode(InkInputMode.INKING);
                KeyboardPenUtils.setPenStrokeSizeBig(KeyboardFragment.this.mInkView, LatexUtil.getDeviceStyle());
                KeyboardFragment.this.rlPenSmall.setBackgroundResource(R.drawable.keyboard_choice_background_nor);
                KeyboardFragment.this.rlPenMiddle.setBackgroundResource(R.drawable.keyboard_choice_background_nor);
                KeyboardFragment.this.rlPenBig.setBackgroundResource(R.drawable.keyboard_choice_background_sel);
                KeyboardFragment.this.cbEraser.setBackgroundResource(R.drawable.keyboard_choice_background_nor);
            } else if (id == R.id.cbEraser) {
                InkView.setMode(InkInputMode.ERASING);
                KeyboardFragment.this.rlPenSmall.setBackgroundResource(R.drawable.keyboard_choice_background_nor);
                KeyboardFragment.this.rlPenMiddle.setBackgroundResource(R.drawable.keyboard_choice_background_nor);
                KeyboardFragment.this.rlPenBig.setBackgroundResource(R.drawable.keyboard_choice_background_nor);
                KeyboardFragment.this.cbEraser.setBackgroundResource(R.drawable.keyboard_choice_background_sel);
            }
            if (id == R.id.tvPhoto) {
                if (KeyboardFragment.this.mKeyboardSubjectiveCallback != null) {
                    KeyboardFragment.this.mKeyboardSubjectiveCallback.takePhoto(LatexUtil.getMd5());
                    return;
                }
                return;
            }
            if (id == R.id.tvInputSwitch) {
                if (!KeyboardFragment.this.tvInputSwitch.getText().toString().equalsIgnoreCase(KeyboardFragment.this.getString(R.string.switch_write_icon))) {
                    if (KeyboardFragment.this.tvInputSwitch.getText().toString().equalsIgnoreCase(KeyboardFragment.this.getString(R.string.switch_keyboard_icon))) {
                        Log.d("johnson", "current is keyboard");
                        KeyboardFragment.this.tvInputSwitch.setText(KeyboardFragment.this.getString(R.string.switch_write_icon));
                        KeyboardFragment.this.switchInputKeyboard(false);
                        return;
                    }
                    return;
                }
                Log.d("johnson", "current is write");
                KeyboardFragment.this.tvInputSwitch.setText(KeyboardFragment.this.getString(R.string.switch_keyboard_icon));
                KeyboardFragment.this.switchInputKeyboard(true);
                return;
            }
            if (id == R.id.ivRecordPlay) {
                if (KeyboardFragment.this.mKeyboardSubjectiveCallback != null) {
                    KeyboardFragment.this.mKeyboardSubjectiveCallback.playRecord();
                    return;
                }
                return;
            }
            if (id == R.id.ivRecordReset) {
                if (KeyboardFragment.this.mKeyboardSubjectiveCallback != null) {
                    KeyboardFragment.this.mKeyboardSubjectiveCallback.resetRecord();
                    return;
                }
                return;
            }
            if (id == R.id.tvConfirm) {
                Log.d("johnson", "confirm click isOld is " + KeyboardFragment.this.isOld);
                KeyboardFragment.this.responseDismiss = false;
                if (KeyboardFragment.this.isOld) {
                    if (KeyboardFragment.this.tvConfirm.getText().toString().equals("关闭")) {
                        KeyboardFragment.this.dismiss();
                        return;
                    }
                    ConvertResult latexString = ViewAssembleManager.getInstance().toLatexString();
                    if (latexString.isSuccess) {
                        String str = "$$" + latexString.message + "$$";
                        Log.d("johnson", "导出公式为：" + str);
                        if (KeyboardFragment.this.mListener != null) {
                            KeyboardFragment.this.mListener.onFragmentDismiss(str);
                        }
                        if (KeyboardFragment.this.tvOutSide != null) {
                            KeyboardFragment.this.tvOutSide.setTag(str);
                            String strAnalysisLatex = LatexUtil.analysisLatex(KeyboardFragment.this.getContext(), str, 0);
                            Log.d("johnson", "content is " + strAnalysisLatex);
                            RichText.fromHtml(strAnalysisLatex).with(KeyboardFragment.this.getContext()).into(KeyboardFragment.this.tvOutSide, null);
                        } else {
                            LatexUtil.analysisLatex(KeyboardFragment.this.getContext(), str, 0);
                            Log.d("johnson", "content is " + str);
                        }
                        KeyboardFragment.this.dismiss();
                        return;
                    }
                    Toast.makeText(KeyboardFragment.this.getContext(), "导出失败", 0);
                    return;
                }
                Log.d("johnson", "inputType is " + KeyboardFragment.this.inputType);
                if (KeyboardFragment.this.inputType == InputParams.HANDWRITE) {
                    if (KeyboardFragment.this.tvConfirm.getText().toString().equals("关闭")) {
                        if (KeyboardFragment.this.mKeyboardSubjectiveCallback != null) {
                            KeyboardFragment.this.mKeyboardSubjectiveCallback.setSubjectiveAnswer(2, "", "", null);
                        }
                        KeyboardFragment.this.dismiss();
                        return;
                    }
                    BitmapUtil.makeLineAnswerBitmap(LatexUtil.getMd5(), KeyboardFragment.this.lineAnswers, new BitmapUtil.LineAnswerCallback() { // from class: com.tianshaokai.mathkeyboard.KeyboardFragment.5.1
                        @Override // com.tianshaokai.mathkeyboard.utils.BitmapUtil.LineAnswerCallback
                        public void onMakeLineAnswerAchieve(String file) {
                            if (KeyboardFragment.this.mKeyboardSubjectiveCallback != null) {
                                if (file.equalsIgnoreCase("")) {
                                    KeyboardFragment.this.mKeyboardSubjectiveCallback.setSubjectiveAnswer(2, "", "", null);
                                } else {
                                    KeyboardFragment.this.mKeyboardSubjectiveCallback.setSubjectiveAnswer(2, "", Base64Utils.imageToBase64(file), KeyboardFragment.this.lineAnswers);
                                }
                            }
                            KeyboardFragment.this.dismiss();
                        }
                    });
                    return;
                }
                if (KeyboardFragment.this.inputType != InputParams.RECORD) {
                    if (KeyboardFragment.this.tvConfirm.getText().toString().equals("关闭")) {
                        KeyboardFragment.this.dismiss();
                        return;
                    }
                    ConvertResult latexString2 = ViewAssembleManager.getInstance().toLatexString();
                    if (latexString2.isSuccess) {
                        String strAnalysisLatex2 = "$$" + latexString2.message + "$$";
                        Log.d("johnson", "导出公式为：" + strAnalysisLatex2);
                        if (KeyboardFragment.this.mListener != null) {
                            KeyboardFragment.this.mListener.onFragmentDismiss(strAnalysisLatex2);
                        }
                        if (KeyboardFragment.this.tvOutSide != null) {
                            KeyboardFragment.this.tvOutSide.setTag(strAnalysisLatex2);
                            strAnalysisLatex2 = LatexUtil.analysisLatex(KeyboardFragment.this.getContext(), strAnalysisLatex2, 0);
                            Log.d("johnson", "content is " + strAnalysisLatex2);
                            RichText.fromHtml(strAnalysisLatex2).with(KeyboardFragment.this.getContext()).into(KeyboardFragment.this.tvOutSide, null);
                        } else {
                            LatexUtil.analysisLatex(KeyboardFragment.this.getContext(), strAnalysisLatex2, 0);
                            Log.d("johnson", "content is " + strAnalysisLatex2);
                        }
                        if (KeyboardFragment.this.mKeyboardSubjectiveCallback != null) {
                            KeyboardFragment.this.mKeyboardSubjectiveCallback.setSubjectiveAnswer(6, strAnalysisLatex2, Base64Utils.imageToBase64(LatexUtil.getAnswerInputPath(LatexUtil.getMd5())), null);
                        }
                        KeyboardFragment.this.clearLocusTempAnswer();
                        KeyboardFragment.this.dismiss();
                        return;
                    }
                    Toast.makeText(KeyboardFragment.this.getContext(), "导出失败", 0);
                    return;
                }
                Log.d("johnson", "input audio");
                if (KeyboardFragment.this.tvConfirm.getText().toString().equals("关闭")) {
                    if (KeyboardFragment.this.mKeyboardSubjectiveCallback != null) {
                        KeyboardFragment.this.mKeyboardSubjectiveCallback.setSubjectiveAnswer(3, LatexUtil.getMd5(), "", null);
                    }
                    KeyboardFragment.this.dismiss();
                    return;
                }
                return;
            }
            if (id == R.id.tvDefault) {
                KeyboardFragment.this.inputType = InputParams.OTHER;
                KeyboardFragment.this.llMathKeyBoardLayout.setVisibility(0);
                KeyboardFragment.this.llDefaultLayout.setVisibility(0);
                KeyboardFragment.this.tlAlgebraLayout.setVisibility(8);
                KeyboardFragment.this.llGeometryLayout.setVisibility(8);
                KeyboardFragment.this.llLatterKeyBoardLayout.setVisibility(8);
                KeyboardFragment.this.llRecordLayout.setVisibility(8);
                KeyboardFragment.this.llMathKeyBoardLayout.invalidate();
                if (!v.isSelected()) {
                    KeyboardFragment.this.tvDefault.setSelected(true);
                }
                KeyboardFragment.this.tvAlgebra.setSelected(false);
                KeyboardFragment.this.tvGeometry.setSelected(false);
                KeyboardFragment.this.tvLetter.setSelected(false);
                KeyboardFragment.this.tvRecord.setSelected(false);
                return;
            }
            if (id == R.id.tvAlgebra) {
                KeyboardFragment.this.inputType = InputParams.OTHER;
                KeyboardFragment.this.llMathKeyBoardLayout.setVisibility(0);
                KeyboardFragment.this.llDefaultLayout.setVisibility(8);
                KeyboardFragment.this.tlAlgebraLayout.setVisibility(0);
                KeyboardFragment.this.llGeometryLayout.setVisibility(8);
                KeyboardFragment.this.llLatterKeyBoardLayout.setVisibility(8);
                KeyboardFragment.this.llRecordLayout.setVisibility(8);
                KeyboardFragment.this.llMathKeyBoardLayout.invalidate();
                if (!v.isSelected()) {
                    KeyboardFragment.this.tvAlgebra.setSelected(true);
                }
                KeyboardFragment.this.tvDefault.setSelected(false);
                KeyboardFragment.this.tvGeometry.setSelected(false);
                KeyboardFragment.this.tvLetter.setSelected(false);
                KeyboardFragment.this.tvRecord.setSelected(false);
                return;
            }
            if (id == R.id.tvGeometry) {
                KeyboardFragment.this.inputType = InputParams.OTHER;
                KeyboardFragment.this.llMathKeyBoardLayout.setVisibility(0);
                KeyboardFragment.this.llDefaultLayout.setVisibility(8);
                KeyboardFragment.this.tlAlgebraLayout.setVisibility(8);
                KeyboardFragment.this.llGeometryLayout.setVisibility(0);
                KeyboardFragment.this.llLatterKeyBoardLayout.setVisibility(8);
                KeyboardFragment.this.llRecordLayout.setVisibility(8);
                KeyboardFragment.this.llMathKeyBoardLayout.invalidate();
                if (!v.isSelected()) {
                    KeyboardFragment.this.tvGeometry.setSelected(true);
                }
                KeyboardFragment.this.tvDefault.setSelected(false);
                KeyboardFragment.this.tvAlgebra.setSelected(false);
                KeyboardFragment.this.tvLetter.setSelected(false);
                KeyboardFragment.this.tvRecord.setSelected(false);
                return;
            }
            if (id == R.id.tvLetter) {
                KeyboardFragment.this.inputType = InputParams.OTHER;
                KeyboardFragment.this.llMathKeyBoardLayout.setVisibility(8);
                KeyboardFragment.this.llDefaultLayout.setVisibility(8);
                KeyboardFragment.this.tlAlgebraLayout.setVisibility(8);
                KeyboardFragment.this.llGeometryLayout.setVisibility(8);
                KeyboardFragment.this.llRecordLayout.setVisibility(8);
                KeyboardFragment.this.llLatterKeyBoardLayout.setVisibility(0);
                KeyboardFragment.this.llLatterKeyBoardLayout.invalidate();
                if (v.isSelected()) {
                    return;
                }
                KeyboardFragment.this.tvLetter.setSelected(true);
                return;
            }
            if (id == R.id.tvRecord) {
                KeyboardFragment.this.inputType = InputParams.RECORD;
                KeyboardFragment.this.llMathKeyBoardLayout.setVisibility(0);
                KeyboardFragment.this.llDefaultLayout.setVisibility(8);
                KeyboardFragment.this.tlAlgebraLayout.setVisibility(8);
                KeyboardFragment.this.llGeometryLayout.setVisibility(8);
                KeyboardFragment.this.llLatterKeyBoardLayout.setVisibility(8);
                KeyboardFragment.this.llRecordLayout.setVisibility(0);
                KeyboardFragment.this.llRecordLayout.invalidate();
                if (!v.isSelected()) {
                    KeyboardFragment.this.tvRecord.setSelected(true);
                }
                KeyboardFragment.this.tvGeometry.setSelected(false);
                KeyboardFragment.this.tvDefault.setSelected(false);
                KeyboardFragment.this.tvAlgebra.setSelected(false);
                KeyboardFragment.this.tvLetter.setSelected(false);
                return;
            }
            if (id == R.id.ivFraction || id == R.id.ivFraction_algebra) {
                KeyboardFragment.this.addMathFormula(MathFormula.Fraction);
                return;
            }
            if (id == R.id.ivSqrt) {
                KeyboardFragment.this.addMathFormula(MathFormula.Sqrt);
                return;
            }
            if (id == R.id.ivSqrt2 || id == R.id.ivSqrt2_algebra) {
                KeyboardFragment.this.addMathFormula(MathFormula.Sqrt2);
                return;
            }
            if (id == R.id.ivPower) {
                KeyboardFragment.this.addMathFormula(MathFormula.Power);
                return;
            }
            if (id == R.id.ivPower2) {
                KeyboardFragment.this.addMathFormula(MathFormula.Power2);
                return;
            }
            if (id == R.id.ivPowerX2) {
                KeyboardFragment.this.addMathFormula(MathFormula.PowerX2);
                return;
            }
            if (id == R.id.ivEquation) {
                KeyboardFragment.this.addMathFormula(MathFormula.Equation);
                return;
            }
            if (id == R.id.ivEquation_3) {
                KeyboardFragment.this.addMathFormula(MathFormula.Equation_3);
                return;
            }
            if (id == R.id.ivAbsoluteValue) {
                KeyboardFragment.this.addMathFormula(MathFormula.AbsoluteValue);
                return;
            }
            if (id == R.id.ivSubScript) {
                KeyboardFragment.this.addMathFormula(MathFormula.SubScript);
                return;
            }
            if (id == R.id.ivPower10) {
                KeyboardFragment.this.addMathFormula(MathFormula.Power10);
                return;
            }
            if (id == R.id.tvSum) {
                KeyboardFragment.this.addMathFormula(MathFormula.Sum);
                return;
            }
            if (id == R.id.tvBecause) {
                KeyboardFragment.this.addCharacter(LatexConstant.Because);
                return;
            }
            if (id == R.id.tvTherefore) {
                KeyboardFragment.this.addCharacter(LatexConstant.Therefore);
                return;
            }
            if (id == R.id.tvProduct) {
                KeyboardFragment.this.addCharacter(LatexConstant.Product);
                return;
            }
            if (id == R.id.ivCirc) {
                KeyboardFragment.this.addMathFormula(MathFormula.Circ);
                return;
            }
            if (id == R.id.ivMinute) {
                KeyboardFragment.this.addMathFormula(MathFormula.Minute);
                return;
            }
            if (id == R.id.ivSecond) {
                KeyboardFragment.this.addMathFormula(MathFormula.Second);
                return;
            }
            if (id == R.id.tvNum0) {
                KeyboardFragment.this.addCharacter(LatexConstant.Num_0);
                return;
            }
            if (id == R.id.tvNum1) {
                KeyboardFragment.this.addCharacter("1");
                return;
            }
            if (id == R.id.tvNum2) {
                KeyboardFragment.this.addCharacter(LatexConstant.Num_2);
                return;
            }
            if (id == R.id.tvNum3) {
                KeyboardFragment.this.addCharacter(LatexConstant.Num_3);
                return;
            }
            if (id == R.id.tvNum4) {
                KeyboardFragment.this.addCharacter(LatexConstant.Num_4);
                return;
            }
            if (id == R.id.tvNum5) {
                KeyboardFragment.this.addCharacter(LatexConstant.Num_5);
                return;
            }
            if (id == R.id.tvNum6) {
                KeyboardFragment.this.addCharacter(LatexConstant.Num_6);
                return;
            }
            if (id == R.id.tvNum7) {
                KeyboardFragment.this.addCharacter(LatexConstant.Num_7);
                return;
            }
            if (id == R.id.tvNum8) {
                KeyboardFragment.this.addCharacter(LatexConstant.Num_8);
                return;
            }
            if (id == R.id.tvNum9) {
                KeyboardFragment.this.addCharacter(LatexConstant.Num_9);
                return;
            }
            if (id == R.id.btnLatterA || id == R.id.btnLatterB || id == R.id.btnLatterC || id == R.id.btnLatterD || id == R.id.btnLatterE || id == R.id.btnLatterF || id == R.id.btnLatterG || id == R.id.btnLatterH || id == R.id.btnLatterI || id == R.id.btnLatterJ || id == R.id.btnLatterK || id == R.id.btnLatterL || id == R.id.btnLatterM || id == R.id.btnLatterN || id == R.id.btnLatterO || id == R.id.btnLatterP || id == R.id.btnLatterQ || id == R.id.btnLatterR || id == R.id.btnLatterS || id == R.id.btnLatterT || id == R.id.btnLatterU || id == R.id.btnLatterV || id == R.id.btnLatterW || id == R.id.btnLatterX || id == R.id.btnLatterY || id == R.id.btnLatterZ) {
                if (v instanceof Button) {
                    KeyboardFragment.this.addCharacter(((Button) v).getText().toString().trim());
                    return;
                } else {
                    Log.e("johnson", "类型转换错误");
                    return;
                }
            }
            if (id == R.id.tvSine) {
                KeyboardFragment.this.addMathFormula(MathFormula.Sine);
                return;
            }
            if (id == R.id.tvCosine) {
                KeyboardFragment.this.addMathFormula(MathFormula.Cosine);
                return;
            }
            if (id == R.id.tvTangent) {
                KeyboardFragment.this.addMathFormula(MathFormula.Tangent);
                return;
            }
            if (id == R.id.ivSubScriptX1) {
                KeyboardFragment.this.addMathFormula(MathFormula.SubScriptX1);
                return;
            }
            if (id == R.id.ivSubScriptX2) {
                KeyboardFragment.this.addMathFormula(MathFormula.SubScriptX2);
                return;
            }
            if (id == R.id.tvPi) {
                KeyboardFragment.this.addCharacter(LatexConstant.f736PI);
                return;
            }
            if (id == R.id.tvPiR2) {
                KeyboardFragment.this.addMathFormula(MathFormula.PIR2);
                return;
            }
            if (id == R.id.tvAlpha) {
                KeyboardFragment.this.addCharacter(LatexConstant.ALPHA);
                return;
            }
            if (id == R.id.tvBeta) {
                KeyboardFragment.this.addCharacter(LatexConstant.BETA);
                return;
            }
            if (id == R.id.tvTheta) {
                KeyboardFragment.this.addCharacter(LatexConstant.THETA);
                return;
            }
            if (id == R.id.tvDelta) {
                KeyboardFragment.this.addCharacter(LatexConstant.DELTA);
                return;
            }
            if (id == R.id.tvCircle) {
                KeyboardFragment.this.addCharacter(LatexConstant.Circle);
                return;
            }
            if (id == R.id.tvArc) {
                KeyboardFragment.this.addMathFormula(MathFormula.Arc);
                return;
            }
            if (id == R.id.tvPlus || id == R.id.btnPlus) {
                KeyboardFragment.this.addCharacter(LatexConstant.PLUS);
                return;
            }
            if (id == R.id.tvMinus || id == R.id.btnMinus) {
                KeyboardFragment.this.addCharacter(LatexConstant.MINUS);
                return;
            }
            if (id == R.id.tvAddSubtract) {
                KeyboardFragment.this.addCharacter(LatexConstant.AddSubtract);
                return;
            }
            if (id == R.id.tvMultiplication || id == R.id.btnMultiplication) {
                KeyboardFragment.this.addCharacter(LatexConstant.MULTIPLICATION);
                return;
            }
            if (id == R.id.tvDivision || id == R.id.btnDivision) {
                KeyboardFragment.this.addCharacter(LatexConstant.DIVISION);
                return;
            }
            if (id == R.id.tvEqual || id == R.id.btnEqual) {
                KeyboardFragment.this.addCharacter(LatexConstant.EQUAL);
                return;
            }
            if (id == R.id.tvLessThan) {
                KeyboardFragment.this.addCharacter(LatexConstant.Less_Than);
                return;
            }
            if (id == R.id.tvGreaterThan) {
                KeyboardFragment.this.addCharacter(LatexConstant.Greater_Than);
                return;
            }
            if (id == R.id.tvLessThanAndEqual) {
                KeyboardFragment.this.addCharacter(LatexConstant.Less_Than_And_Equal);
                return;
            }
            if (id == R.id.tvGreaterAndEqual) {
                KeyboardFragment.this.addCharacter(LatexConstant.Greater_Than_And_Equal);
                return;
            }
            if (id == R.id.tvNotEqual) {
                KeyboardFragment.this.addCharacter(LatexConstant.Not_Equal);
                return;
            }
            if (id == R.id.tvPercent) {
                KeyboardFragment.this.addCharacter("%");
                return;
            }
            if (id == R.id.tvAngle) {
                KeyboardFragment.this.addMathFormula(MathFormula.Angle);
                return;
            }
            if (id == R.id.tvTriangle) {
                KeyboardFragment.this.addCharacter(LatexConstant.Triangle);
                return;
            }
            if (id == R.id.tvCong) {
                KeyboardFragment.this.addCharacter(LatexConstant.Cong);
                return;
            }
            if (id == R.id.tvSim) {
                KeyboardFragment.this.addCharacter(LatexConstant.Sim);
                return;
            }
            if (id == R.id.tvApprox) {
                KeyboardFragment.this.addCharacter(LatexConstant.Approx);
                return;
            }
            if (id == R.id.tvPerp) {
                KeyboardFragment.this.addCharacter(LatexConstant.Perp);
                return;
            }
            if (id == R.id.tvDoubleLine) {
                KeyboardFragment.this.addCharacter(LatexConstant.DoubleLine);
                return;
            }
            if (id == R.id.tvBracketsLeft) {
                KeyboardFragment.this.addCharacter(LatexConstant.Parenthesis_Left);
                return;
            }
            if (id == R.id.tvBracketsRight) {
                KeyboardFragment.this.addCharacter(LatexConstant.Parenthesis_Right);
                return;
            }
            if (id == R.id.tvMiddleBracketsLeft) {
                KeyboardFragment.this.addCharacter(LatexConstant.Bracket_Left);
                return;
            }
            if (id == R.id.tvMiddleBracketsRight) {
                KeyboardFragment.this.addCharacter(LatexConstant.Bracket_Right);
                return;
            }
            if (id == R.id.tvComma || id == R.id.btnComma) {
                KeyboardFragment.this.addCharacter(LatexConstant.COMMA);
                return;
            }
            if (id == R.id.tvDecimalPoint) {
                KeyboardFragment.this.addCharacter(LatexConstant.DECIMAL_POINT);
                return;
            }
            if (id == R.id.tvColon) {
                KeyboardFragment.this.addCharacter(LatexConstant.Colon);
                return;
            }
            if (id == R.id.tvBack) {
                KeyboardFragment.this.llLatterKeyBoardLayout.setVisibility(8);
                KeyboardFragment.this.tvDefault.performClick();
            } else if (id == R.id.tvLowerUpperCase) {
                KeyboardFragment.this.changeLatterKeyboardUpperOrLower();
            } else if (id == R.id.ivDelete1 || id == R.id.ivDelete2 || id == R.id.ivDelete3 || id == R.id.btnDelete) {
                Assembles.getInstants().deleteMathFormula(KeyboardFragment.this.getContext());
            }
        }
    };

    public interface FragmentListener {
        void onFragmentDismiss(String content);
    }

    public enum InputParams {
        HANDWRITE,
        RECORD,
        OTHER
    }

    public interface KeyboardObjectiveCallback {
        void chooseObjective(String answer);
    }

    public enum KeyboardParams {
        OBJECTIVE,
        KEYBOARD
    }

    public interface KeyboardSubjectiveCallback {
        void keyboardDismiss();

        void playRecord();

        void resetRecord();

        void setSubjectiveAnswer(int type, String answer, String base64, List<LineAnswer> lineAnswers);

        void startRecord();

        void stopRecord();

        void takePhoto(String name);
    }

    public interface KeyboardSwitchToSystemCallback {
        void openSystemKeyboard();
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Log.d("johnson", "onCreateDialog thread is " + Thread.currentThread().getName());
        Dialog dialog = new Dialog(getActivity(), R.style.MathBottomDialog);
        this.dialog = dialog;
        dialog.requestWindowFeature(1);
        this.dialog.setContentView(R.layout.layout_keybord_dialog_fragment);
        this.dialog.setCanceledOnTouchOutside(true);
        findView(this.dialog);
        initList();
        initLatex();
        Window window = this.dialog.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        attributes.width = -1;
        window.setAttributes(attributes);
        parseOriginCotent();
        return this.dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 107 && resultCode == -1) {
            startActivity(new Intent(getContext(), (Class<?>) DrawPicActivity.class));
        }
    }

    private void findView(Dialog dialog) {
        this.llAll = (LinearLayout) dialog.findViewById(R.id.llAll);
        this.llObjectiveId = (LinearLayout) dialog.findViewById(R.id.llObjectiveId);
        menuKeyboard(dialog);
        defaultKeyboard(dialog);
        algebraKeyboard(dialog);
        geometryKeyboard(dialog);
        latterKeyboard(dialog);
        objectiveKeyboard(dialog);
        this.tvDefault.performClick();
        initHandwrite();
        switchKeyboard();
    }

    private void parseOriginCotent() {
        String str = this.originContent;
        if (str == null || str.isEmpty()) {
            return;
        }
        Parser.latex2View(getContext(), this.originContent);
    }

    public void setListener(FragmentListener mListener) {
        this.mListener = mListener;
    }

    private void menuKeyboard(Dialog dialog) {
        this.rlShowInputLayout = (RelativeLayout) dialog.findViewById(R.id.rlShowInputLayout);
        this.evLatexView = (EditView) dialog.findViewById(R.id.evLatexView);
        this.hsvLatex = (HorizontalScrollView) dialog.findViewById(R.id.hsvLatex);
        this.rlSwitchIcon = (RelativeLayout) dialog.findViewById(R.id.rlSwitchIcon);
        CommonTextView commonTextView = (CommonTextView) dialog.findViewById(R.id.tvInputSwitch);
        this.tvInputSwitch = commonTextView;
        commonTextView.setOnClickListener(this.onClickListener);
        ListView listView = (ListView) dialog.findViewById(R.id.lvWriteView);
        this.lvWriteView = listView;
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.tianshaokai.mathkeyboard.KeyboardFragment.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                if (((LineAnswer) KeyboardFragment.this.lineAnswers.get(i)).isSelect()) {
                    Iterator it = KeyboardFragment.this.lineAnswers.iterator();
                    while (it.hasNext()) {
                        ((LineAnswer) it.next()).setSelect(false);
                    }
                    KeyboardFragment.this.mLineAnswerAdapter.updateData(KeyboardFragment.this.lineAnswers);
                    KeyboardFragment.this.mInkView.clear();
                    KeyboardFragment.this.selectLineAnswer = null;
                    Log.d("johnson", "clear select line answer");
                    return;
                }
                Iterator it2 = KeyboardFragment.this.lineAnswers.iterator();
                while (it2.hasNext()) {
                    ((LineAnswer) it2.next()).setSelect(false);
                }
                ((LineAnswer) KeyboardFragment.this.lineAnswers.get(i)).setSelect(true);
                KeyboardFragment.this.mLineAnswerAdapter.updateData(KeyboardFragment.this.lineAnswers);
                KeyboardFragment.this.mInkView.load(((LineAnswer) KeyboardFragment.this.lineAnswers.get(i)).getLocusPath());
                KeyboardFragment keyboardFragment = KeyboardFragment.this;
                keyboardFragment.selectLineAnswer = (LineAnswer) keyboardFragment.lineAnswers.get(i);
                Log.d("johnson", "select line answer");
            }
        });
        this.ivToSystemKeyboard = (ImageView) dialog.findViewById(R.id.ivToSystemKeyboard);
        this.tvPhoto = (CommonTextView) dialog.findViewById(R.id.tvPhoto);
        this.tvConfirm = (TextView) dialog.findViewById(R.id.tvConfirm);
        this.llMathKeyBoardLayout = (LinearLayout) dialog.findViewById(R.id.llMathKeyBoardLayout);
        this.llLatterKeyBoardLayout = (LinearLayout) dialog.findViewById(R.id.llLatterKeyBoardLayout);
        this.llDefaultLayout = (LinearLayout) dialog.findViewById(R.id.llDefaultLayout);
        this.tlAlgebraLayout = (LinearLayout) dialog.findViewById(R.id.tlAlgebraLayout);
        this.llGeometryLayout = (LinearLayout) dialog.findViewById(R.id.llGeometryLayout);
        this.llRecordLayout = (LinearLayout) dialog.findViewById(R.id.llRecordKeyBoardLayout);
        this.rlWriteLayout = (RelativeLayout) dialog.findViewById(R.id.rlWriteLayout);
        this.rlPenSmall = (RelativeLayout) dialog.findViewById(R.id.rlPenSmall);
        this.rlPenMiddle = (RelativeLayout) dialog.findViewById(R.id.rlPenMiddle);
        this.rlPenBig = (RelativeLayout) dialog.findViewById(R.id.rlPenBig);
        this.cbEraser = (CommonTextView) dialog.findViewById(R.id.cbEraser);
        this.cbClear = (CommonCheckBox) dialog.findViewById(R.id.cbClear);
        this.cbSet = (CommonCheckBox) dialog.findViewById(R.id.cbSet);
        this.rlPenSmall.setOnClickListener(this.onClickListener);
        this.rlPenMiddle.setOnClickListener(this.onClickListener);
        this.rlPenBig.setOnClickListener(this.onClickListener);
        this.cbEraser.setOnClickListener(this.onClickListener);
        this.cbClear.setOnCheckedChangeListener(new MyCheckedChangedListener());
        this.cbSet.setOnCheckedChangeListener(new MyCheckedChangedListener());
        this.mInkView = (InkView) this.rlWriteLayout.findViewById(R.id.surface);
        this.tvDefault = (TextView) dialog.findViewById(R.id.tvDefault);
        this.tvAlgebra = (TextView) dialog.findViewById(R.id.tvAlgebra);
        this.tvGeometry = (TextView) dialog.findViewById(R.id.tvGeometry);
        this.tvLetter = (TextView) dialog.findViewById(R.id.tvLetter);
        this.tvRecord = (TextView) dialog.findViewById(R.id.tvRecord);
        this.tvPhoto.setOnClickListener(new NoDoubleClickListener() { // from class: com.tianshaokai.mathkeyboard.KeyboardFragment.2
            @Override // com.tianshaokai.mathkeyboard.utils.NoDoubleClickListener
            protected void onNoDoubleClick(View v) {
                Log.d("johnson", "click photo");
                if (KeyboardFragment.this.mKeyboardSubjectiveCallback != null) {
                    KeyboardFragment.this.mKeyboardSubjectiveCallback.takePhoto(LatexUtil.getMd5());
                }
            }
        });
        this.ivToSystemKeyboard.setOnClickListener(new View.OnClickListener() { // from class: com.tianshaokai.mathkeyboard.KeyboardFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (KeyboardFragment.this.mKeyboardSwitchToSystemCallback != null) {
                    KeyboardFragment.this.dismiss();
                    KeyboardFragment.this.mKeyboardSwitchToSystemCallback.openSystemKeyboard();
                }
            }
        });
        this.tvConfirm.setOnClickListener(this.onClickListener);
        this.tvDefault.setOnClickListener(this.onClickListener);
        this.tvAlgebra.setOnClickListener(this.onClickListener);
        this.tvGeometry.setOnClickListener(this.onClickListener);
        this.tvLetter.setOnClickListener(this.onClickListener);
        this.tvRecord.setOnClickListener(this.onClickListener);
        if (!this.isShowRecord) {
            this.tvRecord.setText("");
            this.tvRecord.setOnClickListener(null);
        }
        this.ivRecordSign = (ImageView) dialog.findViewById(R.id.ivRecordSign);
        this.llRecrodHint = (LinearLayout) dialog.findViewById(R.id.llRecordHint);
        this.tvRecordHintText = (TextView) dialog.findViewById(R.id.tvRecordHintText);
        this.ivRecrodStart = (ImageView) dialog.findViewById(R.id.ivRecrodStart);
        this.ivRecordPlay = (ImageView) dialog.findViewById(R.id.ivRecordPlay);
        this.ivRecordReset = (ImageView) dialog.findViewById(R.id.ivRecordReset);
        this.ivRecrodStart.setOnClickListener(this.onClickListener);
        this.ivRecordReset.setOnClickListener(this.onClickListener);
        this.ivRecrodStart.setOnTouchListener(new View.OnTouchListener() { // from class: com.tianshaokai.mathkeyboard.KeyboardFragment.4
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 0) {
                    KeyboardFragment.this.setHasMoveUp(false);
                } else if (motionEvent.getAction() == 1) {
                    if (!KeyboardFragment.this.isHasMoveUp()) {
                        if (((int) (System.currentTimeMillis() - KeyboardFragment.this.startTime)) / 1000 < 1) {
                            KeyboardFragment.this.executeStopRecord();
                            Toast.makeText(KeyboardFragment.this.getContext(), "录音时间太短啦! 请重新录音", 0).show();
                        } else if (KeyboardFragment.this.startTime != 0) {
                            KeyboardFragment.this.executeStopRecord();
                        }
                    }
                } else if (!KeyboardFragment.this.isHasMoveUp()) {
                    if (KeyboardFragment.this.startTime == 0) {
                        KeyboardFragment.this.startTime = System.currentTimeMillis();
                    } else {
                        int iCurrentTimeMillis = ((int) (System.currentTimeMillis() - KeyboardFragment.this.startTime)) / 1000;
                        KeyboardFragment.this.llRecrodHint.setVisibility(0);
                        KeyboardFragment.this.ivRecordSign.setVisibility(0);
                        KeyboardFragment.this.ivRecordSign.setBackgroundResource(R.drawable.record_sign_anim);
                        ((AnimationDrawable) KeyboardFragment.this.ivRecordSign.getBackground()).start();
                        KeyboardFragment.this.tvRecordHintText.setText(KeyboardFragment.this.getString(R.string.record_hint_text_second, iCurrentTimeMillis + ""));
                        if (KeyboardFragment.this.mKeyboardSubjectiveCallback != null && !KeyboardFragment.this.hasStartRecord) {
                            KeyboardFragment.this.mKeyboardSubjectiveCallback.startRecord();
                            KeyboardFragment.this.hasStartRecord = true;
                        }
                        if (iCurrentTimeMillis > KeyboardFragment.this.recordTime) {
                            if (KeyboardFragment.this.recordTime % 60 == 0) {
                                Toast.makeText(KeyboardFragment.this.getContext(), "最多录音" + (KeyboardFragment.this.recordTime / 60) + "分钟", 0).show();
                            } else if (KeyboardFragment.this.recordTime < 60) {
                                Toast.makeText(KeyboardFragment.this.getContext(), "最多录音" + KeyboardFragment.this.recordTime + "秒钟", 0).show();
                            } else {
                                Toast.makeText(KeyboardFragment.this.getContext(), "最多录音" + (KeyboardFragment.this.recordTime / 60) + "分" + (KeyboardFragment.this.recordTime % 60) + "秒钟", 0).show();
                            }
                            KeyboardFragment.this.executeStopRecord();
                        }
                    }
                }
                return false;
            }
        });
    }

    private void openSystemKeyboard() {
        ((InputMethodManager) getContext().getSystemService("input_method")).toggleSoftInput(0, 2);
        this.mKeyboardSwitchToSystemCallback.openSystemKeyboard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeStopRecord() {
        ((AnimationDrawable) this.ivRecordSign.getBackground()).stop();
        this.ivRecordSign.setBackgroundResource(R.drawable.record_sign_default_1);
        this.ivRecordPlay.setVisibility(0);
        this.ivRecordReset.setVisibility(0);
        this.startTime = 0L;
        KeyboardSubjectiveCallback keyboardSubjectiveCallback = this.mKeyboardSubjectiveCallback;
        if (keyboardSubjectiveCallback != null) {
            keyboardSubjectiveCallback.stopRecord();
        }
        setHasMoveUp(true);
        this.hasStartRecord = false;
    }

    private void initHandwrite() {
        this.tempThrumb = "/sdcard/mohen/practice/" + LatexUtil.getMd5();
        this.mInkView.setUserId(this.userId);
        this.mInkView.setStrokeColor(-16777216);
        this.mInkView.setAllowEdit(true);
        InkView.setMode(InkInputMode.INKING);
        KeyboardPenUtils.setPenStrokeSizeSmall(this.mInkView, LatexUtil.getDeviceStyle());
        this.rlPenSmall.setBackgroundResource(R.drawable.keyboard_choice_background_sel);
        this.rlPenMiddle.setBackgroundResource(R.drawable.keyboard_choice_background_nor);
        this.rlPenBig.setBackgroundResource(R.drawable.keyboard_choice_background_nor);
        this.cbEraser.setBackgroundResource(R.drawable.keyboard_choice_background_nor);
    }

    private void defaultKeyboard(Dialog dialog) {
        this.ivFraction = (TextView) dialog.findViewById(R.id.ivFraction);
        this.ivSqrt2 = (TextView) dialog.findViewById(R.id.ivSqrt2);
        this.ivPower2 = (TextView) dialog.findViewById(R.id.ivPower2);
        this.tvBracketsLeft = (TextView) dialog.findViewById(R.id.tvBracketsLeft);
        this.tvBracketsRight = (TextView) dialog.findViewById(R.id.tvBracketsRight);
        this.tvComma = (TextView) dialog.findViewById(R.id.tvComma);
        this.tvDecimalPoint = (TextView) dialog.findViewById(R.id.tvDecimalPoint);
        this.tvPlus = (TextView) dialog.findViewById(R.id.tvPlus);
        this.tvMinus = (TextView) dialog.findViewById(R.id.tvMinus);
        this.tvAddSubtract = (TextView) dialog.findViewById(R.id.tvAddSubtract);
        this.tvMultiplication = (TextView) dialog.findViewById(R.id.tvMultiplication);
        this.tvDivision = (TextView) dialog.findViewById(R.id.tvDivision);
        this.tvEqual = (TextView) dialog.findViewById(R.id.tvEqual);
        this.tvNotEqual = (TextView) dialog.findViewById(R.id.tvNotEqual);
        this.tvNum0 = (TextView) dialog.findViewById(R.id.tvNum0);
        this.tvNum1 = (TextView) dialog.findViewById(R.id.tvNum1);
        this.tvNum2 = (TextView) dialog.findViewById(R.id.tvNum2);
        this.tvNum3 = (TextView) dialog.findViewById(R.id.tvNum3);
        this.tvNum4 = (TextView) dialog.findViewById(R.id.tvNum4);
        this.tvNum5 = (TextView) dialog.findViewById(R.id.tvNum5);
        this.tvNum6 = (TextView) dialog.findViewById(R.id.tvNum6);
        this.tvNum7 = (TextView) dialog.findViewById(R.id.tvNum7);
        this.tvNum8 = (TextView) dialog.findViewById(R.id.tvNum8);
        this.tvNum9 = (TextView) dialog.findViewById(R.id.tvNum9);
        this.ivDelete1 = (TextView) dialog.findViewById(R.id.ivDelete1);
        this.ivFraction.setOnClickListener(this.onClickListener);
        this.ivSqrt2.setOnClickListener(this.onClickListener);
        this.ivPower2.setOnClickListener(this.onClickListener);
        this.tvBracketsLeft.setOnClickListener(this.onClickListener);
        this.tvBracketsRight.setOnClickListener(this.onClickListener);
        this.tvComma.setOnClickListener(this.onClickListener);
        this.tvDecimalPoint.setOnClickListener(this.onClickListener);
        this.tvPlus.setOnClickListener(this.onClickListener);
        this.tvMinus.setOnClickListener(this.onClickListener);
        this.tvAddSubtract.setOnClickListener(this.onClickListener);
        this.tvMultiplication.setOnClickListener(this.onClickListener);
        this.tvDivision.setOnClickListener(this.onClickListener);
        this.tvEqual.setOnClickListener(this.onClickListener);
        this.tvNotEqual.setOnClickListener(this.onClickListener);
        this.tvNum0.setOnClickListener(this.onClickListener);
        this.tvNum1.setOnClickListener(this.onClickListener);
        this.tvNum2.setOnClickListener(this.onClickListener);
        this.tvNum3.setOnClickListener(this.onClickListener);
        this.tvNum4.setOnClickListener(this.onClickListener);
        this.tvNum5.setOnClickListener(this.onClickListener);
        this.tvNum6.setOnClickListener(this.onClickListener);
        this.tvNum7.setOnClickListener(this.onClickListener);
        this.tvNum8.setOnClickListener(this.onClickListener);
        this.tvNum9.setOnClickListener(this.onClickListener);
        this.ivDelete1.setOnClickListener(this.onClickListener);
    }

    private void algebraKeyboard(Dialog dialog) {
        this.tvLessThan = (BorderTextView) dialog.findViewById(R.id.tvLessThan);
        this.tvGreaterThan = (BorderTextView) dialog.findViewById(R.id.tvGreaterThan);
        this.tvLessThanAndEqual = (BorderTextView) dialog.findViewById(R.id.tvLessThanAndEqual);
        this.tvGreaterAndEqual = (BorderTextView) dialog.findViewById(R.id.tvGreaterAndEqual);
        this.tvNotEqual = (BorderTextView) dialog.findViewById(R.id.tvNotEqual);
        this.tvColon = (BorderTextView) dialog.findViewById(R.id.tvColon);
        this.tvPercent = (BorderTextView) dialog.findViewById(R.id.tvPercent);
        this.tvMiddleBracketsLeft = (BorderTextView) dialog.findViewById(R.id.tvMiddleBracketsLeft);
        this.tvMiddleBracketsRight = (BorderTextView) dialog.findViewById(R.id.tvMiddleBracketsRight);
        this.ivPower = (TextView) dialog.findViewById(R.id.ivPower);
        this.ivEquation = (TextView) dialog.findViewById(R.id.ivEquation);
        this.ivEquation_3 = (TextView) dialog.findViewById(R.id.ivEquation_3);
        this.ivSqrt2_algebra = (TextView) dialog.findViewById(R.id.ivSqrt2_algebra);
        this.ivSqrt = (TextView) dialog.findViewById(R.id.ivSqrt);
        this.ivAbsoluteValue = (TextView) dialog.findViewById(R.id.ivAbsoluteValue);
        this.ivSubScript = (TextView) dialog.findViewById(R.id.ivSubScript);
        this.ivPowerX2 = (TextView) dialog.findViewById(R.id.ivPowerX2);
        this.ivPower10 = (TextView) dialog.findViewById(R.id.ivPower10);
        this.ivFraction_aglebra = (TextView) dialog.findViewById(R.id.ivFraction_algebra);
        this.tvSum = (TextView) dialog.findViewById(R.id.tvSum);
        this.ivSubScriptX1 = (TextView) dialog.findViewById(R.id.ivSubScriptX1);
        this.ivSubScriptX2 = (TextView) dialog.findViewById(R.id.ivSubScriptX2);
        this.tvBecause = (TextView) dialog.findViewById(R.id.tvBecause);
        this.tvTherefore = (TextView) dialog.findViewById(R.id.tvTherefore);
        this.tvProduct = (TextView) dialog.findViewById(R.id.tvProduct);
        this.ivDelete2 = (TextView) dialog.findViewById(R.id.ivDelete2);
        this.tvLessThan.setOnClickListener(this.onClickListener);
        this.tvGreaterThan.setOnClickListener(this.onClickListener);
        this.tvLessThanAndEqual.setOnClickListener(this.onClickListener);
        this.tvGreaterAndEqual.setOnClickListener(this.onClickListener);
        this.tvNotEqual.setOnClickListener(this.onClickListener);
        this.tvColon.setOnClickListener(this.onClickListener);
        this.tvPercent.setOnClickListener(this.onClickListener);
        this.tvMiddleBracketsLeft.setOnClickListener(this.onClickListener);
        this.tvMiddleBracketsRight.setOnClickListener(this.onClickListener);
        this.ivPower.setOnClickListener(this.onClickListener);
        this.ivEquation.setOnClickListener(this.onClickListener);
        this.ivEquation_3.setOnClickListener(this.onClickListener);
        this.ivSqrt2_algebra.setOnClickListener(this.onClickListener);
        this.ivSqrt.setOnClickListener(this.onClickListener);
        this.ivAbsoluteValue.setOnClickListener(this.onClickListener);
        this.ivSubScript.setOnClickListener(this.onClickListener);
        this.ivPowerX2.setOnClickListener(this.onClickListener);
        this.ivPower10.setOnClickListener(this.onClickListener);
        this.ivFraction_aglebra.setOnClickListener(this.onClickListener);
        this.tvSum.setOnClickListener(this.onClickListener);
        this.ivSubScriptX1.setOnClickListener(this.onClickListener);
        this.ivSubScriptX2.setOnClickListener(this.onClickListener);
        this.tvBecause.setOnClickListener(this.onClickListener);
        this.tvTherefore.setOnClickListener(this.onClickListener);
        this.tvProduct.setOnClickListener(this.onClickListener);
        this.ivDelete2.setOnClickListener(this.onClickListener);
    }

    private void geometryKeyboard(Dialog dialog) {
        this.tvSine = (TextView) dialog.findViewById(R.id.tvSine);
        this.tvCosine = (TextView) dialog.findViewById(R.id.tvCosine);
        this.tvTangent = (TextView) dialog.findViewById(R.id.tvTangent);
        this.tvAngle = (TextView) dialog.findViewById(R.id.tvAngle);
        this.tvTriangle = (TextView) dialog.findViewById(R.id.tvTriangle);
        this.tvCong = (TextView) dialog.findViewById(R.id.tvCong);
        this.tvSim = (TextView) dialog.findViewById(R.id.tvSim);
        this.tvApprox = (TextView) dialog.findViewById(R.id.tvApprox);
        this.tvPerp = (TextView) dialog.findViewById(R.id.tvPerp);
        this.tvDoubleLine = (TextView) dialog.findViewById(R.id.tvDoubleLine);
        this.ivCirc = (TextView) dialog.findViewById(R.id.ivCirc);
        this.ivMinute = (TextView) dialog.findViewById(R.id.ivMinute);
        this.ivSecond = (TextView) dialog.findViewById(R.id.ivSecond);
        this.tvPi = (TextView) dialog.findViewById(R.id.tvPi);
        this.tvPiR2 = (TextView) dialog.findViewById(R.id.tvPiR2);
        this.tvAlpha = (TextView) dialog.findViewById(R.id.tvAlpha);
        this.tvBeta = (TextView) dialog.findViewById(R.id.tvBeta);
        this.tvTheta = (TextView) dialog.findViewById(R.id.tvTheta);
        this.tvDelta = (TextView) dialog.findViewById(R.id.tvDelta);
        this.tvCircle = (TextView) dialog.findViewById(R.id.tvCircle);
        this.tvArc = (TextView) dialog.findViewById(R.id.tvArc);
        this.ivDelete3 = (TextView) dialog.findViewById(R.id.ivDelete3);
        this.tvSine.setOnClickListener(this.onClickListener);
        this.tvCosine.setOnClickListener(this.onClickListener);
        this.tvTangent.setOnClickListener(this.onClickListener);
        this.tvAngle.setOnClickListener(this.onClickListener);
        this.tvTriangle.setOnClickListener(this.onClickListener);
        this.tvCong.setOnClickListener(this.onClickListener);
        this.tvSim.setOnClickListener(this.onClickListener);
        this.tvApprox.setOnClickListener(this.onClickListener);
        this.tvPerp.setOnClickListener(this.onClickListener);
        this.tvDoubleLine.setOnClickListener(this.onClickListener);
        this.ivCirc.setOnClickListener(this.onClickListener);
        this.ivMinute.setOnClickListener(this.onClickListener);
        this.ivSecond.setOnClickListener(this.onClickListener);
        this.tvPi.setOnClickListener(this.onClickListener);
        this.tvPiR2.setOnClickListener(this.onClickListener);
        this.tvAlpha.setOnClickListener(this.onClickListener);
        this.tvBeta.setOnClickListener(this.onClickListener);
        this.tvTheta.setOnClickListener(this.onClickListener);
        this.tvDelta.setOnClickListener(this.onClickListener);
        this.tvCircle.setOnClickListener(this.onClickListener);
        this.tvArc.setOnClickListener(this.onClickListener);
        this.ivDelete3.setOnClickListener(this.onClickListener);
    }

    private void latterKeyboard(Dialog dialog) {
        this.btnBack = (Button) dialog.findViewById(R.id.tvBack);
        this.btnLowerUpperCase = (Button) dialog.findViewById(R.id.tvLowerUpperCase);
        this.btnDelete = (Button) dialog.findViewById(R.id.btnDelete);
        this.btnComma = (Button) dialog.findViewById(R.id.btnComma);
        this.btnDivision = (Button) dialog.findViewById(R.id.btnDivision);
        this.btnPlus = (Button) dialog.findViewById(R.id.btnPlus);
        this.btnMinus = (Button) dialog.findViewById(R.id.btnMinus);
        this.btnMultiplication = (Button) dialog.findViewById(R.id.btnMultiplication);
        this.btnEqual = (Button) dialog.findViewById(R.id.btnEqual);
        this.btnLatterA = (Button) dialog.findViewById(R.id.btnLatterA);
        this.btnLatterB = (Button) dialog.findViewById(R.id.btnLatterB);
        this.btnLatterC = (Button) dialog.findViewById(R.id.btnLatterC);
        this.btnLatterD = (Button) dialog.findViewById(R.id.btnLatterD);
        this.btnLatterE = (Button) dialog.findViewById(R.id.btnLatterE);
        this.btnLatterF = (Button) dialog.findViewById(R.id.btnLatterF);
        this.btnLatterG = (Button) dialog.findViewById(R.id.btnLatterG);
        this.btnLatterH = (Button) dialog.findViewById(R.id.btnLatterH);
        this.btnLatterI = (Button) dialog.findViewById(R.id.btnLatterI);
        this.btnLatterJ = (Button) dialog.findViewById(R.id.btnLatterJ);
        this.btnLatterK = (Button) dialog.findViewById(R.id.btnLatterK);
        this.btnLatterL = (Button) dialog.findViewById(R.id.btnLatterL);
        this.btnLatterM = (Button) dialog.findViewById(R.id.btnLatterM);
        this.btnLatterN = (Button) dialog.findViewById(R.id.btnLatterN);
        this.btnLatterO = (Button) dialog.findViewById(R.id.btnLatterO);
        this.btnLatterP = (Button) dialog.findViewById(R.id.btnLatterP);
        this.btnLatterQ = (Button) dialog.findViewById(R.id.btnLatterQ);
        this.btnLatterR = (Button) dialog.findViewById(R.id.btnLatterR);
        this.btnLatterS = (Button) dialog.findViewById(R.id.btnLatterS);
        this.btnLatterT = (Button) dialog.findViewById(R.id.btnLatterT);
        this.btnLatterU = (Button) dialog.findViewById(R.id.btnLatterU);
        this.btnLatterV = (Button) dialog.findViewById(R.id.btnLatterV);
        this.btnLatterW = (Button) dialog.findViewById(R.id.btnLatterW);
        this.btnLatterX = (Button) dialog.findViewById(R.id.btnLatterX);
        this.btnLatterY = (Button) dialog.findViewById(R.id.btnLatterY);
        this.btnLatterZ = (Button) dialog.findViewById(R.id.btnLatterZ);
        this.btnBack.setOnClickListener(this.onClickListener);
        this.btnLowerUpperCase.setOnClickListener(this.onClickListener);
        this.btnDelete.setOnClickListener(this.onClickListener);
        this.btnComma.setOnClickListener(this.onClickListener);
        this.btnDivision.setOnClickListener(this.onClickListener);
        this.btnPlus.setOnClickListener(this.onClickListener);
        this.btnMinus.setOnClickListener(this.onClickListener);
        this.btnMultiplication.setOnClickListener(this.onClickListener);
        this.btnEqual.setOnClickListener(this.onClickListener);
        this.btnLatterA.setOnClickListener(this.onClickListener);
        this.btnLatterB.setOnClickListener(this.onClickListener);
        this.btnLatterC.setOnClickListener(this.onClickListener);
        this.btnLatterD.setOnClickListener(this.onClickListener);
        this.btnLatterE.setOnClickListener(this.onClickListener);
        this.btnLatterF.setOnClickListener(this.onClickListener);
        this.btnLatterG.setOnClickListener(this.onClickListener);
        this.btnLatterH.setOnClickListener(this.onClickListener);
        this.btnLatterI.setOnClickListener(this.onClickListener);
        this.btnLatterJ.setOnClickListener(this.onClickListener);
        this.btnLatterK.setOnClickListener(this.onClickListener);
        this.btnLatterL.setOnClickListener(this.onClickListener);
        this.btnLatterM.setOnClickListener(this.onClickListener);
        this.btnLatterN.setOnClickListener(this.onClickListener);
        this.btnLatterO.setOnClickListener(this.onClickListener);
        this.btnLatterP.setOnClickListener(this.onClickListener);
        this.btnLatterQ.setOnClickListener(this.onClickListener);
        this.btnLatterR.setOnClickListener(this.onClickListener);
        this.btnLatterS.setOnClickListener(this.onClickListener);
        this.btnLatterT.setOnClickListener(this.onClickListener);
        this.btnLatterU.setOnClickListener(this.onClickListener);
        this.btnLatterV.setOnClickListener(this.onClickListener);
        this.btnLatterW.setOnClickListener(this.onClickListener);
        this.btnLatterX.setOnClickListener(this.onClickListener);
        this.btnLatterY.setOnClickListener(this.onClickListener);
        this.btnLatterZ.setOnClickListener(this.onClickListener);
    }

    private void objectiveKeyboard(Dialog dialog) {
        this.cbChoiceA = (CheckBox) dialog.findViewById(R.id.cbChoiceA);
        this.cbChoiceB = (CheckBox) dialog.findViewById(R.id.cbChoiceB);
        this.cbChoiceC = (CheckBox) dialog.findViewById(R.id.cbChoiceC);
        this.cbChoiceD = (CheckBox) dialog.findViewById(R.id.cbChoiceD);
        this.cbChoiceE = (CheckBox) dialog.findViewById(R.id.cbChoiceE);
        this.cbChoiceF = (CheckBox) dialog.findViewById(R.id.cbChoiceF);
        this.cbChoiceG = (CheckBox) dialog.findViewById(R.id.cbChoiceG);
        this.cbChoiceH = (CheckBox) dialog.findViewById(R.id.cbChoiceH);
        this.cbChoiceI = (CheckBox) dialog.findViewById(R.id.cbChoiceI);
        this.cbChoiceJ = (CheckBox) dialog.findViewById(R.id.cbChoiceJ);
        this.cbChoiceRight = (CheckBox) dialog.findViewById(R.id.cbChoiceRight);
        this.cbChoiceWrong = (CheckBox) dialog.findViewById(R.id.cbChoiceWrong);
        this.checkBoxs.clear();
        this.checkBoxs.add(this.cbChoiceA);
        this.checkBoxs.add(this.cbChoiceB);
        this.checkBoxs.add(this.cbChoiceC);
        this.checkBoxs.add(this.cbChoiceD);
        this.checkBoxs.add(this.cbChoiceE);
        this.checkBoxs.add(this.cbChoiceF);
        this.checkBoxs.add(this.cbChoiceG);
        this.checkBoxs.add(this.cbChoiceH);
        this.checkBoxs.add(this.cbChoiceI);
        this.checkBoxs.add(this.cbChoiceJ);
        this.checkBoxs.add(this.cbChoiceRight);
        this.checkBoxs.add(this.cbChoiceWrong);
        Iterator<CheckBox> it = this.checkBoxs.iterator();
        while (it.hasNext()) {
            it.next().setOnCheckedChangeListener(new MyCheckedChangedListener());
        }
    }

    private void initList() {
        this.latterViewList.add(this.btnLatterA);
        this.latterViewList.add(this.btnLatterB);
        this.latterViewList.add(this.btnLatterC);
        this.latterViewList.add(this.btnLatterD);
        this.latterViewList.add(this.btnLatterE);
        this.latterViewList.add(this.btnLatterF);
        this.latterViewList.add(this.btnLatterG);
        this.latterViewList.add(this.btnLatterH);
        this.latterViewList.add(this.btnLatterI);
        this.latterViewList.add(this.btnLatterJ);
        this.latterViewList.add(this.btnLatterK);
        this.latterViewList.add(this.btnLatterL);
        this.latterViewList.add(this.btnLatterM);
        this.latterViewList.add(this.btnLatterN);
        this.latterViewList.add(this.btnLatterO);
        this.latterViewList.add(this.btnLatterP);
        this.latterViewList.add(this.btnLatterQ);
        this.latterViewList.add(this.btnLatterR);
        this.latterViewList.add(this.btnLatterS);
        this.latterViewList.add(this.btnLatterT);
        this.latterViewList.add(this.btnLatterU);
        this.latterViewList.add(this.btnLatterV);
        this.latterViewList.add(this.btnLatterW);
        this.latterViewList.add(this.btnLatterX);
        this.latterViewList.add(this.btnLatterY);
        this.latterViewList.add(this.btnLatterZ);
    }

    private void initLatex() {
        LateXConfig.getInstance().setEditRoot(this.evLatexView, this.hsvLatex);
        LateXConfig.getInstance().setConfirmView(this.tvConfirm);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeLatterKeyboardUpperOrLower() {
        int i = 0;
        if (this.toUpperKeyboard) {
            this.toUpperKeyboard = false;
            while (i < this.latterViewList.size()) {
                this.latterViewList.get(i).setText(this.upperLatter[i]);
                i++;
            }
            this.btnLowerUpperCase.setText("小写");
            return;
        }
        this.toUpperKeyboard = true;
        while (i < this.latterViewList.size()) {
            this.latterViewList.get(i).setText(this.lowerLatter[i]);
            i++;
        }
        this.btnLowerUpperCase.setText("大写");
    }

    public void setOutSide(TextView outSide, boolean isOld) {
        this.tvOutSide = outSide;
        this.isOld = isOld;
        LatexUtil.setIsOld(isOld);
    }

    public void showSubjectiveBoard(KeyboardParams params, String answer, List<LineAnswer> lineAnswers, String userId, String md5, boolean useFingerWrite, int deviceStyle, boolean isOld, boolean showRecord, int recordTime) {
        Log.d("johnson", "showSubjectiveBoard isOld is " + isOld);
        LatexUtil.setParams(md5);
        LatexUtil.setUserFingerWrite(useFingerWrite);
        LatexUtil.setDeviceStyle(deviceStyle);
        this.isOld = isOld;
        this.isShowRecord = showRecord;
        this.recordTime = recordTime;
        LatexUtil.setIsOld(isOld);
        this.keyboardType = params;
        this.userId = userId;
        this.tempAnswer = answer;
        this.tempLineAnswers = lineAnswers;
        if (lineAnswers == null || lineAnswers.size() == 0) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.tianshaokai.mathkeyboard.KeyboardFragment.6
            @Override // java.lang.Runnable
            public void run() {
                if (KeyboardFragment.this.getContext() != null) {
                    KeyboardFragment.this.tvInputSwitch.setText(KeyboardFragment.this.getString(R.string.switch_keyboard_icon));
                    KeyboardFragment.this.switchInputKeyboard(true);
                    KeyboardFragment.this.loadTempLineAnswers();
                    KeyboardFragment.this.notifyUpdateAdatper();
                    KeyboardFragment.this.selectLineAnswer = null;
                    KeyboardFragment.this.tvConfirm.setText("确定");
                    KeyboardFragment.this.tvConfirm.setBackgroundColor(Color.parseColor("#6492ff"));
                }
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadTempLineAnswers() {
        int size = this.tempLineAnswers.size();
        this.lineAnswers.clear();
        for (int i = 0; i < size; i++) {
            String thrumbPath = this.tempLineAnswers.get(i).getThrumbPath();
            String locusPath = this.tempLineAnswers.get(i).getLocusPath();
            File file = new File(thrumbPath);
            File file2 = new File(locusPath);
            if (file.exists() && file2.exists()) {
                this.lineAnswers.add(new LineAnswer(this.tempLineAnswers.get(i).getThrumbPath(), this.tempLineAnswers.get(i).getLocusPath(), false, Config.getRandomString()));
            }
        }
    }

    public void showObjectiveBoard(String answer, boolean isOld) {
        this.keyboardType = KeyboardParams.OBJECTIVE;
        this.tempAnswer = answer;
        this.isOld = isOld;
        LatexUtil.setIsOld(isOld);
    }

    private void switchKeyboard() {
        Log.d("johnson", "switch keyboard isOld is " + this.isOld);
        if (this.isOld) {
            this.llAll.setVisibility(0);
            this.rlShowInputLayout.setVisibility(0);
            this.llObjectiveId.setVisibility(8);
            this.rlWriteLayout.setVisibility(8);
            this.llLatterKeyBoardLayout.setVisibility(8);
            this.llMathKeyBoardLayout.setVisibility(0);
            this.rlSwitchIcon.setVisibility(8);
            this.tvPhoto.setVisibility(8);
            this.lvWriteView.setVisibility(8);
            this.hsvLatex.setVisibility(0);
            this.llMathKeyBoardLayout.invalidate();
            return;
        }
        int i = C165310.f735xddefcefe[this.keyboardType.ordinal()];
        if (i == 1) {
            this.llAll.setVisibility(8);
            this.llObjectiveId.setVisibility(0);
            String str = this.tempAnswer;
            if (str == null || str.equalsIgnoreCase("")) {
                return;
            }
            setObjectiveAnswer(this.tempAnswer);
            return;
        }
        if (i != 2) {
            return;
        }
        this.llAll.setVisibility(0);
        this.llObjectiveId.setVisibility(8);
        this.rlShowInputLayout.setVisibility(0);
        this.rlWriteLayout.setVisibility(8);
        this.llLatterKeyBoardLayout.setVisibility(8);
        this.llMathKeyBoardLayout.setVisibility(0);
        this.llMathKeyBoardLayout.invalidate();
        String str2 = this.tempAnswer;
        if (str2 == null || str2.equalsIgnoreCase("")) {
            return;
        }
        new Handler().postDelayed(new Runnable() { // from class: com.tianshaokai.mathkeyboard.KeyboardFragment.7
            @Override // java.lang.Runnable
            public void run() {
            }
        }, 500L);
    }

    /* JADX INFO: renamed from: com.tianshaokai.mathkeyboard.KeyboardFragment$10 */
    static /* synthetic */ class C165310 {

        /* JADX INFO: renamed from: $SwitchMap$com$tianshaokai$mathkeyboard$KeyboardFragment$KeyboardParams */
        static final /* synthetic */ int[] f735xddefcefe;

        static {
            int[] iArr = new int[KeyboardParams.values().length];
            f735xddefcefe = iArr;
            try {
                iArr[KeyboardParams.OBJECTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f735xddefcefe[KeyboardParams.KEYBOARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public void setOriginContent(String content) {
        this.originContent = content;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMathFormula(MathFormula mathFormula) {
        Assembles.getInstants().addMathFormula(getContext(), mathFormula);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCharacter(String content) {
        Assembles.getInstants().addSimpleSymbol(getContext(), content);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchShowAnswer(boolean isWirte) {
        if (isWirte) {
            this.lvWriteView.setVisibility(0);
            this.hsvLatex.setVisibility(8);
        } else {
            this.lvWriteView.setVisibility(8);
            this.hsvLatex.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeWriteSet() {
        if (this.mInkView.isEmpty()) {
            return;
        }
        Log.d("johnson", "executeWriteSet");
        int viewHeight = (int) (((double) ViewUtils.getViewHeight(this.rlShowInputLayout)) / 2.5d);
        Log.d("johnson", "input layout height is " + viewHeight);
        LineAnswer lineAnswer = this.selectLineAnswer;
        if (lineAnswer != null) {
            String thrumbPath = lineAnswer.getThrumbPath();
            String locusPath = this.selectLineAnswer.getLocusPath();
            Log.d("johnson", "name is " + thrumbPath);
            Log.d("johnson", "select stroke length is " + this.mInkView.getStrokeData().length);
            InkView inkView = this.mInkView;
            if (inkView != null) {
                float initThrumbHeight = viewHeight / inkView.getInitThrumbHeight(inkView.getStrokeData());
                InkView inkView2 = this.mInkView;
                inkView2.saveInkSizeThrumb(inkView2.getStrokeData(), thrumbPath, ((double) initThrumbHeight) <= 1.0d ? initThrumbHeight : 1.0f);
                this.mInkView.save(locusPath);
            }
        } else {
            String str = "/sdcard/mohen/practice/" + LatexUtil.getMd5() + "_" + (FileUtil.getMaxWriteItem(LatexUtil.getMd5()) + 1);
            String str2 = str + PracticeHelper.FORMAT_ANSWER_LOCUS;
            Log.d("johnson", "name is " + str);
            Log.d("johnson", "new stroke length is " + this.mInkView.getStrokeData().length);
            InkView inkView3 = this.mInkView;
            if (inkView3 != null) {
                float initThrumbHeight2 = viewHeight / inkView3.getInitThrumbHeight(inkView3.getStrokeData());
                InkView inkView4 = this.mInkView;
                inkView4.saveInkSizeThrumb(inkView4.getStrokeData(), str, ((double) initThrumbHeight2) <= 1.0d ? initThrumbHeight2 : 1.0f);
                this.mInkView.save(str2);
            }
            this.lineAnswers.add(new LineAnswer(str, str2, false, Config.getRandomString()));
        }
        for (LineAnswer lineAnswer2 : this.lineAnswers) {
            lineAnswer2.setSelect(false);
            lineAnswer2.setRandom(Config.getRandomString());
        }
        notifyUpdateAdatper();
        this.selectLineAnswer = null;
        if (this.lineAnswers.size() != 0) {
            this.tvConfirm.setText("确定");
            this.tvConfirm.setBackgroundColor(Color.parseColor("#6492ff"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyUpdateAdatper() {
        LineAnswerAdapter lineAnswerAdapter = this.mLineAnswerAdapter;
        if (lineAnswerAdapter == null) {
            Log.d("johnson", "new line answer adapter");
            LineAnswerAdapter lineAnswerAdapter2 = new LineAnswerAdapter(getContext(), this.lineAnswers, new LineAnswerAdapter.DeleteCallback() { // from class: com.tianshaokai.mathkeyboard.KeyboardFragment.8
                @Override // com.tianshaokai.mathkeyboard.adapter.LineAnswerAdapter.DeleteCallback
                public void delete(int position) {
                    Log.d("johnson", "lineAnswer delete position is " + position);
                    File file = new File(((LineAnswer) KeyboardFragment.this.lineAnswers.get(position)).getThrumbPath());
                    if (file.exists()) {
                        file.delete();
                    }
                    File file2 = new File(((LineAnswer) KeyboardFragment.this.lineAnswers.get(position)).getLocusPath());
                    if (file2.exists()) {
                        file2.delete();
                    }
                    KeyboardFragment.this.lineAnswers.remove(position);
                    KeyboardFragment.this.mLineAnswerAdapter.updateData(KeyboardFragment.this.lineAnswers);
                    Log.d("johnson", "lineAnswer size is " + KeyboardFragment.this.lineAnswers.size());
                    KeyboardFragment.this.mLineAnswerAdapter.notifyDataSetChanged();
                    KeyboardFragment.this.mInkView.clear();
                    KeyboardFragment.this.selectLineAnswer = null;
                    if (KeyboardFragment.this.lineAnswers.size() == 0) {
                        KeyboardFragment.this.tvConfirm.setText("关闭");
                        KeyboardFragment.this.tvConfirm.setBackgroundColor(Color.parseColor("#b8b8b8"));
                        File file3 = new File("/sdcard/mohen/practice/" + LatexUtil.getMd5());
                        if (file3.exists()) {
                            file3.delete();
                        }
                    }
                }
            });
            this.mLineAnswerAdapter = lineAnswerAdapter2;
            this.lvWriteView.setAdapter((ListAdapter) lineAnswerAdapter2);
            return;
        }
        lineAnswerAdapter.updateData(this.lineAnswers);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchInputKeyboard(boolean isWrite) {
        if (isWrite) {
            this.inputType = InputParams.HANDWRITE;
            this.llMathKeyBoardLayout.setVisibility(8);
            this.llDefaultLayout.setVisibility(8);
            this.tlAlgebraLayout.setVisibility(8);
            this.llGeometryLayout.setVisibility(8);
            this.llLatterKeyBoardLayout.setVisibility(8);
            this.rlWriteLayout.setVisibility(0);
            switchShowAnswer(true);
            if (this.lineAnswers.size() == 0) {
                this.tvConfirm.setText("关闭");
                this.tvConfirm.setBackgroundColor(Color.parseColor("#b8b8b8"));
                return;
            } else {
                this.tvConfirm.setText("确定");
                this.tvConfirm.setBackgroundColor(Color.parseColor("#6492ff"));
                return;
            }
        }
        this.inputType = InputParams.OTHER;
        this.rlWriteLayout.setVisibility(8);
        this.llMathKeyBoardLayout.setVisibility(0);
        this.llDefaultLayout.setVisibility(0);
        switchShowAnswer(false);
        if (ViewAssembleManager.getInstance().toLatexString().message.toString().equalsIgnoreCase("输入框中内容为空")) {
            this.tvConfirm.setText("关闭");
            this.tvConfirm.setBackgroundColor(Color.parseColor("#b8b8b8"));
        } else {
            this.tvConfirm.setText("确定");
            this.tvConfirm.setBackgroundColor(Color.parseColor("#6492ff"));
        }
    }

    class MyCheckedChangedListener implements CompoundButton.OnCheckedChangeListener {
        MyCheckedChangedListener() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (buttonView.getId() == R.id.cbClear || buttonView.getId() == R.id.cbSet) {
                if (buttonView.getId() == R.id.cbClear) {
                    if (!isChecked || KeyboardFragment.this.mInkView == null) {
                        return;
                    }
                    KeyboardFragment.this.mInkView.clear();
                    KeyboardFragment.this.cbClear.setChecked(false);
                    return;
                }
                if (buttonView.getId() == R.id.cbSet && isChecked) {
                    KeyboardFragment.this.switchShowAnswer(true);
                    if (KeyboardFragment.this.mInkView != null) {
                        KeyboardFragment.this.executeWriteSet();
                        KeyboardFragment.this.mInkView.clear();
                    }
                    KeyboardFragment.this.cbSet.setChecked(false);
                    return;
                }
                return;
            }
            if (isChecked) {
                buttonView.setTextColor(-1);
                KeyboardFragment.this.judgeChoice(buttonView.getId());
            } else {
                buttonView.setTextColor(-16777216);
            }
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < KeyboardFragment.this.checkBoxs.size(); i++) {
                if (((CheckBox) KeyboardFragment.this.checkBoxs.get(i)).isChecked()) {
                    sb.append(((CheckBox) KeyboardFragment.this.checkBoxs.get(i)).getText().toString());
                }
            }
            Log.d("johnson", "answer is " + sb.toString());
            if (KeyboardFragment.this.mKeyboardObjectiveCallback != null) {
                KeyboardFragment.this.mKeyboardObjectiveCallback.chooseObjective(sb.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void judgeChoice(int id) {
        if (id == R.id.cbChoiceA || id == R.id.cbChoiceB || id == R.id.cbChoiceC || id == R.id.cbChoiceD || id == R.id.cbChoiceE || id == R.id.cbChoiceF || id == R.id.cbChoiceG || id == R.id.cbChoiceH || id == R.id.cbChoiceI || id == R.id.cbChoiceJ) {
            this.cbChoiceRight.setChecked(false);
            this.cbChoiceWrong.setChecked(false);
            return;
        }
        if (id == R.id.cbChoiceRight) {
            this.cbChoiceA.setChecked(false);
            this.cbChoiceB.setChecked(false);
            this.cbChoiceC.setChecked(false);
            this.cbChoiceD.setChecked(false);
            this.cbChoiceE.setChecked(false);
            this.cbChoiceF.setChecked(false);
            this.cbChoiceG.setChecked(false);
            this.cbChoiceH.setChecked(false);
            this.cbChoiceI.setChecked(false);
            this.cbChoiceJ.setChecked(false);
            this.cbChoiceWrong.setChecked(false);
            return;
        }
        if (id == R.id.cbChoiceWrong) {
            this.cbChoiceA.setChecked(false);
            this.cbChoiceB.setChecked(false);
            this.cbChoiceC.setChecked(false);
            this.cbChoiceD.setChecked(false);
            this.cbChoiceE.setChecked(false);
            this.cbChoiceF.setChecked(false);
            this.cbChoiceG.setChecked(false);
            this.cbChoiceH.setChecked(false);
            this.cbChoiceI.setChecked(false);
            this.cbChoiceJ.setChecked(false);
            this.cbChoiceRight.setChecked(false);
        }
    }

    public void setObjectiveAnswer(String choice) {
        if (choice.contains(getActivity().getString(R.string.choices_a))) {
            this.cbChoiceA.setChecked(true);
        } else {
            this.cbChoiceA.setChecked(false);
        }
        if (choice.contains(getActivity().getString(R.string.choices_b))) {
            this.cbChoiceB.setChecked(true);
        } else {
            this.cbChoiceB.setChecked(false);
        }
        if (choice.contains(getActivity().getString(R.string.choices_c))) {
            this.cbChoiceC.setChecked(true);
        } else {
            this.cbChoiceC.setChecked(false);
        }
        if (choice.contains(getActivity().getString(R.string.choices_d))) {
            this.cbChoiceD.setChecked(true);
        } else {
            this.cbChoiceD.setChecked(false);
        }
        if (choice.contains(getActivity().getString(R.string.choices_e))) {
            this.cbChoiceE.setChecked(true);
        } else {
            this.cbChoiceE.setChecked(false);
        }
        if (choice.contains(getActivity().getString(R.string.choices_f))) {
            this.cbChoiceF.setChecked(true);
        } else {
            this.cbChoiceF.setChecked(false);
        }
        if (choice.contains(getActivity().getString(R.string.choices_g))) {
            this.cbChoiceG.setChecked(true);
        } else {
            this.cbChoiceG.setChecked(false);
        }
        if (choice.contains(getActivity().getString(R.string.choices_h))) {
            this.cbChoiceH.setChecked(true);
        } else {
            this.cbChoiceH.setChecked(false);
        }
        if (choice.contains(getActivity().getString(R.string.choices_i))) {
            this.cbChoiceI.setChecked(true);
        } else {
            this.cbChoiceI.setChecked(false);
        }
        if (choice.contains(getActivity().getString(R.string.choices_j))) {
            this.cbChoiceJ.setChecked(true);
        } else {
            this.cbChoiceJ.setChecked(false);
        }
        if (choice.contains(getActivity().getString(R.string.judge_yes))) {
            this.cbChoiceRight.setChecked(true);
        } else {
            this.cbChoiceRight.setChecked(false);
        }
        if (choice.contains(getActivity().getString(R.string.judge_no))) {
            this.cbChoiceWrong.setChecked(true);
        } else {
            this.cbChoiceWrong.setChecked(false);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        if (this.responseDismiss) {
            Log.d("johnson", "dialog onDismiss execute");
            executeWriteSet();
            BitmapUtil.makeLineAnswerBitmap(LatexUtil.getMd5(), this.lineAnswers, new BitmapUtil.LineAnswerCallback() { // from class: com.tianshaokai.mathkeyboard.KeyboardFragment.9
                @Override // com.tianshaokai.mathkeyboard.utils.BitmapUtil.LineAnswerCallback
                public void onMakeLineAnswerAchieve(String file) {
                    if (KeyboardFragment.this.mKeyboardSubjectiveCallback != null) {
                        if (file.equalsIgnoreCase("")) {
                            KeyboardFragment.this.mKeyboardSubjectiveCallback.setSubjectiveAnswer(2, "", "", null);
                        } else {
                            KeyboardFragment.this.mKeyboardSubjectiveCallback.setSubjectiveAnswer(2, "", Base64Utils.imageToBase64(file), KeyboardFragment.this.lineAnswers);
                        }
                    }
                }
            });
        } else {
            Log.d("johnson", "dialog onDismiss not execute");
            this.responseDismiss = true;
        }
        super.onDismiss(dialog);
    }

    public void clearLocusTempAnswer() {
        this.responseDismiss = false;
        List<LineAnswer> list = this.lineAnswers;
        if (list != null) {
            list.clear();
        }
        InkView inkView = this.mInkView;
        if (inkView != null) {
            inkView.clear();
        }
        String str = LatexUtil.getMd5() + "_";
        File file = new File("/sdcard/mohen/practice/");
        if (file.exists()) {
            for (File file2 : file.listFiles()) {
                if (file2.getName().contains(str)) {
                    file2.delete();
                }
            }
        }
    }

    public void setKeyboardObjectiveCallback(KeyboardObjectiveCallback mCallback) {
        this.mKeyboardObjectiveCallback = mCallback;
    }

    public void setKeyboardSubjectiveCallback(KeyboardSubjectiveCallback mCallback) {
        this.mKeyboardSubjectiveCallback = mCallback;
    }

    public void setKeyboardSwitchToSystemCallback(KeyboardSwitchToSystemCallback mKeyboardSwitchToSystemCallback) {
        this.mKeyboardSwitchToSystemCallback = mKeyboardSwitchToSystemCallback;
    }

    public boolean isHasMoveUp() {
        return this.hasMoveUp;
    }

    public void setHasMoveUp(boolean hasMoveUp) {
        this.hasMoveUp = hasMoveUp;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        LateXConfig.getInstance().setHsvLatex(null);
        LateXConfig.getInstance().setRl_root(null);
        LateXConfig.getInstance().setConfirmView(null);
        ViewAssembleManager.getInstance().release();
    }
}
