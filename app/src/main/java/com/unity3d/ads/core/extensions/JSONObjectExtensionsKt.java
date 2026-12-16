package com.unity3d.ads.core.extensions;

import com.google.android.gms.ads.AdError;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001*\u00020\u0004¨\u0006\u0005"}, d2 = {"toBuiltInMap", "", "", "", "Lorg/json/JSONObject;", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class JSONObjectExtensionsKt {
    @NotNull
    public static final Map<String, Object> toBuiltInMap(@NotNull JSONObject r7) {
        Intrinsics.h(r7, "<this>");
        Iterator<String> r3 = r7.keys();
        Intrinsics.g(r3, "keys(...)");
        Sequence r4 = SequencesKt.g(r3);
        LinkedHashMap r5 = new LinkedHashMap();
        Iterator r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L14;
        Object r8 = r6.next();
        Object r9 = r7.opt((String) r8);
        if (r9 != null) goto L8;
    L12:
        r9 = null;
    L13:
        r5.put(r8, r9);
        goto L4
    L8:
        if (Intrinsics.c(String.valueOf(r9), AdError.UNDEFINED_DOMAIN) == true) goto L12;
        if (Intrinsics.c(String.valueOf(r9), "null") == true) goto L12;
    L14:
        return r5;
    }
}
