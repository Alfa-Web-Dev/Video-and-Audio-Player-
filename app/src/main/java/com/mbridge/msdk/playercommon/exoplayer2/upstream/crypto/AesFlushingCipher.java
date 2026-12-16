package com.mbridge.msdk.playercommon.exoplayer2.upstream.crypto;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public final class AesFlushingCipher {
    private final int blockSize;
    private final Cipher cipher;
    private final byte[] flushedBlock;
    private int pendingXorBytes;
    private final byte[] zerosBlock;

    public AesFlushingCipher(int r6, byte[] r7, long r8, long r10) {
        Cipher r3 = Cipher.getInstance("AES/CTR/NoPadding");     // Catch: Throwable -> L7 InvalidKeyException -> L9 NoSuchPaddingException -> L11 NoSuchAlgorithmException -> L13
        this.cipher = r3;     // Catch: Throwable -> L7 InvalidKeyException -> L9 NoSuchPaddingException -> L11 NoSuchAlgorithmException -> L13
        int r4 = r3.getBlockSize();     // Catch: Throwable -> L7 InvalidKeyException -> L9 NoSuchPaddingException -> L11 NoSuchAlgorithmException -> L13
        this.blockSize = r4;     // Catch: Throwable -> L7 InvalidKeyException -> L9 NoSuchPaddingException -> L11 NoSuchAlgorithmException -> L13
        this.zerosBlock = new byte[r4];     // Catch: Throwable -> L7 InvalidKeyException -> L9 NoSuchPaddingException -> L11 NoSuchAlgorithmException -> L13
        this.flushedBlock = new byte[r4];     // Catch: Throwable -> L7 InvalidKeyException -> L9 NoSuchPaddingException -> L11 NoSuchAlgorithmException -> L13
        long r5 = r4;
        long r9 = r10 / r5;     // Catch: Throwable -> L7 InvalidKeyException -> L9 NoSuchPaddingException -> L11 NoSuchAlgorithmException -> L13
        int r11 = (int) (r10 % r5);     // Catch: Throwable -> L7 InvalidKeyException -> L9 NoSuchPaddingException -> L11 NoSuchAlgorithmException -> L13
        r3.init(r6, new SecretKeySpec(r7, Util.splitAtFirst(r3.getAlgorithm(), "/")[0]), new IvParameterSpec(getInitializationVector(r8, r9)));     // Catch: Throwable -> L7 InvalidKeyException -> L9 NoSuchPaddingException -> L11 NoSuchAlgorithmException -> L13
        if (r11 == 0) goto L15;
        updateInPlace(new byte[r11], 0, r11);     // Catch: Throwable -> L7 InvalidKeyException -> L9 NoSuchPaddingException -> L11 NoSuchAlgorithmException -> L13
        return;
    L15:
        return;
    L7:
        e = move-exception;
        throw new RuntimeException(e);
    }

    private byte[] getInitializationVector(long r3, long r4) {
        return ByteBuffer.allocate(16).putLong(r3).putLong(r4).array();
    }

    private int nonFlushingUpdate(byte[] r7, int r8, int r9, byte[] r10, int r11) {
        return this.cipher.update(r7, r8, r9, r10, r11);
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public void update(byte[] r11, int r12, int r13, byte[] r14, int r15) {
        int r3 = r12;
        int r4 = r13;
        int r5 = r15;
    L3:
        int r6 = this.pendingXorBytes;
        if (r6 <= 0) goto L8;
        r14[r5] = (byte) (r11[r3] ^ this.flushedBlock[this.blockSize - r6]);
        r5 = r5 + 1;
        r3 = r3 + 1;
        this.pendingXorBytes = r6 - 1;
        r4 = r4 - 1;
        if (r4 != 0) goto L3;
        return;
    L8:
        int r7 = nonFlushingUpdate(r11, r3, r4, r14, r5);
        if (r4 == r7) goto L22;
        int r8 = r4 - r7;
        int r9 = 0;
        boolean r10 = true;
        if (r8 >= this.blockSize) goto L14;
        boolean r16 = true;
    L15:
        Assertions.checkState(r16);
        int r17 = r5 + r7;
        int r18 = this.blockSize - r8;
        this.pendingXorBytes = r18;
        if (nonFlushingUpdate(this.zerosBlock, 0, r18, this.flushedBlock, 0) == this.blockSize) goto L19;
        r10 = false;
    L19:
        Assertions.checkState(r10);
    L20:
        if (r9 >= r8) goto L28;
        r14[r17] = this.flushedBlock[r9];
        r9 = r9 + 1;
        r17 = r17 + 1;
        goto L20
    L28:
        return;
    L14:
        r16 = false;
        goto L15
    }

    public void updateInPlace(byte[] r7, int r8, int r9) {
        update(r7, r8, r9, r7, r8);
    }
}
