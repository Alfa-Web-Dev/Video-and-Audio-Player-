package com.mbridge.msdk.playercommon.exoplayer2.trackselection;

import com.mbridge.msdk.playercommon.exoplayer2.RendererConfiguration;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class TrackSelectorResult {
    public final Object info;
    public final int length;
    public final RendererConfiguration[] rendererConfigurations;
    public final TrackSelectionArray selections;

    public TrackSelectorResult(RendererConfiguration[] r3, TrackSelection[] r4, Object r5) {
        this.rendererConfigurations = r3;
        this.selections = new TrackSelectionArray(r4);
        this.info = r5;
        this.length = r3.length;
    }

    public boolean isEquivalent(TrackSelectorResult r4) {
        if (r4 != null) goto L5;
    L16:
        return false;
    L5:
        if (r4.selections.length != this.selections.length) goto L16;
        int r3 = 0;
    L9:
        if (r3 >= this.selections.length) goto L14;
        if (isEquivalent(r4, r3) == false) goto L12;
        r3 = r3 + 1;
        goto L9
    L12:
        return false;
    L14:
        return true;
    }

    public boolean isRendererEnabled(int r3) {
        if (this.rendererConfigurations[r3] == null) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isEquivalent(TrackSelectorResult r4, int r5) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (Util.areEqual(this.rendererConfigurations[r5], r4.rendererConfigurations[r5]) == true) goto L8;
    L11:
        return false;
    L8:
        if (Util.areEqual(this.selections.get(r5), r4.selections.get(r5)) == false) goto L11;
        return true;
    }
}
