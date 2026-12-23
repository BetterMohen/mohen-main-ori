package org.bouncycastle.asn1.util;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1ApplicationSpecific;
import org.bouncycastle.asn1.ASN1Boolean;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1Enumerated;
import org.bouncycastle.asn1.ASN1External;
import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.ASN1UTCTime;
import org.bouncycastle.asn1.BERApplicationSpecific;
import org.bouncycastle.asn1.BEROctetString;
import org.bouncycastle.asn1.BERSequence;
import org.bouncycastle.asn1.BERSet;
import org.bouncycastle.asn1.BERTaggedObject;
import org.bouncycastle.asn1.DERApplicationSpecific;
import org.bouncycastle.asn1.DERBMPString;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.DERGraphicString;
import org.bouncycastle.asn1.DERIA5String;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.DERPrintableString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERSet;
import org.bouncycastle.asn1.DERT61String;
import org.bouncycastle.asn1.DERUTF8String;
import org.bouncycastle.asn1.DERVideotexString;
import org.bouncycastle.asn1.DERVisibleString;
import org.bouncycastle.asn1.DLApplicationSpecific;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.Hex;

/* JADX INFO: loaded from: classes2.dex */
public class ASN1Dump {
    private static final int SAMPLE_SIZE = 32;
    private static final String TAB = "    ";

