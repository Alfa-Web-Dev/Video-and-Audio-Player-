package com.malmstein.fenster;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/malmstein/fenster/SubtitleModel;", "", "", "name", "", "color", "<init>", "(Ljava/lang/String;I)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubtitleModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f50321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f50322b;

    public SubtitleModel(String r3, int r4) {
        Intrinsics.h(r3, "name");
        this.f50321a = r3;
        this.f50322b = r4;
    }

    public final int a() {
        return this.f50322b;
    }

    public final String b() {
        return this.f50321a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof SubtitleModel) == true) goto L8;
        return false;
    L8:
        SubtitleModel r6 = (SubtitleModel) r5;
        if (Intrinsics.c(this.f50321a, r6.f50321a) == true) goto L12;
        return false;
    L12:
        if (this.f50322b == r6.f50322b) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.f50321a.hashCode() * 31) + Integer.hashCode(this.f50322b);
    }

    public String toString() {
        return "SubtitleModel(name=" + this.f50321a + ", color=" + this.f50322b + ")";
    }
}
