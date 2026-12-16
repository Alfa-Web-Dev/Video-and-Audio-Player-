package q2;

import android.app.usage.StorageStats;
import android.app.usage.StorageStatsManager;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ StorageStats a(StorageStatsManager r3, UUID r4, int r5) {
        return r3.queryStatsForUid(r4, r5);
    }
}
