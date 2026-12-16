package com.mbridge.msdk.playercommon.exoplayer2.source;

/* JADX INFO: loaded from: classes5.dex */
public final class DefaultCompositeSequenceableLoaderFactory implements CompositeSequenceableLoaderFactory {
    public DefaultCompositeSequenceableLoaderFactory() {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.CompositeSequenceableLoaderFactory
    public SequenceableLoader createCompositeSequenceableLoader(SequenceableLoader... r3) {
        return new CompositeSequenceableLoader(r3);
    }
}
