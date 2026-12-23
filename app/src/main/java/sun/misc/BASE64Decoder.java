package sun.misc;

import com.itextpdf.text.pdf.Barcode128;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PushbackInputStream;
import kotlin.UByte;
import okio.Utf8;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.p028ts.PsExtractor;

/* JADX INFO: loaded from: classes3.dex */
public class BASE64Decoder extends CharacterDecoder {
    private static final char[] pem_array = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', Matrix.MATRIX_TYPE_RANDOM_LT, 'M', 'N', 'O', 'P', 'Q', Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'S', 'T', Matrix.MATRIX_TYPE_RANDOM_UT, 'V', 'W', 'X', 'Y', Matrix.MATRIX_TYPE_ZERO, 'a', 'b', Barcode128.CODE_AB_TO_C, Barcode128.CODE_AC_TO_B, Barcode128.CODE_BC_TO_A, Barcode128.FNC1_INDEX, Barcode128.START_A, Barcode128.START_B, Barcode128.START_C, 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', PdfWriter.VERSION_1_2, PdfWriter.VERSION_1_3, PdfWriter.VERSION_1_4, PdfWriter.VERSION_1_5, PdfWriter.VERSION_1_6, PdfWriter.VERSION_1_7, '8', '9', '+', '/'};
    private static final byte[] pem_convert_array = new byte[256];
    byte[] decode_buffer = new byte[4];

    @Override // sun.misc.CharacterDecoder
    protected int bytesPerAtom() {
        return 4;
    }

    @Override // sun.misc.CharacterDecoder
    protected int bytesPerLine() {
        return 72;
    }

    static {
        int i = 0;
        for (int i2 = 0; i2 < 255; i2++) {
            pem_convert_array[i2] = -1;
        }
        while (true) {
            char[] cArr = pem_array;
            if (i >= cArr.length) {
                return;
            }
            pem_convert_array[cArr[i]] = (byte) i;
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    @Override // sun.misc.CharacterDecoder
    protected void decodeAtom(PushbackInputStream pushbackInputStream, OutputStream outputStream, int i) throws IOException {
        byte b;
        byte b2;
        byte b3;
        byte b4;
        if (i < 2) {
            throw new CEFormatException("BASE64Decoder: Not enough bytes for an atom.");
        }
        while (true) {
            int i2 = pushbackInputStream.read();
            byte b5 = -1;
            if (i2 == -1) {
                throw new CEStreamExhausted();
            }
            if (i2 != 10 && i2 != 13) {
                byte[] bArr = this.decode_buffer;
                bArr[0] = (byte) i2;
                if (readFully(pushbackInputStream, bArr, 1, i - 1) == -1) {
                    throw new CEStreamExhausted();
                }
                if (i > 3 && this.decode_buffer[3] == 61) {
                    i = 3;
                }
                if (i > 2 && this.decode_buffer[2] == 61) {
                    i = 2;
                }
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            b3 = -1;
                            b4 = -1;
                            b2 = -1;
                        } else {
                            b5 = pem_convert_array[this.decode_buffer[3] & UByte.MAX_VALUE];
                        }
                        if (i != 2) {
                            outputStream.write((byte) (((b2 >>> 4) & 3) | ((b5 << 2) & 252)));
                            return;
                        } else if (i != 3) {
                            outputStream.write((byte) (((b5 << 2) & 252) | (3 & (b2 >>> 4))));
                            outputStream.write((byte) (((b2 << 4) & PsExtractor.VIDEO_STREAM_MASK) | ((b3 >>> 2) & 15)));
                            return;
                        } else {
                            if (i != 4) {
                                return;
                            }
                            outputStream.write((byte) (((b5 << 2) & 252) | ((b2 >>> 4) & 3)));
                            outputStream.write((byte) (((b2 << 4) & PsExtractor.VIDEO_STREAM_MASK) | ((b3 >>> 2) & 15)));
                            outputStream.write((byte) (((b3 << 6) & 192) | (b4 & Utf8.REPLACEMENT_BYTE)));
                            return;
                        }
                    }
                    b = b5;
                    b5 = pem_convert_array[this.decode_buffer[2] & UByte.MAX_VALUE];
                } else {
                    b = -1;
                }
                byte[] bArr2 = pem_convert_array;
                byte[] bArr3 = this.decode_buffer;
                b2 = bArr2[bArr3[1] & UByte.MAX_VALUE];
                byte b6 = b;
                b3 = b5;
                b5 = bArr2[bArr3[0] & UByte.MAX_VALUE];
                b4 = b6;
                if (i != 2) {
                    outputStream.write((byte) (((b2 >>> 4) & 3) | ((b5 << 2) & 252)));
                    return;
                } else if (i != 3) {
                    outputStream.write((byte) (((b5 << 2) & 252) | (3 & (b2 >>> 4))));
                    outputStream.write((byte) (((b2 << 4) & PsExtractor.VIDEO_STREAM_MASK) | ((b3 >>> 2) & 15)));
                    return;
                } else {
                    if (i != 4) {
                        return;
                    }
                    outputStream.write((byte) (((b5 << 2) & 252) | ((b2 >>> 4) & 3)));
                    outputStream.write((byte) (((b2 << 4) & PsExtractor.VIDEO_STREAM_MASK) | ((b3 >>> 2) & 15)));
                    outputStream.write((byte) (((b3 << 6) & 192) | (b4 & Utf8.REPLACEMENT_BYTE)));
                    return;
                }
            }
        }
    }
}
