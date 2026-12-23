package com.tianshaokai.mathkeyboard.manager;

import android.content.Context;
import android.util.Log;
import com.tianshaokai.mathkeyboard.widget.FormulaView;

/* JADX INFO: loaded from: classes2.dex */
public class Parser {
    private static final String TAG = "johnson";

    public static void latex2View(Context context, String str) {
        Log.d("johnson", "需要解析的latex公式为：" + str);
        int length = 0;
        while (length < str.length()) {
            int i = length + 1;
            String strSubstring = str.substring(length, i);
            if (strSubstring.equals("\\")) {
                String strSubstring2 = str.substring(i, str.indexOf(LatexConstant.Brace_Left, i));
                length += strSubstring2.length() + 1;
                MathFormula formulaType = Latex2View.getFormulaType(strSubstring2);
                FormulaView formulaViewAddMathFormula = Assembles.getInstants().addMathFormula(context, formulaType);
                if (formulaType == MathFormula.Fraction) {
                    boolean z = false;
                    int i2 = 0;
                    int i3 = 0;
                    String str2 = "";
                    int i4 = length;
                    while (length < str.length()) {
                        int i5 = length + 1;
                        String strSubstring3 = str.substring(length, i5);
                        str2 = str2 + strSubstring3;
                        if (strSubstring3.equals(LatexConstant.Brace_Left)) {
                            if (z) {
                                i2++;
                            } else {
                                z = true;
                            }
                        } else if (!strSubstring3.equals("}")) {
                            continue;
                        } else if (i2 > 0) {
                            i2--;
                        } else if (i2 != 0) {
                            Log.e("johnson", "计算出错：" + i2);
                        } else if (z) {
                            i3++;
                            if (i3 == 1) {
                                String strSubstring4 = str.substring(i5, length + 2);
                                if (!strSubstring4.equals(LatexConstant.Brace_Left)) {
                                    Log.e("johnson", "解析出错了：" + strSubstring4);
                                    break;
                                }
                                z = false;
                            } else {
                                if (i3 == 2) {
                                    break;
                                }
                                z = false;
                            }
                        } else {
                            continue;
                        }
                        i4++;
                        length = i5;
                    }
                    formulaViewAddMathFormula.parseLatexString(str2);
                    ViewAssembleManager.getInstance().getRootView().performClick();
                    length = i4 + 1;
                }
            } else {
                Assembles.getInstants().addSimpleSymbol(context, strSubstring);
                Log.d("johnson", "add symbol：" + strSubstring);
                length = i;
            }
        }
    }

    public static void test(Context context) {
        Assembles.getInstants().addMathFormula(context, MathFormula.Power2);
        Assembles.getInstants().addSimpleSymbol(context, LatexConstant.Num_4);
    }

    private boolean isSeparator(String subStr) {
        subStr.equals("");
        return true;
    }
}
