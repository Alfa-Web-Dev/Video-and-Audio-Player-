package ads_mobile_sdk;

import android.content.Context;
import android.graphics.Outline;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class cq extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f2274a;

    public cq(Context r3) {
        this.f2274a = r3;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View r8, Outline r9) {
        Intrinsics.h(r8, "view");
        Intrinsics.h(r9, "outline");
        int r4 = r8.getWidth();
        int r5 = r8.getHeight();
        Context r10 = this.f2274a;
        Intrinsics.h(r10, "<this>");
        Intrinsics.h(r10, "<this>");
        DisplayMetrics r11 = r10.getResources().getDisplayMetrics();
        Intrinsics.g(r11, "getDisplayMetrics(...)");
        r9.setRoundRect(0, 0, r4, r5, (int) Math.ceil(TypedValue.applyDimension(1, 10, r11)));
    }
}
