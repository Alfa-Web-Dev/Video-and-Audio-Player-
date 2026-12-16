package com.google.firebase.dynamiclinks;

import android.net.Uri;
import com.google.android.gms.common.util.DefaultClock;
import com.google.firebase.dynamiclinks.internal.DynamicLinkData;
import com.google.firebase.dynamiclinks.internal.DynamicLinkUTMParams;

/* JADX INFO: loaded from: classes4.dex */
public class PendingDynamicLinkData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DynamicLinkUTMParams f43770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DynamicLinkData f43771b;

    public PendingDynamicLinkData(DynamicLinkData r5) {
        if (r5 != null) goto L7;
        this.f43771b = null;
        this.f43770a = null;
        return;
    L7:
        if (r5.k() != 0) goto L9;
        r5.X(DefaultClock.getInstance().currentTimeMillis());
    L9:
        this.f43771b = r5;
        this.f43770a = new DynamicLinkUTMParams(r5);
    }

    public Uri a() {
        DynamicLinkData r3 = this.f43771b;
        if (r3 != null) goto L5;
        return null;
    L5:
        String r4 = r3.l();
        if (r4 != null) goto L8;
        return null;
    L8:
        return Uri.parse(r4);
    }
}
