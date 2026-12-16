package com.google.android.gms.cast.framework.media.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.cast.MediaMetadata;
import com.google.android.gms.cast.framework.media.NotificationOptions;
import com.google.android.gms.cast.internal.Logger;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzw {
    private static final Logger zza = null;

    static {
        zza = new Logger("MediaSessionUtils");
    }

    public static int zza(NotificationOptions r4, long r5) {
        int r3 = r4.getForwardDrawableResId();
        if (r5 != 10000) goto L7;
        return r4.getForward10DrawableResId();
    L7:
        if (r5 == 30000) goto L10;
        return r3;
    L10:
        return r4.getForward30DrawableResId();
    }

    public static int zzb(NotificationOptions r4, long r5) {
        int r3 = r4.zzd();
        if (r5 != 10000) goto L7;
        return r4.zzb();
    L7:
        if (r5 == 30000) goto L10;
        return r3;
    L10:
        return r4.zzc();
    }

    public static int zzc(NotificationOptions r4, long r5) {
        int r3 = r4.getRewindDrawableResId();
        if (r5 != 10000) goto L7;
        return r4.getRewind10DrawableResId();
    L7:
        if (r5 == 30000) goto L10;
        return r3;
    L10:
        return r4.getRewind30DrawableResId();
    }

    public static int zzd(NotificationOptions r4, long r5) {
        int r3 = r4.zzj();
        if (r5 != 10000) goto L7;
        return r4.zzh();
    L7:
        if (r5 == 30000) goto L10;
        return r3;
    L10:
        return r4.zzi();
    }

    @Nullable
    public static String zze(MediaMetadata r4) {
        String r3 = MediaMetadata.KEY_SUBTITLE;
        if (r4.containsKey(MediaMetadata.KEY_SUBTITLE) == true) goto L26;
        int r5 = r4.getMediaType();
        if (r5 != 1) goto L7;
        r3 = MediaMetadata.KEY_STUDIO;
        goto L26
    L7:
        if (r5 != 2) goto L9;
        r3 = MediaMetadata.KEY_SERIES_TITLE;
        goto L26
    L9:
        if (r5 == 3) goto L15;
        if (r5 != 4) goto L26;
    L13:
        r3 = MediaMetadata.KEY_ARTIST;
        goto L26
    L15:
        if (r4.containsKey(MediaMetadata.KEY_ARTIST) == true) goto L13;
        String r6 = MediaMetadata.KEY_ALBUM_ARTIST;
        if (r4.containsKey(MediaMetadata.KEY_ALBUM_ARTIST) == false) goto L20;
    L19:
        r3 = r6;
        goto L26
    L20:
        r6 = MediaMetadata.KEY_COMPOSER;
        if (r4.containsKey(MediaMetadata.KEY_COMPOSER) == true) goto L19;
    L26:
        return r4.getString(r3);
    }

    @Nullable
    public static List zzf(com.google.android.gms.cast.framework.media.zzg r3) {
        return r3.zzf();
    L4:
        e = move-exception;
        zza.e(e, "Unable to call %s on %s.", new Object[]{"getNotificationActions", com.google.android.gms.cast.framework.media.zzg.class.getSimpleName()});
        return null;
    }

    @Nullable
    public static int[] zzg(com.google.android.gms.cast.framework.media.zzg r3) {
        return r3.zzg();
    L4:
        e = move-exception;
        zza.e(e, "Unable to call %s on %s.", new Object[]{"getCompactViewActionIndices", com.google.android.gms.cast.framework.media.zzg.class.getSimpleName()});
        return null;
    }
}
