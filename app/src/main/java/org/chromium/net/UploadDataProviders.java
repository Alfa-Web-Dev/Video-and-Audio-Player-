package org.chromium.net;

import android.os.ParcelFileDescriptor;
import java.io.File;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class UploadDataProviders {
    private UploadDataProviders() {
    }

    public static UploadDataProvider create(ParcelFileDescriptor r3) {
        return org.chromium.net.apihelpers.UploadDataProviders.a(r3);
    }

    public static UploadDataProvider create(File r3) {
        return org.chromium.net.apihelpers.UploadDataProviders.b(r3);
    }

    public static UploadDataProvider create(ByteBuffer r3) {
        return org.chromium.net.apihelpers.UploadDataProviders.c(r3);
    }

    public static UploadDataProvider create(byte[] r3) {
        return org.chromium.net.apihelpers.UploadDataProviders.d(r3);
    }

    public static UploadDataProvider create(byte[] r3, int r4, int r5) {
        return org.chromium.net.apihelpers.UploadDataProviders.e(r3, r4, r5);
    }
}
