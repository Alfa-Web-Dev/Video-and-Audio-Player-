package com.google.android.libraries.ads.mobile.sdk.common;

import android.os.Bundle;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f33793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f33794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BaseRequest f33795d;

    public b(String r3, Bundle r4, Map r5, BaseRequest r6) {
        Intrinsics.h(r3, HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID);
        Intrinsics.h(r4, "googleExtrasBundle");
        Intrinsics.h(r5, "adSourceExtrasBundles");
        Intrinsics.h(r6, "baseRequest");
        this.f33792a = r3;
        this.f33793b = r4;
        this.f33794c = r5;
        this.f33795d = r6;
    }

    public final AdRequest a() {
        return new AdRequest(this.f33792a, this.f33795d.u(), this.f33795d.v(), this.f33795d.w(), this.f33793b, this.f33795d.y(), this.f33795d.z(), this.f33794c, this.f33795d.B(), this.f33795d.C(), this.f33795d.A(), this.f33795d.D());
    }
}
