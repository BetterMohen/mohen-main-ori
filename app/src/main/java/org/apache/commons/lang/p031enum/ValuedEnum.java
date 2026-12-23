package org.apache.commons.lang.p031enum;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import org.apache.commons.lang.ClassUtils;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ValuedEnum extends Enum {
    private static final long serialVersionUID = -7129650521543789085L;
    private final int iValue;

    protected ValuedEnum(String str, int i) {
        super(str);
        this.iValue = i;
    }

    protected static Enum getEnum(Class cls, int i) {
        if (cls == null) {
            throw new IllegalArgumentException("The Enum Class must not be null");
        }
        for (ValuedEnum valuedEnum : Enum.getEnumList(cls)) {
            if (valuedEnum.getValue() == i) {
                return valuedEnum;
            }
        }
        return null;
    }

    public final int getValue() {
        return this.iValue;
    }

    @Override // org.apache.commons.lang.p031enum.Enum, java.lang.Comparable
    public int compareTo(Object obj) {
        return this.iValue - ((ValuedEnum) obj).iValue;
    }

    @Override // org.apache.commons.lang.p031enum.Enum
    public String toString() {
        if (this.iToString == null) {
            this.iToString = new StringBuffer().append(ClassUtils.getShortClassName(getEnumClass())).append(LatexConstant.Bracket_Left).append(getName()).append(LatexConstant.EQUAL).append(getValue()).append(LatexConstant.Bracket_Right).toString();
        }
        return this.iToString;
    }
}
