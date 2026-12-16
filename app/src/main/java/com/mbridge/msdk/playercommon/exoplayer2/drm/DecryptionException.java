package com.mbridge.msdk.playercommon.exoplayer2.drm;

/* JADX INFO: loaded from: classes5.dex */
public class DecryptionException extends Exception {
    public final int errorCode;

    public DecryptionException(int r3, String r4) {
        super(r4);
        this.errorCode = r3;
    }
}
