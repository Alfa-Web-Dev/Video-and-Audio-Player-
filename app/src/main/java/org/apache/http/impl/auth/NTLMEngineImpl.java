package org.apache.http.impl.auth;

import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.UnsupportedEncodingException;
import java.security.Key;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.binary.Base64;
import org.apache.http.util.EncodingUtils;

/* JADX INFO: loaded from: classes7.dex */
final class NTLMEngineImpl implements NTLMEngine {
    static final String DEFAULT_CHARSET = "ASCII";
    protected static final int FLAG_NEGOTIATE_128 = 536870912;
    protected static final int FLAG_NEGOTIATE_ALWAYS_SIGN = 32768;
    protected static final int FLAG_NEGOTIATE_KEY_EXCH = 1073741824;
    protected static final int FLAG_NEGOTIATE_NTLM = 512;
    protected static final int FLAG_NEGOTIATE_NTLM2 = 524288;
    protected static final int FLAG_NEGOTIATE_SEAL = 32;
    protected static final int FLAG_NEGOTIATE_SIGN = 16;
    protected static final int FLAG_TARGET_DESIRED = 4;
    protected static final int FLAG_UNICODE_ENCODING = 1;
    private static final SecureRandom RND_GEN = null;
    private static byte[] SIGNATURE;
    private String credentialCharset;

    static class HMACMD5 {
        protected byte[] ipad;
        protected MessageDigest md5;
        protected byte[] opad;

