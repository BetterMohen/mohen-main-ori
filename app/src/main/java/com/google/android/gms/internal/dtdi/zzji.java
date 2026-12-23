package com.google.android.gms.internal.dtdi;

import java.io.IOException;
import java.util.Locale;
import org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.p028ts.PsExtractor;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final class zzji extends zzjl {
    private final byte[] zzb;
    private final int zzc;
    private int zzd;

    zzji(byte[] bArr, int i, int i2, zzjj zzjjVar) {
        super(null);
        int length = bArr.length;
        if (((length - i2) | i2) < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i2)));
        }
        this.zzb = bArr;
        this.zzd = 0;
        this.zzc = i2;
    }

    @Override // com.google.android.gms.internal.dtdi.zzjl
    public final void zza(int i, int i2) throws IOException {
        zzn((i << 3) | i2);
    }

    @Override // com.google.android.gms.internal.dtdi.zzjl
    public final void zzb(int i, int i2) throws IOException {
        zzn(i << 3);
        zzm(i2);
    }

    @Override // com.google.android.gms.internal.dtdi.zzjl
    public final void zzc(int i, int i2) throws IOException {
        zzn(i << 3);
        zzn(i2);
    }

    @Override // com.google.android.gms.internal.dtdi.zzjl
    public final void zzd(int i, int i2) throws IOException {
        zzn((i << 3) | 5);
        zzo(i2);
    }

    @Override // com.google.android.gms.internal.dtdi.zzjl
    public final void zze(int i, long j) throws IOException {
        zzn(i << 3);
        zzp(j);
    }

    @Override // com.google.android.gms.internal.dtdi.zzjl
    public final void zzf(int i, long j) throws IOException {
        zzn((i << 3) | 1);
        zzq(j);
    }

    @Override // com.google.android.gms.internal.dtdi.zzjl
    public final void zzg(int i, boolean z) throws IOException {
        zzn(i << 3);
        zzl(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.dtdi.zzjl
    public final void zzh(int i, String str) throws IOException {
        zzn((i << 3) | 2);
        zzs(str);
    }

    @Override // com.google.android.gms.internal.dtdi.zzjl
    public final void zzi(int i, zzjf zzjfVar) throws IOException {
        zzn((i << 3) | 2);
        zzn(zzjfVar.zzb());
        zzjfVar.zze(this);
    }

    @Override // com.google.android.gms.internal.dtdi.zzjl
    public final void zzj(int i, zzlh zzlhVar) throws IOException {
        zzn(11);
        zzc(2, i);
        zzn(26);
        zzn(zzlhVar.zzD());
        zzlhVar.zzC(this);
        zzn(12);
    }

    @Override // com.google.android.gms.internal.dtdi.zzjl
    public final void zzk(int i, zzjf zzjfVar) throws IOException {
        zzn(11);
        zzc(2, i);
        zzi(3, zzjfVar);
        zzn(12);
    }

    @Override // com.google.android.gms.internal.dtdi.zzjl
    public final void zzl(byte b) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i = this.zzd;
        try {
            int i2 = i + 1;
            try {
                this.zzb[i] = b;
                this.zzd = i2;
            } catch (IndexOutOfBoundsException e) {
                indexOutOfBoundsException = e;
                i = i2;
                throw new zzjk(i, this.zzc, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e2) {
            indexOutOfBoundsException = e2;
        }
    }

    @Override // com.google.android.gms.internal.dtdi.zzjl
    public final void zzm(int i) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        if (i >= 0) {
            zzn(i);
            return;
        }
        int i2 = this.zzd;
        try {
            byte[] bArr = this.zzb;
            long j = i;
            int i3 = i2 + 1;
            try {
                bArr[i2] = (byte) (((int) j) | 128);
                int i4 = i3 + 1;
                bArr[i3] = (byte) (((int) (j >>> 7)) | 128);
                int i5 = i4 + 1;
                bArr[i4] = (byte) (((int) (j >>> 14)) | 128);
                int i6 = i5 + 1;
                bArr[i5] = (byte) (((int) (j >>> 21)) | 128);
                int i7 = i6 + 1;
                bArr[i6] = (byte) (((int) (j >>> 28)) | 128);
                int i8 = i7 + 1;
                bArr[i7] = -1;
                int i9 = i8 + 1;
                bArr[i8] = -1;
                int i10 = i9 + 1;
                bArr[i9] = -1;
                i3 = i10 + 1;
                bArr[i10] = -1;
                i2 = i3 + 1;
                bArr[i3] = 1;
                this.zzd = i2;
            } catch (IndexOutOfBoundsException e) {
                indexOutOfBoundsException = e;
                i2 = i3;
                throw new zzjk(i2, this.zzc, 10, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e2) {
            indexOutOfBoundsException = e2;
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0064: MOVE (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r2 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:33:0x0063 */
    @Override // com.google.android.gms.internal.dtdi.zzjl
    public final void zzn(int i) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i2;
        int i3 = this.zzd;
        try {
            try {
                if ((i & (-128)) == 0) {
                    int i4 = i3 + 1;
                    this.zzb[i3] = (byte) i;
                    this.zzd = i4;
                    return;
                }
                byte[] bArr = this.zzb;
                int i5 = i3 + 1;
                bArr[i3] = (byte) (i | 128);
                int i6 = i >>> 7;
                if ((i6 & (-128)) == 0) {
                    int i7 = i5 + 1;
                    bArr[i5] = (byte) i6;
                    this.zzd = i7;
                    return;
                }
                int i8 = i5 + 1;
                bArr[i5] = (byte) (i6 | 128);
                int i9 = i6 >>> 7;
                if ((i9 & (-128)) == 0) {
                    int i10 = i8 + 1;
                    bArr[i8] = (byte) i9;
                    this.zzd = i10;
                    return;
                }
                int i11 = i8 + 1;
                bArr[i8] = (byte) (i9 | 128);
                int i12 = i9 >>> 7;
                if ((i12 & (-128)) == 0) {
                    int i13 = i11 + 1;
                    bArr[i11] = (byte) i12;
                    this.zzd = i13;
                } else {
                    int i14 = i11 + 1;
                    bArr[i11] = (byte) (i12 | 128);
                    int i15 = i14 + 1;
                    bArr[i14] = (byte) (i12 >>> 7);
                    this.zzd = i15;
                }
            } catch (IndexOutOfBoundsException e) {
                indexOutOfBoundsException = e;
                throw new zzjk(i3, this.zzc, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e2) {
            indexOutOfBoundsException = e2;
            i3 = i2;
            throw new zzjk(i3, this.zzc, 1, indexOutOfBoundsException);
        }
    }

    @Override // com.google.android.gms.internal.dtdi.zzjl
    public final void zzo(int i) throws IOException {
        int i2 = this.zzd;
        try {
            byte[] bArr = this.zzb;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.zzd = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new zzjk(i2, this.zzc, 4, e);
        }
    }

    @Override // com.google.android.gms.internal.dtdi.zzjl
    public final void zzp(long j) throws IOException {
        long j2 = j & (-128);
        int i = this.zzd;
        try {
            if (j2 == 0) {
                this.zzb[i] = (byte) j;
                this.zzd = i + 1;
                return;
            }
            byte[] bArr = this.zzb;
            bArr[i] = (byte) (((int) j) | 128);
            int i2 = i + 1;
            long j3 = j >>> 7;
            int i3 = (int) j3;
            if ((j3 & (-128)) == 0) {
                bArr[i2] = (byte) i3;
                this.zzd = i + 2;
                return;
            }
            bArr[i2] = (byte) (i3 | 128);
            int i4 = i + 2;
            long j4 = j3 >>> 7;
            int i5 = (int) j4;
            if ((j4 & (-128)) == 0) {
                bArr[i4] = (byte) i5;
                this.zzd = i + 3;
                return;
            }
            bArr[i4] = (byte) (i5 | 128);
            int i6 = i + 3;
            long j5 = j4 >>> 7;
            int i7 = (int) j5;
            if ((j5 & (-128)) == 0) {
                bArr[i6] = (byte) i7;
                this.zzd = i + 4;
                return;
            }
            bArr[i6] = (byte) (i7 | 128);
            int i8 = i + 4;
            long j6 = j5 >>> 7;
            int i9 = (int) j6;
            if ((j6 & (-128)) == 0) {
                bArr[i8] = (byte) i9;
                this.zzd = i + 5;
                return;
            }
            bArr[i8] = (byte) (i9 | 128);
            int i10 = i + 5;
            long j7 = j6 >>> 7;
            int i11 = (int) j7;
            if ((j7 & (-128)) == 0) {
                bArr[i10] = (byte) i11;
                this.zzd = i + 6;
                return;
            }
            bArr[i10] = (byte) (i11 | 128);
            int i12 = i + 6;
            long j8 = j7 >>> 7;
            int i13 = (int) j8;
            if ((j8 & (-128)) == 0) {
                bArr[i12] = (byte) i13;
                this.zzd = i + 7;
                return;
            }
            bArr[i12] = (byte) (i13 | 128);
            int i14 = i + 7;
            long j9 = j8 >>> 7;
            int i15 = (int) j9;
            if ((j9 & (-128)) == 0) {
                bArr[i14] = (byte) i15;
                this.zzd = i + 8;
                return;
            }
            bArr[i14] = (byte) (i15 | 128);
            int i16 = i + 8;
            long j10 = j9 >>> 7;
            int i17 = (int) j10;
            if (((-128) & j10) == 0) {
                bArr[i16] = (byte) i17;
                this.zzd = i + 9;
            } else {
                bArr[i16] = (byte) (i17 | 128);
                bArr[i + 9] = (byte) (j10 >>> 7);
                this.zzd = i + 10;
            }
        } catch (IndexOutOfBoundsException e) {
            throw new zzjk(i, this.zzc, 1, e);
        }
    }

    @Override // com.google.android.gms.internal.dtdi.zzjl
    public final void zzq(long j) throws IOException {
        int i = this.zzd;
        try {
            byte[] bArr = this.zzb;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.zzd = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new zzjk(i, this.zzc, 8, e);
        }
    }

    public final void zzr(byte[] bArr, int i, int i2) throws IOException {
        try {
            System.arraycopy(bArr, i, this.zzb, this.zzd, i2);
            this.zzd += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new zzjk(this.zzd, this.zzc, i2, e);
        }
    }

    public final void zzs(String str) throws IOException {
        int i;
        char c;
        int iZza;
        char c2;
        int i2;
        int i3;
        char cCharAt;
        int i4 = zzmm.zza;
        int i5 = this.zzd;
        try {
            int iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(str.length()) * 9)) >>> 6;
            int i6 = i5 + iNumberOfLeadingZeros;
            this.zzd = i6;
            byte[] bArr = this.zzb;
            int length = bArr.length - i6;
            int length2 = str.length();
            int i7 = 0;
            while (true) {
                i = i6 + length;
                c = 128;
                if (i7 >= length2 || (i3 = i7 + i6) >= i || (cCharAt = str.charAt(i7)) >= 128) {
                    break;
                }
                bArr[i3] = (byte) cCharAt;
                i7++;
            }
            if (i7 == length2) {
                iZza = length2 + i6;
            } else {
                int i8 = i6 + i7;
                while (true) {
                    if (i7 >= length2) {
                        iZza = i8;
                        break;
                    }
                    char cCharAt2 = str.charAt(i7);
                    if (cCharAt2 < c && i8 < i) {
                        bArr[i8] = (byte) cCharAt2;
                        c2 = c;
                        i8++;
                    } else if (cCharAt2 < 2048 && i8 <= i - 2) {
                        int i9 = i8 + 1;
                        bArr[i8] = (byte) ((cCharAt2 >>> 6) | 960);
                        bArr[i9] = (byte) ((cCharAt2 & '?') | c);
                        c2 = c;
                        i8 = i9 + 1;
                    } else {
                        if ((cCharAt2 >= 55296 && cCharAt2 <= 57343) || i8 > i - 3) {
                            if (i8 > i - 4) {
                                if (cCharAt2 >= 55296 && cCharAt2 <= 57343 && ((i2 = i7 + 1) == str.length() || !Character.isSurrogatePair(cCharAt2, str.charAt(i2)))) {
                                    iZza = zzmj.zza(str, bArr, i6, length);
                                    break;
                                }
                                throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                            }
                            i7++;
                            if (i7 != str.length()) {
                                char cCharAt3 = str.charAt(i7);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int i10 = i8 + 1;
                                    int i11 = i10 + 1;
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    int i12 = i11 + 1;
                                    bArr[i8] = (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK);
                                    c2 = 128;
                                    bArr[i10] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    bArr[i11] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i8 = i12 + 1;
                                    bArr[i12] = (byte) ((codePoint & 63) | 128);
                                }
                            }
                            iZza = zzmj.zza(str, bArr, i6, length);
                            break;
                        }
                        int i13 = i8 + 1;
                        int i14 = i13 + 1;
                        bArr[i8] = (byte) ((cCharAt2 >>> '\f') | Videoio.CV_CAP_PROP_XI_CC_MATRIX_01);
                        bArr[i13] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                        bArr[i14] = (byte) ((cCharAt2 & '?') | 128);
                        i8 = i14 + 1;
                        c2 = 128;
                    }
                    i7++;
                    c = c2;
                }
            }
            int i15 = (iZza - i5) - iNumberOfLeadingZeros;
            int iNumberOfLeadingZeros2 = (352 - (Integer.numberOfLeadingZeros(i15) * 9)) >>> 6;
            if (iNumberOfLeadingZeros2 != iNumberOfLeadingZeros) {
                System.arraycopy(bArr, i6, bArr, i5 + iNumberOfLeadingZeros2, i15);
            }
            this.zzd = i5;
            zzn(i15);
            this.zzd = i5 + iNumberOfLeadingZeros2 + i15;
        } catch (IndexOutOfBoundsException e) {
            throw new zzjk(e);
        }
    }

    @Override // com.google.android.gms.internal.dtdi.zzjl
    public final int zzt() {
        return this.zzc - this.zzd;
    }
}
