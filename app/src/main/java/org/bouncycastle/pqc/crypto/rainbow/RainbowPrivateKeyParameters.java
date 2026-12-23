package org.bouncycastle.pqc.crypto.rainbow;

/* JADX INFO: loaded from: classes3.dex */
public class RainbowPrivateKeyParameters extends RainbowKeyParameters {
    private short[][] A1inv;
    private short[][] A2inv;

    /* JADX INFO: renamed from: b1 */
    private short[] f1734b1;

    /* JADX INFO: renamed from: b2 */
    private short[] f1735b2;
    private Layer[] layers;

    /* JADX INFO: renamed from: vi */
    private int[] f1736vi;

    public RainbowPrivateKeyParameters(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, Layer[] layerArr) {
        super(true, iArr[iArr.length - 1] - iArr[0]);
        this.A1inv = sArr;
        this.f1734b1 = sArr2;
        this.A2inv = sArr3;
        this.f1735b2 = sArr4;
        this.f1736vi = iArr;
        this.layers = layerArr;
    }

    public short[] getB1() {
        return this.f1734b1;
    }

    public short[] getB2() {
        return this.f1735b2;
    }

    public short[][] getInvA1() {
        return this.A1inv;
    }

    public short[][] getInvA2() {
        return this.A2inv;
    }

    public Layer[] getLayers() {
        return this.layers;
    }

    public int[] getVi() {
        return this.f1736vi;
    }
}
