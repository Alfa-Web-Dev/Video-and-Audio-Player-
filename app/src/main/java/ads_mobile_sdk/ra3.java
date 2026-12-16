package ads_mobile_sdk;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
public class ra3 extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AdSize f13604a;

    public ra3(Context r3, AdSize r4) {
        Intrinsics.h(r4, "adSize");
        Intrinsics.h(r3, "context");
        super(r3);
        this.f13604a = r4;
        setMinimumHeight(cq0.a(r3, r4.c()));
        setMinimumWidth(cq0.a(r3, this.f13604a.f()));
    }

    public final void a(AdSize r9) {
        Intrinsics.h(r9, "newSize");
        this.f13604a = r9;
        Context r3 = getContext();
        Intrinsics.g(r3, "getContext(...)");
        int r4 = r9.c();
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r3, "<this>");
        DisplayMetrics r5 = r3.getResources().getDisplayMetrics();
        Intrinsics.g(r5, "getDisplayMetrics(...)");
        setMinimumHeight((int) Math.ceil(TypedValue.applyDimension(1, r4, r5)));
        Context r6 = getContext();
        Intrinsics.g(r6, "getContext(...)");
        int r10 = r9.f();
        Intrinsics.h(r6, "<this>");
        Intrinsics.h(r6, "<this>");
        DisplayMetrics r7 = r6.getResources().getDisplayMetrics();
        Intrinsics.g(r7, "getDisplayMetrics(...)");
        setMinimumWidth((int) Math.ceil(TypedValue.applyDimension(1, r10, r7)));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        View r8 = getChildAt(0);
        if (r8 != null) goto L5;
        return;
    L5:
        if (r8.getVisibility() == 8) goto L9;
        int r9 = r8.getMeasuredWidth();
        int r10 = r8.getMeasuredHeight();
        int r11 = ((r6 - r4) - r9) / 2;
        int r12 = ((r7 - r5) - r10) / 2;
        r8.layout(r11, r12, r9 + r11, r10 + r12);
        return;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int r4, int r5) {
        View r3 = getChildAt(0);
        if (r3 != null) goto L5;
    L7:
        Context r6 = getContext();
        AdSize r7 = this.f13604a;
        Intrinsics.e(r6);
        int r8 = r7.g(r6);
        int r9 = this.f13604a.d(r6);
    L8:
        int r10 = RangesKt.e(r8, getSuggestedMinimumWidth());
        int r11 = RangesKt.e(r9, getSuggestedMinimumHeight());
        setMeasuredDimension(View.resolveSize(r10, r4), View.resolveSize(r11, r5));
        return;
    L5:
        if (r3.getVisibility() == 8) goto L7;
        measureChild(r3, r4, r5);
        r8 = r3.getMeasuredWidth();
        r9 = r3.getMeasuredHeight();
        goto L8
    }
}
