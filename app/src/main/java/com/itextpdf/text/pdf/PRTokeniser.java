package com.itextpdf.text.pdf;

import com.itextpdf.text.DocWriter;
import com.itextpdf.text.error_messages.MessageLocalization;
import com.itextpdf.text.exceptions.InvalidPdfException;
import com.itextpdf.text.p006io.RandomAccessSourceFactory;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class PRTokeniser {
    static final String EMPTY = "";
    public static final boolean[] delims = {true, true, false, false, false, false, false, false, false, false, true, true, false, true, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, false, false, false, true, false, false, true, true, false, false, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false, false, true, false, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false};
    private final RandomAccessFileOrArray file;
    protected int generation;
    protected boolean hexString;
    private final StringBuilder outBuf = new StringBuilder();
    protected int reference;
    protected String stringValue;
    protected TokenType type;

    public enum TokenType {
        NUMBER,
        STRING,
        NAME,
        COMMENT,
        START_ARRAY,
        END_ARRAY,
        START_DIC,
        END_DIC,
        REF,
        OTHER,
        ENDOFFILE
    }

    public static int getHex(int i) {
        if (i >= 48 && i <= 57) {
            return i - 48;
        }
        int i2 = 65;
        if (i < 65 || i > 70) {
            i2 = 97;
            if (i < 97 || i > 102) {
                return -1;
            }
        }
        return (i - i2) + 10;
    }

    public static final boolean isDelimiter(int i) {
        return i == 40 || i == 41 || i == 60 || i == 62 || i == 91 || i == 93 || i == 47 || i == 37;
    }

    public static final boolean isWhitespace(int i, boolean z) {
        return (z && i == 0) || i == 9 || i == 10 || i == 12 || i == 13 || i == 32;
    }

    public PRTokeniser(RandomAccessFileOrArray randomAccessFileOrArray) {
        this.file = randomAccessFileOrArray;
    }

    public void seek(long j) throws IOException {
        this.file.seek(j);
    }

    public long getFilePointer() throws IOException {
        return this.file.getFilePointer();
    }

    public void close() throws IOException {
        this.file.close();
    }

    public long length() throws IOException {
        return this.file.length();
    }

    public int read() throws IOException {
        return this.file.read();
    }

    public RandomAccessFileOrArray getSafeFile() {
        return new RandomAccessFileOrArray(this.file);
    }

    public RandomAccessFileOrArray getFile() {
        return this.file;
    }

    public String readString(int i) throws IOException {
        int i2;
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i3 = i - 1;
            if (i <= 0 || (i2 = read()) == -1) {
                break;
            }
            sb.append((char) i2);
            i = i3;
        }
        return sb.toString();
    }

    public static final boolean isWhitespace(int i) {
        return isWhitespace(i, true);
    }

    public static final boolean isDelimiterWhitespace(int i) {
        return delims[i + 1];
    }

    public TokenType getTokenType() {
        return this.type;
    }

    public String getStringValue() {
        return this.stringValue;
    }

    public int getReference() {
        return this.reference;
    }

    public int getGeneration() {
        return this.generation;
    }

    public void backOnePosition(int i) {
        if (i != -1) {
            this.file.pushBack((byte) i);
        }
    }

    public void throwError(String str) throws IOException {
        throw new InvalidPdfException(MessageLocalization.getComposedMessage("1.at.file.pointer.2", str, String.valueOf(this.file.getFilePointer())));
    }

    public int getHeaderOffset() throws IOException {
        String string = readString(1024);
        int iIndexOf = string.indexOf("%PDF-");
        if (iIndexOf >= 0 || (iIndexOf = string.indexOf("%FDF-")) >= 0) {
            return iIndexOf;
        }
        throw new InvalidPdfException(MessageLocalization.getComposedMessage("pdf.header.not.found", new Object[0]));
    }

    public char checkPdfHeader() throws IOException {
        this.file.seek(0L);
        String string = readString(1024);
        if (string.indexOf("%PDF-") != 0) {
            throw new InvalidPdfException(MessageLocalization.getComposedMessage("pdf.header.not.found", new Object[0]));
        }
        return string.charAt(7);
    }

    public void checkFdfHeader() throws IOException {
        this.file.seek(0L);
        if (readString(1024).indexOf("%FDF-") != 0) {
            throw new InvalidPdfException(MessageLocalization.getComposedMessage("fdf.header.not.found", new Object[0]));
        }
    }

    public long getStartxref() throws IOException {
        long j = 1024;
        long length = this.file.length() - j;
        if (length < 1) {
            length = 1;
        }
        while (length > 0) {
            this.file.seek(length);
            int iLastIndexOf = readString(1024).lastIndexOf("startxref");
            if (iLastIndexOf >= 0) {
                return length + ((long) iLastIndexOf);
            }
            length = (length - j) + 9;
        }
        throw new InvalidPdfException(MessageLocalization.getComposedMessage("pdf.startxref.not.found", new Object[0]));
    }

    public void nextValidToken() throws IOException {
        String str = null;
        long filePointer = 0;
        int i = 0;
        String str2 = null;
        while (nextToken()) {
            if (this.type != TokenType.COMMENT) {
                if (i != 0) {
                    if (i == 1) {
                        if (this.type != TokenType.NUMBER) {
                            this.file.seek(filePointer);
                            this.type = TokenType.NUMBER;
                            this.stringValue = str;
                            return;
                        }
                        str2 = this.stringValue;
                    } else if (this.type != TokenType.OTHER || !this.stringValue.equals("R")) {
                        this.file.seek(filePointer);
                        this.type = TokenType.NUMBER;
                        this.stringValue = str;
                        return;
                    } else {
                        this.type = TokenType.REF;
                        this.reference = Integer.parseInt(str);
                        this.generation = Integer.parseInt(str2);
                        return;
                    }
                } else {
                    if (this.type != TokenType.NUMBER) {
                        return;
                    }
                    filePointer = this.file.getFilePointer();
                    str = this.stringValue;
                }
                i++;
            }
        }
        if (i == 1) {
            this.type = TokenType.NUMBER;
        }
    }

    public boolean nextToken() throws IOException {
        int i;
        int i2;
        int i3;
        boolean z;
        int hex;
        int i4;
        boolean z2;
        int i5;
        do {
            i = this.file.read();
            if (i == -1) {
                break;
            }
        } while (isWhitespace(i));
        if (i == -1) {
            this.type = TokenType.ENDOFFILE;
            return false;
        }
        this.outBuf.setLength(0);
        this.stringValue = "";
        if (i == 37) {
            this.type = TokenType.COMMENT;
            do {
                i2 = this.file.read();
                if (i2 == -1 || i2 == 13) {
                    break;
                }
            } while (i2 != 10);
        } else if (i == 40) {
            this.outBuf.setLength(0);
            this.type = TokenType.STRING;
            this.hexString = false;
            int i6 = 0;
            while (true) {
                i3 = this.file.read();
                if (i3 == -1) {
                    break;
                }
                if (i3 != 40) {
                    if (i3 != 41) {
                        if (i3 != 92) {
                            if (i3 == 13) {
                                i3 = this.file.read();
                                if (i3 < 0) {
                                    break;
                                }
                                if (i3 != 10) {
                                    backOnePosition(i3);
                                    i3 = 10;
                                }
                            }
                        } else {
                            i3 = this.file.read();
                            if (i3 == 10) {
                                z = true;
                            } else if (i3 == 13) {
                                i3 = this.file.read();
                                if (i3 != 10) {
                                    backOnePosition(i3);
                                }
                                z = true;
                            } else if (i3 == 92) {
                                z = false;
                            } else {
                                if (i3 == 98) {
                                    i3 = 8;
                                } else if (i3 == 102) {
                                    i3 = 12;
                                } else if (i3 == 110) {
                                    z = false;
                                    i3 = 10;
                                } else if (i3 == 114) {
                                    z = false;
                                    i3 = 13;
                                } else if (i3 == 116) {
                                    i3 = 9;
                                } else if (i3 != 40 && i3 != 41 && i3 >= 48 && i3 <= 55) {
                                    i3 -= 48;
                                    int i7 = this.file.read();
                                    if (i7 < 48 || i7 > 55) {
                                        backOnePosition(i7);
                                    } else {
                                        i3 = ((i3 << 3) + i7) - 48;
                                        int i8 = this.file.read();
                                        if (i8 < 48 || i8 > 55) {
                                            backOnePosition(i8);
                                        } else {
                                            i3 = (((i3 << 3) + i8) - 48) & 255;
                                        }
                                    }
                                }
                                z = false;
                            }
                            if (!z) {
                                if (i3 >= 0) {
                                    break;
                                }
                                break;
                            }
                            continue;
                        }
                    } else {
                        i6--;
                    }
                } else {
                    i6++;
                }
                if (i6 == -1) {
                    break;
                }
                this.outBuf.append((char) i3);
            }
            if (i3 == -1) {
                throwError(MessageLocalization.getComposedMessage("error.reading.string", new Object[0]));
            }
        } else if (i == 47) {
            this.outBuf.setLength(0);
            this.type = TokenType.NAME;
            while (true) {
                hex = this.file.read();
                if (delims[hex + 1]) {
                    break;
                }
                if (hex == 35) {
                    hex = (getHex(this.file.read()) << 4) + getHex(this.file.read());
                }
                this.outBuf.append((char) hex);
            }
            backOnePosition(hex);
        } else if (i == 60) {
            int hex2 = this.file.read();
            if (hex2 == 60) {
                this.type = TokenType.START_DIC;
            } else {
                this.outBuf.setLength(0);
                this.type = TokenType.STRING;
                this.hexString = true;
                int hex3 = 0;
                while (true) {
                    if (!isWhitespace(hex2)) {
                        if (hex2 == 62 || (hex2 = getHex(hex2)) < 0) {
                            break;
                        }
                        hex3 = this.file.read();
                        while (isWhitespace(hex3)) {
                            hex3 = this.file.read();
                        }
                        if (hex3 == 62) {
                            this.outBuf.append((char) (hex2 << 4));
                            break;
                        }
                        hex3 = getHex(hex3);
                        if (hex3 < 0) {
                            break;
                        }
                        this.outBuf.append((char) ((hex2 << 4) + hex3));
                        hex2 = this.file.read();
                    } else {
                        hex2 = this.file.read();
                    }
                }
                if (hex2 < 0 || hex3 < 0) {
                    throwError(MessageLocalization.getComposedMessage("error.reading.string", new Object[0]));
                }
            }
        } else if (i == 62) {
            if (this.file.read() != 62) {
                throwError(MessageLocalization.getComposedMessage("greaterthan.not.expected", new Object[0]));
            }
            this.type = TokenType.END_DIC;
        } else if (i == 91) {
            this.type = TokenType.START_ARRAY;
        } else if (i == 93) {
            this.type = TokenType.END_ARRAY;
        } else {
            this.outBuf.setLength(0);
            if (i == 45 || i == 43 || i == 46 || (i >= 48 && i <= 57)) {
                this.type = TokenType.NUMBER;
                if (i == 45) {
                    int i9 = 0;
                    do {
                        i9++;
                        i5 = this.file.read();
                    } while (i5 == 45);
                    this.outBuf.append('-');
                    i4 = i9;
                    i = i5;
                    z2 = false;
                } else {
                    this.outBuf.append((char) i);
                    i = this.file.read();
                    i4 = 0;
                    z2 = false;
                }
                while (i != -1 && ((i >= 48 && i <= 57) || i == 46)) {
                    if (i == 46) {
                        z2 = true;
                    }
                    this.outBuf.append((char) i);
                    i = this.file.read();
                }
                if (i4 > 1 && !z2) {
                    this.outBuf.setLength(0);
                    this.outBuf.append('0');
                }
            } else {
                this.type = TokenType.OTHER;
                do {
                    this.outBuf.append((char) i);
                    i = this.file.read();
                } while (!delims[i + 1]);
            }
            if (i != -1) {
                backOnePosition(i);
            }
        }
        StringBuilder sb = this.outBuf;
        if (sb != null) {
            this.stringValue = sb.toString();
        }
        return true;
    }

    public long longValue() {
        return Long.parseLong(this.stringValue);
    }

    public int intValue() {
        return Integer.parseInt(this.stringValue);
    }

    public boolean readLineSegment(byte[] bArr) throws IOException {
        return readLineSegment(bArr, true);
    }

    public boolean readLineSegment(byte[] bArr, boolean z) throws IOException {
        boolean z2;
        int i;
        int i2;
        int length = bArr.length;
        if (length > 0) {
            do {
                i2 = read();
            } while (isWhitespace(i2, z));
            z2 = false;
            i = 0;
        } else {
            z2 = false;
            i = 0;
            i2 = -1;
        }
        while (!z2 && i < length) {
            if (i2 == -1 || i2 == 10) {
                z2 = true;
            } else if (i2 == 13) {
                long filePointer = getFilePointer();
                if (read() != 10) {
                    seek(filePointer);
                }
                z2 = true;
            } else {
                bArr[i] = (byte) i2;
                i++;
            }
            if (z2 || length <= i) {
                break;
            }
            i2 = read();
        }
        if (i >= length) {
            boolean z3 = false;
            while (!z3) {
                i2 = read();
                if (i2 != -1 && i2 != 10) {
                    if (i2 == 13) {
                        long filePointer2 = getFilePointer();
                        if (read() != 10) {
                            seek(filePointer2);
                        }
                    }
                }
                z3 = true;
            }
        }
        if (i2 == -1 && i == 0) {
            return false;
        }
        if (i + 2 <= length) {
            bArr[i] = DocWriter.SPACE;
            bArr[i + 1] = 88;
        }
        return true;
    }

    public static long[] checkObjectStart(byte[] bArr) {
        try {
            PRTokeniser pRTokeniser = new PRTokeniser(new RandomAccessFileOrArray(new RandomAccessSourceFactory().createSource(bArr)));
            if (pRTokeniser.nextToken() && pRTokeniser.getTokenType() == TokenType.NUMBER) {
                int iIntValue = pRTokeniser.intValue();
                if (pRTokeniser.nextToken() && pRTokeniser.getTokenType() == TokenType.NUMBER) {
                    int iIntValue2 = pRTokeniser.intValue();
                    if (pRTokeniser.nextToken() && pRTokeniser.getStringValue().equals("obj")) {
                        return new long[]{iIntValue, iIntValue2};
                    }
                    return null;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public boolean isHexString() {
        return this.hexString;
    }
}
