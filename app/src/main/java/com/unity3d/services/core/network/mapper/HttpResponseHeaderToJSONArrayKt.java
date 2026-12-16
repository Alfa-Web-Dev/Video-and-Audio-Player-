package com.unity3d.services.core.network.mapper;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0004\u0018\u00010\u0002¨\u0006\u0005"}, d2 = {"toResponseHeadersMap", "Lorg/json/JSONArray;", "", "", "", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class HttpResponseHeaderToJSONArrayKt {
    @NotNull
    public static final JSONArray toResponseHeadersMap(@Nullable Map<String, ? extends List<String>> r4) {
        if (r4 == null) goto L13;
        Set<Map.Entry<String, ? extends List<String>>> r5 = r4.entrySet();
        if (r5 == null) goto L13;
        JSONArray r3 = new JSONArray();
        Iterator<T> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        Map.Entry r7 = (Map.Entry) r6.next();
        r3 = r3.put(new JSONArray(CollectionsKt.q(new Object[]{(String) r7.getKey(), (List) r7.getValue()})));
        Intrinsics.g(r3, "put(...)");
        goto L7
    L9:
        if (r3 == null) goto L13;
        return r3;
    L13:
        return new JSONArray();
    }
}
