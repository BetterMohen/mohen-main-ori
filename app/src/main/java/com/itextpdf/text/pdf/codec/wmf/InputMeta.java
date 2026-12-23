package com.itextpdf.text.pdf.codec.wmf;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Utilities;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class InputMeta {

    /* JADX INFO: renamed from: in */
    InputStream f465in;
    int length;

    public InputMeta(InputStream inputStream) {
        this.f465in = inputStream;
    }

    public int readWord() throws IOException {
        this.length += 2;
        int i = this.f465in.read();
        if (i < 0) {
            return 0;
        }
        return (i + (this.f465in.read() << 8)) & 65535;
    }

    public int readShort() throws IOException {
        int word = readWord();
        return word > 32767 ? word - 65536 : word;
    }

    public int readInt() throws IOException {
        this.length += 4;
        int i = this.f465in.read();
        if (i < 0) {
            return 0;
        }
        return i + (this.f465in.read() << 8) + (this.f465in.read() << 16) + (this.f465in.read() << 24);
    }

    public int readByte() throws IOException {
        this.length++;
        return this.f465in.read() & 255;
    }

    public void skip(int i) throws IOException {
        this.length += i;
        Utilities.skip(this.f465in, i);
    }

    public int getLength() {
        return this.length;
    }

    public BaseColor readColor() throws IOException {
        int i = readByte();
        int i2 = readByte();
        int i3 = readByte();
        readByte();
        return new BaseColor(i, i2, i3);
    }
}
