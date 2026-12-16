package com.google.crypto.tink.subtle;

import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes4.dex */
public interface EngineWrapper<T> {

    public static class TCipher implements EngineWrapper<Cipher> {
        public TCipher() {
        }

        @Override // com.google.crypto.tink.subtle.EngineWrapper
        public /* bridge */ /* synthetic */ Object a(String r3, Provider r4) {
            return b(r3, r4);
        }

        public Cipher b(String r3, Provider r4) {
            if (r4 != null) goto L6;
            return Cipher.getInstance(r3);
        L6:
            return Cipher.getInstance(r3, r4);
        }
    }

    public static class TKeyAgreement implements EngineWrapper<KeyAgreement> {
        public TKeyAgreement() {
        }

        @Override // com.google.crypto.tink.subtle.EngineWrapper
        public /* bridge */ /* synthetic */ Object a(String r3, Provider r4) {
            return b(r3, r4);
        }

        public KeyAgreement b(String r3, Provider r4) {
            if (r4 != null) goto L6;
            return KeyAgreement.getInstance(r3);
        L6:
            return KeyAgreement.getInstance(r3, r4);
        }
    }

    public static class TKeyFactory implements EngineWrapper<KeyFactory> {
        public TKeyFactory() {
        }

        @Override // com.google.crypto.tink.subtle.EngineWrapper
        public /* bridge */ /* synthetic */ Object a(String r3, Provider r4) {
            return b(r3, r4);
        }

        public KeyFactory b(String r3, Provider r4) {
            if (r4 != null) goto L6;
            return KeyFactory.getInstance(r3);
        L6:
            return KeyFactory.getInstance(r3, r4);
        }
    }

    public static class TKeyPairGenerator implements EngineWrapper<KeyPairGenerator> {
        public TKeyPairGenerator() {
        }

        @Override // com.google.crypto.tink.subtle.EngineWrapper
        public /* bridge */ /* synthetic */ Object a(String r3, Provider r4) {
            return b(r3, r4);
        }

        public KeyPairGenerator b(String r3, Provider r4) {
            if (r4 != null) goto L6;
            return KeyPairGenerator.getInstance(r3);
        L6:
            return KeyPairGenerator.getInstance(r3, r4);
        }
    }

    public static class TMac implements EngineWrapper<Mac> {
        public TMac() {
        }

        @Override // com.google.crypto.tink.subtle.EngineWrapper
        public /* bridge */ /* synthetic */ Object a(String r3, Provider r4) {
            return b(r3, r4);
        }

        public Mac b(String r3, Provider r4) {
            if (r4 != null) goto L6;
            return Mac.getInstance(r3);
        L6:
            return Mac.getInstance(r3, r4);
        }
    }

    public static class TMessageDigest implements EngineWrapper<MessageDigest> {
        public TMessageDigest() {
        }

        @Override // com.google.crypto.tink.subtle.EngineWrapper
        public /* bridge */ /* synthetic */ Object a(String r3, Provider r4) {
            return b(r3, r4);
        }

        public MessageDigest b(String r3, Provider r4) {
            if (r4 != null) goto L6;
            return MessageDigest.getInstance(r3);
        L6:
            return MessageDigest.getInstance(r3, r4);
        }
    }

    public static class TSignature implements EngineWrapper<Signature> {
        public TSignature() {
        }

        @Override // com.google.crypto.tink.subtle.EngineWrapper
        public /* bridge */ /* synthetic */ Object a(String r3, Provider r4) {
            return b(r3, r4);
        }

        public Signature b(String r3, Provider r4) {
            if (r4 != null) goto L6;
            return Signature.getInstance(r3);
        L6:
            return Signature.getInstance(r3, r4);
        }
    }

    Object a(String r3, Provider r4);
}
