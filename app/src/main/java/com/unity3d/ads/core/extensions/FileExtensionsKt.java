package com.unity3d.ads.core.extensions;

import java.io.File;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getDirectorySize", "", "Ljava/io/File;", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FileExtensionsKt {
    public static final long getDirectorySize(@NotNull File r5) {
        Intrinsics.h(r5, "<this>");
        long r3 = 0;
        if (r5.exists() == true) goto L6;
        return 0;
    L6:
        if (r5.isDirectory() == false) goto L8;
        LinkedList r4 = new LinkedList();
        r4.add(r5);
    L11:
        if (r4.isEmpty() == true) goto L26;
        File r6 = (File) r4.remove(0);
        if (r6.exists() == false) goto L11;
        File[] r7 = r6.listFiles();
        if (r7 == null) goto L11;
        if (r7.length == 0) goto L11;
        Iterator r8 = ArrayIteratorKt.a(r7);
    L21:
        if (r8.hasNext() == false) goto L11;
        File r9 = (File) r8.next();
        if (r9.isDirectory() == true) goto L24;
        r3 = r3 + r9.length();
        goto L21
    L24:
        Intrinsics.e(r9);
        r4.add(r9);
        goto L21
    L26:
        return r3;
    L8:
        return r5.length();
    }
}
