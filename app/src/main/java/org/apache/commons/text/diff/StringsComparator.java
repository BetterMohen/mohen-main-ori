package org.apache.commons.text.diff;

/* JADX INFO: loaded from: classes2.dex */
public class StringsComparator {
    private final String left;
    private final String right;
    private final int[] vDown;
    private final int[] vUp;

    public StringsComparator(String str, String str2) {
        this.left = str;
        this.right = str2;
        int length = str.length() + str2.length() + 2;
        this.vDown = new int[length];
        this.vUp = new int[length];
    }

    public EditScript<Character> getScript() {
        EditScript<Character> editScript = new EditScript<>();
        buildScript(0, this.left.length(), 0, this.right.length(), editScript);
        return editScript;
    }

    private void buildScript(int i, int i2, int i3, int i4, EditScript<Character> editScript) {
        Snake middleSnake = getMiddleSnake(i, i2, i3, i4);
        if (middleSnake != null && ((middleSnake.getStart() != i2 || middleSnake.getDiag() != i2 - i4) && (middleSnake.getEnd() != i || middleSnake.getDiag() != i - i3))) {
            buildScript(i, middleSnake.getStart(), i3, middleSnake.getStart() - middleSnake.getDiag(), editScript);
            for (int start = middleSnake.getStart(); start < middleSnake.getEnd(); start++) {
                editScript.append(new KeepCommand<>(Character.valueOf(this.left.charAt(start))));
            }
            buildScript(middleSnake.getEnd(), i2, middleSnake.getEnd() - middleSnake.getDiag(), i4, editScript);
            return;
        }
        int i5 = i;
        int i6 = i3;
        while (true) {
            if (i5 >= i2 && i6 >= i4) {
                return;
            }
            if (i5 < i2 && i6 < i4 && this.left.charAt(i5) == this.right.charAt(i6)) {
                editScript.append(new KeepCommand<>(Character.valueOf(this.left.charAt(i5))));
                i5++;
            } else if (i2 - i > i4 - i3) {
                editScript.append(new DeleteCommand<>(Character.valueOf(this.left.charAt(i5))));
                i5++;
            } else {
                editScript.append(new InsertCommand<>(Character.valueOf(this.right.charAt(i6))));
            }
            i6++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ba  */
    private Snake getMiddleSnake(int i, int i2, int i3, int i4) {
        int i5 = i2 - i;
        int i6 = i4 - i3;
        if (i5 == 0 || i6 == 0) {
            return null;
        }
        int i7 = i5 - i6;
        int i8 = i6 + i5;
        if (i8 % 2 != 0) {
            i8++;
        }
        int i9 = i8 / 2;
        int i10 = i9 + 1;
        this.vDown[i10] = i;
        this.vUp[i10] = i2 + 1;
        for (int i11 = 0; i11 <= i9; i11++) {
            int i12 = -i11;
            for (int i13 = i12; i13 <= i11; i13 += 2) {
                int i14 = i13 + i9;
                if (i13 == i12) {
                    int[] iArr = this.vDown;
                    iArr[i14] = iArr[i14 + 1];
                } else {
                    if (i13 != i11) {
                        int[] iArr2 = this.vDown;
                        if (iArr2[i14 - 1] < iArr2[i14 + 1]) {
                            int[] iArr3 = this.vDown;
                            iArr3[i14] = iArr3[i14 + 1];
                        }
                    }
                    int[] iArr4 = this.vDown;
                    iArr4[i14] = iArr4[i14 - 1] + 1;
                }
                int i15 = this.vDown[i14];
                for (int i16 = ((i15 - i) + i3) - i13; i15 < i2 && i16 < i4 && this.left.charAt(i15) == this.right.charAt(i16); i16++) {
                    i15++;
                    this.vDown[i14] = i15;
                }
                if (i7 % 2 != 0 && i7 - i11 <= i13 && i13 <= i7 + i11) {
                    int[] iArr5 = this.vUp;
                    int i17 = i14 - i7;
                    if (iArr5[i17] <= this.vDown[i14]) {
                        return buildSnake(iArr5[i17], (i13 + i) - i3, i2, i4);
                    }
                }
            }
            int i18 = i7 - i11;
            int i19 = i18;
            while (true) {
                int i20 = i7 + i11;
                if (i19 <= i20) {
                    int i21 = (i19 + i9) - i7;
                    if (i19 == i18) {
                        int[] iArr6 = this.vUp;
                        iArr6[i21] = iArr6[i21 + 1] - 1;
                    } else {
                        if (i19 != i20) {
                            int[] iArr7 = this.vUp;
                            if (iArr7[i21 + 1] <= iArr7[i21 - 1]) {
                                int[] iArr8 = this.vUp;
                                iArr8[i21] = iArr8[i21 + 1] - 1;
                            }
                        }
                        int[] iArr9 = this.vUp;
                        iArr9[i21] = iArr9[i21 - 1];
                    }
                    int i22 = this.vUp[i21] - 1;
                    int i23 = ((i22 - i) + i3) - i19;
                    while (i22 >= i && i23 >= i3 && this.left.charAt(i22) == this.right.charAt(i23)) {
                        this.vUp[i21] = i22;
                        i23--;
                        i22--;
                    }
                    if (i7 % 2 == 0 && i12 <= i19 && i19 <= i11) {
                        int[] iArr10 = this.vUp;
                        if (iArr10[i21] <= this.vDown[i21 + i7]) {
                            return buildSnake(iArr10[i21], (i19 + i) - i3, i2, i4);
                        }
                    }
                    i19 += 2;
                }
            }
        }
        throw new RuntimeException("Internal Error");
    }

    private Snake buildSnake(int i, int i2, int i3, int i4) {
        int i5 = i;
        while (true) {
            int i6 = i5 - i2;
            if (i6 >= i4 || i5 >= i3 || this.left.charAt(i5) != this.right.charAt(i6)) {
                break;
            }
            i5++;
        }
        return new Snake(i, i5, i2);
    }

    private static class Snake {
        private final int diag;
        private final int end;
        private final int start;

        Snake(int i, int i2, int i3) {
            this.start = i;
            this.end = i2;
            this.diag = i3;
        }

        public int getStart() {
            return this.start;
        }

        public int getEnd() {
            return this.end;
        }

        public int getDiag() {
            return this.diag;
        }
    }
}
