package org.chromium.net.impl;

import android.net.http.UploadDataProvider;
import android.net.http.UploadDataSink;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresExtension;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
@RequiresExtension(extension = 31, version = 7)
@RequiresApi(31)
final class zzm extends UploadDataProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.chromium.net.UploadDataProvider f98302a;

    public zzm(org.chromium.net.UploadDataProvider r3) {
        Objects.requireNonNull(r3, "Invalid UploadDataProvider.");
        this.f98302a = r3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f98302a.close();
    }

    public final long getLength() {
        return this.f98302a.getLength();
    }

    public final void read(UploadDataSink r3, ByteBuffer r4) {
        zzn r5 = new zzn(r3);
        this.f98302a.read(r5, r4);
    }

    public final void rewind(UploadDataSink r3) {
        zzn r4 = new zzn(r3);
        this.f98302a.rewind(r4);
    }
}
