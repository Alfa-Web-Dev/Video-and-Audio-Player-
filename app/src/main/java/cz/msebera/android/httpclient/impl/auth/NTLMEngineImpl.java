package cz.msebera.android.httpclient.impl.auth;

import androidx.mediarouter.media.MediaRouter;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.foundation.tools.SameMD5;
import cz.msebera.android.httpclient.Consts;
import cz.msebera.android.httpclient.extras.Base64;
import java.nio.charset.Charset;
import java.security.Key;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.Arrays;
import java.util.Locale;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes6.dex */
final class NTLMEngineImpl implements NTLMEngine {
    private static final Charset DEFAULT_CHARSET = null;
    static final int FLAG_DOMAIN_PRESENT = 4096;
    static final int FLAG_REQUEST_128BIT_KEY_EXCH = 536870912;
    static final int FLAG_REQUEST_56BIT_ENCRYPTION = Integer.MIN_VALUE;
    static final int FLAG_REQUEST_ALWAYS_SIGN = 32768;
    static final int FLAG_REQUEST_EXPLICIT_KEY_EXCH = 1073741824;
    static final int FLAG_REQUEST_LAN_MANAGER_KEY = 128;
    static final int FLAG_REQUEST_NTLM2_SESSION = 524288;
    static final int FLAG_REQUEST_NTLMv1 = 512;
    static final int FLAG_REQUEST_OEM_ENCODING = 2;
    static final int FLAG_REQUEST_SEAL = 32;
    static final int FLAG_REQUEST_SIGN = 16;
    static final int FLAG_REQUEST_TARGET = 4;
    static final int FLAG_REQUEST_UNICODE_ENCODING = 1;
    static final int FLAG_REQUEST_VERSION = 33554432;
    static final int FLAG_TARGETINFO_PRESENT = 8388608;
    static final int FLAG_WORKSTATION_PRESENT = 8192;
    private static final byte[] MAGIC_TLS_SERVER_ENDPOINT = null;
    static final int MSV_AV_CHANNEL_BINDINGS = 10;
    static final int MSV_AV_DNS_COMPUTER_NAME = 3;
    static final int MSV_AV_DNS_DOMAIN_NAME = 4;
    static final int MSV_AV_DNS_TREE_NAME = 5;
    static final int MSV_AV_EOL = 0;
    static final int MSV_AV_FLAGS = 6;
    static final int MSV_AV_FLAGS_ACCOUNT_AUTH_CONSTAINED = 1;
    static final int MSV_AV_FLAGS_MIC = 2;
    static final int MSV_AV_FLAGS_UNTRUSTED_TARGET_SPN = 4;
    static final int MSV_AV_NB_COMPUTER_NAME = 1;
    static final int MSV_AV_NB_DOMAIN_NAME = 2;
    static final int MSV_AV_SINGLE_HOST = 8;
    static final int MSV_AV_TARGET_NAME = 9;
    static final int MSV_AV_TIMESTAMP = 7;
    private static final SecureRandom RND_GEN = null;
    private static final byte[] SEAL_MAGIC_CLIENT = null;
    private static final byte[] SEAL_MAGIC_SERVER = null;
    private static final byte[] SIGNATURE = null;
    private static final byte[] SIGN_MAGIC_CLIENT = null;
    private static final byte[] SIGN_MAGIC_SERVER = null;
    private static final String TYPE_1_MESSAGE = null;
    private static final Charset UNICODE_LITTLE_UNMARKED = null;

    protected static class CipherGen {
        protected final byte[] challenge;
        protected byte[] clientChallenge;
        protected byte[] clientChallenge2;
        protected final long currentTime;
        protected final String domain;
        protected byte[] lanManagerSessionKey;
        protected byte[] lm2SessionResponse;
        protected byte[] lmHash;
        protected byte[] lmResponse;
        protected byte[] lmUserSessionKey;
        protected byte[] lmv2Hash;
        protected byte[] lmv2Response;
        protected byte[] ntlm2SessionResponse;
        protected byte[] ntlm2SessionResponseUserSessionKey;
        protected byte[] ntlmHash;
        protected byte[] ntlmResponse;
        protected byte[] ntlmUserSessionKey;
        protected byte[] ntlmv2Blob;
        protected byte[] ntlmv2Hash;
        protected byte[] ntlmv2Response;
        protected byte[] ntlmv2UserSessionKey;
        protected final String password;
        protected final Random random;
        protected byte[] secondaryKey;
        protected final String target;
        protected final byte[] targetInformation;
        protected byte[] timestamp;
        protected final String user;

        @Deprecated
        public CipherGen(String r15, String r16, String r17, byte[] r18, String r19, byte[] r20, byte[] r21, byte[] r22, byte[] r23, byte[] r24) {
            this(NTLMEngineImpl.access$000(), System.currentTimeMillis(), r15, r16, r17, r18, r19, r20, r21, r22, r23, r24);
        }

        public byte[] getClientChallenge() throws NTLMEngineException {
            if (this.clientChallenge != null) goto L6;
            this.clientChallenge = NTLMEngineImpl.access$100(this.random);
        L6:
            return this.clientChallenge;
        }

        public byte[] getClientChallenge2() throws NTLMEngineException {
            if (this.clientChallenge2 != null) goto L6;
            this.clientChallenge2 = NTLMEngineImpl.access$100(this.random);
        L6:
            return this.clientChallenge2;
        }

        public byte[] getLM2SessionResponse() throws NTLMEngineException {
            if (this.lm2SessionResponse != null) goto L6;
            byte[] r3 = getClientChallenge();
            byte[] r4 = new byte[24];
            this.lm2SessionResponse = r4;
            System.arraycopy(r3, 0, r4, 0, r3.length);
            byte[] r5 = this.lm2SessionResponse;
            Arrays.fill(r5, r3.length, r5.length, (byte) 0);
        L6:
            return this.lm2SessionResponse;
        }

        public byte[] getLMHash() throws NTLMEngineException {
            if (this.lmHash != null) goto L6;
            this.lmHash = NTLMEngineImpl.access$300(this.password);
        L6:
            return this.lmHash;
        }

        public byte[] getLMResponse() throws NTLMEngineException {
            if (this.lmResponse != null) goto L6;
            this.lmResponse = NTLMEngineImpl.access$400(getLMHash(), this.challenge);
        L6:
            return this.lmResponse;
        }

        public byte[] getLMUserSessionKey() throws NTLMEngineException {
            if (this.lmUserSessionKey != null) goto L6;
            this.lmUserSessionKey = new byte[16];
            System.arraycopy(getLMHash(), 0, this.lmUserSessionKey, 0, 8);
            Arrays.fill(this.lmUserSessionKey, 8, 16, (byte) 0);
        L6:
            return this.lmUserSessionKey;
        }

        public byte[] getLMv2Hash() throws NTLMEngineException {
            if (this.lmv2Hash != null) goto L6;
            this.lmv2Hash = NTLMEngineImpl.access$600(this.domain, this.user, getNTLMHash());
        L6:
            return this.lmv2Hash;
        }

        public byte[] getLMv2Response() throws NTLMEngineException {
            if (this.lmv2Response != null) goto L6;
            this.lmv2Response = NTLMEngineImpl.access$900(getLMv2Hash(), this.challenge, getClientChallenge());
        L6:
            return this.lmv2Response;
        }

        public byte[] getLanManagerSessionKey() throws NTLMEngineException {
            if (this.lanManagerSessionKey != null) goto L11;
            byte[] r3 = new byte[14];     // Catch: Exception -> L7
            System.arraycopy(getLMHash(), 0, r3, 0, 8);     // Catch: Exception -> L7
            Arrays.fill(r3, 8, 14, (byte) -67);     // Catch: Exception -> L7
            Key r4 = NTLMEngineImpl.access$1000(r3, 0);     // Catch: Exception -> L7
            Key r5 = NTLMEngineImpl.access$1000(r3, 7);     // Catch: Exception -> L7
            byte[] r6 = new byte[8];     // Catch: Exception -> L7
            System.arraycopy(getLMResponse(), 0, r6, 0, 8);     // Catch: Exception -> L7
            Cipher r7 = Cipher.getInstance("DES/ECB/NoPadding");     // Catch: Exception -> L7
            r7.init(1, r4);     // Catch: Exception -> L7
            byte[] r8 = r7.doFinal(r6);     // Catch: Exception -> L7
            Cipher r9 = Cipher.getInstance("DES/ECB/NoPadding");     // Catch: Exception -> L7
            r9.init(1, r5);     // Catch: Exception -> L7
            byte[] r10 = r9.doFinal(r6);     // Catch: Exception -> L7
            byte[] r11 = new byte[16];     // Catch: Exception -> L7
            this.lanManagerSessionKey = r11;     // Catch: Exception -> L7
            System.arraycopy(r8, 0, r11, 0, r8.length);     // Catch: Exception -> L7
            System.arraycopy(r10, 0, this.lanManagerSessionKey, r8.length, r10.length);     // Catch: Exception -> L7
        L7:
            e = move-exception;
            throw new NTLMEngineException(e.getMessage(), e);
        L11:
            return this.lanManagerSessionKey;
        }

