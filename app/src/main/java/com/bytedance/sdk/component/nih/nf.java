package com.bytedance.sdk.component.nih;

import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class nf {
    public static boolean qam(List<String> r6, String r7) {
        if (r6 != null) goto L5;
    L17:
        return false;
    L5:
        if (r6.isEmpty() == true) goto L17;
        Iterator<String> r8 = r6.iterator();
    L9:
        if (r8.hasNext() == false) goto L17;
        if (Pattern.matches(r8.next(), r7) == false) goto L9;
        return true;
    L15:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "evwvnBeuaMCFf8NUgAI=", "Uv0Omg2qbNWUf8VR", 22);
        goto L9
    }
}
