package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class bf2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1130c;

    public bf2(long r3, String r5, String r6) {
        af2 r4 = af2.f377a;
        Intrinsics.h(r5, "gwsQueryId");
        Intrinsics.h(r6, "url");
        Intrinsics.h(r4, "eventState");
        this.f1128a = r3;
        this.f1129b = r5;
        this.f1130c = r6;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof bf2) == true) goto L8;
        return false;
    L8:
        bf2 r9 = (bf2) r8;
        if (this.f1128a == r9.f1128a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f1129b, r9.f1129b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f1130c, r9.f1130c) == true) goto L17;
        return false;
    L17:
        af2 r10 = af2.f377a;
        return true;
    }

    public final int hashCode() {
        int r3 = Long.hashCode(this.f1128a) * 31;
        int r4 = bc.a(this.f1129b, r3, 31);
        int r5 = bc.a(this.f1130c, r4, 31);
        return af2.f377a.hashCode() + r5;
    }

    public final String toString() {
        return "OfflineBufferedPingRecord(timestamp=" + this.f1128a + ", gwsQueryId=" + this.f1129b + ", url=" + this.f1130c + ", eventState=" + af2.f377a + ")";
    }
}
