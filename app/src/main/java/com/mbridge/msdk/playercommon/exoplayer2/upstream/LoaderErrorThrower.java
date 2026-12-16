package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface LoaderErrorThrower {

    public static final class Dummy implements LoaderErrorThrower {
        public Dummy() {
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.LoaderErrorThrower
        public void maybeThrowError() throws IOException {
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.LoaderErrorThrower
        public void maybeThrowError(int r3) throws IOException {
        }
    }

    void maybeThrowError() throws IOException;

    void maybeThrowError(int r3) throws IOException;
}
