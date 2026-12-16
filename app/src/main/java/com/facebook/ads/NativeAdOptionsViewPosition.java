package com.facebook.ads;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public final enum NativeAdOptionsViewPosition extends Enum<NativeAdOptionsViewPosition> {
    private static final /* synthetic */ NativeAdOptionsViewPosition[] $VALUES = null;
    public static final NativeAdOptionsViewPosition BOTTOM_LEFT = null;
    public static final NativeAdOptionsViewPosition BOTTOM_RIGHT = null;
    public static final NativeAdOptionsViewPosition TOP_LEFT = null;
    public static final NativeAdOptionsViewPosition TOP_RIGHT = null;

    private static /* synthetic */ NativeAdOptionsViewPosition[] $values() {
        return new NativeAdOptionsViewPosition[]{TOP_RIGHT, TOP_LEFT, BOTTOM_RIGHT, BOTTOM_LEFT};
    }

    static {
        TOP_RIGHT = new NativeAdOptionsViewPosition("TOP_RIGHT", 0);
        TOP_LEFT = new NativeAdOptionsViewPosition("TOP_LEFT", 1);
        BOTTOM_RIGHT = new NativeAdOptionsViewPosition("BOTTOM_RIGHT", 2);
        BOTTOM_LEFT = new NativeAdOptionsViewPosition("BOTTOM_LEFT", 3);
        $VALUES = $values();
    }

    private NativeAdOptionsViewPosition(String r3, int r4) {
        super(r3, r4);
    }

    public static NativeAdOptionsViewPosition valueOf(String r3) {
        return (NativeAdOptionsViewPosition) Enum.valueOf(NativeAdOptionsViewPosition.class, r3);
    }

    public static NativeAdOptionsViewPosition[] values() {
        return (NativeAdOptionsViewPosition[]) $VALUES.clone();
    }
}
