package com.facebook.ads;

import androidx.annotation.Keep;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public final enum VideoStartReason extends Enum<VideoStartReason> {
    private static final /* synthetic */ VideoStartReason[] $VALUES = null;
    public static final VideoStartReason AUTO_STARTED = null;
    public static final VideoStartReason NOT_STARTED = null;
    public static final VideoStartReason USER_STARTED = null;

    private static /* synthetic */ VideoStartReason[] $values() {
        return new VideoStartReason[]{NOT_STARTED, USER_STARTED, AUTO_STARTED};
    }

    static {
        NOT_STARTED = new VideoStartReason("NOT_STARTED", 0);
        USER_STARTED = new VideoStartReason("USER_STARTED", 1);
        AUTO_STARTED = new VideoStartReason("AUTO_STARTED", 2);
        $VALUES = $values();
    }

    private VideoStartReason(String r3, int r4) {
        super(r3, r4);
    }

    public static VideoStartReason valueOf(String r3) {
        return (VideoStartReason) Enum.valueOf(VideoStartReason.class, r3);
    }

    public static VideoStartReason[] values() {
        return (VideoStartReason[]) $VALUES.clone();
    }
}
