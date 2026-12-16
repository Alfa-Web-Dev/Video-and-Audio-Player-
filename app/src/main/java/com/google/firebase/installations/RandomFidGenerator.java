package com.google.firebase.installations;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class RandomFidGenerator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte f44096a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte f44097b = 0;

    static {
        f44096a = Byte.parseByte("01110000", 2);
        f44097b = Byte.parseByte("00001111", 2);
    }

    public RandomFidGenerator() {
    }

    private static String b(byte[] r3) {
        return new String(Base64.encode(r3, 11), Charset.defaultCharset()).substring(0, 22);
    }

    private static byte[] c(UUID r3, byte[] r4) {
        ByteBuffer r5 = ByteBuffer.wrap(r4);
        r5.putLong(r3.getMostSignificantBits());
        r5.putLong(r3.getLeastSignificantBits());
        return r5.array();
    }

    public String a() {
        byte[] r3 = c(UUID.randomUUID(), new byte[17]);
        byte r4 = r3[0];
        r3[16] = r4;
        r3[0] = (byte) ((r4 & f44097b) | f44096a);
        return b(r3);
    }
}
