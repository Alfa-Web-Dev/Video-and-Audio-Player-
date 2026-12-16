package ads_mobile_sdk;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import androidx.media3.muxer.MuxerUtil;
import com.facebook.internal.security.OidcSecurityUtil;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class wk {
    public static int a(int r3, int r4) {
        int r5 = j(r3);
        int r6 = j(r4);
        if (r5 == 1) goto L13;
        if (r5 != 2) goto L12;
        if (r6 == 1) goto L10;
        if (r6 != 2) goto L9;
        return 0;
    L9:
        throw new IllegalArgumentException(pk.a("Unknown digestAlgorithm2: ", r6));
    L10:
        return 1;
    L12:
        throw new IllegalArgumentException(pk.a("Unknown digestAlgorithm1: ", r5));
    L13:
        if (r6 == 1) goto L19;
        if (r6 != 2) goto L18;
        return -1;
    L18:
        throw new IllegalArgumentException(pk.a("Unknown digestAlgorithm2: ", r6));
    L19:
        return 0;
    }

    public static String b(int r3) {
        if (r3 != 1) goto L5;
        return "SHA-256";
    L5:
        if (r3 != 2) goto L9;
        return "SHA-512";
    L9:
        throw new IllegalArgumentException(pk.a("Unknown content digest algorthm: ", r3));
    }

    public static ByteBuffer c(ByteBuffer r4) {
        if (r4.remaining() < 4) goto L15;
        int r3 = r4.getInt();
        if (r3 < 0) goto L13;
        if (r3 > r4.remaining()) goto L11;
        return d(r4, r3);
    L11:
        throw new IOException("Length-prefixed field longer than remaining buffer. Field length: " + r3 + ", remaining: " + r4.remaining());
    L13:
        throw new IllegalArgumentException("Negative length");
    L15:
        throw new IOException("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + r4.remaining());
    }

    public static ByteBuffer d(ByteBuffer r3, int r4) {
        if (r4 < 0) goto L16;
        int r5 = r3.limit();
        int r6 = r3.position();
        int r7 = r4 + r6;
        if (r7 < r6) goto L14;
        if (r7 > r5) goto L14;
        r3.limit(r7);
        ByteBuffer r8 = r3.slice();     // Catch: Throwable -> L10
        r8.order(r3.order());     // Catch: Throwable -> L10
        r3.position(r7);     // Catch: Throwable -> L10
        r3.limit(r5);
        return r8;
    L10:
        th = move-exception;
        r3.limit(r5);
        throw th;
    L14:
        throw new BufferUnderflowException();
    L16:
        throw new IllegalArgumentException(pk.a("size: ", r4));
    }

    public static void e(byte[] r3, int r4) {
        r3[1] = (byte) (r4 & 255);
        r3[2] = (byte) ((r4 >>> 8) & 255);
        r3[3] = (byte) ((r4 >>> 16) & 255);
        r3[4] = (byte) ((r4 >>> 24) & 255);
    }

    public static X509Certificate[] f(ByteBuffer r18, HashMap r19, CertificateFactory r20) {
        ByteBuffer r3 = c(r18);
        ByteBuffer r4 = c(r18);
        byte[] r5 = k(r18);
        ArrayList r6 = new ArrayList();
        byte[] r7 = null;
        int r8 = 0;
        int r9 = -1;
        byte[] r10 = null;
    L4:
        if (r4.hasRemaining() == false) goto L27;
        r8 = r8 + 1;
        ByteBuffer r11 = c(r4);     // Catch: BufferUnderflowException -> L18 IOException -> L20
        if (r11.remaining() < 8) goto L24;
        int r12 = r11.getInt();     // Catch: BufferUnderflowException -> L18 IOException -> L20
        r6.add(Integer.valueOf(r12));     // Catch: BufferUnderflowException -> L18 IOException -> L20
        if (r12 == 513) goto L14;
        if (r12 == 514) goto L14;
        if (r12 == 769) goto L14;
        switch(r12) {
            case 257: goto L14;
            case 258: goto L14;
            case 259: goto L14;
            case 260: goto L14;
            default: goto L4;
        };     // Catch: BufferUnderflowException -> L18 IOException -> L20
    L14:
        if (r9 == (-1)) goto L22;
        if (a(r12, r9) <= 0) goto L4;
    L22:
        r10 = k(r11);     // Catch: BufferUnderflowException -> L18 IOException -> L20
        r9 = r12;
        goto L4
    L24:
        throw new SecurityException("Signature record too short");     // Catch: BufferUnderflowException -> L18 IOException -> L20
    L20:
        e = e;
    L26:
        throw new SecurityException(pk.a("Failed to parse signature record #", r8), e);
    L18:
        e = e;
        goto L26
    L27:
        if (r9 != (-1)) goto L34;
        if (r8 != 0) goto L32;
        throw new SecurityException("No signatures found");
    L32:
        throw new SecurityException("No supported signatures found");
    L34:
        if (r9 == 513) goto L42;
        if (r9 == 514) goto L42;
        if (r9 == 769) goto L41;
        switch(r9) {
            case 257: goto L40;
            case 258: goto L40;
            case 259: goto L40;
            case 260: goto L40;
            default: goto L39;
        };
    L40:
        String r13 = "RSA";
    L43:
        if (r9 == 513) goto L55;
        if (r9 == 514) goto L54;
        if (r9 == 769) goto L53;
        switch(r9) {
            case 257: goto L52;
            case 258: goto L51;
            case 259: goto L50;
            case 260: goto L49;
            default: goto L48;
        };
    L49:
        Pair r14 = Pair.create("SHA512withRSA", null);
    L56:
        String r15 = (String) r14.first;
        AlgorithmParameterSpec r16 = (AlgorithmParameterSpec) r14.second;
        PublicKey r17 = KeyFactory.getInstance(r13).generatePublic(new X509EncodedKeySpec(r5));     // Catch: SignatureException -> L60 InvalidAlgorithmParameterException -> L62 InvalidKeyException -> L64 InvalidKeySpecException -> L66 NoSuchAlgorithmException -> L68
        Signature r110 = Signature.getInstance(r15);     // Catch: SignatureException -> L60 InvalidAlgorithmParameterException -> L62 InvalidKeyException -> L64 InvalidKeySpecException -> L66 NoSuchAlgorithmException -> L68
        r110.initVerify(r17);     // Catch: SignatureException -> L60 InvalidAlgorithmParameterException -> L62 InvalidKeyException -> L64 InvalidKeySpecException -> L66 NoSuchAlgorithmException -> L68
        if (r16 == null) goto L70;
        r110.setParameter(r16);     // Catch: SignatureException -> L60 InvalidAlgorithmParameterException -> L62 InvalidKeyException -> L64 InvalidKeySpecException -> L66 NoSuchAlgorithmException -> L68
    L70:
        r110.update(r3);     // Catch: SignatureException -> L60 InvalidAlgorithmParameterException -> L62 InvalidKeyException -> L64 InvalidKeySpecException -> L66 NoSuchAlgorithmException -> L68
        if (r110.verify(r10) == false) goto L120;
        r3.clear();
        ByteBuffer r21 = c(r3);
        ArrayList r22 = new ArrayList();
        int r23 = 0;
    L74:
        if (r21.hasRemaining() == false) goto L90;
        r23 = r23 + 1;
        ByteBuffer r24 = c(r21);     // Catch: BufferUnderflowException -> L81 IOException -> L83
        if (r24.remaining() < 8) goto L86;
        int r111 = r24.getInt();     // Catch: BufferUnderflowException -> L81 IOException -> L83
        r22.add(Integer.valueOf(r111));     // Catch: BufferUnderflowException -> L81 IOException -> L83
        if (r111 != r9) goto L74;
        r7 = k(r24);     // Catch: BufferUnderflowException -> L81 IOException -> L83
        goto L74
    L86:
        throw new IOException("Record too short");     // Catch: BufferUnderflowException -> L81 IOException -> L83
    L83:
        e = e;
    L88:
        throw new IOException(pk.a("Failed to parse digest record #", r23), e);
    L81:
        e = e;
        goto L88
    L90:
        if (r6.equals(r22) == false) goto L118;
        int r25 = j(r9);
        byte[] r26 = (byte[]) r19.put(Integer.valueOf(r25), r7);
        if (r26 != null) goto L94;
    L98:
        ByteBuffer r27 = c(r3);
        ArrayList r28 = new ArrayList();
        int r29 = 0;
    L100:
        if (r27.hasRemaining() == false) goto L108;
        r29 = r29 + 1;
        byte[] r30 = k(r27);
        r28.add(new uk((X509Certificate) r20.generateCertificate(new ByteArrayInputStream(r30)), r30));
    L104:
        e = move-exception;
        throw new SecurityException(pk.a("Failed to decode certificate #", r29), e);
    L108:
        if (r28.isEmpty() == true) goto L116;
        if (Arrays.equals(r5, ((X509Certificate) r28.get(0)).getPublicKey().getEncoded()) == false) goto L114;
        return (X509Certificate[]) r28.toArray(new X509Certificate[r28.size()]);
    L114:
        throw new SecurityException("Public key mismatch between certificate and signature record");
    L116:
        throw new SecurityException("No certificates listed");
    L94:
        if (MessageDigest.isEqual(r26, r7) == true) goto L98;
        throw new SecurityException(b(r25).concat(" contents digest does not match the digest specified by a preceding signer"));
    L118:
        throw new SecurityException("Signature algorithms don't match between digests and signatures records");
    L120:
        throw new SecurityException(r15 + " signature did not verify");
    L62:
        e = e;
    L122:
        throw new SecurityException("Failed to verify " + r15 + " signature", e);
    L64:
        e = e;
    L68:
        e = e;
    L60:
        e = e;
    L66:
        e = e;
        goto L122
    L50:
        r14 = Pair.create(OidcSecurityUtil.SIGNATURE_ALGORITHM_SHA256, null);
        goto L56
    L51:
        r14 = Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
        goto L56
    L52:
        r14 = Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
        goto L56
    L48:
        throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(r9));
    L53:
        r14 = Pair.create("SHA256withDSA", null);
        goto L56
    L54:
        r14 = Pair.create("SHA512withECDSA", null);
        goto L56
    L55:
        r14 = Pair.create("SHA256withECDSA", null);
        goto L56
    L39:
        throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(r9));
    L41:
        r13 = "DSA";
    L42:
        r13 = "EC";
        goto L43
    }

    public static byte[][] g(int[] r29, rk[] r30) {
        rk[] r3 = r30;
        int r4 = r3.length;
        int r6 = 0;
        long r7 = 0;
    L3:
        long r9 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        if (r6 >= r4) goto L7;
        r7 = r7 + ((r3[r6].size() + 1048575) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
        r6 = r6 + 1;
        goto L3
    L7:
        if (r7 >= 2097151) goto L70;
        int r5 = (int) r7;
        byte[][] r8 = new byte[r29.length][];
        int r10 = 0;
    L9:
        char r15 = 5;
        if (r10 >= r29.length) goto L19;
        int r11 = r29[r10];
        if (r11 == 1) goto L17;
        if (r11 != 2) goto L16;
        int r12 = 64;
    L18:
        byte[] r13 = new byte[(r12 * r5) + 5];
        r13[0] = 90;
        e(r13, r5);
        r8[r10] = r13;
        r10 = r10 + 1;
        goto L9
    L16:
        throw new IllegalArgumentException(pk.a("Unknown content digest algorthm: ", r11));
    L17:
        r12 = 32;
        goto L18
    L19:
        byte[] r14 = new byte[5];
        r14[0] = -91;
        int r16 = r29.length;
        MessageDigest[] r17 = new MessageDigest[r16];
        int r18 = 0;
    L21:
        if (r18 >= r29.length) goto L28;
        String r19 = b(r29[r18]);
        r17[r18] = MessageDigest.getInstance(r19);     // Catch: NoSuchAlgorithmException -> L25
        r18 = r18 + 1;
    L25:
        e = move-exception;
        throw new RuntimeException(r19.concat(" digest not supported"), e);
    L28:
        int r20 = r3.length;
        int r21 = 0;
        int r110 = 0;
        int r111 = 0;
    L29:
        if (r21 >= r20) goto L59;
        char r112 = r15;
        rk r113 = r3[r21];
        rk r22 = r113;
        long r114 = r113.size();
        long r23 = 0;
        int r24 = r111;
    L32:
        if (r114 <= 0) goto L58;
        int r25 = (int) Math.min(r114, r9);
        e(r14, r25);
        r16 = r16;
        int r26 = 0;
    L34:
        if (r26 >= r16) goto L36;
        r17[r26].update(r14);
        r26 = r26 + 1;
        goto L34
    L36:
        byte[] r115 = r14;
        rk r27 = r22;
        long r28 = r23;
        r27.a(r17, r28, r25);     // Catch: IOException -> L55
        int r31 = 0;
    L40:
        if (r31 >= r29.length) goto L54;
        int r32 = r29[r31];
        int r210 = r31;
        byte[] r33 = r8[r210];
        int r211 = r16;
        if (r32 != 1) goto L44;
        int r34 = 32;
    L49:
        MessageDigest r35 = r17[r210];
        int r212 = r20;
        int r36 = r24;
        byte[][] r213 = r8;
        int r37 = r35.digest(r33, (r36 * r34) + 5, r34);
        if (r37 != r34) goto L53;
        r31 = r210 + 1;
        r24 = r36;
        r16 = r211;
        r20 = r212;
        r8 = r213;
        goto L40
    L53:
        throw new RuntimeException("Unexpected output size of " + r35.getAlgorithm() + " digest: " + r37);
    L44:
        if (r32 != 2) goto L47;
        r34 = 64;
        goto L49
    L47:
        throw new IllegalArgumentException(pk.a("Unknown content digest algorthm: ", r32));
    L54:
        long r38 = r25;
        r23 = r28 + r38;
        r114 = r114 - r38;
        r24 = r24 + 1;
        r22 = r27;
        r14 = r115;
        r20 = r20;
        r9 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    L55:
        e = move-exception;
        throw new DigestException("Failed to digest chunk #" + r24 + " of section #" + r110, e);
    L58:
        r110 = r110 + 1;
        r21 = r21 + 1;
        r3 = r30;
        r111 = r24;
        r15 = r112;
        r20 = r20;
        r9 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        goto L29
    L59:
        byte[][] r214 = r8;
        byte[][] r39 = new byte[r29.length][];
        int r40 = 0;
    L61:
        if (r40 >= r29.length) goto L68;
        int r41 = r29[r40];
        byte[] r42 = r214[r40];
        String r43 = b(r41);
        r39[r40] = MessageDigest.getInstance(r43).digest(r42);
        r40 = r40 + 1;
    L65:
        e = move-exception;
        throw new RuntimeException(r43.concat(" digest not supported"), e);
    L68:
        return r39;
    L70:
        throw new DigestException("Too many chunks: " + r7);
    }

    public static X509Certificate[][] h(RandomAccessFile r26) {
        int r3 = 0;
        if (r26.length() >= 22) goto L5;
        Pair r4 = null;
    L9:
        if (r4 == null) goto L157;
        ByteBuffer r5 = (ByteBuffer) r4.first;
        long r6 = ((Long) r4.second).longValue();
        long r7 = r6 - 20;
        if (r7 < 0) goto L15;
        r26.seek(r7);
        if (r26.readInt() != 1347094023) goto L15;
        throw new tk("ZIP64 APK not supported");
    L15:
        ByteOrder r8 = r5.order();
        ByteOrder r9 = ByteOrder.LITTLE_ENDIAN;
        if (r8 != r9) goto L153;
        long r17 = ((long) r5.getInt(r5.position() + 16)) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
        if (r17 >= r6) goto L151;
        if (r5.order() != r9) goto L149;
        if ((r17 + (((long) r5.getInt(r5.position() + 12)) & MuxerUtil.UNSIGNED_INT_MAX_VALUE)) != r6) goto L147;
        if (r17 < 32) goto L145;
        ByteBuffer r11 = ByteBuffer.allocate(24);
        r11.order(r9);
        r26.seek(r17 - ((long) r11.capacity()));
        r26.readFully(r11.array(), r11.arrayOffset(), r11.capacity());
        if (r11.getLong(8) != 2334950737559900225L) goto L143;
        if (r11.getLong(16) != 3617552046287187010L) goto L143;
        long r13 = r11.getLong(0);
        if (r13 < r11.capacity()) goto L141;
        if (r13 > 2147483639) goto L141;
        int r10 = (int) (8 + r13);
        long r12 = r17 - ((long) r10);
        if (r12 < 0) goto L139;
        ByteBuffer r14 = ByteBuffer.allocate(r10);
        r14.order(r9);
        r26.seek(r12);
        r26.readFully(r14.array(), r14.arrayOffset(), r14.capacity());
        long r15 = r14.getLong(0);
        if (r15 != r13) goto L137;
        Pair r16 = Pair.create(r14, Long.valueOf(r12));
        ByteBuffer r18 = (ByteBuffer) r16.first;
        long r19 = ((Long) r16.second).longValue();
        if (r18.order() != r9) goto L135;
        int r20 = r18.capacity() - 24;
        if (r20 < 8) goto L133;
        int r21 = r18.capacity();
        if (r20 > r18.capacity()) goto L131;
        int r22 = r18.limit();
        int r23 = r18.position();
        r18.position(0);     // Catch: Throwable -> L127
        r18.limit(r20);     // Catch: Throwable -> L127
        r18.position(8);     // Catch: Throwable -> L127
        ByteBuffer r24 = r18.slice();     // Catch: Throwable -> L127
        r24.order(r18.order());     // Catch: Throwable -> L127
        r18.position(0);
        r18.limit(r22);
        r18.position(r23);
        int r25 = 0;
    L47:
        if (r24.hasRemaining() == false) goto L126;
        r25 = r25 + 1;
        if (r24.remaining() < 8) goto L124;
        long r27 = r24.getLong();
        if (r27 < 4) goto L122;
        if (r27 > 2147483647L) goto L122;
        int r28 = (int) r27;
        int r110 = r24.position() + r28;
        if (r28 > r24.remaining()) goto L120;
        if (r24.getInt() == 1896449818) goto L58;
        r24.position(r110);
        goto L47
    L58:
        ByteBuffer r29 = d(r24, r28 - 4);
        FileChannel r111 = r26.getChannel();
        HashMap r30 = new HashMap();
        ArrayList r31 = new ArrayList();
        CertificateFactory r32 = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);     // Catch: CertificateException -> L115
        ByteBuffer r33 = c(r29);     // Catch: IOException -> L112
        int r112 = 0;
    L63:
        if (r33.hasRemaining() == false) goto L74;
        r112 = r112 + 1;
        r31.add(f(c(r33), r30, r32));     // Catch: SecurityException -> L67 Throwable -> L69 IOException -> L71
    L69:
        e = move-exception;
        throw new SecurityException("Failed to parse/verify signer #" + r112 + " block", e);
    L74:
        if (r112 < 1) goto L111;
        if (r30.isEmpty() == true) goto L109;
        if (r30.isEmpty() == true) goto L107;
        sk r34 = new sk(r111, 0, r19);
        sk r113 = new sk(r111, r17, r6 - r17);
        ByteBuffer r35 = r5.duplicate();
        ByteOrder r36 = ByteOrder.LITTLE_ENDIAN;
        r35.order(r36);
        if (r35.order() != r36) goto L105;
        int r37 = r35.position() + 16;
        if (r19 < 0) goto L103;
        if (r19 > MuxerUtil.UNSIGNED_INT_MAX_VALUE) goto L103;
        r35.putInt(r35.position() + r37, (int) r19);
        qk r38 = new qk(r35);
        int r39 = r30.size();
        int[] r40 = new int[r39];
        Iterator r41 = r30.keySet().iterator();
        int r42 = 0;
    L87:
        if (r41.hasNext() == false) goto L162;
        r40[r42] = ((Integer) r41.next()).intValue();
        r42 = r42 + 1;
        goto L87
    L162:
        byte[][] r43 = g(r40, new rk[]{r34, r113, r38});     // Catch: DigestException -> L99
    L91:
        if (r3 >= r39) goto L98;
        int r44 = r40[r3];
        if (MessageDigest.isEqual((byte[]) r30.get(Integer.valueOf(r44)), r43[r3]) == false) goto L96;
        r3 = r3 + 1;
        goto L91
    L96:
        throw new SecurityException(b(r44).concat(" digest of contents did not verify"));
    L98:
        return (X509Certificate[][]) r31.toArray(new X509Certificate[r31.size()][]);
    L99:
        e = move-exception;
        throw new SecurityException("Failed to compute digest(s) of contents", e);
    L103:
        throw new IllegalArgumentException("uint32 value of out range: " + r19);
    L105:
        throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
    L107:
        throw new SecurityException("No digests provided");
    L109:
        throw new SecurityException("No content digests found");
    L111:
        throw new SecurityException("No signers found");
    L112:
        e = move-exception;
        throw new SecurityException("Failed to read list of signers", e);
    L115:
        e = move-exception;
        throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e);
    L120:
        throw new tk("APK Signing Block entry #" + r25 + " size out of range: " + r28 + ", available: " + r24.remaining());
    L122:
        throw new tk("APK Signing Block entry #" + r25 + " size out of range: " + r27);
    L124:
        throw new tk(pk.a("Insufficient data to read size of APK Signing Block entry #", r25));
    L126:
        throw new tk("No APK Signature Scheme v2 block in APK Signing Block");
    L127:
        th = move-exception;
        r18.position(0);
        r18.limit(r22);
        r18.position(r23);
        throw th;
    L131:
        throw new IllegalArgumentException("end > capacity: " + r20 + " > " + r21);
    L133:
        throw new IllegalArgumentException("end < start: " + r20 + " < 8");
    L135:
        throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
    L137:
        throw new tk("APK Signing Block sizes in header and footer do not match: " + r15 + " vs " + r13);
    L139:
        throw new tk("APK Signing Block offset out of range: " + r12);
    L141:
        throw new tk("APK Signing Block size out of range: " + r13);
    L143:
        throw new tk("No APK Signing Block before ZIP Central Directory");
    L145:
        throw new tk("APK too small for APK Signing Block. ZIP Central Directory offset: " + r17);
    L147:
        throw new tk("ZIP Central Directory is not immediately followed by End of Central Directory");
    L149:
        throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
    L151:
        throw new tk("ZIP Central Directory offset out of range: " + r17 + ". ZIP End of Central Directory offset: " + r6);
    L153:
        throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
    L157:
        throw new tk("Not an APK file: ZIP End of Central Directory record not found in file with " + r26.length() + " bytes");
    L5:
        r4 = wd4.a(r26, 0);
        if (r4 != null) goto L9;
        r4 = wd4.a(r26, 65535);
        goto L9
    }

    public static X509Certificate[][] i(String r3) {
        RandomAccessFile r4 = new RandomAccessFile(r3, "r");
        X509Certificate[][] r5 = h(r4);     // Catch: Throwable -> L6
        r4.close();     // Catch: Throwable -> L6
        r4.close();     // Catch: IOException -> L9
    L5:
        return r5;
    L6:
        th = move-exception;
        r4.close();     // Catch: IOException -> L10
    L8:
        throw th;
    }

    public static int j(int r4) {
        if (r4 != 513) goto L5;
        return 1;
    L5:
        if (r4 != 514) goto L7;
        return 2;
    L7:
        if (r4 == 769) goto L16;
        switch(r4) {
            case 257: goto L17;
            case 258: goto L15;
            case 259: goto L17;
            case 260: goto L15;
            default: goto L10;
        };
    L15:
        return 2;
    L17:
        return 1;
    L10:
        throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(r4));
    L16:
        return 1;
    }

    public static byte[] k(ByteBuffer r4) {
        int r3 = r4.getInt();
        if (r3 < 0) goto L11;
        if (r3 > r4.remaining()) goto L9;
        byte[] r5 = new byte[r3];
        r4.get(r5);
        return r5;
    L9:
        throw new IOException("Underflow while reading length-prefixed value. Length: " + r3 + ", available: " + r4.remaining());
    L11:
        throw new IOException("Negative length");
    }
}
