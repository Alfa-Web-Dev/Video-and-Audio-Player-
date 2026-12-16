package com.google.android.play.core.splitinstall.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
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
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzi {
    public static X509Certificate[][] a(String r17) {
        RandomAccessFile r3 = new RandomAccessFile(r17, "r");
        Pair r4 = zzj.c(r3);     // Catch: Throwable -> L53
        if (r4 == null) goto L91;
        ByteBuffer r11 = (ByteBuffer) r4.first;     // Catch: Throwable -> L53
        long r9 = ((Long) r4.second).longValue();     // Catch: Throwable -> L53
        long r5 = (-20) + r9;     // Catch: Throwable -> L53
        if (r5 < 0) goto L10;
        r3.seek(r5);     // Catch: Throwable -> L53
        if (r3.readInt() != 1347094023) goto L10;
        throw new zzf("ZIP64 APK not supported");     // Catch: Throwable -> L53
    L10:
        long r7 = zzj.a(r11);     // Catch: Throwable -> L53
        if (r7 >= r9) goto L87;
        if ((zzj.b(r11) + r7) != r9) goto L85;
        if (r7 < 32) goto L83;
        ByteBuffer r6 = ByteBuffer.allocate(24);     // Catch: Throwable -> L53
        ByteOrder r8 = ByteOrder.LITTLE_ENDIAN;     // Catch: Throwable -> L53
        r6.order(r8);     // Catch: Throwable -> L53
        r3.seek(r7 - ((long) r6.capacity()));     // Catch: Throwable -> L53
        r3.readFully(r6.array(), r6.arrayOffset(), r6.capacity());     // Catch: Throwable -> L53
        if (r6.getLong(8) != 2334950737559900225L) goto L81;
        if (r6.getLong(16) != 3617552046287187010L) goto L81;
        int r10 = 0;
        long r12 = r6.getLong(0);     // Catch: Throwable -> L53
        if (r12 < r6.capacity()) goto L79;
        if (r12 > 2147483639) goto L79;
        int r13 = (int) (8 + r12);     // Catch: Throwable -> L53
        long r14 = r7 - ((long) r13);     // Catch: Throwable -> L53
        if (r14 < 0) goto L77;
        ByteBuffer r15 = ByteBuffer.allocate(r13);     // Catch: Throwable -> L53
        r15.order(r8);     // Catch: Throwable -> L53
        r3.seek(r14);     // Catch: Throwable -> L53
        r3.readFully(r15.array(), r15.arrayOffset(), r15.capacity());     // Catch: Throwable -> L53
        long r16 = r15.getLong(0);     // Catch: Throwable -> L53
        if (r16 != r12) goto L75;
        Pair r18 = Pair.create(r15, Long.valueOf(r14));     // Catch: Throwable -> L53
        ByteBuffer r19 = (ByteBuffer) r18.first;     // Catch: Throwable -> L53
        long r20 = ((Long) r18.second).longValue();     // Catch: Throwable -> L53
        if (r19.order() != r8) goto L73;
        int r21 = r19.capacity() - 24;     // Catch: Throwable -> L53
        if (r21 < 8) goto L71;
        int r22 = r19.capacity();     // Catch: Throwable -> L53
        if (r21 > r19.capacity()) goto L69;
        int r23 = r19.limit();     // Catch: Throwable -> L53
        int r110 = r19.position();     // Catch: Throwable -> L53
        r19.position(0);     // Catch: Throwable -> L65
        r19.limit(r21);     // Catch: Throwable -> L65
        r19.position(8);     // Catch: Throwable -> L65
        ByteBuffer r24 = r19.slice();     // Catch: Throwable -> L65
        r24.order(r19.order());     // Catch: Throwable -> L65
        r19.position(0);     // Catch: Throwable -> L53
        r19.limit(r23);     // Catch: Throwable -> L53
        r19.position(r110);     // Catch: Throwable -> L53
    L38:
        if (r24.hasRemaining() == false) goto L64;
        r10 = r10 + 1;     // Catch: Throwable -> L53
        if (r24.remaining() < 8) goto L62;
        long r25 = r24.getLong();     // Catch: Throwable -> L53
        if (r25 < 4) goto L60;
        if (r25 > 2147483647L) goto L60;
        int r26 = (int) r25;     // Catch: Throwable -> L53
        int r111 = r24.position() + r26;     // Catch: Throwable -> L53
        if (r26 > r24.remaining()) goto L58;
        if (r24.getInt() == 1896449818) goto L50;
        long r27 = r20;
        r24.position(r111);     // Catch: Throwable -> L53
        r20 = r27;
        goto L38
    L50:
        X509Certificate[][] r28 = l(r3.getChannel(), new zze(e(r24, r26 - 4), r20, r7, r9, r11, null));     // Catch: Throwable -> L53
        r3.close();     // Catch: Throwable -> L53
        r3.close();     // Catch: IOException -> L94
    L52:
        return r28;
    L58:
        throw new zzf("APK Signing Block entry #" + r10 + " size out of range: " + r26 + ", available: " + r24.remaining());     // Catch: Throwable -> L53
    L60:
        throw new zzf("APK Signing Block entry #" + r10 + " size out of range: " + r25);     // Catch: Throwable -> L53
    L62:
        throw new zzf("Insufficient data to read size of APK Signing Block entry #" + r10);     // Catch: Throwable -> L53
    L64:
        throw new zzf("No APK Signature Scheme v2 block in APK Signing Block");     // Catch: Throwable -> L53
    L65:
        th = move-exception;
        r19.position(0);     // Catch: Throwable -> L53
        r19.limit(r23);     // Catch: Throwable -> L53
        r19.position(r110);     // Catch: Throwable -> L53
        throw th;     // Catch: Throwable -> L53
    L69:
        throw new IllegalArgumentException("end > capacity: " + r21 + " > " + r22);     // Catch: Throwable -> L53
    L71:
        throw new IllegalArgumentException("end < start: " + r21 + " < 8");     // Catch: Throwable -> L53
    L73:
        throw new IllegalArgumentException("ByteBuffer byte order must be little endian");     // Catch: Throwable -> L53
    L75:
        throw new zzf("APK Signing Block sizes in header and footer do not match: " + r16 + " vs " + r12);     // Catch: Throwable -> L53
    L77:
        throw new zzf("APK Signing Block offset out of range: " + r14);     // Catch: Throwable -> L53
    L79:
        throw new zzf("APK Signing Block size out of range: " + r12);     // Catch: Throwable -> L53
    L81:
        throw new zzf("No APK Signing Block before ZIP Central Directory");     // Catch: Throwable -> L53
    L83:
        throw new zzf("APK too small for APK Signing Block. ZIP Central Directory offset: " + r7);     // Catch: Throwable -> L53
    L85:
        throw new zzf("ZIP Central Directory is not immediately followed by End of Central Directory");     // Catch: Throwable -> L53
    L87:
        throw new zzf("ZIP Central Directory offset out of range: " + r7 + ". ZIP End of Central Directory offset: " + r9);     // Catch: Throwable -> L53
    L91:
        throw new zzf("Not an APK file: ZIP End of Central Directory record not found in file with " + r3.length() + " bytes");     // Catch: Throwable -> L53
    L53:
        th = move-exception;
        r3.close();     // Catch: IOException -> L95
    L93:
        throw th;
    }

    private static int b(int r3) {
        if (r3 != 1) goto L5;
        return 32;
    L5:
        if (r3 != 2) goto L9;
        return 64;
    L9:
        throw new IllegalArgumentException("Unknown content digest algorthm: " + r3);
    }

    private static int c(int r3) {
        if (r3 != 513) goto L5;
        return 1;
    L5:
        if (r3 != 514) goto L7;
        return 2;
    L7:
        if (r3 == 769) goto L16;
        switch(r3) {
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
        throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(r3))));
    L16:
        return 1;
    }

    private static String d(int r3) {
        if (r3 != 1) goto L5;
        return "SHA-256";
    L5:
        if (r3 != 2) goto L9;
        return "SHA-512";
    L9:
        throw new IllegalArgumentException("Unknown content digest algorthm: " + r3);
    }

    private static ByteBuffer e(ByteBuffer r3, int r4) {
        int r5 = r3.limit();
        int r6 = r3.position();
        int r7 = r4 + r6;
        if (r7 < r6) goto L13;
        if (r7 > r5) goto L13;
        r3.limit(r7);
        ByteBuffer r8 = r3.slice();     // Catch: Throwable -> L9
        r8.order(r3.order());     // Catch: Throwable -> L9
        r3.position(r7);     // Catch: Throwable -> L9
        r3.limit(r5);
        return r8;
    L9:
        th = move-exception;
        r3.limit(r5);
        throw th;
    L13:
        throw new BufferUnderflowException();
    }

    private static ByteBuffer f(ByteBuffer r4) {
        if (r4.remaining() < 4) goto L15;
        int r3 = r4.getInt();
        if (r3 < 0) goto L13;
        if (r3 > r4.remaining()) goto L11;
        return e(r4, r3);
    L11:
        throw new IOException("Length-prefixed field longer than remaining buffer. Field length: " + r3 + ", remaining: " + r4.remaining());
    L13:
        throw new IllegalArgumentException("Negative length");
    L15:
        throw new IOException("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + r4.remaining());
    }

    private static void g(int r3, byte[] r4, int r5) {
        r4[1] = (byte) (r3 & 255);
        r4[2] = (byte) ((r3 >>> 8) & 255);
        r4[3] = (byte) ((r3 >>> 16) & 255);
        r4[4] = (byte) (r3 >> 24);
    }

    private static void h(Map r7, FileChannel r8, long r9, long r11, long r13, ByteBuffer r15) {
        if (r7.isEmpty() == true) goto L21;
        zzc r3 = new zzc(r8, 0, r9);
        zzc r10 = new zzc(r8, r11, r13 - r11);
        ByteBuffer r12 = r15.duplicate();
        r12.order(ByteOrder.LITTLE_ENDIAN);
        zzj.d(r12, r9);
        zza r14 = new zza(r12);
        int r16 = r7.size();
        int[] r17 = new int[r16];
        Iterator r18 = r7.keySet().iterator();
        int r19 = 0;
        int r110 = 0;
    L6:
        if (r18.hasNext() == false) goto L22;
        r17[r110] = ((Integer) r18.next()).intValue();
        r110 = r110 + 1;
        goto L6
    L22:
        byte[][] r20 = k(r17, new zzb[]{r3, r10, r14});     // Catch: DigestException -> L17
    L10:
        if (r19 >= r16) goto L16;
        int r111 = r17[r19];
        if (MessageDigest.isEqual((byte[]) r7.get(Integer.valueOf(r111)), r20[r19]) == false) goto L15;
        r19 = r19 + 1;
        goto L10
    L15:
        throw new SecurityException(d(r111).concat(" digest of contents did not verify"));
    L16:
        return;
    L17:
        e = move-exception;
        throw new SecurityException("Failed to compute digest(s) of contents", e);
    L21:
        throw new SecurityException("No digests provided");
    }

    private static byte[] i(ByteBuffer r4) {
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

    private static X509Certificate[] j(ByteBuffer r22, Map r23, CertificateFactory r24) {
        ByteBuffer r3 = f(r22);
        ByteBuffer r4 = f(r22);
        byte[] r5 = i(r22);
        ArrayList r6 = new ArrayList();
        byte[] r7 = null;
        byte[] r9 = null;
        int r8 = -1;
        int r10 = 0;
    L4:
        if (r4.hasRemaining() == false) goto L28;
        r10 = r10 + 1;
        ByteBuffer r11 = f(r4);     // Catch: BufferUnderflowException -> L19 IOException -> L21
        if (r11.remaining() < 8) goto L25;
        int r12 = r11.getInt();     // Catch: BufferUnderflowException -> L19 IOException -> L21
        r6.add(Integer.valueOf(r12));     // Catch: BufferUnderflowException -> L19 IOException -> L21
        if (r12 == 513) goto L14;
        if (r12 == 514) goto L14;
        if (r12 == 769) goto L14;
        switch(r12) {
            case 257: goto L14;
            case 258: goto L14;
            case 259: goto L14;
            case 260: goto L14;
            default: goto L4;
        };     // Catch: BufferUnderflowException -> L19 IOException -> L21
    L14:
        if (r8 == (-1)) goto L23;
        int r13 = c(r12);     // Catch: BufferUnderflowException -> L19 IOException -> L21
        int r14 = c(r8);     // Catch: BufferUnderflowException -> L19 IOException -> L21
        if (r13 == 1) goto L4;
        if (r14 != 1) goto L4;
    L23:
        r9 = i(r11);     // Catch: BufferUnderflowException -> L19 IOException -> L21
        r8 = r12;
        goto L4
    L25:
        throw new SecurityException("Signature record too short");     // Catch: BufferUnderflowException -> L19 IOException -> L21
    L21:
        e = e;
    L27:
        throw new SecurityException("Failed to parse signature record #" + r10, e);
    L19:
        e = e;
        goto L27
    L28:
        if (r8 != (-1)) goto L35;
        if (r10 != 0) goto L33;
        throw new SecurityException("No signatures found");
    L33:
        throw new SecurityException("No supported signatures found");
    L35:
        if (r8 == 513) goto L43;
        if (r8 == 514) goto L43;
        if (r8 == 769) goto L42;
        switch(r8) {
            case 257: goto L41;
            case 258: goto L41;
            case 259: goto L41;
            case 260: goto L41;
            default: goto L40;
        };
    L41:
        String r15 = "RSA";
    L44:
        if (r8 == 513) goto L56;
        if (r8 == 514) goto L55;
        if (r8 == 769) goto L54;
        switch(r8) {
            case 257: goto L53;
            case 258: goto L52;
            case 259: goto L51;
            case 260: goto L50;
            default: goto L49;
        };
    L50:
        Pair r16 = Pair.create("SHA512withRSA", null);
    L57:
        String r17 = (String) r16.first;
        AlgorithmParameterSpec r18 = (AlgorithmParameterSpec) r16.second;
        PublicKey r19 = KeyFactory.getInstance(r15).generatePublic(new X509EncodedKeySpec(r5));     // Catch: SignatureException -> L61 InvalidAlgorithmParameterException -> L63 InvalidKeyException -> L65 InvalidKeySpecException -> L67 NoSuchAlgorithmException -> L69
        Signature r20 = Signature.getInstance(r17);     // Catch: SignatureException -> L61 InvalidAlgorithmParameterException -> L63 InvalidKeyException -> L65 InvalidKeySpecException -> L67 NoSuchAlgorithmException -> L69
        r20.initVerify(r19);     // Catch: SignatureException -> L61 InvalidAlgorithmParameterException -> L63 InvalidKeyException -> L65 InvalidKeySpecException -> L67 NoSuchAlgorithmException -> L69
        if (r18 == null) goto L71;
        r20.setParameter(r18);     // Catch: SignatureException -> L61 InvalidAlgorithmParameterException -> L63 InvalidKeyException -> L65 InvalidKeySpecException -> L67 NoSuchAlgorithmException -> L69
    L71:
        r20.update(r3);     // Catch: SignatureException -> L61 InvalidAlgorithmParameterException -> L63 InvalidKeyException -> L65 InvalidKeySpecException -> L67 NoSuchAlgorithmException -> L69
        if (r20.verify(r9) == false) goto L121;
        r3.clear();
        ByteBuffer r21 = f(r3);
        ArrayList r25 = new ArrayList();
        int r26 = 0;
    L75:
        if (r21.hasRemaining() == false) goto L91;
        r26 = r26 + 1;
        ByteBuffer r27 = f(r21);     // Catch: BufferUnderflowException -> L82 IOException -> L84
        if (r27.remaining() < 8) goto L87;
        int r28 = r27.getInt();     // Catch: BufferUnderflowException -> L82 IOException -> L84
        r25.add(Integer.valueOf(r28));     // Catch: BufferUnderflowException -> L82 IOException -> L84
        if (r28 != r8) goto L75;
        r7 = i(r27);     // Catch: BufferUnderflowException -> L82 IOException -> L84
        goto L75
    L87:
        throw new IOException("Record too short");     // Catch: BufferUnderflowException -> L82 IOException -> L84
    L84:
        e = e;
    L89:
        throw new IOException("Failed to parse digest record #" + r26, e);
    L82:
        e = e;
        goto L89
    L91:
        if (r6.equals(r25) == false) goto L119;
        int r29 = c(r8);
        byte[] r30 = (byte[]) r23.put(Integer.valueOf(r29), r7);
        if (r30 != null) goto L95;
    L99:
        ByteBuffer r31 = f(r3);
        ArrayList r32 = new ArrayList();
        int r33 = 0;
    L101:
        if (r31.hasRemaining() == false) goto L109;
        r33 = r33 + 1;
        byte[] r34 = i(r31);
        r32.add(new zzg((X509Certificate) r24.generateCertificate(new ByteArrayInputStream(r34)), r34));
    L105:
        e = move-exception;
        throw new SecurityException("Failed to decode certificate #" + r33, e);
    L109:
        if (r32.isEmpty() == true) goto L117;
        if (Arrays.equals(r5, ((X509Certificate) r32.get(0)).getPublicKey().getEncoded()) == false) goto L115;
        return (X509Certificate[]) r32.toArray(new X509Certificate[r32.size()]);
    L115:
        throw new SecurityException("Public key mismatch between certificate and signature record");
    L117:
        throw new SecurityException("No certificates listed");
    L95:
        if (MessageDigest.isEqual(r30, r7) == true) goto L99;
        throw new SecurityException(d(r29).concat(" contents digest does not match the digest specified by a preceding signer"));
    L119:
        throw new SecurityException("Signature algorithms don't match between digests and signatures records");
    L121:
        throw new SecurityException(String.valueOf(r17).concat(" signature did not verify"));
    L63:
        e = e;
    L123:
        throw new SecurityException("Failed to verify " + r17 + " signature", e);
    L65:
        e = e;
    L69:
        e = e;
    L61:
        e = e;
    L67:
        e = e;
        goto L123
    L51:
        r16 = Pair.create(OidcSecurityUtil.SIGNATURE_ALGORITHM_SHA256, null);
        goto L57
    L52:
        r16 = Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
        goto L57
    L53:
        r16 = Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
        goto L57
    L49:
        throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(r8))));
    L54:
        r16 = Pair.create("SHA256withDSA", null);
        goto L57
    L55:
        r16 = Pair.create("SHA512withECDSA", null);
        goto L57
    L56:
        r16 = Pair.create("SHA256withECDSA", null);
        goto L57
    L40:
        throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(r8))));
    L42:
        r15 = "DSA";
    L43:
        r15 = "EC";
        goto L44
    }

    private static byte[][] k(int[] r27, zzb[] r28) {
        int r3 = 0;
        int r4 = 0;
        long r5 = 0;
    L3:
        long r7 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        int r9 = 3;
        if (r4 >= 3) goto L7;
        r5 = r5 + ((r28[r4].zza() + 1048575) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
        r4 = r4 + 1;
        goto L3
    L7:
        if (r5 >= 2097151) goto L54;
        byte[][] r6 = new byte[r27.length][];
        int r10 = 0;
    L9:
        int r11 = r27.length;
        char r12 = 5;
        int r13 = 1;
        if (r10 >= r11) goto L12;
        int r14 = (int) r5;
        byte[] r15 = new byte[(b(r27[r10]) * r14) + 5];
        r15[0] = 90;
        g(r14, r15, 1);
        r6[r10] = r15;
        r10 = r10 + 1;
        goto L9
    L12:
        byte[] r8 = new byte[5];
        r8[0] = -91;
        MessageDigest[] r16 = new MessageDigest[r11];
        int r17 = 0;
    L13:
        String r18 = " digest not supported";
        if (r17 >= r27.length) goto L21;
        String r19 = d(r27[r17]);
        r16[r17] = MessageDigest.getInstance(r19);     // Catch: NoSuchAlgorithmException -> L18
        r17 = r17 + 1;
    L18:
        e = move-exception;
        throw new RuntimeException(r19.concat(" digest not supported"), e);
    L21:
        int r110 = 0;
        int r111 = 0;
    L22:
        if (r110 >= r9) goto L43;
        zzb r20 = r28[r110];
        int r112 = r110;
        long r21 = r20.zza();
        byte[][] r22 = r6;
        long r23 = 0;
    L25:
        if (r21 <= 0) goto L42;
        int r24 = r111;
        String r25 = r18;
        int r113 = (int) Math.min(r21, r7);
        g(r113, r8, r13);
        int r114 = 0;
    L27:
        if (r114 >= r11) goto L57;
        r16[r114].update(r8);
        r114 = r114 + 1;
        goto L27
    L57:
        r20.a(r16, r23, r113);     // Catch: IOException -> L39
        int r26 = 0;
    L32:
        if (r26 >= r27.length) goto L38;
        int r29 = r27[r26];
        byte[] r115 = r22[r26];
        int r30 = b(r29);
        char r210 = r12;
        MessageDigest r116 = r16[r26];
        int r117 = r116.digest(r115, (r24 * r30) + 5, r30);
        if (r117 != r30) goto L37;
        r26 = r26 + 1;
        r12 = r210;
        goto L32
    L37:
        throw new RuntimeException("Unexpected output size of " + r116.getAlgorithm() + " digest: " + r117);
    L38:
        long r31 = r113;
        r23 = r23 + r31;
        r21 = r21 - r31;
        r111 = r24 + 1;
        r18 = r25;
        r7 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        r13 = 1;
    L39:
        e = move-exception;
        throw new DigestException("Failed to digest chunk #" + r24 + " of section #" + r3, e);
    L42:
        r3 = r3 + 1;
        r110 = r112 + 1;
        r6 = r22;
        r7 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        r9 = 3;
        r13 = 1;
        goto L22
    L43:
        byte[][] r211 = r6;
        String r212 = r18;
        byte[][] r32 = new byte[r27.length][];
        int r33 = 0;
    L45:
        if (r33 >= r27.length) goto L52;
        int r34 = r27[r33];
        byte[] r35 = r211[r33];
        String r36 = d(r34);
        r32[r33] = MessageDigest.getInstance(r36).digest(r35);
        r33 = r33 + 1;
    L49:
        e = move-exception;
        throw new RuntimeException(r36.concat(r212), e);
    L52:
        return r32;
    L54:
        throw new DigestException("Too many chunks: " + r5);
    }

    private static X509Certificate[][] l(FileChannel r10, zze r11) {
        HashMap r3 = new HashMap();
        ArrayList r9 = new ArrayList();
        CertificateFactory r4 = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);     // Catch: CertificateException -> L31
        ByteBuffer r5 = f(zze.e(r11));     // Catch: IOException -> L28
        int r6 = 0;
    L7:
        if (r5.hasRemaining() == false) goto L19;
        r6 = r6 + 1;
        r9.add(j(f(r5), r3, r4));     // Catch: Throwable -> L11 BufferUnderflowException -> L13 IOException -> L15
    L11:
        e = move-exception;
        throw new SecurityException("Failed to parse/verify signer #" + r6 + " block", e);
    L19:
        if (r6 <= 0) goto L27;
        if (r3.isEmpty() == true) goto L25;
        h(r3, r10, zze.a(r11), zze.b(r11), zze.c(r11), zze.d(r11));
        return (X509Certificate[][]) r9.toArray(new X509Certificate[r9.size()][]);
    L25:
        throw new SecurityException("No content digests found");
    L27:
        throw new SecurityException("No signers found");
    L28:
        e = move-exception;
        throw new SecurityException("Failed to read list of signers", e);
    L31:
        e = move-exception;
        throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e);
    }
}
