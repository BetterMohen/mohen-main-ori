package com.fasterxml.jackson.core.p003io;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public class UTF32Reader extends BaseReader {
    protected final boolean _bigEndian;
    protected int _byteCount;
    protected int _charCount;
    protected final boolean _managedBuffers;
    protected char _surrogate;

    @Override // com.fasterxml.jackson.core.p003io.BaseReader, java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public /* bridge */ /* synthetic */ void close() throws IOException {
        super.close();
    }

    @Override // com.fasterxml.jackson.core.p003io.BaseReader, java.io.Reader
    public /* bridge */ /* synthetic */ int read() throws IOException {
        return super.read();
    }

    public UTF32Reader(IOContext iOContext, InputStream inputStream, byte[] bArr, int i, int i2, boolean z) {
        super(iOContext, inputStream, bArr, i, i2);
        this._surrogate = (char) 0;
        this._charCount = 0;
        this._byteCount = 0;
        this._bigEndian = z;
        this._managedBuffers = inputStream != null;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00dc A[LOOP:0: B:21:0x0031->B:38:0x00dc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x00da A[SYNTHETIC] */
    @Override // java.io.Reader
    public int read(char[] cArr, int i, int i2) throws IOException {
        int i3;
        int i4;
        int i5;
        int i6;
        if (this._buffer == null) {
            return -1;
        }
        if (i2 < 1) {
            return i2;
        }
        if (i < 0 || i + i2 > cArr.length) {
            reportBounds(cArr, i, i2);
        }
        int i7 = i2 + i;
        char c = this._surrogate;
        if (c != 0) {
            i3 = i + 1;
            cArr[i] = c;
            this._surrogate = (char) 0;
        } else {
            int i8 = this._length - this._ptr;
            if (i8 < 4 && !loadMore(i8)) {
                return -1;
            }
            i3 = i;
        }
        while (i3 < i7) {
            int i9 = this._ptr;
            if (this._bigEndian) {
                i4 = (this._buffer[i9] << 24) | ((this._buffer[i9 + 1] & UByte.MAX_VALUE) << 16) | ((this._buffer[i9 + 2] & UByte.MAX_VALUE) << 8);
                i5 = this._buffer[i9 + 3] & UByte.MAX_VALUE;
            } else {
                i4 = (this._buffer[i9] & UByte.MAX_VALUE) | ((this._buffer[i9 + 1] & UByte.MAX_VALUE) << 8) | ((this._buffer[i9 + 2] & UByte.MAX_VALUE) << 16);
                i5 = this._buffer[i9 + 3] << 24;
            }
            int i10 = i5 | i4;
            this._ptr += 4;
            if (i10 > 65535) {
                if (i10 > 1114111) {
                    reportInvalid(i10, i3 - i, "(above " + Integer.toHexString(1114111) + ") ");
                }
                int i11 = i10 - 65536;
                i6 = i3 + 1;
                cArr[i3] = (char) ((i11 >> 10) + 55296);
                i10 = (i11 & 1023) | Utf8.LOG_SURROGATE_HEADER;
                if (i6 >= i7) {
                    this._surrogate = (char) i10;
                } else {
                    i3 = i6;
                    i6 = i3 + 1;
                    cArr[i3] = (char) i10;
                    if (this._ptr >= this._length) {
                        i3 = i6;
                    }
                }
            } else {
                i6 = i3 + 1;
                cArr[i3] = (char) i10;
                if (this._ptr >= this._length) {
                    i3 = i6;
                }
            }
            i3 = i6;
            break;
        }
        int i12 = i3 - i;
        this._charCount += i12;
        return i12;
    }

    private void reportUnexpectedEOF(int i, int i2) throws IOException {
        throw new CharConversionException("Unexpected EOF in the middle of a 4-byte UTF-32 char: got " + i + ", needed " + i2 + ", at char #" + this._charCount + ", byte #" + (this._byteCount + i) + LatexConstant.Parenthesis_Right);
    }

    private void reportInvalid(int i, int i2, String str) throws IOException {
        throw new CharConversionException("Invalid UTF-32 character 0x" + Integer.toHexString(i) + str + " at char #" + (this._charCount + i2) + ", byte #" + ((this._byteCount + this._ptr) - 1) + LatexConstant.Parenthesis_Right);
    }

    private boolean loadMore(int i) throws IOException {
        this._byteCount += this._length - i;
        if (i > 0) {
            if (this._ptr > 0) {
                for (int i2 = 0; i2 < i; i2++) {
                    this._buffer[i2] = this._buffer[this._ptr + i2];
                }
                this._ptr = 0;
            }
            this._length = i;
        } else {
            this._ptr = 0;
            int i3 = this._in == null ? -1 : this._in.read(this._buffer);
            if (i3 < 1) {
                this._length = 0;
                if (i3 < 0) {
                    if (this._managedBuffers) {
                        freeBuffers();
                    }
                    return false;
                }
                reportStrangeStream();
            }
            this._length = i3;
        }
        while (this._length < 4) {
            int i4 = this._in == null ? -1 : this._in.read(this._buffer, this._length, this._buffer.length - this._length);
            if (i4 < 1) {
                if (i4 < 0) {
                    if (this._managedBuffers) {
                        freeBuffers();
                    }
                    reportUnexpectedEOF(this._length, 4);
                }
                reportStrangeStream();
            }
            this._length += i4;
        }
        return true;
    }
}
