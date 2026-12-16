package androidx.media3.datasource;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface TransferListener {
    void onBytesTransferred(DataSource r3, DataSpec r4, boolean r5, int r6);

    void onTransferEnd(DataSource r3, DataSpec r4, boolean r5);

    void onTransferInitializing(DataSource r3, DataSpec r4, boolean r5);

    void onTransferStart(DataSource r3, DataSpec r4, boolean r5);
}
