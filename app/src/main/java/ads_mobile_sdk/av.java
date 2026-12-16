package ads_mobile_sdk;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class av {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final zu f742j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f749g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f750h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f751i;

    static {
        f742j = new zu();
    }

    public av(List r3, String r4, String r5, boolean r6, String r7, String r8, List r9, boolean r10, String r11) {
        Intrinsics.h(r7, "url");
        this.f743a = r3;
        this.f744b = r4;
        this.f745c = r5;
        this.f746d = r6;
        this.f747e = r7;
        this.f748f = r8;
        this.f749g = r9;
        this.f750h = r10;
        this.f751i = r11;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof av) == true) goto L8;
        return false;
    L8:
        av r6 = (av) r5;
        if (Intrinsics.c(this.f743a, r6.f743a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f744b, r6.f744b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f745c, r6.f745c) == true) goto L18;
        return false;
    L18:
        if (this.f746d == r6.f746d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f747e, r6.f747e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f748f, r6.f748f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f749g, r6.f749g) == true) goto L30;
        return false;
    L30:
        if (this.f750h == r6.f750h) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.f751i, r6.f751i) == true) goto L35;
        return false;
    L35:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v7, types: [int] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public final int hashCode() {
        List r3 = this.f743a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.f744b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.f745c;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        boolean r13 = this.f746d;
        ?? r14 = 1;
        ?? r15 = r13;
        if (r13 == false) goto L17;
        r15 = 1;
    L17:
        int r16 = bc.a(this.f747e, (r12 + r15) * 31, 31);
        String r17 = this.f748f;
        if (r17 != null) goto L20;
        int r18 = 0;
    L21:
        int r19 = (r16 + r18) * 31;
        List r20 = this.f749g;
        if (r20 != null) goto L24;
        int r21 = 0;
    L25:
        int r22 = (r19 + r21) * 31;
        boolean r23 = this.f750h;
        if (r23 == true) goto L29;
        r14 = r23;
    L29:
        int r24 = (r22 + r14) * 31;
        String r25 = this.f751i;
        if (r25 == null) goto L34;
        r4 = r25.hashCode();
    L34:
        return r24 + r4;
    L24:
        r21 = r20.hashCode();
        goto L25
    L20:
        r18 = r17.hashCode();
        goto L21
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "BuildAdUrlResult(errors=" + this.f743a + ", baseUri=" + this.f744b + ", postParameters=" + this.f745c + ", includeCookies=" + this.f746d + ", url=" + this.f747e + ", queryWithFlattenedBlobParams=" + this.f748f + ", csrbErrors=" + this.f749g + ", useCompression=" + this.f750h + ", contentType=" + this.f751i + ")";
    }
}
