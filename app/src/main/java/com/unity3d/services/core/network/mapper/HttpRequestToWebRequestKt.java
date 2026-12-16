package com.unity3d.services.core.network.mapper;

import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.request.WebRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toWebRequest", "Lcom/unity3d/services/core/request/WebRequest;", "Lcom/unity3d/services/core/network/model/HttpRequest;", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpRequestToWebRequestKt {
    @NotNull
    public static final WebRequest toWebRequest(@NotNull HttpRequest r7) {
        Intrinsics.h(r7, "<this>");
        WebRequest r3 = new WebRequest(r7.getBaseURL(), r7.getMethod().toString(), r7.getHeaders(), r7.getConnectTimeout(), r7.getReadTimeout());
        Object r4 = r7.getBody();
        if ((r4 instanceof String) == false) goto L7;
        r3.setBody((String) r7.getBody());
        return r3;
    L7:
        if ((r4 instanceof byte[]) == false) goto L9;
        r3.setBody((byte[]) r7.getBody());
    L9:
        return r3;
    }
}
