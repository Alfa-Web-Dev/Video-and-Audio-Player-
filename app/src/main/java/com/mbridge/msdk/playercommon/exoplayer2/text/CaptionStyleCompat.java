package com.mbridge.msdk.playercommon.exoplayer2.text;

import android.annotation.TargetApi;
import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import androidx.core.view.ViewCompat;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public final class CaptionStyleCompat {
    public static final CaptionStyleCompat DEFAULT = null;
    public static final int EDGE_TYPE_DEPRESSED = 4;
    public static final int EDGE_TYPE_DROP_SHADOW = 2;
    public static final int EDGE_TYPE_NONE = 0;
    public static final int EDGE_TYPE_OUTLINE = 1;
    public static final int EDGE_TYPE_RAISED = 3;
    public static final int USE_TRACK_COLOR_SETTINGS = 1;
    public final int backgroundColor;
    public final int edgeColor;
    public final int edgeType;
    public final int foregroundColor;
    public final Typeface typeface;
    public final int windowColor;

    @Retention(RetentionPolicy.SOURCE)
    public @interface EdgeType {
    }

    static {
        DEFAULT = new CaptionStyleCompat(-1, ViewCompat.MEASURED_STATE_MASK, 0, 0, -1, null);
    }

    public CaptionStyleCompat(int r3, int r4, int r5, int r6, int r7, Typeface r8) {
        this.foregroundColor = r3;
        this.backgroundColor = r4;
        this.windowColor = r5;
        this.edgeType = r6;
        this.edgeColor = r7;
        this.typeface = r8;
    }

    @TargetApi(19)
    public static CaptionStyleCompat createFromCaptionStyle(CaptioningManager.CaptionStyle r3) {
        if (Util.SDK_INT < 21) goto L7;
        return createFromCaptionStyleV21(r3);
    L7:
        return createFromCaptionStyleV19(r3);
    }

    @TargetApi(19)
    private static CaptionStyleCompat createFromCaptionStyleV19(CaptioningManager.CaptionStyle r7) {
        return new CaptionStyleCompat(r7.foregroundColor, r7.backgroundColor, 0, r7.edgeType, r7.edgeColor, r7.getTypeface());
    }

    @TargetApi(21)
    private static CaptionStyleCompat createFromCaptionStyleV21(CaptioningManager.CaptionStyle r7) {
        if (r7.hasForegroundColor() == false) goto L5;
        int r3 = r7.foregroundColor;
    L7:
        if (r7.hasBackgroundColor() == false) goto L9;
        int r4 = r7.backgroundColor;
    L11:
        if (r7.hasWindowColor() == false) goto L13;
        int r5 = r7.windowColor;
    L15:
        if (r7.hasEdgeType() == false) goto L17;
        int r6 = r7.edgeType;
    L19:
        if (r7.hasEdgeColor() == false) goto L21;
        int r8 = r7.edgeColor;
    L23:
        return new CaptionStyleCompat(r3, r4, r5, r6, r8, r7.getTypeface());
    L21:
        r8 = DEFAULT.edgeColor;
        goto L23
    L17:
        r6 = DEFAULT.edgeType;
        goto L19
    L13:
        r5 = DEFAULT.windowColor;
        goto L15
    L9:
        r4 = DEFAULT.backgroundColor;
        goto L11
    L5:
        r3 = DEFAULT.foregroundColor;
        goto L7
    }
}
