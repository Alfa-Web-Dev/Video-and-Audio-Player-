package com.inmobi.media;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Tb {
    public static final boolean a(String r3, String r4, String r5) {
        Intrinsics.h(r3, ViewHierarchyConstants.TAG_KEY);
        Intrinsics.h(r4, "data");
        Intrinsics.h(r5, "filePath");
        a(r5);     // Catch: Throwable -> L6
        File r6 = new File(r5);     // Catch: Throwable -> L6
        r6.createNewFile();     // Catch: Throwable -> L6
        FileOutputStream r7 = new FileOutputStream(r6);     // Catch: Throwable -> L6
        byte[] r8 = r4.getBytes(Charsets.f90872b);     // Catch: Throwable -> L6
        Intrinsics.g(r8, "getBytes(...)");     // Catch: Throwable -> L6
        r7.write(r8);     // Catch: Throwable -> L6
        r7.close();     // Catch: Throwable -> L6
        return true;
    L6:
        return false;
    }

    public static final String b(String r3) {
        Intrinsics.h(r3, "filePath");
        File r4 = new File(r3);
        if (r4.exists() == true) goto L5;
    L10:
        return null;
    L5:
        if (r4.isFile() == false) goto L10;
        return FilesKt.l(r4, null, 1, null);
    }

    public static final void a(String r3) {
        Intrinsics.h(r3, "filePath");
        File r4 = new File(r3);
        if (r4.exists() == true) goto L5;
        return;
    L5:
        if (r4.delete() == false) goto L9;
        r4.getName();
        return;
    }
}
