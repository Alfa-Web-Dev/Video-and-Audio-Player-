package androidx.work;

import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/work/ExistingPeriodicWorkPolicy;", "", "(Ljava/lang/String;I)V", "REPLACE", "KEEP", "UPDATE", "CANCEL_AND_REENQUEUE", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final enum ExistingPeriodicWorkPolicy extends Enum<ExistingPeriodicWorkPolicy> {
    private static final /* synthetic */ ExistingPeriodicWorkPolicy[] $VALUES = null;
    public static final ExistingPeriodicWorkPolicy CANCEL_AND_REENQUEUE = null;
    public static final ExistingPeriodicWorkPolicy KEEP = null;

    @Deprecated
    public static final ExistingPeriodicWorkPolicy REPLACE = null;
    public static final ExistingPeriodicWorkPolicy UPDATE = null;

    private static final /* synthetic */ ExistingPeriodicWorkPolicy[] $values() {
        return new ExistingPeriodicWorkPolicy[]{REPLACE, KEEP, UPDATE, CANCEL_AND_REENQUEUE};
    }

    static {
        REPLACE = new ExistingPeriodicWorkPolicy("REPLACE", 0);
        KEEP = new ExistingPeriodicWorkPolicy("KEEP", 1);
        UPDATE = new ExistingPeriodicWorkPolicy("UPDATE", 2);
        CANCEL_AND_REENQUEUE = new ExistingPeriodicWorkPolicy("CANCEL_AND_REENQUEUE", 3);
        $VALUES = $values();
    }

    private ExistingPeriodicWorkPolicy(String r3, int r4) {
        super(r3, r4);
    }

    public static ExistingPeriodicWorkPolicy valueOf(String r3) {
        return (ExistingPeriodicWorkPolicy) Enum.valueOf(ExistingPeriodicWorkPolicy.class, r3);
    }

    public static ExistingPeriodicWorkPolicy[] values() {
        return (ExistingPeriodicWorkPolicy[]) $VALUES.clone();
    }
}
