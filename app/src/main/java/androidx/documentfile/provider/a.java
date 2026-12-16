package androidx.documentfile.provider;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ void a(Object r3) {
        if ((r3 instanceof AutoCloseable) == false) goto L7;
        ((AutoCloseable) r3).close();
        return;
    L7:
        if ((r3 instanceof ExecutorService) == false) goto L11;
        b.a((ExecutorService) r3);
        return;
    L11:
        if ((r3 instanceof TypedArray) == false) goto L15;
        ((TypedArray) r3).recycle();
        return;
    L15:
        if ((r3 instanceof MediaMetadataRetriever) == false) goto L19;
        ((MediaMetadataRetriever) r3).release();
        return;
    L19:
        if ((r3 instanceof MediaDrm) == false) goto L22;
        ((MediaDrm) r3).release();
        return;
    L22:
        c.a(r3);
    }
}
