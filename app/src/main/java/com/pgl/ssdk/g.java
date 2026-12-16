package com.pgl.ssdk;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class g {

    public static class a extends Exception {
        public a(String r3) {
            super(r3);
        }
    }

    public static i a(q r3, c.a r4, int r5) {
        return h.a(r3, r4, r5);
    L4:
        e = move-exception;
        throw new a(e.getMessage());
    }

    public static byte[] b(ByteBuffer r3) {
        return h.c(r3);
    }

    public static ByteBuffer a(ByteBuffer r3) {
        return h.b(r3);
    }
}
