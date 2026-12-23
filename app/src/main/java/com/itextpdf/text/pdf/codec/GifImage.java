package com.itextpdf.text.pdf.codec;

import androidx.fragment.app.FragmentTransaction;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.Image;
import com.itextpdf.text.ImgRaw;
import com.itextpdf.text.Utilities;
import com.itextpdf.text.error_messages.MessageLocalization;
import com.itextpdf.text.pdf.PdfArray;
import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfNumber;
import com.itextpdf.text.pdf.PdfString;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import kotlin.UByte;

/* JADX INFO: loaded from: classes.dex */
public class GifImage {
    protected static final int MaxStackSize = 4096;
    protected int bgColor;
    protected int bgIndex;
    protected byte[] block;
    protected int blockSize;
    protected int delay;
    protected int dispose;
    protected ArrayList<GifFrame> frames;
    protected byte[] fromData;
    protected URL fromUrl;
    protected boolean gctFlag;
    protected int height;

    /* JADX INFO: renamed from: ih */
    protected int f441ih;

    /* JADX INFO: renamed from: in */
    protected DataInputStream f442in;
    protected boolean interlace;

    /* JADX INFO: renamed from: iw */
    protected int f443iw;

    /* JADX INFO: renamed from: ix */
    protected int f444ix;

    /* JADX INFO: renamed from: iy */
    protected int f445iy;
    protected boolean lctFlag;
    protected int lctSize;
    protected int m_bpc;
    protected byte[] m_curr_table;
    protected int m_gbpc;
    protected byte[] m_global_table;
    protected int m_line_stride;
    protected byte[] m_local_table;
    protected byte[] m_out;
    protected int pixelAspect;
    protected byte[] pixelStack;
    protected byte[] pixels;
    protected short[] prefix;
    protected byte[] suffix;
    protected int transIndex;
    protected boolean transparency;
    protected int width;

    protected static int newBpc(int i) {
        if (i != 1 && i != 2) {
            if (i == 3) {
                return 4;
            }
            if (i != 4) {
                return 8;
            }
        }
        return i;
    }

    protected void resetFrame() {
    }

