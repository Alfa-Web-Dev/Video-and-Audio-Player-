package androidx.privacysandbox.ads.adservices.adselection;

import android.os.OutcomeReceiver;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class t {
    public static /* bridge */ /* synthetic */ void a(android.adservices.adselection.AdSelectionManager r3, android.adservices.adselection.ReportImpressionRequest r4, Executor r5, OutcomeReceiver r6) {
        r3.reportImpression(r4, r5, r6);
    }
}
