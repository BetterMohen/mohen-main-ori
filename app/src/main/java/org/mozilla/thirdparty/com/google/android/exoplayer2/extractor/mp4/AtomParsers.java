package org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.mp4;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.mozilla.thirdparty.com.google.android.exoplayer2.C2419C;
import org.mozilla.thirdparty.com.google.android.exoplayer2.Format;
import org.mozilla.thirdparty.com.google.android.exoplayer2.ParserException;
import org.mozilla.thirdparty.com.google.android.exoplayer2.audio.Ac3Util;
import org.mozilla.thirdparty.com.google.android.exoplayer2.audio.Ac4Util;
import org.mozilla.thirdparty.com.google.android.exoplayer2.drm.DrmInitData;
import org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.p028ts.PsExtractor;
import org.mozilla.thirdparty.com.google.android.exoplayer2.metadata.Metadata;
import org.mozilla.thirdparty.com.google.android.exoplayer2.util.Assertions;
import org.mozilla.thirdparty.com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import org.mozilla.thirdparty.com.google.android.exoplayer2.util.Log;
import org.mozilla.thirdparty.com.google.android.exoplayer2.util.MimeTypes;
import org.mozilla.thirdparty.com.google.android.exoplayer2.util.ParsableByteArray;
import org.mozilla.thirdparty.com.google.android.exoplayer2.util.Util;
import org.mozilla.thirdparty.com.google.android.exoplayer2.video.AvcConfig;
import org.mozilla.thirdparty.com.google.android.exoplayer2.video.DolbyVisionConfig;
import org.mozilla.thirdparty.com.google.android.exoplayer2.video.HevcConfig;

/* JADX INFO: loaded from: classes3.dex */
final class AtomParsers {
    private static final int MAX_GAPLESS_TRIM_SIZE_SAMPLES = 4;
    private static final String TAG = "AtomParsers";
    private static final int TYPE_clcp = 1668047728;
    private static final int TYPE_mdta = 1835299937;
    private static final int TYPE_meta = 1835365473;
    private static final int TYPE_sbtl = 1935832172;
    private static final int TYPE_soun = 1936684398;
    private static final int TYPE_subt = 1937072756;
    private static final int TYPE_text = 1952807028;
    private static final int TYPE_vide = 1986618469;
    private static final byte[] opusMagic = Util.getUtf8Bytes("OpusHead");

    private interface SampleSizeBox {
        int getSampleCount();

        boolean isFixedSampleSize();

        int readNextSampleSize();
    }

    private static int getTrackTypeForHdlr(int i) {
        if (i == TYPE_soun) {
            return 1;
        }
        if (i == TYPE_vide) {
            return 2;
        }
        if (i == TYPE_text || i == TYPE_sbtl || i == TYPE_subt || i == TYPE_clcp) {
            return 3;
        }
        return i == 1835365473 ? 4 : -1;
    }

