package androidx.media3.datasource;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public abstract class BaseDataSource implements DataSource {

    @Nullable
    private DataSpec dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<TransferListener> listeners;

    protected BaseDataSource(boolean r3) {
        this.isNetwork = r3;
        this.listeners = new ArrayList(1);
    }

    @Override // androidx.media3.datasource.DataSource
    @UnstableApi
    public final void addTransferListener(TransferListener r3) {
        Preconditions.t(r3);
        if (this.listeners.contains(r3) == true) goto L6;
        this.listeners.add(r3);
        this.listenerCount++;
        return;
    }

    protected final void bytesTransferred(int r5) {
        DataSpec r3 = (DataSpec) Util.castNonNull(this.dataSpec);
        int r4 = 0;
    L4:
        if (r4 >= this.listenerCount) goto L6;
        this.listeners.get(r4).onBytesTransferred(this, r3, this.isNetwork, r5);
        r4 = r4 + 1;
        goto L4
    }

    protected final void transferEnded() {
        DataSpec r3 = (DataSpec) Util.castNonNull(this.dataSpec);
        int r4 = 0;
    L4:
        if (r4 >= this.listenerCount) goto L6;
        this.listeners.get(r4).onTransferEnd(this, r3, this.isNetwork);
        r4 = r4 + 1;
        goto L4
    L6:
        this.dataSpec = null;
    }

    protected final void transferInitializing(DataSpec r4) {
        int r3 = 0;
    L4:
        if (r3 >= this.listenerCount) goto L6;
        this.listeners.get(r3).onTransferInitializing(this, r4, this.isNetwork);
        r3 = r3 + 1;
        goto L4
    }

    protected final void transferStarted(DataSpec r4) {
        this.dataSpec = r4;
        int r3 = 0;
    L4:
        if (r3 >= this.listenerCount) goto L6;
        this.listeners.get(r3).onTransferStart(this, r4, this.isNetwork);
        r3 = r3 + 1;
        goto L4
    }
}
