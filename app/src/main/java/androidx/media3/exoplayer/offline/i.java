package androidx.media3.exoplayer.offline;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements Comparator {
    public /* synthetic */ i() {
    }

    @Override // java.util.Comparator
    public final int compare(Object r3, Object r4) {
        return DownloadManager.InternalHandler.a((Download) r3, (Download) r4);
    }
}
