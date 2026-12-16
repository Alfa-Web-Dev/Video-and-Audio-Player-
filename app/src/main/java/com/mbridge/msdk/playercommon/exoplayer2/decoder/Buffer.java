package com.mbridge.msdk.playercommon.exoplayer2.decoder;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Buffer {
    private int flags;

    public Buffer() {
    }

    public final void addFlag(int r3) {
        this.flags = r3 | this.flags;
    }

    public void clear() {
        this.flags = 0;
    }

    public final void clearFlag(int r3) {
        int r4 = this.flags;
        this.flags = (~r3) & r4;
    }

    protected final boolean getFlag(int r3) {
        if ((this.flags & r3) != r3) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean isDecodeOnly() {
        return getFlag(Integer.MIN_VALUE);
    }

    public final boolean isEndOfStream() {
        return getFlag(4);
    }

    public final boolean isKeyFrame() {
        return getFlag(1);
    }

    public final void setFlags(int r3) {
        this.flags = r3;
    }
}
