package com.itextpdf.text.pdf;

import com.itextpdf.text.DocumentException;
import com.itextpdf.text.error_messages.MessageLocalization;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
class EnumerateTTC extends TrueTypeFont {
    protected String[] names;

    EnumerateTTC(String str) throws DocumentException, IOException {
        this.fileName = str;
        this.f438rf = new RandomAccessFileOrArray(str);
        findNames();
    }

    EnumerateTTC(byte[] bArr) throws DocumentException, IOException {
        this.fileName = "Byte array TTC";
        this.f438rf = new RandomAccessFileOrArray(bArr);
        findNames();
    }

    void findNames() throws DocumentException, IOException {
        this.tables = new HashMap<>();
        try {
            if (!readStandardString(4).equals("ttcf")) {
                throw new DocumentException(MessageLocalization.getComposedMessage("1.is.not.a.valid.ttc.file", this.fileName));
            }
            this.f438rf.skipBytes(4);
            int i = this.f438rf.readInt();
            this.names = new String[i];
            int filePointer = (int) this.f438rf.getFilePointer();
            for (int i2 = 0; i2 < i; i2++) {
                this.tables.clear();
                this.f438rf.seek(filePointer);
                this.f438rf.skipBytes(i2 * 4);
                this.directoryOffset = this.f438rf.readInt();
                this.f438rf.seek(this.directoryOffset);
                if (this.f438rf.readInt() != 65536) {
                    throw new DocumentException(MessageLocalization.getComposedMessage("1.is.not.a.valid.ttf.file", this.fileName));
                }
                int unsignedShort = this.f438rf.readUnsignedShort();
                this.f438rf.skipBytes(6);
                for (int i3 = 0; i3 < unsignedShort; i3++) {
                    String standardString = readStandardString(4);
                    this.f438rf.skipBytes(4);
                    this.tables.put(standardString, new int[]{this.f438rf.readInt(), this.f438rf.readInt()});
                }
                this.names[i2] = getBaseFont();
            }
            if (this.f438rf != null) {
                this.f438rf.close();
            }
        } catch (Throwable th) {
            if (this.f438rf != null) {
                this.f438rf.close();
            }
            throw th;
        }
    }

    String[] getNames() {
        return this.names;
    }
}
