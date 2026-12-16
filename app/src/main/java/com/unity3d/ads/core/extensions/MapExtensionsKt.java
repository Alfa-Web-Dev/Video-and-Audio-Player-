package com.unity3d.ads.core.extensions;

import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\u0004"}, d2 = {"sizeInKb", "", "", "", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MapExtensionsKt {
    public static final int sizeInKb(@NotNull Map<String, String> r5) {
        Intrinsics.h(r5, "<this>");
        Iterator<T> r6 = r5.entrySet().iterator();
        int r3 = 0;
    L4:
        if (r6.hasNext() == false) goto L7;
        Map.Entry r4 = (Map.Entry) r6.next();
        String r7 = (String) r4.getKey();
        String r8 = (String) r4.getValue();
        Charset r9 = Charsets.f90872b;
        byte[] r10 = r7.getBytes(r9);
        Intrinsics.g(r10, "getBytes(...)");
        int r11 = r10.length;
        byte[] r12 = r8.getBytes(r9);
        Intrinsics.g(r12, "getBytes(...)");
        r3 = r3 + (r11 + r12.length);
        goto L4
    L7:
        return r3 / 1024;
    }
}
