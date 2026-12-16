package org.chromium.net.apihelpers;

import android.os.ParcelFileDescriptor;
import java.io.File;
import java.nio.ByteBuffer;
import org.chromium.net.UploadDataProvider;

/* JADX INFO: loaded from: classes7.dex */
public final class UploadDataProviders {
    public static UploadDataProvider a(ParcelFileDescriptor r3) {
        return new zzj(new zzg(r3), null);
    }

    public static UploadDataProvider b(File r3) {
        return new zzj(new zzf(r3), null);
    }

    public static UploadDataProvider c(ByteBuffer r3) {
        return new zzh(r3.slice(), null);
    }

    public static UploadDataProvider d(byte[] r3) {
        return e(r3, 0, r3.length);
    }

    public static UploadDataProvider e(byte[] r3, int r4, int r5) {
        return new zzh(ByteBuffer.wrap(r3, r4, r5).slice(), null);
    }
}