    public GifImage(URL url) throws Throwable {
        InputStream inputStreamOpenStream;
        this.block = new byte[256];
        this.blockSize = 0;
        this.dispose = 0;
        this.transparency = false;
        this.delay = 0;
        this.frames = new ArrayList<>();
        this.fromUrl = url;
        try {
            inputStreamOpenStream = url.openStream();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStreamOpenStream.read(bArr);
                    if (i != -1) {
                        byteArrayOutputStream.write(bArr, 0, i);
                    } else {
                        inputStreamOpenStream.close();
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                        try {
                            byteArrayOutputStream.flush();
                            byteArrayOutputStream.close();
                            process(byteArrayInputStream);
                            byteArrayInputStream.close();
                            return;
                        } catch (Throwable th) {
                            th = th;
                            inputStreamOpenStream = byteArrayInputStream;
                        }
                    }
                    if (inputStreamOpenStream != null) {
                        inputStreamOpenStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamOpenStream = null;
        }
    }

    public GifImage(String str) throws IOException {
        this(Utilities.toURL(str));
    }

    public GifImage(byte[] bArr) throws Throwable {
        this.block = new byte[256];
        this.blockSize = 0;
        this.dispose = 0;
        this.transparency = false;
        this.delay = 0;
        this.frames = new ArrayList<>();
        this.fromData = bArr;
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArr);
            try {
                process(byteArrayInputStream2);
                byteArrayInputStream2.close();
            } catch (Throwable th) {
                th = th;
                byteArrayInputStream = byteArrayInputStream2;
                if (byteArrayInputStream != null) {
                    byteArrayInputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public GifImage(InputStream inputStream) throws IOException {
        this.block = new byte[256];
        this.blockSize = 0;
        this.dispose = 0;
        this.transparency = false;
        this.delay = 0;
        this.frames = new ArrayList<>();
        process(inputStream);
    }

    public int getFrameCount() {
        return this.frames.size();
    }

    public Image getImage(int i) {
        return this.frames.get(i - 1).image;
    }

    public int[] getFramePosition(int i) {
        GifFrame gifFrame = this.frames.get(i - 1);
        return new int[]{gifFrame.f446ix, gifFrame.f447iy};
    }

    public int[] getLogicalScreen() {
        return new int[]{this.width, this.height};
    }

    void process(InputStream inputStream) throws IOException {
        this.f442in = new DataInputStream(new BufferedInputStream(inputStream));
        readHeader();
        readContents();
        if (this.frames.isEmpty()) {
            throw new IOException(MessageLocalization.getComposedMessage("the.file.does.not.contain.any.valid.image", new Object[0]));
        }
    }

    protected void readHeader() throws IOException {
        StringBuilder sb = new StringBuilder("");
        for (int i = 0; i < 6; i++) {
            sb.append((char) this.f442in.read());
        }
        if (!sb.toString().startsWith("GIF8")) {
            throw new IOException(MessageLocalization.getComposedMessage("gif.signature.nor.found", new Object[0]));
        }
        readLSD();
        if (this.gctFlag) {
            this.m_global_table = readColorTable(this.m_gbpc);
        }
    }

    protected void readLSD() throws IOException {
        this.width = readShort();
        this.height = readShort();
        int i = this.f442in.read();
        this.gctFlag = (i & 128) != 0;
        this.m_gbpc = (i & 7) + 1;
        this.bgIndex = this.f442in.read();
        this.pixelAspect = this.f442in.read();
    }

    protected int readShort() throws IOException {
        return this.f442in.read() | (this.f442in.read() << 8);
    }

    protected int readBlock() throws IOException {
        int i = this.f442in.read();
        this.blockSize = i;
        if (i <= 0) {
            this.blockSize = 0;
            return 0;
        }
        int i2 = this.f442in.read(this.block, 0, i);
        this.blockSize = i2;
        return i2;
    }

    protected byte[] readColorTable(int i) throws IOException {
        int i2 = (1 << i) * 3;
        byte[] bArr = new byte[(1 << newBpc(i)) * 3];
        this.f442in.readFully(bArr, 0, i2);
        return bArr;
    }

    protected void readContents() throws IOException {
        boolean z = false;
        while (!z) {
            int i = this.f442in.read();
            if (i == 33) {
                int i2 = this.f442in.read();
                if (i2 == 249) {
                    readGraphicControlExt();
                } else if (i2 == 255) {
                    readBlock();
                    skip();
                } else {
                    skip();
                }
            } else if (i != 44) {
                z = true;
            } else {
                readImage();
            }
        }
    }

    protected void readImage() throws IOException {
        this.f444ix = readShort();
        this.f445iy = readShort();
        this.f443iw = readShort();
        this.f441ih = readShort();
        int i = this.f442in.read();
        this.lctFlag = (i & 128) != 0;
        this.interlace = (i & 64) != 0;
        int i2 = i & 7;
        this.lctSize = 2 << i2;
        this.m_bpc = newBpc(this.m_gbpc);
        if (this.lctFlag) {
            int i3 = i2 + 1;
            this.m_curr_table = readColorTable(i3);
            this.m_bpc = newBpc(i3);
        } else {
            this.m_curr_table = this.m_global_table;
        }
        if (this.transparency && this.transIndex >= this.m_curr_table.length / 3) {
            this.transparency = false;
        }
        if (this.transparency && this.m_bpc == 1) {
            byte[] bArr = new byte[12];
            System.arraycopy(this.m_curr_table, 0, bArr, 0, 6);
            this.m_curr_table = bArr;
            this.m_bpc = 2;
        }
        if (!decodeImageData()) {
            skip();
        }
        try {
            ImgRaw imgRaw = new ImgRaw(this.f443iw, this.f441ih, 1, this.m_bpc, this.m_out);
            PdfArray pdfArray = new PdfArray();
            pdfArray.add(PdfName.INDEXED);
            pdfArray.add(PdfName.DEVICERGB);
            pdfArray.add(new PdfNumber((this.m_curr_table.length / 3) - 1));
            pdfArray.add(new PdfString(this.m_curr_table));
            PdfDictionary pdfDictionary = new PdfDictionary();
            pdfDictionary.put(PdfName.COLORSPACE, pdfArray);
            imgRaw.setAdditional(pdfDictionary);
            if (this.transparency) {
                int i4 = this.transIndex;
                imgRaw.setTransparency(new int[]{i4, i4});
            }
            imgRaw.setOriginalType(3);
            imgRaw.setOriginalData(this.fromData);
            imgRaw.setUrl(this.fromUrl);
            GifFrame gifFrame = new GifFrame();
            gifFrame.image = imgRaw;
            gifFrame.f446ix = this.f444ix;
            gifFrame.f447iy = this.f445iy;
            this.frames.add(gifFrame);
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v24, types: [short] */
    /* JADX WARN: Type inference failed for: r1v26 */
    protected boolean decodeImageData() throws IOException {
        int i;
        int i2;
        int i3;
        short s;
        int i4 = this.f443iw;
        int i5 = this.f441ih;
        int i6 = i4 * i5;
        if (this.prefix == null) {
            this.prefix = new short[4096];
        }
        if (this.suffix == null) {
            this.suffix = new byte[4096];
        }
        if (this.pixelStack == null) {
            this.pixelStack = new byte[FragmentTransaction.TRANSIT_FRAGMENT_OPEN];
        }
        int i7 = ((i4 * this.m_bpc) + 7) / 8;
        this.m_line_stride = i7;
        this.m_out = new byte[i7 * i5];
        boolean z = true;
        int i8 = this.interlace ? 8 : 1;
        int i9 = this.f442in.read();
        int i10 = 1 << i9;
        int i11 = i10 + 1;
        int i12 = i10 + 2;
        int i13 = i9 + 1;
        int i14 = (1 << i13) - 1;
        for (int i15 = 0; i15 < i10; i15++) {
            this.prefix[i15] = 0;
            this.suffix[i15] = (byte) i15;
        }
        int i16 = i13;
        int i17 = 1;
        int i18 = i14;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int block = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = -1;
        int i28 = i12;
        while (i19 < i6) {
            if (i20 != 0) {
                int i29 = i24;
                i6 = i6;
                i = i29;
            } else if (i21 < i16) {
                if (block == 0) {
                    block = readBlock();
                    if (block <= 0) {
                        return z;
                    }
                    i23 = 0;
                }
                i22 += (this.block[i23] & UByte.MAX_VALUE) << i21;
                i21 += 8;
                i23++;
                block--;
            } else {
                int i30 = i22 & i18;
                i22 >>= i16;
                i21 -= i16;
                if (i30 > i28 || i30 == i11) {
                    break;
                }
                if (i30 == i10) {
                    i16 = i13;
                    i28 = i12;
                    i18 = i14;
                    i27 = -1;
                } else if (i27 == -1) {
                    this.pixelStack[i20] = this.suffix[i30];
                    i27 = i30;
                    i24 = i27;
                    i20++;
                    i13 = i13;
                } else {
                    if (i30 == i28) {
                        i3 = i30;
                        this.pixelStack[i20] = (byte) i24;
                        s = i27;
                        i20++;
                    } else {
                        i3 = i30;
                        s = i3;
                    }
                    while (s > i10) {
                        this.pixelStack[i20] = this.suffix[s];
                        s = this.prefix[s];
                        i20++;
                        i6 = i6;
                    }
                    i6 = i6;
                    byte[] bArr = this.suffix;
                    i = bArr[s] & UByte.MAX_VALUE;
                    if (i28 >= 4096) {
                        break;
                    }
                    int i31 = i20 + 1;
                    byte b = (byte) i;
                    this.pixelStack[i20] = b;
                    this.prefix[i28] = (short) i27;
                    bArr[i28] = b;
                    i28++;
                    if ((i28 & i18) == 0 && i28 < 4096) {
                        i16++;
                        i18 += i28;
                    }
                    i20 = i31;
                    i27 = i3;
                }
                z = true;
            }
            i20--;
            i19++;
            int i32 = i25;
            int i33 = i26;
            setPixel(i33, i32, this.pixelStack[i20]);
            int i34 = i33 + 1;
            if (i34 >= this.f443iw) {
                int i35 = i32 + i8;
                int i36 = this.f441ih;
                if (i35 < i36) {
                    i25 = i35;
                    z = true;
                } else if (this.interlace) {
                    do {
                        int i37 = i17 + 1;
                        i2 = 4;
                        if (i37 != 2) {
                            if (i37 == 3) {
                                i8 = 4;
                                i2 = 2;
                            } else if (i37 != 4) {
                                i2 = this.f441ih - 1;
                                i8 = 0;
                            } else {
                                i8 = 2;
                                i2 = 1;
                            }
                        }
                        i17 = i37;
                    } while (i2 >= this.f441ih);
                    i25 = i2;
                    z = true;
                } else {
                    i25 = i36 - 1;
                    z = true;
                    i8 = 0;
                }
                i26 = 0;
            } else {
                i26 = i34;
                i25 = i32;
                i6 = i6;
                i10 = i10;
                z = true;
            }
            i24 = i;
            i13 = i13;
        }
        return false;
    }

    protected void setPixel(int i, int i2, int i3) {
        int i4 = this.m_bpc;
        if (i4 == 8) {
            this.m_out[i + (this.f443iw * i2)] = (byte) i3;
        } else {
            int i5 = (this.m_line_stride * i2) + (i / (8 / i4));
            byte[] bArr = this.m_out;
            bArr[i5] = (byte) ((i3 << ((8 - ((i % (8 / i4)) * i4)) - i4)) | bArr[i5]);
        }
    }

    protected void readGraphicControlExt() throws IOException {
        this.f442in.read();
        int i = this.f442in.read();
        int i2 = (i & 28) >> 2;
        this.dispose = i2;
        if (i2 == 0) {
            this.dispose = 1;
        }
        this.transparency = (i & 1) != 0;
        this.delay = readShort() * 10;
        this.transIndex = this.f442in.read();
        this.f442in.read();
    }

    protected void skip() throws IOException {
        do {
            readBlock();
        } while (this.blockSize > 0);
    }

    static class GifFrame {
        Image image;

        /* JADX INFO: renamed from: ix */
        int f446ix;

        /* JADX INFO: renamed from: iy */
        int f447iy;

        GifFrame() {
        }
    }
}
