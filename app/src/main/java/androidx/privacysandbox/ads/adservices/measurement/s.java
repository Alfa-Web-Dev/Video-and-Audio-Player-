package androidx.privacysandbox.ads.adservices.measurement;

import android.net.Uri;
import android.os.OutcomeReceiver;
import android.view.InputEvent;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class s {
    public static /* bridge */ /* synthetic */ void a(android.adservices.measurement.MeasurementManager r3, Uri r4, InputEvent r5, Executor r6, OutcomeReceiver r7) {
        r3.registerSource(r4, r5, r6, r7);
    }
}
