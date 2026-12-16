package org.chromium.net.internal;

import java.io.IOException;
import java.io.OutputStream;
import org.chromium.net.UploadDataProvider;

/* JADX INFO: loaded from: classes7.dex */
abstract class zzbi extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IOException f98624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f98625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f98626c;

    zzbi() {
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f98625b = true;
    }

    abstract UploadDataProvider d();

    abstract void h();

    abstract boolean k();

    protected final void l() {
        IOException r3 = this.f98624a;
        if (r3 != null) goto L5;
        return;
    L5:
        throw r3;
    }

    protected final void m() {
        if (this.f98626c == false) goto L5;
        l();
        throw new IOException("Writing after request completed.");
    L5:
        if (this.f98625b == true) goto L8;
        return;
    L8:
        throw new IOException("Stream has been closed.");
    }

    final void n(IOException r3) {
        this.f98624a = r3;
        this.f98626c = true;
    }

    protected final boolean p() {
        return this.f98625b;
    }
}
