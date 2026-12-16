package com.example.asd_cleaner.cleaner.recommend;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/example/asd_cleaner/cleaner/recommend/Recommendation;", "", "Lcom/example/asd_cleaner/cleaner/recommend/RecKind;", "kind", "", "count", "", "bytes", "<init>", "(Lcom/example/asd_cleaner/cleaner/recommend/RecKind;IJ)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/example/asd_cleaner/cleaner/recommend/RecKind;", "c", "()Lcom/example/asd_cleaner/cleaner/recommend/RecKind;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "J", "()J", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Recommendation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RecKind f27277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f27278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f27279c;

    public Recommendation(RecKind r3, int r4, long r5) {
        Intrinsics.h(r3, "kind");
        this.f27277a = r3;
        this.f27278b = r4;
        this.f27279c = r5;
    }

    public final long a() {
        return this.f27279c;
    }

    public final int b() {
        return this.f27278b;
    }

    public final RecKind c() {
        return this.f27277a;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof Recommendation) == true) goto L8;
        return false;
    L8:
        Recommendation r9 = (Recommendation) r8;
        if (this.f27277a == r9.f27277a) goto L12;
        return false;
    L12:
        if (this.f27278b == r9.f27278b) goto L15;
        return false;
    L15:
        if (this.f27279c == r9.f27279c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.f27277a.hashCode() * 31) + Integer.hashCode(this.f27278b)) * 31) + Long.hashCode(this.f27279c);
    }

    public String toString() {
        return "Recommendation(kind=" + this.f27277a + ", count=" + this.f27278b + ", bytes=" + this.f27279c + ")";
    }
}
