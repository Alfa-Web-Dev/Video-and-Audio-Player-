package com.inmobi.media;

import android.content.Context;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ExceptionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.n9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3108n9 implements InterfaceC3083m9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Gh f48786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Mj f48787b;

    public C3108n9(Context r4, double r5, Ab r7, boolean r8, int r9, long r10) {
        Intrinsics.h(r4, "context");
        Intrinsics.h(r7, "logLevel");
        this.f48787b = new Mj();
        if (r8 == true) goto L6;
        Gh r6 = new Gh(r4, r5, r7, r10, r9);
        this.f48786a = r6;
        CopyOnWriteArrayList r11 = Mb.f47063a;
        Intrinsics.e(r6);
        Lb.b(r6);
        return;
    }

    public final void a(String r5, String r6) {
        Intrinsics.h(r5, ViewHierarchyConstants.TAG_KEY);
        Intrinsics.h(r6, PglCryptUtils.KEY_MESSAGE);
        Gh r3 = this.f48786a;
        if (r3 == null) goto L6;
        r3.a(Ab.f46265b, r5, r6);
    L6:
        if (this.f48787b == null) goto L9;
        Intrinsics.h(r5, ViewHierarchyConstants.TAG_KEY);
        Intrinsics.h(r6, PglCryptUtils.KEY_MESSAGE);
        return;
    }

    public final void b(String r5, String r6) {
        Intrinsics.h(r5, ViewHierarchyConstants.TAG_KEY);
        Intrinsics.h(r6, PglCryptUtils.KEY_MESSAGE);
        Gh r3 = this.f48786a;
        if (r3 == null) goto L6;
        r3.a(Ab.f46266c, r5, r6);
    L6:
        if (this.f48787b == null) goto L9;
        Intrinsics.h(r5, ViewHierarchyConstants.TAG_KEY);
        Intrinsics.h(r6, PglCryptUtils.KEY_MESSAGE);
        return;
    }

    public final void c(String r5, String r6) {
        Intrinsics.h(r5, ViewHierarchyConstants.TAG_KEY);
        Intrinsics.h(r6, PglCryptUtils.KEY_MESSAGE);
        Gh r3 = this.f48786a;
        if (r3 == null) goto L6;
        r3.a(Ab.f46264a, r5, r6);
    L6:
        if (this.f48787b == null) goto L9;
        Intrinsics.h(r5, ViewHierarchyConstants.TAG_KEY);
        Intrinsics.h(r6, PglCryptUtils.KEY_MESSAGE);
        return;
    }

    public final void d(String r5, String r6) {
        Intrinsics.h(r5, ViewHierarchyConstants.TAG_KEY);
        Intrinsics.h(r6, PglCryptUtils.KEY_MESSAGE);
        Gh r3 = this.f48786a;
        if (r3 == null) goto L6;
        r3.a(Ab.f46267d, r5, r6);
    L6:
        if (this.f48787b == null) goto L9;
        Intrinsics.h(r5, ViewHierarchyConstants.TAG_KEY);
        Intrinsics.h("STATE_CHANGE: " + r6, PglCryptUtils.KEY_MESSAGE);
        return;
    }

    public final void a(String r9, String r10, Exception r11) {
        Intrinsics.h(r9, ViewHierarchyConstants.TAG_KEY);
        Intrinsics.h(r10, PglCryptUtils.KEY_MESSAGE);
        Intrinsics.h(r11, "error");
        Gh r3 = this.f48786a;
        if (r3 == null) goto L6;
        r3.a(Ab.f46266c, r9, r10 + "\nError: " + ExceptionsKt.b(r11));
    L6:
        if (this.f48787b == null) goto L9;
        Intrinsics.h(r9, ViewHierarchyConstants.TAG_KEY);
        Intrinsics.h(r10, PglCryptUtils.KEY_MESSAGE);
        Intrinsics.h(r11, "error");
        return;
    }

    public final void a(boolean r3) {
        Gh r4 = this.f48786a;
        if (r4 == null) goto L5;
        r4.b(r3);
    L5:
        if (r3 == true) goto L13;
        Gh r5 = this.f48786a;
        if (r5 != null) goto L9;
    L11:
        CopyOnWriteArrayList r6 = Mb.f47063a;
        Lb.a(this.f48786a);
        this.f48786a = null;
        return;
    L9:
        if (r5.f46650f.a() != true) goto L11;
        return;
    }

    public final void a() {
        Gh r3 = this.f48786a;
        if (r3 == null) goto L5;
        r3.b();
    L5:
        CopyOnWriteArrayList r4 = Mb.f47063a;
        Lb.a(this.f48786a);
    }
}
