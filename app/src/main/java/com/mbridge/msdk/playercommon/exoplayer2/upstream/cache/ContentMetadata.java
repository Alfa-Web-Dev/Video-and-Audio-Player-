package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

/* JADX INFO: loaded from: classes5.dex */
public interface ContentMetadata {
    public static final String INTERNAL_METADATA_NAME_PREFIX = "exo_";

    boolean contains(String r3);

    long get(String r3, long r4);

    String get(String r3, String r4);

    byte[] get(String r3, byte[] r4);
}
