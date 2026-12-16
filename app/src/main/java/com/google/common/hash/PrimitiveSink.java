package com.google.common.hash;

import com.google.common.annotations.Beta;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
@Beta
@ElementTypesAreNonnullByDefault
public interface PrimitiveSink {
    PrimitiveSink a(byte r3);

    PrimitiveSink b(byte[] r3);

    PrimitiveSink c(CharSequence r3);

    PrimitiveSink d(byte[] r3, int r4, int r5);

    PrimitiveSink e(CharSequence r3, Charset r4);

    PrimitiveSink putInt(int r3);

    PrimitiveSink putLong(long r3);
}
