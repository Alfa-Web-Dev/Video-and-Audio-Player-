package com.google.android.gms.common.util;

import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@KeepForSdk
@Deprecated
public final class IOUtils {
    private IOUtils() {
    }

    @KeepForSdk
    public static void closeQuietly(@Nullable ParcelFileDescriptor r3) {
        if (r3 == null) goto L8;
        r3.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }

    @KeepForSdk
    @Deprecated
    public static long copyStream(@NonNull InputStream r3, @NonNull OutputStream r4) throws IOException {
        return copyStream(r3, r4, false, 1024);
    }

    @KeepForSdk
    public static boolean isGzipByteBuffer(@NonNull byte[] r3) {
        if (r3.length <= 1) goto L7;
        int r4 = r3[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if ((((r3[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r4) != 35615) goto L7;
        return true;
    L7:
        return false;
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static byte[] readInputStreamFully(@NonNull InputStream r3) throws IOException {
        return readInputStreamFully(r3, true);
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static byte[] toByteArray(@NonNull InputStream r4) throws IOException {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        Preconditions.checkNotNull(r4);
        Preconditions.checkNotNull(r3);
        byte[] r5 = new byte[4096];
    L3:
        int r6 = r4.read(r5);
        if (r6 == (-1)) goto L6;
        r3.write(r5, 0, r6);
        goto L3
    L6:
        return r3.toByteArray();
    }

    @KeepForSdk
    public static void closeQuietly(@Nullable Closeable r3) {
        if (r3 == null) goto L8;
        r3.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }

    @KeepForSdk
    @Deprecated
    public static long copyStream(@NonNull InputStream r7, @NonNull OutputStream r8, boolean r9, int r10) throws IOException {
        byte[] r3 = new byte[r10];
        long r4 = 0;
    L17:
        int r5 = r7.read(r3, 0, r10);     // Catch: Throwable -> L8
        if (r5 == (-1)) goto L10;
        r4 = r4 + ((long) r5);     // Catch: Throwable -> L8
        r8.write(r3, 0, r5);     // Catch: Throwable -> L8
        goto L17
    L10:
        if (r9 == false) goto L12;
        closeQuietly(r7);
        closeQuietly(r8);
    L12:
        return r4;
    L8:
        th = move-exception;
        if (r9 == false) goto L16;
        closeQuietly(r7);
        closeQuietly(r8);
    L16:
        throw th;
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static byte[] readInputStreamFully(@NonNull InputStream r3, boolean r4) throws IOException {
        ByteArrayOutputStream r5 = new ByteArrayOutputStream();
        copyStream(r3, r5, r4, 1024);
        return r5.toByteArray();
    }
}
