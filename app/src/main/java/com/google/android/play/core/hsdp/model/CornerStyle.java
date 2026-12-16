package com.google.android.play.core.hsdp.model;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public final enum CornerStyle extends Enum<CornerStyle> {
    private static final /* synthetic */ CornerStyle[] $VALUES = null;

    @NonNull
    public static final CornerStyle DEFAULT = null;

    @NonNull
    public static final CornerStyle FLAT = null;

    @NonNull
    public static final CornerStyle ROUNDED = null;

    private static /* synthetic */ CornerStyle[] $values() {
        return new CornerStyle[]{DEFAULT, ROUNDED, FLAT};
    }

    static {
        DEFAULT = new CornerStyle("DEFAULT", 0);
        ROUNDED = new CornerStyle("ROUNDED", 1);
        FLAT = new CornerStyle("FLAT", 2);
        $VALUES = $values();
    }

    private CornerStyle(String r3, int r4) {
        super(r3, r4);
    }

    @NonNull
    public static CornerStyle valueOf(@NonNull String r3) {
        return (CornerStyle) Enum.valueOf(CornerStyle.class, r3);
    }

    @NonNull
    public static CornerStyle[] values() {
        return (CornerStyle[]) $VALUES.clone();
    }
}
