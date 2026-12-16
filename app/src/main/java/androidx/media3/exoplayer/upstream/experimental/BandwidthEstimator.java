package androidx.media3.exoplayer.upstream.experimental;

import android.os.Handler;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSource;
import androidx.media3.exoplayer.upstream.BandwidthMeter;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface BandwidthEstimator {
    public static final long ESTIMATE_NOT_AVAILABLE = Long.MIN_VALUE;

    void addEventListener(Handler r3, BandwidthMeter.EventListener r4);

    long getBandwidthEstimate();

    void onBytesTransferred(DataSource r3, int r4);

    void onNetworkTypeChange(long r3);

    void onTransferEnd(DataSource r3);

    void onTransferInitializing(DataSource r3);

    void onTransferStart(DataSource r3);

    void removeEventListener(BandwidthMeter.EventListener r3);
}
