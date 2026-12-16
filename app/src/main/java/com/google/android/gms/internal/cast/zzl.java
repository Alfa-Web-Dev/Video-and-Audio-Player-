package com.google.android.gms.internal.cast;

import android.content.SharedPreferences;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.Logger;

/* JADX INFO: loaded from: classes3.dex */
@MainThread
public final class zzl {
    public static long zza;
    private static final Logger zzl = null;
    public String zzb;

    @Nullable
    public String zzc;
    public long zzd;
    public int zze;
    public String zzf;
    public int zzg;
    public String zzh;
    public boolean zzi;
    public boolean zzj;
    public int zzk;

    static {
        zzl = new Logger("ApplicationAnalyticsSession");
        zza = System.currentTimeMillis();
    }

    private zzl(boolean r3) {
        this.zzd = zza;
        this.zze = 1;
        this.zzi = r3;
    }

    public static zzl zza(boolean r5) {
        zzl r3 = new zzl(r5);
        zza++;
        return r3;
    }

    @Nullable
    public static zzl zzb(@Nullable SharedPreferences r7) {
        if (r7 != null) goto L5;
        return null;
    L5:
        zzl r3 = new zzl(r7.getBoolean("is_app_backgrounded", false));
        r3.zzj = r7.getBoolean("is_output_switcher_enabled", false);
        if (r7.contains("application_id") == true) goto L8;
        return null;
    L8:
        r3.zzb = r7.getString("application_id", "");
        if (r7.contains("receiver_metrics_id") == true) goto L11;
        return null;
    L11:
        r3.zzc = r7.getString("receiver_metrics_id", "");
        if (r7.contains("analytics_session_id") == true) goto L14;
        return null;
    L14:
        r3.zzd = r7.getLong("analytics_session_id", 0);
        if (r7.contains("event_sequence_number") == true) goto L17;
        return null;
    L17:
        r3.zze = r7.getInt("event_sequence_number", 0);
        if (r7.contains("receiver_session_id") == true) goto L20;
        return null;
    L20:
        r3.zzf = r7.getString("receiver_session_id", "");
        r3.zzg = r7.getInt("device_capabilities", 0);
        r3.zzh = r7.getString("device_model_name", "");
        r3.zzk = r7.getInt("analytics_session_start_type", 0);
        return r3;
    }

    public final void zzc(@Nullable SharedPreferences r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        zzl.d("Save the ApplicationAnalyticsSession to SharedPreferences %s", new Object[]{r4});
        SharedPreferences.Editor r5 = r4.edit();
        r5.putString("application_id", this.zzb);
        r5.putString("receiver_metrics_id", this.zzc);
        r5.putLong("analytics_session_id", this.zzd);
        r5.putInt("event_sequence_number", this.zze);
        r5.putString("receiver_session_id", this.zzf);
        r5.putInt("device_capabilities", this.zzg);
        r5.putString("device_model_name", this.zzh);
        r5.putInt("analytics_session_start_type", this.zzk);
        r5.putBoolean("is_app_backgrounded", this.zzi);
        r5.putBoolean("is_output_switcher_enabled", this.zzj);
        r5.apply();
    }
}
