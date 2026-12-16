package com.google.crypto.tink.internal;

import com.google.crypto.tink.util.Bytes;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class OutputPrefixUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Bytes f39147a = null;

    static {
        f39147a = Bytes.a(new byte[0]);
    }

    public static final Bytes a(int r3) {
        return Bytes.a(ByteBuffer.allocate(5).put((byte) 0).putInt(r3).array());
    }

    public static final Bytes b(int r3) {
        return Bytes.a(ByteBuffer.allocate(5).put((byte) 1).putInt(r3).array());
    }
}
