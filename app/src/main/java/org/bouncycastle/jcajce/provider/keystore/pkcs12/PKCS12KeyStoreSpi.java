package org.bouncycastle.jcajce.provider.keystore.pkcs12;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Vector;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.BEROctetString;
import org.bouncycastle.asn1.BERSequence;
import org.bouncycastle.asn1.DERBMPString;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERSet;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.cryptopro.GOST28147Parameters;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.ntt.NTTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.AuthenticatedSafe;
import org.bouncycastle.asn1.pkcs.CertBag;
import org.bouncycastle.asn1.pkcs.ContentInfo;
import org.bouncycastle.asn1.pkcs.EncryptedData;
import org.bouncycastle.asn1.pkcs.EncryptedPrivateKeyInfo;
import org.bouncycastle.asn1.pkcs.MacData;
import org.bouncycastle.asn1.pkcs.PBES2Parameters;
import org.bouncycastle.asn1.pkcs.PBKDF2Params;
import org.bouncycastle.asn1.pkcs.PKCS12PBEParams;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.Pfx;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.pkcs.SafeBag;
import org.bouncycastle.asn1.util.ASN1Dump;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.AuthorityKeyIdentifier;
import org.bouncycastle.asn1.x509.DigestInfo;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.SubjectKeyIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.util.DigestFactory;
import org.bouncycastle.jcajce.PKCS12Key;
import org.bouncycastle.jcajce.PKCS12StoreParameter;
import org.bouncycastle.jcajce.spec.GOST28147ParameterSpec;
import org.bouncycastle.jcajce.spec.PBKDF2KeySpec;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.DefaultJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.interfaces.BCKeyStore;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.provider.JDKPKCS12StoreParameter;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Integers;
import org.bouncycastle.util.Properties;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.Hex;

/* JADX INFO: loaded from: classes2.dex */
public class PKCS12KeyStoreSpi extends KeyStoreSpi implements PKCSObjectIdentifiers, X509ObjectIdentifiers, BCKeyStore {
    static final int CERTIFICATE = 1;
    static final int KEY = 2;
    static final int KEY_PRIVATE = 0;
    static final int KEY_PUBLIC = 1;
    static final int KEY_SECRET = 2;
    private static final int MIN_ITERATIONS = 51200;
    static final int NULL = 0;
    static final String PKCS12_MAX_IT_COUNT_PROPERTY = "org.bouncycastle.pkcs12.max_it_count";
    private static final int SALT_SIZE = 20;
    static final int SEALED = 4;
    static final int SECRET = 3;
    private static final DefaultSecretKeyProvider keySizeProvider = new DefaultSecretKeyProvider();
    private ASN1ObjectIdentifier certAlgorithm;
    private CertificateFactory certFact;
    private IgnoresCaseHashtable certs;
    private ASN1ObjectIdentifier keyAlgorithm;
    private IgnoresCaseHashtable keys;
    private final JcaJceHelper helper = new BCJcaJceHelper();
    private Hashtable localIds = new Hashtable();
    private Hashtable chainCerts = new Hashtable();
    private Hashtable keyCerts = new Hashtable();
    protected SecureRandom random = CryptoServicesRegistrar.getSecureRandom();
    private AlgorithmIdentifier macAlgorithm = new AlgorithmIdentifier(OIWObjectIdentifiers.idSHA1, DERNull.INSTANCE);
    private int itCount = 102400;
    private int saltLength = 20;

    public static class BCPKCS12KeyStore extends PKCS12KeyStoreSpi {
        public BCPKCS12KeyStore() {
            super(new BCJcaJceHelper(), pbeWithSHAAnd3_KeyTripleDES_CBC, pbeWithSHAAnd40BitRC2_CBC);
        }
    }

    public static class BCPKCS12KeyStore3DES extends PKCS12KeyStoreSpi {
        public BCPKCS12KeyStore3DES() {
            super(new BCJcaJceHelper(), pbeWithSHAAnd3_KeyTripleDES_CBC, pbeWithSHAAnd3_KeyTripleDES_CBC);
        }
    }

    private class CertId {

        /* JADX INFO: renamed from: id */
        byte[] f1443id;

        CertId(PublicKey publicKey) {
            this.f1443id = PKCS12KeyStoreSpi.this.createSubjectKeyId(publicKey).getKeyIdentifier();
        }

