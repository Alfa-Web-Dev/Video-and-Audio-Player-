package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationStatus;
import java.util.Map;
import kotlin.jvm.internal.Ref;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public final class kf implements InitializationStatus {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f8583b;

    public kf(Ref.LongRef r3, Map r4) {
        this.f8582a = (int) Duration.B(r3.f86629a);
        this.f8583b = r4;
    }
}