        public byte[] getNTLM2SessionResponse() throws NTLMEngineException {
            if (this.ntlm2SessionResponse != null) goto L6;
            this.ntlm2SessionResponse = NTLMEngineImpl.ntlm2SessionResponse(getNTLMHash(), this.challenge, getClientChallenge());
        L6:
            return this.ntlm2SessionResponse;
        }

        public byte[] getNTLM2SessionResponseUserSessionKey() throws NTLMEngineException {
            if (this.ntlm2SessionResponseUserSessionKey != null) goto L6;
            byte[] r3 = getLM2SessionResponse();
            byte[] r4 = this.challenge;
            byte[] r5 = new byte[r4.length + r3.length];
            System.arraycopy(r4, 0, r5, 0, r4.length);
            System.arraycopy(r3, 0, r5, this.challenge.length, r3.length);
            this.ntlm2SessionResponseUserSessionKey = NTLMEngineImpl.hmacMD5(r5, getNTLMUserSessionKey());
        L6:
            return this.ntlm2SessionResponseUserSessionKey;
        }

        public byte[] getNTLMHash() throws NTLMEngineException {
            if (this.ntlmHash != null) goto L6;
            this.ntlmHash = NTLMEngineImpl.access$500(this.password);
        L6:
            return this.ntlmHash;
        }

        public byte[] getNTLMResponse() throws NTLMEngineException {
            if (this.ntlmResponse != null) goto L6;
            this.ntlmResponse = NTLMEngineImpl.access$400(getNTLMHash(), this.challenge);
        L6:
            return this.ntlmResponse;
        }

        public byte[] getNTLMUserSessionKey() throws NTLMEngineException {
            if (this.ntlmUserSessionKey != null) goto L6;
            MD4 r3 = new MD4();
            r3.update(getNTLMHash());
            this.ntlmUserSessionKey = r3.getOutput();
        L6:
            return this.ntlmUserSessionKey;
        }

        public byte[] getNTLMv2Blob() throws NTLMEngineException {
            if (this.ntlmv2Blob != null) goto L6;
            this.ntlmv2Blob = NTLMEngineImpl.access$800(getClientChallenge2(), this.targetInformation, getTimestamp());
        L6:
            return this.ntlmv2Blob;
        }

        public byte[] getNTLMv2Hash() throws NTLMEngineException {
            if (this.ntlmv2Hash != null) goto L6;
            this.ntlmv2Hash = NTLMEngineImpl.access$700(this.domain, this.user, getNTLMHash());
        L6:
            return this.ntlmv2Hash;
        }

        public byte[] getNTLMv2Response() throws NTLMEngineException {
            if (this.ntlmv2Response != null) goto L6;
            this.ntlmv2Response = NTLMEngineImpl.access$900(getNTLMv2Hash(), this.challenge, getNTLMv2Blob());
        L6:
            return this.ntlmv2Response;
        }

        public byte[] getNTLMv2UserSessionKey() throws NTLMEngineException {
            if (this.ntlmv2UserSessionKey != null) goto L6;
            byte[] r3 = getNTLMv2Hash();
            byte[] r4 = new byte[16];
            System.arraycopy(getNTLMv2Response(), 0, r4, 0, 16);
            this.ntlmv2UserSessionKey = NTLMEngineImpl.hmacMD5(r4, r3);
        L6:
            return this.ntlmv2UserSessionKey;
        }

        public byte[] getSecondaryKey() throws NTLMEngineException {
            if (this.secondaryKey != null) goto L6;
            this.secondaryKey = NTLMEngineImpl.access$200(this.random);
        L6:
            return this.secondaryKey;
        }

        public byte[] getTimestamp() {
            if (this.timestamp != null) goto L8;
            long r3 = (this.currentTime + 11644473600000L) * 10000;
            this.timestamp = new byte[8];
            int r4 = 0;
        L5:
            if (r4 >= 8) goto L8;
            this.timestamp[r4] = (byte) r3;
            r3 = r3 >>> 8;
            r4 = r4 + 1;
        L8:
            return this.timestamp;
        }

        public CipherGen(Random r3, long r4, String r5, String r6, String r7, byte[] r8, String r9, byte[] r10, byte[] r11, byte[] r12, byte[] r13, byte[] r14) {
            this.lmHash = null;
            this.lmResponse = null;
            this.ntlmHash = null;
            this.ntlmResponse = null;
            this.ntlmv2Hash = null;
            this.lmv2Hash = null;
            this.lmv2Response = null;
            this.ntlmv2Blob = null;
            this.ntlmv2Response = null;
            this.ntlm2SessionResponse = null;
            this.lm2SessionResponse = null;
            this.lmUserSessionKey = null;
            this.ntlmUserSessionKey = null;
            this.ntlmv2UserSessionKey = null;
            this.ntlm2SessionResponseUserSessionKey = null;
            this.lanManagerSessionKey = null;
            this.random = r3;
            this.currentTime = r4;
            this.domain = r5;
            this.target = r9;
            this.user = r6;
            this.password = r7;
            this.challenge = r8;
            this.targetInformation = r10;
            this.clientChallenge = r11;
            this.clientChallenge2 = r12;
            this.secondaryKey = r13;
            this.timestamp = r14;
        }

        @Deprecated
        public CipherGen(String r11, String r12, String r13, byte[] r14, String r15, byte[] r16) {
            this(NTLMEngineImpl.access$000(), System.currentTimeMillis(), r11, r12, r13, r14, r15, r16);
        }

        public CipherGen(Random r15, long r16, String r18, String r19, String r20, byte[] r21, String r22, byte[] r23) {
            this(r15, r16, r18, r19, r20, r21, r22, r23, null, null, null, null);
        }
    }

    static class HMACMD5 {
        protected final byte[] ipad;
        protected final MessageDigest md5;
        protected final byte[] opad;

        HMACMD5(byte[] r8) {
            MessageDigest r3 = NTLMEngineImpl.getMD5();
            this.md5 = r3;
            this.ipad = new byte[64];
            this.opad = new byte[64];
            int r4 = r8.length;
            if (r4 <= 64) goto L5;
            r3.update(r8);
            r8 = r3.digest();
            r4 = r8.length;
        L5:
            int r5 = 0;
        L7:
            if (r5 >= r4) goto L9;
            this.ipad[r5] = (byte) (54 ^ r8[r5]);
            this.opad[r5] = (byte) (92 ^ r8[r5]);
            r5 = r5 + 1;
        L9:
            if (r5 >= 64) goto L11;
            this.ipad[r5] = 54;
            this.opad[r5] = 92;
            r5 = r5 + 1;
            goto L9
        L11:
            this.md5.reset();
            this.md5.update(this.ipad);
        }

        byte[] getOutput() {
            byte[] r3 = this.md5.digest();
            this.md5.update(this.opad);
            return this.md5.digest(r3);
        }

        void update(byte[] r3) {
            this.md5.update(r3);
        }

        void update(byte[] r3, int r4, int r5) {
            this.md5.update(r3, r4, r5);
        }
    }

    static class Handle {
        private final byte[] exportedSessionKey;
        private final boolean isConnection;
        final Mode mode;
        private final Cipher rc4;
        private byte[] sealingKey;
        int sequenceNumber;
        private byte[] signingKey;

        Handle(byte[] r3, Mode r4, boolean r5) throws NTLMEngineException {
            this.sequenceNumber = 0;
            this.exportedSessionKey = r3;
            this.isConnection = r5;
            this.mode = r4;
            MessageDigest r6 = NTLMEngineImpl.getMD5();     // Catch: Exception -> L6
            MessageDigest r7 = NTLMEngineImpl.getMD5();     // Catch: Exception -> L6
            r6.update(r3);     // Catch: Exception -> L6
            r7.update(r3);     // Catch: Exception -> L6
            if (r4 != Mode.CLIENT) goto L8;
            r6.update(NTLMEngineImpl.access$1100());     // Catch: Exception -> L6
            r7.update(NTLMEngineImpl.access$1200());     // Catch: Exception -> L6
        L9:
            this.signingKey = r6.digest();     // Catch: Exception -> L6
            this.sealingKey = r7.digest();     // Catch: Exception -> L6
            this.rc4 = initCipher();
            return;
        L8:
            r6.update(NTLMEngineImpl.access$1300());     // Catch: Exception -> L6
            r7.update(NTLMEngineImpl.access$1400());     // Catch: Exception -> L6
        L6:
            e = move-exception;
            throw new NTLMEngineException(e.getMessage(), e);
        }

