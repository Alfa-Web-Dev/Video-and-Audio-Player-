package com.github.kittinunf.fuel.core;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/github/kittinunf/fuel/core/Blob;", "", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getName", "name", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "getLength", "()J", "length", "Lkotlin/Function0;", "Ljava/io/InputStream;", "c", "Lkotlin/jvm/functions/Function0;", "getInputStream", "()Lkotlin/jvm/functions/Function0;", "inputStream", "fuel"}, k = 1, mv = {1, 4, 0})
public final class Blob {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f32156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function0 f32157c;

    public boolean equals(Object r5) {
        if (this != r5) goto L4;
        return true;
    L4:
        if ((r5 instanceof Blob) == false) goto L12;
        Blob r6 = (Blob) r5;
        if (Intrinsics.c(this.f32155a, r6.f32155a) == true) goto L8;
        return false;
    L8:
        if (this.f32156b == r6.f32156b) goto L10;
        return false;
    L10:
        if (Intrinsics.c(this.f32157c, r6.f32157c) == true) goto L19;
        return false;
    L19:
        return true;
    L12:
        return false;
    }

    public int hashCode() {
        String r3 = this.f32155a;
        int r4 = 0;
        if (r3 == null) goto L5;
        int r5 = r3.hashCode();
    L6:
        long r6 = this.f32156b;
        int r7 = ((r5 * 31) + ((int) (r6 ^ (r6 >>> 32)))) * 31;
        Function0 r8 = this.f32157c;
        if (r8 == null) goto L10;
        r4 = r8.hashCode();
    L10:
        return r7 + r4;
    L5:
        r5 = 0;
        goto L6
    }

    public String toString() {
        return "Blob(name=" + this.f32155a + ", length=" + this.f32156b + ", inputStream=" + this.f32157c + ")";
    }
}
