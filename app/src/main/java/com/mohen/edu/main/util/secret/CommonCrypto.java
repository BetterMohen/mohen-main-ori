package com.mohen.edu.main.util.secret;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public final class CommonCrypto {
    private static final String AES = "AES";
    private static final int AES_KEY_SIZE = 128;
    private static final String AES_TRANS = "AES/GCM/NoPadding";
    private static final int GCM_IV_LEN = 12;
    private static final int GCM_TAG_LEN = 128;
    private static final String RSA = "RSA";
    private static final int RSA_KEY_SIZE = 2048;
    private static final String RSA_TRANS = "RSA/ECB/PKCS1Padding";

    public static KeyPair generateRSA() throws GeneralSecurityException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(2048);
        return keyPairGenerator.generateKeyPair();
    }

    public static byte[] toBytes(PublicKey publicKey) {
        return publicKey.getEncoded();
    }

    public static byte[] toBytes(PrivateKey privateKey) {
        return privateKey.getEncoded();
    }

    public static PublicKey restorePub(byte[] bArr) throws GeneralSecurityException {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArr));
    }

    public static PrivateKey restorePri(byte[] bArr) throws GeneralSecurityException {
        return KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(bArr));
    }

    public static class HybridCipher {
        public final byte[] aesKeyEnc;
        public final byte[] cipher;
        public final byte[] iv;

        public HybridCipher(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            this.aesKeyEnc = bArr;
            this.iv = bArr2;
            this.cipher = bArr3;
        }
    }

    public static HybridCipher encrypt(byte[] bArr, PublicKey publicKey) throws GeneralSecurityException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance(AES);
        keyGenerator.init(128);
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        byte[] bArr2 = new byte[12];
        SecureRandom.getInstanceStrong().nextBytes(bArr2);
        Cipher cipher = Cipher.getInstance(AES_TRANS);
        cipher.init(1, secretKeyGenerateKey, new GCMParameterSpec(128, bArr2));
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        Cipher cipher2 = Cipher.getInstance(RSA_TRANS);
        cipher2.init(1, publicKey);
        return new HybridCipher(cipher2.doFinal(secretKeyGenerateKey.getEncoded()), bArr2, bArrDoFinal);
    }

    public static byte[] decrypt(HybridCipher hybridCipher, PrivateKey privateKey) throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance(RSA_TRANS);
        cipher.init(2, privateKey);
        SecretKeySpec secretKeySpec = new SecretKeySpec(cipher.doFinal(hybridCipher.aesKeyEnc), AES);
        Cipher cipher2 = Cipher.getInstance(AES_TRANS);
        cipher2.init(2, secretKeySpec, new GCMParameterSpec(128, hybridCipher.iv));
        return cipher2.doFinal(hybridCipher.cipher);
    }

    public static byte[] sign(byte[] bArr, PrivateKey privateKey) throws GeneralSecurityException {
        Signature signature = Signature.getInstance("SHA256withRSA");
        signature.initSign(privateKey);
        signature.update(bArr);
        return signature.sign();
    }

    public static boolean verify(byte[] bArr, byte[] bArr2, PublicKey publicKey) throws GeneralSecurityException {
        Signature signature = Signature.getInstance("SHA256withRSA");
        signature.initVerify(publicKey);
        signature.update(bArr);
        return signature.verify(bArr2);
    }

    public static byte[] packForSign(long j, int i, byte[] bArr) {
        return ByteBuffer.allocate(bArr.length + 12).putLong(j).putInt(i).put(bArr).array();
    }
}
