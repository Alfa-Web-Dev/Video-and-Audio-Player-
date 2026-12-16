package com.github.kittinunf.fuel.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0015\u0010\u0006\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003\"\u0015\u0010\b\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0003*4\u0010\f\u001a\u0004\b\u0000\u0010\t\"\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\n2\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\n*L\u0010\u000f\u001a\u0004\b\u0000\u0010\t\" \u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0000\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\r0\n2 \u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0000\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\r0\n¨\u0006\u0010"}, d2 = {"Lcom/github/kittinunf/fuel/core/Response;", "", "c", "(Lcom/github/kittinunf/fuel/core/Response;)Z", "isStatusRedirection", "a", "isClientError", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "isServerError", "T", "Lkotlin/Triple;", "Lcom/github/kittinunf/fuel/core/Request;", "ResponseOf", "Lcom/github/kittinunf/result/Result;", "Lcom/github/kittinunf/fuel/core/FuelError;", "ResponseResultOf", "fuel"}, k = 2, mv = {1, 4, 0})
public final class ResponseKt {
    public static final boolean a(Response r3) {
        Intrinsics.h(r3, "$this$isClientError");
        if ((r3.g() / 100) != 4) goto L6;
        return true;
    L6:
        return false;
    }

    public static final boolean b(Response r3) {
        Intrinsics.h(r3, "$this$isServerError");
        if ((r3.g() / 100) != 5) goto L6;
        return true;
    L6:
        return false;
    }

    public static final boolean c(Response r3) {
        Intrinsics.h(r3, "$this$isStatusRedirection");
        if ((r3.g() / 100) != 3) goto L6;
        return true;
    L6:
        return false;
    }
}
