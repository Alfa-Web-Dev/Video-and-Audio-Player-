package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes5.dex */
public interface HandlerWrapper {
    Looper getLooper();

    Message obtainMessage(int r3);

    Message obtainMessage(int r3, int r4, int r5);

    Message obtainMessage(int r3, int r4, int r5, Object r6);

    Message obtainMessage(int r3, Object r4);

    boolean post(Runnable r3);

    boolean postDelayed(Runnable r3, long r4);

    void removeCallbacksAndMessages(Object r3);

    void removeMessages(int r3);

    boolean sendEmptyMessage(int r3);

    boolean sendEmptyMessageAtTime(int r3, long r4);
}
