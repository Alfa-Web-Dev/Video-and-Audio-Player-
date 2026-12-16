package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import com.google.android.libraries.ads.mobile.sdk.signal.SignalRequest;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class zn3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f20153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SignalRequest f20154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Signals f20155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f20156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f20157e;

    public zn3(long r3, String r4, SignalRequest r5, Signals r6, String r7) {
        Intrinsics.h(r4, "requestId");
        Intrinsics.h(r5, "signalRequest");
        Intrinsics.h(r6, "signals");
        Intrinsics.h(r7, "signalBlob");
        this.f20153a = r3;
        this.f20154b = r5;
        this.f20155c = r6;
        this.f20156d = r7;
        this.f20157e = new LinkedHashSet();
    }
}
