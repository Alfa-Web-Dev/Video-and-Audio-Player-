package com.mbridge.msdk.playercommon.exoplayer2.scheduler;

/* JADX INFO: loaded from: classes5.dex */
public interface Scheduler {
    public static final boolean DEBUG = false;

    boolean cancel();

    boolean schedule(Requirements r3, String r4, String r5);
}