        HMACMD5(byte[] r8) throws NTLMEngineException {
            MessageDigest r3 = MessageDigest.getInstance(SameMD5.TAG);     // Catch: Exception -> L15
            this.md5 = r3;     // Catch: Exception -> L15
            this.ipad = new byte[64];
            this.opad = new byte[64];
            int r4 = r8.length;
            if (r4 <= 64) goto L7;
            r3.update(r8);
            r8 = this.md5.digest();
            r4 = r8.length;
        L7:
            int r5 = 0;
        L9:
            if (r5 >= r4) goto L11;
            this.ipad[r5] = (byte) (54 ^ r8[r5]);
            this.opad[r5] = (byte) (92 ^ r8[r5]);
            r5 = r5 + 1;
        L11:
            if (r5 >= 64) goto L13;
            this.ipad[r5] = 54;
            this.opad[r5] = 92;
            r5 = r5 + 1;
            goto L11
        L13:
            this.md5.reset();
            this.md5.update(this.ipad);
            return;
        L15:
            e = move-exception;
            throw new NTLMEngineException("Error getting md5 message digest implementation: " + e.getMessage(), e);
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

    static class MD4 {
        protected int A;
        protected int B;
        protected int C;
        protected int D;
        protected long count;
        protected byte[] dataBuffer;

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

    static class NTLMMessage {
        private int currentOutputPosition;
        private byte[] messageContents;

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

        protected void addBytes(byte[] r5) {
            int r3 = 0;
        L4:
            if (r3 >= r5.length) goto L6;
            byte[] r4 = this.messageContents;
            int r6 = this.currentOutputPosition;
            r4[r6] = r5[r3];
            this.currentOutputPosition = r6 + 1;
            r3 = r3 + 1;
            goto L4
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

        protected int getMessageLength() {
            return this.currentOutputPosition;
        }

        protected int getPreambleLength() {
            return NTLMEngineImpl.access$000().length + 4;
        }

        String getResponse() {
            byte[] r3 = this.messageContents;
            int r4 = r3.length;
            int r5 = this.currentOutputPosition;
            if (r4 <= r5) goto L9;
            r3 = new byte[r5];
            int r6 = 0;
        L6:
            if (r6 >= this.currentOutputPosition) goto L9;
            r3[r6] = this.messageContents[r6];
            r6 = r6 + 1;
        L9:
            return EncodingUtils.getAsciiString(Base64.encodeBase64(r3));
        }

        protected void prepareResponse(int r3, int r4) {
            this.messageContents = new byte[r3];
            this.currentOutputPosition = 0;
            addBytes(NTLMEngineImpl.access$000());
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
            return NTLMEngineImpl.access$300(this.messageContents, r3);
        }

        protected int readULong(int r3) throws NTLMEngineException {
            return NTLMEngineImpl.access$200(this.messageContents, r3);
        }

        protected int readUShort(int r3) throws NTLMEngineException {
            return NTLMEngineImpl.access$100(this.messageContents, r3);
        }

        NTLMMessage(String r4, int r5) throws NTLMEngineException {
            this.messageContents = null;
            int r3 = 0;
            this.currentOutputPosition = 0;
            byte[] r6 = Base64.decodeBase64(EncodingUtils.getBytes(r4, "ASCII"));
            this.messageContents = r6;
            if (r6.length < NTLMEngineImpl.access$000().length) goto L18;
        L5:
            if (r3 >= NTLMEngineImpl.access$000().length) goto L11;
            if (this.messageContents[r3] != NTLMEngineImpl.access$000()[r3]) goto L10;
            r3 = r3 + 1;
            goto L5
        L10:
            throw new NTLMEngineException("NTLM message expected - instead got unrecognized bytes");
        L11:
            int r7 = readULong(NTLMEngineImpl.access$000().length);
            if (r7 != r5) goto L16;
            this.currentOutputPosition = this.messageContents.length;
            return;
        L16:
            throw new NTLMEngineException("NTLM type " + Integer.toString(r5) + " message expected - instead got type " + Integer.toString(r7));
        L18:
            throw new NTLMEngineException("NTLM message decoding error - packet too short");
        }
    }

    static class Type1Message extends NTLMMessage {
        protected byte[] domainBytes;
        protected byte[] hostBytes;

        Type1Message(String r3, String r4) throws NTLMEngineException {
            String r5 = NTLMEngineImpl.access$400(r4);     // Catch: UnsupportedEncodingException -> L5
            String r6 = NTLMEngineImpl.access$500(r3);     // Catch: UnsupportedEncodingException -> L5
            this.hostBytes = r5.getBytes("UnicodeLittleUnmarked");     // Catch: UnsupportedEncodingException -> L5
            this.domainBytes = r6.toUpperCase().getBytes("UnicodeLittleUnmarked");     // Catch: UnsupportedEncodingException -> L5
            return;
        L5:
            e = move-exception;
            throw new NTLMEngineException("Unicode unsupported: " + e.getMessage(), e);
        }

        @Override // org.apache.http.impl.auth.NTLMEngineImpl.NTLMMessage
        String getResponse() {
            prepareResponse((this.hostBytes.length + 32) + this.domainBytes.length, 1);
            addULong(537395765);
            addUShort(this.domainBytes.length);
            addUShort(this.domainBytes.length);
            addULong(this.hostBytes.length + 32);
            addUShort(this.hostBytes.length);
            addUShort(this.hostBytes.length);
            addULong(32);
            addBytes(this.hostBytes);
            addBytes(this.domainBytes);
            return super.getResponse();
        }
    }

    static class Type2Message extends NTLMMessage {
        protected byte[] challenge;
        protected int flags;
        protected String target;
        protected byte[] targetInfo;

        Type2Message(String r4) throws NTLMEngineException {
            super(r4, 2);
            byte[] r5 = new byte[8];
            this.challenge = r5;
            readBytes(r5, 24);
            int r3 = readULong(20);
            this.flags = r3;
            if ((r3 & 1) == 0) goto L20;
            this.target = null;
            if (getMessageLength() < 20) goto L13;
            byte[] r6 = readSecurityBuffer(12);
            if (r6.length == 0) goto L13;
            this.target = new String(r6, "UnicodeLittleUnmarked");     // Catch: UnsupportedEncodingException -> L10
        L10:
            e = move-exception;
            throw new NTLMEngineException(e.getMessage(), e);
        L13:
            this.targetInfo = null;
            if (getMessageLength() < 48) goto L23;
            byte[] r7 = readSecurityBuffer(40);
            if (r7.length == 0) goto L24;
            this.targetInfo = r7;
            return;
        L24:
            return;
        L23:
            return;
        L20:
            throw new NTLMEngineException("NTLM type 2 message has flags that make no sense: " + Integer.toString(this.flags));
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
    }

    static class Type3Message extends NTLMMessage {
        protected byte[] domainBytes;
        protected byte[] hostBytes;
        protected byte[] lmResp;
        protected byte[] ntResp;
        protected int type2Flags;
        protected byte[] userBytes;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v3 */
        /* JADX WARN: Type inference failed for: r6v5 */
        /* JADX WARN: Type inference failed for: r6v6 */
        /* JADX WARN: Type inference failed for: r6v7 */
        /* JADX WARN: Type inference failed for: r7v3 */
        /* JADX WARN: Type inference failed for: r7v5 */
        /* JADX WARN: Type inference failed for: r7v6 */
        /* JADX WARN: Type inference failed for: r7v7 */
        Type3Message(String r3, String r4, String r5, String r6, String r7, byte[] r8, String r9, byte[] r10) throws NTLMEngineException {
            this.type2Flags = r8;
            String r11 = NTLMEngineImpl.access$400(r4);
            String r12 = NTLMEngineImpl.access$500(r3);
            if (r10 == null) goto L7;
            if (r9 == null) goto L7;
            byte[] r13 = r7;
            String r14 = r6;
            r6 = r5;
            byte[] r15 = NTLMEngineImpl.access$600();     // Catch: NTLMEngineException -> L12
            this.ntResp = NTLMEngineImpl.getNTLMv2Response(r9, r6, r14, r13, r15, r10);     // Catch: NTLMEngineException -> L12
            this.lmResp = NTLMEngineImpl.getLMv2Response(r9, r6, r14, r13, r15);     // Catch: NTLMEngineException -> L12
            r7 = r14;
            r8 = r13;
        L18:
        L21:
            this.domainBytes = r12.toUpperCase().getBytes("UnicodeLittleUnmarked");     // Catch: UnsupportedEncodingException -> L15
            this.hostBytes = r11.getBytes("UnicodeLittleUnmarked");     // Catch: UnsupportedEncodingException -> L15
            this.userBytes = r6.getBytes("UnicodeLittleUnmarked");     // Catch: UnsupportedEncodingException -> L15
            return;
        L15:
            e = move-exception;
            throw new NTLMEngineException("Unicode not supported: " + e.getMessage(), e);
        L7:
            byte[] r16 = r7;
            String r17 = r6;
            r6 = r5;
            if ((524288 & r8) == 0) goto L10;
            byte[] r18 = NTLMEngineImpl.access$700();     // Catch: NTLMEngineException -> L12
            this.ntResp = NTLMEngineImpl.getNTLM2SessionResponse(r17, r16, r18);     // Catch: NTLMEngineException -> L12
            this.lmResp = r18;     // Catch: NTLMEngineException -> L12
            r7 = r17;
            r8 = r16;
            goto L18
        L10:
            this.ntResp = NTLMEngineImpl.getNTLMResponse(r17, r16);     // Catch: NTLMEngineException -> L12
            this.lmResp = NTLMEngineImpl.getLMResponse(r17, r16);     // Catch: NTLMEngineException -> L12
            r7 = r17;
            r8 = r16;
        L12:
            this.ntResp = new byte[0];
            this.lmResp = NTLMEngineImpl.getLMResponse(r7, r8);
            goto L21
        }

        @Override // org.apache.http.impl.auth.NTLMEngineImpl.NTLMMessage
        String getResponse() {
            int r3 = this.ntResp.length;
            int r4 = this.lmResp.length;
            int r5 = this.domainBytes.length;
            int r6 = this.hostBytes.length;
            int r7 = this.userBytes.length;
            int r8 = r4 + 64;
            int r9 = r8 + r3;
            int r10 = r9 + r5;
            int r11 = r10 + r7;
            int r12 = r11 + r6;
            prepareResponse(r12, 3);
            addUShort(r4);
            addUShort(r4);
            addULong(64);
            addUShort(r3);
            addUShort(r3);
            addULong(r8);
            addUShort(r5);
            addUShort(r5);
            addULong(r9);
            addUShort(r7);
            addUShort(r7);
            addULong(r10);
            addUShort(r6);
            addUShort(r6);
            addULong(r11);
            addULong(0);
            addULong(r12);
            int r13 = this.type2Flags;
            int r14 = ((((524288 & r13) | 536871429) | (r13 & 16)) | (r13 & 32)) | (1073741824 & r13);
            addULong((r13 & 32768) | r14);
            addBytes(this.lmResp);
            addBytes(this.ntResp);
            addBytes(this.domainBytes);
            addBytes(this.userBytes);
            addBytes(this.hostBytes);
            return super.getResponse();
        }
    }

    static {
        SecureRandom r3 = SecureRandom.getInstance("SHA1PRNG");     // Catch: Exception -> L4
    L5:
        RND_GEN = r3;
        byte[] r4 = EncodingUtils.getBytes("NTLMSSP", "ASCII");
        byte[] r5 = new byte[r4.length + 1];
        SIGNATURE = r5;
        System.arraycopy(r4, 0, r5, 0, r4.length);
        SIGNATURE[r4.length] = 0;
        return;
    L4:
        r3 = null;
        goto L5
    }

    NTLMEngineImpl() {
        this.credentialCharset = "ASCII";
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

    static /* synthetic */ byte[] access$000() {
        return SIGNATURE;
    }

    static /* synthetic */ int access$100(byte[] r3, int r4) throws NTLMEngineException {
        return readUShort(r3, r4);
    }

    static /* synthetic */ int access$200(byte[] r3, int r4) throws NTLMEngineException {
        return readULong(r3, r4);
    }

    static /* synthetic */ byte[] access$300(byte[] r3, int r4) throws NTLMEngineException {
        return readSecurityBuffer(r3, r4);
    }

    static /* synthetic */ String access$400(String r3) {
        return convertHost(r3);
    }

    static /* synthetic */ String access$500(String r3) {
        return convertDomain(r3);
    }

    static /* synthetic */ byte[] access$600() throws NTLMEngineException {
        return makeRandomChallenge();
    }

    static /* synthetic */ byte[] access$700() throws NTLMEngineException {
        return makeNTLM2RandomChallenge();
    }

    private static String convertDomain(String r3) {
        return stripDotSuffix(r3);
    }

    private static String convertHost(String r3) {
        return stripDotSuffix(r3);
    }

    private static byte[] createBlob(byte[] r11, byte[] r12) {
        byte[] r3 = {1, 1, 0, 0};
        byte[] r4 = {0, 0, 0, 0};
        byte[] r5 = {0, 0, 0, 0};
        long r6 = (System.currentTimeMillis() + 11644473600000L) * 10000;
        byte[] r7 = new byte[8];
        int r9 = 0;
    L3:
        if (r9 >= 8) goto L5;
        r7[r9] = (byte) r6;
        r6 = r6 >>> 8;
        r9 = r9 + 1;
        goto L3
    L5:
        byte[] r8 = new byte[r12.length + 28];
        System.arraycopy(r3, 0, r8, 0, 4);
        System.arraycopy(r4, 0, r8, 4, 4);
        System.arraycopy(r7, 0, r8, 8, 8);
        System.arraycopy(r11, 0, r8, 16, 8);
        System.arraycopy(r5, 0, r8, 24, 4);
        System.arraycopy(r12, 0, r8, 28, r12.length);
        return r8;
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

    static byte[] getLMResponse(String r3, byte[] r4) throws NTLMEngineException {
        return lmResponse(lmHash(r3), r4);
    }

    static byte[] getLMv2Response(String r3, String r4, String r5, byte[] r6, byte[] r7) throws NTLMEngineException {
        return lmv2Response(ntlmv2Hash(r3, r4, r5), r6, r7);
    }

    static byte[] getNTLM2SessionResponse(String r3, byte[] r4, byte[] r5) throws NTLMEngineException {
        byte[] r6 = ntlmHash(r3);     // Catch: Exception -> L4
        MessageDigest r7 = MessageDigest.getInstance(SameMD5.TAG);     // Catch: Exception -> L4
        r7.update(r4);     // Catch: Exception -> L4
        r7.update(r5);     // Catch: Exception -> L4
        byte[] r8 = r7.digest();     // Catch: Exception -> L4
        byte[] r9 = new byte[8];     // Catch: Exception -> L4
        System.arraycopy(r8, 0, r9, 0, 8);     // Catch: Exception -> L4
        return lmResponse(r6, r9);
    L4:
        e = move-exception;
        if ((e instanceof NTLMEngineException) == false) goto L10;
        throw ((NTLMEngineException) e);
    L10:
        throw new NTLMEngineException(e.getMessage(), e);
    }

    static byte[] getNTLMResponse(String r3, byte[] r4) throws NTLMEngineException {
        return lmResponse(ntlmHash(r3), r4);
    }

    static byte[] getNTLMv2Response(String r3, String r4, String r5, byte[] r6, byte[] r7, byte[] r8) throws NTLMEngineException {
        return lmv2Response(ntlmv2Hash(r3, r4, r5), r6, createBlob(r7, r8));
    }

    private static byte[] lmHash(String r5) throws NTLMEngineException {
        byte[] r6 = r5.toUpperCase().getBytes("US-ASCII");     // Catch: Exception -> L5
        byte[] r3 = new byte[14];     // Catch: Exception -> L5
        System.arraycopy(r6, 0, r3, 0, Math.min(r6.length, 14));     // Catch: Exception -> L5
        Key r7 = createDESKey(r3, 0);     // Catch: Exception -> L5
        Key r4 = createDESKey(r3, 7);     // Catch: Exception -> L5
        byte[] r8 = "KGS!@#$%".getBytes("US-ASCII");     // Catch: Exception -> L5
        Cipher r9 = Cipher.getInstance("DES/ECB/NoPadding");     // Catch: Exception -> L5
        r9.init(1, r7);     // Catch: Exception -> L5
        byte[] r10 = r9.doFinal(r8);     // Catch: Exception -> L5
        r9.init(1, r4);     // Catch: Exception -> L5
        byte[] r11 = r9.doFinal(r8);     // Catch: Exception -> L5
        byte[] r12 = new byte[16];     // Catch: Exception -> L5
        System.arraycopy(r10, 0, r12, 0, 8);     // Catch: Exception -> L5
        System.arraycopy(r11, 0, r12, 8, 8);     // Catch: Exception -> L5
        return r12;
    L5:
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

    private static byte[] lmv2Response(byte[] r3, byte[] r4, byte[] r5) throws NTLMEngineException {
        HMACMD5 r6 = new HMACMD5(r3);
        r6.update(r4);
        r6.update(r5);
        byte[] r7 = r6.getOutput();
        byte[] r8 = new byte[r7.length + r5.length];
        System.arraycopy(r7, 0, r8, 0, r7.length);
        System.arraycopy(r5, 0, r8, r7.length, r5.length);
        return r8;
    }

    private static byte[] makeNTLM2RandomChallenge() throws NTLMEngineException {
        SecureRandom r3 = RND_GEN;
        if (r3 == null) goto L14;
        byte[] r4 = new byte[24];
        monitor-enter(r3);
        r3.nextBytes(r4);     // Catch: Throwable -> L10
        monitor-exit(r3);     // Catch: Throwable -> L10
        Arrays.fill(r4, 8, 24, (byte) 0);
        return r4;
    L10:
        th = move-exception;
        throw th;
    L14:
        throw new NTLMEngineException("Random generator not available");
    }

    private static byte[] makeRandomChallenge() throws NTLMEngineException {
        SecureRandom r3 = RND_GEN;
        if (r3 == null) goto L13;
        byte[] r4 = new byte[8];
        monitor-enter(r3);
        r3.nextBytes(r4);     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return r4;
    L9:
        th = move-exception;
        throw th;
    L13:
        throw new NTLMEngineException("Random generator not available");
    }

    private static byte[] ntlmHash(String r3) throws NTLMEngineException {
        byte[] r4 = r3.getBytes("UnicodeLittleUnmarked");     // Catch: UnsupportedEncodingException -> L4
        MD4 r5 = new MD4();     // Catch: UnsupportedEncodingException -> L4
        r5.update(r4);     // Catch: UnsupportedEncodingException -> L4
        return r5.getOutput();
    L4:
        e = move-exception;
        throw new NTLMEngineException("Unicode not supported: " + e.getMessage(), e);
    }

    private static byte[] ntlmv2Hash(String r3, String r4, String r5) throws NTLMEngineException {
        HMACMD5 r6 = new HMACMD5(ntlmHash(r5));     // Catch: UnsupportedEncodingException -> L5
        r6.update(r4.toUpperCase().getBytes("UnicodeLittleUnmarked"));     // Catch: UnsupportedEncodingException -> L5
        r6.update(r3.getBytes("UnicodeLittleUnmarked"));     // Catch: UnsupportedEncodingException -> L5
        return r6.getOutput();
    L5:
        e = move-exception;
        throw new NTLMEngineException("Unicode not supported! " + e.getMessage(), e);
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

    private static byte[] readSecurityBuffer(byte[] r3, int r4) throws NTLMEngineException {
        int r5 = readUShort(r3, r4);
        int r6 = readULong(r3, r4 + 4);
        if (r3.length < (r6 + r5)) goto L7;
        byte[] r7 = new byte[r5];
        System.arraycopy(r3, r6, r7, 0, r5);
        return r7;
    L7:
        throw new NTLMEngineException("NTLM authentication - buffer too small for data item");
    }

    private static int readULong(byte[] r3, int r4) throws NTLMEngineException {
        if (r3.length < (r4 + 4)) goto L7;
        int r5 = ((r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r3[r4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        return ((r3[r4 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r5;
    L7:
        throw new NTLMEngineException("NTLM authentication - buffer too small for DWORD");
    }

    private static int readUShort(byte[] r3, int r4) throws NTLMEngineException {
        if (r3.length < (r4 + 2)) goto L7;
        int r5 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        return ((r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r5;
    L7:
        throw new NTLMEngineException("NTLM authentication - buffer too small for WORD");
    }

    static int rotintlft(int r3, int r4) {
        int r5 = r3 << r4;
        return (r3 >>> (32 - r4)) | r5;
    }

    private static String stripDotSuffix(String r3) {
        int r4 = r3.indexOf(".");
        if (r4 != (-1)) goto L5;
        return r3;
    L5:
        return r3.substring(0, r4);
    }

    static void writeULong(byte[] r3, int r4, int r5) {
        r3[r5] = (byte) (r4 & 255);
        r3[r5 + 1] = (byte) ((r4 >> 8) & 255);
        r3[r5 + 2] = (byte) ((r4 >> 16) & 255);
        r3[r5 + 3] = (byte) ((r4 >> 24) & 255);
    }

    @Override // org.apache.http.impl.auth.NTLMEngine
    public String generateType1Msg(String r3, String r4) throws NTLMEngineException {
        return getType1Message(r4, r3);
    }

    @Override // org.apache.http.impl.auth.NTLMEngine
    public String generateType3Msg(String r11, String r12, String r13, String r14, String r15) throws NTLMEngineException {
        Type2Message r3 = new Type2Message(r15);
        return getType3Message(r11, r12, r14, r13, r3.getChallenge(), r3.getFlags(), r3.getTarget(), r3.getTargetInfo());
    }

    String getCredentialCharset() {
        return this.credentialCharset;
    }

    final String getResponseFor(String r11, String r12, String r13, String r14, String r15) throws NTLMEngineException {
        if (r11 == null) goto L9;
        if (r11.trim().equals("") == true) goto L9;
        Type2Message r3 = new Type2Message(r11);
        return getType3Message(r12, r13, r14, r15, r3.getChallenge(), r3.getFlags(), r3.getTarget(), r3.getTargetInfo());
    L9:
        return getType1Message(r14, r15);
    }

    String getType1Message(String r3, String r4) throws NTLMEngineException {
        return new Type1Message(r4, r3).getResponse();
    }

    String getType3Message(String r10, String r11, String r12, String r13, byte[] r14, int r15, String r16, byte[] r17) throws NTLMEngineException {
        return new Type3Message(r13, r12, r10, r11, r14, r15, r16, r17).getResponse();
    }

    void setCredentialCharset(String r3) {
        this.credentialCharset = r3;
    }
}
