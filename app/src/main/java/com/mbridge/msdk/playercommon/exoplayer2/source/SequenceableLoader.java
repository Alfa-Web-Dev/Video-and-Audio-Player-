package com.mbridge.msdk.playercommon.exoplayer2.source;

/* JADX INFO: loaded from: classes5.dex */
public interface SequenceableLoader {

    public interface Callback<T extends SequenceableLoader> {
        void onContinueLoadingRequested(T r3);
    }

    boolean continueLoading(long r3);

    long getBufferedPositionUs();

    long getNextLoadPositionUs();

    void reevaluateBuffer(long r3);
}
