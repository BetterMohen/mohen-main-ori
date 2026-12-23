package org.bouncycastle.asn1.cryptopro;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;

/* JADX INFO: loaded from: classes2.dex */
public class ECGOST3410ParamSetParameters extends ASN1Object {

    /* JADX INFO: renamed from: a */
    ASN1Integer f822a;

    /* JADX INFO: renamed from: b */
    ASN1Integer f823b;

    /* JADX INFO: renamed from: p */
    ASN1Integer f824p;

    /* JADX INFO: renamed from: q */
    ASN1Integer f825q;

    /* JADX INFO: renamed from: x */
    ASN1Integer f826x;

    /* JADX INFO: renamed from: y */
    ASN1Integer f827y;

    public ECGOST3410ParamSetParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, int i, BigInteger bigInteger5) {
        this.f822a = new ASN1Integer(bigInteger);
        this.f823b = new ASN1Integer(bigInteger2);
        this.f824p = new ASN1Integer(bigInteger3);
        this.f825q = new ASN1Integer(bigInteger4);
        this.f826x = new ASN1Integer(i);
        this.f827y = new ASN1Integer(bigInteger5);
    }

    public ECGOST3410ParamSetParameters(ASN1Sequence aSN1Sequence) {
        Enumeration objects = aSN1Sequence.getObjects();
        this.f822a = (ASN1Integer) objects.nextElement();
        this.f823b = (ASN1Integer) objects.nextElement();
        this.f824p = (ASN1Integer) objects.nextElement();
        this.f825q = (ASN1Integer) objects.nextElement();
        this.f826x = (ASN1Integer) objects.nextElement();
        this.f827y = (ASN1Integer) objects.nextElement();
    }

    public static ECGOST3410ParamSetParameters getInstance(Object obj) {
        if (obj == null || (obj instanceof ECGOST3410ParamSetParameters)) {
            return (ECGOST3410ParamSetParameters) obj;
        }
        if (obj instanceof ASN1Sequence) {
            return new ECGOST3410ParamSetParameters((ASN1Sequence) obj);
        }
        throw new IllegalArgumentException("Invalid GOST3410Parameter: " + obj.getClass().getName());
    }

    public static ECGOST3410ParamSetParameters getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        return getInstance(ASN1Sequence.getInstance(aSN1TaggedObject, z));
    }

    public BigInteger getA() {
        return this.f822a.getPositiveValue();
    }

    public BigInteger getP() {
        return this.f824p.getPositiveValue();
    }

    public BigInteger getQ() {
        return this.f825q.getPositiveValue();
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(6);
        aSN1EncodableVector.add(this.f822a);
        aSN1EncodableVector.add(this.f823b);
        aSN1EncodableVector.add(this.f824p);
        aSN1EncodableVector.add(this.f825q);
        aSN1EncodableVector.add(this.f826x);
        aSN1EncodableVector.add(this.f827y);
        return new DERSequence(aSN1EncodableVector);
    }
}