        CertId(byte[] bArr) {
            this.f1443id = bArr;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof CertId) {
                return Arrays.areEqual(this.f1443id, ((CertId) obj).f1443id);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f1443id);
        }
    }

    public static class DefPKCS12KeyStore extends PKCS12KeyStoreSpi {
        public DefPKCS12KeyStore() {
            super(new DefaultJcaJceHelper(), pbeWithSHAAnd3_KeyTripleDES_CBC, pbeWithSHAAnd40BitRC2_CBC);
        }
    }

    public static class DefPKCS12KeyStore3DES extends PKCS12KeyStoreSpi {
        public DefPKCS12KeyStore3DES() {
            super(new DefaultJcaJceHelper(), pbeWithSHAAnd3_KeyTripleDES_CBC, pbeWithSHAAnd3_KeyTripleDES_CBC);
        }
    }

    private static class DefaultSecretKeyProvider {
        private final Map KEY_SIZES;

        DefaultSecretKeyProvider() {
            HashMap map = new HashMap();
            map.put(new ASN1ObjectIdentifier("1.2.840.113533.7.66.10"), Integers.valueOf(128));
            map.put(PKCSObjectIdentifiers.des_EDE3_CBC, Integers.valueOf(192));
            map.put(NISTObjectIdentifiers.id_aes128_CBC, Integers.valueOf(128));
            map.put(NISTObjectIdentifiers.id_aes192_CBC, Integers.valueOf(192));
            map.put(NISTObjectIdentifiers.id_aes256_CBC, Integers.valueOf(256));
            map.put(NTTObjectIdentifiers.id_camellia128_cbc, Integers.valueOf(128));
            map.put(NTTObjectIdentifiers.id_camellia192_cbc, Integers.valueOf(192));
            map.put(NTTObjectIdentifiers.id_camellia256_cbc, Integers.valueOf(256));
            map.put(CryptoProObjectIdentifiers.gostR28147_gcfb, Integers.valueOf(256));
            this.KEY_SIZES = Collections.unmodifiableMap(map);
        }

        public int getKeySize(AlgorithmIdentifier algorithmIdentifier) {
            Integer num = (Integer) this.KEY_SIZES.get(algorithmIdentifier.getAlgorithm());
            if (num != null) {
                return num.intValue();
            }
            return -1;
        }
    }

    private static class IgnoresCaseHashtable {
        private Hashtable keys;
        private Hashtable orig;

        private IgnoresCaseHashtable() {
            this.orig = new Hashtable();
            this.keys = new Hashtable();
        }

        public Enumeration elements() {
            return this.orig.elements();
        }

        public Object get(String str) {
            String str2 = (String) this.keys.get(str == null ? null : Strings.toLowerCase(str));
            if (str2 == null) {
                return null;
            }
            return this.orig.get(str2);
        }

        public Enumeration keys() {
            return this.orig.keys();
        }

        public void put(String str, Object obj) {
            String lowerCase = str == null ? null : Strings.toLowerCase(str);
            String str2 = (String) this.keys.get(lowerCase);
            if (str2 != null) {
                this.orig.remove(str2);
            }
            this.keys.put(lowerCase, str);
            this.orig.put(str, obj);
        }

        public Object remove(String str) {
            String str2 = (String) this.keys.remove(str == null ? null : Strings.toLowerCase(str));
            if (str2 == null) {
                return null;
            }
            return this.orig.remove(str2);
        }

        public int size() {
            return this.orig.size();
        }
    }

    public PKCS12KeyStoreSpi(JcaJceHelper jcaJceHelper, ASN1ObjectIdentifier aSN1ObjectIdentifier, ASN1ObjectIdentifier aSN1ObjectIdentifier2) {
        this.keys = new IgnoresCaseHashtable();
        this.certs = new IgnoresCaseHashtable();
        this.keyAlgorithm = aSN1ObjectIdentifier;
        this.certAlgorithm = aSN1ObjectIdentifier2;
        try {
            this.certFact = jcaJceHelper.createCertificateFactory("X.509");
        } catch (Exception e) {
            throw new IllegalArgumentException("can't create cert factory - " + e.toString());
        }
    }

    private byte[] calculatePbeMac(ASN1ObjectIdentifier aSN1ObjectIdentifier, byte[] bArr, int i, char[] cArr, boolean z, byte[] bArr2) throws Exception {
        PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(bArr, i);
        Mac macCreateMac = this.helper.createMac(aSN1ObjectIdentifier.getId());
        macCreateMac.init(new PKCS12Key(cArr, z), pBEParameterSpec);
        macCreateMac.update(bArr2);
        return macCreateMac.doFinal();
    }

    private Cipher createCipher(int i, char[] cArr, AlgorithmIdentifier algorithmIdentifier) throws NoSuchPaddingException, InvalidKeySpecException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec gOST28147ParameterSpec;
        PBES2Parameters pBES2Parameters = PBES2Parameters.getInstance(algorithmIdentifier.getParameters());
        PBKDF2Params pBKDF2Params = PBKDF2Params.getInstance(pBES2Parameters.getKeyDerivationFunc().getParameters());
        AlgorithmIdentifier algorithmIdentifier2 = AlgorithmIdentifier.getInstance(pBES2Parameters.getEncryptionScheme());
        SecretKeyFactory secretKeyFactoryCreateSecretKeyFactory = this.helper.createSecretKeyFactory(pBES2Parameters.getKeyDerivationFunc().getAlgorithm().getId());
        SecretKey secretKeyGenerateSecret = pBKDF2Params.isDefaultPrf() ? secretKeyFactoryCreateSecretKeyFactory.generateSecret(new PBEKeySpec(cArr, pBKDF2Params.getSalt(), validateIterationCount(pBKDF2Params.getIterationCount()), keySizeProvider.getKeySize(algorithmIdentifier2))) : secretKeyFactoryCreateSecretKeyFactory.generateSecret(new PBKDF2KeySpec(cArr, pBKDF2Params.getSalt(), validateIterationCount(pBKDF2Params.getIterationCount()), keySizeProvider.getKeySize(algorithmIdentifier2), pBKDF2Params.getPrf()));
        Cipher cipher = Cipher.getInstance(pBES2Parameters.getEncryptionScheme().getAlgorithm().getId());
        ASN1Encodable parameters = pBES2Parameters.getEncryptionScheme().getParameters();
        if (parameters instanceof ASN1OctetString) {
            gOST28147ParameterSpec = new IvParameterSpec(ASN1OctetString.getInstance(parameters).getOctets());
        } else {
            GOST28147Parameters gOST28147Parameters = GOST28147Parameters.getInstance(parameters);
            gOST28147ParameterSpec = new GOST28147ParameterSpec(gOST28147Parameters.getEncryptionParamSet(), gOST28147Parameters.getIV());
        }
        cipher.init(i, secretKeyGenerateSecret, gOST28147ParameterSpec);
        return cipher;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private SafeBag createSafeBag(String str, Certificate certificate) throws CertificateEncodingException {
        CertBag certBag = new CertBag(x509Certificate, new DEROctetString(certificate.getEncoded()));
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        boolean z = false;
        if (certificate instanceof PKCS12BagAttributeCarrier) {
            PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier = (PKCS12BagAttributeCarrier) certificate;
            DERBMPString dERBMPString = (DERBMPString) pKCS12BagAttributeCarrier.getBagAttribute(pkcs_9_at_friendlyName);
            if ((dERBMPString == null || !dERBMPString.getString().equals(str)) && str != null) {
                pKCS12BagAttributeCarrier.setBagAttribute(pkcs_9_at_friendlyName, new DERBMPString(str));
            }
            Enumeration bagAttributeKeys = pKCS12BagAttributeCarrier.getBagAttributeKeys();
            while (bagAttributeKeys.hasMoreElements()) {
                ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) bagAttributeKeys.nextElement();
                if (!aSN1ObjectIdentifier.equals((ASN1Primitive) PKCSObjectIdentifiers.pkcs_9_at_localKeyId)) {
                    ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector();
                    aSN1EncodableVector2.add(aSN1ObjectIdentifier);
                    aSN1EncodableVector2.add(new DERSet(pKCS12BagAttributeCarrier.getBagAttribute(aSN1ObjectIdentifier)));
                    aSN1EncodableVector.add(new DERSequence(aSN1EncodableVector2));
                    z = true;
                }
            }
        }
        if (!z) {
            ASN1EncodableVector aSN1EncodableVector3 = new ASN1EncodableVector();
            aSN1EncodableVector3.add(pkcs_9_at_friendlyName);
            aSN1EncodableVector3.add(new DERSet(new DERBMPString(str)));
            aSN1EncodableVector.add(new DERSequence(aSN1EncodableVector3));
        }
        return new SafeBag(certBag, certBag.toASN1Primitive(), new DERSet(aSN1EncodableVector));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SubjectKeyIdentifier createSubjectKeyId(PublicKey publicKey) {
        try {
            return new SubjectKeyIdentifier(getDigest(SubjectPublicKeyInfo.getInstance(publicKey.getEncoded())));
        } catch (Exception unused) {
            throw new RuntimeException("error creating key");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.Hashtable] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.Hashtable] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.Object, java.security.cert.Certificate] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object, java.security.cert.Certificate] */
    private void doStore(OutputStream outputStream, char[] cArr, boolean z) throws IOException {
        String str;
        boolean z2;
        boolean z3;
        int size = this.keys.size();
        String str2 = ASN1Encoding.BER;
        if (size != 0) {
            Objects.requireNonNull(cArr, "no password supplied for PKCS#12 KeyStore");
        } else if (cArr == null) {
            Enumeration enumerationKeys = this.certs.keys();
            ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
            while (enumerationKeys.hasMoreElements()) {
                try {
                    String str3 = (String) enumerationKeys.nextElement();
                    aSN1EncodableVector.add(createSafeBag(str3, (Certificate) this.certs.get(str3)));
                } catch (CertificateEncodingException e) {
                    throw new IOException("Error encoding certificate: " + e.toString());
                }
            }
            ASN1ObjectIdentifier aSN1ObjectIdentifier = PKCSObjectIdentifiers.data;
            if (z) {
                new Pfx(new ContentInfo(PKCSObjectIdentifiers.data, new DEROctetString(new DERSequence(new ContentInfo(aSN1ObjectIdentifier, new DEROctetString(new DERSequence(aSN1EncodableVector).getEncoded()))).getEncoded())), null).encodeTo(outputStream, ASN1Encoding.DER);
                return;
            } else {
                new Pfx(new ContentInfo(PKCSObjectIdentifiers.data, new BEROctetString(new BERSequence(new ContentInfo(aSN1ObjectIdentifier, new BEROctetString(new BERSequence(aSN1EncodableVector).getEncoded()))).getEncoded())), null).encodeTo(outputStream, ASN1Encoding.BER);
                return;
            }
        }
        ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector();
        Enumeration enumerationKeys2 = this.keys.keys();
        while (enumerationKeys2.hasMoreElements()) {
            byte[] bArr = new byte[20];
            this.random.nextBytes(bArr);
            String str4 = (String) enumerationKeys2.nextElement();
            PrivateKey privateKey = (PrivateKey) this.keys.get(str4);
            PKCS12PBEParams pKCS12PBEParams = new PKCS12PBEParams(bArr, MIN_ITERATIONS);
            EncryptedPrivateKeyInfo encryptedPrivateKeyInfo = new EncryptedPrivateKeyInfo(new AlgorithmIdentifier(this.keyAlgorithm, pKCS12PBEParams.toASN1Primitive()), wrapKey(this.keyAlgorithm.getId(), privateKey, pKCS12PBEParams, cArr));
            ASN1EncodableVector aSN1EncodableVector3 = new ASN1EncodableVector();
            if (privateKey instanceof PKCS12BagAttributeCarrier) {
                PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier = (PKCS12BagAttributeCarrier) privateKey;
                DERBMPString dERBMPString = (DERBMPString) pKCS12BagAttributeCarrier.getBagAttribute(pkcs_9_at_friendlyName);
                if (dERBMPString == null || !dERBMPString.getString().equals(str4)) {
                    pKCS12BagAttributeCarrier.setBagAttribute(pkcs_9_at_friendlyName, new DERBMPString(str4));
                }
                if (pKCS12BagAttributeCarrier.getBagAttribute(pkcs_9_at_localKeyId) == null) {
                    pKCS12BagAttributeCarrier.setBagAttribute(pkcs_9_at_localKeyId, createSubjectKeyId(engineGetCertificate(str4).getPublicKey()));
                }
                Enumeration bagAttributeKeys = pKCS12BagAttributeCarrier.getBagAttributeKeys();
                z3 = false;
                while (bagAttributeKeys.hasMoreElements()) {
                    ASN1ObjectIdentifier aSN1ObjectIdentifier2 = (ASN1ObjectIdentifier) bagAttributeKeys.nextElement();
                    ASN1EncodableVector aSN1EncodableVector4 = new ASN1EncodableVector();
                    aSN1EncodableVector4.add(aSN1ObjectIdentifier2);
                    aSN1EncodableVector4.add(new DERSet(pKCS12BagAttributeCarrier.getBagAttribute(aSN1ObjectIdentifier2)));
                    aSN1EncodableVector3.add(new DERSequence(aSN1EncodableVector4));
                    z3 = true;
                }
            } else {
                z3 = false;
            }
            if (!z3) {
                ASN1EncodableVector aSN1EncodableVector5 = new ASN1EncodableVector();
                Certificate certificateEngineGetCertificate = engineGetCertificate(str4);
                aSN1EncodableVector5.add(pkcs_9_at_localKeyId);
                aSN1EncodableVector5.add(new DERSet(createSubjectKeyId(certificateEngineGetCertificate.getPublicKey())));
                aSN1EncodableVector3.add(new DERSequence(aSN1EncodableVector5));
                ASN1EncodableVector aSN1EncodableVector6 = new ASN1EncodableVector();
                aSN1EncodableVector6.add(pkcs_9_at_friendlyName);
                aSN1EncodableVector6.add(new DERSet(new DERBMPString(str4)));
                aSN1EncodableVector3.add(new DERSequence(aSN1EncodableVector6));
            }
            aSN1EncodableVector2.add(new SafeBag(pkcs8ShroudedKeyBag, encryptedPrivateKeyInfo.toASN1Primitive(), new DERSet(aSN1EncodableVector3)));
        }
        BEROctetString bEROctetString = new BEROctetString(new DERSequence(aSN1EncodableVector2).getEncoded(ASN1Encoding.DER));
        byte[] bArr2 = new byte[20];
        this.random.nextBytes(bArr2);
        ASN1EncodableVector aSN1EncodableVector7 = new ASN1EncodableVector();
        AlgorithmIdentifier algorithmIdentifier = new AlgorithmIdentifier(this.certAlgorithm, new PKCS12PBEParams(bArr2, MIN_ITERATIONS).toASN1Primitive());
        ?? hashtable = new Hashtable();
        Enumeration enumerationKeys3 = this.keys.keys();
        while (enumerationKeys3.hasMoreElements()) {
            try {
                String str5 = (String) enumerationKeys3.nextElement();
                ?? EngineGetCertificate = engineGetCertificate(str5);
                Enumeration enumeration = enumerationKeys3;
                CertBag certBag = new CertBag(x509Certificate, new DEROctetString(EngineGetCertificate.getEncoded()));
                ASN1EncodableVector aSN1EncodableVector8 = new ASN1EncodableVector();
                if (EngineGetCertificate instanceof PKCS12BagAttributeCarrier) {
                    PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier2 = (PKCS12BagAttributeCarrier) EngineGetCertificate;
                    DERBMPString dERBMPString2 = (DERBMPString) pKCS12BagAttributeCarrier2.getBagAttribute(pkcs_9_at_friendlyName);
                    if (dERBMPString2 == null || !dERBMPString2.getString().equals(str5)) {
                        pKCS12BagAttributeCarrier2.setBagAttribute(pkcs_9_at_friendlyName, new DERBMPString(str5));
                    }
                    if (pKCS12BagAttributeCarrier2.getBagAttribute(pkcs_9_at_localKeyId) == null) {
                        pKCS12BagAttributeCarrier2.setBagAttribute(pkcs_9_at_localKeyId, createSubjectKeyId(EngineGetCertificate.getPublicKey()));
                    }
                    Enumeration bagAttributeKeys2 = pKCS12BagAttributeCarrier2.getBagAttributeKeys();
                    z2 = false;
                    while (bagAttributeKeys2.hasMoreElements()) {
                        ASN1ObjectIdentifier aSN1ObjectIdentifier3 = (ASN1ObjectIdentifier) bagAttributeKeys2.nextElement();
                        Enumeration enumeration2 = bagAttributeKeys2;
                        ASN1EncodableVector aSN1EncodableVector9 = new ASN1EncodableVector();
                        aSN1EncodableVector9.add(aSN1ObjectIdentifier3);
                        aSN1EncodableVector9.add(new DERSet(pKCS12BagAttributeCarrier2.getBagAttribute(aSN1ObjectIdentifier3)));
                        aSN1EncodableVector8.add(new DERSequence(aSN1EncodableVector9));
                        bagAttributeKeys2 = enumeration2;
                        str2 = str2;
                        z2 = true;
                    }
                    str = str2;
                } else {
                    str = str2;
                    z2 = false;
                }
                if (!z2) {
                    ASN1EncodableVector aSN1EncodableVector10 = new ASN1EncodableVector();
                    aSN1EncodableVector10.add(pkcs_9_at_localKeyId);
                    aSN1EncodableVector10.add(new DERSet(createSubjectKeyId(EngineGetCertificate.getPublicKey())));
                    aSN1EncodableVector8.add(new DERSequence(aSN1EncodableVector10));
                    ASN1EncodableVector aSN1EncodableVector11 = new ASN1EncodableVector();
                    aSN1EncodableVector11.add(pkcs_9_at_friendlyName);
                    aSN1EncodableVector11.add(new DERSet(new DERBMPString(str5)));
                    aSN1EncodableVector8.add(new DERSequence(aSN1EncodableVector11));
                }
                aSN1EncodableVector7.add(new SafeBag(certBag, certBag.toASN1Primitive(), new DERSet(aSN1EncodableVector8)));
                hashtable.put(EngineGetCertificate, EngineGetCertificate);
                enumerationKeys3 = enumeration;
                str2 = str;
            } catch (CertificateEncodingException e2) {
                throw new IOException("Error encoding certificate: " + e2.toString());
            }
        }
        String str6 = str2;
        Enumeration enumerationKeys4 = this.certs.keys();
        while (enumerationKeys4.hasMoreElements()) {
            try {
                String str7 = (String) enumerationKeys4.nextElement();
                Certificate certificate = (Certificate) this.certs.get(str7);
                if (this.keys.get(str7) == null) {
                    aSN1EncodableVector7.add(createSafeBag(str7, certificate));
                    hashtable.put(certificate, certificate);
                }
            } catch (CertificateEncodingException e3) {
                throw new IOException("Error encoding certificate: " + e3.toString());
            }
        }
        ?? usedCertificateSet = getUsedCertificateSet();
        Enumeration enumerationKeys5 = this.chainCerts.keys();
        while (enumerationKeys5.hasMoreElements()) {
            try {
                ?? r6 = (Certificate) this.chainCerts.get((CertId) enumerationKeys5.nextElement());
                if (usedCertificateSet.contains(r6) && hashtable.get(r6) == null) {
                    CertBag certBag2 = new CertBag(x509Certificate, new DEROctetString(r6.getEncoded()));
                    ASN1EncodableVector aSN1EncodableVector12 = new ASN1EncodableVector();
                    if (r6 instanceof PKCS12BagAttributeCarrier) {
                        PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier3 = (PKCS12BagAttributeCarrier) r6;
                        Enumeration bagAttributeKeys3 = pKCS12BagAttributeCarrier3.getBagAttributeKeys();
                        while (bagAttributeKeys3.hasMoreElements()) {
                            ASN1ObjectIdentifier aSN1ObjectIdentifier4 = (ASN1ObjectIdentifier) bagAttributeKeys3.nextElement();
                            if (!aSN1ObjectIdentifier4.equals((ASN1Primitive) PKCSObjectIdentifiers.pkcs_9_at_localKeyId)) {
                                ASN1EncodableVector aSN1EncodableVector13 = new ASN1EncodableVector();
                                aSN1EncodableVector13.add(aSN1ObjectIdentifier4);
                                aSN1EncodableVector13.add(new DERSet(pKCS12BagAttributeCarrier3.getBagAttribute(aSN1ObjectIdentifier4)));
                                aSN1EncodableVector12.add(new DERSequence(aSN1EncodableVector13));
                                hashtable = hashtable;
                            }
                        }
                    }
                    ?? r16 = hashtable;
                    aSN1EncodableVector7.add(new SafeBag(certBag, certBag2.toASN1Primitive(), new DERSet(aSN1EncodableVector12)));
                    hashtable = r16;
                }
            } catch (CertificateEncodingException e4) {
                throw new IOException("Error encoding certificate: " + e4.toString());
            }
        }
        ContentInfo contentInfo = new ContentInfo(data, new BEROctetString(new AuthenticatedSafe(new ContentInfo[]{new ContentInfo(data, bEROctetString), new ContentInfo(encryptedData, new EncryptedData(data, algorithmIdentifier, new BEROctetString(cryptData(true, algorithmIdentifier, cArr, false, new DERSequence(aSN1EncodableVector7).getEncoded(ASN1Encoding.DER)))).toASN1Primitive())}).getEncoded(z ? ASN1Encoding.DER : str6)));
        byte[] bArr3 = new byte[this.saltLength];
        this.random.nextBytes(bArr3);
        try {
            new Pfx(contentInfo, new MacData(new DigestInfo(this.macAlgorithm, calculatePbeMac(this.macAlgorithm.getAlgorithm(), bArr3, this.itCount, cArr, false, ((ASN1OctetString) contentInfo.getContent()).getOctets())), bArr3, this.itCount)).encodeTo(outputStream, z ? ASN1Encoding.DER : str6);
        } catch (Exception e5) {
            throw new IOException("error constructing MAC: " + e5.toString());
        }
    }

    private static byte[] getDigest(SubjectPublicKeyInfo subjectPublicKeyInfo) {
        Digest digestCreateSHA1 = DigestFactory.createSHA1();
        byte[] bArr = new byte[digestCreateSHA1.getDigestSize()];
        byte[] bytes = subjectPublicKeyInfo.getPublicKeyData().getBytes();
        digestCreateSHA1.update(bytes, 0, bytes.length);
        digestCreateSHA1.doFinal(bArr, 0);
        return bArr;
    }

    private Set getUsedCertificateSet() {
        HashSet hashSet = new HashSet();
        Enumeration enumerationKeys = this.keys.keys();
        while (enumerationKeys.hasMoreElements()) {
            Certificate[] certificateArrEngineGetCertificateChain = engineGetCertificateChain((String) enumerationKeys.nextElement());
            for (int i = 0; i != certificateArrEngineGetCertificateChain.length; i++) {
                hashSet.add(certificateArrEngineGetCertificateChain[i]);
            }
        }
        Enumeration enumerationKeys2 = this.certs.keys();
        while (enumerationKeys2.hasMoreElements()) {
            hashSet.add(engineGetCertificate((String) enumerationKeys2.nextElement()));
        }
        return hashSet;
    }

    private int validateIterationCount(BigInteger bigInteger) {
        int iIntValue = bigInteger.intValue();
        if (iIntValue < 0) {
            throw new IllegalStateException("negative iteration count found");
        }
        BigInteger bigIntegerAsBigInteger = Properties.asBigInteger(PKCS12_MAX_IT_COUNT_PROPERTY);
        if (bigIntegerAsBigInteger == null || bigIntegerAsBigInteger.intValue() >= iIntValue) {
            return iIntValue;
        }
        throw new IllegalStateException("iteration count " + iIntValue + " greater than " + bigIntegerAsBigInteger.intValue());
    }

    protected byte[] cryptData(boolean z, AlgorithmIdentifier algorithmIdentifier, char[] cArr, boolean z2, byte[] bArr) throws IOException {
        ASN1ObjectIdentifier algorithm = algorithmIdentifier.getAlgorithm();
        int i = z ? 1 : 2;
        if (!algorithm.m180on(PKCSObjectIdentifiers.pkcs_12PbeIds)) {
            if (!algorithm.equals((ASN1Primitive) PKCSObjectIdentifiers.id_PBES2)) {
                throw new IOException("unknown PBE algorithm: " + algorithm);
            }
            try {
                return createCipher(i, cArr, algorithmIdentifier).doFinal(bArr);
            } catch (Exception e) {
                throw new IOException("exception decrypting data - " + e.toString());
            }
        }
        PKCS12PBEParams pKCS12PBEParams = PKCS12PBEParams.getInstance(algorithmIdentifier.getParameters());
        try {
            PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(pKCS12PBEParams.getIV(), pKCS12PBEParams.getIterations().intValue());
            PKCS12Key pKCS12Key = new PKCS12Key(cArr, z2);
            Cipher cipherCreateCipher = this.helper.createCipher(algorithm.getId());
            cipherCreateCipher.init(i, pKCS12Key, pBEParameterSpec);
            return cipherCreateCipher.doFinal(bArr);
        } catch (Exception e2) {
            throw new IOException("exception decrypting data - " + e2.toString());
        }
    }

    @Override // java.security.KeyStoreSpi
    public Enumeration engineAliases() {
        Hashtable hashtable = new Hashtable();
        Enumeration enumerationKeys = this.certs.keys();
        while (enumerationKeys.hasMoreElements()) {
            hashtable.put(enumerationKeys.nextElement(), "cert");
        }
        Enumeration enumerationKeys2 = this.keys.keys();
        while (enumerationKeys2.hasMoreElements()) {
            String str = (String) enumerationKeys2.nextElement();
            if (hashtable.get(str) == null) {
                hashtable.put(str, "key");
            }
        }
        return hashtable.keys();
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineContainsAlias(String str) {
        return (this.certs.get(str) == null && this.keys.get(str) == null) ? false : true;
    }

    @Override // java.security.KeyStoreSpi
    public void engineDeleteEntry(String str) throws KeyStoreException {
        Key key = (Key) this.keys.remove(str);
        Certificate certificate = (Certificate) this.certs.remove(str);
        if (certificate != null) {
            this.chainCerts.remove(new CertId(certificate.getPublicKey()));
        }
        if (key != null) {
            String str2 = (String) this.localIds.remove(str);
            if (str2 != null) {
                certificate = (Certificate) this.keyCerts.remove(str2);
            }
            if (certificate != null) {
                this.chainCerts.remove(new CertId(certificate.getPublicKey()));
            }
        }
    }

    @Override // java.security.KeyStoreSpi
    public Certificate engineGetCertificate(String str) {
        if (str == null) {
            throw new IllegalArgumentException("null alias passed to getCertificate.");
        }
        Certificate certificate = (Certificate) this.certs.get(str);
        if (certificate != null) {
            return certificate;
        }
        String str2 = (String) this.localIds.get(str);
        return (Certificate) (str2 != null ? this.keyCerts.get(str2) : this.keyCerts.get(str));
    }

    @Override // java.security.KeyStoreSpi
    public String engineGetCertificateAlias(Certificate certificate) {
        Enumeration enumerationElements = this.certs.elements();
        Enumeration enumerationKeys = this.certs.keys();
        while (enumerationElements.hasMoreElements()) {
            Certificate certificate2 = (Certificate) enumerationElements.nextElement();
            String str = (String) enumerationKeys.nextElement();
            if (certificate2.equals(certificate)) {
                return str;
            }
        }
        Enumeration enumerationElements2 = this.keyCerts.elements();
        Enumeration enumerationKeys2 = this.keyCerts.keys();
        while (enumerationElements2.hasMoreElements()) {
            Certificate certificate3 = (Certificate) enumerationElements2.nextElement();
            String str2 = (String) enumerationKeys2.nextElement();
            if (certificate3.equals(certificate)) {
                return str2;
            }
        }
        return null;
    }

    @Override // java.security.KeyStoreSpi
    public Certificate[] engineGetCertificateChain(String str) {
        byte[] keyIdentifier;
        if (str == null) {
            throw new IllegalArgumentException("null alias passed to getCertificateChain.");
        }
        Certificate[] certificateArr = null;
        if (!engineIsKeyEntry(str)) {
            return null;
        }
        Certificate certificateEngineGetCertificate = engineGetCertificate(str);
        if (certificateEngineGetCertificate != null) {
            Vector vector = new Vector();
            while (certificateEngineGetCertificate != null) {
                X509Certificate x509Certificate = (X509Certificate) certificateEngineGetCertificate;
                byte[] extensionValue = x509Certificate.getExtensionValue(Extension.authorityKeyIdentifier.getId());
                Certificate certificate = (extensionValue == null || (keyIdentifier = AuthorityKeyIdentifier.getInstance(ASN1OctetString.getInstance(extensionValue).getOctets()).getKeyIdentifier()) == null) ? null : (Certificate) this.chainCerts.get(new CertId(keyIdentifier));
                if (certificate == null) {
                    Principal issuerDN = x509Certificate.getIssuerDN();
                    if (!issuerDN.equals(x509Certificate.getSubjectDN())) {
                        Enumeration enumerationKeys = this.chainCerts.keys();
                        while (enumerationKeys.hasMoreElements()) {
                            X509Certificate x509Certificate2 = (X509Certificate) this.chainCerts.get(enumerationKeys.nextElement());
                            if (x509Certificate2.getSubjectDN().equals(issuerDN)) {
                                try {
                                    x509Certificate.verify(x509Certificate2.getPublicKey());
                                    certificate = x509Certificate2;
                                    break;
                                } catch (Exception unused) {
                                    continue;
                                }
                            }
                        }
                    }
                }
                if (!vector.contains(certificateEngineGetCertificate)) {
                    vector.addElement(certificateEngineGetCertificate);
                    if (certificate != certificateEngineGetCertificate) {
                        certificateEngineGetCertificate = certificate;
                    }
                }
                certificateEngineGetCertificate = null;
            }
            int size = vector.size();
            certificateArr = new Certificate[size];
            for (int i = 0; i != size; i++) {
                certificateArr[i] = (Certificate) vector.elementAt(i);
            }
        }
        return certificateArr;
    }

    @Override // java.security.KeyStoreSpi
    public Date engineGetCreationDate(String str) {
        Objects.requireNonNull(str, "alias == null");
        if (this.keys.get(str) == null && this.certs.get(str) == null) {
            return null;
        }
        return new Date();
    }

    @Override // java.security.KeyStoreSpi
    public Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
        if (str != null) {
            return (Key) this.keys.get(str);
        }
        throw new IllegalArgumentException("null alias passed to getKey.");
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineIsCertificateEntry(String str) {
        return this.certs.get(str) != null && this.keys.get(str) == null;
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineIsKeyEntry(String str) {
        return this.keys.get(str) != null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0306  */
    /* JADX WARN: Code duplicated, block: B:103:0x0313  */
    /* JADX WARN: Code duplicated, block: B:108:0x0324  */
    /* JADX WARN: Code duplicated, block: B:109:0x0328  */
    /* JADX WARN: Code duplicated, block: B:112:0x0331  */
    /* JADX WARN: Code duplicated, block: B:113:0x033d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0345  */
    /* JADX WARN: Code duplicated, block: B:119:0x0360  */
    /* JADX WARN: Code duplicated, block: B:120:0x0367  */
    /* JADX WARN: Code duplicated, block: B:121:0x036e  */
    /* JADX WARN: Code duplicated, block: B:123:0x037e  */
    /* JADX WARN: Code duplicated, block: B:126:0x039d  */
    /* JADX WARN: Code duplicated, block: B:130:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:135:0x03db  */
    /* JADX WARN: Code duplicated, block: B:144:0x040d  */
    /* JADX WARN: Code duplicated, block: B:145:0x0413  */
    /* JADX WARN: Code duplicated, block: B:146:0x0419  */
    /* JADX WARN: Code duplicated, block: B:149:0x0449  */
    /* JADX WARN: Code duplicated, block: B:151:0x0497  */
    /* JADX WARN: Code duplicated, block: B:155:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:160:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:163:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:167:0x0525  */
    /* JADX WARN: Code duplicated, block: B:169:0x052e  */
    /* JADX WARN: Code duplicated, block: B:174:0x053f  */
    /* JADX WARN: Code duplicated, block: B:182:0x0560  */
    /* JADX WARN: Code duplicated, block: B:185:0x0574  */
    /* JADX WARN: Code duplicated, block: B:187:0x057c  */
    /* JADX WARN: Code duplicated, block: B:188:0x05a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:189:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:191:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:204:0x04d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x01c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x031e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x03d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x0348 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x03bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x03f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x03e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x03fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x0397 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x0397 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x05ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x0539 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x05bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x05bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x051b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x0551 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x054a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x0559 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x04f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x04f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0108  */
    /* JADX WARN: Code duplicated, block: B:41:0x0122  */
    /* JADX WARN: Code duplicated, block: B:43:0x0130  */
    /* JADX WARN: Code duplicated, block: B:46:0x0149  */
    /* JADX WARN: Code duplicated, block: B:48:0x015d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0177  */
    /* JADX WARN: Code duplicated, block: B:53:0x0188  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:57:0x01af  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:65:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:69:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:77:0x0206  */
    /* JADX WARN: Code duplicated, block: B:78:0x020c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0212  */
    /* JADX WARN: Code duplicated, block: B:80:0x021a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0226  */
    /* JADX WARN: Code duplicated, block: B:83:0x022a  */
    /* JADX WARN: Code duplicated, block: B:86:0x025b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0269  */
    /* JADX WARN: Code duplicated, block: B:91:0x0296  */
    /* JADX WARN: Code duplicated, block: B:93:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:94:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:96:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:99:0x02e6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable] */
    /* JADX WARN: Type inference failed for: r17v10, types: [org.bouncycastle.asn1.ASN1OctetString] */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v12 */
    /* JADX WARN: Type inference failed for: r17v14, types: [org.bouncycastle.asn1.ASN1OctetString] */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, java.security.cert.Certificate] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r7v34, types: [org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.security.KeyStoreSpi
    public void engineLoad(InputStream inputStream, char[] cArr) throws IOException {
        boolean z;
        C22191 c22191;
        boolean z2;
        int i;
        SafeBag safeBag;
        CertBag certBag;
        ?? GenerateCertificate;
        String string;
        ASN1OctetString aSN1OctetString;
        Enumeration objects;
        ASN1ObjectIdentifier aSN1ObjectIdentifier;
        ASN1Set aSN1Set;
        ASN1Primitive aSN1Primitive;
        PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier;
        ASN1Encodable bagAttribute;
        ContentInfo[] contentInfo;
        int i2;
        boolean z3;
        int i3;
        ASN1Sequence aSN1Sequence;
        int i4;
        SafeBag safeBag2;
        boolean z4;
        ASN1Sequence aSN1Sequence2;
        PrivateKey privateKey;
        PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier2;
        Enumeration objects2;
        ASN1OctetString aSN1OctetString2;
        String string2;
        String str;
        ASN1ObjectIdentifier aSN1ObjectIdentifier2;
        ASN1Set aSN1Set2;
        ASN1Primitive aSN1Primitive2;
        ASN1Encodable bagAttribute2;
        PrivateKey privateKeyUnwrapKey;
        PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier3;
        Enumeration objects3;
        ASN1OctetString aSN1OctetString3;
        String string3;
        String str2;
        ASN1ObjectIdentifier aSN1ObjectIdentifier3;
        ASN1Set aSN1Set3;
        ASN1Primitive aSN1Primitive3;
        ASN1Encodable bagAttribute3;
        ASN1Sequence aSN1Sequence3;
        int i5;
        SafeBag safeBag3;
        PrivateKey privateKeyUnwrapKey2;
        ?? string4;
        ?? r17;
        String str3;
        Enumeration objects4;
        ASN1ObjectIdentifier aSN1ObjectIdentifier4;
        ASN1Set aSN1Set4;
        ASN1Primitive aSN1Primitive4;
        PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier4;
        ASN1Encodable bagAttribute4;
        if (inputStream == null) {
            return;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        bufferedInputStream.mark(10);
        if (bufferedInputStream.read() != 48) {
            throw new IOException("stream does not represent a PKCS12 key store");
        }
        bufferedInputStream.reset();
        try {
            Pfx pfx = Pfx.getInstance(new ASN1InputStream(bufferedInputStream).readObject());
            ContentInfo authSafe = pfx.getAuthSafe();
            Vector vector = new Vector();
            int i6 = 1;
            int i7 = 0;
            if (pfx.getMacData() != null) {
                Objects.requireNonNull(cArr, "no password supplied when one expected");
                MacData macData = pfx.getMacData();
                DigestInfo mac = macData.getMac();
                this.macAlgorithm = mac.getAlgorithmId();
                byte[] salt = macData.getSalt();
                this.itCount = validateIterationCount(macData.getIterationCount());
                this.saltLength = salt.length;
                byte[] octets = ((ASN1OctetString) authSafe.getContent()).getOctets();
                try {
                    byte[] bArrCalculatePbeMac = calculatePbeMac(this.macAlgorithm.getAlgorithm(), salt, this.itCount, cArr, false, octets);
                    byte[] digest = mac.getDigest();
                    if (!Arrays.constantTimeAreEqual(bArrCalculatePbeMac, digest)) {
                        if (cArr.length > 0) {
                            throw new IOException("PKCS12 key store mac invalid - wrong password or corrupted file.");
                        }
                        if (!Arrays.constantTimeAreEqual(calculatePbeMac(this.macAlgorithm.getAlgorithm(), salt, this.itCount, cArr, true, octets), digest)) {
                            throw new IOException("PKCS12 key store mac invalid - wrong password or corrupted file.");
                        }
                        z = true;
                    }
                    c22191 = null;
                    this.keys = new IgnoresCaseHashtable();
                    this.localIds = new Hashtable();
                    if (authSafe.getContentType().equals((ASN1Primitive) data)) {
                        contentInfo = AuthenticatedSafe.getInstance(ASN1OctetString.getInstance(authSafe.getContent()).getOctets()).getContentInfo();
                        i2 = 0;
                        z2 = false;
                        while (i2 != contentInfo.length) {
                            if (contentInfo[i2].getContentType().equals((ASN1Primitive) data)) {
                                aSN1Sequence3 = ASN1Sequence.getInstance(ASN1OctetString.getInstance(contentInfo[i2].getContent()).getOctets());
                                i5 = i7;
                                while (i5 != aSN1Sequence3.size()) {
                                    safeBag3 = SafeBag.getInstance(aSN1Sequence3.getObjectAt(i5));
                                    if (safeBag3.getBagId().equals((ASN1Primitive) pkcs8ShroudedKeyBag)) {
                                        EncryptedPrivateKeyInfo encryptedPrivateKeyInfo = EncryptedPrivateKeyInfo.getInstance(safeBag3.getBagValue());
                                        privateKeyUnwrapKey2 = unwrapKey(encryptedPrivateKeyInfo.getEncryptionAlgorithm(), encryptedPrivateKeyInfo.getEncryptedData(), cArr, z);
                                        if (safeBag3.getBagAttributes() != null) {
                                            objects4 = safeBag3.getBagAttributes().getObjects();
                                            C22191 c22192 = c22191;
                                            r17 = c22192;
                                            string4 = c22192;
                                            while (objects4.hasMoreElements()) {
                                                ASN1Sequence aSN1Sequence4 = (ASN1Sequence) objects4.nextElement();
                                                aSN1ObjectIdentifier4 = (ASN1ObjectIdentifier) aSN1Sequence4.getObjectAt(i7);
                                                aSN1Set4 = (ASN1Set) aSN1Sequence4.getObjectAt(i6);
                                                if (aSN1Set4.size() > 0) {
                                                    aSN1Primitive4 = (ASN1Primitive) aSN1Set4.getObjectAt(0);
                                                    if (privateKeyUnwrapKey2 instanceof PKCS12BagAttributeCarrier) {
                                                        pKCS12BagAttributeCarrier4 = (PKCS12BagAttributeCarrier) privateKeyUnwrapKey2;
                                                        bagAttribute4 = pKCS12BagAttributeCarrier4.getBagAttribute(aSN1ObjectIdentifier4);
                                                        if (bagAttribute4 != null) {
                                                            pKCS12BagAttributeCarrier4.setBagAttribute(aSN1ObjectIdentifier4, aSN1Primitive4);
                                                        } else if (!bagAttribute4.toASN1Primitive().equals(aSN1Primitive4)) {
                                                            throw new IOException("attempt to add existing attribute with different value");
                                                        }
                                                    }
                                                } else {
                                                    aSN1Primitive4 = null;
                                                }
                                                if (aSN1ObjectIdentifier4.equals((ASN1Primitive) pkcs_9_at_friendlyName)) {
                                                    string4 = ((DERBMPString) aSN1Primitive4).getString();
                                                    this.keys.put(string4, privateKeyUnwrapKey2);
                                                } else if (aSN1ObjectIdentifier4.equals((ASN1Primitive) pkcs_9_at_localKeyId)) {
                                                    r17 = (ASN1OctetString) aSN1Primitive4;
                                                }
                                                i6 = 1;
                                                i7 = 0;
                                                string4 = string4;
                                                r17 = r17;
                                            }
                                        } else {
                                            string4 = 0;
                                            r17 = 0;
                                        }
                                        if (r17 != 0) {
                                            str3 = new String(Hex.encode(r17.getOctets()));
                                            if (string4 == 0) {
                                                this.keys.put(str3, privateKeyUnwrapKey2);
                                            } else {
                                                this.localIds.put(string4, str3);
                                            }
                                        } else {
                                            this.keys.put("unmarked", privateKeyUnwrapKey2);
                                            z2 = true;
                                        }
                                    } else if (safeBag3.getBagId().equals((ASN1Primitive) certBag)) {
                                        vector.addElement(safeBag3);
                                    } else {
                                        System.out.println("extra in data " + safeBag3.getBagId());
                                        System.out.println(ASN1Dump.dumpAsString(safeBag3));
                                    }
                                    i5++;
                                    c22191 = null;
                                    i6 = 1;
                                    i7 = 0;
                                }
                                z3 = z;
                                i3 = i2;
                            } else if (contentInfo[i2].getContentType().equals((ASN1Primitive) encryptedData)) {
                                EncryptedData encryptedData = EncryptedData.getInstance(contentInfo[i2].getContent());
                                i3 = i2;
                                aSN1Sequence = ASN1Sequence.getInstance(cryptData(false, encryptedData.getEncryptionAlgorithm(), cArr, z, encryptedData.getContent().getOctets()));
                                i4 = 0;
                                while (i4 != aSN1Sequence.size()) {
                                    safeBag2 = SafeBag.getInstance(aSN1Sequence.getObjectAt(i4));
                                    if (safeBag2.getBagId().equals((ASN1Primitive) certBag)) {
                                        vector.addElement(safeBag2);
                                        z4 = z;
                                        aSN1Sequence2 = aSN1Sequence;
                                    } else if (safeBag2.getBagId().equals((ASN1Primitive) pkcs8ShroudedKeyBag)) {
                                        EncryptedPrivateKeyInfo encryptedPrivateKeyInfo2 = EncryptedPrivateKeyInfo.getInstance(safeBag2.getBagValue());
                                        privateKeyUnwrapKey = unwrapKey(encryptedPrivateKeyInfo2.getEncryptionAlgorithm(), encryptedPrivateKeyInfo2.getEncryptedData(), cArr, z);
                                        pKCS12BagAttributeCarrier3 = (PKCS12BagAttributeCarrier) privateKeyUnwrapKey;
                                        objects3 = safeBag2.getBagAttributes().getObjects();
                                        aSN1OctetString3 = null;
                                        string3 = null;
                                        while (objects3.hasMoreElements()) {
                                            ASN1Sequence aSN1Sequence5 = (ASN1Sequence) objects3.nextElement();
                                            boolean z5 = z;
                                            aSN1ObjectIdentifier3 = (ASN1ObjectIdentifier) aSN1Sequence5.getObjectAt(0);
                                            ASN1Sequence aSN1Sequence6 = aSN1Sequence;
                                            aSN1Set3 = (ASN1Set) aSN1Sequence5.getObjectAt(1);
                                            if (aSN1Set3.size() > 0) {
                                                aSN1Primitive3 = (ASN1Primitive) aSN1Set3.getObjectAt(0);
                                                bagAttribute3 = pKCS12BagAttributeCarrier3.getBagAttribute(aSN1ObjectIdentifier3);
                                                if (bagAttribute3 != null) {
                                                    pKCS12BagAttributeCarrier3.setBagAttribute(aSN1ObjectIdentifier3, aSN1Primitive3);
                                                } else if (!bagAttribute3.toASN1Primitive().equals(aSN1Primitive3)) {
                                                    throw new IOException("attempt to add existing attribute with different value");
                                                }
                                            } else {
                                                aSN1Primitive3 = null;
                                            }
                                            if (aSN1ObjectIdentifier3.equals((ASN1Primitive) pkcs_9_at_friendlyName)) {
                                                string3 = ((DERBMPString) aSN1Primitive3).getString();
                                                this.keys.put(string3, privateKeyUnwrapKey);
                                            } else if (aSN1ObjectIdentifier3.equals((ASN1Primitive) pkcs_9_at_localKeyId)) {
                                                aSN1OctetString3 = (ASN1OctetString) aSN1Primitive3;
                                            }
                                            z = z5;
                                            aSN1Sequence = aSN1Sequence6;
                                        }
                                        z4 = z;
                                        aSN1Sequence2 = aSN1Sequence;
                                        str2 = new String(Hex.encode(aSN1OctetString3.getOctets()));
                                        if (string3 == null) {
                                            this.keys.put(str2, privateKeyUnwrapKey);
                                        } else {
                                            this.localIds.put(string3, str2);
                                        }
                                    } else {
                                        z4 = z;
                                        aSN1Sequence2 = aSN1Sequence;
                                        if (safeBag2.getBagId().equals((ASN1Primitive) keyBag)) {
                                            privateKey = BouncyCastleProvider.getPrivateKey(PrivateKeyInfo.getInstance(safeBag2.getBagValue()));
                                            pKCS12BagAttributeCarrier2 = (PKCS12BagAttributeCarrier) privateKey;
                                            objects2 = safeBag2.getBagAttributes().getObjects();
                                            aSN1OctetString2 = null;
                                            string2 = null;
                                            while (objects2.hasMoreElements()) {
                                                ASN1Sequence aSN1Sequence7 = ASN1Sequence.getInstance(objects2.nextElement());
                                                aSN1ObjectIdentifier2 = ASN1ObjectIdentifier.getInstance(aSN1Sequence7.getObjectAt(0));
                                                aSN1Set2 = ASN1Set.getInstance(aSN1Sequence7.getObjectAt(1));
                                                if (aSN1Set2.size() > 0) {
                                                    aSN1Primitive2 = (ASN1Primitive) aSN1Set2.getObjectAt(0);
                                                    bagAttribute2 = pKCS12BagAttributeCarrier2.getBagAttribute(aSN1ObjectIdentifier2);
                                                    if (bagAttribute2 != null) {
                                                        pKCS12BagAttributeCarrier2.setBagAttribute(aSN1ObjectIdentifier2, aSN1Primitive2);
                                                    } else if (!bagAttribute2.toASN1Primitive().equals(aSN1Primitive2)) {
                                                        throw new IOException("attempt to add existing attribute with different value");
                                                    }
                                                    if (aSN1ObjectIdentifier2.equals((ASN1Primitive) pkcs_9_at_friendlyName)) {
                                                        string2 = ((DERBMPString) aSN1Primitive2).getString();
                                                        this.keys.put(string2, privateKey);
                                                    } else if (aSN1ObjectIdentifier2.equals((ASN1Primitive) pkcs_9_at_localKeyId)) {
                                                        aSN1OctetString2 = (ASN1OctetString) aSN1Primitive2;
                                                    }
                                                }
                                            }
                                            str = new String(Hex.encode(aSN1OctetString2.getOctets()));
                                            if (string2 == null) {
                                                this.keys.put(str, privateKey);
                                            } else {
                                                this.localIds.put(string2, str);
                                            }
                                        } else {
                                            System.out.println("extra in encryptedData " + safeBag2.getBagId());
                                            System.out.println(ASN1Dump.dumpAsString(safeBag2));
                                        }
                                    }
                                    i4++;
                                    z = z4;
                                    aSN1Sequence = aSN1Sequence2;
                                }
                                z3 = z;
                            } else {
                                z3 = z;
                                i3 = i2;
                                System.out.println("extra " + contentInfo[i3].getContentType().getId());
                                System.out.println("extra " + ASN1Dump.dumpAsString(contentInfo[i3].getContent()));
                            }
                            i2 = i3 + 1;
                            z = z3;
                            c22191 = null;
                            i6 = 1;
                            i7 = 0;
                        }
                    } else {
                        z2 = false;
                    }
                    this.certs = new IgnoresCaseHashtable();
                    this.chainCerts = new Hashtable();
                    this.keyCerts = new Hashtable();
                    for (i = 0; i != vector.size(); i++) {
                        safeBag = (SafeBag) vector.elementAt(i);
                        certBag = CertBag.getInstance(safeBag.getBagValue());
                        if (certBag.getCertId().equals((ASN1Primitive) x509Certificate)) {
                            throw new RuntimeException("Unsupported certificate type: " + certBag.getCertId());
                        }
                        try {
                            GenerateCertificate = this.certFact.generateCertificate(new ByteArrayInputStream(((ASN1OctetString) certBag.getCertValue()).getOctets()));
                            if (safeBag.getBagAttributes() != null) {
                                objects = safeBag.getBagAttributes().getObjects();
                                string = null;
                                aSN1OctetString = null;
                                while (objects.hasMoreElements()) {
                                    ASN1Sequence aSN1Sequence8 = ASN1Sequence.getInstance(objects.nextElement());
                                    aSN1ObjectIdentifier = ASN1ObjectIdentifier.getInstance(aSN1Sequence8.getObjectAt(0));
                                    aSN1Set = ASN1Set.getInstance(aSN1Sequence8.getObjectAt(1));
                                    if (aSN1Set.size() > 0) {
                                        aSN1Primitive = (ASN1Primitive) aSN1Set.getObjectAt(0);
                                        if (GenerateCertificate instanceof PKCS12BagAttributeCarrier) {
                                            pKCS12BagAttributeCarrier = (PKCS12BagAttributeCarrier) GenerateCertificate;
                                            bagAttribute = pKCS12BagAttributeCarrier.getBagAttribute(aSN1ObjectIdentifier);
                                            if (bagAttribute != null) {
                                                pKCS12BagAttributeCarrier.setBagAttribute(aSN1ObjectIdentifier, aSN1Primitive);
                                            } else if (!bagAttribute.toASN1Primitive().equals(aSN1Primitive)) {
                                                throw new IOException("attempt to add existing attribute with different value");
                                            }
                                        }
                                        if (aSN1ObjectIdentifier.equals((ASN1Primitive) pkcs_9_at_friendlyName)) {
                                            string = ((DERBMPString) aSN1Primitive).getString();
                                        } else if (aSN1ObjectIdentifier.equals((ASN1Primitive) pkcs_9_at_localKeyId)) {
                                            aSN1OctetString = (ASN1OctetString) aSN1Primitive;
                                        }
                                    }
                                }
                            } else {
                                string = null;
                                aSN1OctetString = null;
                            }
                            this.chainCerts.put(new CertId(GenerateCertificate.getPublicKey()), GenerateCertificate);
                            if (z2) {
                                if (aSN1OctetString != null) {
                                    this.keyCerts.put(new String(Hex.encode(aSN1OctetString.getOctets())), GenerateCertificate);
                                }
                                if (string != null) {
                                    this.certs.put(string, GenerateCertificate);
                                }
                            } else if (this.keyCerts.isEmpty()) {
                                String str4 = new String(Hex.encode(createSubjectKeyId(GenerateCertificate.getPublicKey()).getKeyIdentifier()));
                                this.keyCerts.put(str4, GenerateCertificate);
                                IgnoresCaseHashtable ignoresCaseHashtable = this.keys;
                                ignoresCaseHashtable.put(str4, ignoresCaseHashtable.remove("unmarked"));
                            }
                        } catch (Exception e) {
                            throw new RuntimeException(e.toString());
                        }
                    }
                } catch (IOException e2) {
                    throw e2;
                } catch (Exception e3) {
                    throw new IOException("error constructing MAC: " + e3.toString());
                }
            }
            if (cArr != null && !Properties.isOverrideSet("org.bouncycastle.pkcs12.ignore_useless_passwd")) {
                throw new IOException("password supplied for keystore that does not require one");
            }
            z = false;
            c22191 = null;
            this.keys = new IgnoresCaseHashtable();
            this.localIds = new Hashtable();
            if (authSafe.getContentType().equals((ASN1Primitive) data)) {
                contentInfo = AuthenticatedSafe.getInstance(ASN1OctetString.getInstance(authSafe.getContent()).getOctets()).getContentInfo();
                i2 = 0;
                z2 = false;
                while (i2 != contentInfo.length) {
                    if (contentInfo[i2].getContentType().equals((ASN1Primitive) data)) {
                        aSN1Sequence3 = ASN1Sequence.getInstance(ASN1OctetString.getInstance(contentInfo[i2].getContent()).getOctets());
                        i5 = i7;
                        while (i5 != aSN1Sequence3.size()) {
                            safeBag3 = SafeBag.getInstance(aSN1Sequence3.getObjectAt(i5));
                            if (safeBag3.getBagId().equals((ASN1Primitive) pkcs8ShroudedKeyBag)) {
                                EncryptedPrivateKeyInfo encryptedPrivateKeyInfo3 = EncryptedPrivateKeyInfo.getInstance(safeBag3.getBagValue());
                                privateKeyUnwrapKey2 = unwrapKey(encryptedPrivateKeyInfo3.getEncryptionAlgorithm(), encryptedPrivateKeyInfo3.getEncryptedData(), cArr, z);
                                if (safeBag3.getBagAttributes() != null) {
                                    objects4 = safeBag3.getBagAttributes().getObjects();
                                    C22191 c22193 = c22191;
                                    r17 = c22193;
                                    string4 = c22193;
                                    while (objects4.hasMoreElements()) {
                                        ASN1Sequence aSN1Sequence9 = (ASN1Sequence) objects4.nextElement();
                                        aSN1ObjectIdentifier4 = (ASN1ObjectIdentifier) aSN1Sequence9.getObjectAt(i7);
                                        aSN1Set4 = (ASN1Set) aSN1Sequence9.getObjectAt(i6);
                                        if (aSN1Set4.size() > 0) {
                                            aSN1Primitive4 = (ASN1Primitive) aSN1Set4.getObjectAt(0);
                                            if (privateKeyUnwrapKey2 instanceof PKCS12BagAttributeCarrier) {
                                                pKCS12BagAttributeCarrier4 = (PKCS12BagAttributeCarrier) privateKeyUnwrapKey2;
                                                bagAttribute4 = pKCS12BagAttributeCarrier4.getBagAttribute(aSN1ObjectIdentifier4);
                                                if (bagAttribute4 != null) {
                                                    pKCS12BagAttributeCarrier4.setBagAttribute(aSN1ObjectIdentifier4, aSN1Primitive4);
                                                } else if (!bagAttribute4.toASN1Primitive().equals(aSN1Primitive4)) {
                                                    throw new IOException("attempt to add existing attribute with different value");
                                                }
                                            }
                                        } else {
                                            aSN1Primitive4 = null;
                                        }
                                        if (aSN1ObjectIdentifier4.equals((ASN1Primitive) pkcs_9_at_friendlyName)) {
                                            string4 = ((DERBMPString) aSN1Primitive4).getString();
                                            this.keys.put(string4, privateKeyUnwrapKey2);
                                        } else if (aSN1ObjectIdentifier4.equals((ASN1Primitive) pkcs_9_at_localKeyId)) {
                                            r17 = (ASN1OctetString) aSN1Primitive4;
                                        }
                                        i6 = 1;
                                        i7 = 0;
                                        string4 = string4;
                                        r17 = r17;
                                    }
                                } else {
                                    string4 = 0;
                                    r17 = 0;
                                }
                                if (r17 != 0) {
                                    str3 = new String(Hex.encode(r17.getOctets()));
                                    if (string4 == 0) {
                                        this.keys.put(str3, privateKeyUnwrapKey2);
                                    } else {
                                        this.localIds.put(string4, str3);
                                    }
                                } else {
                                    this.keys.put("unmarked", privateKeyUnwrapKey2);
                                    z2 = true;
                                }
                            } else if (safeBag3.getBagId().equals((ASN1Primitive) certBag)) {
                                vector.addElement(safeBag3);
                            } else {
                                System.out.println("extra in data " + safeBag3.getBagId());
                                System.out.println(ASN1Dump.dumpAsString(safeBag3));
                            }
                            i5++;
                            c22191 = null;
                            i6 = 1;
                            i7 = 0;
                        }
                        z3 = z;
                        i3 = i2;
                    } else if (contentInfo[i2].getContentType().equals((ASN1Primitive) encryptedData)) {
                        EncryptedData encryptedData2 = EncryptedData.getInstance(contentInfo[i2].getContent());
                        i3 = i2;
                        aSN1Sequence = ASN1Sequence.getInstance(cryptData(false, encryptedData2.getEncryptionAlgorithm(), cArr, z, encryptedData2.getContent().getOctets()));
                        i4 = 0;
                        while (i4 != aSN1Sequence.size()) {
                            safeBag2 = SafeBag.getInstance(aSN1Sequence.getObjectAt(i4));
                            if (safeBag2.getBagId().equals((ASN1Primitive) certBag)) {
                                vector.addElement(safeBag2);
                                z4 = z;
                                aSN1Sequence2 = aSN1Sequence;
                            } else if (safeBag2.getBagId().equals((ASN1Primitive) pkcs8ShroudedKeyBag)) {
                                EncryptedPrivateKeyInfo encryptedPrivateKeyInfo4 = EncryptedPrivateKeyInfo.getInstance(safeBag2.getBagValue());
                                privateKeyUnwrapKey = unwrapKey(encryptedPrivateKeyInfo4.getEncryptionAlgorithm(), encryptedPrivateKeyInfo4.getEncryptedData(), cArr, z);
                                pKCS12BagAttributeCarrier3 = (PKCS12BagAttributeCarrier) privateKeyUnwrapKey;
                                objects3 = safeBag2.getBagAttributes().getObjects();
                                aSN1OctetString3 = null;
                                string3 = null;
                                while (objects3.hasMoreElements()) {
                                    ASN1Sequence aSN1Sequence10 = (ASN1Sequence) objects3.nextElement();
                                    boolean z6 = z;
                                    aSN1ObjectIdentifier3 = (ASN1ObjectIdentifier) aSN1Sequence10.getObjectAt(0);
                                    ASN1Sequence aSN1Sequence11 = aSN1Sequence;
                                    aSN1Set3 = (ASN1Set) aSN1Sequence10.getObjectAt(1);
                                    if (aSN1Set3.size() > 0) {
                                        aSN1Primitive3 = (ASN1Primitive) aSN1Set3.getObjectAt(0);
                                        bagAttribute3 = pKCS12BagAttributeCarrier3.getBagAttribute(aSN1ObjectIdentifier3);
                                        if (bagAttribute3 != null) {
                                            pKCS12BagAttributeCarrier3.setBagAttribute(aSN1ObjectIdentifier3, aSN1Primitive3);
                                        } else if (!bagAttribute3.toASN1Primitive().equals(aSN1Primitive3)) {
                                            throw new IOException("attempt to add existing attribute with different value");
                                        }
                                    } else {
                                        aSN1Primitive3 = null;
                                    }
                                    if (aSN1ObjectIdentifier3.equals((ASN1Primitive) pkcs_9_at_friendlyName)) {
                                        string3 = ((DERBMPString) aSN1Primitive3).getString();
                                        this.keys.put(string3, privateKeyUnwrapKey);
                                    } else if (aSN1ObjectIdentifier3.equals((ASN1Primitive) pkcs_9_at_localKeyId)) {
                                        aSN1OctetString3 = (ASN1OctetString) aSN1Primitive3;
                                    }
                                    z = z6;
                                    aSN1Sequence = aSN1Sequence11;
                                }
                                z4 = z;
                                aSN1Sequence2 = aSN1Sequence;
                                str2 = new String(Hex.encode(aSN1OctetString3.getOctets()));
                                if (string3 == null) {
                                    this.keys.put(str2, privateKeyUnwrapKey);
                                } else {
                                    this.localIds.put(string3, str2);
                                }
                            } else {
                                z4 = z;
                                aSN1Sequence2 = aSN1Sequence;
                                if (safeBag2.getBagId().equals((ASN1Primitive) keyBag)) {
                                    privateKey = BouncyCastleProvider.getPrivateKey(PrivateKeyInfo.getInstance(safeBag2.getBagValue()));
                                    pKCS12BagAttributeCarrier2 = (PKCS12BagAttributeCarrier) privateKey;
                                    objects2 = safeBag2.getBagAttributes().getObjects();
                                    aSN1OctetString2 = null;
                                    string2 = null;
                                    while (objects2.hasMoreElements()) {
                                        ASN1Sequence aSN1Sequence12 = ASN1Sequence.getInstance(objects2.nextElement());
                                        aSN1ObjectIdentifier2 = ASN1ObjectIdentifier.getInstance(aSN1Sequence12.getObjectAt(0));
                                        aSN1Set2 = ASN1Set.getInstance(aSN1Sequence12.getObjectAt(1));
                                        if (aSN1Set2.size() > 0) {
                                            aSN1Primitive2 = (ASN1Primitive) aSN1Set2.getObjectAt(0);
                                            bagAttribute2 = pKCS12BagAttributeCarrier2.getBagAttribute(aSN1ObjectIdentifier2);
                                            if (bagAttribute2 != null) {
                                                pKCS12BagAttributeCarrier2.setBagAttribute(aSN1ObjectIdentifier2, aSN1Primitive2);
                                            } else if (!bagAttribute2.toASN1Primitive().equals(aSN1Primitive2)) {
                                                throw new IOException("attempt to add existing attribute with different value");
                                            }
                                            if (aSN1ObjectIdentifier2.equals((ASN1Primitive) pkcs_9_at_friendlyName)) {
                                                string2 = ((DERBMPString) aSN1Primitive2).getString();
                                                this.keys.put(string2, privateKey);
                                            } else if (aSN1ObjectIdentifier2.equals((ASN1Primitive) pkcs_9_at_localKeyId)) {
                                                aSN1OctetString2 = (ASN1OctetString) aSN1Primitive2;
                                            }
                                        }
                                    }
                                    str = new String(Hex.encode(aSN1OctetString2.getOctets()));
                                    if (string2 == null) {
                                        this.keys.put(str, privateKey);
                                    } else {
                                        this.localIds.put(string2, str);
                                    }
                                } else {
                                    System.out.println("extra in encryptedData " + safeBag2.getBagId());
                                    System.out.println(ASN1Dump.dumpAsString(safeBag2));
                                }
                            }
                            i4++;
                            z = z4;
                            aSN1Sequence = aSN1Sequence2;
                        }
                        z3 = z;
                    } else {
                        z3 = z;
                        i3 = i2;
                        System.out.println("extra " + contentInfo[i3].getContentType().getId());
                        System.out.println("extra " + ASN1Dump.dumpAsString(contentInfo[i3].getContent()));
                    }
                    i2 = i3 + 1;
                    z = z3;
                    c22191 = null;
                    i6 = 1;
                    i7 = 0;
                }
            } else {
                z2 = false;
            }
            this.certs = new IgnoresCaseHashtable();
            this.chainCerts = new Hashtable();
            this.keyCerts = new Hashtable();
            while (i != vector.size()) {
                safeBag = (SafeBag) vector.elementAt(i);
                certBag = CertBag.getInstance(safeBag.getBagValue());
                if (certBag.getCertId().equals((ASN1Primitive) x509Certificate)) {
                    throw new RuntimeException("Unsupported certificate type: " + certBag.getCertId());
                }
                GenerateCertificate = this.certFact.generateCertificate(new ByteArrayInputStream(((ASN1OctetString) certBag.getCertValue()).getOctets()));
                if (safeBag.getBagAttributes() != null) {
                    objects = safeBag.getBagAttributes().getObjects();
                    string = null;
                    aSN1OctetString = null;
                    while (objects.hasMoreElements()) {
                        ASN1Sequence aSN1Sequence13 = ASN1Sequence.getInstance(objects.nextElement());
                        aSN1ObjectIdentifier = ASN1ObjectIdentifier.getInstance(aSN1Sequence13.getObjectAt(0));
                        aSN1Set = ASN1Set.getInstance(aSN1Sequence13.getObjectAt(1));
                        if (aSN1Set.size() > 0) {
                            aSN1Primitive = (ASN1Primitive) aSN1Set.getObjectAt(0);
                            if (GenerateCertificate instanceof PKCS12BagAttributeCarrier) {
                                pKCS12BagAttributeCarrier = (PKCS12BagAttributeCarrier) GenerateCertificate;
                                bagAttribute = pKCS12BagAttributeCarrier.getBagAttribute(aSN1ObjectIdentifier);
                                if (bagAttribute != null) {
                                    pKCS12BagAttributeCarrier.setBagAttribute(aSN1ObjectIdentifier, aSN1Primitive);
                                } else if (!bagAttribute.toASN1Primitive().equals(aSN1Primitive)) {
                                    throw new IOException("attempt to add existing attribute with different value");
                                }
                            }
                            if (aSN1ObjectIdentifier.equals((ASN1Primitive) pkcs_9_at_friendlyName)) {
                                string = ((DERBMPString) aSN1Primitive).getString();
                            } else if (aSN1ObjectIdentifier.equals((ASN1Primitive) pkcs_9_at_localKeyId)) {
                                aSN1OctetString = (ASN1OctetString) aSN1Primitive;
                            }
                        }
                    }
                } else {
                    string = null;
                    aSN1OctetString = null;
                }
                this.chainCerts.put(new CertId(GenerateCertificate.getPublicKey()), GenerateCertificate);
                if (z2) {
                    if (aSN1OctetString != null) {
                        this.keyCerts.put(new String(Hex.encode(aSN1OctetString.getOctets())), GenerateCertificate);
                    }
                    if (string != null) {
                        this.certs.put(string, GenerateCertificate);
                    }
                } else if (this.keyCerts.isEmpty()) {
                    String str5 = new String(Hex.encode(createSubjectKeyId(GenerateCertificate.getPublicKey()).getKeyIdentifier()));
                    this.keyCerts.put(str5, GenerateCertificate);
                    IgnoresCaseHashtable ignoresCaseHashtable2 = this.keys;
                    ignoresCaseHashtable2.put(str5, ignoresCaseHashtable2.remove("unmarked"));
                }
            }
        } catch (Exception e4) {
            throw new IOException(e4.getMessage());
        }
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
        if (this.keys.get(str) != null) {
            throw new KeyStoreException("There is a key entry with the name " + str + LatexConstant.DECIMAL_POINT);
        }
        this.certs.put(str, certificate);
        this.chainCerts.put(new CertId(certificate.getPublicKey()), certificate);
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
        boolean z = key instanceof PrivateKey;
        if (!z) {
            throw new KeyStoreException("PKCS12 does not support non-PrivateKeys");
        }
        if (z && certificateArr == null) {
            throw new KeyStoreException("no certificate chain for private key");
        }
        if (this.keys.get(str) != null) {
            engineDeleteEntry(str);
        }
        this.keys.put(str, key);
        if (certificateArr != null) {
            this.certs.put(str, certificateArr[0]);
            for (int i = 0; i != certificateArr.length; i++) {
                this.chainCerts.put(new CertId(certificateArr[i].getPublicKey()), certificateArr[i]);
            }
        }
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
        throw new RuntimeException("operation not supported");
    }

    @Override // java.security.KeyStoreSpi
    public int engineSize() {
        Hashtable hashtable = new Hashtable();
        Enumeration enumerationKeys = this.certs.keys();
        while (enumerationKeys.hasMoreElements()) {
            hashtable.put(enumerationKeys.nextElement(), "cert");
        }
        Enumeration enumerationKeys2 = this.keys.keys();
        while (enumerationKeys2.hasMoreElements()) {
            String str = (String) enumerationKeys2.nextElement();
            if (hashtable.get(str) == null) {
                hashtable.put(str, "key");
            }
        }
        return hashtable.size();
    }

    @Override // java.security.KeyStoreSpi
    public void engineStore(OutputStream outputStream, char[] cArr) throws IOException {
        doStore(outputStream, cArr, false);
    }

    @Override // java.security.KeyStoreSpi
    public void engineStore(KeyStore.LoadStoreParameter loadStoreParameter) throws NoSuchAlgorithmException, IOException, CertificateException {
        PKCS12StoreParameter pKCS12StoreParameter;
        char[] password;
        if (loadStoreParameter == null) {
            throw new IllegalArgumentException("'param' arg cannot be null");
        }
        boolean z = loadStoreParameter instanceof PKCS12StoreParameter;
        if (!z && !(loadStoreParameter instanceof JDKPKCS12StoreParameter)) {
            throw new IllegalArgumentException("No support for 'param' of type " + loadStoreParameter.getClass().getName());
        }
        if (z) {
            pKCS12StoreParameter = (PKCS12StoreParameter) loadStoreParameter;
        } else {
            JDKPKCS12StoreParameter jDKPKCS12StoreParameter = (JDKPKCS12StoreParameter) loadStoreParameter;
            pKCS12StoreParameter = new PKCS12StoreParameter(jDKPKCS12StoreParameter.getOutputStream(), loadStoreParameter.getProtectionParameter(), jDKPKCS12StoreParameter.isUseDEREncoding());
        }
        KeyStore.ProtectionParameter protectionParameter = loadStoreParameter.getProtectionParameter();
        if (protectionParameter == null) {
            password = null;
        } else {
            if (!(protectionParameter instanceof KeyStore.PasswordProtection)) {
                throw new IllegalArgumentException("No support for protection parameter of type " + protectionParameter.getClass().getName());
            }
            password = ((KeyStore.PasswordProtection) protectionParameter).getPassword();
        }
        doStore(pKCS12StoreParameter.getOutputStream(), password, pKCS12StoreParameter.isForDEREncoding());
    }

    @Override // org.bouncycastle.jce.interfaces.BCKeyStore
    public void setRandom(SecureRandom secureRandom) {
        this.random = secureRandom;
    }

    protected PrivateKey unwrapKey(AlgorithmIdentifier algorithmIdentifier, byte[] bArr, char[] cArr, boolean z) throws IOException {
        ASN1ObjectIdentifier algorithm = algorithmIdentifier.getAlgorithm();
        try {
            if (!algorithm.m180on(PKCSObjectIdentifiers.pkcs_12PbeIds)) {
                if (algorithm.equals((ASN1Primitive) PKCSObjectIdentifiers.id_PBES2)) {
                    return (PrivateKey) createCipher(4, cArr, algorithmIdentifier).unwrap(bArr, "", 2);
                }
                throw new IOException("exception unwrapping private key - cannot recognise: " + algorithm);
            }
            PKCS12PBEParams pKCS12PBEParams = PKCS12PBEParams.getInstance(algorithmIdentifier.getParameters());
            PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(pKCS12PBEParams.getIV(), validateIterationCount(pKCS12PBEParams.getIterations()));
            Cipher cipherCreateCipher = this.helper.createCipher(algorithm.getId());
            cipherCreateCipher.init(4, new PKCS12Key(cArr, z), pBEParameterSpec);
            return (PrivateKey) cipherCreateCipher.unwrap(bArr, "", 2);
        } catch (Exception e) {
            throw new IOException("exception unwrapping private key - " + e.toString());
        }
    }

    protected byte[] wrapKey(String str, Key key, PKCS12PBEParams pKCS12PBEParams, char[] cArr) throws IOException {
        PBEKeySpec pBEKeySpec = new PBEKeySpec(cArr);
        try {
            SecretKeyFactory secretKeyFactoryCreateSecretKeyFactory = this.helper.createSecretKeyFactory(str);
            PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(pKCS12PBEParams.getIV(), pKCS12PBEParams.getIterations().intValue());
            Cipher cipherCreateCipher = this.helper.createCipher(str);
            cipherCreateCipher.init(3, secretKeyFactoryCreateSecretKeyFactory.generateSecret(pBEKeySpec), pBEParameterSpec);
            return cipherCreateCipher.wrap(key);
        } catch (Exception e) {
            throw new IOException("exception encrypting data - " + e.toString());
        }
    }
}