        private void advanceMessageSequence() throws NTLMEngineException {
            if (this.isConnection == true) goto L5;
            MessageDigest r3 = NTLMEngineImpl.getMD5();
            r3.update(this.sealingKey);
            byte[] r4 = new byte[4];
            NTLMEngineImpl.writeULong(r4, this.sequenceNumber, 0);
            r3.update(r4);
            this.sealingKey = r3.digest();
            initCipher();
        L5:
            this.sequenceNumber++;
        }

        private byte[] computeSignature(byte[] r5) {
            byte[] r3 = new byte[16];
            r3[0] = 1;
            r3[1] = 0;
            r3[2] = 0;
            r3[3] = 0;
            HMACMD5 r4 = new HMACMD5(this.signingKey);
            r4.update(NTLMEngineImpl.access$1500(this.sequenceNumber));
            r4.update(r5);
            byte[] r6 = new byte[8];
            System.arraycopy(r4.getOutput(), 0, r6, 0, 8);
            System.arraycopy(encrypt(r6), 0, r3, 4, 8);
            NTLMEngineImpl.access$1600(r3, 12, this.sequenceNumber);
            return r3;
        }

        private byte[] decrypt(byte[] r3) {
            return this.rc4.update(r3);
        }

        private byte[] encrypt(byte[] r3) {
            return this.rc4.update(r3);
        }

        private Cipher initCipher() throws NTLMEngineException {
            Cipher r3 = Cipher.getInstance("RC4");     // Catch: Exception -> L7
            if (this.mode != Mode.CLIENT) goto L9;
            r3.init(1, new SecretKeySpec(this.sealingKey, "RC4"));     // Catch: Exception -> L7
            return r3;
        L9:
            r3.init(2, new SecretKeySpec(this.sealingKey, "RC4"));     // Catch: Exception -> L7
            return r3;
        L7:
            e = move-exception;
            throw new NTLMEngineException(e.getMessage(), e);
        }

        private boolean validateSignature(byte[] r3, byte[] r4) {
            return Arrays.equals(r3, computeSignature(r4));
        }

        public byte[] decryptAndVerifySignedMessage(byte[] r6) throws NTLMEngineException {
            byte[] r3 = new byte[16];
            System.arraycopy(r6, 0, r3, 0, 16);
            int r4 = r6.length - 16;
            byte[] r5 = new byte[r4];
            System.arraycopy(r6, 16, r5, 0, r4);
            byte[] r7 = decrypt(r5);
            if (validateSignature(r3, r7) == false) goto L7;
            advanceMessageSequence();
            return r7;
        L7:
            throw new NTLMEngineException("Wrong signature");
        }

        public byte[] getSealingKey() {
            return this.sealingKey;
        }

        public byte[] getSigningKey() {
            return this.signingKey;
        }

        public byte[] signAndEncryptMessage(byte[] r5) throws NTLMEngineException {
            byte[] r3 = encrypt(r5);
            byte[] r6 = computeSignature(r5);
            byte[] r4 = new byte[r6.length + r3.length];
            System.arraycopy(r6, 0, r4, 0, r6.length);
            System.arraycopy(r3, 0, r4, r6.length, r3.length);
            advanceMessageSequence();
            return r4;
        }
    }

    static class MD4 {
        protected int A;
        protected int B;
        protected int C;
        protected int D;
        protected long count;
        protected final byte[] dataBuffer;

        MD4() {
            this.A = 1732584193;
            this.B = -271733879;
            this.C = -1732584194;
            this.D = 271733878;
            this.count = 0;
            this.dataBuffer = new byte[64];
        }

        byte[] getOutput() {
            int r3 = (int) (this.count & 63);
            if (r3 >= 56) goto L5;
            int r4 = 56 - r3;
        L6:
            byte[] r5 = new byte[r4 + 8];
            r5[0] = -128;
            int r6 = 0;
        L8:
            if (r6 >= 8) goto L10;
            r5[r4 + r6] = (byte) ((this.count * 8) >>> (r6 * 8));
            r6 = r6 + 1;
            goto L8
        L10:
            update(r5);
            byte[] r7 = new byte[16];
            NTLMEngineImpl.writeULong(r7, this.A, 0);
            NTLMEngineImpl.writeULong(r7, this.B, 4);
            NTLMEngineImpl.writeULong(r7, this.C, 8);
            NTLMEngineImpl.writeULong(r7, this.D, 12);
            return r7;
        L5:
            r4 = 120 - r3;
            goto L6
        }

