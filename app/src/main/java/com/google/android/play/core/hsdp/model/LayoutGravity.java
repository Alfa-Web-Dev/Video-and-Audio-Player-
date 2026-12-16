package com.google.android.play.core.hsdp.model;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public final enum LayoutGravity extends Enum<LayoutGravity> {
    private static final /* synthetic */ LayoutGravity[] $VALUES = null;

    @NonNull
    public static final LayoutGravity BOTTOM = null;

    @NonNull
    public static final LayoutGravity END = null;

    @NonNull
    public static final LayoutGravity START = null;

    private static /* synthetic */ LayoutGravity[] $values() {
        return new LayoutGravity[]{BOTTOM, START, END};
    }

    static {
        BOTTOM = new LayoutGravity("BOTTOM", 0);
        START = new LayoutGravity("START", 1);
        END = new LayoutGravity("END", 2);
        $VALUES = $values();
    }

    private LayoutGravity(String r3, int r4) {
        super(r3, r4);
    }

    @NonNull
    public static LayoutGravity valueOf(@NonNull String r3) {
        return (LayoutGravity) Enum.valueOf(LayoutGravity.class, r3);
    }

    @NonNull
    public static LayoutGravity[] values() {
        return (LayoutGravity[]) $VALUES.clone();
    }
}
