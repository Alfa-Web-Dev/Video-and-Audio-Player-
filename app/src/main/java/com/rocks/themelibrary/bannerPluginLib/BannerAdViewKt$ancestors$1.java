package com.rocks.themelibrary.bannerPluginLib;

import android.view.ViewParent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class BannerAdViewKt$ancestors$1 extends FunctionReferenceImpl implements Function1<ViewParent, ViewParent> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BannerAdViewKt$ancestors$1 f75341b = null;

    static {
        f75341b = new BannerAdViewKt$ancestors$1();
    }

    BannerAdViewKt$ancestors$1() {
        super(1, ViewParent.class, "getParent", "getParent()Landroid/view/ViewParent;", 0);
    }

    public final ViewParent invoke(ViewParent r3) {
        Intrinsics.h(r3, "p0");
        return r3.getParent();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        return invoke((ViewParent) r3);
    }
}
