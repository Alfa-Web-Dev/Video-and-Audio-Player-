package com.airbnb.lottie.network;

import android.util.Pair;
import androidx.annotation.RestrictTo;
import com.airbnb.lottie.utils.Logger;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class NetworkCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LottieNetworkCacheProvider f23087a;

    public NetworkCache(LottieNetworkCacheProvider r3) {
        this.f23087a = r3;
    }

    private static String b(String r3, FileExtension r4, boolean r5) {
        if (r5 == false) goto L4;
        String r6 = r4.h();
    L5:
        String r7 = r3.replaceAll("\\W+", "");
        int r8 = 242 - r6.length();
        if (r7.length() <= r8) goto L9;
        r7 = d(r7, r8);
    L9:
        return "lottie_cache_" + r7 + r6;
    L4:
        r6 = r4.f23086a;
        goto L5
    }

    private File c(String r5) {
        File r3 = new File(e(), b(r5, FileExtension.f23082b, false));
        if (r3.exists() == false) goto L5;
        return r3;
    L5:
        File r4 = new File(e(), b(r5, FileExtension.f23083c, false));
        if (r4.exists() == false) goto L8;
        return r4;
    L8:
        File r6 = new File(e(), b(r5, FileExtension.f23084d, false));
        if (r6.exists() == false) goto L11;
        return r6;
    L11:
        return null;
    }

    private static String d(String r3, int r4) {
        int r5 = 0;
        MessageDigest r6 = MessageDigest.getInstance(SameMD5.TAG);     // Catch: NoSuchAlgorithmException -> L10
        byte[] r7 = r6.digest(r3.getBytes());
        StringBuilder r8 = new StringBuilder();
    L6:
        if (r5 >= r7.length) goto L9;
        r8.append(String.format("%02x", new Object[]{Byte.valueOf(r7[r5])}));
        r5 = r5 + 1;
        goto L6
    L9:
        return r8.toString();
    L11:
        return r3.substring(0, r4);
    }

    private File e() {
        File r3 = this.f23087a.a();
        if (r3.isFile() == false) goto L6;
        r3.delete();
    L6:
        if (r3.exists() == true) goto L8;
        r3.mkdirs();
    L8:
        return r3;
    }

    Pair a(String r6) {
        File r3 = c(r6);     // Catch: FileNotFoundException -> L16
        if (r3 != null) goto L6;
        return null;
    L6:
        FileInputStream r4 = new FileInputStream(r3);     // Catch: FileNotFoundException -> L16
        if (r3.getAbsolutePath().endsWith(".zip") == false) goto L11;
        FileExtension r5 = FileExtension.f23083c;
    L14:
        Logger.a("Cache hit for " + r6 + " at " + r3.getAbsolutePath());
        return new Pair(r5, r4);
    L11:
        if (r3.getAbsolutePath().endsWith(".gz") == false) goto L13;
        r5 = FileExtension.f23084d;
        goto L14
    L13:
        r5 = FileExtension.f23082b;
    L16:
        return null;
    }

    void f(String r4, FileExtension r5) {
        File r6 = new File(e(), b(r4, r5, true));
        File r3 = new File(r6.getAbsolutePath().replace(".temp", ""));
        boolean r7 = r6.renameTo(r3);
        Logger.a("Copying temp file to real file (" + r3 + ")");
        if (r7 == true) goto L6;
        Logger.c("Unable to rename cache file " + r6.getAbsolutePath() + " to " + r3.getAbsolutePath() + ".");
        return;
    }

    File g(String r4, InputStream r5, FileExtension r6) {
        String r7 = b(r4, r6, true);
        File r8 = new File(e(), r7);
        FileOutputStream r9 = new FileOutputStream(r8);     // Catch: Throwable -> L15
        byte[] r3 = new byte[1024];     // Catch: Throwable -> L9
    L6:
        int r10 = r5.read(r3);     // Catch: Throwable -> L9
        if (r10 == (-1)) goto L11;
        r9.write(r3, 0, r10);     // Catch: Throwable -> L9
        goto L6
    L11:
        r9.flush();     // Catch: Throwable -> L9
        r9.close();     // Catch: Throwable -> L15
        r5.close();
        return r8;
    L9:
        th = move-exception;
        r9.close();     // Catch: Throwable -> L15
        throw th;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        r5.close();
        throw th;
    }
}
