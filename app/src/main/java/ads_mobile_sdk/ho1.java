package ads_mobile_sdk;

import android.graphics.drawable.Drawable;
import com.google.android.libraries.ads.mobile.sdk.common.VideoController;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ho1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f42 f6400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Drawable f6401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f6402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final VideoController f6403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f6404e;

    public ho1(f42 r3) {
        Intrinsics.h(r3, "nativeAdAssets");
        this.f6400a = r3;
        VideoController r4 = r3.f4319m;
        this.f6403d = r4;
        if (r4 == null) goto L5;
        boolean r5 = true;
    L6:
        this.f6404e = r5;
        return;
    L5:
        r5 = false;
        goto L6
    }
}
