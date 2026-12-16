package org.chromium.net.apihelpers;

import android.os.ParcelFileDescriptor;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes7.dex */
final class zzg implements zzi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ParcelFileDescriptor f97707a;

    zzg(ParcelFileDescriptor r3) {
        this.f97707a = r3;
    }

    @Override // org.chromium.net.apihelpers.zzi
    public final FileChannel zza() {
        ParcelFileDescriptor r3 = this.f97707a;
        if (r3.getStatSize() != (-1)) goto L5;
        r3.close();
        throw new IllegalArgumentException("Not a file: ".concat(String.valueOf(r3)));
    L5:
        return new ParcelFileDescriptor.AutoCloseInputStream(r3).getChannel();
    }
}
