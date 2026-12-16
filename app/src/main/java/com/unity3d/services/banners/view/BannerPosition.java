package com.unity3d.services.banners.view;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.rareprob.adsengine.ListAdTypeShortCode;

/* JADX INFO: loaded from: classes6.dex */
public final enum BannerPosition extends Enum<BannerPosition> {
    private static final /* synthetic */ BannerPosition[] $VALUES = null;
    public static final BannerPosition BOTTOM_CENTER = null;
    public static final BannerPosition BOTTOM_LEFT = null;
    public static final BannerPosition BOTTOM_RIGHT = null;
    public static final BannerPosition CENTER = null;
    public static final BannerPosition NONE = null;
    public static final BannerPosition TOP_CENTER = null;
    public static final BannerPosition TOP_LEFT = null;
    public static final BannerPosition TOP_RIGHT = null;
    private int _gravity;
    private final int[] _rules;

    private static /* synthetic */ BannerPosition[] $values() {
        return new BannerPosition[]{TOP_LEFT, TOP_CENTER, TOP_RIGHT, BOTTOM_LEFT, BOTTOM_CENTER, BOTTOM_RIGHT, CENTER, NONE};
    }

    static {
        TOP_LEFT = new BannerPosition("TOP_LEFT", 0, new int[]{10, 9}, 51);
        TOP_CENTER = new BannerPosition("TOP_CENTER", 1, new int[]{10, 14}, 49);
        TOP_RIGHT = new BannerPosition("TOP_RIGHT", 2, new int[]{10, 11}, 53);
        BOTTOM_LEFT = new BannerPosition("BOTTOM_LEFT", 3, new int[]{12, 9}, 83);
        BOTTOM_CENTER = new BannerPosition("BOTTOM_CENTER", 4, new int[]{12, 14}, 81);
        BOTTOM_RIGHT = new BannerPosition("BOTTOM_RIGHT", 5, new int[]{12, 11}, 85);
        CENTER = new BannerPosition("CENTER", 6, new int[]{13}, 17);
        NONE = new BannerPosition(ListAdTypeShortCode.NONE, 7, new int[0], 0);
        $VALUES = $values();
    }

    private BannerPosition(String r3, int r4, int[] r5, int r6) {
        super(r3, r4);
        this._rules = r5;
        this._gravity = r6;
    }

    public static BannerPosition fromString(String r3) {
        if (r3 == null) goto L37;
        if (r3.equals("none") == true) goto L37;
        if (r3.equals("topleft") == false) goto L11;
        return TOP_LEFT;
    L11:
        if (r3.equals("topright") == false) goto L15;
        return TOP_RIGHT;
    L15:
        if (r3.equals("topcenter") == false) goto L19;
        return TOP_CENTER;
    L19:
        if (r3.equals("bottomleft") == false) goto L23;
        return BOTTOM_LEFT;
    L23:
        if (r3.equals("bottomright") == false) goto L27;
        return BOTTOM_RIGHT;
    L27:
        if (r3.equals("bottomcenter") == false) goto L31;
        return BOTTOM_CENTER;
    L31:
        if (r3.equals("center") == false) goto L35;
        return CENTER;
    L35:
        return NONE;
    L37:
        return NONE;
    }

    public static BannerPosition valueOf(String r3) {
        return (BannerPosition) Enum.valueOf(BannerPosition.class, r3);
    }

    public static BannerPosition[] values() {
        return (BannerPosition[]) $VALUES.clone();
    }

    public ViewGroup.LayoutParams addLayoutRules(RelativeLayout.LayoutParams r5) {
        int[] r3 = this._rules;
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        r5.addRule(r3[r6]);
        r6 = r6 + 1;
        goto L3
    L5:
        return r5;
    }

    public int getGravity() {
        return this._gravity;
    }
}
