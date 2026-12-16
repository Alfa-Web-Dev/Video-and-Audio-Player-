package ads_mobile_sdk;

import android.net.Network;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public final class zc2 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f19822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Network f19823b;

    public zc2(long r3, Network r4) {
        this.f19822a = r3;
        this.f19823b = r4;
        super(0);
    }

    public final String a() {
        return "Network available at " + Duration.b0(this.f19822a) + ": " + this.f19823b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        return a();
    }
}