    public static Track parseTrak(Atom.ContainerAtom containerAtom, Atom.LeafAtom leafAtom, long j, DrmInitData drmInitData, boolean z, boolean z2) throws ParserException {
        long[] jArr;
        long[] jArr2;
        Atom.ContainerAtom containerAtomOfType = containerAtom.getContainerAtomOfType(Atom.TYPE_mdia);
        int trackTypeForHdlr = getTrackTypeForHdlr(parseHdlr(containerAtomOfType.getLeafAtomOfType(Atom.TYPE_hdlr).data));
        if (trackTypeForHdlr == -1) {
            return null;
        }
        TkhdData tkhd = parseTkhd(containerAtom.getLeafAtomOfType(Atom.TYPE_tkhd).data);
        long jScaleLargeTimestamp = C2419C.TIME_UNSET;
        long j2 = j == C2419C.TIME_UNSET ? tkhd.duration : j;
        long mvhd = parseMvhd(leafAtom.data);
        if (j2 != C2419C.TIME_UNSET) {
            jScaleLargeTimestamp = Util.scaleLargeTimestamp(j2, 1000000L, mvhd);
        }
        long j3 = jScaleLargeTimestamp;
        Atom.ContainerAtom containerAtomOfType2 = containerAtomOfType.getContainerAtomOfType(Atom.TYPE_minf).getContainerAtomOfType(Atom.TYPE_stbl);
        Pair<Long, String> mdhd = parseMdhd(containerAtomOfType.getLeafAtomOfType(Atom.TYPE_mdhd).data);
        StsdData stsd = parseStsd(containerAtomOfType2.getLeafAtomOfType(Atom.TYPE_stsd).data, tkhd.f1798id, tkhd.rotationDegrees, (String) mdhd.second, drmInitData, z2);
        if (z) {
            jArr = null;
            jArr2 = null;
        } else {
            Pair<long[], long[]> edts = parseEdts(containerAtom.getContainerAtomOfType(Atom.TYPE_edts));
            long[] jArr3 = (long[]) edts.first;
            jArr2 = (long[]) edts.second;
            jArr = jArr3;
        }
        if (stsd.format == null) {
            return null;
        }
        return new Track(tkhd.f1798id, trackTypeForHdlr, ((Long) mdhd.first).longValue(), mvhd, j3, stsd.format, stsd.requiredSampleTransformation, stsd.trackEncryptionBoxes, stsd.nalUnitLengthFieldLength, jArr, jArr2);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x023e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0254  */
    /* JADX WARN: Code duplicated, block: B:106:0x0265 A[LOOP:9: B:104:0x025f->B:106:0x0265, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:130:0x0350  */
    /* JADX WARN: Code duplicated, block: B:143:0x0399  */
    /* JADX WARN: Code duplicated, block: B:144:0x039b  */
    /* JADX WARN: Code duplicated, block: B:148:0x03af  */
    /* JADX WARN: Code duplicated, block: B:150:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:158:0x0403  */
    /* JADX WARN: Code duplicated, block: B:159:0x0406  */
    /* JADX WARN: Code duplicated, block: B:161:0x040e  */
    /* JADX WARN: Code duplicated, block: B:166:0x042f  */
    /* JADX WARN: Code duplicated, block: B:169:0x0434  */
    /* JADX WARN: Code duplicated, block: B:170:0x0437  */
    /* JADX WARN: Code duplicated, block: B:172:0x043a  */
    /* JADX WARN: Code duplicated, block: B:173:0x043d  */
    /* JADX WARN: Code duplicated, block: B:175:0x0441  */
    /* JADX WARN: Code duplicated, block: B:177:0x0445  */
    /* JADX WARN: Code duplicated, block: B:178:0x0448  */
    /* JADX WARN: Code duplicated, block: B:182:0x0453  */
    /* JADX WARN: Code duplicated, block: B:184:0x045f  */
    /* JADX WARN: Code duplicated, block: B:185:0x0471  */
    /* JADX WARN: Code duplicated, block: B:188:0x047b  */
    /* JADX WARN: Code duplicated, block: B:199:0x01c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0123 A[EDGE_INSN: B:204:0x0123->B:53:0x0123 BREAK  A[LOOP:1: B:49:0x0106->B:52:0x010e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x01db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00db  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:48:0x0100  */
    /* JADX WARN: Code duplicated, block: B:50:0x0108  */
    /* JADX WARN: Code duplicated, block: B:52:0x010e A[LOOP:1: B:49:0x0106->B:52:0x010e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0149 A[ADDED_TO_REGION, LOOP:2: B:57:0x0149->B:59:0x014d, LOOP_START, PHI: r16 r21 r24
      0x0149: PHI (r16v18 int) = (r16v14 int), (r16v19 int) binds: [B:56:0x0147, B:59:0x014d] A[DONT_GENERATE, DONT_INLINE]
      0x0149: PHI (r21v16 int) = (r21v12 int), (r21v17 int) binds: [B:56:0x0147, B:59:0x014d] A[DONT_GENERATE, DONT_INLINE]
      0x0149: PHI (r24v6 int) = (r24v4 int), (r24v8 int) binds: [B:56:0x0147, B:59:0x014d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x0168  */
    /* JADX WARN: Code duplicated, block: B:66:0x0172  */
    /* JADX WARN: Code duplicated, block: B:67:0x0174  */
    /* JADX WARN: Code duplicated, block: B:70:0x0179  */
    /* JADX WARN: Code duplicated, block: B:72:0x0180  */
    /* JADX WARN: Code duplicated, block: B:77:0x019e  */
    /* JADX WARN: Code duplicated, block: B:82:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d5 A[LOOP:3: B:81:0x01cb->B:85:0x01d5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:99:0x023b  */
    public static TrackSampleTable parseStbl(Track track, Atom.ContainerAtom containerAtom, GaplessInfoHolder gaplessInfoHolder) throws ParserException {
        SampleSizeBox stz2SampleSizeBox;
        boolean z;
        int unsignedIntToInt;
        int unsignedIntToInt2;
        boolean z2;
        Track track2;
        long[] jArr;
        int[] iArr;
        long j;
        int i;
        int[] iArr2;
        long[] jArr2;
        int i2;
        int[] iArr3;
        long[] jArr3;
        long jScaleLargeTimestamp;
        int i3;
        boolean z3;
        int[] iArr4;
        int[] iArr5;
        boolean z4;
        int i4;
        int i5;
        int i6;
        int[] iArr6;
        int i7;
        Track track3;
        int i8;
        boolean z5;
        long[] jArr4;
        int[] iArr7;
        int[] iArr8;
        long[] jArr5;
        int i9;
        long j2;
        long j3;
        int i10;
        int i11;
        int[] iArr9;
        long j4;
        Track track4;
        int[] iArr10;
        int i12;
        int i13;
        boolean z6;
        long[] jArrCopyOf;
        int[] iArrCopyOf;
        long[] jArrCopyOf2;
        int[] iArrCopyOf2;
        int unsignedIntToInt3;
        int i14;
        int i15;
        int i16;
        int i17;
        int unsignedIntToInt4;
        long j5;
        long j6;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        boolean z7;
        int i23;
        String str;
        long j7;
        int i24;
        boolean zMoveNext;
        int i25;
        int i26;
        int i27;
        int unsignedIntToInt5;
        int i28;
        int i29;
        Atom.LeafAtom leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_stsz);
        if (leafAtomOfType != null) {
            stz2SampleSizeBox = new StszSampleSizeBox(leafAtomOfType);
        } else {
            Atom.LeafAtom leafAtomOfType2 = containerAtom.getLeafAtomOfType(Atom.TYPE_stz2);
            if (leafAtomOfType2 == null) {
                throw new ParserException("Track has no sample table size information");
            }
            stz2SampleSizeBox = new Stz2SampleSizeBox(leafAtomOfType2);
        }
        int sampleCount = stz2SampleSizeBox.getSampleCount();
        if (sampleCount == 0) {
            return new TrackSampleTable(track, new long[0], new int[0], 0, new long[0], new int[0], C2419C.TIME_UNSET);
        }
        Atom.LeafAtom leafAtomOfType3 = containerAtom.getLeafAtomOfType(Atom.TYPE_stco);
        if (leafAtomOfType3 == null) {
            leafAtomOfType3 = containerAtom.getLeafAtomOfType(Atom.TYPE_co64);
            z = true;
        } else {
            z = false;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType3.data;
        ParsableByteArray parsableByteArray2 = containerAtom.getLeafAtomOfType(Atom.TYPE_stsc).data;
        ParsableByteArray parsableByteArray3 = containerAtom.getLeafAtomOfType(Atom.TYPE_stts).data;
        Atom.LeafAtom leafAtomOfType4 = containerAtom.getLeafAtomOfType(Atom.TYPE_stss);
        ParsableByteArray parsableByteArray4 = null;
        ParsableByteArray parsableByteArray5 = leafAtomOfType4 != null ? leafAtomOfType4.data : null;
        Atom.LeafAtom leafAtomOfType5 = containerAtom.getLeafAtomOfType(Atom.TYPE_ctts);
        ParsableByteArray parsableByteArray6 = leafAtomOfType5 != null ? leafAtomOfType5.data : null;
        ChunkIterator chunkIterator = new ChunkIterator(parsableByteArray2, parsableByteArray, z);
        parsableByteArray3.setPosition(12);
        int unsignedIntToInt6 = parsableByteArray3.readUnsignedIntToInt() - 1;
        int unsignedIntToInt7 = parsableByteArray3.readUnsignedIntToInt();
        int unsignedIntToInt8 = parsableByteArray3.readUnsignedIntToInt();
        if (parsableByteArray6 != null) {
            parsableByteArray6.setPosition(12);
            unsignedIntToInt = parsableByteArray6.readUnsignedIntToInt();
        } else {
            unsignedIntToInt = 0;
        }
        int unsignedIntToInt9 = -1;
        if (parsableByteArray5 != null) {
            parsableByteArray5.setPosition(12);
            unsignedIntToInt2 = parsableByteArray5.readUnsignedIntToInt();
            unsignedIntToInt9 = unsignedIntToInt2 > 0 ? parsableByteArray5.readUnsignedIntToInt() - 1 : -1;
            if (!stz2SampleSizeBox.isFixedSampleSize() && MimeTypes.AUDIO_RAW.equals(track.format.sampleMimeType) && unsignedIntToInt6 == 0 && unsignedIntToInt == 0 && unsignedIntToInt2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                jArrCopyOf = new long[sampleCount];
                iArrCopyOf = new int[sampleCount];
                jArrCopyOf2 = new long[sampleCount];
                iArrCopyOf2 = new int[sampleCount];
                unsignedIntToInt3 = unsignedIntToInt9;
                i14 = 0;
                i15 = 0;
                i16 = 0;
                i17 = 0;
                unsignedIntToInt4 = 0;
                j5 = 0;
                j6 = 0;
                i18 = unsignedIntToInt;
                i19 = unsignedIntToInt8;
                i20 = unsignedIntToInt7;
                while (true) {
                    if (i14 < sampleCount) {
                        i21 = i20;
                        i22 = i17;
                        break;
                    }
                    j7 = j6;
                    i24 = i17;
                    zMoveNext = true;
                    while (i24 == 0) {
                        zMoveNext = chunkIterator.moveNext();
                        if (zMoveNext) {
                            break;
                        }
                        int i30 = i20;
                        long j8 = chunkIterator.offset;
                        i24 = chunkIterator.numSamples;
                        j7 = j8;
                        i20 = i30;
                        i19 = i19;
                        sampleCount = sampleCount;
                    }
                    i25 = sampleCount;
                    i21 = i20;
                    i26 = i19;
                    if (!zMoveNext) {
                        Log.m373w(TAG, "Unexpected end of chunk data");
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i14);
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i14);
                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i14);
                        iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i14);
                        sampleCount = i14;
                        i22 = i24;
                        break;
                    }
                    if (parsableByteArray6 != null) {
                        while (unsignedIntToInt4 == 0 && i18 > 0) {
                            unsignedIntToInt4 = parsableByteArray6.readUnsignedIntToInt();
                            i16 = parsableByteArray6.readInt();
                            i18--;
                        }
                        unsignedIntToInt4--;
                    }
                    int i31 = i16;
                    jArrCopyOf[i14] = j7;
                    iArrCopyOf[i14] = stz2SampleSizeBox.readNextSampleSize();
                    if (iArrCopyOf[i14] > i15) {
                        i15 = iArrCopyOf[i14];
                    }
                    jArrCopyOf2[i14] = j5 + ((long) i31);
                    if (parsableByteArray4 == null) {
                        i27 = 1;
                    } else {
                        i27 = 0;
                    }
                    iArrCopyOf2[i14] = i27;
                    if (i14 == unsignedIntToInt3) {
                        iArrCopyOf2[i14] = 1;
                        unsignedIntToInt2--;
                        if (unsignedIntToInt2 > 0) {
                            unsignedIntToInt3 = parsableByteArray4.readUnsignedIntToInt() - 1;
                        }
                    }
                    int i32 = unsignedIntToInt3;
                    j5 += (long) i26;
                    unsignedIntToInt5 = i21 - 1;
                    if (unsignedIntToInt5 == 0 || unsignedIntToInt6 <= 0) {
                        i28 = i26;
                        i29 = unsignedIntToInt6;
                    } else {
                        unsignedIntToInt5 = parsableByteArray3.readUnsignedIntToInt();
                        i28 = parsableByteArray3.readInt();
                        i29 = unsignedIntToInt6 - 1;
                    }
                    int i33 = unsignedIntToInt5;
                    long j9 = j7 + ((long) iArrCopyOf[i14]);
                    i17 = i24 - 1;
                    i14++;
                    j6 = j9;
                    unsignedIntToInt3 = i32;
                    i19 = i28;
                    sampleCount = i25;
                    i16 = i31;
                    int i34 = i29;
                    i20 = i33;
                    unsignedIntToInt6 = i34;
                }
                long j10 = j5 + ((long) i16);
                while (true) {
                    if (i18 > 0) {
                        z7 = true;
                        break;
                    }
                    if (parsableByteArray6.readUnsignedIntToInt() != 0) {
                        z7 = false;
                        break;
                    }
                    parsableByteArray6.readInt();
                    i18--;
                }
                if (unsignedIntToInt2 != 0 && i21 == 0 && i22 == 0 && unsignedIntToInt6 == 0) {
                    i23 = unsignedIntToInt4;
                    if (i23 == 0 && z7) {
                        track2 = track;
                    }
                    i = sampleCount;
                    jArr3 = jArrCopyOf;
                    jArr2 = jArrCopyOf2;
                    iArr2 = iArrCopyOf2;
                    i2 = i15;
                    iArr3 = iArrCopyOf;
                    j = j10;
                } else {
                    i23 = unsignedIntToInt4;
                }
                track2 = track;
                StringBuilder sbAppend = new StringBuilder().append("Inconsistent stbl box for track ").append(track2.f1799id).append(": remainingSynchronizationSamples ").append(unsignedIntToInt2).append(", remainingSamplesAtTimestampDelta ").append(i21).append(", remainingSamplesInChunk ").append(i22).append(", remainingTimestampDeltaChanges ").append(unsignedIntToInt6).append(", remainingSamplesAtTimestampOffset ").append(i23);
                if (z7) {
                    str = "";
                } else {
                    str = ", ctts invalid";
                }
                Log.m373w(TAG, sbAppend.append(str).toString());
                i = sampleCount;
                jArr3 = jArrCopyOf;
                jArr2 = jArrCopyOf2;
                iArr2 = iArrCopyOf2;
                i2 = i15;
                iArr3 = iArrCopyOf;
                j = j10;
            } else {
                track2 = track;
                jArr = new long[chunkIterator.length];
                iArr = new int[chunkIterator.length];
                while (chunkIterator.moveNext()) {
                    jArr[chunkIterator.index] = chunkIterator.offset;
                    iArr[chunkIterator.index] = chunkIterator.numSamples;
                }
                FixedSampleSizeRechunker.Results resultsRechunk = FixedSampleSizeRechunker.rechunk(Util.getPcmFrameSize(track2.format.pcmEncoding, track2.format.channelCount), jArr, iArr, unsignedIntToInt8);
                long[] jArr6 = resultsRechunk.offsets;
                int[] iArr11 = resultsRechunk.sizes;
                int i35 = resultsRechunk.maximumSize;
                long[] jArr7 = resultsRechunk.timestamps;
                int[] iArr12 = resultsRechunk.flags;
                j = resultsRechunk.duration;
                i = sampleCount;
                iArr2 = iArr12;
                jArr2 = jArr7;
                i2 = i35;
                iArr3 = iArr11;
                jArr3 = jArr6;
            }
            jScaleLargeTimestamp = Util.scaleLargeTimestamp(j, 1000000L, track2.timescale);
            if (track2.editListDurations == null) {
                Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track2.timescale);
                return new TrackSampleTable(track, jArr3, iArr3, i2, jArr2, iArr2, jScaleLargeTimestamp);
            }
            if (track2.editListDurations.length == 1 || track2.type != 1 || jArr2.length < 2) {
                i3 = i;
            } else {
                long j11 = track2.editListMediaTimes[0];
                long jScaleLargeTimestamp2 = Util.scaleLargeTimestamp(track2.editListDurations[0], track2.timescale, track2.movieTimescale) + j11;
                if (canApplyEditWithGaplessInfo(jArr2, j, j11, jScaleLargeTimestamp2)) {
                    long j12 = j - jScaleLargeTimestamp2;
                    long jScaleLargeTimestamp3 = Util.scaleLargeTimestamp(j11 - jArr2[0], track2.format.sampleRate, track2.timescale);
                    i3 = i;
                    long jScaleLargeTimestamp4 = Util.scaleLargeTimestamp(j12, track2.format.sampleRate, track2.timescale);
                    if ((jScaleLargeTimestamp3 != 0 || jScaleLargeTimestamp4 != 0) && jScaleLargeTimestamp3 <= 2147483647L && jScaleLargeTimestamp4 <= 2147483647L) {
                        gaplessInfoHolder.encoderDelay = (int) jScaleLargeTimestamp3;
                        gaplessInfoHolder.encoderPadding = (int) jScaleLargeTimestamp4;
                        Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track2.timescale);
                        return new TrackSampleTable(track, jArr3, iArr3, i2, jArr2, iArr2, Util.scaleLargeTimestamp(track2.editListDurations[0], 1000000L, track2.movieTimescale));
                    }
                } else {
                    i3 = i;
                }
            }
            if (track2.editListDurations.length != 1 && track2.editListDurations[0] == 0) {
                long j13 = track2.editListMediaTimes[0];
                for (int i36 = 0; i36 < jArr2.length; i36++) {
                    jArr2[i36] = Util.scaleLargeTimestamp(jArr2[i36] - j13, 1000000L, track2.timescale);
                }
                return new TrackSampleTable(track, jArr3, iArr3, i2, jArr2, iArr2, Util.scaleLargeTimestamp(j - j13, 1000000L, track2.timescale));
            }
            if (track2.type == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            iArr4 = new int[track2.editListDurations.length];
            iArr5 = new int[track2.editListDurations.length];
            z4 = false;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            while (i4 < track2.editListDurations.length) {
                j4 = track2.editListMediaTimes[i4];
                if (j4 != -1) {
                    track4 = track;
                    iArr10 = iArr3;
                    i13 = i6;
                    long jScaleLargeTimestamp5 = Util.scaleLargeTimestamp(track4.editListDurations[i4], track4.timescale, track4.movieTimescale);
                    iArr4[i4] = Util.binarySearchFloor(jArr2, j4, true, true);
                    iArr5[i4] = Util.binarySearchCeil(jArr2, jScaleLargeTimestamp5 + j4, z3, false);
                    while (iArr4[i4] < iArr5[i4] && (iArr2[iArr4[i4]] & 1) == 0) {
                        iArr4[i4] = iArr4[i4] + 1;
                    }
                    i5 += iArr5[i4] - iArr4[i4];
                    if (i13 != iArr4[i4]) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    i12 = iArr5[i4];
                    z4 |= z6;
                } else {
                    track4 = track;
                    iArr10 = iArr3;
                    i12 = i6;
                }
                i4++;
                i3 = i3;
                i6 = i12;
                track2 = track4;
                i2 = i2;
                iArr3 = iArr10;
            }
            iArr6 = iArr3;
            i7 = i2;
            track3 = track2;
            i8 = 0;
            z5 = z4 | (i5 != i3);
            if (z5) {
                jArr4 = new long[i5];
            } else {
                jArr4 = jArr3;
            }
            if (z5) {
                iArr7 = new int[i5];
            } else {
                iArr7 = iArr6;
            }
            if (z5) {
                i7 = 0;
            }
            if (z5) {
                iArr8 = new int[i5];
            } else {
                iArr8 = iArr2;
            }
            jArr5 = new long[i5];
            i9 = 0;
            j2 = 0;
            while (i8 < track3.editListDurations.length) {
                j3 = track3.editListMediaTimes[i8];
                i10 = iArr4[i8];
                int[] iArr13 = iArr4;
                i11 = iArr5[i8];
                if (z5) {
                    int i37 = i11 - i10;
                    System.arraycopy(jArr3, i10, jArr4, i9, i37);
                    iArr9 = iArr6;
                    System.arraycopy(iArr9, i10, iArr7, i9, i37);
                    System.arraycopy(iArr2, i10, iArr8, i9, i37);
                } else {
                    iArr9 = iArr6;
                }
                int i38 = i7;
                while (i10 < i11) {
                    int i39 = i11;
                    int[] iArr14 = iArr9;
                    long[] jArr8 = jArr2;
                    int[] iArr15 = iArr2;
                    long j14 = j2;
                    jArr5[i9] = Util.scaleLargeTimestamp(j2, 1000000L, track3.movieTimescale) + Util.scaleLargeTimestamp(Math.max(0L, jArr2[i10] - j3), 1000000L, track3.timescale);
                    if (!z5 && iArr7[i9] > i38) {
                        i38 = iArr14[i10];
                    }
                    i9++;
                    i10++;
                    i11 = i39;
                    j2 = j14;
                    jArr2 = jArr8;
                    iArr2 = iArr15;
                    iArr9 = iArr14;
                }
                iArr6 = iArr9;
                long j15 = j2 + track3.editListDurations[i8];
                i8++;
                j2 = j15;
                i7 = i38;
                jArr2 = jArr2;
                iArr2 = iArr2;
                iArr4 = iArr13;
                iArr5 = iArr5;
                jArr3 = jArr3;
            }
            return new TrackSampleTable(track, jArr4, iArr7, i7, jArr5, iArr8, Util.scaleLargeTimestamp(j2, 1000000L, track3.movieTimescale));
        }
        unsignedIntToInt2 = 0;
        parsableByteArray4 = parsableByteArray5;
        if (!stz2SampleSizeBox.isFixedSampleSize()) {
            z2 = false;
        } else {
            z2 = false;
        }
        if (!z2) {
            jArrCopyOf = new long[sampleCount];
            iArrCopyOf = new int[sampleCount];
            jArrCopyOf2 = new long[sampleCount];
            iArrCopyOf2 = new int[sampleCount];
            unsignedIntToInt3 = unsignedIntToInt9;
            i14 = 0;
            i15 = 0;
            i16 = 0;
            i17 = 0;
            unsignedIntToInt4 = 0;
            j5 = 0;
            j6 = 0;
            i18 = unsignedIntToInt;
            i19 = unsignedIntToInt8;
            i20 = unsignedIntToInt7;
            while (true) {
                if (i14 < sampleCount) {
                    i21 = i20;
                    i22 = i17;
                    break;
                }
                j7 = j6;
                i24 = i17;
                zMoveNext = true;
                while (i24 == 0) {
                    zMoveNext = chunkIterator.moveNext();
                    if (zMoveNext) {
                        break;
                        break;
                    }
                    int i310 = i20;
                    long j16 = chunkIterator.offset;
                    i24 = chunkIterator.numSamples;
                    j7 = j16;
                    i20 = i310;
                    i19 = i19;
                    sampleCount = sampleCount;
                }
                i25 = sampleCount;
                i21 = i20;
                i26 = i19;
                if (!zMoveNext) {
                    Log.m373w(TAG, "Unexpected end of chunk data");
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i14);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i14);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i14);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i14);
                    sampleCount = i14;
                    i22 = i24;
                    break;
                }
                if (parsableByteArray6 != null) {
                    while (unsignedIntToInt4 == 0) {
                        unsignedIntToInt4 = parsableByteArray6.readUnsignedIntToInt();
                        i16 = parsableByteArray6.readInt();
                        i18--;
                    }
                    unsignedIntToInt4--;
                }
                int i311 = i16;
                jArrCopyOf[i14] = j7;
                iArrCopyOf[i14] = stz2SampleSizeBox.readNextSampleSize();
                if (iArrCopyOf[i14] > i15) {
                    i15 = iArrCopyOf[i14];
                }
                jArrCopyOf2[i14] = j5 + ((long) i311);
                if (parsableByteArray4 == null) {
                    i27 = 1;
                } else {
                    i27 = 0;
                }
                iArrCopyOf2[i14] = i27;
                if (i14 == unsignedIntToInt3) {
                    iArrCopyOf2[i14] = 1;
                    unsignedIntToInt2--;
                    if (unsignedIntToInt2 > 0) {
                        unsignedIntToInt3 = parsableByteArray4.readUnsignedIntToInt() - 1;
                    }
                }
                int i312 = unsignedIntToInt3;
                j5 += (long) i26;
                unsignedIntToInt5 = i21 - 1;
                if (unsignedIntToInt5 == 0) {
                    i28 = i26;
                    i29 = unsignedIntToInt6;
                } else {
                    i28 = i26;
                    i29 = unsignedIntToInt6;
                }
                int i313 = unsignedIntToInt5;
                long j17 = j7 + ((long) iArrCopyOf[i14]);
                i17 = i24 - 1;
                i14++;
                j6 = j17;
                unsignedIntToInt3 = i312;
                i19 = i28;
                sampleCount = i25;
                i16 = i311;
                int i314 = i29;
                i20 = i313;
                unsignedIntToInt6 = i314;
            }
            long j18 = j5 + ((long) i16);
            while (true) {
                if (i18 > 0) {
                    z7 = true;
                    break;
                }
                if (parsableByteArray6.readUnsignedIntToInt() != 0) {
                    z7 = false;
                    break;
                }
                parsableByteArray6.readInt();
                i18--;
            }
            if (unsignedIntToInt2 != 0) {
                i23 = unsignedIntToInt4;
                track2 = track;
                StringBuilder sbAppend2 = new StringBuilder().append("Inconsistent stbl box for track ").append(track2.f1799id).append(": remainingSynchronizationSamples ").append(unsignedIntToInt2).append(", remainingSamplesAtTimestampDelta ").append(i21).append(", remainingSamplesInChunk ").append(i22).append(", remainingTimestampDeltaChanges ").append(unsignedIntToInt6).append(", remainingSamplesAtTimestampOffset ").append(i23);
                if (z7) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                Log.m373w(TAG, sbAppend2.append(str).toString());
            } else {
                i23 = unsignedIntToInt4;
                track2 = track;
                StringBuilder sbAppend3 = new StringBuilder().append("Inconsistent stbl box for track ").append(track2.f1799id).append(": remainingSynchronizationSamples ").append(unsignedIntToInt2).append(", remainingSamplesAtTimestampDelta ").append(i21).append(", remainingSamplesInChunk ").append(i22).append(", remainingTimestampDeltaChanges ").append(unsignedIntToInt6).append(", remainingSamplesAtTimestampOffset ").append(i23);
                if (z7) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                Log.m373w(TAG, sbAppend3.append(str).toString());
            }
            i = sampleCount;
            jArr3 = jArrCopyOf;
            jArr2 = jArrCopyOf2;
            iArr2 = iArrCopyOf2;
            i2 = i15;
            iArr3 = iArrCopyOf;
            j = j18;
        } else {
            track2 = track;
            jArr = new long[chunkIterator.length];
            iArr = new int[chunkIterator.length];
            while (chunkIterator.moveNext()) {
                jArr[chunkIterator.index] = chunkIterator.offset;
                iArr[chunkIterator.index] = chunkIterator.numSamples;
            }
            FixedSampleSizeRechunker.Results resultsRechunk2 = FixedSampleSizeRechunker.rechunk(Util.getPcmFrameSize(track2.format.pcmEncoding, track2.format.channelCount), jArr, iArr, unsignedIntToInt8);
            long[] jArr9 = resultsRechunk2.offsets;
            int[] iArr16 = resultsRechunk2.sizes;
            int i315 = resultsRechunk2.maximumSize;
            long[] jArr10 = resultsRechunk2.timestamps;
            int[] iArr17 = resultsRechunk2.flags;
            j = resultsRechunk2.duration;
            i = sampleCount;
            iArr2 = iArr17;
            jArr2 = jArr10;
            i2 = i315;
            iArr3 = iArr16;
            jArr3 = jArr9;
        }
        jScaleLargeTimestamp = Util.scaleLargeTimestamp(j, 1000000L, track2.timescale);
        if (track2.editListDurations == null) {
            Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track2.timescale);
            return new TrackSampleTable(track, jArr3, iArr3, i2, jArr2, iArr2, jScaleLargeTimestamp);
        }
        if (track2.editListDurations.length == 1) {
            i3 = i;
        } else {
            i3 = i;
        }
        if (track2.editListDurations.length != 1) {
        }
        if (track2.type == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        iArr4 = new int[track2.editListDurations.length];
        iArr5 = new int[track2.editListDurations.length];
        z4 = false;
        i4 = 0;
        i5 = 0;
        i6 = 0;
        while (i4 < track2.editListDurations.length) {
            j4 = track2.editListMediaTimes[i4];
            if (j4 != -1) {
                track4 = track;
                iArr10 = iArr3;
                i13 = i6;
                long jScaleLargeTimestamp6 = Util.scaleLargeTimestamp(track4.editListDurations[i4], track4.timescale, track4.movieTimescale);
                iArr4[i4] = Util.binarySearchFloor(jArr2, j4, true, true);
                iArr5[i4] = Util.binarySearchCeil(jArr2, jScaleLargeTimestamp6 + j4, z3, false);
                while (iArr4[i4] < iArr5[i4]) {
                    iArr4[i4] = iArr4[i4] + 1;
                }
                i5 += iArr5[i4] - iArr4[i4];
                if (i13 != iArr4[i4]) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                i12 = iArr5[i4];
                z4 |= z6;
            } else {
                track4 = track;
                iArr10 = iArr3;
                i12 = i6;
            }
            i4++;
            i3 = i3;
            i6 = i12;
            track2 = track4;
            i2 = i2;
            iArr3 = iArr10;
        }
        iArr6 = iArr3;
        i7 = i2;
        track3 = track2;
        i8 = 0;
        z5 = z4 | (i5 != i3);
        if (z5) {
            jArr4 = new long[i5];
        } else {
            jArr4 = jArr3;
        }
        if (z5) {
            iArr7 = new int[i5];
        } else {
            iArr7 = iArr6;
        }
        if (z5) {
            i7 = 0;
        }
        if (z5) {
            iArr8 = new int[i5];
        } else {
            iArr8 = iArr2;
        }
        jArr5 = new long[i5];
        i9 = 0;
        j2 = 0;
        while (i8 < track3.editListDurations.length) {
            j3 = track3.editListMediaTimes[i8];
            i10 = iArr4[i8];
            int[] iArr18 = iArr4;
            i11 = iArr5[i8];
            if (z5) {
                int i316 = i11 - i10;
                System.arraycopy(jArr3, i10, jArr4, i9, i316);
                iArr9 = iArr6;
                System.arraycopy(iArr9, i10, iArr7, i9, i316);
                System.arraycopy(iArr2, i10, iArr8, i9, i316);
            } else {
                iArr9 = iArr6;
            }
            int i317 = i7;
            while (i10 < i11) {
                int i318 = i11;
                int[] iArr19 = iArr9;
                long[] jArr11 = jArr2;
                int[] iArr110 = iArr2;
                long j19 = j2;
                jArr5[i9] = Util.scaleLargeTimestamp(j2, 1000000L, track3.movieTimescale) + Util.scaleLargeTimestamp(Math.max(0L, jArr2[i10] - j3), 1000000L, track3.timescale);
                if (!z5) {
                }
                i9++;
                i10++;
                i11 = i318;
                j2 = j19;
                jArr2 = jArr11;
                iArr2 = iArr110;
                iArr9 = iArr19;
            }
            iArr6 = iArr9;
            long j110 = j2 + track3.editListDurations[i8];
            i8++;
            j2 = j110;
            i7 = i317;
            jArr2 = jArr2;
            iArr2 = iArr2;
            iArr4 = iArr18;
            iArr5 = iArr5;
            jArr3 = jArr3;
        }
        return new TrackSampleTable(track, jArr4, iArr7, i7, jArr5, iArr8, Util.scaleLargeTimestamp(j2, 1000000L, track3.movieTimescale));
    }

    public static Metadata parseUdta(Atom.LeafAtom leafAtom, boolean z) {
        if (z) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtom.data;
        parsableByteArray.setPosition(8);
        while (parsableByteArray.bytesLeft() >= 8) {
            int position = parsableByteArray.getPosition();
            int i = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1835365473) {
                parsableByteArray.setPosition(position);
                return parseUdtaMeta(parsableByteArray, position + i);
            }
            parsableByteArray.setPosition(position + i);
        }
        return null;
    }

    public static Metadata parseMdtaFromMeta(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_hdlr);
        Atom.LeafAtom leafAtomOfType2 = containerAtom.getLeafAtomOfType(Atom.TYPE_keys);
        Atom.LeafAtom leafAtomOfType3 = containerAtom.getLeafAtomOfType(Atom.TYPE_ilst);
        if (leafAtomOfType == null || leafAtomOfType2 == null || leafAtomOfType3 == null || parseHdlr(leafAtomOfType.data) != TYPE_mdta) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType2.data;
        parsableByteArray.setPosition(12);
        int i = parsableByteArray.readInt();
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = parsableByteArray.readInt();
            parsableByteArray.skipBytes(4);
            strArr[i2] = parsableByteArray.readString(i3 - 8);
        }
        ParsableByteArray parsableByteArray2 = leafAtomOfType3.data;
        parsableByteArray2.setPosition(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray2.bytesLeft() > 8) {
            int position = parsableByteArray2.getPosition();
            int i4 = parsableByteArray2.readInt();
            int i5 = parsableByteArray2.readInt() - 1;
            if (i5 >= 0 && i5 < i) {
                MdtaMetadataEntry mdtaMetadataEntryFromIlst = MetadataUtil.parseMdtaMetadataEntryFromIlst(parsableByteArray2, position + i4, strArr[i5]);
                if (mdtaMetadataEntryFromIlst != null) {
                    arrayList.add(mdtaMetadataEntryFromIlst);
                }
            } else {
                Log.m373w(TAG, "Skipped metadata with unknown key index: " + i5);
            }
            parsableByteArray2.setPosition(position + i4);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static Metadata parseUdtaMeta(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.skipBytes(12);
        while (parsableByteArray.getPosition() < i) {
            int position = parsableByteArray.getPosition();
            int i2 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1768715124) {
                parsableByteArray.setPosition(position);
                return parseIlst(parsableByteArray, position + i2);
            }
            parsableByteArray.setPosition(position + i2);
        }
        return null;
    }

    private static Metadata parseIlst(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.skipBytes(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray.getPosition() < i) {
            Metadata.Entry ilstElement = MetadataUtil.parseIlstElement(parsableByteArray);
            if (ilstElement != null) {
                arrayList.add(ilstElement);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static long parseMvhd(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        parsableByteArray.skipBytes(Atom.parseFullAtomVersion(parsableByteArray.readInt()) != 0 ? 16 : 8);
        return parsableByteArray.readUnsignedInt();
    }

    private static TkhdData parseTkhd(ParsableByteArray parsableByteArray) {
        boolean z;
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        int i = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int position = parsableByteArray.getPosition();
        int i2 = fullAtomVersion == 0 ? 4 : 8;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= i2) {
                z = true;
                break;
            }
            if (parsableByteArray.data[position + i4] != -1) {
                z = false;
                break;
            }
            i4++;
        }
        long j = C2419C.TIME_UNSET;
        if (z) {
            parsableByteArray.skipBytes(i2);
        } else {
            long unsignedInt = fullAtomVersion == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
            if (unsignedInt != 0) {
                j = unsignedInt;
            }
        }
        parsableByteArray.skipBytes(16);
        int i5 = parsableByteArray.readInt();
        int i6 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int i7 = parsableByteArray.readInt();
        int i8 = parsableByteArray.readInt();
        if (i5 == 0 && i6 == 65536 && i7 == -65536 && i8 == 0) {
            i3 = 90;
        } else if (i5 == 0 && i6 == -65536 && i7 == 65536 && i8 == 0) {
            i3 = 270;
        } else if (i5 == -65536 && i6 == 0 && i7 == 0 && i8 == -65536) {
            i3 = 180;
        }
        return new TkhdData(i, j, i3);
    }

    private static int parseHdlr(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(16);
        return parsableByteArray.readInt();
    }

    private static Pair<Long, String> parseMdhd(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        long unsignedInt = parsableByteArray.readUnsignedInt();
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 4 : 8);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        return Pair.create(Long.valueOf(unsignedInt), "" + ((char) (((unsignedShort >> 10) & 31) + 96)) + ((char) (((unsignedShort >> 5) & 31) + 96)) + ((char) ((unsignedShort & 31) + 96)));
    }

    private static StsdData parseStsd(ParsableByteArray parsableByteArray, int i, int i2, String str, DrmInitData drmInitData, boolean z) throws ParserException {
        parsableByteArray.setPosition(12);
        int i3 = parsableByteArray.readInt();
        StsdData stsdData = new StsdData(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            int position = parsableByteArray.getPosition();
            int i5 = parsableByteArray.readInt();
            Assertions.checkArgument(i5 > 0, "childAtomSize should be positive");
            int i6 = parsableByteArray.readInt();
            if (i6 == 1635148593 || i6 == 1635148595 || i6 == 1701733238 || i6 == 1836070006 || i6 == 1752589105 || i6 == 1751479857 || i6 == 1932670515 || i6 == 1987063864 || i6 == 1987063865 || i6 == 1635135537 || i6 == 1685479798 || i6 == 1685479729 || i6 == 1685481573 || i6 == 1685481521) {
                parseVideoSampleEntry(parsableByteArray, i6, position, i5, i, i2, drmInitData, stsdData, i4);
            } else if (i6 == 1836069985 || i6 == 1701733217 || i6 == 1633889587 || i6 == 1700998451 || i6 == 1633889588 || i6 == 1685353315 || i6 == 1685353317 || i6 == 1685353320 || i6 == 1685353324 || i6 == 1935764850 || i6 == 1935767394 || i6 == 1819304813 || i6 == 1936684916 || i6 == 1953984371 || i6 == 778924083 || i6 == 1634492771 || i6 == 1634492791 || i6 == 1970037111 || i6 == 1332770163 || i6 == 1716281667) {
                parseAudioSampleEntry(parsableByteArray, i6, position, i5, i, str, z, drmInitData, stsdData, i4);
            } else if (i6 == 1414810956 || i6 == 1954034535 || i6 == 2004251764 || i6 == 1937010800 || i6 == 1664495672) {
                parseTextSampleEntry(parsableByteArray, i6, position, i5, i, str, stsdData);
            } else if (i6 == 1667329389) {
                stsdData.format = Format.createSampleFormat(Integer.toString(i), MimeTypes.APPLICATION_CAMERA_MOTION, null, -1, null);
            }
            parsableByteArray.setPosition(position + i5);
        }
        return stsdData;
    }

    private static void parseTextSampleEntry(ParsableByteArray parsableByteArray, int i, int i2, int i3, int i4, String str, StsdData stsdData) throws ParserException {
        parsableByteArray.setPosition(i2 + 8 + 8);
        String str2 = MimeTypes.APPLICATION_TTML;
        List listSingletonList = null;
        long j = Long.MAX_VALUE;
        if (i != 1414810956) {
            if (i == 1954034535) {
                int i5 = (i3 - 8) - 8;
                byte[] bArr = new byte[i5];
                parsableByteArray.readBytes(bArr, 0, i5);
                listSingletonList = Collections.singletonList(bArr);
                str2 = MimeTypes.APPLICATION_TX3G;
            } else if (i == 2004251764) {
                str2 = MimeTypes.APPLICATION_MP4VTT;
            } else if (i == 1937010800) {
                j = 0;
            } else if (i == 1664495672) {
                stsdData.requiredSampleTransformation = 1;
                str2 = MimeTypes.APPLICATION_MP4CEA608;
            } else {
                throw new IllegalStateException();
            }
        }
        stsdData.format = Format.createTextSampleFormat(Integer.toString(i4), str2, null, -1, 0, str, -1, null, j, listSingletonList);
    }

    private static void parseVideoSampleEntry(ParsableByteArray parsableByteArray, int i, int i2, int i3, int i4, int i5, DrmInitData drmInitData, StsdData stsdData, int i6) throws ParserException {
        int i7 = i2;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        parsableByteArray.setPosition(i7 + 8 + 8);
        parsableByteArray.skipBytes(16);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        int unsignedShort2 = parsableByteArray.readUnsignedShort();
        parsableByteArray.skipBytes(50);
        int position = parsableByteArray.getPosition();
        int iIntValue = i;
        if (iIntValue == 1701733238) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i7, i3);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                stsdData.trackEncryptionBoxes[i6] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        DrmInitData drmInitData2 = drmInitDataCopyWithSchemeType;
        int i8 = -1;
        String str = null;
        List<byte[]> listSingletonList = null;
        byte[] projFromParent = null;
        float paspFromParent = 1.0f;
        String str2 = null;
        boolean z = false;
        while (position - i7 < i3) {
            parsableByteArray.setPosition(position);
            int position2 = parsableByteArray.getPosition();
            int i9 = parsableByteArray.readInt();
            if (i9 == 0 && parsableByteArray.getPosition() - i7 == i3) {
                break;
            }
            Assertions.checkArgument(i9 > 0, "childAtomSize should be positive");
            int i10 = parsableByteArray.readInt();
            if (i10 == 1635148611) {
                Assertions.checkState(str == null);
                parsableByteArray.setPosition(position2 + 8);
                AvcConfig avcConfig = AvcConfig.parse(parsableByteArray);
                listSingletonList = avcConfig.initializationData;
                stsdData.nalUnitLengthFieldLength = avcConfig.nalUnitLengthFieldLength;
                if (!z) {
                    paspFromParent = avcConfig.pixelWidthAspectRatio;
                }
                str = MimeTypes.VIDEO_H264;
            } else if (i10 == 1752589123) {
                Assertions.checkState(str == null);
                parsableByteArray.setPosition(position2 + 8);
                HevcConfig hevcConfig = HevcConfig.parse(parsableByteArray);
                listSingletonList = hevcConfig.initializationData;
                stsdData.nalUnitLengthFieldLength = hevcConfig.nalUnitLengthFieldLength;
                str = MimeTypes.VIDEO_H265;
            } else if (i10 == 1685480259 || i10 == 1685485123) {
                DolbyVisionConfig dolbyVisionConfig = DolbyVisionConfig.parse(parsableByteArray);
                if (dolbyVisionConfig != null) {
                    str2 = dolbyVisionConfig.codecs;
                    str = MimeTypes.VIDEO_DOLBY_VISION;
                }
            } else if (i10 == 1987076931) {
                Assertions.checkState(str == null);
                str = iIntValue == 1987063864 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
            } else if (i10 == 1635135811) {
                Assertions.checkState(str == null);
                str = MimeTypes.VIDEO_AV1;
            } else if (i10 == 1681012275) {
                Assertions.checkState(str == null);
                str = MimeTypes.VIDEO_H263;
            } else if (i10 == 1702061171) {
                Assertions.checkState(str == null);
                Pair<String, byte[]> esdsFromParent = parseEsdsFromParent(parsableByteArray, position2);
                str = (String) esdsFromParent.first;
                listSingletonList = Collections.singletonList(esdsFromParent.second);
            } else if (i10 == 1885434736) {
                paspFromParent = parsePaspFromParent(parsableByteArray, position2);
                z = true;
            } else if (i10 == 1937126244) {
                projFromParent = parseProjFromParent(parsableByteArray, position2, i9);
            } else if (i10 == 1936995172) {
                int unsignedByte = parsableByteArray.readUnsignedByte();
                parsableByteArray.skipBytes(3);
                if (unsignedByte == 0) {
                    int unsignedByte2 = parsableByteArray.readUnsignedByte();
                    if (unsignedByte2 == 0) {
                        i8 = 0;
                    } else if (unsignedByte2 == 1) {
                        i8 = 1;
                    } else if (unsignedByte2 == 2) {
                        i8 = 2;
                    } else if (unsignedByte2 == 3) {
                        i8 = 3;
                    }
                }
            }
            position += i9;
            i7 = i2;
        }
        if (str == null) {
            return;
        }
        stsdData.format = Format.createVideoSampleFormat(Integer.toString(i4), str, str2, -1, -1, unsignedShort, unsignedShort2, -1.0f, listSingletonList, i5, paspFromParent, projFromParent, i8, null, drmInitData2);
    }

    private static Pair<long[], long[]> parseEdts(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomOfType;
        if (containerAtom == null || (leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_elst)) == null) {
            return Pair.create(null, null);
        }
        ParsableByteArray parsableByteArray = leafAtomOfType.data;
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        long[] jArr = new long[unsignedIntToInt];
        long[] jArr2 = new long[unsignedIntToInt];
        for (int i = 0; i < unsignedIntToInt; i++) {
            jArr[i] = fullAtomVersion == 1 ? parsableByteArray.readUnsignedLongToLong() : parsableByteArray.readUnsignedInt();
            jArr2[i] = fullAtomVersion == 1 ? parsableByteArray.readLong() : parsableByteArray.readInt();
            if (parsableByteArray.readShort() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            parsableByteArray.skipBytes(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static float parsePaspFromParent(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.setPosition(i + 8);
        return parsableByteArray.readUnsignedIntToInt() / parsableByteArray.readUnsignedIntToInt();
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0264  */
    /* JADX WARN: Code duplicated, block: B:121:0x0270  */
    /* JADX WARN: Code duplicated, block: B:122:0x0272  */
    /* JADX WARN: Code duplicated, block: B:125:0x0279  */
    /* JADX WARN: Code duplicated, block: B:127:0x028f  */
    /* JADX WARN: Code duplicated, block: B:143:0x02a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0136  */
    /* JADX WARN: Code duplicated, block: B:87:0x013f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0141  */
    /* JADX WARN: Multi-variable type inference failed */
    private static void parseAudioSampleEntry(ParsableByteArray parsableByteArray, int i, int i2, int i3, int i4, String str, boolean z, DrmInitData drmInitData, StsdData stsdData, int i5) throws ParserException {
        int unsignedShort;
        int unsignedFixedPoint1616;
        int unsignedIntToInt;
        int i6;
        int iIntValue;
        int iIntValue2;
        int i7;
        String str2;
        byte[] bArr;
        int i8;
        boolean z2;
        int i9;
        int i10;
        int i11;
        char c;
        DrmInitData drmInitData2;
        char c2;
        int i12;
        int iFindEsdsPosition;
        byte b;
        String str3;
        int i13 = i2;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        parsableByteArray.setPosition(i13 + 8 + 8);
        int i14 = 0;
        if (z) {
            unsignedShort = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
        } else {
            parsableByteArray.skipBytes(8);
            unsignedShort = 0;
        }
        char c3 = 1;
        if (unsignedShort == 0 || unsignedShort == 1) {
            int unsignedShort2 = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
            unsignedFixedPoint1616 = parsableByteArray.readUnsignedFixedPoint1616();
            if (unsignedShort == 1) {
                parsableByteArray.skipBytes(16);
            }
            unsignedIntToInt = unsignedShort2;
        } else {
            if (unsignedShort != 2) {
                return;
            }
            parsableByteArray.skipBytes(16);
            unsignedFixedPoint1616 = (int) Math.round(parsableByteArray.readDouble());
            unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            parsableByteArray.skipBytes(20);
        }
        int position = parsableByteArray.getPosition();
        int iIntValue3 = i;
        if (iIntValue3 == 1701733217) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i13, i3);
            if (sampleEntryEncryptionData != null) {
                iIntValue3 = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                stsdData.trackEncryptionBoxes[i5] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        DrmInitData drmInitData3 = drmInitDataCopyWithSchemeType;
        char c4 = 24931;
        String str4 = MimeTypes.AUDIO_RAW;
        if (iIntValue3 == 1633889587) {
            str4 = MimeTypes.AUDIO_AC3;
        } else if (iIntValue3 == 1700998451) {
            str4 = MimeTypes.AUDIO_E_AC3;
        } else if (iIntValue3 == 1633889588) {
            str4 = MimeTypes.AUDIO_AC4;
        } else if (iIntValue3 == 1685353315) {
            str4 = MimeTypes.AUDIO_DTS;
        } else if (iIntValue3 == 1685353320 || iIntValue3 == 1685353324) {
            str4 = MimeTypes.AUDIO_DTS_HD;
        } else if (iIntValue3 == 1685353317) {
            str4 = MimeTypes.AUDIO_DTS_EXPRESS;
        } else if (iIntValue3 == 1935764850) {
            str4 = MimeTypes.AUDIO_AMR_NB;
        } else {
            if (iIntValue3 != 1935767394) {
                if (iIntValue3 == 1819304813 || iIntValue3 == 1936684916) {
                    i6 = 2;
                } else if (iIntValue3 == 1953984371) {
                    i6 = 268435456;
                } else if (iIntValue3 == 778924083) {
                    str4 = MimeTypes.AUDIO_MPEG;
                } else if (iIntValue3 == 1634492771) {
                    str4 = MimeTypes.AUDIO_ALAC;
                } else if (iIntValue3 == 1634492791) {
                    str4 = MimeTypes.AUDIO_ALAW;
                } else if (iIntValue3 == 1970037111) {
                    str4 = MimeTypes.AUDIO_MLAW;
                } else if (iIntValue3 == 1332770163) {
                    str4 = MimeTypes.AUDIO_OPUS;
                } else if (iIntValue3 == 1716281667) {
                    str4 = MimeTypes.AUDIO_FLAC;
                } else {
                    i6 = -1;
                    str4 = null;
                }
                iIntValue = unsignedFixedPoint1616;
                iIntValue2 = unsignedIntToInt;
                i7 = position;
                str2 = str4;
                bArr = null;
                while (i7 - i13 < i3) {
                    parsableByteArray.setPosition(i7);
                    i8 = parsableByteArray.readInt();
                    if (i8 > 0) {
                        z2 = c3;
                    } else {
                        z2 = i14;
                    }
                    Assertions.checkArgument(z2, "childAtomSize should be positive");
                    i9 = parsableByteArray.readInt();
                    if (i9 != 1702061171 || (z && i9 == 2002876005)) {
                        i10 = i8;
                        i11 = i7;
                        c = c4;
                        drmInitData2 = drmInitData3;
                        c2 = c3;
                        i12 = i14;
                        if (i9 == 1702061171) {
                            iFindEsdsPosition = i11;
                        } else {
                            iFindEsdsPosition = findEsdsPosition(parsableByteArray, i11, i10);
                        }
                        b = -1;
                        if (iFindEsdsPosition != -1) {
                            Pair<String, byte[]> esdsFromParent = parseEsdsFromParent(parsableByteArray, iFindEsdsPosition);
                            str3 = (String) esdsFromParent.first;
                            bArr = (byte[]) esdsFromParent.second;
                            if (MimeTypes.AUDIO_AAC.equals(str3)) {
                                Pair<Integer, Integer> aacAudioSpecificConfig = CodecSpecificDataUtil.parseAacAudioSpecificConfig(bArr);
                                iIntValue = ((Integer) aacAudioSpecificConfig.first).intValue();
                                iIntValue2 = ((Integer) aacAudioSpecificConfig.second).intValue();
                            }
                            str2 = str3;
                        }
                    } else {
                        if (i9 == 1684103987) {
                            parsableByteArray.setPosition(i7 + 8);
                            stsdData.format = Ac3Util.parseAc3AnnexFFormat(parsableByteArray, Integer.toString(i4), str, drmInitData3);
                        } else if (i9 == 1684366131) {
                            parsableByteArray.setPosition(i7 + 8);
                            stsdData.format = Ac3Util.parseEAc3AnnexFFormat(parsableByteArray, Integer.toString(i4), str, drmInitData3);
                        } else if (i9 == 1684103988) {
                            parsableByteArray.setPosition(i7 + 8);
                            stsdData.format = Ac4Util.parseAc4AnnexEFormat(parsableByteArray, Integer.toString(i4), str, drmInitData3);
                        } else {
                            if (i9 == 1684305011) {
                                drmInitData2 = drmInitData3;
                                c2 = c3;
                                i12 = i14;
                                stsdData.format = Format.createAudioSampleFormat(Integer.toString(i4), str2, null, -1, -1, iIntValue2, iIntValue, null, drmInitData2, 0, str);
                                i10 = i8;
                                i11 = i7;
                                c = 24931;
                            } else {
                                int i15 = i7;
                                drmInitData2 = drmInitData3;
                                c2 = c3;
                                i12 = i14;
                                if (i9 == 1682927731) {
                                    i10 = i8;
                                    int i16 = i10 - 8;
                                    byte[] bArr2 = opusMagic;
                                    byte[] bArr3 = new byte[bArr2.length + i16];
                                    System.arraycopy(bArr2, i12, bArr3, i12, bArr2.length);
                                    i11 = i15;
                                    parsableByteArray.setPosition(i11 + 8);
                                    parsableByteArray.readBytes(bArr3, bArr2.length, i16);
                                    bArr = bArr3;
                                } else {
                                    i10 = i8;
                                    i11 = i15;
                                    if (i9 == 1684425825) {
                                        int i17 = i10 - 12;
                                        byte[] bArr4 = new byte[i17 + 4];
                                        bArr4[i12] = 102;
                                        bArr4[c2] = 76;
                                        bArr4[2] = 97;
                                        bArr4[3] = 67;
                                        parsableByteArray.setPosition(i11 + 12);
                                        parsableByteArray.readBytes(bArr4, 4, i17);
                                        bArr = bArr4;
                                    } else {
                                        c = 24931;
                                        if (i9 == 1634492771) {
                                            int i18 = i10 - 12;
                                            byte[] bArr5 = new byte[i18];
                                            parsableByteArray.setPosition(i11 + 12);
                                            parsableByteArray.readBytes(bArr5, i12, i18);
                                            Pair<Integer, Integer> alacAudioSpecificConfig = CodecSpecificDataUtil.parseAlacAudioSpecificConfig(bArr5);
                                            iIntValue = ((Integer) alacAudioSpecificConfig.first).intValue();
                                            iIntValue2 = ((Integer) alacAudioSpecificConfig.second).intValue();
                                            bArr = bArr5;
                                        }
                                    }
                                }
                                b = -1;
                                c = 24931;
                            }
                            b = -1;
                        }
                        i10 = i8;
                        i11 = i7;
                        c = c4;
                        drmInitData2 = drmInitData3;
                        c2 = c3;
                        i12 = i14;
                        b = -1;
                    }
                    i7 = i11 + i10;
                    i14 = i12;
                    c4 = c;
                    drmInitData3 = drmInitData2;
                    c3 = c2;
                    i13 = i2;
                }
                DrmInitData drmInitData4 = drmInitData3;
                if (stsdData.format == null || str2 == null) {
                }
                stsdData.format = Format.createAudioSampleFormat(Integer.toString(i4), str2, null, -1, -1, iIntValue2, iIntValue, i6, bArr == null ? null : Collections.singletonList(bArr), drmInitData4, 0, str);
                return;
            }
            str4 = MimeTypes.AUDIO_AMR_WB;
        }
        i6 = -1;
        iIntValue = unsignedFixedPoint1616;
        iIntValue2 = unsignedIntToInt;
        i7 = position;
        str2 = str4;
        bArr = null;
        while (i7 - i13 < i3) {
            parsableByteArray.setPosition(i7);
            i8 = parsableByteArray.readInt();
            if (i8 > 0) {
                z2 = c3;
            } else {
                z2 = i14;
            }
            Assertions.checkArgument(z2, "childAtomSize should be positive");
            i9 = parsableByteArray.readInt();
            if (i9 != 1702061171) {
                i10 = i8;
                i11 = i7;
                c = c4;
                drmInitData2 = drmInitData3;
                c2 = c3;
                i12 = i14;
                if (i9 == 1702061171) {
                    iFindEsdsPosition = i11;
                } else {
                    iFindEsdsPosition = findEsdsPosition(parsableByteArray, i11, i10);
                }
                b = -1;
                if (iFindEsdsPosition != -1) {
                    Pair<String, byte[]> esdsFromParent2 = parseEsdsFromParent(parsableByteArray, iFindEsdsPosition);
                    str3 = (String) esdsFromParent2.first;
                    bArr = (byte[]) esdsFromParent2.second;
                    if (MimeTypes.AUDIO_AAC.equals(str3)) {
                        Pair<Integer, Integer> aacAudioSpecificConfig2 = CodecSpecificDataUtil.parseAacAudioSpecificConfig(bArr);
                        iIntValue = ((Integer) aacAudioSpecificConfig2.first).intValue();
                        iIntValue2 = ((Integer) aacAudioSpecificConfig2.second).intValue();
                    }
                    str2 = str3;
                }
            } else {
                i10 = i8;
                i11 = i7;
                c = c4;
                drmInitData2 = drmInitData3;
                c2 = c3;
                i12 = i14;
                if (i9 == 1702061171) {
                    iFindEsdsPosition = i11;
                } else {
                    iFindEsdsPosition = findEsdsPosition(parsableByteArray, i11, i10);
                }
                b = -1;
                if (iFindEsdsPosition != -1) {
                    Pair<String, byte[]> esdsFromParent3 = parseEsdsFromParent(parsableByteArray, iFindEsdsPosition);
                    str3 = (String) esdsFromParent3.first;
                    bArr = (byte[]) esdsFromParent3.second;
                    if (MimeTypes.AUDIO_AAC.equals(str3)) {
                        Pair<Integer, Integer> aacAudioSpecificConfig3 = CodecSpecificDataUtil.parseAacAudioSpecificConfig(bArr);
                        iIntValue = ((Integer) aacAudioSpecificConfig3.first).intValue();
                        iIntValue2 = ((Integer) aacAudioSpecificConfig3.second).intValue();
                    }
                    str2 = str3;
                }
            }
            i7 = i11 + i10;
            i14 = i12;
            c4 = c;
            drmInitData3 = drmInitData2;
            c3 = c2;
            i13 = i2;
        }
        DrmInitData drmInitData5 = drmInitData3;
        if (stsdData.format == null) {
        }
    }

    private static int findEsdsPosition(ParsableByteArray parsableByteArray, int i, int i2) {
        int position = parsableByteArray.getPosition();
        while (position - i < i2) {
            parsableByteArray.setPosition(position);
            int i3 = parsableByteArray.readInt();
            Assertions.checkArgument(i3 > 0, "childAtomSize should be positive");
            if (parsableByteArray.readInt() == 1702061171) {
                return position;
            }
            position += i3;
        }
        return -1;
    }

    private static Pair<String, byte[]> parseEsdsFromParent(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.setPosition(i + 8 + 4);
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        parsableByteArray.skipBytes(2);
        int unsignedByte = parsableByteArray.readUnsignedByte();
        if ((unsignedByte & 128) != 0) {
            parsableByteArray.skipBytes(2);
        }
        if ((unsignedByte & 64) != 0) {
            parsableByteArray.skipBytes(parsableByteArray.readUnsignedShort());
        }
        if ((unsignedByte & 32) != 0) {
            parsableByteArray.skipBytes(2);
        }
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        String mimeTypeFromMp4ObjectType = MimeTypes.getMimeTypeFromMp4ObjectType(parsableByteArray.readUnsignedByte());
        if (MimeTypes.AUDIO_MPEG.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS_HD.equals(mimeTypeFromMp4ObjectType)) {
            return Pair.create(mimeTypeFromMp4ObjectType, null);
        }
        parsableByteArray.skipBytes(12);
        parsableByteArray.skipBytes(1);
        int expandableClassSize = parseExpandableClassSize(parsableByteArray);
        byte[] bArr = new byte[expandableClassSize];
        parsableByteArray.readBytes(bArr, 0, expandableClassSize);
        return Pair.create(mimeTypeFromMp4ObjectType, bArr);
    }

    private static Pair<Integer, TrackEncryptionBox> parseSampleEntryEncryptionData(ParsableByteArray parsableByteArray, int i, int i2) {
        Pair<Integer, TrackEncryptionBox> commonEncryptionSinfFromParent;
        int position = parsableByteArray.getPosition();
        while (position - i < i2) {
            parsableByteArray.setPosition(position);
            int i3 = parsableByteArray.readInt();
            Assertions.checkArgument(i3 > 0, "childAtomSize should be positive");
            if (parsableByteArray.readInt() == 1936289382 && (commonEncryptionSinfFromParent = parseCommonEncryptionSinfFromParent(parsableByteArray, position, i3)) != null) {
                return commonEncryptionSinfFromParent;
            }
            position += i3;
        }
        return null;
    }

    static Pair<Integer, TrackEncryptionBox> parseCommonEncryptionSinfFromParent(ParsableByteArray parsableByteArray, int i, int i2) {
        int i3 = i + 8;
        int i4 = -1;
        String string = null;
        Integer numValueOf = null;
        int i5 = 0;
        while (i3 - i < i2) {
            parsableByteArray.setPosition(i3);
            int i6 = parsableByteArray.readInt();
            int i7 = parsableByteArray.readInt();
            if (i7 == 1718775137) {
                numValueOf = Integer.valueOf(parsableByteArray.readInt());
            } else if (i7 == 1935894637) {
                parsableByteArray.skipBytes(4);
                string = parsableByteArray.readString(4);
            } else if (i7 == 1935894633) {
                i4 = i3;
                i5 = i6;
            }
            i3 += i6;
        }
        if (!C2419C.CENC_TYPE_cenc.equals(string) && !C2419C.CENC_TYPE_cbc1.equals(string) && !C2419C.CENC_TYPE_cens.equals(string) && !C2419C.CENC_TYPE_cbcs.equals(string)) {
            return null;
        }
        Assertions.checkArgument(numValueOf != null, "frma atom is mandatory");
        Assertions.checkArgument(i4 != -1, "schi atom is mandatory");
        TrackEncryptionBox schiFromParent = parseSchiFromParent(parsableByteArray, i4, i5, string);
        Assertions.checkArgument(schiFromParent != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, schiFromParent);
    }

    private static TrackEncryptionBox parseSchiFromParent(ParsableByteArray parsableByteArray, int i, int i2, String str) {
        int i3;
        int i4;
        int i5 = i + 8;
        while (true) {
            byte[] bArr = null;
            if (i5 - i >= i2) {
                return null;
            }
            parsableByteArray.setPosition(i5);
            int i6 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1952804451) {
                int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
                parsableByteArray.skipBytes(1);
                if (fullAtomVersion == 0) {
                    parsableByteArray.skipBytes(1);
                    i4 = 0;
                    i3 = 0;
                } else {
                    int unsignedByte = parsableByteArray.readUnsignedByte();
                    i3 = unsignedByte & 15;
                    i4 = (unsignedByte & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                }
                boolean z = parsableByteArray.readUnsignedByte() == 1;
                int unsignedByte2 = parsableByteArray.readUnsignedByte();
                byte[] bArr2 = new byte[16];
                parsableByteArray.readBytes(bArr2, 0, 16);
                if (z && unsignedByte2 == 0) {
                    int unsignedByte3 = parsableByteArray.readUnsignedByte();
                    bArr = new byte[unsignedByte3];
                    parsableByteArray.readBytes(bArr, 0, unsignedByte3);
                }
                return new TrackEncryptionBox(z, str, unsignedByte2, bArr2, i4, i3, bArr);
            }
            i5 += i6;
        }
    }

    private static byte[] parseProjFromParent(ParsableByteArray parsableByteArray, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            parsableByteArray.setPosition(i3);
            int i4 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1886547818) {
                return Arrays.copyOfRange(parsableByteArray.data, i3, i4 + i3);
            }
            i3 += i4;
        }
        return null;
    }

    private static int parseExpandableClassSize(ParsableByteArray parsableByteArray) {
        int unsignedByte = parsableByteArray.readUnsignedByte();
        int i = unsignedByte & 127;
        while ((unsignedByte & 128) == 128) {
            unsignedByte = parsableByteArray.readUnsignedByte();
            i = (i << 7) | (unsignedByte & 127);
        }
        return i;
    }

    private static boolean canApplyEditWithGaplessInfo(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[Util.constrainValue(4, 0, length)] && jArr[Util.constrainValue(jArr.length - 4, 0, length)] < j3 && j3 <= j;
    }

    private AtomParsers() {
    }

    private static final class ChunkIterator {
        private final ParsableByteArray chunkOffsets;
        private final boolean chunkOffsetsAreLongs;
        public int index;
        public final int length;
        private int nextSamplesPerChunkChangeIndex;
        public int numSamples;
        public long offset;
        private int remainingSamplesPerChunkChanges;
        private final ParsableByteArray stsc;

        public ChunkIterator(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z) {
            this.stsc = parsableByteArray;
            this.chunkOffsets = parsableByteArray2;
            this.chunkOffsetsAreLongs = z;
            parsableByteArray2.setPosition(12);
            this.length = parsableByteArray2.readUnsignedIntToInt();
            parsableByteArray.setPosition(12);
            this.remainingSamplesPerChunkChanges = parsableByteArray.readUnsignedIntToInt();
            Assertions.checkState(parsableByteArray.readInt() == 1, "first_chunk must be 1");
            this.index = -1;
        }

        public boolean moveNext() {
            int i = this.index + 1;
            this.index = i;
            if (i == this.length) {
                return false;
            }
            this.offset = this.chunkOffsetsAreLongs ? this.chunkOffsets.readUnsignedLongToLong() : this.chunkOffsets.readUnsignedInt();
            if (this.index == this.nextSamplesPerChunkChangeIndex) {
                this.numSamples = this.stsc.readUnsignedIntToInt();
                this.stsc.skipBytes(4);
                int i2 = this.remainingSamplesPerChunkChanges - 1;
                this.remainingSamplesPerChunkChanges = i2;
                this.nextSamplesPerChunkChangeIndex = i2 > 0 ? this.stsc.readUnsignedIntToInt() - 1 : -1;
            }
            return true;
        }
    }

    private static final class TkhdData {
        private final long duration;

        /* JADX INFO: renamed from: id */
        private final int f1798id;
        private final int rotationDegrees;

        public TkhdData(int i, long j, int i2) {
            this.f1798id = i;
            this.duration = j;
            this.rotationDegrees = i2;
        }
    }

    private static final class StsdData {
        public static final int STSD_HEADER_SIZE = 8;
        public Format format;
        public int nalUnitLengthFieldLength;
        public int requiredSampleTransformation = 0;
        public final TrackEncryptionBox[] trackEncryptionBoxes;

        public StsdData(int i) {
            this.trackEncryptionBoxes = new TrackEncryptionBox[i];
        }
    }

    static final class StszSampleSizeBox implements SampleSizeBox {
        private final ParsableByteArray data;
        private final int fixedSampleSize;
        private final int sampleCount;

        public StszSampleSizeBox(Atom.LeafAtom leafAtom) {
            ParsableByteArray parsableByteArray = leafAtom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fixedSampleSize = parsableByteArray.readUnsignedIntToInt();
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i = this.fixedSampleSize;
            return i == 0 ? this.data.readUnsignedIntToInt() : i;
        }

        @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public boolean isFixedSampleSize() {
            return this.fixedSampleSize != 0;
        }
    }

    static final class Stz2SampleSizeBox implements SampleSizeBox {
        private int currentByte;
        private final ParsableByteArray data;
        private final int fieldSize;
        private final int sampleCount;
        private int sampleIndex;

        @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public boolean isFixedSampleSize() {
            return false;
        }

        public Stz2SampleSizeBox(Atom.LeafAtom leafAtom) {
            ParsableByteArray parsableByteArray = leafAtom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fieldSize = parsableByteArray.readUnsignedIntToInt() & 255;
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i = this.fieldSize;
            if (i == 8) {
                return this.data.readUnsignedByte();
            }
            if (i == 16) {
                return this.data.readUnsignedShort();
            }
            int i2 = this.sampleIndex;
            this.sampleIndex = i2 + 1;
            if (i2 % 2 == 0) {
                int unsignedByte = this.data.readUnsignedByte();
                this.currentByte = unsignedByte;
                return (unsignedByte & PsExtractor.VIDEO_STREAM_MASK) >> 4;
            }
            return this.currentByte & 15;
        }
    }
}
