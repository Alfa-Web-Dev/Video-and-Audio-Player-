package androidx.media3.transformer;

import android.media.metrics.EditingEndedEvent;
import android.media.metrics.EditingSession;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class b2 {
    public static /* bridge */ /* synthetic */ void a(EditingSession r3, EditingEndedEvent r4) {
        r3.reportEditingEndedEvent(r4);
    }
}
