package ads_mobile_sdk;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class gs2 extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f5782c;

    public gs2(int r3, int r4, float r5) {
        this.f5780a = r3;
        this.f5781b = r4;
        this.f5782c = r5;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View r7, Outline r8) {
        Intrinsics.h(r7, "view");
        Intrinsics.h(r8, "outline");
        r8.setRoundRect(0, 0, this.f5780a, this.f5781b, this.f5782c);
    }
}
