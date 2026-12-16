package com.facebook.ads;

import androidx.annotation.Keep;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
@Deprecated
public final enum VideoAutoplayBehavior extends Enum<VideoAutoplayBehavior> {
    private static final /* synthetic */ VideoAutoplayBehavior[] $VALUES = null;
    public static final VideoAutoplayBehavior DEFAULT = null;
    public static final VideoAutoplayBehavior OFF = null;
    public static final VideoAutoplayBehavior ON = null;

    private static /* synthetic */ VideoAutoplayBehavior[] $values() {
        return new VideoAutoplayBehavior[]{DEFAULT, ON, OFF};
    }

    static {
        DEFAULT = new VideoAutoplayBehavior("DEFAULT", 0);
        ON = new VideoAutoplayBehavior("ON", 1);
        OFF = new VideoAutoplayBehavior("OFF", 2);
        $VALUES = $values();
    }

    private VideoAutoplayBehavior(String r3, int r4) {
        super(r3, r4);
    }

    public static VideoAutoplayBehavior valueOf(String r3) {
        return (VideoAutoplayBehavior) Enum.valueOf(VideoAutoplayBehavior.class, r3);
    }

    public static VideoAutoplayBehavior[] values() {
        return (VideoAutoplayBehavior[]) $VALUES.clone();
    }
}
