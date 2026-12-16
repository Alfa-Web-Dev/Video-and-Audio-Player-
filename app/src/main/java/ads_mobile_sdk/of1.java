package ads_mobile_sdk;

import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* JADX INFO: loaded from: classes.dex */
public final class of1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Deferred f11604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JsonObject f11606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f11607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f11608f;

    public of1(String r3, Deferred r4, String r5, JsonObject r6, String r7, boolean r8) {
        this.f11603a = r3;
        this.f11604b = r4;
        this.f11605c = r5;
        this.f11606d = r6;
        this.f11607e = r7;
        this.f11608f = r8;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof of1) == true) goto L8;
        return false;
    L8:
        of1 r6 = (of1) r5;
        if (Intrinsics.c(this.f11603a, r6.f11603a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f11604b, r6.f11604b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f11605c, r6.f11605c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f11606d, r6.f11606d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f11607e, r6.f11607e) == true) goto L24;
        return false;
    L24:
        if (this.f11608f == r6.f11608f) goto L26;
        return false;
    L26:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public final int hashCode() {
        String r3 = this.f11603a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        Deferred r7 = this.f11604b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.f11605c;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        JsonObject r13 = this.f11606d;
        if (r13 != null) goto L17;
        int r14 = 0;
    L18:
        int r15 = (r12 + r14) * 31;
        String r16 = this.f11607e;
        if (r16 == null) goto L22;
        r4 = r16.hashCode();
    L22:
        int r17 = (r15 + r4) * 31;
        boolean r18 = this.f11608f;
        ?? r19 = r18;
        if (r18 == false) goto L26;
        r19 = 1;
    L26:
        return r17 + r19;
    L17:
        r14 = r13.hashCode();
        goto L18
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
        return "InlineAd(html=" + this.f11603a + ", bodyDeferred=" + this.f11604b + ", baseUrl=" + this.f11605c + ", adJson=" + this.f11606d + ", adConfigKey=" + this.f11607e + ", hasMultiAdConfigKey=" + this.f11608f + ")";
    }
}
