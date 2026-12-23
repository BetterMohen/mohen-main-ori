package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.util.ASMUtils;
import com.alibaba.fastjson.util.IOUtils;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class JSONScanner extends JSONLexerBase {
    private final int len;
    private final String text;

    static boolean checkDate(char c, char c2, char c3, char c4, char c5, char c6, int i, int i2) {
        if (c >= '0' && c <= '9' && c2 >= '0' && c2 <= '9' && c3 >= '0' && c3 <= '9' && c4 >= '0' && c4 <= '9') {
            if (c5 == '0') {
                if (c6 < '1' || c6 > '9') {
                    return false;
                }
            } else if (c5 != '1' || (c6 != '0' && c6 != '1' && c6 != '2')) {
                return false;
            }
            if (i == 48) {
                return i2 >= 49 && i2 <= 57;
            }
            if (i != 49 && i != 50) {
                return i == 51 && (i2 == 48 || i2 == 49);
            }
            if (i2 >= 48 && i2 <= 57) {
                return true;
            }
        }
        return false;
    }

    private boolean checkTime(char c, char c2, char c3, char c4, char c5, char c6) {
        if (c == '0') {
            if (c2 < '0' || c2 > '9') {
                return false;
            }
        } else {
            if (c != '1') {
                if (c == '2' && c2 >= '0' && c2 <= '4') {
                }
                return false;
            }
            if (c2 < '0' || c2 > '9') {
                return false;
            }
        }
        if (c3 < '0' || c3 > '5') {
            if (c3 != '6' || c4 != '0') {
                return false;
            }
        } else if (c4 < '0' || c4 > '9') {
            return false;
        }
        if (c5 < '0' || c5 > '5') {
            return c5 == '6' && c6 == '0';
        }
        return c6 >= '0' && c6 <= '9';
    }

    public JSONScanner(String str) {
        this(str, JSON.DEFAULT_PARSER_FEATURE);
    }

    public JSONScanner(String str, int i) {
        super(i);
        this.text = str;
        this.len = str.length();
        this.f48bp = -1;
        next();
        if (this.f49ch == 65279) {
            next();
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final char charAt(int i) {
        return i >= this.len ? JSONLexer.EOI : this.text.charAt(i);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final char next() {
        int i = this.f48bp + 1;
        this.f48bp = i;
        char cCharAt = i >= this.len ? JSONLexer.EOI : this.text.charAt(i);
        this.f49ch = cCharAt;
        return cCharAt;
    }

    public JSONScanner(char[] cArr, int i) {
        this(cArr, i, JSON.DEFAULT_PARSER_FEATURE);
    }

    public JSONScanner(char[] cArr, int i, int i2) {
        this(new String(cArr, 0, i), i2);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    protected final void copyTo(int i, int i2, char[] cArr) {
        this.text.getChars(i, i2 + i, cArr, 0);
    }

    static boolean charArrayCompare(String str, int i, char[] cArr) {
        int length = cArr.length;
        if (length + i > str.length()) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (cArr[i2] != str.charAt(i + i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final boolean charArrayCompare(char[] cArr) {
        return charArrayCompare(this.text, this.f48bp, cArr);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final int indexOf(char c, int i) {
        return this.text.indexOf(c, i);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final String addSymbol(int i, int i2, int i3, SymbolTable symbolTable) {
        return symbolTable.addSymbol(this.text, i, i2, i3);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public byte[] bytesValue() {
        if (this.token == 26) {
            int i = this.f50np + 1;
            int i2 = this.f51sp;
            if (i2 % 2 != 0) {
                throw new JSONException("illegal state. " + i2);
            }
            int i3 = i2 / 2;
            byte[] bArr = new byte[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = (i4 * 2) + i;
                char cCharAt = this.text.charAt(i5);
                char cCharAt2 = this.text.charAt(i5 + 1);
                char c = '0';
                int i6 = cCharAt - (cCharAt <= '9' ? '0' : '7');
                if (cCharAt2 > '9') {
                    c = '7';
                }
                bArr[i4] = (byte) ((i6 << 4) | (cCharAt2 - c));
            }
            return bArr;
        }
        return IOUtils.decodeBase64(this.text, this.f50np + 1, this.f51sp);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final String stringVal() {
        if (!this.hasSpecial) {
            return subString(this.f50np + 1, this.f51sp);
        }
        return new String(this.sbuf, 0, this.f51sp);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final String subString(int i, int i2) {
        if (ASMUtils.IS_ANDROID) {
            if (i2 < this.sbuf.length) {
                this.text.getChars(i, i + i2, this.sbuf, 0);
                return new String(this.sbuf, 0, i2);
            }
            char[] cArr = new char[i2];
            this.text.getChars(i, i2 + i, cArr, 0);
            return new String(cArr);
        }
        return this.text.substring(i, i2 + i);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final char[] sub_chars(int i, int i2) {
        if (ASMUtils.IS_ANDROID && i2 < this.sbuf.length) {
            this.text.getChars(i, i2 + i, this.sbuf, 0);
            return this.sbuf;
        }
        char[] cArr = new char[i2];
        this.text.getChars(i, i2 + i, cArr, 0);
        return cArr;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final String numberString() {
        char cCharAt = charAt((this.f50np + this.f51sp) - 1);
        int i = this.f51sp;
        if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B' || cCharAt == 'F' || cCharAt == 'D') {
            i--;
        }
        return subString(this.f50np, i);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final BigDecimal decimalValue() {
        char cCharAt = charAt((this.f50np + this.f51sp) - 1);
        int i = this.f51sp;
        if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B' || cCharAt == 'F' || cCharAt == 'D') {
            i--;
        }
        int i2 = this.f50np;
        if (i < this.sbuf.length) {
            this.text.getChars(i2, i2 + i, this.sbuf, 0);
            return new BigDecimal(this.sbuf, 0, i);
        }
        char[] cArr = new char[i];
        this.text.getChars(i2, i + i2, cArr, 0);
        return new BigDecimal(cArr);
    }

    public boolean scanISO8601DateIfMatch() {
        return scanISO8601DateIfMatch(true);
    }

    public boolean scanISO8601DateIfMatch(boolean z) {
        return scanISO8601DateIfMatch(z, this.len - this.f48bp);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:122:0x01f9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:124:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:126:0x020e  */
    /* JADX WARN: Code duplicated, block: B:161:0x02bb A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Code duplicated, block: B:163:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:171:0x031e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:173:0x0320  */
    /* JADX WARN: Code duplicated, block: B:175:0x033d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0341 A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Code duplicated, block: B:179:0x0343  */
    /* JADX WARN: Code duplicated, block: B:184:0x0355  */
    /* JADX WARN: Code duplicated, block: B:186:0x0358  */
    /* JADX WARN: Code duplicated, block: B:190:0x036c  */
    /* JADX WARN: Code duplicated, block: B:192:0x036f  */
    /* JADX WARN: Code duplicated, block: B:196:0x0386  */
    /* JADX WARN: Code duplicated, block: B:199:0x038b  */
    /* JADX WARN: Code duplicated, block: B:202:0x03a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:213:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:215:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:248:0x0469  */
    /* JADX WARN: Code duplicated, block: B:255:0x0480 A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:257:0x0482  */
    /* JADX WARN: Code duplicated, block: B:343:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:54:0x0104 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0106  */
    /* JADX WARN: Code duplicated, block: B:66:0x0133 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:72:0x0157  */
    /* JADX WARN: Code duplicated, block: B:74:0x015b  */
    /* JADX WARN: Code duplicated, block: B:76:0x015f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:81:0x0176  */
    /* JADX WARN: Code duplicated, block: B:88:0x0182  */
    private boolean scanISO8601DateIfMatch(boolean z, int i) {
        char c;
        int i2;
        boolean z2;
        char cCharAt;
        char c2;
        char c3;
        char c4;
        int i3;
        int i4;
        int i5;
        int i6;
        char c5;
        char c6;
        char cCharAt2;
        char c7;
        char c8;
        int i7;
        char cCharAt3;
        int i8;
        char c9;
        char c10;
        char cCharAt4;
        char cCharAt5;
        char cCharAt6;
        char cCharAt7;
        char cCharAt8;
        char cCharAt9;
        char cCharAt10;
        char c11;
        int i9;
        int i10;
        char cCharAt11;
        char cCharAt12;
        char cCharAt13;
        char c12;
        char cCharAt14;
        char cCharAt15;
        int i11;
        char cCharAt16;
        int i12;
        int i13;
        char cCharAt17;
        char cCharAt18;
        if (i < 8) {
            return false;
        }
        char cCharAt19 = charAt(this.f48bp);
        char cCharAt20 = charAt(this.f48bp + 1);
        char cCharAt21 = charAt(this.f48bp + 2);
        int i14 = 3;
        char cCharAt22 = charAt(this.f48bp + 3);
        char cCharAt23 = charAt(this.f48bp + 4);
        char cCharAt24 = charAt(this.f48bp + 5);
        char cCharAt25 = charAt(this.f48bp + 6);
        char cCharAt26 = charAt(this.f48bp + 7);
        if (!z && i > 13) {
            char cCharAt27 = charAt((this.f48bp + i) - 1);
            char cCharAt28 = charAt((this.f48bp + i) - 2);
            if (cCharAt19 == '/' && cCharAt20 == 'D' && cCharAt21 == 'a' && cCharAt22 == 't' && cCharAt23 == 'e' && cCharAt24 == '(' && cCharAt27 == '/' && cCharAt28 == ')') {
                int i15 = -1;
                for (int i16 = 6; i16 < i; i16++) {
                    char cCharAt29 = charAt(this.f48bp + i16);
                    if (cCharAt29 != '+') {
                        if (cCharAt29 < '0' || cCharAt29 > '9') {
                            break;
                        }
                    } else {
                        i15 = i16;
                    }
                }
                if (i15 == -1) {
                    return false;
                }
                int i17 = this.f48bp + 6;
                long j = Long.parseLong(subString(i17, (this.f48bp + i15) - i17));
                this.calendar = Calendar.getInstance(this.timeZone, this.locale);
                this.calendar.setTimeInMillis(j);
                this.token = 5;
                return true;
            }
        }
        if (i == 8 || i == 14) {
            c = '9';
            i2 = 14;
            z2 = false;
        } else {
            if (i == 16) {
                char cCharAt30 = charAt(this.f48bp + 10);
                if (cCharAt30 == 'T') {
                    c = '9';
                    i2 = 14;
                    z2 = false;
                } else if (cCharAt30 != ' ') {
                    if (i == 17) {
                    }
                    if (i < 9) {
                        return false;
                    }
                    cCharAt3 = charAt(this.f48bp + 8);
                    cCharAt3 = charAt(this.f48bp + 9);
                    if (cCharAt23 == '-') {
                        if (cCharAt23 == '-') {
                            if (cCharAt21 != '.') {
                                if (cCharAt23 == 24180) {
                                }
                                if (cCharAt26 != 26376) {
                                }
                                if (cCharAt3 != 26085) {
                                }
                                cCharAt3 = cCharAt3;
                                cCharAt22 = cCharAt22;
                                cCharAt19 = cCharAt19;
                                i8 = 10;
                                c9 = '0';
                                c10 = cCharAt25;
                                cCharAt21 = cCharAt21;
                            } else {
                                if (cCharAt23 == 24180) {
                                }
                                if (cCharAt26 != 26376) {
                                }
                                if (cCharAt3 != 26085) {
                                }
                                cCharAt3 = cCharAt3;
                                cCharAt22 = cCharAt22;
                                cCharAt19 = cCharAt19;
                                i8 = 10;
                                c9 = '0';
                                c10 = cCharAt25;
                                cCharAt21 = cCharAt21;
                            }
                        } else if (cCharAt21 != '.') {
                            if (cCharAt23 == 24180) {
                            }
                            if (cCharAt26 != 26376) {
                            }
                            if (cCharAt3 != 26085) {
                            }
                            cCharAt3 = cCharAt3;
                            cCharAt22 = cCharAt22;
                            cCharAt19 = cCharAt19;
                            i8 = 10;
                            c9 = '0';
                            c10 = cCharAt25;
                            cCharAt21 = cCharAt21;
                        } else {
                            if (cCharAt23 == 24180) {
                            }
                            if (cCharAt26 != 26376) {
                            }
                            if (cCharAt3 != 26085) {
                            }
                            cCharAt3 = cCharAt3;
                            cCharAt22 = cCharAt22;
                            cCharAt19 = cCharAt19;
                            i8 = 10;
                            c9 = '0';
                            c10 = cCharAt25;
                            cCharAt21 = cCharAt21;
                        }
                    } else if (cCharAt23 == '-') {
                        if (cCharAt21 != '.') {
                            if (cCharAt23 == 24180) {
                            }
                            if (cCharAt26 != 26376) {
                            }
                            if (cCharAt3 != 26085) {
                            }
                            cCharAt3 = cCharAt3;
                            cCharAt22 = cCharAt22;
                            cCharAt19 = cCharAt19;
                            i8 = 10;
                            c9 = '0';
                            c10 = cCharAt25;
                            cCharAt21 = cCharAt21;
                        } else {
                            if (cCharAt23 == 24180) {
                            }
                            if (cCharAt26 != 26376) {
                            }
                            if (cCharAt3 != 26085) {
                            }
                            cCharAt3 = cCharAt3;
                            cCharAt22 = cCharAt22;
                            cCharAt19 = cCharAt19;
                            i8 = 10;
                            c9 = '0';
                            c10 = cCharAt25;
                            cCharAt21 = cCharAt21;
                        }
                    } else if (cCharAt21 != '.') {
                        if (cCharAt23 == 24180) {
                        }
                        if (cCharAt26 != 26376) {
                        }
                        if (cCharAt3 != 26085) {
                        }
                        cCharAt3 = cCharAt3;
                        cCharAt22 = cCharAt22;
                        cCharAt19 = cCharAt19;
                        i8 = 10;
                        c9 = '0';
                        c10 = cCharAt25;
                        cCharAt21 = cCharAt21;
                    } else {
                        if (cCharAt23 == 24180) {
                        }
                        if (cCharAt26 != 26376) {
                        }
                        if (cCharAt3 != 26085) {
                        }
                        cCharAt3 = cCharAt3;
                        cCharAt22 = cCharAt22;
                        cCharAt19 = cCharAt19;
                        i8 = 10;
                        c9 = '0';
                        c10 = cCharAt25;
                        cCharAt21 = cCharAt21;
                    }
                    if (!checkDate(cCharAt19, cCharAt20, cCharAt21, cCharAt22, cCharAt24, c10, c9, cCharAt3)) {
                        return false;
                    }
                    setCalendar(cCharAt19, cCharAt20, cCharAt21, cCharAt22, cCharAt24, c10, c9, cCharAt3);
                    cCharAt4 = charAt(this.f48bp + i8);
                    if (cCharAt4 == 'T') {
                    }
                    if (i >= i8 + 9) {
                        return false;
                    }
                    cCharAt5 = charAt(this.f48bp + i8 + 1);
                    cCharAt6 = charAt(this.f48bp + i8 + 2);
                    cCharAt7 = charAt(this.f48bp + i8 + 4);
                    cCharAt8 = charAt(this.f48bp + i8 + 5);
                    cCharAt9 = charAt(this.f48bp + i8 + 7);
                    cCharAt10 = charAt(this.f48bp + i8 + 8);
                    if (!checkTime(cCharAt5, cCharAt6, cCharAt7, cCharAt8, cCharAt9, cCharAt10)) {
                        return false;
                    }
                    setTime(cCharAt5, cCharAt6, cCharAt7, cCharAt8, cCharAt9, cCharAt10);
                    if (charAt(this.f48bp + i8 + 9) == '.') {
                        i11 = i8 + 11;
                        if (i >= i11) {
                            return false;
                        }
                        c11 = '9';
                        if (cCharAt16 > '9') {
                            return false;
                        }
                        i12 = cCharAt16 - '0';
                        if (i > i11) {
                            i13 = 1;
                        } else {
                            i13 = 1;
                        }
                        if (i13 == 2) {
                            i9 = i13;
                            i10 = i12;
                        } else {
                            i9 = i13;
                            i10 = i12;
                        }
                    } else {
                        c11 = '9';
                        i9 = -1;
                        i10 = 0;
                    }
                    this.calendar.set(14, i10);
                    cCharAt11 = charAt(this.f48bp + i8 + 10 + i9);
                    if (cCharAt11 != '+') {
                        cCharAt12 = charAt(this.f48bp + i8 + 10 + i9 + 1);
                        if (cCharAt12 >= '0') {
                            return false;
                        }
                        return false;
                    }
                    cCharAt12 = charAt(this.f48bp + i8 + 10 + i9 + 1);
                    if (cCharAt12 >= '0') {
                        return false;
                    }
                    return false;
                    int i18 = i8 + 10 + i9 + i14;
                    cCharAt15 = charAt(this.f48bp + i18);
                    if (cCharAt15 == 26) {
                    }
                    int i19 = this.f48bp + i18;
                    this.f48bp = i19;
                    this.f49ch = charAt(i19);
                    this.token = 5;
                    return true;
                }
            } else if (i == 17 || charAt(this.f48bp + 6) == '-') {
                if (i < 9) {
                    return false;
                }
                cCharAt3 = charAt(this.f48bp + 8);
                cCharAt3 = charAt(this.f48bp + 9);
                if ((cCharAt23 == '-' || cCharAt26 != '-') && !(cCharAt23 == '/' && cCharAt26 == '/')) {
                    if (cCharAt23 == '-' || cCharAt25 != '-') {
                        if ((cCharAt21 != '.' && cCharAt24 == '.') || (cCharAt21 == '-' && cCharAt24 == '-')) {
                            cCharAt20 = cCharAt26;
                            cCharAt22 = cCharAt3;
                            cCharAt24 = cCharAt22;
                            c9 = cCharAt19;
                            cCharAt3 = cCharAt20;
                            i8 = 10;
                            c10 = cCharAt23;
                            cCharAt19 = cCharAt25;
                            cCharAt21 = cCharAt3;
                        } else {
                            if (cCharAt23 == 24180 && cCharAt23 != 45380) {
                                return false;
                            }
                            if (cCharAt26 != 26376 || cCharAt26 == 50900) {
                                if (cCharAt3 != 26085 || cCharAt3 == 51068) {
                                    cCharAt3 = cCharAt3;
                                    cCharAt22 = cCharAt22;
                                    cCharAt19 = cCharAt19;
                                    i8 = 10;
                                    c9 = '0';
                                } else {
                                    if (charAt(this.f48bp + 10) != 26085 && charAt(this.f48bp + 10) != 51068) {
                                        return false;
                                    }
                                    i8 = 11;
                                }
                                c10 = cCharAt25;
                                cCharAt21 = cCharAt21;
                            } else {
                                if (cCharAt25 != 26376 && cCharAt25 != 50900) {
                                    return false;
                                }
                                if (cCharAt3 == 26085 || cCharAt3 == 51068) {
                                    cCharAt21 = cCharAt21;
                                    c10 = cCharAt24;
                                    cCharAt3 = cCharAt26;
                                    cCharAt22 = cCharAt22;
                                    cCharAt19 = cCharAt19;
                                    cCharAt20 = cCharAt20;
                                    i8 = 10;
                                    cCharAt24 = '0';
                                    c9 = '0';
                                } else {
                                    if (cCharAt3 != 26085 && cCharAt3 != 51068) {
                                        return false;
                                    }
                                    i8 = 10;
                                    cCharAt24 = '0';
                                    c10 = cCharAt24;
                                    cCharAt20 = cCharAt20;
                                    c9 = cCharAt26;
                                    cCharAt22 = cCharAt22;
                                }
                            }
                        }
                    } else if (cCharAt3 == ' ') {
                        cCharAt21 = cCharAt21;
                        c10 = cCharAt24;
                        cCharAt3 = cCharAt26;
                        cCharAt22 = cCharAt22;
                        cCharAt19 = cCharAt19;
                        cCharAt20 = cCharAt20;
                        cCharAt24 = '0';
                        c9 = '0';
                        i8 = 8;
                    } else {
                        cCharAt24 = '0';
                        i8 = 9;
                        c10 = cCharAt24;
                        cCharAt20 = cCharAt20;
                        c9 = cCharAt26;
                        cCharAt22 = cCharAt22;
                    }
                    if (!checkDate(cCharAt19, cCharAt20, cCharAt21, cCharAt22, cCharAt24, c10, c9, cCharAt3)) {
                        return false;
                    }
                    setCalendar(cCharAt19, cCharAt20, cCharAt21, cCharAt22, cCharAt24, c10, c9, cCharAt3);
                    cCharAt4 = charAt(this.f48bp + i8);
                    if (cCharAt4 == 'T' && (cCharAt4 != ' ' || z)) {
                        if (cCharAt4 == '\"' || cCharAt4 == 26 || cCharAt4 == 26085 || cCharAt4 == 51068) {
                            this.calendar.set(11, 0);
                            this.calendar.set(12, 0);
                            this.calendar.set(13, 0);
                            this.calendar.set(14, 0);
                            int i20 = this.f48bp + i8;
                            this.f48bp = i20;
                            this.f49ch = charAt(i20);
                            this.token = 5;
                            return true;
                        }
                        if ((cCharAt4 != '+' && cCharAt4 != '-') || this.len != i8 + 6 || charAt(this.f48bp + i8 + 3) != ':' || charAt(this.f48bp + i8 + 4) != '0' || charAt(this.f48bp + i8 + 5) != '0') {
                            return false;
                        }
                        setTime('0', '0', '0', '0', '0', '0');
                        this.calendar.set(14, 0);
                        setTimeZone(cCharAt4, charAt(this.f48bp + i8 + 1), charAt(this.f48bp + i8 + 2));
                        return true;
                    }
                    if (i >= i8 + 9 || charAt(this.f48bp + i8 + 3) != ':' || charAt(this.f48bp + i8 + 6) != ':') {
                        return false;
                    }
                    cCharAt5 = charAt(this.f48bp + i8 + 1);
                    cCharAt6 = charAt(this.f48bp + i8 + 2);
                    cCharAt7 = charAt(this.f48bp + i8 + 4);
                    cCharAt8 = charAt(this.f48bp + i8 + 5);
                    cCharAt9 = charAt(this.f48bp + i8 + 7);
                    cCharAt10 = charAt(this.f48bp + i8 + 8);
                    if (!checkTime(cCharAt5, cCharAt6, cCharAt7, cCharAt8, cCharAt9, cCharAt10)) {
                        return false;
                    }
                    setTime(cCharAt5, cCharAt6, cCharAt7, cCharAt8, cCharAt9, cCharAt10);
                    if (charAt(this.f48bp + i8 + 9) == '.') {
                        i11 = i8 + 11;
                        if (i >= i11 || (cCharAt16 = charAt(this.f48bp + i8 + 10)) < '0') {
                            return false;
                        }
                        c11 = '9';
                        if (cCharAt16 > '9') {
                            return false;
                        }
                        i12 = cCharAt16 - '0';
                        if (i > i11 || (cCharAt18 = charAt(this.f48bp + i8 + 11)) < '0' || cCharAt18 > '9') {
                            i13 = 1;
                        } else {
                            i12 = (i12 * 10) + (cCharAt18 - '0');
                            i13 = 2;
                        }
                        if (i13 == 2 || (cCharAt17 = charAt(this.f48bp + i8 + 12)) < '0' || cCharAt17 > '9') {
                            i9 = i13;
                            i10 = i12;
                        } else {
                            i10 = (i12 * 10) + (cCharAt17 - '0');
                            i9 = 3;
                        }
                    } else {
                        c11 = '9';
                        i9 = -1;
                        i10 = 0;
                    }
                    this.calendar.set(14, i10);
                    cCharAt11 = charAt(this.f48bp + i8 + 10 + i9);
                    if (cCharAt11 != '+' || cCharAt11 == '-') {
                        cCharAt12 = charAt(this.f48bp + i8 + 10 + i9 + 1);
                        if (cCharAt12 >= '0' || cCharAt12 > '1' || (cCharAt13 = charAt(this.f48bp + i8 + 10 + i9 + 2)) < '0' || cCharAt13 > c11) {
                            return false;
                        }
                        char cCharAt31 = charAt(this.f48bp + i8 + 10 + i9 + 3);
                        if (cCharAt31 == ':') {
                            char cCharAt32 = charAt(this.f48bp + i8 + 10 + i9 + 4);
                            if ((cCharAt32 != '0' && cCharAt32 != '3') || (cCharAt14 = charAt(this.f48bp + i8 + 10 + i9 + 5)) != '0') {
                                return false;
                            }
                            c12 = cCharAt32;
                            i14 = 6;
                        } else {
                            if (cCharAt31 == '0') {
                                char cCharAt33 = charAt(this.f48bp + i8 + 10 + i9 + 4);
                                if (cCharAt33 != '0' && cCharAt33 != '3') {
                                    return false;
                                }
                                c12 = cCharAt33;
                                i14 = 5;
                            } else {
                                c12 = '0';
                            }
                            cCharAt14 = '0';
                        }
                        setTimeZone(cCharAt11, cCharAt12, cCharAt13, c12, cCharAt14);
                    } else if (cCharAt11 == 'Z') {
                        if (this.calendar.getTimeZone().getRawOffset() != 0) {
                            String[] availableIDs = TimeZone.getAvailableIDs(0);
                            if (availableIDs.length > 0) {
                                this.calendar.setTimeZone(TimeZone.getTimeZone(availableIDs[0]));
                            }
                        }
                        i14 = 1;
                    } else {
                        i14 = 0;
                    }
                    int i110 = i8 + 10 + i9 + i14;
                    cCharAt15 = charAt(this.f48bp + i110);
                    if (cCharAt15 == 26 && cCharAt15 != '\"') {
                        return false;
                    }
                    int i111 = this.f48bp + i110;
                    this.f48bp = i111;
                    this.f49ch = charAt(i111);
                    this.token = 5;
                    return true;
                }
                i8 = 10;
                c9 = cCharAt3;
                c10 = cCharAt25;
                cCharAt21 = cCharAt21;
                if (!checkDate(cCharAt19, cCharAt20, cCharAt21, cCharAt22, cCharAt24, c10, c9, cCharAt3)) {
                    return false;
                }
                setCalendar(cCharAt19, cCharAt20, cCharAt21, cCharAt22, cCharAt24, c10, c9, cCharAt3);
                cCharAt4 = charAt(this.f48bp + i8);
                if (cCharAt4 == 'T') {
                }
                if (i >= i8 + 9) {
                    return false;
                }
                cCharAt5 = charAt(this.f48bp + i8 + 1);
                cCharAt6 = charAt(this.f48bp + i8 + 2);
                cCharAt7 = charAt(this.f48bp + i8 + 4);
                cCharAt8 = charAt(this.f48bp + i8 + 5);
                cCharAt9 = charAt(this.f48bp + i8 + 7);
                cCharAt10 = charAt(this.f48bp + i8 + 8);
                if (!checkTime(cCharAt5, cCharAt6, cCharAt7, cCharAt8, cCharAt9, cCharAt10)) {
                    return false;
                }
                setTime(cCharAt5, cCharAt6, cCharAt7, cCharAt8, cCharAt9, cCharAt10);
                if (charAt(this.f48bp + i8 + 9) == '.') {
                    i11 = i8 + 11;
                    if (i >= i11) {
                        return false;
                    }
                    c11 = '9';
                    if (cCharAt16 > '9') {
                        return false;
                    }
                    i12 = cCharAt16 - '0';
                    if (i > i11) {
                        i13 = 1;
                    } else {
                        i13 = 1;
                    }
                    if (i13 == 2) {
                        i9 = i13;
                        i10 = i12;
                    } else {
                        i9 = i13;
                        i10 = i12;
                    }
                } else {
                    c11 = '9';
                    i9 = -1;
                    i10 = 0;
                }
                this.calendar.set(14, i10);
                cCharAt11 = charAt(this.f48bp + i8 + 10 + i9);
                if (cCharAt11 != '+') {
                    cCharAt12 = charAt(this.f48bp + i8 + 10 + i9 + 1);
                    if (cCharAt12 >= '0') {
                        return false;
                    }
                    return false;
                }
                cCharAt12 = charAt(this.f48bp + i8 + 10 + i9 + 1);
                if (cCharAt12 >= '0') {
                    return false;
                }
                return false;
                int i112 = i8 + 10 + i9 + i14;
                cCharAt15 = charAt(this.f48bp + i112);
                if (cCharAt15 == 26) {
                }
                int i113 = this.f48bp + i112;
                this.f48bp = i113;
                this.f49ch = charAt(i113);
                this.token = 5;
                return true;
            }
            z2 = false;
            c = '9';
            i2 = 14;
        }
        if (z) {
            return z2;
        }
        char cCharAt34 = charAt(this.f48bp + 8);
        boolean z3 = cCharAt23 == '-' && cCharAt26 == '-';
        boolean z4 = z3 && i == 16;
        boolean z5 = z3 && i == 17;
        if (z5 || z4) {
            cCharAt = charAt(this.f48bp + 9);
            c2 = cCharAt24;
            c3 = cCharAt25;
            c4 = cCharAt34;
        } else if (cCharAt23 == '-' && cCharAt25 == '-') {
            c3 = cCharAt24;
            cCharAt = cCharAt26;
            c2 = '0';
            c4 = '0';
        } else {
            c2 = cCharAt23;
            c3 = cCharAt24;
            c4 = cCharAt25;
            cCharAt = cCharAt26;
        }
        int i21 = i2;
        if (!checkDate(cCharAt19, cCharAt20, cCharAt21, cCharAt22, c2, c3, c4, cCharAt)) {
            return false;
        }
        setCalendar(cCharAt19, cCharAt20, cCharAt21, cCharAt22, c2, c3, c4, cCharAt);
        if (i != 8) {
            char cCharAt35 = charAt(this.f48bp + 9);
            char cCharAt36 = charAt(this.f48bp + 10);
            char cCharAt37 = charAt(this.f48bp + 11);
            char cCharAt38 = charAt(this.f48bp + 12);
            char cCharAt39 = charAt(this.f48bp + 13);
            if ((z5 && cCharAt36 == 'T' && cCharAt39 == ':' && charAt(this.f48bp + 16) == 'Z') || (z4 && ((cCharAt36 == ' ' || cCharAt36 == 'T') && cCharAt39 == ':'))) {
                char cCharAt40 = charAt(this.f48bp + i21);
                cCharAt2 = charAt(this.f48bp + 15);
                c6 = cCharAt40;
                cCharAt34 = cCharAt37;
                c5 = cCharAt38;
                c7 = '0';
                c8 = '0';
            } else {
                c5 = cCharAt35;
                c6 = cCharAt36;
                cCharAt2 = cCharAt37;
                c7 = cCharAt38;
                c8 = cCharAt39;
            }
            if (!checkTime(cCharAt34, c5, c6, cCharAt2, c7, c8)) {
                return false;
            }
            if (i != 17 || z5) {
                i7 = 0;
            } else {
                char cCharAt41 = charAt(this.f48bp + i21);
                char cCharAt42 = charAt(this.f48bp + 15);
                char cCharAt43 = charAt(this.f48bp + 16);
                if (cCharAt41 < '0' || cCharAt41 > c || cCharAt42 < '0' || cCharAt42 > c || cCharAt43 < '0' || cCharAt43 > c) {
                    return false;
                }
                i7 = ((cCharAt41 - '0') * 100) + ((cCharAt42 - '0') * 10) + (cCharAt43 - '0');
            }
            i4 = ((c7 - '0') * 10) + (c8 - '0');
            i6 = ((cCharAt34 - '0') * 10) + (c5 - '0');
            i5 = i7;
            i3 = ((c6 - '0') * 10) + (cCharAt2 - '0');
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        }
        this.calendar.set(11, i6);
        this.calendar.set(12, i3);
        this.calendar.set(13, i4);
        this.calendar.set(i21, i5);
        this.token = 5;
        return true;
    }

    protected void setTime(char c, char c2, char c3, char c4, char c5, char c6) {
        this.calendar.set(11, ((c - '0') * 10) + (c2 - '0'));
        this.calendar.set(12, ((c3 - '0') * 10) + (c4 - '0'));
        this.calendar.set(13, ((c5 - '0') * 10) + (c6 - '0'));
    }

    protected void setTimeZone(char c, char c2, char c3) {
        setTimeZone(c, c2, c3, '0', '0');
    }

    protected void setTimeZone(char c, char c2, char c3, char c4, char c5) {
        int i = ((((c2 - '0') * 10) + (c3 - '0')) * 3600 * 1000) + ((((c4 - '0') * 10) + (c5 - '0')) * 60 * 1000);
        if (c == '-') {
            i = -i;
        }
        if (this.calendar.getTimeZone().getRawOffset() != i) {
            String[] availableIDs = TimeZone.getAvailableIDs(i);
            if (availableIDs.length > 0) {
                this.calendar.setTimeZone(TimeZone.getTimeZone(availableIDs[0]));
            }
        }
    }

    private void setCalendar(char c, char c2, char c3, char c4, char c5, char c6, char c7, char c8) {
        this.calendar = Calendar.getInstance(this.timeZone, this.locale);
        this.calendar.set(1, ((c - '0') * 1000) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0'));
        this.calendar.set(2, (((c5 - '0') * 10) + (c6 - '0')) - 1);
        this.calendar.set(5, ((c7 - '0') * 10) + (c8 - '0'));
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean isEOF() {
        if (this.f48bp != this.len) {
            return this.f49ch == 26 && this.f48bp + 1 == this.len;
        }
        return true;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public int scanFieldInt(char[] cArr) {
        int i;
        char cCharAt;
        this.matchStat = 0;
        int i2 = this.f48bp;
        char c = this.f49ch;
        if (!charArrayCompare(this.text, this.f48bp, cArr)) {
            this.matchStat = -2;
            return 0;
        }
        int length = this.f48bp + cArr.length;
        int i3 = length + 1;
        char cCharAt2 = charAt(length);
        boolean z = cCharAt2 == '\"';
        if (z) {
            cCharAt2 = charAt(i3);
            i3++;
        }
        boolean z2 = cCharAt2 == '-';
        if (z2) {
            cCharAt2 = charAt(i3);
            i3++;
        }
        if (cCharAt2 < '0' || cCharAt2 > '9') {
            this.matchStat = -1;
            return 0;
        }
        int i4 = cCharAt2 - '0';
        while (true) {
            i = i3 + 1;
            cCharAt = charAt(i3);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            i4 = (i4 * 10) + (cCharAt - '0');
            i3 = i;
        }
        if (cCharAt == '.') {
            this.matchStat = -1;
            return 0;
        }
        if (i4 < 0) {
            this.matchStat = -1;
            return 0;
        }
        if (z) {
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return 0;
            }
            int i5 = i + 1;
            char cCharAt3 = charAt(i);
            i = i5;
            cCharAt = cCharAt3;
        }
        while (cCharAt != ',' && cCharAt != '}') {
            if (isWhitespace(cCharAt)) {
                int i6 = i + 1;
                char cCharAt4 = charAt(i);
                i = i6;
                cCharAt = cCharAt4;
            } else {
                this.matchStat = -1;
                return 0;
            }
        }
        int i7 = i - 1;
        this.f48bp = i7;
        if (cCharAt == ',') {
            int i8 = this.f48bp + 1;
            this.f48bp = i8;
            this.f49ch = charAt(i8);
            this.matchStat = 3;
            this.token = 16;
            return z2 ? -i4 : i4;
        }
        if (cCharAt == '}') {
            this.f48bp = i7;
            int i9 = this.f48bp + 1;
            this.f48bp = i9;
            char cCharAt5 = charAt(i9);
            while (true) {
                if (cCharAt5 == ',') {
                    this.token = 16;
                    int i10 = this.f48bp + 1;
                    this.f48bp = i10;
                    this.f49ch = charAt(i10);
                    break;
                }
                if (cCharAt5 == ']') {
                    this.token = 15;
                    int i11 = this.f48bp + 1;
                    this.f48bp = i11;
                    this.f49ch = charAt(i11);
                    break;
                }
                if (cCharAt5 == '}') {
                    this.token = 13;
                    int i12 = this.f48bp + 1;
                    this.f48bp = i12;
                    this.f49ch = charAt(i12);
                    break;
                }
                if (cCharAt5 == 26) {
                    this.token = 20;
                    break;
                }
                if (isWhitespace(cCharAt5)) {
                    int i13 = this.f48bp + 1;
                    this.f48bp = i13;
                    cCharAt5 = charAt(i13);
                } else {
                    this.f48bp = i2;
                    this.f49ch = c;
                    this.matchStat = -1;
                    return 0;
                }
            }
            this.matchStat = 4;
        }
        return z2 ? -i4 : i4;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public String scanFieldString(char[] cArr) {
        this.matchStat = 0;
        int i = this.f48bp;
        char c = this.f49ch;
        while (!charArrayCompare(this.text, this.f48bp, cArr)) {
            if (isWhitespace(this.f49ch)) {
                next();
            } else {
                this.matchStat = -2;
                return stringDefaultValue();
            }
        }
        int length = this.f48bp + cArr.length;
        int i2 = length + 1;
        if (charAt(length) != '\"') {
            this.matchStat = -1;
            return stringDefaultValue();
        }
        int iIndexOf = indexOf('\"', i2);
        if (iIndexOf == -1) {
            throw new JSONException("unclosed str");
        }
        String strSubString = subString(i2, iIndexOf - i2);
        if (strSubString.indexOf(92) != -1) {
            while (true) {
                int i3 = 0;
                for (int i4 = iIndexOf - 1; i4 >= 0 && charAt(i4) == '\\'; i4--) {
                    i3++;
                }
                if (i3 % 2 == 0) {
                    break;
                }
                iIndexOf = indexOf('\"', iIndexOf + 1);
            }
            int length2 = iIndexOf - ((this.f48bp + cArr.length) + 1);
            strSubString = readString(sub_chars(this.f48bp + cArr.length + 1, length2), length2);
        }
        char cCharAt = charAt(iIndexOf + 1);
        while (cCharAt != ',' && cCharAt != '}') {
            if (isWhitespace(cCharAt)) {
                iIndexOf++;
                cCharAt = charAt(iIndexOf + 1);
            } else {
                this.matchStat = -1;
                return stringDefaultValue();
            }
        }
        this.f48bp = iIndexOf + 1;
        this.f49ch = cCharAt;
        if (cCharAt == ',') {
            int i5 = this.f48bp + 1;
            this.f48bp = i5;
            this.f49ch = charAt(i5);
            this.matchStat = 3;
            return strSubString;
        }
        int i6 = this.f48bp + 1;
        this.f48bp = i6;
        char cCharAt2 = charAt(i6);
        if (cCharAt2 == ',') {
            this.token = 16;
            int i7 = this.f48bp + 1;
            this.f48bp = i7;
            this.f49ch = charAt(i7);
        } else if (cCharAt2 == ']') {
            this.token = 15;
            int i8 = this.f48bp + 1;
            this.f48bp = i8;
            this.f49ch = charAt(i8);
        } else if (cCharAt2 == '}') {
            this.token = 13;
            int i9 = this.f48bp + 1;
            this.f48bp = i9;
            this.f49ch = charAt(i9);
        } else if (cCharAt2 == 26) {
            this.token = 20;
        } else {
            this.f48bp = i;
            this.f49ch = c;
            this.matchStat = -1;
            return stringDefaultValue();
        }
        this.matchStat = 4;
        return strSubString;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public Date scanFieldDate(char[] cArr) {
        char cCharAt;
        long j;
        char cCharAt2;
        Date date;
        int i;
        boolean z = false;
        this.matchStat = 0;
        int i2 = this.f48bp;
        char c = this.f49ch;
        if (!charArrayCompare(this.text, this.f48bp, cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = this.f48bp + cArr.length;
        int i3 = length + 1;
        char cCharAt3 = charAt(length);
        if (cCharAt3 == '\"') {
            int iIndexOf = indexOf('\"', i3);
            if (iIndexOf == -1) {
                throw new JSONException("unclosed str");
            }
            this.f48bp = i3;
            if (scanISO8601DateIfMatch(false, iIndexOf - i3)) {
                date = this.calendar.getTime();
                cCharAt2 = charAt(iIndexOf + 1);
                this.f48bp = i2;
                while (cCharAt2 != ',' && cCharAt2 != '}') {
                    if (isWhitespace(cCharAt2)) {
                        iIndexOf++;
                        cCharAt2 = charAt(iIndexOf + 1);
                    } else {
                        this.matchStat = -1;
                        return null;
                    }
                }
                this.f48bp = iIndexOf + 1;
                this.f49ch = cCharAt2;
            } else {
                this.f48bp = i2;
                this.matchStat = -1;
                return null;
            }
        } else {
            char c2 = '9';
            char c3 = '0';
            if (cCharAt3 != '-' && (cCharAt3 < '0' || cCharAt3 > '9')) {
                this.matchStat = -1;
                return null;
            }
            if (cCharAt3 == '-') {
                cCharAt3 = charAt(i3);
                i3++;
                z = true;
            }
            if (cCharAt3 < '0' || cCharAt3 > '9') {
                cCharAt = cCharAt3;
                j = 0;
            } else {
                j = cCharAt3 - '0';
                while (true) {
                    i = i3 + 1;
                    cCharAt = charAt(i3);
                    if (cCharAt < c3 || cCharAt > c2) {
                        break;
                    }
                    j = (j * 10) + ((long) (cCharAt - '0'));
                    i3 = i;
                    c2 = '9';
                    c3 = '0';
                }
                if (cCharAt == ',' || cCharAt == '}') {
                    this.f48bp = i - 1;
                }
            }
            if (j < 0) {
                this.matchStat = -1;
                return null;
            }
            if (z) {
                j = -j;
            }
            cCharAt2 = cCharAt;
            date = new Date(j);
        }
        if (cCharAt2 == ',') {
            int i4 = this.f48bp + 1;
            this.f48bp = i4;
            this.f49ch = charAt(i4);
            this.matchStat = 3;
            this.token = 16;
            return date;
        }
        int i5 = this.f48bp + 1;
        this.f48bp = i5;
        char cCharAt4 = charAt(i5);
        if (cCharAt4 == ',') {
            this.token = 16;
            int i6 = this.f48bp + 1;
            this.f48bp = i6;
            this.f49ch = charAt(i6);
        } else if (cCharAt4 == ']') {
            this.token = 15;
            int i7 = this.f48bp + 1;
            this.f48bp = i7;
            this.f49ch = charAt(i7);
        } else if (cCharAt4 == '}') {
            this.token = 13;
            int i8 = this.f48bp + 1;
            this.f48bp = i8;
            this.f49ch = charAt(i8);
        } else if (cCharAt4 == 26) {
            this.token = 20;
        } else {
            this.f48bp = i2;
            this.f49ch = c;
            this.matchStat = -1;
            return null;
        }
        this.matchStat = 4;
        return date;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public long scanFieldSymbol(char[] cArr) {
        this.matchStat = 0;
        if (!charArrayCompare(this.text, this.f48bp, cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = this.f48bp + cArr.length;
        int i = length + 1;
        if (charAt(length) != '\"') {
            this.matchStat = -1;
            return 0L;
        }
        long j = -3750763034362895579L;
        while (true) {
            int i2 = i + 1;
            char cCharAt = charAt(i);
            if (cCharAt == '\"') {
                this.f48bp = i2;
                char cCharAt2 = charAt(this.f48bp);
                this.f49ch = cCharAt2;
                while (cCharAt2 != ',') {
                    if (cCharAt2 == '}') {
                        next();
                        skipWhitespace();
                        char current = getCurrent();
                        if (current == ',') {
                            this.token = 16;
                            int i3 = this.f48bp + 1;
                            this.f48bp = i3;
                            this.f49ch = charAt(i3);
                        } else if (current == ']') {
                            this.token = 15;
                            int i4 = this.f48bp + 1;
                            this.f48bp = i4;
                            this.f49ch = charAt(i4);
                        } else if (current == '}') {
                            this.token = 13;
                            int i5 = this.f48bp + 1;
                            this.f48bp = i5;
                            this.f49ch = charAt(i5);
                        } else if (current == 26) {
                            this.token = 20;
                        } else {
                            this.matchStat = -1;
                            return 0L;
                        }
                        this.matchStat = 4;
                        return j;
                    }
                    if (isWhitespace(cCharAt2)) {
                        int i6 = this.f48bp + 1;
                        this.f48bp = i6;
                        cCharAt2 = charAt(i6);
                    } else {
                        this.matchStat = -1;
                        return 0L;
                    }
                }
                int i7 = this.f48bp + 1;
                this.f48bp = i7;
                this.f49ch = charAt(i7);
                this.matchStat = 3;
                return j;
            }
            if (i2 > this.len) {
                this.matchStat = -1;
                return 0L;
            }
            j = (j ^ ((long) cCharAt)) * 1099511628211L;
            i = i2;
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public Collection<String> newCollectionByType(Class<?> cls) {
        if (cls.isAssignableFrom(HashSet.class)) {
            return new HashSet();
        }
        if (cls.isAssignableFrom(ArrayList.class)) {
            return new ArrayList();
        }
        try {
            return (Collection) cls.newInstance();
        } catch (Exception e) {
            throw new JSONException(e.getMessage(), e);
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public Collection<String> scanFieldStringArray(char[] cArr, Class<?> cls) {
        int i;
        Collection<String> collection;
        char cCharAt;
        int i2;
        char cCharAt2;
        int i3;
        char cCharAt3;
        this.matchStat = 0;
        while (true) {
            if (this.f49ch != '\n' && this.f49ch != ' ') {
                break;
            }
            int i4 = this.f48bp + 1;
            this.f48bp = i4;
            this.f49ch = i4 >= this.len ? (char) 26 : this.text.charAt(i4);
        }
        if (!charArrayCompare(this.text, this.f48bp, cArr)) {
            this.matchStat = -2;
            return null;
        }
        Collection<String> collectionNewCollectionByType = newCollectionByType(cls);
        int i5 = this.f48bp;
        char c = this.f49ch;
        int length = this.f48bp + cArr.length;
        int i6 = length + 1;
        int i7 = -1;
        if (charAt(length) == '[') {
            int i8 = i6 + 1;
            char cCharAt4 = charAt(i6);
            while (true) {
                if (cCharAt4 == '\"') {
                    int iIndexOf = indexOf('\"', i8);
                    if (iIndexOf == i7) {
                        throw new JSONException("unclosed str");
                    }
                    String strSubString = subString(i8, iIndexOf - i8);
                    if (strSubString.indexOf(92) != i7) {
                        while (true) {
                            int i9 = 0;
                            for (int i10 = iIndexOf - 1; i10 >= 0 && charAt(i10) == '\\'; i10--) {
                                i9++;
                            }
                            if (i9 % 2 == 0) {
                                break;
                            }
                            iIndexOf = indexOf('\"', iIndexOf + 1);
                        }
                        int i11 = iIndexOf - i8;
                        strSubString = readString(sub_chars(i8, i11), i11);
                    }
                    int i12 = iIndexOf + 1;
                    i3 = i12 + 1;
                    cCharAt3 = charAt(i12);
                    collectionNewCollectionByType.add(strSubString);
                } else if (cCharAt4 == 'n' && this.text.startsWith("ull", i8)) {
                    int i13 = i8 + 3;
                    i3 = i13 + 1;
                    cCharAt3 = charAt(i13);
                    collectionNewCollectionByType.add(null);
                } else {
                    if (cCharAt4 == ']' && collectionNewCollectionByType.size() == 0) {
                        i2 = i8 + 1;
                        cCharAt2 = charAt(i8);
                        break;
                    }
                    this.matchStat = -1;
                    return null;
                }
                if (cCharAt3 != ',') {
                    if (cCharAt3 == ']') {
                        i2 = i3 + 1;
                        cCharAt2 = charAt(i3);
                        while (isWhitespace(cCharAt2)) {
                            cCharAt2 = charAt(i2);
                            i2++;
                        }
                        break;
                    }
                    this.matchStat = -1;
                    return null;
                }
                i8 = i3 + 1;
                cCharAt4 = charAt(i3);
                i7 = -1;
            }
            collection = collectionNewCollectionByType;
            cCharAt = cCharAt2;
            i = 3;
        } else if (this.text.startsWith("ull", i6)) {
            i = 3;
            int i14 = i6 + 3;
            collection = null;
            cCharAt = charAt(i14);
            i2 = i14 + 1;
        } else {
            this.matchStat = -1;
            return null;
        }
        this.f48bp = i2;
        if (cCharAt == ',') {
            this.f49ch = charAt(this.f48bp);
            this.matchStat = i;
            return collection;
        }
        if (cCharAt == '}') {
            char cCharAt5 = charAt(this.f48bp);
            while (cCharAt5 != ',') {
                if (cCharAt5 == ']') {
                    this.token = 15;
                    int i15 = this.f48bp + 1;
                    this.f48bp = i15;
                    this.f49ch = charAt(i15);
                } else if (cCharAt5 == '}') {
                    this.token = 13;
                    int i16 = this.f48bp + 1;
                    this.f48bp = i16;
                    this.f49ch = charAt(i16);
                } else if (cCharAt5 == 26) {
                    this.token = 20;
                    this.f49ch = cCharAt5;
                } else {
                    boolean z = false;
                    while (isWhitespace(cCharAt5)) {
                        int i17 = i2 + 1;
                        char cCharAt6 = charAt(i2);
                        this.f48bp = i17;
                        z = true;
                        cCharAt5 = cCharAt6;
                        i2 = i17;
                    }
                    if (!z) {
                        this.matchStat = -1;
                        return null;
                    }
                }
                this.matchStat = 4;
                return collection;
            }
            this.token = 16;
            int i18 = this.f48bp + 1;
            this.f48bp = i18;
            this.f49ch = charAt(i18);
            this.matchStat = 4;
            return collection;
        }
        this.f49ch = c;
        this.f48bp = i5;
        this.matchStat = -1;
        return null;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public long scanFieldLong(char[] cArr) {
        boolean z;
        int i;
        char cCharAt;
        this.matchStat = 0;
        int i2 = this.f48bp;
        char c = this.f49ch;
        if (!charArrayCompare(this.text, this.f48bp, cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = this.f48bp + cArr.length;
        int i3 = length + 1;
        char cCharAt2 = charAt(length);
        boolean z2 = cCharAt2 == '\"';
        if (z2) {
            cCharAt2 = charAt(i3);
            i3++;
        }
        if (cCharAt2 == '-') {
            z = true;
            cCharAt2 = charAt(i3);
            i3++;
        } else {
            z = false;
        }
        if (cCharAt2 >= '0') {
            char c2 = '9';
            if (cCharAt2 <= '9') {
                long j = cCharAt2 - '0';
                while (true) {
                    i = i3 + 1;
                    cCharAt = charAt(i3);
                    if (cCharAt < '0' || cCharAt > c2) {
                        break;
                    }
                    j = (j * 10) + ((long) (cCharAt - '0'));
                    i3 = i;
                    c2 = '9';
                }
                if (cCharAt == '.') {
                    this.matchStat = -1;
                    return 0L;
                }
                if (z2) {
                    if (cCharAt != '\"') {
                        this.matchStat = -1;
                        return 0L;
                    }
                    int i4 = i + 1;
                    char cCharAt3 = charAt(i);
                    i = i4;
                    cCharAt = cCharAt3;
                }
                if (cCharAt == ',' || cCharAt == '}') {
                    this.f48bp = i - 1;
                }
                if (!(j >= 0 || (j == Long.MIN_VALUE && z))) {
                    this.f48bp = i2;
                    this.f49ch = c;
                    this.matchStat = -1;
                    return 0L;
                }
                while (cCharAt != ',') {
                    if (cCharAt == '}') {
                        int i5 = this.f48bp + 1;
                        this.f48bp = i5;
                        char cCharAt4 = charAt(i5);
                        while (true) {
                            if (cCharAt4 == ',') {
                                this.token = 16;
                                int i6 = this.f48bp + 1;
                                this.f48bp = i6;
                                this.f49ch = charAt(i6);
                                break;
                            }
                            if (cCharAt4 == ']') {
                                this.token = 15;
                                int i7 = this.f48bp + 1;
                                this.f48bp = i7;
                                this.f49ch = charAt(i7);
                                break;
                            }
                            if (cCharAt4 == '}') {
                                this.token = 13;
                                int i8 = this.f48bp + 1;
                                this.f48bp = i8;
                                this.f49ch = charAt(i8);
                                break;
                            }
                            if (cCharAt4 == 26) {
                                this.token = 20;
                                break;
                            }
                            if (isWhitespace(cCharAt4)) {
                                int i9 = this.f48bp + 1;
                                this.f48bp = i9;
                                cCharAt4 = charAt(i9);
                            } else {
                                this.f48bp = i2;
                                this.f49ch = c;
                                this.matchStat = -1;
                                return 0L;
                            }
                        }
                        this.matchStat = 4;
                        return z ? -j : j;
                    }
                    if (isWhitespace(cCharAt)) {
                        this.f48bp = i;
                        int i10 = i + 1;
                        char cCharAt5 = charAt(i);
                        i = i10;
                        cCharAt = cCharAt5;
                    } else {
                        this.matchStat = -1;
                        return 0L;
                    }
                }
                int i11 = this.f48bp + 1;
                this.f48bp = i11;
                this.f49ch = charAt(i11);
                this.matchStat = 3;
                this.token = 16;
                return z ? -j : j;
            }
        }
        this.f48bp = i2;
        this.f49ch = c;
        this.matchStat = -1;
        return 0L;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0170  */
    /* JADX WARN: Code duplicated, block: B:103:0x0176 A[LOOP:0: B:78:0x00f7->B:103:0x0176, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x012f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x010e  */
    /* JADX WARN: Code duplicated, block: B:86:0x012b  */
    /* JADX WARN: Code duplicated, block: B:89:0x013f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0151  */
    /* JADX WARN: Code duplicated, block: B:96:0x015d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0163 A[LOOP:1: B:84:0x011b->B:98:0x0163, LOOP_END] */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean scanFieldBoolean(char[] cArr) {
        char cCharAt;
        boolean z;
        char cCharAt2;
        this.matchStat = 0;
        if (!charArrayCompare(this.text, this.f48bp, cArr)) {
            this.matchStat = -2;
            return false;
        }
        int i = this.f48bp;
        int length = this.f48bp + cArr.length;
        int i2 = length + 1;
        char cCharAt3 = charAt(length);
        boolean z2 = cCharAt3 == '\"';
        if (z2) {
            cCharAt3 = charAt(i2);
            i2++;
        }
        if (cCharAt3 == 't') {
            int i3 = i2 + 1;
            if (charAt(i2) != 'r') {
                this.matchStat = -1;
                return false;
            }
            int i4 = i3 + 1;
            if (charAt(i3) != 'u') {
                this.matchStat = -1;
                return false;
            }
            int i5 = i4 + 1;
            if (charAt(i4) != 'e') {
                this.matchStat = -1;
                return false;
            }
            if (z2) {
                int i6 = i5 + 1;
                if (charAt(i5) != '\"') {
                    this.matchStat = -1;
                    return false;
                }
                i5 = i6;
            }
            this.f48bp = i5;
            cCharAt = charAt(this.f48bp);
        } else {
            if (cCharAt3 == 'f') {
                int i7 = i2 + 1;
                if (charAt(i2) != 'a') {
                    this.matchStat = -1;
                    return false;
                }
                int i8 = i7 + 1;
                if (charAt(i7) != 'l') {
                    this.matchStat = -1;
                    return false;
                }
                int i9 = i8 + 1;
                if (charAt(i8) != 's') {
                    this.matchStat = -1;
                    return false;
                }
                int i10 = i9 + 1;
                if (charAt(i9) != 'e') {
                    this.matchStat = -1;
                    return false;
                }
                if (z2) {
                    int i11 = i10 + 1;
                    if (charAt(i10) != '\"') {
                        this.matchStat = -1;
                        return false;
                    }
                    i10 = i11;
                }
                this.f48bp = i10;
                cCharAt = charAt(this.f48bp);
            } else if (cCharAt3 == '1') {
                if (z2) {
                    int i12 = i2 + 1;
                    if (charAt(i2) != '\"') {
                        this.matchStat = -1;
                        return false;
                    }
                    i2 = i12;
                }
                this.f48bp = i2;
                cCharAt = charAt(this.f48bp);
            } else if (cCharAt3 == '0') {
                if (z2) {
                    int i13 = i2 + 1;
                    if (charAt(i2) != '\"') {
                        this.matchStat = -1;
                        return false;
                    }
                    i2 = i13;
                }
                this.f48bp = i2;
                cCharAt = charAt(this.f48bp);
            } else {
                this.matchStat = -1;
                return false;
            }
            z = false;
            while (cCharAt != ',') {
                if (cCharAt == '}') {
                    int i14 = this.f48bp + 1;
                    this.f48bp = i14;
                    cCharAt2 = charAt(i14);
                    while (cCharAt2 != ',') {
                        if (cCharAt2 == ']') {
                            this.token = 15;
                            int i15 = this.f48bp + 1;
                            this.f48bp = i15;
                            this.f49ch = charAt(i15);
                        } else if (cCharAt2 == '}') {
                            this.token = 13;
                            int i16 = this.f48bp + 1;
                            this.f48bp = i16;
                            this.f49ch = charAt(i16);
                        } else if (cCharAt2 == 26) {
                            this.token = 20;
                        } else if (isWhitespace(cCharAt2)) {
                            int i17 = this.f48bp + 1;
                            this.f48bp = i17;
                            cCharAt2 = charAt(i17);
                        } else {
                            this.matchStat = -1;
                            return false;
                        }
                        this.matchStat = 4;
                        return z;
                    }
                    this.token = 16;
                    int i18 = this.f48bp + 1;
                    this.f48bp = i18;
                    this.f49ch = charAt(i18);
                    this.matchStat = 4;
                    return z;
                }
                if (isWhitespace(cCharAt)) {
                    int i19 = this.f48bp + 1;
                    this.f48bp = i19;
                    cCharAt = charAt(i19);
                } else {
                    this.f48bp = i;
                    charAt(this.f48bp);
                    this.matchStat = -1;
                    return false;
                }
            }
            int i20 = this.f48bp + 1;
            this.f48bp = i20;
            this.f49ch = charAt(i20);
            this.matchStat = 3;
            this.token = 16;
            return z;
        }
        z = true;
        while (cCharAt != ',') {
            if (cCharAt == '}') {
                int i110 = this.f48bp + 1;
                this.f48bp = i110;
                cCharAt2 = charAt(i110);
                while (cCharAt2 != ',') {
                    if (cCharAt2 == ']') {
                        this.token = 15;
                        int i111 = this.f48bp + 1;
                        this.f48bp = i111;
                        this.f49ch = charAt(i111);
                    } else if (cCharAt2 == '}') {
                        this.token = 13;
                        int i112 = this.f48bp + 1;
                        this.f48bp = i112;
                        this.f49ch = charAt(i112);
                    } else if (cCharAt2 == 26) {
                        this.token = 20;
                    } else if (isWhitespace(cCharAt2)) {
                        int i113 = this.f48bp + 1;
                        this.f48bp = i113;
                        cCharAt2 = charAt(i113);
                    } else {
                        this.matchStat = -1;
                        return false;
                    }
                    this.matchStat = 4;
                    return z;
                }
                this.token = 16;
                int i114 = this.f48bp + 1;
                this.f48bp = i114;
                this.f49ch = charAt(i114);
                this.matchStat = 4;
                return z;
            }
            if (isWhitespace(cCharAt)) {
                int i115 = this.f48bp + 1;
                this.f48bp = i115;
                cCharAt = charAt(i115);
            } else {
                this.f48bp = i;
                charAt(this.f48bp);
                this.matchStat = -1;
                return false;
            }
        }
        int i21 = this.f48bp + 1;
        this.f48bp = i21;
        this.f49ch = charAt(i21);
        this.matchStat = 3;
        this.token = 16;
        return z;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final int scanInt(char c) {
        int i;
        char cCharAt;
        this.matchStat = 0;
        int i2 = this.f48bp;
        int i3 = i2 + 1;
        char cCharAt2 = charAt(i2);
        while (isWhitespace(cCharAt2)) {
            int i4 = i3 + 1;
            char cCharAt3 = charAt(i3);
            i3 = i4;
            cCharAt2 = cCharAt3;
        }
        boolean z = cCharAt2 == '\"';
        if (z) {
            int i5 = i3 + 1;
            char cCharAt4 = charAt(i3);
            i3 = i5;
            cCharAt2 = cCharAt4;
        }
        boolean z2 = cCharAt2 == '-';
        if (z2) {
            int i6 = i3 + 1;
            char cCharAt5 = charAt(i3);
            i3 = i6;
            cCharAt2 = cCharAt5;
        }
        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
            int i7 = cCharAt2 - '0';
            while (true) {
                i = i3 + 1;
                cCharAt = charAt(i3);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                i7 = (i7 * 10) + (cCharAt - '0');
                i3 = i;
            }
            if (cCharAt == '.') {
                this.matchStat = -1;
                return 0;
            }
            if (z) {
                if (cCharAt != '\"') {
                    this.matchStat = -1;
                    return 0;
                }
                char cCharAt6 = charAt(i);
                i++;
                cCharAt = cCharAt6;
            }
            if (i7 < 0) {
                this.matchStat = -1;
                return 0;
            }
            while (cCharAt != c) {
                if (isWhitespace(cCharAt)) {
                    cCharAt = charAt(i);
                    i++;
                } else {
                    this.matchStat = -1;
                    return z2 ? -i7 : i7;
                }
            }
            this.f48bp = i;
            this.f49ch = charAt(this.f48bp);
            this.matchStat = 3;
            this.token = 16;
            return z2 ? -i7 : i7;
        }
        if (cCharAt2 == 'n') {
            int i8 = i3 + 1;
            if (charAt(i3) == 'u') {
                int i9 = i8 + 1;
                if (charAt(i8) == 'l') {
                    int i10 = i9 + 1;
                    if (charAt(i9) == 'l') {
                        this.matchStat = 5;
                        int i11 = i10 + 1;
                        char cCharAt7 = charAt(i10);
                        if (z && cCharAt7 == '\"') {
                            int i12 = i11 + 1;
                            char cCharAt8 = charAt(i11);
                            i11 = i12;
                            cCharAt7 = cCharAt8;
                        }
                        while (cCharAt7 != ',') {
                            if (cCharAt7 == ']') {
                                this.f48bp = i11;
                                this.f49ch = charAt(this.f48bp);
                                this.matchStat = 5;
                                this.token = 15;
                                return 0;
                            }
                            if (isWhitespace(cCharAt7)) {
                                int i13 = i11 + 1;
                                char cCharAt9 = charAt(i11);
                                i11 = i13;
                                cCharAt7 = cCharAt9;
                            } else {
                                this.matchStat = -1;
                                return 0;
                            }
                        }
                        this.f48bp = i11;
                        this.f49ch = charAt(this.f48bp);
                        this.matchStat = 5;
                        this.token = 16;
                        return 0;
                    }
                }
            }
        }
        this.matchStat = -1;
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00c0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x00c4 -> B:52:0x00b4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public double scanDouble(char r22) {
        /*
            Method dump skipped, instruction units count: 397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONScanner.scanDouble(char):double");
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public long scanLong(char c) {
        int i;
        char cCharAt;
        boolean z = false;
        this.matchStat = 0;
        int i2 = this.f48bp;
        int i3 = i2 + 1;
        char cCharAt2 = charAt(i2);
        boolean z2 = cCharAt2 == '\"';
        if (z2) {
            int i4 = i3 + 1;
            char cCharAt3 = charAt(i3);
            i3 = i4;
            cCharAt2 = cCharAt3;
        }
        boolean z3 = cCharAt2 == '-';
        if (z3) {
            int i5 = i3 + 1;
            char cCharAt4 = charAt(i3);
            i3 = i5;
            cCharAt2 = cCharAt4;
        }
        char c2 = '0';
        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
            long j = cCharAt2 - '0';
            while (true) {
                i = i3 + 1;
                cCharAt = charAt(i3);
                if (cCharAt < c2 || cCharAt > '9') {
                    break;
                }
                j = (j * 10) + ((long) (cCharAt - '0'));
                i3 = i;
                c2 = '0';
            }
            if (cCharAt == '.') {
                this.matchStat = -1;
                return 0L;
            }
            if (z2) {
                if (cCharAt != '\"') {
                    this.matchStat = -1;
                    return 0L;
                }
                cCharAt = charAt(i);
                i++;
            }
            if (j >= 0 || (j == Long.MIN_VALUE && z3)) {
                z = true;
            }
            if (!z) {
                this.matchStat = -1;
                return 0L;
            }
            while (cCharAt != c) {
                if (isWhitespace(cCharAt)) {
                    cCharAt = charAt(i);
                    i++;
                } else {
                    this.matchStat = -1;
                    return j;
                }
            }
            this.f48bp = i;
            this.f49ch = charAt(this.f48bp);
            this.matchStat = 3;
            this.token = 16;
            return z3 ? -j : j;
        }
        if (cCharAt2 == 'n') {
            int i6 = i3 + 1;
            if (charAt(i3) == 'u') {
                int i7 = i6 + 1;
                if (charAt(i6) == 'l') {
                    int i8 = i7 + 1;
                    if (charAt(i7) == 'l') {
                        this.matchStat = 5;
                        int i9 = i8 + 1;
                        char cCharAt5 = charAt(i8);
                        if (z2 && cCharAt5 == '\"') {
                            int i10 = i9 + 1;
                            char cCharAt6 = charAt(i9);
                            i9 = i10;
                            cCharAt5 = cCharAt6;
                        }
                        while (cCharAt5 != ',') {
                            if (cCharAt5 == ']') {
                                this.f48bp = i9;
                                this.f49ch = charAt(this.f48bp);
                                this.matchStat = 5;
                                this.token = 15;
                                return 0L;
                            }
                            if (isWhitespace(cCharAt5)) {
                                int i11 = i9 + 1;
                                char cCharAt7 = charAt(i9);
                                i9 = i11;
                                cCharAt5 = cCharAt7;
                            } else {
                                this.matchStat = -1;
                                return 0L;
                            }
                        }
                        this.f48bp = i9;
                        this.f49ch = charAt(this.f48bp);
                        this.matchStat = 5;
                        this.token = 16;
                        return 0L;
                    }
                }
            }
        }
        this.matchStat = -1;
        return 0L;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public Date scanDate(char c) {
        char cCharAt;
        long j;
        Date date;
        int i;
        boolean z = false;
        this.matchStat = 0;
        int i2 = this.f48bp;
        char c2 = this.f49ch;
        int i3 = this.f48bp;
        int i4 = i3 + 1;
        char cCharAt2 = charAt(i3);
        if (cCharAt2 == '\"') {
            int iIndexOf = indexOf('\"', i4);
            if (iIndexOf == -1) {
                throw new JSONException("unclosed str");
            }
            this.f48bp = i4;
            if (scanISO8601DateIfMatch(false, iIndexOf - i4)) {
                date = this.calendar.getTime();
                cCharAt = charAt(iIndexOf + 1);
                this.f48bp = i2;
                while (cCharAt != ',' && cCharAt != ']') {
                    if (isWhitespace(cCharAt)) {
                        iIndexOf++;
                        cCharAt = charAt(iIndexOf + 1);
                    } else {
                        this.f48bp = i2;
                        this.f49ch = c2;
                        this.matchStat = -1;
                        return null;
                    }
                }
                this.f48bp = iIndexOf + 1;
                this.f49ch = cCharAt;
            } else {
                this.f48bp = i2;
                this.f49ch = c2;
                this.matchStat = -1;
                return null;
            }
        } else {
            char c3 = '9';
            char c4 = '0';
            if (cCharAt2 != '-' && (cCharAt2 < '0' || cCharAt2 > '9')) {
                if (cCharAt2 == 'n') {
                    int i5 = i4 + 1;
                    if (charAt(i4) == 'u') {
                        int i6 = i5 + 1;
                        if (charAt(i5) == 'l') {
                            int i7 = i6 + 1;
                            if (charAt(i6) == 'l') {
                                cCharAt = charAt(i7);
                                this.f48bp = i7;
                                date = null;
                            }
                        }
                    }
                }
                this.f48bp = i2;
                this.f49ch = c2;
                this.matchStat = -1;
                return null;
            }
            if (cCharAt2 == '-') {
                cCharAt2 = charAt(i4);
                i4++;
                z = true;
            }
            if (cCharAt2 < '0' || cCharAt2 > '9') {
                cCharAt = cCharAt2;
                j = 0;
            } else {
                j = cCharAt2 - '0';
                while (true) {
                    i = i4 + 1;
                    cCharAt = charAt(i4);
                    if (cCharAt < c4 || cCharAt > c3) {
                        break;
                    }
                    j = (j * 10) + ((long) (cCharAt - '0'));
                    i4 = i;
                    c3 = '9';
                    c4 = '0';
                }
                if (cCharAt == ',' || cCharAt == ']') {
                    this.f48bp = i - 1;
                }
            }
            if (j < 0) {
                this.f48bp = i2;
                this.f49ch = c2;
                this.matchStat = -1;
                return null;
            }
            if (z) {
                j = -j;
            }
            date = new Date(j);
        }
        if (cCharAt == ',') {
            int i8 = this.f48bp + 1;
            this.f48bp = i8;
            this.f49ch = charAt(i8);
            this.matchStat = 3;
            return date;
        }
        int i9 = this.f48bp + 1;
        this.f48bp = i9;
        char cCharAt3 = charAt(i9);
        if (cCharAt3 == ',') {
            this.token = 16;
            int i10 = this.f48bp + 1;
            this.f48bp = i10;
            this.f49ch = charAt(i10);
        } else if (cCharAt3 == ']') {
            this.token = 15;
            int i11 = this.f48bp + 1;
            this.f48bp = i11;
            this.f49ch = charAt(i11);
        } else if (cCharAt3 == '}') {
            this.token = 13;
            int i12 = this.f48bp + 1;
            this.f48bp = i12;
            this.f49ch = charAt(i12);
        } else if (cCharAt3 == 26) {
            this.f49ch = JSONLexer.EOI;
            this.token = 20;
        } else {
            this.f48bp = i2;
            this.f49ch = c2;
            this.matchStat = -1;
            return null;
        }
        this.matchStat = 4;
        return date;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    protected final void arrayCopy(int i, char[] cArr, int i2, int i3) {
        this.text.getChars(i, i3 + i, cArr, i2);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public String info() {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 1;
        int i3 = 1;
        while (i < this.f48bp) {
            if (this.text.charAt(i) == '\n') {
                i2++;
                i3 = 1;
            }
            i++;
            i3++;
        }
        sb.append("pos ").append(this.f48bp).append(", line ").append(i2).append(", column ").append(i3);
        if (this.text.length() < 65535) {
            sb.append(this.text);
        } else {
            sb.append(this.text.substring(0, 65535));
        }
        return sb.toString();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public String[] scanFieldStringArray(char[] cArr, int i, SymbolTable symbolTable) {
        int i2;
        char cCharAt;
        int i3 = this.f48bp;
        char c = this.f49ch;
        while (isWhitespace(this.f49ch)) {
            next();
        }
        if (cArr != null) {
            this.matchStat = 0;
            if (!charArrayCompare(cArr)) {
                this.matchStat = -2;
                return null;
            }
            int length = this.f48bp + cArr.length;
            int i4 = length + 1;
            char cCharAt2 = this.text.charAt(length);
            while (isWhitespace(cCharAt2)) {
                cCharAt2 = this.text.charAt(i4);
                i4++;
            }
            if (cCharAt2 == ':') {
                i2 = i4 + 1;
                cCharAt = this.text.charAt(i4);
                while (isWhitespace(cCharAt)) {
                    cCharAt = this.text.charAt(i2);
                    i2++;
                }
            } else {
                this.matchStat = -1;
                return null;
            }
        } else {
            i2 = this.f48bp + 1;
            cCharAt = this.f49ch;
        }
        if (cCharAt == '[') {
            this.f48bp = i2;
            this.f49ch = this.text.charAt(this.f48bp);
            String[] strArr = i >= 0 ? new String[i] : new String[4];
            int i5 = 0;
            while (true) {
                if (isWhitespace(this.f49ch)) {
                    next();
                } else {
                    if (this.f49ch != '\"') {
                        this.f48bp = i3;
                        this.f49ch = c;
                        this.matchStat = -1;
                        return null;
                    }
                    String strScanSymbol = scanSymbol(symbolTable, '\"');
                    if (i5 == strArr.length) {
                        String[] strArr2 = new String[strArr.length + (strArr.length >> 1) + 1];
                        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
                        strArr = strArr2;
                    }
                    int i6 = i5 + 1;
                    strArr[i5] = strScanSymbol;
                    while (isWhitespace(this.f49ch)) {
                        next();
                    }
                    if (this.f49ch == ',') {
                        next();
                        i5 = i6;
                    } else {
                        if (strArr.length != i6) {
                            String[] strArr3 = new String[i6];
                            System.arraycopy(strArr, 0, strArr3, 0, i6);
                            strArr = strArr3;
                        }
                        while (isWhitespace(this.f49ch)) {
                            next();
                        }
                        if (this.f49ch == ']') {
                            next();
                            return strArr;
                        }
                        this.f48bp = i3;
                        this.f49ch = c;
                        this.matchStat = -1;
                        return null;
                    }
                }
            }
        } else {
            if (cCharAt == 'n' && this.text.startsWith("ull", this.f48bp + 1)) {
                this.f48bp += 4;
                this.f49ch = this.text.charAt(this.f48bp);
                return null;
            }
            this.matchStat = -1;
            return null;
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean matchField2(char[] cArr) {
        while (isWhitespace(this.f49ch)) {
            next();
        }
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return false;
        }
        int length = this.f48bp + cArr.length;
        int i = length + 1;
        char cCharAt = this.text.charAt(length);
        while (isWhitespace(cCharAt)) {
            cCharAt = this.text.charAt(i);
            i++;
        }
        if (cCharAt == ':') {
            this.f48bp = i;
            this.f49ch = charAt(this.f48bp);
            return true;
        }
        this.matchStat = -2;
        return false;
    }
}
