package com.google.android.play.core.review;

import android.app.PendingIntent;

/* JADX INFO: loaded from: classes4.dex */
final class zza extends ReviewInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PendingIntent f34630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f34631b;

    zza(PendingIntent r3, boolean r4) {
        if (r3 == null) goto L7;
        this.f34630a = r3;
        this.f34631b = r4;
        return;
    L7:
        throw new NullPointerException("Null pendingIntent");
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    final PendingIntent a() {
        return this.f34630a;
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    final boolean b() {
        return this.f34631b;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReviewInfo) == false) goto L12;
        ReviewInfo r6 = (ReviewInfo) r5;
        if (this.f34630a.equals(r6.a()) == false) goto L12;
        if (this.f34631b != r6.b()) goto L12;
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        int r3 = (this.f34630a.hashCode() ^ 1000003) * 1000003;
        if (true == this.f34631b) goto L5;
        int r4 = 1237;
    L7:
        return r3 ^ r4;
    L5:
        r4 = 1231;
        goto L7
    }

    public final String toString() {
        return "ReviewInfo{pendingIntent=" + this.f34630a.toString() + ", isNoOp=" + this.f34631b + "}";
    }
}
