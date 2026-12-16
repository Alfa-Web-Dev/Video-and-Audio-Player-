package androidx.media3.exoplayer.source.preload;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface RankingDataComparator<T> extends Comparator<T> {

    public interface InvalidationListener {
        void onRankingDataComparatorInvalidated();
    }

    void setInvalidationListener(@Nullable InvalidationListener r3);
}
