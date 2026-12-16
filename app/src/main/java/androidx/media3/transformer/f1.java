package androidx.media3.transformer;

import android.media.metrics.EditingEndedEvent;
import android.media.metrics.MediaItemInfo;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class f1 {
    public static /* bridge */ /* synthetic */ EditingEndedEvent.Builder a(EditingEndedEvent.Builder r3, MediaItemInfo r4) {
        return r3.addInputMediaItemInfo(r4);
    }
}
