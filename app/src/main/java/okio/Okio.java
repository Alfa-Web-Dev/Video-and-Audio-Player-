package okio;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"okio/Okio__JvmOkioKt", "okio/Okio__OkioKt"}, k = 4, mv = {1, 9, 0}, xi = 48)
public final class Okio {
    public static final Sink a(File r3) {
        return Okio__JvmOkioKt.b(r3);
    }

    public static final Sink b() {
        return Okio__OkioKt.a();
    }

    public static final BufferedSink c(Sink r3) {
        return Okio__OkioKt.b(r3);
    }

    public static final BufferedSource d(Source r3) {
        return Okio__OkioKt.c(r3);
    }

    public static final boolean e(AssertionError r3) {
        return Okio__JvmOkioKt.c(r3);
    }

    public static final Sink f(File r3, boolean r4) {
        return Okio__JvmOkioKt.d(r3, r4);
    }

    public static final Sink g(OutputStream r3) {
        return Okio__JvmOkioKt.e(r3);
    }

    public static final Sink h(Socket r3) {
        return Okio__JvmOkioKt.f(r3);
    }

    public static /* synthetic */ Sink i(File r3, boolean r4, int r5, Object r6) {
        return Okio__JvmOkioKt.g(r3, r4, r5, r6);
    }

    public static final Source j(File r3) {
        return Okio__JvmOkioKt.h(r3);
    }

    public static final Source k(InputStream r3) {
        return Okio__JvmOkioKt.i(r3);
    }

    public static final Source l(Socket r3) {
        return Okio__JvmOkioKt.j(r3);
    }
}
