package com.google.android.play.core.appupdate;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
final class zzt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f34293a;

    zzt(Context r3) {
        this.f34293a = r3;
    }

    private static long b(File r5) {
        if (r5.isDirectory() == false) goto L5;
        File[] r6 = r5.listFiles();
        long r3 = 0;
        if (r6 == null) goto L12;
        int r4 = 0;
    L10:
        if (r4 >= r6.length) goto L12;
        r3 = r3 + b(r6[r4]);
        r4 = r4 + 1;
    L12:
        return r3;
    L5:
        return r5.length();
    }

    final long a() {
        return b(new File(this.f34293a.getFilesDir(), "assetpacks"));
    }
}
