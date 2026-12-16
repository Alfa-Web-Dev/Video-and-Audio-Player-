package ads_mobile_sdk;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a53 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ma3 f151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f155g;

    public /* synthetic */ a53() {
        this("", "", ma3.f10162d, "", "", false, "");
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a53) == true) goto L8;
        return false;
    L8:
        a53 r6 = (a53) r5;
        if (Intrinsics.c(this.f149a, r6.f149a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f150b, r6.f150b) == true) goto L15;
        return false;
    L15:
        if (this.f151c == r6.f151c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f152d, r6.f152d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f153e, r6.f153e) == true) goto L24;
        return false;
    L24:
        if (this.f154f == r6.f154f) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f155g, r6.f155g) == true) goto L29;
        return false;
    L29:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final int hashCode() {
        int r3 = this.f149a.hashCode() * 31;
        int r4 = bc.a(this.f150b, r3, 31);
        int r5 = (this.f151c.hashCode() + r4) * 31;
        int r6 = bc.a(this.f152d, r5, 31);
        int r7 = bc.a(this.f153e, r6, 31);
        boolean r8 = this.f154f;
        ?? r9 = r8;
        if (r8 == false) goto L5;
        r9 = 1;
    L5:
        int r10 = this.f155g.hashCode();
        return r10 + ((r7 + r9) * 31);
    }

    public final String toString() {
        return "PublisherRequestTraceMeta(publisherRequestId=" + this.f149a + ", adUnitId=" + this.f150b + ", publisherRequestType=" + this.f151c + ", signalGenerationRequestId=" + this.f152d + ", preloadId=" + this.f153e + ", skipUninitializedAdapters=" + this.f154f + ", requestAgent=" + this.f155g + ")";
    }

    public a53(String r3, String r4, ma3 r5, String r6, String r7, boolean r8, String r9) {
        Intrinsics.h(r3, "publisherRequestId");
        Intrinsics.h(r4, HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID);
        Intrinsics.h(r5, "publisherRequestType");
        Intrinsics.h(r6, "signalGenerationRequestId");
        Intrinsics.h(r7, "preloadId");
        Intrinsics.h(r9, "requestAgent");
        this.f149a = r3;
        this.f150b = r4;
        this.f151c = r5;
        this.f152d = r6;
        this.f153e = r7;
        this.f154f = r8;
        this.f155g = r9;
    }
}
