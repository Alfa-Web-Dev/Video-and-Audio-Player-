package com.google.android.material.color;

import android.content.Context;
import android.content.res.loader.ResourcesLoader;
import android.os.ParcelFileDescriptor;
import android.system.Os;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi(30)
final class ColorResourcesLoaderCreator {
    private static final String TAG = "ColorResLoaderCreator";

    private ColorResourcesLoaderCreator() {
    }

    @Nullable
    static ResourcesLoader create(@NonNull Context r5, @NonNull Map<Integer, Integer> r6) {
        byte[] r7 = ColorResourcesTableCreator.create(r5, r6);     // Catch: Exception -> L12
        Log.i(TAG, "Table created, length: " + r7.length);     // Catch: Exception -> L12
        if (r7.length != 0) goto L52;
        return null;
    L52:
        FileDescriptor r8 = d.a("temp.arsc", 0);     // Catch: Throwable -> L40
        if (r8 != null) goto L17;
        Log.w(TAG, "Cannot create memory file descriptor.");     // Catch: Throwable -> L15
        if (r8 == null) goto L14;
        Os.close(r8);     // Catch: Exception -> L12
        return null;
    L14:
        return null;
    L17:
        FileOutputStream r3 = new FileOutputStream(r8);     // Catch: Throwable -> L15
        r3.write(r7);     // Catch: Throwable -> L23
        ParcelFileDescriptor r9 = ParcelFileDescriptor.dup(r8);     // Catch: Throwable -> L23
        h.a();     // Catch: Throwable -> L28
        ResourcesLoader r4 = g.a();     // Catch: Throwable -> L28
        f.a(r4, e.a(r9, null));     // Catch: Throwable -> L28
        if (r9 == null) goto L25;
        r9.close();     // Catch: Throwable -> L23
    L25:
        r3.close();     // Catch: Throwable -> L15
        Os.close(r8);     // Catch: Exception -> L12
        return r4;
    L28:
        th = move-exception;
        if (r9 != null) goto L54;
    L34:
        throw th;     // Catch: Throwable -> L23
    L54:
        r9.close();     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        r3.close();     // Catch: Throwable -> L37
    L39:
        throw th;     // Catch: Throwable -> L15
    L37:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L15
    L15:
        th = th;
    L42:
        if (r8 == null) goto L44;
        Os.close(r8);     // Catch: Exception -> L12
    L44:
        throw th;     // Catch: Exception -> L12
    L40:
        th = th;
        r8 = null;
    L12:
        e = move-exception;
        Log.e(TAG, "Failed to create the ColorResourcesTableCreator.", e);
        return null;
    }
}
