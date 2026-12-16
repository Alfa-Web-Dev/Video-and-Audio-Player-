package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public abstract class ByteSink {

    /* JADX INFO: renamed from: com.google.common.io.ByteSink$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private final class AsCharSink extends CharSink {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Charset f37588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ByteSink f37589b;

        @Override // com.google.common.io.CharSink
        public Writer a() {
            return new OutputStreamWriter(this.f37589b.a(), this.f37588a);
        }

        public String toString() {
            return this.f37589b.toString() + ".asCharSink(" + this.f37588a + ")";
        }
    }

    protected ByteSink() {
    }

    public abstract OutputStream a();

    public void b(byte[] r3) {
        Preconditions.t(r3);
        Closer r4 = Closer.d();
        OutputStream r5 = (OutputStream) r4.e(a());     // Catch: Throwable -> L6
        r5.write(r3);     // Catch: Throwable -> L6
        r5.flush();     // Catch: Throwable -> L6
        r4.close();
        return;
    L6:
        th = move-exception;
    L9:
        th = move-exception;
        r4.close();
        throw th;
    L8:
        throw r4.g(th);     // Catch: Throwable -> L9
    }
}
