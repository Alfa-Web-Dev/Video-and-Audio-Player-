package com.google.android.gms.common.stats;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
@Deprecated
public abstract class StatsEvent extends AbstractSafeParcelable implements ReflectedParcelable {

    @KeepForSdk
    public interface Types {

        @KeepForSdk
        public static final int EVENT_TYPE_ACQUIRE_WAKE_LOCK = 7;

        @KeepForSdk
        public static final int EVENT_TYPE_RELEASE_WAKE_LOCK = 8;
    }

    public StatsEvent() {
    }

    @NonNull
    public final String toString() {
        long r3 = zza();
        int r4 = zzb();
        String r5 = zzc();
        int r6 = String.valueOf(r3).length();
        int r7 = String.valueOf(r4).length();
        int r8 = ((r6 + 1) + r7) + 3;
        StringBuilder r9 = new StringBuilder(r8 + r5.length());
        r9.append(r3);
        r9.append("\t");
        r9.append(r4);
        r9.append("\t-1");
        r9.append(r5);
        return r9.toString();
    }

    public abstract long zza();

    public abstract int zzb();

    @NonNull
    public abstract String zzc();
}
