package com.google.android.gms.cast.framework.media.internal;

import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.framework.R;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class ResourceProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f33566a = 0;
    private static final Map zza = null;

    static {
        HashMap r3 = new HashMap();
        r3.put("smallIconDrawableResId", Integer.valueOf(R.drawable.cast_ic_notification_small_icon));
        r3.put("stopLiveStreamDrawableResId", Integer.valueOf(R.drawable.cast_ic_notification_stop_live_stream));
        r3.put("pauseDrawableResId", Integer.valueOf(R.drawable.cast_ic_notification_pause));
        r3.put("playDrawableResId", Integer.valueOf(R.drawable.cast_ic_notification_play));
        r3.put("skipNextDrawableResId", Integer.valueOf(R.drawable.cast_ic_notification_skip_next));
        r3.put("skipPrevDrawableResId", Integer.valueOf(R.drawable.cast_ic_notification_skip_prev));
        r3.put("forwardDrawableResId", Integer.valueOf(R.drawable.cast_ic_notification_forward));
        r3.put("forward10DrawableResId", Integer.valueOf(R.drawable.cast_ic_notification_forward10));
        r3.put("forward30DrawableResId", Integer.valueOf(R.drawable.cast_ic_notification_forward30));
        r3.put("rewindDrawableResId", Integer.valueOf(R.drawable.cast_ic_notification_rewind));
        r3.put("rewind10DrawableResId", Integer.valueOf(R.drawable.cast_ic_notification_rewind10));
        r3.put("rewind30DrawableResId", Integer.valueOf(R.drawable.cast_ic_notification_rewind30));
        r3.put("disconnectDrawableResId", Integer.valueOf(R.drawable.cast_ic_notification_disconnect));
        r3.put("notificationImageSizeDimenResId", Integer.valueOf(R.dimen.cast_notification_image_size));
        r3.put("castingToDeviceStringResId", Integer.valueOf(R.string.cast_casting_to_device));
        r3.put("stopLiveStreamStringResId", Integer.valueOf(R.string.cast_stop_live_stream));
        r3.put("pauseStringResId", Integer.valueOf(R.string.cast_pause));
        r3.put("playStringResId", Integer.valueOf(R.string.cast_play));
        r3.put("skipNextStringResId", Integer.valueOf(R.string.cast_skip_next));
        r3.put("skipPrevStringResId", Integer.valueOf(R.string.cast_skip_prev));
        r3.put("forwardStringResId", Integer.valueOf(R.string.cast_forward));
        r3.put("forward10StringResId", Integer.valueOf(R.string.cast_forward_10));
        r3.put("forward30StringResId", Integer.valueOf(R.string.cast_forward_30));
        r3.put("rewindStringResId", Integer.valueOf(R.string.cast_rewind));
        r3.put("rewind10StringResId", Integer.valueOf(R.string.cast_rewind_10));
        r3.put("rewind30StringResId", Integer.valueOf(R.string.cast_rewind_30));
        r3.put("disconnectStringResId", Integer.valueOf(R.string.cast_disconnect));
        zza = Collections.unmodifiableMap(r3);
    }

    public ResourceProvider() {
    }

    @Nullable
    @Keep
    public static Integer findResourceByName(@Nullable String r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return (Integer) zza.get(r3);
    }
}
