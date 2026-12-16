package androidx.media3.ui;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface TimeBar {

    public interface OnScrubListener {
        void onScrubMove(TimeBar r3, long r4);

        void onScrubStart(TimeBar r3, long r4);

        void onScrubStop(TimeBar r3, long r4, boolean r5);
    }

    void addListener(OnScrubListener r3);

    long getPreferredUpdateDelay();

    void removeListener(OnScrubListener r3);

    void setAdGroupTimesMs(@Nullable long[] r3, @Nullable boolean[] r4, int r5);

    void setBufferedPosition(long r3);

    void setDuration(long r3);

    void setEnabled(boolean r3);

    void setKeyCountIncrement(int r3);

    void setKeyTimeIncrement(long r3);

    void setPosition(long r3);
}
