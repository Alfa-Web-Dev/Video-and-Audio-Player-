package com.mbridge.msdk.playercommon.exoplayer2;

/* JADX INFO: loaded from: classes5.dex */
public interface ControlDispatcher {
    boolean dispatchSeekTo(Player r3, int r4, long r5);

    boolean dispatchSetPlayWhenReady(Player r3, boolean r4);

    boolean dispatchSetRepeatMode(Player r3, int r4);

    boolean dispatchSetShuffleModeEnabled(Player r3, boolean r4);

    boolean dispatchStop(Player r3, boolean r4);
}
