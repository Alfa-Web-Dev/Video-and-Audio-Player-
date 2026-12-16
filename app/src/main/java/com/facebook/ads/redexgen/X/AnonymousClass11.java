package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.11, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class AnonymousClass11 implements C2J {
    public static byte[] A01;
    public static String[] A02;
    public static final C2N A03 = null;
    public static final WeakHashMap<View, AnonymousClass11> A04 = null;
    public static volatile boolean A05;
    public final WeakReference<View> A00;

    public /* synthetic */ AnonymousClass11(View r3, AbstractC05801h r4) {
        this(r3);
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 88);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A01 = new byte[]{17, 11, 10, 57, 18, 17, 28, 31, 18, 44, 27, 29, 10, 40, 50, 51, 0, 43, 40, 37, 38, 43, 17, 46, 52, 46, 37, 43, 34, 21, 34, 36, 51, 92, 67, 79, 93, 90, 69, 88, 94, 120, 79, 73, 94};
    }

    static {
        A02 = new String[]{"rLc4fYMr", "ixdDwPBhG85i5bbqpGEQKxuiwQlM2VVC", "F3cHIEtQAherQEaTxdWKmXUpP0iQmTxt", "w81i2ltv5bGBgxtzgXDyKUxhIQ2Y8G9g", "EO94kdaAUP6qiZMjy5QkstUi4eMsmPMz", "EcjLg", "Il2UHoQgd", "dt4c7RRazln7nneNUWSp1273AHuNKPtF"};
        A02();
        A03 = new C2N(null);
        A04 = new WeakHashMap();
    }

    public AnonymousClass11(View r3) {
        this.A00 = new WeakReference(r3);
    }

    public static final /* synthetic */ WeakHashMap A01() {
        return A04;
    }

    public static final /* synthetic */ boolean A03() {
        return A05;
    }

    @Override // com.facebook.ads.redexgen.X.C2J
    public final boolean AAC(Rect r5, Rect r6, Rect r7) {
        C1g.A09(r5, A00(13, 20, 31));
        C1g.A09(r6, A00(0, 13, 38));
        C1g.A09(r7, A00(33, 12, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE));
        View view = this.A00.get();
        if (view != null) goto L6;
        return false;
    L6:
        boolean r3 = C2M.A02(view, r5, r6, r7);
        if (A02[7].charAt(20) == 'L') goto L11;
        A02[7] = "jcDjII5YCCAGPdyBiDYMZv2MTl6lSOUa";
        return r3;
    L11:
        throw new RuntimeException();
    }

    public final boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if (r7 == null) goto L11;
        boolean r3 = C1g.A0C(r7.getClass(), getClass());
        if (A02[0].length() == 17) goto L20;
        A02[7] = "M4ONuF9mrsAu6NnJn4s6rmStGwT8wnTJ";
        if (r3 == false) goto L11;
        View r4 = this.A00.get();
        if (r4 != null) goto L16;
        return false;
    L16:
        if (r4 != ((AnonymousClass11) r7).A00.get()) goto L18;
        return true;
    L18:
        return false;
    L20:
        throw new RuntimeException();
    L11:
        return false;
    }

    public final int hashCode() {
        View r3 = this.A00.get();
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r3.hashCode();
    }
}
