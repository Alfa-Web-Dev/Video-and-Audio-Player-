package androidx.privacysandbox.ads.adservices.signals;

import android.os.OutcomeReceiver;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class b {
    public static /* bridge */ /* synthetic */ void a(android.adservices.signals.ProtectedSignalsManager r3, android.adservices.signals.UpdateSignalsRequest r4, Executor r5, OutcomeReceiver r6) {
        r3.updateSignals(r4, r5, r6);
    }
}
