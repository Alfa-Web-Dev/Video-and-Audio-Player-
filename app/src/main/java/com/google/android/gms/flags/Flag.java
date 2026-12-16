package com.google.android.gms.flags;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
@Deprecated
public abstract class Flag<T> {
    private final int zza;
    private final String zzb;
    private final T zzc;

    @Deprecated
    public static class BooleanFlag extends Flag<Boolean> {
        public BooleanFlag(int r3, @NonNull String r4, @NonNull Boolean r5) {
            super(r3, r4, r5, null);
        }

        @Override // com.google.android.gms.flags.Flag
        public final /* bridge */ /* synthetic */ Boolean zza(zze r4) {
            return Boolean.valueOf(r4.getBooleanFlagValue(zzd(), zzc().booleanValue(), zzb()));
        L5:
            return zzc();
        }
    }

    @Deprecated
    @KeepForSdk
    public static class IntegerFlag extends Flag<Integer> {
        public IntegerFlag(int r3, @NonNull String r4, @NonNull Integer r5) {
            super(r3, r4, r5, null);
        }

        @Override // com.google.android.gms.flags.Flag
        public final /* bridge */ /* synthetic */ Integer zza(zze r4) {
            return Integer.valueOf(r4.getIntFlagValue(zzd(), zzc().intValue(), zzb()));
        L5:
            return zzc();
        }
    }

    @Deprecated
    @KeepForSdk
    public static class LongFlag extends Flag<Long> {
        public LongFlag(int r3, @NonNull String r4, @NonNull Long r5) {
            super(r3, r4, r5, null);
        }

        @Override // com.google.android.gms.flags.Flag
        public final /* bridge */ /* synthetic */ Long zza(zze r5) {
            return Long.valueOf(r5.getLongFlagValue(zzd(), zzc().longValue(), zzb()));
        L5:
            return zzc();
        }
    }

    @Deprecated
    @KeepForSdk
    public static class StringFlag extends Flag<String> {
        public StringFlag(int r3, @NonNull String r4, @NonNull String r5) {
            super(r3, r4, r5, null);
        }

        @Override // com.google.android.gms.flags.Flag
        public final /* bridge */ /* synthetic */ String zza(zze r4) {
            return r4.getStringFlagValue(zzd(), zzc(), zzb());
        L5:
            return zzc();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ Flag(int r3, String r4, Object r5, zza r6) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        Singletons.flagRegistry().zza(this);
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static IntegerFlag define(int r3, @NonNull String r4, int r5) {
        return new IntegerFlag(r3, r4, Integer.valueOf(r5));
    }

    @NonNull
    @KeepForSdk
    public T get() {
        return (T) Singletons.zza().zza(this);
    }

    protected abstract T zza(zze r3);

    @Deprecated
    public final int zzb() {
        return this.zza;
    }

    @NonNull
    public final T zzc() {
        return this.zzc;
    }

    @NonNull
    public final String zzd() {
        return this.zzb;
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static LongFlag define(int r3, @NonNull String r4, long r5) {
        return new LongFlag(r3, r4, Long.valueOf(r5));
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static BooleanFlag define(int r3, @NonNull String r4, @NonNull Boolean r5) {
        return new BooleanFlag(r3, r4, r5);
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static StringFlag define(int r3, @NonNull String r4, @NonNull String r5) {
        return new StringFlag(r3, r4, r5);
    }
}
