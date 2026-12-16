package com.mbridge.msdk.playercommon.exoplayer2.mediacodec;

/* JADX INFO: loaded from: classes5.dex */
public interface MediaCodecSelector {
    public static final MediaCodecSelector DEFAULT = null;

    static {
        DEFAULT = new AnonymousClass1();
    }

    MediaCodecInfo getDecoderInfo(String r3, boolean r4) throws MediaCodecUtil.DecoderQueryException;

    MediaCodecInfo getPassthroughDecoderInfo() throws MediaCodecUtil.DecoderQueryException;
}
