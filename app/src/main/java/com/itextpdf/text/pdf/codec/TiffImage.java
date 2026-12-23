package com.itextpdf.text.pdf.codec;

import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.Image;
import com.itextpdf.text.ImgRaw;
import com.itextpdf.text.Jpeg;
import com.itextpdf.text.error_messages.MessageLocalization;
import com.itextpdf.text.exceptions.InvalidImageException;
import com.itextpdf.text.pdf.ICC_Profile;
import com.itextpdf.text.pdf.PdfArray;
import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfNumber;
import com.itextpdf.text.pdf.PdfString;
import com.itextpdf.text.pdf.RandomAccessFileOrArray;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public class TiffImage {
    public static int getNumberOfPages(RandomAccessFileOrArray randomAccessFileOrArray) {
        try {
            return TIFFDirectory.getNumDirectories(randomAccessFileOrArray);
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    static int getDpi(TIFFField tIFFField, int i) {
        double d;
        if (tIFFField == null) {
            return 0;
        }
        long[] asRational = tIFFField.getAsRational(0);
        float f = asRational[0] / asRational[1];
        if (i == 1 || i == 2) {
            d = f;
        } else {
            if (i != 3) {
                return 0;
            }
            d = ((double) f) * 2.54d;
        }
        return (int) (d + 0.5d);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:97:0x017b A[Catch: Exception -> 0x0337, TryCatch #2 {Exception -> 0x0337, blocks: (B:4:0x000a, B:6:0x0018, B:11:0x002d, B:13:0x0032, B:15:0x003d, B:31:0x0060, B:33:0x0076, B:35:0x007d, B:38:0x0095, B:42:0x00a1, B:44:0x00a9, B:51:0x00b8, B:53:0x00c8, B:55:0x00cb, B:57:0x00d1, B:62:0x00f4, B:64:0x00ff, B:66:0x010e, B:68:0x011a, B:101:0x0188, B:145:0x02f3, B:147:0x0304, B:149:0x0317, B:151:0x031b, B:153:0x0323, B:102:0x01b3, B:103:0x01c2, B:105:0x01c5, B:142:0x02b8, B:143:0x02be, B:117:0x021e, B:122:0x0226, B:123:0x022a, B:125:0x023a, B:130:0x0252, B:129:0x024f, B:135:0x0269, B:137:0x02a1, B:139:0x02a7, B:140:0x02a8, B:144:0x02d7, B:82:0x013d, B:84:0x0145, B:87:0x0153, B:89:0x015d, B:93:0x016e, B:95:0x0174, B:97:0x017b, B:60:0x00e1, B:155:0x0327, B:156:0x0336), top: B:167:0x000a, inners: #0, #1, #3 }] */
    public static Image getTiffImage(RandomAccessFileOrArray randomAccessFileOrArray, boolean z, int i, boolean z2) {
        float f;
        int i2;
        int i3;
        float f2;
        long asLong;
        long asLong2;
        int i4;
        int i5;
        int i6;
        float f3;
        float f4;
        Image image;
        float f5;
        int i7;
        float f6;
        if (i < 1) {
            throw new IllegalArgumentException(MessageLocalization.getComposedMessage("the.page.number.must.be.gt.eq.1", new Object[0]));
        }
        try {
            TIFFDirectory tIFFDirectory = new TIFFDirectory(randomAccessFileOrArray, i - 1);
            if (tIFFDirectory.isTagPresent(322)) {
                throw new IllegalArgumentException(MessageLocalization.getComposedMessage("tiles.are.not.supported", new Object[0]));
            }
            int fieldAsLong = (int) tIFFDirectory.getFieldAsLong(259);
            if (fieldAsLong != 2 && fieldAsLong != 3 && fieldAsLong != 4 && fieldAsLong != 32771) {
                return getTiffImageColor(tIFFDirectory, randomAccessFileOrArray);
            }
            if (tIFFDirectory.isTagPresent(274)) {
                int fieldAsLong2 = (int) tIFFDirectory.getFieldAsLong(274);
                if (fieldAsLong2 == 3 || fieldAsLong2 == 4) {
                    f6 = 3.1415927f;
                } else if (fieldAsLong2 == 5 || fieldAsLong2 == 8) {
                    f6 = 1.5707964f;
                } else if (fieldAsLong2 == 6 || fieldAsLong2 == 7) {
                    f6 = -1.5707964f;
                } else {
                    f = 0.0f;
                }
                f = f6;
            } else {
                f = 0.0f;
            }
            int fieldAsLong3 = (int) tIFFDirectory.getFieldAsLong(257);
            int fieldAsLong4 = (int) tIFFDirectory.getFieldAsLong(256);
            int fieldAsLong5 = tIFFDirectory.isTagPresent(TIFFConstants.TIFFTAG_RESOLUTIONUNIT) ? (int) tIFFDirectory.getFieldAsLong(TIFFConstants.TIFFTAG_RESOLUTIONUNIT) : 2;
            int dpi = getDpi(tIFFDirectory.getField(TIFFConstants.TIFFTAG_XRESOLUTION), fieldAsLong5);
            int dpi2 = getDpi(tIFFDirectory.getField(TIFFConstants.TIFFTAG_YRESOLUTION), fieldAsLong5);
            if (fieldAsLong5 == 1) {
                f2 = dpi2 != 0 ? dpi / dpi2 : 0.0f;
                i3 = 0;
                i2 = 0;
            } else {
                i2 = dpi2;
                i3 = dpi;
                f2 = 0.0f;
            }
            int fieldAsLong6 = tIFFDirectory.isTagPresent(278) ? (int) tIFFDirectory.getFieldAsLong(278) : fieldAsLong3;
            int i8 = (fieldAsLong6 <= 0 || fieldAsLong6 > fieldAsLong3) ? fieldAsLong3 : fieldAsLong6;
            long[] arrayLongShort = getArrayLongShort(tIFFDirectory, TIFFConstants.TIFFTAG_STRIPOFFSETS);
            long[] arrayLongShort2 = getArrayLongShort(tIFFDirectory, TIFFConstants.TIFFTAG_STRIPBYTECOUNTS);
            if ((arrayLongShort2 == null || (arrayLongShort2.length == 1 && (arrayLongShort2[0] == 0 || arrayLongShort2[0] + arrayLongShort[0] > randomAccessFileOrArray.length()))) && fieldAsLong3 == i8) {
                arrayLongShort2 = new long[]{randomAccessFileOrArray.length() - ((long) ((int) arrayLongShort[0]))};
            }
            long[] jArr = arrayLongShort2;
            TIFFField field = tIFFDirectory.getField(266);
            long asLong3 = field != null ? field.getAsLong(0) : 1L;
            int i9 = (asLong3 > 2L ? 1 : (asLong3 == 2L ? 0 : -1));
            int i10 = (tIFFDirectory.isTagPresent(262) && tIFFDirectory.getFieldAsLong(262) == 1) ? 1 : 0;
            if (fieldAsLong == 2) {
                i10 |= 10;
                asLong = 0;
                asLong2 = 0;
                i4 = 257;
            } else if (fieldAsLong == 3) {
                i10 |= 12;
                TIFFField field2 = tIFFDirectory.getField(TIFFConstants.TIFFTAG_GROUP3OPTIONS);
                if (field2 != null) {
                    asLong2 = field2.getAsLong(0);
                    int i11 = (asLong2 & 1) != 0 ? 258 : 257;
                    if ((asLong2 & 4) != 0) {
                        i10 |= 2;
                    }
                    i4 = i11;
                    asLong = 0;
                } else {
                    asLong = 0;
                    asLong2 = 0;
                    i4 = 257;
                }
            } else if (fieldAsLong == 4) {
                TIFFField field3 = tIFFDirectory.getField(TIFFConstants.TIFFTAG_GROUP4OPTIONS);
                if (field3 != null) {
                    asLong = field3.getAsLong(0);
                    asLong2 = 0;
                } else {
                    asLong = 0;
                    asLong2 = 0;
                }
                i4 = 256;
            } else if (fieldAsLong != 32771) {
                i4 = 0;
                asLong = 0;
                asLong2 = 0;
            } else {
                i10 |= 10;
                asLong = 0;
                asLong2 = 0;
                i4 = 257;
            }
            int i12 = i10;
            if (z2 && i8 == fieldAsLong3) {
                byte[] bArr = new byte[(int) jArr[0]];
                randomAccessFileOrArray.seek(arrayLongShort[0]);
                randomAccessFileOrArray.readFully(bArr);
                image = Image.getInstance(fieldAsLong4, fieldAsLong3, false, i4, i12, bArr);
                image.setInverted(true);
                f4 = f2;
                i5 = i3;
                i6 = i2;
                f3 = f;
            } else {
                CCITTG4Encoder cCITTG4Encoder = new CCITTG4Encoder(fieldAsLong4);
                float f7 = f2;
                int i13 = fieldAsLong3;
                long j = asLong2;
                int i14 = 0;
                while (i14 < arrayLongShort.length) {
                    int i15 = i3;
                    int i16 = fieldAsLong3;
                    byte[] bArr2 = new byte[(int) jArr[i14]];
                    int i17 = i2;
                    randomAccessFileOrArray.seek(arrayLongShort[i14]);
                    randomAccessFileOrArray.readFully(bArr2);
                    int iMin = Math.min(i8, i13);
                    TIFFFaxDecoder tIFFFaxDecoder = new TIFFFaxDecoder(asLong3, fieldAsLong4, iMin);
                    tIFFFaxDecoder.setRecoverFromImageError(z);
                    long j2 = asLong3;
                    byte[] bArr3 = new byte[((fieldAsLong4 + 7) / 8) * iMin];
                    if (fieldAsLong != 2) {
                        if (fieldAsLong == 3) {
                            try {
                                tIFFFaxDecoder.decode2D(bArr3, bArr2, 0, iMin, j);
                            } catch (RuntimeException e) {
                                j ^= 4;
                                try {
                                    tIFFFaxDecoder.decode2D(bArr3, bArr2, 0, iMin, j);
                                } catch (RuntimeException unused) {
                                    if (z == 0 || i8 == 1) {
                                        throw e;
                                    }
                                    byte[] bArr4 = new byte[(int) jArr[0]];
                                    randomAccessFileOrArray.seek(arrayLongShort[0]);
                                    randomAccessFileOrArray.readFully(bArr4);
                                    Image image2 = Image.getInstance(fieldAsLong4, i16, false, i4, i12, bArr4);
                                    image2.setInverted(true);
                                    image2.setDpi(i15, i17);
                                    image2.setXYRatio(f7);
                                    image2.setOriginalType(5);
                                    if (f != 0.0f) {
                                        image2.setInitialRotation(f);
                                    }
                                    return image2;
                                }
                            }
                            cCITTG4Encoder.fax4Encode(bArr3, iMin);
                        } else if (fieldAsLong != 4) {
                            if (fieldAsLong == 32771) {
                                i7 = 0;
                                f5 = f;
                            }
                            i13 -= i8;
                            i14++;
                            i2 = i17;
                            f7 = f7;
                            i3 = i15;
                            fieldAsLong3 = i16;
                            arrayLongShort = arrayLongShort;
                            asLong3 = j2;
                            int i18 = fieldAsLong;
                            f = f5;
                            fieldAsLong = i18;
                        } else {
                            try {
                                tIFFFaxDecoder.decodeT6(bArr3, bArr2, 0, iMin, asLong);
                            } catch (InvalidImageException e2) {
                                if (!z) {
                                    throw e2;
                                }
                            }
                            cCITTG4Encoder.fax4Encode(bArr3, iMin);
                        }
                        arrayLongShort = arrayLongShort;
                        f7 = f7;
                        i15 = i15;
                        i17 = i17;
                        float f8 = f;
                        fieldAsLong = fieldAsLong;
                        f5 = f8;
                        i13 -= i8;
                        i14++;
                        i2 = i17;
                        f7 = f7;
                        i3 = i15;
                        fieldAsLong3 = i16;
                        arrayLongShort = arrayLongShort;
                        asLong3 = j2;
                        int i19 = fieldAsLong;
                        f = f5;
                        fieldAsLong = i19;
                    } else {
                        f5 = f;
                        i7 = 0;
                    }
                    tIFFFaxDecoder.decode1D(bArr3, bArr2, i7, iMin);
                    cCITTG4Encoder.fax4Encode(bArr3, iMin);
                    i13 -= i8;
                    i14++;
                    i2 = i17;
                    f7 = f7;
                    i3 = i15;
                    fieldAsLong3 = i16;
                    arrayLongShort = arrayLongShort;
                    asLong3 = j2;
                    int i110 = fieldAsLong;
                    f = f5;
                    fieldAsLong = i110;
                }
                i5 = i3;
                i6 = i2;
                f3 = f;
                f4 = f7;
                image = Image.getInstance(fieldAsLong4, fieldAsLong3, false, 256, i12 & 1, cCITTG4Encoder.close());
            }
            image.setDpi(i5, i6);
            image.setXYRatio(f4);
            if (tIFFDirectory.isTagPresent(TIFFConstants.TIFFTAG_ICCPROFILE)) {
                try {
                    ICC_Profile iCC_Profile = ICC_Profile.getInstance(tIFFDirectory.getField(TIFFConstants.TIFFTAG_ICCPROFILE).getAsBytes());
                    if (iCC_Profile.getNumComponents() == 1) {
                        image.tagICC(iCC_Profile);
                    }
                } catch (RuntimeException unused2) {
                }
            }
            image.setOriginalType(5);
            if (f3 != 0.0f) {
                image.setInitialRotation(f3);
            }
            return image;
        } catch (Exception e3) {
            throw new ExceptionConverter(e3);
        }
    }

    public static Image getTiffImage(RandomAccessFileOrArray randomAccessFileOrArray, boolean z, int i) {
        return getTiffImage(randomAccessFileOrArray, z, i, false);
    }

    public static Image getTiffImage(RandomAccessFileOrArray randomAccessFileOrArray, int i) {
        return getTiffImage(randomAccessFileOrArray, i, false);
    }

    public static Image getTiffImage(RandomAccessFileOrArray randomAccessFileOrArray, int i, boolean z) {
        return getTiffImage(randomAccessFileOrArray, false, i, z);
    }

    /* JADX WARN: Code duplicated, block: B:135:0x0227 A[Catch: Exception -> 0x04c9, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x022f A[Catch: Exception -> 0x04c9, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0242 A[Catch: Exception -> 0x04c9, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0266 A[Catch: Exception -> 0x04c9, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0275  */
    /* JADX WARN: Code duplicated, block: B:145:0x0278 A[Catch: Exception -> 0x04c9, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x027c A[Catch: Exception -> 0x04c9, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0292 A[Catch: Exception -> 0x04c9, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:163:0x02db A[Catch: Exception -> 0x04c9, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:166:0x02e4 A[Catch: Exception -> 0x04c9, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:171:0x02f9 A[Catch: Exception -> 0x04c9, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x0313 A[Catch: Exception -> 0x04c9, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x0322  */
    /* JADX WARN: Code duplicated, block: B:176:0x0325 A[Catch: Exception -> 0x04c9, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x032b  */
    /* JADX WARN: Code duplicated, block: B:181:0x032e  */
    /* JADX WARN: Code duplicated, block: B:183:0x0332  */
    /* JADX WARN: Code duplicated, block: B:185:0x0337  */
    /* JADX WARN: Code duplicated, block: B:187:0x033c  */
    /* JADX WARN: Code duplicated, block: B:188:0x033d A[Catch: Exception -> 0x04c9, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x0344  */
    /* JADX WARN: Code duplicated, block: B:191:0x034e A[Catch: Exception -> 0x04c9, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x0356  */
    /* JADX WARN: Code duplicated, block: B:199:0x036a  */
    /* JADX WARN: Code duplicated, block: B:202:0x0370 A[Catch: Exception -> 0x04c9, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:204:0x0384 A[Catch: Exception -> 0x04c9, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:216:0x03b9 A[Catch: Exception -> 0x04c9, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:219:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:225:0x03ff A[Catch: RuntimeException -> 0x0402, Exception -> 0x04c9, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0402, blocks: (B:223:0x03eb, B:225:0x03ff), top: B:257:0x03eb }] */
    /* JADX WARN: Code duplicated, block: B:229:0x040a A[Catch: Exception -> 0x04c9, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:231:0x041f A[Catch: Exception -> 0x04c9, LOOP:0: B:230:0x041d->B:231:0x041f, LOOP_END, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:234:0x0443 A[Catch: Exception -> 0x04c9, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x0449 A[Catch: Exception -> 0x04c9, LOOP:1: B:233:0x0441->B:237:0x0449, LOOP_END, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:240:0x044f  */
    /* JADX WARN: Code duplicated, block: B:242:0x0452 A[Catch: Exception -> 0x04c9, LOOP:2: B:241:0x0450->B:242:0x0452, LOOP_END, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:246:0x04a2 A[Catch: Exception -> 0x04c9, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:249:0x04aa A[Catch: Exception -> 0x04c9, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:251:0x04b1 A[Catch: Exception -> 0x04c9, TRY_LEAVE, TryCatch #1 {Exception -> 0x04c9, blocks: (B:3:0x0006, B:12:0x0026, B:13:0x0032, B:14:0x0033, B:23:0x004b, B:24:0x0057, B:25:0x0058, B:27:0x0063, B:40:0x0084, B:42:0x008d, B:45:0x0098, B:46:0x00a5, B:47:0x00a6, B:49:0x00b4, B:51:0x00bb, B:53:0x00c3, B:60:0x00d7, B:61:0x00e2, B:62:0x00e3, B:64:0x00f9, B:66:0x0100, B:68:0x011c, B:73:0x0129, B:75:0x0131, B:80:0x013d, B:82:0x014b, B:84:0x014e, B:86:0x0157, B:116:0x01c3, B:119:0x01d0, B:125:0x01f5, B:135:0x0227, B:137:0x022f, B:139:0x0242, B:140:0x024c, B:217:0x03d3, B:221:0x03e0, B:223:0x03eb, B:225:0x03ff, B:227:0x0404, B:229:0x040a, B:231:0x041f, B:234:0x0443, B:242:0x0452, B:243:0x046e, B:237:0x0449, B:244:0x049c, B:246:0x04a2, B:249:0x04aa, B:251:0x04b1, B:141:0x0266, B:142:0x0274, B:145:0x0278, B:147:0x027c, B:149:0x0292, B:151:0x029d, B:153:0x02a4, B:155:0x02a9, B:157:0x02b1, B:159:0x02ba, B:160:0x02bc, B:161:0x02d3, B:163:0x02db, B:166:0x02e4, B:167:0x02f0, B:169:0x02f6, B:171:0x02f9, B:173:0x0313, B:176:0x0325, B:198:0x0364, B:205:0x0389, B:202:0x0370, B:204:0x0384, B:190:0x0347, B:188:0x033d, B:191:0x034e, B:215:0x03ac, B:216:0x03b9, B:127:0x0207, B:131:0x0214, B:97:0x0188, B:99:0x0190, B:111:0x01b3, B:112:0x01be, B:104:0x019d, B:105:0x01aa, B:89:0x0167), top: B:259:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:257:0x03eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x044c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x0447 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r3v11, types: [int] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v23, types: [int] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    protected static Image getTiffImageColor(TIFFDirectory tIFFDirectory, RandomAccessFileOrArray randomAccessFileOrArray) {
        float f;
        TIFFField field;
        int asInt;
        int i;
        int i2;
        TIFFLZWDecoder tIFFLZWDecoder;
        DeflaterOutputStream deflaterOutputStream;
        int i3;
        ByteArrayOutputStream byteArrayOutputStream;
        int i4;
        int i5;
        ByteArrayOutputStream byteArrayOutputStream2;
        DeflaterOutputStream deflaterOutputStream2;
        int i6;
        CCITTG4Encoder cCITTG4Encoder;
        int i7;
        DeflaterOutputStream deflaterOutputStream3;
        int i8;
        ?? r14;
        ?? r5;
        DeflaterOutputStream deflaterOutputStream4;
        int i9;
        ?? r6;
        byte[] bArr;
        int i10;
        int iMin;
        byte[] bArr2;
        CCITTG4Encoder cCITTG4Encoder2;
        DeflaterOutputStream deflaterOutputStream5;
        int i11;
        byte[] bArr3;
        TIFFField field2;
        Jpeg jpeg;
        byte[] asBytes;
        int length;
        int i12;
        ?? r7;
        Image image;
        ICC_Profile iCC_Profile;
        char[] asChars;
        int length2;
        byte[] bArr4;
        int length3;
        int i13;
        int i14;
        int i15;
        boolean z;
        int i16;
        Jpeg jpeg2;
        int length4;
        RandomAccessFileOrArray randomAccessFileOrArray2 = randomAccessFileOrArray;
        try {
            int fieldAsLong = (int) tIFFDirectory.getFieldAsLong(259);
            if (fieldAsLong != 1 && fieldAsLong != 32773 && fieldAsLong != 32946 && fieldAsLong != 5 && fieldAsLong != 6 && fieldAsLong != 7 && fieldAsLong != 8) {
                throw new IllegalArgumentException(MessageLocalization.getComposedMessage("the.compression.1.is.not.supported", fieldAsLong));
            }
            int fieldAsLong2 = (int) tIFFDirectory.getFieldAsLong(262);
            if (fieldAsLong2 != 0 && fieldAsLong2 != 1 && fieldAsLong2 != 2 && fieldAsLong2 != 3 && fieldAsLong2 != 5 && fieldAsLong != 6 && fieldAsLong != 7) {
                throw new IllegalArgumentException(MessageLocalization.getComposedMessage("the.photometric.1.is.not.supported", fieldAsLong2));
            }
            if (tIFFDirectory.isTagPresent(274)) {
                int fieldAsLong3 = (int) tIFFDirectory.getFieldAsLong(274);
                if (fieldAsLong3 == 3 || fieldAsLong3 == 4) {
                    f = 3.1415927f;
                } else if (fieldAsLong3 == 5 || fieldAsLong3 == 8) {
                    f = 1.5707964f;
                } else if (fieldAsLong3 == 6 || fieldAsLong3 == 7) {
                    f = -1.5707964f;
                } else {
                    f = 0.0f;
                }
            } else {
                f = 0.0f;
            }
            if (tIFFDirectory.isTagPresent(TIFFConstants.TIFFTAG_PLANARCONFIG) && tIFFDirectory.getFieldAsLong(TIFFConstants.TIFFTAG_PLANARCONFIG) == 2) {
                throw new IllegalArgumentException(MessageLocalization.getComposedMessage("planar.images.are.not.supported", new Object[0]));
            }
            ?? IsTagPresent = tIFFDirectory.isTagPresent(TIFFConstants.TIFFTAG_EXTRASAMPLES);
            int fieldAsLong4 = tIFFDirectory.isTagPresent(277) ? (int) tIFFDirectory.getFieldAsLong(277) : 1;
            int fieldAsLong5 = tIFFDirectory.isTagPresent(258) ? (int) tIFFDirectory.getFieldAsLong(258) : 1;
            if (fieldAsLong5 != 1 && fieldAsLong5 != 2 && fieldAsLong5 != 4 && fieldAsLong5 != 8) {
                throw new IllegalArgumentException(MessageLocalization.getComposedMessage("bits.per.sample.1.is.not.supported", fieldAsLong5));
            }
            int fieldAsLong6 = (int) tIFFDirectory.getFieldAsLong(257);
            int fieldAsLong7 = (int) tIFFDirectory.getFieldAsLong(256);
            int fieldAsLong8 = tIFFDirectory.isTagPresent(TIFFConstants.TIFFTAG_RESOLUTIONUNIT) ? (int) tIFFDirectory.getFieldAsLong(TIFFConstants.TIFFTAG_RESOLUTIONUNIT) : 2;
            int dpi = getDpi(tIFFDirectory.getField(TIFFConstants.TIFFTAG_XRESOLUTION), fieldAsLong8);
            int dpi2 = getDpi(tIFFDirectory.getField(TIFFConstants.TIFFTAG_YRESOLUTION), fieldAsLong8);
            TIFFField field3 = tIFFDirectory.getField(266);
            boolean z2 = (field3 != null ? field3.getAsInt(0) : 1) == 2;
            int fieldAsLong9 = tIFFDirectory.isTagPresent(278) ? (int) tIFFDirectory.getFieldAsLong(278) : fieldAsLong6;
            if (fieldAsLong9 <= 0 || fieldAsLong9 > fieldAsLong6) {
                fieldAsLong9 = fieldAsLong6;
            }
            long[] arrayLongShort = getArrayLongShort(tIFFDirectory, TIFFConstants.TIFFTAG_STRIPOFFSETS);
            long[] arrayLongShort2 = getArrayLongShort(tIFFDirectory, TIFFConstants.TIFFTAG_STRIPBYTECOUNTS);
            if ((arrayLongShort2 == null || (arrayLongShort2.length == 1 && (arrayLongShort2[0] == 0 || arrayLongShort2[0] + arrayLongShort[0] > randomAccessFileOrArray.length()))) && fieldAsLong6 == fieldAsLong9) {
                arrayLongShort2 = new long[]{randomAccessFileOrArray.length() - ((long) ((int) arrayLongShort[0]))};
            }
            long[] jArr = arrayLongShort2;
            if ((fieldAsLong == 5 || fieldAsLong == 32946 || fieldAsLong == 8) && (field = tIFFDirectory.getField(TIFFConstants.TIFFTAG_PREDICTOR)) != null) {
                asInt = field.getAsInt(0);
                if (asInt == 1) {
                    i = 2;
                } else {
                    if (asInt != 2) {
                        throw new RuntimeException(MessageLocalization.getComposedMessage("illegal.value.for.predictor.in.tiff.file", new Object[0]));
                    }
                    i = 2;
                }
                if (asInt == i && fieldAsLong5 != 8) {
                    throw new RuntimeException(MessageLocalization.getComposedMessage("1.bit.samples.are.not.supported.for.horizontal.differencing.predictor", fieldAsLong5));
                }
            } else {
                asInt = 1;
            }
            if (fieldAsLong == 5) {
                i2 = fieldAsLong4;
                tIFFLZWDecoder = new TIFFLZWDecoder(fieldAsLong7, asInt, i2);
            } else {
                i2 = fieldAsLong4;
                tIFFLZWDecoder = null;
            }
            if (IsTagPresent > 0) {
                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream3);
                byteArrayOutputStream = byteArrayOutputStream3;
                i3 = 1;
            } else {
                deflaterOutputStream = null;
                i3 = 1;
                byteArrayOutputStream = null;
            }
            if (fieldAsLong5 == i3 && i2 == i3) {
                i4 = fieldAsLong2;
                i5 = dpi;
                if (i4 != 3) {
                    cCITTG4Encoder = new CCITTG4Encoder(fieldAsLong7);
                    deflaterOutputStream = deflaterOutputStream;
                    deflaterOutputStream2 = null;
                    i6 = 6;
                    byteArrayOutputStream2 = null;
                }
                if (fieldAsLong == i6) {
                    if (tIFFDirectory.isTagPresent(513)) {
                        throw new IOException(MessageLocalization.getComposedMessage("missing.tag.s.for.ojpeg.compression", new Object[0]));
                    }
                    int fieldAsLong10 = (int) tIFFDirectory.getFieldAsLong(513);
                    length4 = ((int) randomAccessFileOrArray.length()) - fieldAsLong10;
                    if (tIFFDirectory.isTagPresent(514)) {
                        length4 = ((int) tIFFDirectory.getFieldAsLong(514)) + ((int) jArr[0]);
                    }
                    byte[] bArr5 = new byte[Math.min(length4, ((int) randomAccessFileOrArray.length()) - fieldAsLong10)];
                    randomAccessFileOrArray2.seek(fieldAsLong10);
                    randomAccessFileOrArray2.readFully(bArr5);
                    jpeg2 = new Jpeg(bArr5);
                } else {
                    if (fieldAsLong == 7) {
                        if (jArr.length <= 1) {
                            throw new IOException(MessageLocalization.getComposedMessage("compression.jpeg.is.only.supported.with.a.single.strip.this.image.has.1.strips", jArr.length));
                        }
                        i11 = (int) jArr[0];
                        bArr3 = new byte[i11];
                        randomAccessFileOrArray2.seek(arrayLongShort[0]);
                        randomAccessFileOrArray2.readFully(bArr3);
                        field2 = tIFFDirectory.getField(TIFFConstants.TIFFTAG_JPEGTABLES);
                        if (field2 != null) {
                            asBytes = field2.getAsBytes();
                            length = asBytes.length;
                            if (asBytes[0] == -1 || asBytes[1] != -40) {
                                i12 = 0;
                            } else {
                                length -= 2;
                                i12 = 2;
                            }
                            if (asBytes[asBytes.length - 2] == -1 && asBytes[asBytes.length - 1] == -39) {
                                length -= 2;
                            }
                            byte[] bArr6 = new byte[length];
                            System.arraycopy(asBytes, i12, bArr6, 0, length);
                            byte[] bArr7 = new byte[i11 + length];
                            System.arraycopy(bArr3, 0, bArr7, 0, 2);
                            System.arraycopy(bArr6, 0, bArr7, 2, length);
                            System.arraycopy(bArr3, 2, bArr7, length + 2, i11 - 2);
                            bArr3 = bArr7;
                        }
                        jpeg = new Jpeg(bArr3);
                        if (i4 == 2) {
                            jpeg.setColorTransform(0);
                            jpeg2 = jpeg;
                        } else {
                            jpeg2 = jpeg;
                        }
                    } else {
                        i7 = 0;
                        deflaterOutputStream3 = deflaterOutputStream2;
                        i8 = fieldAsLong6;
                        r14 = IsTagPresent;
                        while (i7 < arrayLongShort.length) {
                            i9 = i4;
                            r6 = r14;
                            bArr = new byte[(int) jArr[i7]];
                            CCITTG4Encoder cCITTG4Encoder3 = cCITTG4Encoder;
                            i10 = asInt;
                            randomAccessFileOrArray2.seek(arrayLongShort[i7]);
                            randomAccessFileOrArray2.readFully(bArr);
                            iMin = Math.min(fieldAsLong9, i8);
                            if (fieldAsLong != 1) {
                                bArr2 = new byte[((((fieldAsLong7 * fieldAsLong5) * i2) + 7) / 8) * iMin];
                            } else {
                                bArr2 = null;
                            }
                            if (z2) {
                                TIFFFaxDecoder.reverseBits(bArr);
                            }
                            if (fieldAsLong != 1) {
                                bArr2 = bArr;
                            } else if (fieldAsLong != 5) {
                                if (fieldAsLong == 8) {
                                    if (fieldAsLong != 32773) {
                                        decodePackbits(bArr, bArr2);
                                    } else if (fieldAsLong != 32946) {
                                    }
                                }
                                inflate(bArr, bArr2);
                                applyPredictor(bArr2, i10, fieldAsLong7, iMin, i2);
                            } else {
                                tIFFLZWDecoder.decode(bArr, bArr2, iMin);
                            }
                            if (fieldAsLong5 == 1 || i2 != 1) {
                                i4 = i9;
                            } else {
                                i4 = i9;
                                if (i4 != 3) {
                                    cCITTG4Encoder2 = cCITTG4Encoder3;
                                    cCITTG4Encoder2.fax4Encode(bArr2, iMin);
                                }
                                deflaterOutputStream5 = deflaterOutputStream3;
                                i8 -= fieldAsLong9;
                                i7++;
                                deflaterOutputStream3 = deflaterOutputStream5;
                                asInt = i10;
                                cCITTG4Encoder = cCITTG4Encoder2;
                                r14 = r6 == true ? 1 : 0;
                                randomAccessFileOrArray2 = randomAccessFileOrArray;
                            }
                            cCITTG4Encoder2 = cCITTG4Encoder3;
                            if (r6 > 0) {
                                ProcessExtraSamples(deflaterOutputStream3, deflaterOutputStream, bArr2, i2, fieldAsLong5, fieldAsLong7, iMin);
                                deflaterOutputStream5 = deflaterOutputStream3;
                            } else {
                                deflaterOutputStream5 = deflaterOutputStream3;
                                deflaterOutputStream5.write(bArr2);
                            }
                            i8 -= fieldAsLong9;
                            i7++;
                            deflaterOutputStream3 = deflaterOutputStream5;
                            asInt = i10;
                            cCITTG4Encoder = cCITTG4Encoder2;
                            r14 = r6 == true ? 1 : 0;
                            randomAccessFileOrArray2 = randomAccessFileOrArray;
                        }
                        CCITTG4Encoder cCITTG4Encoder4 = cCITTG4Encoder;
                        r5 = r14;
                        deflaterOutputStream4 = deflaterOutputStream3;
                        if (fieldAsLong5 != 1 && i2 == 1 && i4 != 3) {
                            image = Image.getInstance(fieldAsLong7, fieldAsLong6, false, 256, i4 == 1 ? 1 : 0, cCITTG4Encoder4.close());
                            r7 = r5;
                        } else {
                            deflaterOutputStream4.close();
                            ImgRaw imgRaw = new ImgRaw(fieldAsLong7, fieldAsLong6, i2 - (r5 == true ? 1 : 0), fieldAsLong5, byteArrayOutputStream2.toByteArray());
                            imgRaw.setDeflated(true);
                            image = imgRaw;
                            r7 = r5;
                        }
                    }
                    image.setDpi(i5, dpi2);
                    if (fieldAsLong != 6 && fieldAsLong != 7) {
                        if (tIFFDirectory.isTagPresent(TIFFConstants.TIFFTAG_ICCPROFILE)) {
                            try {
                                iCC_Profile = ICC_Profile.getInstance(tIFFDirectory.getField(TIFFConstants.TIFFTAG_ICCPROFILE).getAsBytes());
                                if (i2 - r7 == iCC_Profile.getNumComponents()) {
                                    image.tagICC(iCC_Profile);
                                }
                            } catch (RuntimeException unused) {
                            }
                        }
                        if (tIFFDirectory.isTagPresent(320)) {
                            asChars = tIFFDirectory.getField(320).getAsChars();
                            length2 = asChars.length;
                            bArr4 = new byte[length2];
                            length3 = asChars.length / 3;
                            i13 = length3 * 2;
                            for (i14 = 0; i14 < length3; i14++) {
                                int i17 = i14 * 3;
                                bArr4[i17] = (byte) (asChars[i14] >>> '\b');
                                bArr4[i17 + 1] = (byte) (asChars[i14 + length3] >>> '\b');
                                bArr4[i17 + 2] = (byte) (asChars[i14 + i13] >>> '\b');
                            }
                            i15 = 0;
                            while (true) {
                                if (i15 < length2) {
                                    z = true;
                                    break;
                                }
                                if (bArr4[i15] != 0) {
                                    z = false;
                                    break;
                                }
                                i15++;
                            }
                            if (z) {
                                for (i16 = 0; i16 < length3; i16++) {
                                    int i18 = i16 * 3;
                                    bArr4[i18] = (byte) asChars[i16];
                                    bArr4[i18 + 1] = (byte) asChars[i16 + length3];
                                    bArr4[i18 + 2] = (byte) asChars[i16 + i13];
                                }
                            }
                            PdfArray pdfArray = new PdfArray();
                            pdfArray.add(PdfName.INDEXED);
                            pdfArray.add(PdfName.DEVICERGB);
                            pdfArray.add(new PdfNumber(length3 - 1));
                            pdfArray.add(new PdfString(bArr4));
                            PdfDictionary pdfDictionary = new PdfDictionary();
                            pdfDictionary.put(PdfName.COLORSPACE, pdfArray);
                            image.setAdditional(pdfDictionary);
                        }
                        image.setOriginalType(5);
                    }
                    if (i4 == 0) {
                        image.setInverted(true);
                    }
                    if (f != 0.0f) {
                        image.setInitialRotation(f);
                    }
                    if (r7 > 0) {
                        deflaterOutputStream.close();
                        Image image2 = Image.getInstance(fieldAsLong7, fieldAsLong6, 1, fieldAsLong5, byteArrayOutputStream.toByteArray());
                        image2.makeMask();
                        image2.setDeflated(true);
                        image.setImageMask(image2);
                    }
                    return image;
                }
                r7 = IsTagPresent == true ? 1 : 0;
                image = jpeg2;
                image.setDpi(i5, dpi2);
                if (fieldAsLong != 6) {
                    if (tIFFDirectory.isTagPresent(TIFFConstants.TIFFTAG_ICCPROFILE)) {
                        iCC_Profile = ICC_Profile.getInstance(tIFFDirectory.getField(TIFFConstants.TIFFTAG_ICCPROFILE).getAsBytes());
                        if (i2 - r7 == iCC_Profile.getNumComponents()) {
                            image.tagICC(iCC_Profile);
                        }
                    }
                    if (tIFFDirectory.isTagPresent(320)) {
                        asChars = tIFFDirectory.getField(320).getAsChars();
                        length2 = asChars.length;
                        bArr4 = new byte[length2];
                        length3 = asChars.length / 3;
                        i13 = length3 * 2;
                        while (i14 < length3) {
                            int i19 = i14 * 3;
                            bArr4[i19] = (byte) (asChars[i14] >>> '\b');
                            bArr4[i19 + 1] = (byte) (asChars[i14 + length3] >>> '\b');
                            bArr4[i19 + 2] = (byte) (asChars[i14 + i13] >>> '\b');
                        }
                        i15 = 0;
                        while (true) {
                            if (i15 < length2) {
                                z = true;
                                break;
                            }
                            if (bArr4[i15] != 0) {
                                z = false;
                                break;
                            }
                            i15++;
                        }
                        if (z) {
                            while (i16 < length3) {
                                int i110 = i16 * 3;
                                bArr4[i110] = (byte) asChars[i16];
                                bArr4[i110 + 1] = (byte) asChars[i16 + length3];
                                bArr4[i110 + 2] = (byte) asChars[i16 + i13];
                            }
                        }
                        PdfArray pdfArray2 = new PdfArray();
                        pdfArray2.add(PdfName.INDEXED);
                        pdfArray2.add(PdfName.DEVICERGB);
                        pdfArray2.add(new PdfNumber(length3 - 1));
                        pdfArray2.add(new PdfString(bArr4));
                        PdfDictionary pdfDictionary2 = new PdfDictionary();
                        pdfDictionary2.put(PdfName.COLORSPACE, pdfArray2);
                        image.setAdditional(pdfDictionary2);
                    }
                    image.setOriginalType(5);
                }
                if (i4 == 0) {
                    image.setInverted(true);
                }
                if (f != 0.0f) {
                    image.setInitialRotation(f);
                }
                if (r7 > 0) {
                    deflaterOutputStream.close();
                    Image image3 = Image.getInstance(fieldAsLong7, fieldAsLong6, 1, fieldAsLong5, byteArrayOutputStream.toByteArray());
                    image3.makeMask();
                    image3.setDeflated(true);
                    image.setImageMask(image3);
                }
                return image;
            }
            i4 = fieldAsLong2;
            i5 = dpi;
            byteArrayOutputStream2 = new ByteArrayOutputStream();
            deflaterOutputStream2 = (fieldAsLong == 6 || fieldAsLong == 7) ? null : new DeflaterOutputStream(byteArrayOutputStream2);
            i6 = 6;
            cCITTG4Encoder = null;
            if (fieldAsLong == i6) {
                if (tIFFDirectory.isTagPresent(513)) {
                    throw new IOException(MessageLocalization.getComposedMessage("missing.tag.s.for.ojpeg.compression", new Object[0]));
                }
                int fieldAsLong11 = (int) tIFFDirectory.getFieldAsLong(513);
                length4 = ((int) randomAccessFileOrArray.length()) - fieldAsLong11;
                if (tIFFDirectory.isTagPresent(514)) {
                    length4 = ((int) tIFFDirectory.getFieldAsLong(514)) + ((int) jArr[0]);
                }
                byte[] bArr8 = new byte[Math.min(length4, ((int) randomAccessFileOrArray.length()) - fieldAsLong11)];
                randomAccessFileOrArray2.seek(fieldAsLong11);
                randomAccessFileOrArray2.readFully(bArr8);
                jpeg2 = new Jpeg(bArr8);
            } else {
                if (fieldAsLong == 7) {
                    if (jArr.length <= 1) {
                        throw new IOException(MessageLocalization.getComposedMessage("compression.jpeg.is.only.supported.with.a.single.strip.this.image.has.1.strips", jArr.length));
                    }
                    i11 = (int) jArr[0];
                    bArr3 = new byte[i11];
                    randomAccessFileOrArray2.seek(arrayLongShort[0]);
                    randomAccessFileOrArray2.readFully(bArr3);
                    field2 = tIFFDirectory.getField(TIFFConstants.TIFFTAG_JPEGTABLES);
                    if (field2 != null) {
                        asBytes = field2.getAsBytes();
                        length = asBytes.length;
                        if (asBytes[0] == -1) {
                            i12 = 0;
                        } else {
                            i12 = 0;
                        }
                        if (asBytes[asBytes.length - 2] == -1) {
                            length -= 2;
                        }
                        byte[] bArr9 = new byte[length];
                        System.arraycopy(asBytes, i12, bArr9, 0, length);
                        byte[] bArr10 = new byte[i11 + length];
                        System.arraycopy(bArr3, 0, bArr10, 0, 2);
                        System.arraycopy(bArr9, 0, bArr10, 2, length);
                        System.arraycopy(bArr3, 2, bArr10, length + 2, i11 - 2);
                        bArr3 = bArr10;
                    }
                    jpeg = new Jpeg(bArr3);
                    if (i4 == 2) {
                        jpeg.setColorTransform(0);
                        jpeg2 = jpeg;
                    } else {
                        jpeg2 = jpeg;
                    }
                } else {
                    i7 = 0;
                    deflaterOutputStream3 = deflaterOutputStream2;
                    i8 = fieldAsLong6;
                    r14 = IsTagPresent;
                    while (i7 < arrayLongShort.length) {
                        i9 = i4;
                        r6 = r14;
                        bArr = new byte[(int) jArr[i7]];
                        CCITTG4Encoder cCITTG4Encoder5 = cCITTG4Encoder;
                        i10 = asInt;
                        randomAccessFileOrArray2.seek(arrayLongShort[i7]);
                        randomAccessFileOrArray2.readFully(bArr);
                        iMin = Math.min(fieldAsLong9, i8);
                        if (fieldAsLong != 1) {
                            bArr2 = new byte[((((fieldAsLong7 * fieldAsLong5) * i2) + 7) / 8) * iMin];
                        } else {
                            bArr2 = null;
                        }
                        if (z2) {
                            TIFFFaxDecoder.reverseBits(bArr);
                        }
                        if (fieldAsLong != 1) {
                            bArr2 = bArr;
                        } else if (fieldAsLong != 5) {
                            if (fieldAsLong == 8) {
                                if (fieldAsLong != 32773) {
                                    decodePackbits(bArr, bArr2);
                                } else if (fieldAsLong != 32946) {
                                }
                            }
                            inflate(bArr, bArr2);
                            applyPredictor(bArr2, i10, fieldAsLong7, iMin, i2);
                        } else {
                            tIFFLZWDecoder.decode(bArr, bArr2, iMin);
                        }
                        if (fieldAsLong5 == 1) {
                            i4 = i9;
                            cCITTG4Encoder2 = cCITTG4Encoder5;
                            if (r6 > 0) {
                                ProcessExtraSamples(deflaterOutputStream3, deflaterOutputStream, bArr2, i2, fieldAsLong5, fieldAsLong7, iMin);
                            } else {
                                deflaterOutputStream5 = deflaterOutputStream3;
                                deflaterOutputStream5.write(bArr2);
                            }
                            i8 -= fieldAsLong9;
                            i7++;
                            deflaterOutputStream3 = deflaterOutputStream5;
                            asInt = i10;
                            cCITTG4Encoder = cCITTG4Encoder2;
                            r14 = r6 == true ? 1 : 0;
                            randomAccessFileOrArray2 = randomAccessFileOrArray;
                        } else {
                            i4 = i9;
                            cCITTG4Encoder2 = cCITTG4Encoder5;
                            if (r6 > 0) {
                                ProcessExtraSamples(deflaterOutputStream3, deflaterOutputStream, bArr2, i2, fieldAsLong5, fieldAsLong7, iMin);
                            } else {
                                deflaterOutputStream5 = deflaterOutputStream3;
                                deflaterOutputStream5.write(bArr2);
                            }
                            i8 -= fieldAsLong9;
                            i7++;
                            deflaterOutputStream3 = deflaterOutputStream5;
                            asInt = i10;
                            cCITTG4Encoder = cCITTG4Encoder2;
                            r14 = r6 == true ? 1 : 0;
                            randomAccessFileOrArray2 = randomAccessFileOrArray;
                        }
                        deflaterOutputStream5 = deflaterOutputStream3;
                        i8 -= fieldAsLong9;
                        i7++;
                        deflaterOutputStream3 = deflaterOutputStream5;
                        asInt = i10;
                        cCITTG4Encoder = cCITTG4Encoder2;
                        r14 = r6 == true ? 1 : 0;
                        randomAccessFileOrArray2 = randomAccessFileOrArray;
                    }
                    CCITTG4Encoder cCITTG4Encoder6 = cCITTG4Encoder;
                    r5 = r14;
                    deflaterOutputStream4 = deflaterOutputStream3;
                    if (fieldAsLong5 != 1) {
                        deflaterOutputStream4.close();
                        ImgRaw imgRaw2 = new ImgRaw(fieldAsLong7, fieldAsLong6, i2 - (r5 == true ? 1 : 0), fieldAsLong5, byteArrayOutputStream2.toByteArray());
                        imgRaw2.setDeflated(true);
                        image = imgRaw2;
                        r7 = r5;
                    } else {
                        deflaterOutputStream4.close();
                        ImgRaw imgRaw3 = new ImgRaw(fieldAsLong7, fieldAsLong6, i2 - (r5 == true ? 1 : 0), fieldAsLong5, byteArrayOutputStream2.toByteArray());
                        imgRaw3.setDeflated(true);
                        image = imgRaw3;
                        r7 = r5;
                    }
                }
                image.setDpi(i5, dpi2);
                if (fieldAsLong != 6) {
                    if (tIFFDirectory.isTagPresent(TIFFConstants.TIFFTAG_ICCPROFILE)) {
                        iCC_Profile = ICC_Profile.getInstance(tIFFDirectory.getField(TIFFConstants.TIFFTAG_ICCPROFILE).getAsBytes());
                        if (i2 - r7 == iCC_Profile.getNumComponents()) {
                            image.tagICC(iCC_Profile);
                        }
                    }
                    if (tIFFDirectory.isTagPresent(320)) {
                        asChars = tIFFDirectory.getField(320).getAsChars();
                        length2 = asChars.length;
                        bArr4 = new byte[length2];
                        length3 = asChars.length / 3;
                        i13 = length3 * 2;
                        while (i14 < length3) {
                            int i111 = i14 * 3;
                            bArr4[i111] = (byte) (asChars[i14] >>> '\b');
                            bArr4[i111 + 1] = (byte) (asChars[i14 + length3] >>> '\b');
                            bArr4[i111 + 2] = (byte) (asChars[i14 + i13] >>> '\b');
                        }
                        i15 = 0;
                        while (true) {
                            if (i15 < length2) {
                                z = true;
                                break;
                            }
                            if (bArr4[i15] != 0) {
                                z = false;
                                break;
                            }
                            i15++;
                        }
                        if (z) {
                            while (i16 < length3) {
                                int i112 = i16 * 3;
                                bArr4[i112] = (byte) asChars[i16];
                                bArr4[i112 + 1] = (byte) asChars[i16 + length3];
                                bArr4[i112 + 2] = (byte) asChars[i16 + i13];
                            }
                        }
                        PdfArray pdfArray3 = new PdfArray();
                        pdfArray3.add(PdfName.INDEXED);
                        pdfArray3.add(PdfName.DEVICERGB);
                        pdfArray3.add(new PdfNumber(length3 - 1));
                        pdfArray3.add(new PdfString(bArr4));
                        PdfDictionary pdfDictionary3 = new PdfDictionary();
                        pdfDictionary3.put(PdfName.COLORSPACE, pdfArray3);
                        image.setAdditional(pdfDictionary3);
                    }
                    image.setOriginalType(5);
                }
                if (i4 == 0) {
                    image.setInverted(true);
                }
                if (f != 0.0f) {
                    image.setInitialRotation(f);
                }
                if (r7 > 0) {
                    deflaterOutputStream.close();
                    Image image4 = Image.getInstance(fieldAsLong7, fieldAsLong6, 1, fieldAsLong5, byteArrayOutputStream.toByteArray());
                    image4.makeMask();
                    image4.setDeflated(true);
                    image.setImageMask(image4);
                }
                return image;
            }
            r7 = IsTagPresent == true ? 1 : 0;
            image = jpeg2;
            image.setDpi(i5, dpi2);
            if (fieldAsLong != 6) {
                if (tIFFDirectory.isTagPresent(TIFFConstants.TIFFTAG_ICCPROFILE)) {
                    iCC_Profile = ICC_Profile.getInstance(tIFFDirectory.getField(TIFFConstants.TIFFTAG_ICCPROFILE).getAsBytes());
                    if (i2 - r7 == iCC_Profile.getNumComponents()) {
                        image.tagICC(iCC_Profile);
                    }
                }
                if (tIFFDirectory.isTagPresent(320)) {
                    asChars = tIFFDirectory.getField(320).getAsChars();
                    length2 = asChars.length;
                    bArr4 = new byte[length2];
                    length3 = asChars.length / 3;
                    i13 = length3 * 2;
                    while (i14 < length3) {
                        int i113 = i14 * 3;
                        bArr4[i113] = (byte) (asChars[i14] >>> '\b');
                        bArr4[i113 + 1] = (byte) (asChars[i14 + length3] >>> '\b');
                        bArr4[i113 + 2] = (byte) (asChars[i14 + i13] >>> '\b');
                    }
                    i15 = 0;
                    while (true) {
                        if (i15 < length2) {
                            z = true;
                            break;
                        }
                        if (bArr4[i15] != 0) {
                            z = false;
                            break;
                        }
                        i15++;
                    }
                    if (z) {
                        while (i16 < length3) {
                            int i114 = i16 * 3;
                            bArr4[i114] = (byte) asChars[i16];
                            bArr4[i114 + 1] = (byte) asChars[i16 + length3];
                            bArr4[i114 + 2] = (byte) asChars[i16 + i13];
                        }
                    }
                    PdfArray pdfArray4 = new PdfArray();
                    pdfArray4.add(PdfName.INDEXED);
                    pdfArray4.add(PdfName.DEVICERGB);
                    pdfArray4.add(new PdfNumber(length3 - 1));
                    pdfArray4.add(new PdfString(bArr4));
                    PdfDictionary pdfDictionary4 = new PdfDictionary();
                    pdfDictionary4.put(PdfName.COLORSPACE, pdfArray4);
                    image.setAdditional(pdfDictionary4);
                }
                image.setOriginalType(5);
            }
            if (i4 == 0) {
                image.setInverted(true);
            }
            if (f != 0.0f) {
                image.setInitialRotation(f);
            }
            if (r7 > 0) {
                deflaterOutputStream.close();
                Image image5 = Image.getInstance(fieldAsLong7, fieldAsLong6, 1, fieldAsLong5, byteArrayOutputStream.toByteArray());
                image5.makeMask();
                image5.setDeflated(true);
                image.setImageMask(image5);
            }
            return image;
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    static Image ProcessExtraSamples(DeflaterOutputStream deflaterOutputStream, DeflaterOutputStream deflaterOutputStream2, byte[] bArr, int i, int i2, int i3, int i4) throws IOException {
        if (i2 == 8) {
            int i5 = i3 * i4;
            byte[] bArr2 = new byte[i5];
            int i6 = i5 * i;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            while (i7 < i6) {
                int i10 = 0;
                while (i10 < i - 1) {
                    bArr[i8] = bArr[i7 + i10];
                    i10++;
                    i8++;
                }
                i7 += i;
                bArr2[i9] = bArr[i7 - 1];
                i9++;
            }
            deflaterOutputStream.write(bArr, 0, i8);
            deflaterOutputStream2.write(bArr2, 0, i9);
            return null;
        }
        throw new IllegalArgumentException(MessageLocalization.getComposedMessage("extra.samples.are.not.supported", new Object[0]));
    }

    static long[] getArrayLongShort(TIFFDirectory tIFFDirectory, int i) {
        TIFFField field = tIFFDirectory.getField(i);
        if (field == null) {
            return null;
        }
        if (field.getType() == 4) {
            return field.getAsLongs();
        }
        char[] asChars = field.getAsChars();
        long[] jArr = new long[asChars.length];
        for (int i2 = 0; i2 < asChars.length; i2++) {
            jArr[i2] = asChars[i2];
        }
        return jArr;
    }

    public static void decodePackbits(byte[] bArr, byte[] bArr2) {
        int i = 0;
        int i2 = 0;
        while (i < bArr2.length) {
            try {
                int i3 = i2 + 1;
                byte b = bArr[i2];
                if (b >= 0 && b <= 127) {
                    int i4 = 0;
                    while (i4 < b + 1) {
                        bArr2[i] = bArr[i3];
                        i4++;
                        i++;
                        i3++;
                    }
                    i2 = i3;
                } else if (b > -1 || b < -127) {
                    i2 = i3 + 1;
                } else {
                    int i5 = i3 + 1;
                    byte b2 = bArr[i3];
                    int i6 = 0;
                    while (i6 < (-b) + 1) {
                        int i7 = i + 1;
                        bArr2[i] = b2;
                        i6++;
                        i = i7;
                    }
                    i2 = i5;
                }
            } catch (Exception unused) {
                return;
            }
        }
    }

    public static void inflate(byte[] bArr, byte[] bArr2) {
        Inflater inflater = new Inflater();
        inflater.setInput(bArr);
        try {
            inflater.inflate(bArr2);
        } catch (DataFormatException e) {
            throw new ExceptionConverter(e);
        }
    }

    public static void applyPredictor(byte[] bArr, int i, int i2, int i3, int i4) {
        if (i != 2) {
            return;
        }
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = ((i5 * i2) + 1) * i4;
            for (int i7 = i4; i7 < i2 * i4; i7++) {
                bArr[i6] = (byte) (bArr[i6] + bArr[i6 - i4]);
                i6++;
            }
        }
    }
}
