package ads_mobile_sdk;

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes.dex */
public final class sa3 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f14312a;

    public sa3(byte[] r3) {
        Intrinsics.h(r3, "bytes");
        this.f14312a = r3;
    }

    public static String a(sa3 r3) {
        Charset r4 = Charsets.f90872b;
        r3.getClass();
        Intrinsics.h(r4, "charset");
        return new String(r3.f14312a, r4);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public final ByteArrayInputStream a() {
        return new ByteArrayInputStream(this.f14312a);
    }
}
