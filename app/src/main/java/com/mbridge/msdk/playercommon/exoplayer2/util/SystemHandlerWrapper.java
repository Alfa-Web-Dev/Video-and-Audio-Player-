package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes5.dex */
final class SystemHandlerWrapper implements HandlerWrapper {
    private final Handler handler;

    public SystemHandlerWrapper(Handler r3) {
        this.handler = r3;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.util.HandlerWrapper
    public Looper getLooper() {
        return this.handler.getLooper();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.util.HandlerWrapper
    public Message obtainMessage(int r3) {
        return this.handler.obtainMessage(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.util.HandlerWrapper
    public boolean post(Runnable r3) {
        return this.handler.post(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.util.HandlerWrapper
    public boolean postDelayed(Runnable r3, long r4) {
        return this.handler.postDelayed(r3, r4);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.util.HandlerWrapper
    public void removeCallbacksAndMessages(Object r3) {
        this.handler.removeCallbacksAndMessages(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.util.HandlerWrapper
    public void removeMessages(int r3) {
        this.handler.removeMessages(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.util.HandlerWrapper
    public boolean sendEmptyMessage(int r3) {
        return this.handler.sendEmptyMessage(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.util.HandlerWrapper
    public boolean sendEmptyMessageAtTime(int r3, long r4) {
        return this.handler.sendEmptyMessageAtTime(r3, r4);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.util.HandlerWrapper
    public Message obtainMessage(int r3, Object r4) {
        return this.handler.obtainMessage(r3, r4);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.util.HandlerWrapper
    public Message obtainMessage(int r3, int r4, int r5) {
        return this.handler.obtainMessage(r3, r4, r5);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.util.HandlerWrapper
    public Message obtainMessage(int r3, int r4, int r5, Object r6) {
        return this.handler.obtainMessage(r3, r4, r5, r6);
    }
}
