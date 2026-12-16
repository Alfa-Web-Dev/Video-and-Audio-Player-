package org.chromium.net.impl;

import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresExtension;
import org.chromium.net.UploadDataSink;

/* JADX INFO: loaded from: classes7.dex */
@RequiresExtension(extension = 31, version = 7)
@RequiresApi(31)
final class zzn extends UploadDataSink {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final android.net.http.UploadDataSink f98303a;

    zzn(android.net.http.UploadDataSink r3) {
        this.f98303a = r3;
    }

    @Override // org.chromium.net.UploadDataSink
    public final void onReadError(Exception r3) {
        b2.a(this.f98303a, r3);
    }

    @Override // org.chromium.net.UploadDataSink
    public final void onReadSucceeded(boolean r3) {
        androidx.media3.datasource.c.a(this.f98303a, r3);
    }

    @Override // org.chromium.net.UploadDataSink
    public final void onRewindError(Exception r3) {
        a2.a(this.f98303a, r3);
    }

    @Override // org.chromium.net.UploadDataSink
    public final void onRewindSucceeded() {
        androidx.media3.datasource.d.a(this.f98303a);
    }
}
