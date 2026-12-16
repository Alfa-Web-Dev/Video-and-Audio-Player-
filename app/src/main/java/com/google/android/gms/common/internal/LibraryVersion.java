package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.IOUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
@Deprecated
public class LibraryVersion {
    private static final GmsLogger zza = null;
    private static final LibraryVersion zzb = null;
    private final ConcurrentHashMap zzc;

    static {
        zza = new GmsLogger("LibraryVersion", "");
        zzb = new LibraryVersion();
    }

    @VisibleForTesting
    protected LibraryVersion() {
        this.zzc = new ConcurrentHashMap();
    }

    @NonNull
    @KeepForSdk
    public static LibraryVersion getInstance() {
        return zzb;
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public String getVersion(@NonNull String r9) {
        Preconditions.checkNotEmpty(r9, "Please provide a valid libraryName");
        ConcurrentHashMap r3 = this.zzc;
        if (r3.containsKey(r9) == true) goto L5;
        Properties r4 = new Properties();
        InputStream r5 = null;
        String r6 = null;
        r6 = null;
        r5 = null;
        InputStream r7 = LibraryVersion.class.getResourceAsStream(String.format("/%s.properties", new Object[]{r9}));     // Catch: Throwable -> L17 IOException -> L19
        if (r7 == null) goto L14;
        r4.load(r7);     // Catch: Throwable -> L10 IOException -> L12
        r6 = r4.getProperty("version", null);     // Catch: Throwable -> L10 IOException -> L12
        GmsLogger r8 = zza;     // Catch: Throwable -> L10 IOException -> L12
        StringBuilder r10 = new StringBuilder((String.valueOf(r9).length() + 12) + String.valueOf(r6).length());     // Catch: Throwable -> L10 IOException -> L12
        r10.append(r9);     // Catch: Throwable -> L10 IOException -> L12
        r10.append(" version is ");     // Catch: Throwable -> L10 IOException -> L12
        r10.append(r6);     // Catch: Throwable -> L10 IOException -> L12
        r8.v("LibraryVersion", r10.toString());     // Catch: Throwable -> L10 IOException -> L12
    L35:
    L23:
        if (r7 == null) goto L25;
        IOUtils.closeQuietly(r7);
    L25:
        if (r6 != null) goto L27;
        zza.d("LibraryVersion", ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
        r6 = "UNKNOWN";
    L27:
        this.zzc.put(r9, r6);
        return r6;
    L14:
        GmsLogger r11 = zza;     // Catch: Throwable -> L10 IOException -> L12
        StringBuilder r12 = new StringBuilder(String.valueOf(r9).length() + 43);     // Catch: Throwable -> L10 IOException -> L12
        r12.append("Failed to get app version for libraryName: ");     // Catch: Throwable -> L10 IOException -> L12
        r12.append(r9);     // Catch: Throwable -> L10 IOException -> L12
        r11.w("LibraryVersion", r12.toString());     // Catch: Throwable -> L10 IOException -> L12
    L12:
        e = e;
        String r13 = r6;
        r5 = r7;
    L21:
        GmsLogger r14 = zza;     // Catch: Throwable -> L17
        StringBuilder r15 = new StringBuilder(String.valueOf(r9).length() + 43);     // Catch: Throwable -> L17
        r15.append("Failed to get app version for libraryName: ");     // Catch: Throwable -> L17
        r15.append(r9);     // Catch: Throwable -> L17
        r14.e("LibraryVersion", r15.toString(), e);     // Catch: Throwable -> L17
        r7 = r5;
        r6 = r13;
    L10:
        th = th;
        r5 = r7;
    L29:
        if (r5 == null) goto L31;
        IOUtils.closeQuietly(r5);
    L31:
        throw th;
    L19:
        e = e;
        r13 = null;
    L17:
        th = th;
        goto L29
    L5:
        return (String) r3.get(r9);
    }
}