        protected void processBuffer() {
            int[] r3 = new int[16];
            int r4 = 0;
        L3:
            if (r4 >= 16) goto L5;
            byte[] r5 = this.dataBuffer;
            int r6 = r4 * 4;
            r3[r4] = (((r5[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + ((r5[r6 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) + ((r5[r6 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) + ((r5[r6 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24);
            r4 = r4 + 1;
            goto L3
        L5:
            int r7 = this.A;
            int r8 = this.B;
            int r9 = this.C;
            int r10 = this.D;
            round1(r3);
            round2(r3);
            round3(r3);
            this.A += r7;
            this.B += r8;
            this.C += r9;
            this.D += r10;
        }

        protected void round1(int[] r9) {
            int r3 = NTLMEngineImpl.rotintlft((this.A + NTLMEngineImpl.F(this.B, this.C, this.D)) + r9[0], 3);
            this.A = r3;
            int r4 = NTLMEngineImpl.rotintlft((this.D + NTLMEngineImpl.F(r3, this.B, this.C)) + r9[1], 7);
            this.D = r4;
            int r5 = NTLMEngineImpl.rotintlft((this.C + NTLMEngineImpl.F(r4, this.A, this.B)) + r9[2], 11);
            this.C = r5;
            int r6 = NTLMEngineImpl.rotintlft((this.B + NTLMEngineImpl.F(r5, this.D, this.A)) + r9[3], 19);
            this.B = r6;
            int r7 = NTLMEngineImpl.rotintlft((this.A + NTLMEngineImpl.F(r6, this.C, this.D)) + r9[4], 3);
            this.A = r7;
            int r8 = NTLMEngineImpl.rotintlft((this.D + NTLMEngineImpl.F(r7, this.B, this.C)) + r9[5], 7);
            this.D = r8;
            int r10 = NTLMEngineImpl.rotintlft((this.C + NTLMEngineImpl.F(r8, this.A, this.B)) + r9[6], 11);
            this.C = r10;
            int r11 = NTLMEngineImpl.rotintlft((this.B + NTLMEngineImpl.F(r10, this.D, this.A)) + r9[7], 19);
            this.B = r11;
            int r12 = NTLMEngineImpl.rotintlft((this.A + NTLMEngineImpl.F(r11, this.C, this.D)) + r9[8], 3);
            this.A = r12;
            int r13 = NTLMEngineImpl.rotintlft((this.D + NTLMEngineImpl.F(r12, this.B, this.C)) + r9[9], 7);
            this.D = r13;
            int r14 = NTLMEngineImpl.rotintlft((this.C + NTLMEngineImpl.F(r13, this.A, this.B)) + r9[10], 11);
            this.C = r14;
            int r15 = NTLMEngineImpl.rotintlft((this.B + NTLMEngineImpl.F(r14, this.D, this.A)) + r9[11], 19);
            this.B = r15;
            int r16 = NTLMEngineImpl.rotintlft((this.A + NTLMEngineImpl.F(r15, this.C, this.D)) + r9[12], 3);
            this.A = r16;
            int r17 = NTLMEngineImpl.rotintlft((this.D + NTLMEngineImpl.F(r16, this.B, this.C)) + r9[13], 7);
            this.D = r17;
            int r18 = NTLMEngineImpl.rotintlft((this.C + NTLMEngineImpl.F(r17, this.A, this.B)) + r9[14], 11);
            this.C = r18;
            this.B = NTLMEngineImpl.rotintlft((this.B + NTLMEngineImpl.F(r18, this.D, this.A)) + r9[15], 19);
        }

        protected void round2(int[] r10) {
            int r3 = NTLMEngineImpl.rotintlft(((this.A + NTLMEngineImpl.G(this.B, this.C, this.D)) + r10[0]) + 1518500249, 3);
            this.A = r3;
            int r4 = NTLMEngineImpl.rotintlft(((this.D + NTLMEngineImpl.G(r3, this.B, this.C)) + r10[4]) + 1518500249, 5);
            this.D = r4;
            int r5 = NTLMEngineImpl.rotintlft(((this.C + NTLMEngineImpl.G(r4, this.A, this.B)) + r10[8]) + 1518500249, 9);
            this.C = r5;
            int r6 = NTLMEngineImpl.rotintlft(((this.B + NTLMEngineImpl.G(r5, this.D, this.A)) + r10[12]) + 1518500249, 13);
            this.B = r6;
            int r7 = NTLMEngineImpl.rotintlft(((this.A + NTLMEngineImpl.G(r6, this.C, this.D)) + r10[1]) + 1518500249, 3);
            this.A = r7;
            int r8 = NTLMEngineImpl.rotintlft(((this.D + NTLMEngineImpl.G(r7, this.B, this.C)) + r10[5]) + 1518500249, 5);
            this.D = r8;
            int r9 = NTLMEngineImpl.rotintlft(((this.C + NTLMEngineImpl.G(r8, this.A, this.B)) + r10[9]) + 1518500249, 9);
            this.C = r9;
            int r11 = NTLMEngineImpl.rotintlft(((this.B + NTLMEngineImpl.G(r9, this.D, this.A)) + r10[13]) + 1518500249, 13);
            this.B = r11;
            int r12 = NTLMEngineImpl.rotintlft(((this.A + NTLMEngineImpl.G(r11, this.C, this.D)) + r10[2]) + 1518500249, 3);
            this.A = r12;
            int r13 = NTLMEngineImpl.rotintlft(((this.D + NTLMEngineImpl.G(r12, this.B, this.C)) + r10[6]) + 1518500249, 5);
            this.D = r13;
            int r14 = NTLMEngineImpl.rotintlft(((this.C + NTLMEngineImpl.G(r13, this.A, this.B)) + r10[10]) + 1518500249, 9);
            this.C = r14;
            int r15 = NTLMEngineImpl.rotintlft(((this.B + NTLMEngineImpl.G(r14, this.D, this.A)) + r10[14]) + 1518500249, 13);
            this.B = r15;
            int r16 = NTLMEngineImpl.rotintlft(((this.A + NTLMEngineImpl.G(r15, this.C, this.D)) + r10[3]) + 1518500249, 3);
            this.A = r16;
            int r17 = NTLMEngineImpl.rotintlft(((this.D + NTLMEngineImpl.G(r16, this.B, this.C)) + r10[7]) + 1518500249, 5);
            this.D = r17;
            int r18 = NTLMEngineImpl.rotintlft(((this.C + NTLMEngineImpl.G(r17, this.A, this.B)) + r10[11]) + 1518500249, 9);
            this.C = r18;
            this.B = NTLMEngineImpl.rotintlft(((this.B + NTLMEngineImpl.G(r18, this.D, this.A)) + r10[15]) + 1518500249, 13);
        }

        protected void round3(int[] r10) {
            int r3 = NTLMEngineImpl.rotintlft(((this.A + NTLMEngineImpl.H(this.B, this.C, this.D)) + r10[0]) + 1859775393, 3);
            this.A = r3;
            int r4 = NTLMEngineImpl.rotintlft(((this.D + NTLMEngineImpl.H(r3, this.B, this.C)) + r10[8]) + 1859775393, 9);
            this.D = r4;
            int r5 = NTLMEngineImpl.rotintlft(((this.C + NTLMEngineImpl.H(r4, this.A, this.B)) + r10[4]) + 1859775393, 11);
            this.C = r5;
            int r6 = NTLMEngineImpl.rotintlft(((this.B + NTLMEngineImpl.H(r5, this.D, this.A)) + r10[12]) + 1859775393, 15);
            this.B = r6;
            int r7 = NTLMEngineImpl.rotintlft(((this.A + NTLMEngineImpl.H(r6, this.C, this.D)) + r10[2]) + 1859775393, 3);
            this.A = r7;
            int r8 = NTLMEngineImpl.rotintlft(((this.D + NTLMEngineImpl.H(r7, this.B, this.C)) + r10[10]) + 1859775393, 9);
            this.D = r8;
            int r9 = NTLMEngineImpl.rotintlft(((this.C + NTLMEngineImpl.H(r8, this.A, this.B)) + r10[6]) + 1859775393, 11);
            this.C = r9;
            int r11 = NTLMEngineImpl.rotintlft(((this.B + NTLMEngineImpl.H(r9, this.D, this.A)) + r10[14]) + 1859775393, 15);
            this.B = r11;
            int r12 = NTLMEngineImpl.rotintlft(((this.A + NTLMEngineImpl.H(r11, this.C, this.D)) + r10[1]) + 1859775393, 3);
            this.A = r12;
            int r13 = NTLMEngineImpl.rotintlft(((this.D + NTLMEngineImpl.H(r12, this.B, this.C)) + r10[9]) + 1859775393, 9);
            this.D = r13;
            int r14 = NTLMEngineImpl.rotintlft(((this.C + NTLMEngineImpl.H(r13, this.A, this.B)) + r10[5]) + 1859775393, 11);
            this.C = r14;
            int r15 = NTLMEngineImpl.rotintlft(((this.B + NTLMEngineImpl.H(r14, this.D, this.A)) + r10[13]) + 1859775393, 15);
            this.B = r15;
            int r16 = NTLMEngineImpl.rotintlft(((this.A + NTLMEngineImpl.H(r15, this.C, this.D)) + r10[3]) + 1859775393, 3);
            this.A = r16;
            int r17 = NTLMEngineImpl.rotintlft(((this.D + NTLMEngineImpl.H(r16, this.B, this.C)) + r10[11]) + 1859775393, 9);
            this.D = r17;
            int r18 = NTLMEngineImpl.rotintlft(((this.C + NTLMEngineImpl.H(r17, this.A, this.B)) + r10[7]) + 1859775393, 11);
            this.C = r18;
            this.B = NTLMEngineImpl.rotintlft(((this.B + NTLMEngineImpl.H(r18, this.D, this.A)) + r10[15]) + 1859775393, 15);
        }

        void update(byte[] r9) {
            int r3 = (int) (this.count & 63);
            int r4 = 0;
        L3:
            int r5 = (r9.length - r4) + r3;
            byte[] r6 = this.dataBuffer;
            if (r5 < r6.length) goto L7;
            int r7 = r6.length - r3;
            System.arraycopy(r9, r4, r6, r3, r7);
            this.count += (long) r7;
            r4 = r4 + r7;
            processBuffer();
            r3 = 0;
            goto L3
        L7:
            if (r4 >= r9.length) goto L11;
            int r8 = r9.length - r4;
            System.arraycopy(r9, r4, r6, r3, r8);
            this.count += (long) r8;
            return;
        }
    }

    static final enum Mode extends Enum<Mode> {
        private static final /* synthetic */ Mode[] $VALUES = null;
        public static final Mode CLIENT = null;
        public static final Mode SERVER = null;

        static {
            Mode r3 = new Mode("CLIENT", 0);
            CLIENT = r3;
            Mode r4 = new Mode("SERVER", 1);
            SERVER = r4;
            $VALUES = new Mode[]{r3, r4};
        }

        private Mode(String r3, int r4) {
            super(r3, r4);
        }

        public static Mode valueOf(String r3) {
            return (Mode) Enum.valueOf(Mode.class, r3);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }
    }

    static class NTLMMessage {
        protected int currentOutputPosition;
        protected byte[] messageContents;

        NTLMMessage() {
            this.messageContents = null;
            this.currentOutputPosition = 0;
        }

        protected void addByte(byte r3) {
            byte[] r4 = this.messageContents;
            int r5 = this.currentOutputPosition;
            r4[r5] = r3;
            this.currentOutputPosition = r5 + 1;
        }

        protected void addBytes(byte[] r6) {
            if (r6 == null) goto L7;
            int r3 = r6.length;
            int r4 = 0;
        L5:
            if (r4 >= r3) goto L9;
            byte r5 = r6[r4];
            byte[] r7 = this.messageContents;
            int r8 = this.currentOutputPosition;
            r7[r8] = r5;
            this.currentOutputPosition = r8 + 1;
            r4 = r4 + 1;
            goto L5
        L9:
            return;
        }

        protected void addULong(int r3) {
            addByte((byte) (r3 & 255));
            addByte((byte) ((r3 >> 8) & 255));
            addByte((byte) ((r3 >> 16) & 255));
            addByte((byte) ((r3 >> 24) & 255));
        }

        protected void addUShort(int r3) {
            addByte((byte) (r3 & 255));
            addByte((byte) ((r3 >> 8) & 255));
        }

        protected void buildMessage() {
            throw new RuntimeException("Message builder not implemented for " + getClass().getName());
        }

        public byte[] getBytes() {
            if (this.messageContents != null) goto L5;
            buildMessage();
        L5:
            byte[] r3 = this.messageContents;
            int r4 = r3.length;
            int r5 = this.currentOutputPosition;
            if (r4 <= r5) goto L9;
            byte[] r6 = new byte[r5];
            System.arraycopy(r3, 0, r6, 0, r5);
            this.messageContents = r6;
        L9:
            return this.messageContents;
        }

        protected int getMessageLength() {
            return this.currentOutputPosition;
        }

        protected int getPreambleLength() {
            return NTLMEngineImpl.access$1800().length + 4;
        }

        public String getResponse() {
            return new String(Base64.encode(getBytes(), 2), Consts.ASCII);
        }

        protected void prepareResponse(int r3, int r4) {
            this.messageContents = new byte[r3];
            this.currentOutputPosition = 0;
            addBytes(NTLMEngineImpl.access$1800());
            addULong(r4);
        }

        protected byte readByte(int r4) throws NTLMEngineException {
            byte[] r3 = this.messageContents;
            if (r3.length < (r4 + 1)) goto L7;
            return r3[r4];
        L7:
            throw new NTLMEngineException("NTLM: Message too short");
        }

        protected void readBytes(byte[] r4, int r5) throws NTLMEngineException {
            byte[] r3 = this.messageContents;
            if (r3.length < (r4.length + r5)) goto L7;
            System.arraycopy(r3, r5, r4, 0, r4.length);
            return;
        L7:
            throw new NTLMEngineException("NTLM: Message too short");
        }

        protected byte[] readSecurityBuffer(int r3) throws NTLMEngineException {
            return NTLMEngineImpl.access$2100(this.messageContents, r3);
        }

        protected int readULong(int r3) throws NTLMEngineException {
            return NTLMEngineImpl.access$2000(this.messageContents, r3);
        }

        protected int readUShort(int r3) throws NTLMEngineException {
            return NTLMEngineImpl.access$1900(this.messageContents, r3);
        }

        NTLMMessage(String r3, int r4) throws NTLMEngineException {
            this(Base64.decode(r3.getBytes(NTLMEngineImpl.access$1700()), 2), r4);
        }

        NTLMMessage(byte[] r4, int r5) throws NTLMEngineException {
            int r3 = 0;
            this.currentOutputPosition = 0;
            this.messageContents = r4;
            if (r4.length < NTLMEngineImpl.access$1800().length) goto L18;
        L5:
            if (r3 >= NTLMEngineImpl.access$1800().length) goto L11;
            if (this.messageContents[r3] != NTLMEngineImpl.access$1800()[r3]) goto L10;
            r3 = r3 + 1;
            goto L5
        L10:
            throw new NTLMEngineException("NTLM message expected - instead got unrecognized bytes");
        L11:
            int r6 = readULong(NTLMEngineImpl.access$1800().length);
            if (r6 != r5) goto L16;
            this.currentOutputPosition = this.messageContents.length;
            return;
        L16:
            throw new NTLMEngineException("NTLM type " + Integer.toString(r5) + " message expected - instead got type " + Integer.toString(r6));
        L18:
            throw new NTLMEngineException("NTLM message decoding error - packet too short");
        }
    }

    static class Type1Message extends NTLMMessage {
        private final byte[] domainBytes;
        private final int flags;
        private final byte[] hostBytes;

        Type1Message(String r3, String r4) throws NTLMEngineException {
            this(r3, r4, null);
        }

        private int getDefaultFlags() {
            return -1576500735;
        }

        @Override // cz.msebera.android.httpclient.impl.auth.NTLMEngineImpl.NTLMMessage
        protected void buildMessage() {
            byte[] r3 = this.domainBytes;
            int r4 = 0;
            if (r3 == null) goto L5;
            int r5 = r3.length;
        L6:
            byte[] r6 = this.hostBytes;
            if (r6 == null) goto L9;
            r4 = r6.length;
        L9:
            prepareResponse((r4 + 40) + r5, 1);
            addULong(this.flags);
            addUShort(r5);
            addUShort(r5);
            addULong(r4 + 40);
            addUShort(r4);
            addUShort(r4);
            addULong(40);
            addUShort(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_PRESENTATION_DISPLAY_CHANGED);
            addULong(2600);
            addUShort(3840);
            byte[] r7 = this.hostBytes;
            if (r7 == null) goto L12;
            addBytes(r7);
        L12:
            byte[] r8 = this.domainBytes;
            if (r8 == null) goto L16;
            addBytes(r8);
            return;
        L16:
            return;
        L5:
            r5 = 0;
            goto L6
        }

        Type1Message(String r3, String r4, Integer r5) throws NTLMEngineException {
            if (r5 != null) goto L5;
            int r6 = getDefaultFlags();
        L6:
            this.flags = r6;
            String r7 = NTLMEngineImpl.access$2200(r4);
            String r8 = NTLMEngineImpl.access$2300(r3);
            byte[] r9 = null;
            if (r7 == null) goto L9;
            byte[] r10 = r7.getBytes(NTLMEngineImpl.access$2400());
        L10:
            this.hostBytes = r10;
            if (r8 == null) goto L13;
            r9 = r8.toUpperCase(Locale.ROOT).getBytes(NTLMEngineImpl.access$2400());
        L13:
            this.domainBytes = r9;
            return;
        L9:
            r10 = null;
            goto L10
        L5:
            r6 = r5.intValue();
            goto L6
        }

        Type1Message() {
            this.hostBytes = null;
            this.domainBytes = null;
            this.flags = getDefaultFlags();
        }
    }

    static class Type2Message extends NTLMMessage {
        protected final byte[] challenge;
        protected final int flags;
        protected String target;
        protected byte[] targetInfo;

        Type2Message(String r3) throws NTLMEngineException {
            this(Base64.decode(r3.getBytes(NTLMEngineImpl.access$1700()), 2));
        }

        byte[] getChallenge() {
            return this.challenge;
        }

        int getFlags() {
            return this.flags;
        }

        String getTarget() {
            return this.target;
        }

        byte[] getTargetInfo() {
            return this.targetInfo;
        }

        Type2Message(byte[] r4) throws NTLMEngineException {
            super(r4, 2);
            byte[] r5 = new byte[8];
            this.challenge = r5;
            readBytes(r5, 24);
            int r3 = readULong(20);
            this.flags = r3;
            this.target = null;
            if (getMessageLength() < 20) goto L7;
            byte[] r6 = readSecurityBuffer(12);
            if (r6.length == 0) goto L7;
            this.target = new String(r6, NTLMEngineImpl.access$2500(r3));
        L7:
            this.targetInfo = null;
            if (getMessageLength() < 48) goto L13;
            byte[] r7 = readSecurityBuffer(40);
            if (r7.length == 0) goto L14;
            this.targetInfo = r7;
            return;
        L14:
            return;
        }
    }

    static class Type3Message extends NTLMMessage {
        protected final boolean computeMic;
        protected final byte[] domainBytes;
        protected final byte[] exportedSessionKey;
        protected final byte[] hostBytes;
        protected byte[] lmResp;
        protected byte[] ntResp;
        protected final byte[] sessionKey;
        protected final byte[] type1Message;
        protected final int type2Flags;
        protected final byte[] type2Message;
        protected final byte[] userBytes;

        Type3Message(String r13, String r14, String r15, String r16, byte[] r17, int r18, String r19, byte[] r20) throws NTLMEngineException {
            this(r13, r14, r15, r16, r17, r18, r19, r20, null, null, null);
        }

        private byte[] addGssMicAvsToTargetInfo(byte[] r8, Certificate r9) throws NTLMEngineException {
            byte[] r3 = new byte[r8.length + 28];
            int r4 = r8.length;
            int r5 = r4 - 4;
            System.arraycopy(r8, 0, r3, 0, r5);
            NTLMEngineImpl.writeUShort(r3, 6, r5);
            NTLMEngineImpl.writeUShort(r3, 4, r4 - 2);
            NTLMEngineImpl.writeULong(r3, 2, r4);
            NTLMEngineImpl.writeUShort(r3, 10, r4 + 4);
            NTLMEngineImpl.writeUShort(r3, 16, r4 + 6);
            byte[] r10 = MessageDigest.getInstance("SHA-256").digest(r9.getEncoded());     // Catch: NoSuchAlgorithmException -> L6 CertificateEncodingException -> L8
            byte[] r11 = new byte[(NTLMEngineImpl.access$2600().length + 20) + r10.length];     // Catch: NoSuchAlgorithmException -> L6 CertificateEncodingException -> L8
            NTLMEngineImpl.writeULong(r11, 53, 16);     // Catch: NoSuchAlgorithmException -> L6 CertificateEncodingException -> L8
            System.arraycopy(NTLMEngineImpl.access$2600(), 0, r11, 20, NTLMEngineImpl.access$2600().length);     // Catch: NoSuchAlgorithmException -> L6 CertificateEncodingException -> L8
            System.arraycopy(r10, 0, r11, NTLMEngineImpl.access$2600().length + 20, r10.length);     // Catch: NoSuchAlgorithmException -> L6 CertificateEncodingException -> L8
            System.arraycopy(NTLMEngineImpl.getMD5().digest(r11), 0, r3, r4 + 8, 16);
            return r3;
        L6:
            e = move-exception;
            throw new NTLMEngineException(e.getMessage(), e);
        L8:
            e = move-exception;
            throw new NTLMEngineException(e.getMessage(), e);
        }

        @Override // cz.msebera.android.httpclient.impl.auth.NTLMEngineImpl.NTLMMessage
        protected void buildMessage() {
            int r3 = this.ntResp.length;
            int r4 = this.lmResp.length;
            byte[] r5 = this.domainBytes;
            if (r5 == null) goto L5;
            int r6 = r5.length;
        L6:
            byte[] r7 = this.hostBytes;
            if (r7 == null) goto L9;
            int r8 = r7.length;
        L10:
            int r9 = this.userBytes.length;
            byte[] r10 = this.sessionKey;
            if (r10 == null) goto L13;
            int r11 = r10.length;
        L15:
            if (this.computeMic == false) goto L17;
            int r12 = 16;
        L18:
            int r13 = r12 + 72;
            int r14 = r13 + r4;
            int r15 = r14 + r3;
            int r16 = r15 + r6;
            int r17 = r16 + r9;
            int r18 = r17 + r8;
            prepareResponse(r18 + r11, 3);
            addUShort(r4);
            addUShort(r4);
            addULong(r13);
            addUShort(r3);
            addUShort(r3);
            addULong(r14);
            addUShort(r6);
            addUShort(r6);
            addULong(r15);
            addUShort(r9);
            addUShort(r9);
            addULong(r16);
            addUShort(r8);
            addUShort(r8);
            addULong(r17);
            addUShort(r11);
            addUShort(r11);
            addULong(r18);
            addULong(this.type2Flags);
            addUShort(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_PRESENTATION_DISPLAY_CHANGED);
            addULong(2600);
            addUShort(3840);
            if (this.computeMic == false) goto L21;
            int r19 = this.currentOutputPosition;
            this.currentOutputPosition = r19 + 16;
        L22:
            addBytes(this.lmResp);
            addBytes(this.ntResp);
            addBytes(this.domainBytes);
            addBytes(this.userBytes);
            addBytes(this.hostBytes);
            byte[] r20 = this.sessionKey;
            if (r20 == null) goto L26;
            addBytes(r20);
        L26:
            if (this.computeMic == false) goto L29;
            HMACMD5 r21 = new HMACMD5(this.exportedSessionKey);
            r21.update(this.type1Message);
            r21.update(this.type2Message);
            r21.update(this.messageContents);
            byte[] r22 = r21.getOutput();
            System.arraycopy(r22, 0, this.messageContents, r19, r22.length);
            return;
        L29:
            return;
        L21:
            r19 = -1;
            goto L22
        L17:
            r12 = 0;
            goto L18
        L13:
            r11 = 0;
            goto L15
        L9:
            r8 = 0;
            goto L10
        L5:
            r6 = 0;
            goto L6
        }

        public byte[] getEncryptedRandomSessionKey() {
            return this.sessionKey;
        }

        public byte[] getExportedSessionKey() {
            return this.exportedSessionKey;
        }

        Type3Message(Random r16, long r17, String r19, String r20, String r21, String r22, byte[] r23, int r24, String r25, byte[] r26) throws NTLMEngineException {
            this(r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, null, null, null);
        }

        Type3Message(String r16, String r17, String r18, String r19, byte[] r20, int r21, String r22, byte[] r23, Certificate r24, byte[] r25, byte[] r26) throws NTLMEngineException {
            this(NTLMEngineImpl.access$000(), System.currentTimeMillis(), r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26);
        }

        Type3Message(Random r17, long r18, String r20, String r21, String r22, String r23, byte[] r24, int r25, String r26, byte[] r27, Certificate r28, byte[] r29, byte[] r30) throws NTLMEngineException {
            if (r17 == null) goto L52;
            this.type2Flags = r25;
            this.type1Message = r29;
            this.type2Message = r30;
            String r4 = NTLMEngineImpl.access$2200(r21);
            String r9 = NTLMEngineImpl.access$2300(r20);
            if (r28 == null) goto L7;
            byte[] r3 = addGssMicAvsToTargetInfo(r27, r28);
            this.computeMic = true;
            byte[] r14 = r3;
        L8:
            CipherGen r5 = new CipherGen(r17, r18, r9, r22, r23, r24, r26, r14);
            if ((8388608 & r25) == 0) goto L17;
            if (r27 == null) goto L17;
            if (r26 == null) goto L17;
            this.ntResp = r5.getNTLMv2Response();     // Catch: NTLMEngineException -> L27
            this.lmResp = r5.getLMv2Response();     // Catch: NTLMEngineException -> L27
            if ((r25 & 128) == 0) goto L15;
            byte[] r6 = r5.getLanManagerSessionKey();     // Catch: NTLMEngineException -> L27
        L53:
        L31:
            byte[] r7 = null;
            if ((r25 & 16) == 0) goto L38;
            if ((1073741824 & r25) == 0) goto L36;
            byte[] r8 = r5.getSecondaryKey();
            this.exportedSessionKey = r8;
            this.sessionKey = NTLMEngineImpl.RC4(r8, r6);
        L40:
            Charset r10 = NTLMEngineImpl.access$2500(r25);
            if (r4 == null) goto L43;
            byte[] r11 = r4.getBytes(r10);
        L44:
            this.hostBytes = r11;
            if (r9 == null) goto L47;
            r7 = r9.toUpperCase(Locale.ROOT).getBytes(r10);
        L47:
            this.domainBytes = r7;
            this.userBytes = r22.getBytes(r10);
            return;
        L43:
            r11 = null;
            goto L44
        L36:
            this.sessionKey = r6;
            this.exportedSessionKey = r6;
            goto L40
        L38:
            if (this.computeMic == true) goto L50;
            this.sessionKey = null;
            this.exportedSessionKey = null;
            goto L40
        L50:
            throw new NTLMEngineException("Cannot sign/seal: no exported session key");
        L15:
            r6 = r5.getNTLMv2UserSessionKey();     // Catch: NTLMEngineException -> L27
        L17:
            if ((524288 & r25) == 0) goto L22;
            this.ntResp = r5.getNTLM2SessionResponse();     // Catch: NTLMEngineException -> L27
            this.lmResp = r5.getLM2SessionResponse();     // Catch: NTLMEngineException -> L27
            if ((r25 & 128) == 0) goto L21;
            r6 = r5.getLanManagerSessionKey();     // Catch: NTLMEngineException -> L27
            goto L53
        L21:
            r6 = r5.getNTLM2SessionResponseUserSessionKey();     // Catch: NTLMEngineException -> L27
            goto L53
        L22:
            this.ntResp = r5.getNTLMResponse();     // Catch: NTLMEngineException -> L27
            this.lmResp = r5.getLMResponse();     // Catch: NTLMEngineException -> L27
            if ((r25 & 128) == 0) goto L25;
            r6 = r5.getLanManagerSessionKey();     // Catch: NTLMEngineException -> L27
            goto L53
        L25:
            r6 = r5.getNTLMUserSessionKey();     // Catch: NTLMEngineException -> L27
        L27:
            this.ntResp = new byte[0];
            this.lmResp = r5.getLMResponse();
            if ((r25 & 128) == 0) goto L30;
            r6 = r5.getLanManagerSessionKey();
            goto L31
        L30:
            r6 = r5.getLMUserSessionKey();
            goto L31
        L7:
            this.computeMic = false;
            r14 = r27;
            goto L8
        L52:
            throw new NTLMEngineException("Random generator not available");
        }
    }

    static {
        UNICODE_LITTLE_UNMARKED = Charset.forName("UnicodeLittleUnmarked");
        DEFAULT_CHARSET = Consts.ASCII;
        SecureRandom r3 = SecureRandom.getInstance("SHA1PRNG");     // Catch: Exception -> L5
    L6:
        RND_GEN = r3;
        SIGNATURE = getNullTerminatedAsciiString("NTLMSSP");
        SIGN_MAGIC_SERVER = getNullTerminatedAsciiString("session key to server-to-client signing key magic constant");
        SIGN_MAGIC_CLIENT = getNullTerminatedAsciiString("session key to client-to-server signing key magic constant");
        SEAL_MAGIC_SERVER = getNullTerminatedAsciiString("session key to server-to-client sealing key magic constant");
        SEAL_MAGIC_CLIENT = getNullTerminatedAsciiString("session key to client-to-server sealing key magic constant");
        MAGIC_TLS_SERVER_ENDPOINT = "tls-server-end-point:".getBytes(Consts.ASCII);
        TYPE_1_MESSAGE = new Type1Message().getResponse();
        return;
    L5:
        r3 = null;
        goto L6
    }

    NTLMEngineImpl() {
    }

    static int F(int r3, int r4, int r5) {
        int r6 = r4 & r3;
        return ((~r3) & r5) | r6;
    }

    static int G(int r3, int r4, int r5) {
        return (r3 & (r4 | r5)) | (r4 & r5);
    }

    static int H(int r3, int r4, int r5) {
        return (r3 ^ r4) ^ r5;
    }

    static byte[] RC4(byte[] r3, byte[] r4) throws NTLMEngineException {
        Cipher r5 = Cipher.getInstance("RC4");     // Catch: Exception -> L5
        r5.init(1, new SecretKeySpec(r4, "RC4"));     // Catch: Exception -> L5
        return r5.doFinal(r3);
    L5:
        e = move-exception;
        throw new NTLMEngineException(e.getMessage(), e);
    }

    static /* synthetic */ SecureRandom access$000() {
        return RND_GEN;
    }

    static /* synthetic */ byte[] access$100(Random r3) {
        return makeRandomChallenge(r3);
    }

    static /* synthetic */ Key access$1000(byte[] r3, int r4) {
        return createDESKey(r3, r4);
    }

    static /* synthetic */ byte[] access$1100() {
        return SIGN_MAGIC_CLIENT;
    }

    static /* synthetic */ byte[] access$1200() {
        return SEAL_MAGIC_CLIENT;
    }

    static /* synthetic */ byte[] access$1300() {
        return SIGN_MAGIC_SERVER;
    }

    static /* synthetic */ byte[] access$1400() {
        return SEAL_MAGIC_SERVER;
    }

    static /* synthetic */ byte[] access$1500(int r3) {
        return encodeLong(r3);
    }

    static /* synthetic */ void access$1600(byte[] r3, int r4, int r5) {
        encodeLong(r3, r4, r5);
    }

    static /* synthetic */ Charset access$1700() {
        return DEFAULT_CHARSET;
    }

    static /* synthetic */ byte[] access$1800() {
        return SIGNATURE;
    }

    static /* synthetic */ int access$1900(byte[] r3, int r4) {
        return readUShort(r3, r4);
    }

    static /* synthetic */ byte[] access$200(Random r3) {
        return makeSecondaryKey(r3);
    }

    static /* synthetic */ int access$2000(byte[] r3, int r4) {
        return readULong(r3, r4);
    }

    static /* synthetic */ byte[] access$2100(byte[] r3, int r4) {
        return readSecurityBuffer(r3, r4);
    }

    static /* synthetic */ String access$2200(String r3) {
        return convertHost(r3);
    }

    static /* synthetic */ String access$2300(String r3) {
        return convertDomain(r3);
    }

    static /* synthetic */ Charset access$2400() {
        return UNICODE_LITTLE_UNMARKED;
    }

    static /* synthetic */ Charset access$2500(int r3) throws NTLMEngineException {
        return getCharset(r3);
    }

    static /* synthetic */ byte[] access$2600() {
        return MAGIC_TLS_SERVER_ENDPOINT;
    }

    static /* synthetic */ byte[] access$300(String r3) throws NTLMEngineException {
        return lmHash(r3);
    }

    static /* synthetic */ byte[] access$400(byte[] r3, byte[] r4) throws NTLMEngineException {
        return lmResponse(r3, r4);
    }

    static /* synthetic */ byte[] access$500(String r3) throws NTLMEngineException {
        return ntlmHash(r3);
    }

    static /* synthetic */ byte[] access$600(String r3, String r4, byte[] r5) throws NTLMEngineException {
        return lmv2Hash(r3, r4, r5);
    }

    static /* synthetic */ byte[] access$700(String r3, String r4, byte[] r5) throws NTLMEngineException {
        return ntlmv2Hash(r3, r4, r5);
    }

    static /* synthetic */ byte[] access$800(byte[] r3, byte[] r4, byte[] r5) {
        return createBlob(r3, r4, r5);
    }

    static /* synthetic */ byte[] access$900(byte[] r3, byte[] r4, byte[] r5) {
        return lmv2Response(r3, r4, r5);
    }

    private static String convertDomain(String r3) {
        return stripDotSuffix(r3);
    }

    private static String convertHost(String r3) {
        return stripDotSuffix(r3);
    }

    private static byte[] createBlob(byte[] r7, byte[] r8, byte[] r9) {
        byte[] r5 = new byte[((r9.length + 20) + r8.length) + 4];
        System.arraycopy(new byte[]{1, 1, 0, 0}, 0, r5, 0, 4);
        System.arraycopy(new byte[]{0, 0, 0, 0}, 0, r5, 4, 4);
        System.arraycopy(r9, 0, r5, 8, r9.length);
        int r10 = r9.length;
        System.arraycopy(r7, 0, r5, 8 + r10, 8);
        System.arraycopy(new byte[]{0, 0, 0, 0}, 0, r5, r10 + 16, 4);
        int r11 = r10 + 20;
        System.arraycopy(r8, 0, r5, r11, r8.length);
        System.arraycopy(new byte[]{0, 0, 0, 0}, 0, r5, r11 + r8.length, 4);
        return r5;
    }

    private static Key createDESKey(byte[] r17, int r18) {
        byte[] r3 = new byte[7];
        System.arraycopy(r17, r18, r3, 0, 7);
        byte r4 = r3[0];
        byte r6 = r3[1];
        byte r5 = (byte) ((r4 << 7) | ((r6 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >>> 1));
        byte r9 = r3[2];
        byte r7 = (byte) ((r6 << 6) | ((r9 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >>> 2));
        byte r12 = r3[3];
        byte r10 = (byte) ((r9 << 5) | ((r12 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >>> 3));
        byte r14 = r3[4];
        byte r13 = (byte) ((r12 << 4) | ((r14 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >>> 4));
        byte r15 = r3[5];
        byte r8 = (byte) (((r15 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >>> 5) | (r14 << 3));
        byte r11 = r3[6];
        byte[] r16 = {r4, r5, r7, r10, r13, r8, (byte) ((r15 << 2) | ((r11 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >>> 6)), (byte) (r11 << 1)};
        oddParity(r16);
        return new SecretKeySpec(r16, "DES");
    }

    private static byte[] encodeLong(int r3) {
        byte[] r4 = new byte[4];
        encodeLong(r4, 0, r3);
        return r4;
    }

    private static Charset getCharset(int r3) throws NTLMEngineException {
        if ((r3 & 1) == 0) goto L5;
        Charset r4 = UNICODE_LITTLE_UNMARKED;
        if (r4 == null) goto L10;
        return r4;
    L10:
        throw new NTLMEngineException("Unicode not supported");
    L5:
        return DEFAULT_CHARSET;
    }

    static MessageDigest getMD5() {
        return MessageDigest.getInstance(SameMD5.TAG);
    L4:
        e = move-exception;
        throw new RuntimeException("MD5 message digest doesn't seem to exist - fatal error: " + e.getMessage(), e);
    }

    private static byte[] getNullTerminatedAsciiString(String r3) {
        byte[] r4 = r3.getBytes(Consts.ASCII);
        byte[] r5 = new byte[r4.length + 1];
        System.arraycopy(r4, 0, r5, 0, r4.length);
        r5[r4.length] = 0;
        return r5;
    }

    static String getType1Message(String r3, String r4) {
        return TYPE_1_MESSAGE;
    }

    static String getType3Message(String r9, String r10, String r11, String r12, byte[] r13, int r14, String r15, byte[] r16) throws NTLMEngineException {
        return new Type3Message(r12, r11, r9, r10, r13, r14, r15, r16).getResponse();
    }

    static byte[] hmacMD5(byte[] r3, byte[] r4) throws NTLMEngineException {
        HMACMD5 r5 = new HMACMD5(r4);
        r5.update(r3);
        return r5.getOutput();
    }

    private static byte[] lmHash(String r5) throws NTLMEngineException {
        String r6 = r5.toUpperCase(Locale.ROOT);     // Catch: Exception -> L4
        Charset r3 = Consts.ASCII;     // Catch: Exception -> L4
        byte[] r7 = r6.getBytes(r3);     // Catch: Exception -> L4
        byte[] r4 = new byte[14];     // Catch: Exception -> L4
        System.arraycopy(r7, 0, r4, 0, Math.min(r7.length, 14));     // Catch: Exception -> L4
        Key r8 = createDESKey(r4, 0);     // Catch: Exception -> L4
        Key r9 = createDESKey(r4, 7);     // Catch: Exception -> L4
        byte[] r10 = "KGS!@#$%".getBytes(r3);     // Catch: Exception -> L4
        Cipher r11 = Cipher.getInstance("DES/ECB/NoPadding");     // Catch: Exception -> L4
        r11.init(1, r8);     // Catch: Exception -> L4
        byte[] r12 = r11.doFinal(r10);     // Catch: Exception -> L4
        r11.init(1, r9);     // Catch: Exception -> L4
        byte[] r13 = r11.doFinal(r10);     // Catch: Exception -> L4
        byte[] r14 = new byte[16];     // Catch: Exception -> L4
        System.arraycopy(r12, 0, r14, 0, 8);     // Catch: Exception -> L4
        System.arraycopy(r13, 0, r14, 8, 8);     // Catch: Exception -> L4
        return r14;
    L4:
        e = move-exception;
        throw new NTLMEngineException(e.getMessage(), e);
    }

    private static byte[] lmResponse(byte[] r6, byte[] r7) throws NTLMEngineException {
        byte[] r3 = new byte[21];     // Catch: Exception -> L5
        System.arraycopy(r6, 0, r3, 0, 16);     // Catch: Exception -> L5
        Key r8 = createDESKey(r3, 0);     // Catch: Exception -> L5
        Key r4 = createDESKey(r3, 7);     // Catch: Exception -> L5
        Key r5 = createDESKey(r3, 14);     // Catch: Exception -> L5
        Cipher r9 = Cipher.getInstance("DES/ECB/NoPadding");     // Catch: Exception -> L5
        r9.init(1, r8);     // Catch: Exception -> L5
        byte[] r10 = r9.doFinal(r7);     // Catch: Exception -> L5
        r9.init(1, r4);     // Catch: Exception -> L5
        byte[] r11 = r9.doFinal(r7);     // Catch: Exception -> L5
        r9.init(1, r5);     // Catch: Exception -> L5
        byte[] r12 = r9.doFinal(r7);     // Catch: Exception -> L5
        byte[] r13 = new byte[24];     // Catch: Exception -> L5
        System.arraycopy(r10, 0, r13, 0, 8);     // Catch: Exception -> L5
        System.arraycopy(r11, 0, r13, 8, 8);     // Catch: Exception -> L5
        System.arraycopy(r12, 0, r13, 16, 8);     // Catch: Exception -> L5
        return r13;
    L5:
        e = move-exception;
        throw new NTLMEngineException(e.getMessage(), e);
    }

    private static byte[] lmv2Hash(String r3, String r4, byte[] r5) throws NTLMEngineException {
        Charset r6 = UNICODE_LITTLE_UNMARKED;
        if (r6 == null) goto L10;
        HMACMD5 r7 = new HMACMD5(r5);
        Locale r8 = Locale.ROOT;
        r7.update(r4.toUpperCase(r8).getBytes(r6));
        if (r3 == null) goto L8;
        r7.update(r3.toUpperCase(r8).getBytes(r6));
    L8:
        return r7.getOutput();
    L10:
        throw new NTLMEngineException("Unicode not supported");
    }

    private static byte[] lmv2Response(byte[] r3, byte[] r4, byte[] r5) {
        HMACMD5 r6 = new HMACMD5(r3);
        r6.update(r4);
        r6.update(r5);
        byte[] r7 = r6.getOutput();
        byte[] r8 = new byte[r7.length + r5.length];
        System.arraycopy(r7, 0, r8, 0, r7.length);
        System.arraycopy(r5, 0, r8, r7.length, r5.length);
        return r8;
    }

    private static byte[] makeRandomChallenge(Random r3) {
        byte[] r4 = new byte[8];
        monitor-enter(r3);
        r3.nextBytes(r4);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    private static byte[] makeSecondaryKey(Random r3) {
        byte[] r4 = new byte[16];
        monitor-enter(r3);
        r3.nextBytes(r4);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    static byte[] ntlm2SessionResponse(byte[] r3, byte[] r4, byte[] r5) throws NTLMEngineException {
        MessageDigest r6 = getMD5();     // Catch: Exception -> L4
        r6.update(r4);     // Catch: Exception -> L4
        r6.update(r5);     // Catch: Exception -> L4
        byte[] r7 = r6.digest();     // Catch: Exception -> L4
        byte[] r8 = new byte[8];     // Catch: Exception -> L4
        System.arraycopy(r7, 0, r8, 0, 8);     // Catch: Exception -> L4
        return lmResponse(r3, r8);
    L4:
        e = move-exception;
        if ((e instanceof NTLMEngineException) == false) goto L10;
        throw ((NTLMEngineException) e);
    L10:
        throw new NTLMEngineException(e.getMessage(), e);
    }

    private static byte[] ntlmHash(String r3) throws NTLMEngineException {
        Charset r4 = UNICODE_LITTLE_UNMARKED;
        if (r4 == null) goto L7;
        byte[] r5 = r3.getBytes(r4);
        MD4 r6 = new MD4();
        r6.update(r5);
        return r6.getOutput();
    L7:
        throw new NTLMEngineException("Unicode not supported");
    }

    private static byte[] ntlmv2Hash(String r3, String r4, byte[] r5) throws NTLMEngineException {
        Charset r6 = UNICODE_LITTLE_UNMARKED;
        if (r6 == null) goto L10;
        HMACMD5 r7 = new HMACMD5(r5);
        r7.update(r4.toUpperCase(Locale.ROOT).getBytes(r6));
        if (r3 == null) goto L8;
        r7.update(r3.getBytes(r6));
    L8:
        return r7.getOutput();
    L10:
        throw new NTLMEngineException("Unicode not supported");
    }

    private static void oddParity(byte[] r4) {
        int r3 = 0;
    L4:
        if (r3 >= r4.length) goto L10;
        byte r5 = r4[r3];
        if (((((((((r5 >>> 7) ^ (r5 >>> 6)) ^ (r5 >>> 5)) ^ (r5 >>> 4)) ^ (r5 >>> 3)) ^ (r5 >>> 2)) ^ (r5 >>> 1)) & 1) != 0) goto L8;
        r4[r3] = (byte) (r5 | 1);
    L9:
        r3 = r3 + 1;
        goto L4
    L8:
        r4[r3] = (byte) (r5 & (-2));
        goto L9
    }

    private static byte[] readSecurityBuffer(byte[] r3, int r4) {
        int r5 = readUShort(r3, r4);
        int r6 = readULong(r3, r4 + 4);
        if (r3.length < (r6 + r5)) goto L5;
        byte[] r7 = new byte[r5];
        System.arraycopy(r3, r6, r7, 0, r5);
        return r7;
    L5:
        return new byte[r5];
    }

    private static int readULong(byte[] r3, int r4) {
        if (r3.length >= (r4 + 4)) goto L6;
        return 0;
    L6:
        int r5 = ((r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r3[r4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        return ((r3[r4 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r5;
    }

    private static int readUShort(byte[] r3, int r4) {
        if (r3.length >= (r4 + 2)) goto L6;
        return 0;
    L6:
        int r5 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        return ((r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r5;
    }

    static int rotintlft(int r3, int r4) {
        int r5 = r3 << r4;
        return (r3 >>> (32 - r4)) | r5;
    }

    private static String stripDotSuffix(String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        int r4 = r3.indexOf(46);
        if (r4 != (-1)) goto L8;
        return r3;
    L8:
        return r3.substring(0, r4);
    }

    static void writeULong(byte[] r3, int r4, int r5) {
        r3[r5] = (byte) (r4 & 255);
        r3[r5 + 1] = (byte) ((r4 >> 8) & 255);
        r3[r5 + 2] = (byte) ((r4 >> 16) & 255);
        r3[r5 + 3] = (byte) ((r4 >> 24) & 255);
    }

    static void writeUShort(byte[] r3, int r4, int r5) {
        r3[r5] = (byte) (r4 & 255);
        r3[r5 + 1] = (byte) ((r4 >> 8) & 255);
    }

    @Override // cz.msebera.android.httpclient.impl.auth.NTLMEngine
    public String generateType1Msg(String r3, String r4) throws NTLMEngineException {
        return getType1Message(r4, r3);
    }

    @Override // cz.msebera.android.httpclient.impl.auth.NTLMEngine
    public String generateType3Msg(String r10, String r11, String r12, String r13, String r14) throws NTLMEngineException {
        Type2Message r3 = new Type2Message(r14);
        return getType3Message(r10, r11, r13, r12, r3.getChallenge(), r3.getFlags(), r3.getTarget(), r3.getTargetInfo());
    }

    private static void encodeLong(byte[] r3, int r4, int r5) {
        r3[r4] = (byte) (r5 & 255);
        r3[r4 + 1] = (byte) ((r5 >> 8) & 255);
        r3[r4 + 2] = (byte) ((r5 >> 16) & 255);
        r3[r4 + 3] = (byte) ((r5 >> 24) & 255);
    }

    static String getType3Message(String r12, String r13, String r14, String r15, byte[] r16, int r17, String r18, byte[] r19, Certificate r20, byte[] r21, byte[] r22) throws NTLMEngineException {
        return new Type3Message(r15, r14, r12, r13, r16, r17, r18, r19, r20, r21, r22).getResponse();
    }
}
