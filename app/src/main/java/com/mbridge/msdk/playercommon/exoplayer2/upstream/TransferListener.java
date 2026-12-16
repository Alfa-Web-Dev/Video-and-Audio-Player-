package com.mbridge.msdk.playercommon.exoplayer2.upstream;

/* JADX INFO: loaded from: classes5.dex */
public interface TransferListener<S> {
    void onBytesTransferred(S r3, int r4);

    void onTransferEnd(S r3);

    void onTransferStart(S r3, DataSpec r4);
}
