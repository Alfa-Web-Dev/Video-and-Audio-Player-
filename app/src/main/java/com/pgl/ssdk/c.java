package com.pgl.ssdk;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    public static class a extends t {
        public a(long r3, long r4, int r5, long r6, ByteBuffer r8) {
            super(r3, r4, r5, r6, r8);
        }
    }

    public static a a(q r9) {
        t r10 = d.a(r9);
        return new a(r10.a(), r10.c(), r10.b(), r10.e(), r10.d());
    }
}
