package com.github.kittinunf.fuel.core;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/github/kittinunf/fuel/core/HeaderName;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Ljava/lang/String;", "normalized", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "fuel"}, k = 1, mv = {1, 4, 0})
public final class HeaderName {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32259b;

    public HeaderName(String r3) {
        Intrinsics.h(r3, "name");
        this.f32259b = r3;
        if (r3 == null) goto L7;
        String r4 = r3.toUpperCase();
        Intrinsics.g(r4, "(this as java.lang.String).toUpperCase()");
        this.f32258a = r4;
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final String a() {
        return this.f32259b;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof HeaderName) == false) goto L7;
        return Intrinsics.c(((HeaderName) r3).f32258a, this.f32258a);
    L7:
        if ((r3 instanceof String) == true) goto L9;
        return false;
    L9:
        return Intrinsics.c(new HeaderName((String) r3).f32258a, this.f32258a);
    }

    public int hashCode() {
        return this.f32258a.hashCode();
    }

    public String toString() {
        return this.f32259b;
    }
}
