package com.tianshaokai.jlatexmath.core;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MatrixAtom extends Atom {
    public static final int ALIGN = 2;
    public static final int ALIGNAT = 3;
    public static final int ALIGNED = 6;
    public static final int ALIGNEDAT = 7;
    public static final int ARRAY = 0;
    public static final int FLALIGN = 4;
    public static final int MATRIX = 1;
    public static final int SMALLMATRIX = 5;
    private boolean isAlign;
    private boolean isAlignat;
    private boolean isFl;
    private boolean isPartial;
    private ArrayOfAtoms matrix;
    private int[] position;
    private boolean spaceAround;
    private int type;
    private Map<Integer, VlineAtom> vlines;
    public static SpaceAtom hsep = new SpaceAtom(0, 1.0f, 0.0f, 0.0f);
    public static SpaceAtom semihsep = new SpaceAtom(0, 0.5f, 0.0f, 0.0f);
    public static SpaceAtom vsep_in = new SpaceAtom(1, 0.0f, 1.0f, 0.0f);
    public static SpaceAtom vsep_ext_top = new SpaceAtom(1, 0.0f, 0.4f, 0.0f);
    public static SpaceAtom vsep_ext_bot = new SpaceAtom(1, 0.0f, 0.4f, 0.0f);
    private static final Box nullBox = new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
    private static SpaceAtom align = new SpaceAtom(2);

    public MatrixAtom(boolean isPartial, ArrayOfAtoms array, String options, boolean spaceAround) {
        this.vlines = new HashMap();
        this.isPartial = isPartial;
        this.matrix = array;
        this.type = 0;
        this.spaceAround = spaceAround;
        parsePositions(new StringBuffer(options));
    }

    public MatrixAtom(boolean isPartial, ArrayOfAtoms array, String options) {
        this(isPartial, array, options, false);
    }

    public MatrixAtom(ArrayOfAtoms array, String options) {
        this(false, array, options);
    }

    public MatrixAtom(boolean isPartial, ArrayOfAtoms array, int type) {
        this(isPartial, array, type, false);
    }

    public MatrixAtom(boolean isPartial, ArrayOfAtoms array, int type, boolean spaceAround) {
        this.vlines = new HashMap();
        this.isPartial = isPartial;
        this.matrix = array;
        this.type = type;
        this.spaceAround = spaceAround;
        if (type != 1 && type != 5) {
            this.position = new int[array.col];
            for (int i = 0; i < this.matrix.col; i += 2) {
                this.position[i] = 1;
                int i2 = i + 1;
                if (i2 < this.matrix.col) {
                    this.position[i2] = 0;
                }
            }
            return;
        }
        this.position = new int[array.col];
        for (int i3 = 0; i3 < this.matrix.col; i3++) {
            this.position[i3] = 2;
        }
    }

    public MatrixAtom(boolean isPartial, ArrayOfAtoms array, int type, int alignment) {
        this(isPartial, array, type, alignment, true);
    }

    public MatrixAtom(boolean isPartial, ArrayOfAtoms array, int type, int alignment, boolean spaceAround) {
        this.vlines = new HashMap();
        this.isPartial = isPartial;
        this.matrix = array;
        this.type = type;
        this.spaceAround = spaceAround;
        this.position = new int[array.col];
        for (int i = 0; i < this.matrix.col; i++) {
            this.position[i] = alignment;
        }
    }

    public MatrixAtom(ArrayOfAtoms array, int type) {
        this(false, array, type);
    }

    private void parsePositions(StringBuffer opt) {
        int pos;
        int length = opt.length();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < length) {
            char cCharAt = opt.charAt(i);
            if (cCharAt != '\t' && cCharAt != ' ') {
                if (cCharAt == '*') {
                    int i2 = i + 1;
                    TeXParser teXParser = new TeXParser(this.isPartial, opt.substring(i2), new TeXFormula(), false);
                    String[] optsArgs = teXParser.getOptsArgs(2, 0);
                    pos = i2 + teXParser.getPos();
                    int i3 = Integer.parseInt(optsArgs[1]);
                    String str = "";
                    for (int i4 = 0; i4 < i3; i4++) {
                        str = str + optsArgs[2];
                    }
                    opt.insert(pos, str);
                    length = opt.length();
                } else if (cCharAt == '@') {
                    int i5 = i + 1;
                    TeXParser teXParser2 = new TeXParser(this.isPartial, opt.substring(i5), new TeXFormula(), false);
                    Atom argument = teXParser2.getArgument();
                    this.matrix.col++;
                    for (int i6 = 0; i6 < this.matrix.row; i6++) {
                        this.matrix.array.get(i6).add(arrayList.size(), argument);
                    }
                    arrayList.add(5);
                    pos = i5 + teXParser2.getPos();
                } else if (cCharAt == 'c') {
                    arrayList.add(2);
                } else if (cCharAt == 'l') {
                    arrayList.add(0);
                } else if (cCharAt == 'r') {
                    arrayList.add(1);
                } else if (cCharAt == '|') {
                    int i7 = 1;
                    while (true) {
                        i++;
                        if (i >= length) {
                            break;
                        }
                        if (opt.charAt(i) != '|') {
                            i--;
                            break;
                        }
                        i7++;
                    }
                    this.vlines.put(Integer.valueOf(arrayList.size()), new VlineAtom(i7));
                } else {
                    arrayList.add(2);
                }
                i = pos - 1;
            }
            i++;
        }
        for (int size = arrayList.size(); size < this.matrix.col; size++) {
            arrayList.add(2);
        }
        if (arrayList.size() != 0) {
            Integer[] numArr = (Integer[]) arrayList.toArray(new Integer[0]);
            this.position = new int[numArr.length];
            for (int i8 = 0; i8 < numArr.length; i8++) {
                this.position[i8] = numArr[i8].intValue();
            }
            return;
        }
        this.position = new int[]{2};
    }

    public Box[] getColumnSep(TeXEnvironment env, float width) {
        Box boxCreateBox;
        Box boxCreateBox2;
        int i = this.matrix.row;
        int i2 = this.matrix.col;
        Box[] boxArr = new Box[i2 + 1];
        float textwidth = env.getTextwidth();
        int i3 = this.type;
        if (i3 == 6 || i3 == 7) {
            textwidth = Float.POSITIVE_INFINITY;
        }
        int i4 = 2;
        int i5 = 1;
        switch (i3) {
            case 0:
                if (this.position[0] == 5) {
                    boxArr[1] = new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
                } else {
                    i4 = 1;
                }
                if (this.spaceAround) {
                    boxArr[0] = semihsep.createBox(env);
                } else {
                    boxArr[0] = new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
                }
                boxArr[i2] = boxArr[0];
                Box boxCreateBox3 = hsep.createBox(env);
                while (i4 < i2) {
                    if (this.position[i4] == 5) {
                        boxArr[i4] = new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
                        int i6 = i4 + 1;
                        boxArr[i6] = boxArr[i4];
                        i4 = i6;
                    } else {
                        boxArr[i4] = boxCreateBox3;
                    }
                    i4++;
                }
                return boxArr;
            case 1:
            case 5:
                boxArr[0] = nullBox;
                boxArr[i2] = boxArr[0];
                Box boxCreateBox4 = hsep.createBox(env);
                while (i5 < i2) {
                    boxArr[i5] = boxCreateBox4;
                    i5++;
                }
                return boxArr;
            case 2:
            case 6:
                Box boxCreateBox5 = align.createBox(env);
                if (textwidth != Float.POSITIVE_INFINITY) {
                    boxCreateBox = new StrutBox(Math.max(((textwidth - width) - ((i2 / 2) * boxCreateBox5.getWidth())) / ((float) Math.floor((i2 + 3) / 2)), 0.0f), 0.0f, 0.0f, 0.0f);
                } else {
                    boxCreateBox = hsep.createBox(env);
                }
                boxArr[i2] = boxCreateBox;
                for (int i7 = 0; i7 < i2; i7++) {
                    if (i7 % 2 == 0) {
                        boxArr[i7] = boxCreateBox;
                    } else {
                        boxArr[i7] = boxCreateBox5;
                    }
                }
                break;
            case 3:
            case 7:
                float fMax = textwidth != Float.POSITIVE_INFINITY ? Math.max((textwidth - width) / 2.0f, 0.0f) : 0.0f;
                Box boxCreateBox6 = align.createBox(env);
                Box box = nullBox;
                boxArr[0] = new StrutBox(fMax, 0.0f, 0.0f, 0.0f);
                boxArr[i2] = boxArr[0];
                while (i5 < i2) {
                    if (i5 % 2 == 0) {
                        boxArr[i5] = box;
                    } else {
                        boxArr[i5] = boxCreateBox6;
                    }
                    i5++;
                }
                break;
            case 4:
                Box boxCreateBox7 = align.createBox(env);
                if (textwidth != Float.POSITIVE_INFINITY) {
                    boxCreateBox2 = new StrutBox(Math.max(((textwidth - width) - ((i2 / 2) * boxCreateBox7.getWidth())) / ((float) Math.floor((i2 - 1) / 2)), 0.0f), 0.0f, 0.0f, 0.0f);
                } else {
                    boxCreateBox2 = hsep.createBox(env);
                }
                boxArr[0] = nullBox;
                boxArr[i2] = boxArr[0];
                while (i5 < i2) {
                    if (i5 % 2 == 0) {
                        boxArr[i5] = boxCreateBox2;
                    } else {
                        boxArr[i5] = boxCreateBox7;
                    }
                    i5++;
                }
                break;
        }
        if (textwidth == Float.POSITIVE_INFINITY) {
            boxArr[0] = nullBox;
            boxArr[i2] = boxArr[0];
        }
        return boxArr;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:72:0x022d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0235  */
    /* JADX WARN: Code duplicated, block: B:75:0x0275  */
    /* JADX WARN: Code duplicated, block: B:76:0x027e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0289  */
    /* JADX WARN: Code duplicated, block: B:80:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:82:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:84:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:86:0x031c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0331  */
    /* JADX WARN: Code duplicated, block: B:88:0x0347  */
    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        TeXEnvironment teXEnvironment;
        float f;
        VerticalBox verticalBox;
        HorizontalBox horizontalBox;
        boolean zHasRightVline;
        int i;
        int i2;
        Box boxCreateBox;
        boolean z;
        int i3;
        Atom atom;
        int i4 = this.matrix.row;
        int i5 = this.matrix.col;
        int i6 = 0;
        Integer num = 0;
        Box[][] boxArr = (Box[][]) Array.newInstance((Class<?>) Box.class, i4, i5);
        float[] fArr = new float[i4];
        float[] fArr2 = new float[i4];
        float[] fArr3 = new float[i5];
        float defaultRuleThickness = env.getTeXFont().getDefaultRuleThickness(env.getStyle());
        if (this.type == 5) {
            TeXEnvironment teXEnvironmentCopy = env.copy();
            teXEnvironmentCopy.setStyle(4);
            teXEnvironment = teXEnvironmentCopy;
        } else {
            teXEnvironment = env;
        }
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        while (true) {
            f = 0.0f;
            if (i7 >= i4) {
                break;
            }
            fArr[i7] = 0.0f;
            fArr2[i7] = 0.0f;
            int i8 = i6;
            while (i8 < i5) {
                try {
                    atom = this.matrix.array.get(i7).get(i8);
                } catch (Exception unused) {
                    boxArr[i7][i8 - 1].type = 11;
                    i8 = i5 - 1;
                    atom = null;
                }
                boxArr[i7][i8] = atom == null ? nullBox : atom.createBox(teXEnvironment);
                fArr[i7] = Math.max(boxArr[i7][i8].getDepth(), fArr[i7]);
                fArr2[i7] = Math.max(boxArr[i7][i8].getHeight(), fArr2[i7]);
                if (boxArr[i7][i8].type != 12) {
                    fArr3[i8] = Math.max(boxArr[i7][i8].getWidth(), fArr3[i8]);
                } else {
                    MulticolumnAtom multicolumnAtom = (MulticolumnAtom) atom;
                    multicolumnAtom.setRowColumn(i7, i8);
                    arrayList.add(multicolumnAtom);
                }
                i8++;
            }
            i7++;
            i6 = 0;
        }
        int i9 = 0;
        while (i9 < arrayList.size()) {
            MulticolumnAtom multicolumnAtom2 = (MulticolumnAtom) arrayList.get(i9);
            int col = multicolumnAtom2.getCol();
            int row = multicolumnAtom2.getRow();
            int skipped = multicolumnAtom2.getSkipped();
            float f2 = f;
            int i10 = col;
            while (true) {
                i3 = col + skipped;
                if (i10 >= i3) {
                    break;
                }
                f2 += fArr3[i10];
                i10++;
            }
            if (boxArr[row][col].getWidth() > f2) {
                float width = (boxArr[row][col].getWidth() - f2) / skipped;
                while (col < i3) {
                    fArr3[col] = fArr3[col] + width;
                    col++;
                }
            }
            i9++;
            f = 0.0f;
        }
        float f3 = 0.0f;
        for (int i11 = 0; i11 < i5; i11++) {
            f3 += fArr3[i11];
        }
        Box[] columnSep = getColumnSep(teXEnvironment, f3);
        float width2 = f3;
        for (int i12 = 0; i12 < i5 + 1; i12++) {
            width2 += columnSep[i12].getWidth();
            if (this.vlines.get(Integer.valueOf(i12)) != null) {
                width2 += this.vlines.get(Integer.valueOf(i12)).getWidth(teXEnvironment);
            }
        }
        VerticalBox verticalBox2 = new VerticalBox();
        Box boxCreateBox2 = vsep_in.createBox(teXEnvironment);
        verticalBox2.add(vsep_ext_top.createBox(teXEnvironment));
        boxCreateBox2.getHeight();
        int i13 = 0;
        while (i13 < i4) {
            HorizontalBox horizontalBox2 = new HorizontalBox();
            int i14 = 0;
            while (i14 < i5) {
                int i15 = i4;
                int i16 = boxArr[i13][i14].type;
                VerticalBox verticalBox3 = verticalBox2;
                if (i16 == -1) {
                    width2 = width2;
                    if (i14 != 0) {
                        if (this.vlines.get(num) != null) {
                            VlineAtom vlineAtom = this.vlines.get(num);
                            vlineAtom.setHeight(fArr2[i13] + fArr[i13] + boxCreateBox2.getHeight());
                            vlineAtom.setShift(fArr[i13] + (boxCreateBox2.getHeight() / 2.0f));
                            Box boxCreateBox3 = vlineAtom.createBox(teXEnvironment);
                            horizontalBox2.add(new HorizontalBox(boxCreateBox3, columnSep[0].getWidth() + boxCreateBox3.getWidth(), 0));
                        } else {
                            horizontalBox2.add(columnSep[0]);
                        }
                    }
                    if (boxArr[i13][i14].type == -1) {
                        horizontalBox2.add(new HorizontalBox(boxArr[i13][i14], fArr3[i14], this.position[i14]));
                        horizontalBox = horizontalBox2;
                        i13 = i13;
                        zHasRightVline = true;
                    } else {
                        int i17 = i14;
                        horizontalBox = horizontalBox2;
                        i13 = i13;
                        Box boxGenerateMulticolumn = generateMulticolumn(teXEnvironment, columnSep, fArr3, i13, i17);
                        MulticolumnAtom multicolumnAtom3 = (MulticolumnAtom) this.matrix.array.get(i13).get(i17);
                        int skipped2 = (multicolumnAtom3.getSkipped() - 1) + i17;
                        horizontalBox.add(boxGenerateMulticolumn);
                        zHasRightVline = multicolumnAtom3.hasRightVline();
                        i14 = skipped2;
                    }
                    if (zHasRightVline) {
                        i2 = i14 + 1;
                        if (this.vlines.get(Integer.valueOf(i2)) != null) {
                            VlineAtom vlineAtom2 = this.vlines.get(Integer.valueOf(i2));
                            vlineAtom2.setHeight(fArr2[i13] + fArr[i13] + boxCreateBox2.getHeight());
                            vlineAtom2.setShift(fArr[i13] + (boxCreateBox2.getHeight() / 2.0f));
                            boxCreateBox = vlineAtom2.createBox(teXEnvironment);
                            if (i14 < i5 - 1) {
                                horizontalBox.add(new HorizontalBox(boxCreateBox, columnSep[i2].getWidth() + boxCreateBox.getWidth(), 2));
                            } else {
                                horizontalBox.add(new HorizontalBox(boxCreateBox, columnSep[i2].getWidth() + boxCreateBox.getWidth(), 1));
                            }
                        } else {
                            horizontalBox.add(columnSep[i14 + 1]);
                        }
                    } else {
                        horizontalBox.add(columnSep[i14 + 1]);
                    }
                    horizontalBox2 = horizontalBox;
                    i = 1;
                } else {
                    switch (i16) {
                        case 11:
                            float textwidth = teXEnvironment.getTextwidth();
                            if (textwidth == Float.POSITIVE_INFINITY) {
                                textwidth = fArr3[i14];
                            }
                            HorizontalBox horizontalBox3 = new HorizontalBox(boxArr[i13][i14], textwidth, 0);
                            i14 = i5 - 1;
                            horizontalBox2 = horizontalBox3;
                            i = 1;
                            break;
                        case 12:
                            width2 = width2;
                            if (i14 != 0) {
                                if (this.vlines.get(num) != null) {
                                    VlineAtom vlineAtom3 = this.vlines.get(num);
                                    vlineAtom3.setHeight(fArr2[i13] + fArr[i13] + boxCreateBox2.getHeight());
                                    vlineAtom3.setShift(fArr[i13] + (boxCreateBox2.getHeight() / 2.0f));
                                    Box boxCreateBox4 = vlineAtom3.createBox(teXEnvironment);
                                    horizontalBox2.add(new HorizontalBox(boxCreateBox4, columnSep[0].getWidth() + boxCreateBox4.getWidth(), 0));
                                } else {
                                    horizontalBox2.add(columnSep[0]);
                                }
                            }
                            if (boxArr[i13][i14].type == -1) {
                                horizontalBox2.add(new HorizontalBox(boxArr[i13][i14], fArr3[i14], this.position[i14]));
                                horizontalBox = horizontalBox2;
                                i13 = i13;
                                zHasRightVline = true;
                            } else {
                                int i18 = i14;
                                horizontalBox = horizontalBox2;
                                i13 = i13;
                                Box boxGenerateMulticolumn2 = generateMulticolumn(teXEnvironment, columnSep, fArr3, i13, i18);
                                MulticolumnAtom multicolumnAtom4 = (MulticolumnAtom) this.matrix.array.get(i13).get(i18);
                                int skipped3 = (multicolumnAtom4.getSkipped() - 1) + i18;
                                horizontalBox.add(boxGenerateMulticolumn2);
                                zHasRightVline = multicolumnAtom4.hasRightVline();
                                i14 = skipped3;
                            }
                            if (zHasRightVline) {
                                i2 = i14 + 1;
                                if (this.vlines.get(Integer.valueOf(i2)) != null) {
                                    VlineAtom vlineAtom4 = this.vlines.get(Integer.valueOf(i2));
                                    vlineAtom4.setHeight(fArr2[i13] + fArr[i13] + boxCreateBox2.getHeight());
                                    vlineAtom4.setShift(fArr[i13] + (boxCreateBox2.getHeight() / 2.0f));
                                    boxCreateBox = vlineAtom4.createBox(teXEnvironment);
                                    if (i14 < i5 - 1) {
                                        horizontalBox.add(new HorizontalBox(boxCreateBox, columnSep[i2].getWidth() + boxCreateBox.getWidth(), 2));
                                    } else {
                                        horizontalBox.add(new HorizontalBox(boxCreateBox, columnSep[i2].getWidth() + boxCreateBox.getWidth(), 1));
                                    }
                                } else {
                                    horizontalBox.add(columnSep[i14 + 1]);
                                }
                            } else {
                                horizontalBox.add(columnSep[i14 + 1]);
                            }
                            horizontalBox2 = horizontalBox;
                            i = 1;
                            break;
                        case 13:
                            HlineAtom hlineAtom = (HlineAtom) this.matrix.array.get(i13).get(i14);
                            hlineAtom.setWidth(width2);
                            if (i13 >= 1) {
                                width2 = width2;
                                if (this.matrix.array.get(i13 - 1).get(i14) instanceof HlineAtom) {
                                    z = false;
                                    horizontalBox2.add(new StrutBox(0.0f, defaultRuleThickness * 2.0f, 0.0f, 0.0f));
                                    hlineAtom.setShift(((-boxCreateBox2.getHeight()) / 2.0f) + defaultRuleThickness);
                                }
                                horizontalBox2.add(hlineAtom.createBox(teXEnvironment));
                                boxCreateBox2 = boxCreateBox2;
                                fArr3 = fArr3;
                                i14 = i5;
                                num = num;
                                i13 = i13;
                                i = 1;
                            } else {
                                width2 = width2;
                            }
                            z = false;
                            hlineAtom.setShift((-boxCreateBox2.getHeight()) / 2.0f);
                            horizontalBox2.add(hlineAtom.createBox(teXEnvironment));
                            boxCreateBox2 = boxCreateBox2;
                            fArr3 = fArr3;
                            i14 = i5;
                            num = num;
                            i13 = i13;
                            i = 1;
                            break;
                        default:
                            i = 1;
                            break;
                    }
                }
                i14 += i;
                i13 = i13;
                teXEnvironment = teXEnvironment;
                verticalBox2 = verticalBox3;
                i4 = i15;
                width2 = width2;
                boxCreateBox2 = boxCreateBox2;
                num = num;
                fArr3 = fArr3;
            }
            Box box = boxCreateBox2;
            float[] fArr4 = fArr3;
            int i19 = i4;
            float f4 = width2;
            VerticalBox verticalBox4 = verticalBox2;
            Integer num2 = num;
            HorizontalBox horizontalBox4 = horizontalBox2;
            int i20 = i13;
            TeXEnvironment teXEnvironment2 = teXEnvironment;
            if (boxArr[i20][0].type != 13) {
                horizontalBox4.setHeight(fArr2[i20]);
                horizontalBox4.setDepth(fArr[i20]);
                verticalBox = verticalBox4;
                verticalBox.add(horizontalBox4);
                boxCreateBox2 = box;
                if (i20 < i19 - 1) {
                    verticalBox.add(boxCreateBox2);
                }
            } else {
                verticalBox = verticalBox4;
                boxCreateBox2 = box;
                verticalBox.add(horizontalBox4);
            }
            int i21 = i20 + 1;
            verticalBox2 = verticalBox;
            i13 = i21;
            teXEnvironment = teXEnvironment2;
            i4 = i19;
            width2 = f4;
            num = num2;
            fArr3 = fArr4;
        }
        TeXEnvironment teXEnvironment3 = teXEnvironment;
        VerticalBox verticalBox5 = verticalBox2;
        verticalBox5.add(vsep_ext_bot.createBox(teXEnvironment3));
        float height = verticalBox5.getHeight() + verticalBox5.getDepth();
        float axisHeight = teXEnvironment3.getTeXFont().getAxisHeight(teXEnvironment3.getStyle());
        float f5 = height / 2.0f;
        verticalBox5.setHeight(f5 + axisHeight);
        verticalBox5.setDepth(f5 - axisHeight);
        return verticalBox5;
    }

    private Box generateMulticolumn(TeXEnvironment env, Box[] Hsep, float[] rowWidth, int i, int j) {
        MulticolumnAtom multicolumnAtom = (MulticolumnAtom) this.matrix.array.get(i).get(j);
        int skipped = multicolumnAtom.getSkipped();
        int i2 = j;
        float width = 0.0f;
        while (i2 < (j + skipped) - 1) {
            float f = rowWidth[i2];
            i2++;
            width += f + Hsep[i2].getWidth();
            if (this.vlines.get(Integer.valueOf(i2)) != null) {
                width += this.vlines.get(Integer.valueOf(i2)).getWidth(env);
            }
        }
        float f2 = width + rowWidth[i2];
        multicolumnAtom.setWidth(multicolumnAtom.createBox(env).getWidth() <= f2 ? f2 : 0.0f);
        return multicolumnAtom.createBox(env);
    }
}
