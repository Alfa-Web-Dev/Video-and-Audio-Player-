package androidx.mediarouter.media;

import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class d {
    public static /* bridge */ /* synthetic */ void a(MediaRouter2 r3, Executor r4, MediaRouter2$TransferCallback r5) {
        r3.registerTransferCallback(r4, r5);
    }
}