    static void _dumpAsString(String str, boolean z, ASN1Primitive aSN1Primitive, StringBuffer stringBuffer) {
        StringBuilder sbAppend;
        StringBuilder sbAppend2;
        BigInteger value;
        String str2;
        String strOutputApplicationSpecific;
        StringBuilder sbAppend3;
        String time;
        StringBuilder sbAppend4;
        StringBuilder sbAppend5;
        int length;
        String str3;
        String str4;
        String strLineSeparator = Strings.lineSeparator();
        if (aSN1Primitive instanceof ASN1Sequence) {
            Enumeration objects = ((ASN1Sequence) aSN1Primitive).getObjects();
            String str5 = str + TAB;
            stringBuffer.append(str);
            if (aSN1Primitive instanceof BERSequence) {
                str4 = "BER Sequence";
            } else {
                str4 = aSN1Primitive instanceof DERSequence ? "DER Sequence" : "Sequence";
            }
            stringBuffer.append(str4);
            while (true) {
                stringBuffer.append(strLineSeparator);
                while (objects.hasMoreElements()) {
                    Object objNextElement = objects.nextElement();
                    if (objNextElement == null || objNextElement.equals(DERNull.INSTANCE)) {
                        stringBuffer.append(str5);
                        stringBuffer.append("NULL");
                    } else {
                        _dumpAsString(str5, z, objNextElement instanceof ASN1Primitive ? (ASN1Primitive) objNextElement : ((ASN1Encodable) objNextElement).toASN1Primitive(), stringBuffer);
                    }
                }
                return;
            }
        }
        if (aSN1Primitive instanceof ASN1TaggedObject) {
            String str6 = str + TAB;
            stringBuffer.append(str);
            stringBuffer.append(aSN1Primitive instanceof BERTaggedObject ? "BER Tagged [" : "Tagged [");
            ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) aSN1Primitive;
            stringBuffer.append(Integer.toString(aSN1TaggedObject.getTagNo()));
            stringBuffer.append(']');
            if (!aSN1TaggedObject.isExplicit()) {
                stringBuffer.append(" IMPLICIT ");
            }
            stringBuffer.append(strLineSeparator);
            _dumpAsString(str6, z, aSN1TaggedObject.getObject(), stringBuffer);
            return;
        }
        if (aSN1Primitive instanceof ASN1Set) {
            Enumeration objects2 = ((ASN1Set) aSN1Primitive).getObjects();
            String str7 = str + TAB;
            stringBuffer.append(str);
            if (aSN1Primitive instanceof BERSet) {
                str3 = "BER Set";
            } else {
                str3 = aSN1Primitive instanceof DERSet ? "DER Set" : "Set";
            }
            stringBuffer.append(str3);
            while (true) {
                stringBuffer.append(strLineSeparator);
                while (objects2.hasMoreElements()) {
                    Object objNextElement2 = objects2.nextElement();
                    if (objNextElement2 == null) {
                        stringBuffer.append(str7);
                        stringBuffer.append("NULL");
                    } else {
                        _dumpAsString(str7, z, objNextElement2 instanceof ASN1Primitive ? (ASN1Primitive) objNextElement2 : ((ASN1Encodable) objNextElement2).toASN1Primitive(), stringBuffer);
                    }
                }
                return;
            }
        }
        if (aSN1Primitive instanceof ASN1OctetString) {
            ASN1OctetString aSN1OctetString = (ASN1OctetString) aSN1Primitive;
            if (aSN1Primitive instanceof BEROctetString) {
                sbAppend5 = new StringBuilder().append(str).append("BER Constructed Octet String[");
                length = aSN1OctetString.getOctets().length;
            } else {
                sbAppend5 = new StringBuilder().append(str).append("DER Octet String[");
                length = aSN1OctetString.getOctets().length;
            }
            stringBuffer.append(sbAppend5.append(length).append("] ").toString());
            if (z) {
                strOutputApplicationSpecific = dumpBinaryDataAsString(str, aSN1OctetString.getOctets());
                stringBuffer.append(strOutputApplicationSpecific);
            }
            stringBuffer.append(strLineSeparator);
            return;
        }
        if (aSN1Primitive instanceof ASN1ObjectIdentifier) {
            sbAppend4 = new StringBuilder().append(str).append("ObjectIdentifier(").append(((ASN1ObjectIdentifier) aSN1Primitive).getId());
        } else if (aSN1Primitive instanceof ASN1Boolean) {
            sbAppend4 = new StringBuilder().append(str).append("Boolean(").append(((ASN1Boolean) aSN1Primitive).isTrue());
        } else {
            if (!(aSN1Primitive instanceof ASN1Integer)) {
                if (aSN1Primitive instanceof DERBitString) {
                    DERBitString dERBitString = (DERBitString) aSN1Primitive;
                    stringBuffer.append(str + "DER Bit String[" + dERBitString.getBytes().length + ", " + dERBitString.getPadBits() + "] ");
                    if (z) {
                        strOutputApplicationSpecific = dumpBinaryDataAsString(str, dERBitString.getBytes());
                    }
                    stringBuffer.append(strLineSeparator);
                    return;
                }
                if (aSN1Primitive instanceof DERIA5String) {
                    sbAppend3 = new StringBuilder().append(str).append("IA5String(");
                    time = ((DERIA5String) aSN1Primitive).getString();
                } else if (aSN1Primitive instanceof DERUTF8String) {
                    sbAppend3 = new StringBuilder().append(str).append("UTF8String(");
                    time = ((DERUTF8String) aSN1Primitive).getString();
                } else if (aSN1Primitive instanceof DERPrintableString) {
                    sbAppend3 = new StringBuilder().append(str).append("PrintableString(");
                    time = ((DERPrintableString) aSN1Primitive).getString();
                } else if (aSN1Primitive instanceof DERVisibleString) {
                    sbAppend3 = new StringBuilder().append(str).append("VisibleString(");
                    time = ((DERVisibleString) aSN1Primitive).getString();
                } else if (aSN1Primitive instanceof DERBMPString) {
                    sbAppend3 = new StringBuilder().append(str).append("BMPString(");
                    time = ((DERBMPString) aSN1Primitive).getString();
                } else if (aSN1Primitive instanceof DERT61String) {
                    sbAppend3 = new StringBuilder().append(str).append("T61String(");
                    time = ((DERT61String) aSN1Primitive).getString();
                } else if (aSN1Primitive instanceof DERGraphicString) {
                    sbAppend3 = new StringBuilder().append(str).append("GraphicString(");
                    time = ((DERGraphicString) aSN1Primitive).getString();
                } else if (aSN1Primitive instanceof DERVideotexString) {
                    sbAppend3 = new StringBuilder().append(str).append("VideotexString(");
                    time = ((DERVideotexString) aSN1Primitive).getString();
                } else if (aSN1Primitive instanceof ASN1UTCTime) {
                    sbAppend3 = new StringBuilder().append(str).append("UTCTime(");
                    time = ((ASN1UTCTime) aSN1Primitive).getTime();
                } else if (aSN1Primitive instanceof ASN1GeneralizedTime) {
                    sbAppend3 = new StringBuilder().append(str).append("GeneralizedTime(");
                    time = ((ASN1GeneralizedTime) aSN1Primitive).getTime();
                } else {
                    if (aSN1Primitive instanceof BERApplicationSpecific) {
                        str2 = ASN1Encoding.BER;
                    } else if (aSN1Primitive instanceof DERApplicationSpecific) {
                        str2 = ASN1Encoding.DER;
                    } else if (aSN1Primitive instanceof DLApplicationSpecific) {
                        str2 = "";
                    } else {
                        if (aSN1Primitive instanceof ASN1Enumerated) {
                            sbAppend2 = new StringBuilder().append(str).append("DER Enumerated(");
                            value = ((ASN1Enumerated) aSN1Primitive).getValue();
                        } else {
                            if (aSN1Primitive instanceof ASN1External) {
                                ASN1External aSN1External = (ASN1External) aSN1Primitive;
                                stringBuffer.append(str + "External " + strLineSeparator);
                                String str8 = str + TAB;
                                if (aSN1External.getDirectReference() != null) {
                                    stringBuffer.append(str8 + "Direct Reference: " + aSN1External.getDirectReference().getId() + strLineSeparator);
                                }
                                if (aSN1External.getIndirectReference() != null) {
                                    stringBuffer.append(str8 + "Indirect Reference: " + aSN1External.getIndirectReference().toString() + strLineSeparator);
                                }
                                if (aSN1External.getDataValueDescriptor() != null) {
                                    _dumpAsString(str8, z, aSN1External.getDataValueDescriptor(), stringBuffer);
                                }
                                stringBuffer.append(str8 + "Encoding: " + aSN1External.getEncoding() + strLineSeparator);
                                _dumpAsString(str8, z, aSN1External.getExternalContent(), stringBuffer);
                                return;
                            }
                            sbAppend = new StringBuilder().append(str).append(aSN1Primitive.toString());
                        }
                        strOutputApplicationSpecific = sbAppend.append(strLineSeparator).toString();
                    }
                    strOutputApplicationSpecific = outputApplicationSpecific(str2, str, z, aSN1Primitive, strLineSeparator);
                }
                sbAppend = sbAppend3.append(time).append(") ");
                strOutputApplicationSpecific = sbAppend.append(strLineSeparator).toString();
                stringBuffer.append(strOutputApplicationSpecific);
            }
            sbAppend2 = new StringBuilder().append(str).append("Integer(");
            value = ((ASN1Integer) aSN1Primitive).getValue();
            sbAppend4 = sbAppend2.append(value);
        }
        sbAppend = sbAppend4.append(LatexConstant.Parenthesis_Right);
        strOutputApplicationSpecific = sbAppend.append(strLineSeparator).toString();
        stringBuffer.append(strOutputApplicationSpecific);
    }

    private static String calculateAscString(byte[] bArr, int i, int i2) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i3 = i; i3 != i + i2; i3++) {
            if (bArr[i3] >= 32 && bArr[i3] <= 126) {
                stringBuffer.append((char) bArr[i3]);
            }
        }
        return stringBuffer.toString();
    }

    public static String dumpAsString(Object obj) {
        return dumpAsString(obj, false);
    }

    public static String dumpAsString(Object obj, boolean z) {
        ASN1Primitive aSN1Primitive;
        StringBuffer stringBuffer = new StringBuffer();
        if (obj instanceof ASN1Primitive) {
            aSN1Primitive = (ASN1Primitive) obj;
        } else {
            if (!(obj instanceof ASN1Encodable)) {
                return "unknown object type " + obj.toString();
            }
            aSN1Primitive = ((ASN1Encodable) obj).toASN1Primitive();
        }
        _dumpAsString("", z, aSN1Primitive, stringBuffer);
        return stringBuffer.toString();
    }

    private static String dumpBinaryDataAsString(String str, byte[] bArr) {
        String strCalculateAscString;
        String strLineSeparator = Strings.lineSeparator();
        StringBuffer stringBuffer = new StringBuffer();
        String str2 = str + TAB;
        stringBuffer.append(strLineSeparator);
        for (int i = 0; i < bArr.length; i += 32) {
            int length = bArr.length - i;
            stringBuffer.append(str2);
            if (length > 32) {
                stringBuffer.append(Strings.fromByteArray(Hex.encode(bArr, i, 32)));
                stringBuffer.append(TAB);
                strCalculateAscString = calculateAscString(bArr, i, 32);
            } else {
                stringBuffer.append(Strings.fromByteArray(Hex.encode(bArr, i, bArr.length - i)));
                for (int length2 = bArr.length - i; length2 != 32; length2++) {
                    stringBuffer.append("  ");
                }
                stringBuffer.append(TAB);
                strCalculateAscString = calculateAscString(bArr, i, bArr.length - i);
            }
            stringBuffer.append(strCalculateAscString);
            stringBuffer.append(strLineSeparator);
        }
        return stringBuffer.toString();
    }

    private static String outputApplicationSpecific(String str, String str2, boolean z, ASN1Primitive aSN1Primitive, String str3) {
        ASN1ApplicationSpecific aSN1ApplicationSpecific = ASN1ApplicationSpecific.getInstance(aSN1Primitive);
        StringBuffer stringBuffer = new StringBuffer();
        if (!aSN1ApplicationSpecific.isConstructed()) {
            return str2 + str + " ApplicationSpecific[" + aSN1ApplicationSpecific.getApplicationTag() + "] (" + Strings.fromByteArray(Hex.encode(aSN1ApplicationSpecific.getContents())) + LatexConstant.Parenthesis_Right + str3;
        }
        try {
            ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(aSN1ApplicationSpecific.getObject(16));
            stringBuffer.append(str2 + str + " ApplicationSpecific[" + aSN1ApplicationSpecific.getApplicationTag() + LatexConstant.Bracket_Right + str3);
            Enumeration objects = aSN1Sequence.getObjects();
            while (objects.hasMoreElements()) {
                _dumpAsString(str2 + TAB, z, (ASN1Primitive) objects.nextElement(), stringBuffer);
            }
        } catch (IOException e) {
            stringBuffer.append(e);
        }
        return stringBuffer.toString();
    }
}
