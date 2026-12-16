package com.mbridge.msdk.playercommon.exoplayer2;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultControlDispatcher implements ControlDispatcher {
    public DefaultControlDispatcher() {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.ControlDispatcher
    public boolean dispatchSeekTo(Player r3, int r4, long r5) {
        r3.seekTo(r4, r5);
        return true;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.ControlDispatcher
    public boolean dispatchSetPlayWhenReady(Player r3, boolean r4) {
        r3.setPlayWhenReady(r4);
        return true;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.ControlDispatcher
    public boolean dispatchSetRepeatMode(Player r3, int r4) {
        r3.setRepeatMode(r4);
        return true;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.ControlDispatcher
    public boolean dispatchSetShuffleModeEnabled(Player r3, boolean r4) {
        r3.setShuffleModeEnabled(r4);
        return true;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.ControlDispatcher
    public boolean dispatchStop(Player r3, boolean r4) {
        r3.stop(r4);
        return true;
    }
}
