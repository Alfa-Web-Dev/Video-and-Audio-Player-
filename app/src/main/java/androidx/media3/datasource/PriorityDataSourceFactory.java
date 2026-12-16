package androidx.media3.datasource;

import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
@Deprecated
public final class PriorityDataSourceFactory implements DataSource.Factory {
    private final int priority;
    private final PriorityTaskManager priorityTaskManager;
    private final DataSource.Factory upstreamFactory;

    public PriorityDataSourceFactory(DataSource.Factory r3, PriorityTaskManager r4, int r5) {
        this.upstreamFactory = r3;
        this.priorityTaskManager = r4;
        this.priority = r5;
    }

    @Override // androidx.media3.datasource.DataSource.Factory
    public /* bridge */ /* synthetic */ DataSource createDataSource() {
        return createDataSource();
    }

    @Override // androidx.media3.datasource.DataSource.Factory
    public PriorityDataSource createDataSource() {
        return new PriorityDataSource(this.upstreamFactory.createDataSource(), this.priorityTaskManager, this.priority);
    }
}
