package com.vungle.ads.internal.embeddedbrowser;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes6.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Regex f80548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f80549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f80551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Regex f80552e;

    public w(Regex r3, String r4, String r5, Set r6, Regex r7) {
        Intrinsics.h(r6, "schemeWhitelist");
        this.f80548a = r3;
        this.f80549b = r4;
        this.f80550c = r5;
        this.f80551d = r6;
        this.f80552e = r7;
    }

    public final Regex a() {
        return this.f80552e;
    }

    public final String b() {
        return this.f80549b;
    }

    public final Set c() {
        return this.f80551d;
    }

    public final Regex d() {
        return this.f80548a;
    }

    public final String e() {
        return this.f80550c;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof w) == true) goto L8;
        return false;
    L8:
        w r6 = (w) r5;
        if (Intrinsics.c(this.f80548a, r6.f80548a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f80549b, r6.f80549b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f80550c, r6.f80550c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f80551d, r6.f80551d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f80552e, r6.f80552e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public final int hashCode() {
        Regex r3 = this.f80548a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.f80549b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.f80550c;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (this.f80551d.hashCode() + ((r9 + r11) * 31)) * 31;
        Regex r13 = this.f80552e;
        if (r13 == null) goto L19;
        r4 = r13.hashCode();
    L19:
        return r12 + r4;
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
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("EmbeddedBrowserPolicy(storeViewPattern=");
        r3.append(this.f80548a);
        r3.append(", iiUrl=");
        r3.append(this.f80549b);
        r3.append(", storeViewPatternInvalid=");
        r3.append(this.f80550c);
        r3.append(", schemeWhitelist=");
        r3.append(this.f80551d);
        r3.append(", appStoreUrlPattern=");
        r3.append(this.f80552e);
        r3.append(')');
        return r3.toString();
    }
}
