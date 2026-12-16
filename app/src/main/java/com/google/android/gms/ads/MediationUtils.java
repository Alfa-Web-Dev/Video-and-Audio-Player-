package com.google.android.gms.ads;

import ads_mobile_sdk.iz0;
import ads_mobile_sdk.ys;
import android.content.Context;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001J3\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/google/android/gms/ads/MediationUtils;", "", "Landroid/content/Context;", "context", "Lcom/google/android/gms/ads/AdSize;", "originalAdSize", "", "potentials", "findClosestSize", "(Landroid/content/Context;Lcom/google/android/gms/ads/AdSize;Ljava/util/List;)Lcom/google/android/gms/ads/AdSize;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension
public final class MediationUtils {

    @NotNull
    public static final MediationUtils INSTANCE = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static iz0 f33394a;

    static {
        INSTANCE = new MediationUtils();
    }

    private MediationUtils() {
    }

    public static void a(iz0 r3) {
        Intrinsics.h(r3, "flags");
        f33394a = r3;
    }

    @JvmStatic
    @Nullable
    public static final AdSize findClosestSize(@NotNull Context r12, @Nullable AdSize r13, @Nullable List<AdSize> r14) {
        Intrinsics.h(r12, "context");
        AdSize r3 = null;
        if (r14 == null) goto L40;
        if (r13 == null) goto L40;
        if (r13.isInlineAdaptiveBanner() == true) goto L9;
        float r4 = r12.getResources().getDisplayMetrics().density;
        r13 = new AdSize(MathKt.d(r13.getWidthInPixels(r12) / r4), MathKt.d(r13.getHeightInPixels(r12) / r4));
    L9:
        Iterator<AdSize> r15 = r14.iterator();
    L11:
        if (r15.hasNext() == false) goto L40;
        AdSize r16 = r15.next();
        INSTANCE.getClass();
        if (r16 == null) goto L11;
        int r5 = r13.getWidth();
        int r6 = r16.getWidth();
        int r7 = r13.getHeight();
        int r8 = r16.getHeight();
        double r9 = r5;
        iz0 r10 = f33394a;
        if (r10 == null) goto L18;
        Intrinsics.h("gads:mediation_min_width_ratio", "key");
        double r11 = ((Number) r10.a("gads:mediation_min_width_ratio", Float.valueOf(0.2f), ys.f19308e)).floatValue();
    L20:
        if ((r9 * r11) > r6) goto L11;
        if (r5 < r6) goto L11;
        if (r13.isInlineAdaptiveBanner() == true) goto L26;
        double r17 = r7;
        iz0 r18 = f33394a;
        if (r18 == null) goto L31;
        Intrinsics.h("gads:mediation_min_height_ratio", "key");
        double r19 = ((Number) r18.a("gads:mediation_min_height_ratio", Float.valueOf(0.3f), ys.f19308e)).floatValue();
    L33:
        if ((r17 * r19) > r8) goto L11;
        if (r7 < r8) goto L11;
    L35:
        if (r3 == null) goto L39;
        if ((r3.getHeight() * r3.getWidth()) > (r16.getHeight() * r16.getWidth())) goto L11;
    L39:
        r3 = r16;
        goto L11
    L31:
        r19 = 0.7d;
        goto L33
    L26:
        if (r13.getInlineMaxHeight() < r8) goto L11;
    L18:
        r11 = 0.5d;
    L40:
        return r3;
    }
}
