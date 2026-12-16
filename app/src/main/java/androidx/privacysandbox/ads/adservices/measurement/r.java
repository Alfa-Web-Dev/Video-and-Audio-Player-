package androidx.privacysandbox.ads.adservices.measurement;

import android.os.OutcomeReceiver;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class r {
    public static /* bridge */ /* synthetic */ void a(android.adservices.measurement.MeasurementManager r3, android.adservices.measurement.DeletionRequest r4, Executor r5, OutcomeReceiver r6) {
        r3.deleteRegistrations(r4, r5, r6);
    }
}
