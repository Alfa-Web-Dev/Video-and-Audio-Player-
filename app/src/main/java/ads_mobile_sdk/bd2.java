package ads_mobile_sdk;

import android.net.Network;
import android.net.NetworkCapabilities;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public final class bd2 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f1098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Network f1099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ NetworkCapabilities f1100c;

    public bd2(long r3, Network r4, NetworkCapabilities r5) {
        this.f1098a = r3;
        this.f1099b = r4;
        this.f1100c = r5;
        super(0);
    }

    public final String a() {
        return "Network capabilities changed at " + Duration.b0(this.f1098a) + ": " + this.f1099b + " " + this.f1100c;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        return a();
    }
}
