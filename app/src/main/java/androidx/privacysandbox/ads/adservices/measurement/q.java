package androidx.privacysandbox.ads.adservices.measurement;

import android.os.OutcomeReceiver;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class q {
    public static /* bridge */ /* synthetic */ void a(android.adservices.measurement.MeasurementManager r3, android.adservices.measurement.WebSourceRegistrationRequest r4, Executor r5, OutcomeReceiver r6) {
        r3.registerWebSource(r4, r5, r6);
    }
}
