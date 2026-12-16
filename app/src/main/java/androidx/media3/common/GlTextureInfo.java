package androidx.media3.common;

import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class GlTextureInfo {
    public static final GlTextureInfo UNSET = null;
    public final int fboId;
    public final int height;
    public final int rboId;
    public final int texId;
    public final int width;

    static {
        UNSET = new GlTextureInfo(-1, -1, -1, -1, -1);
    }

    public GlTextureInfo(int r3, int r4, int r5, int r6, int r7) {
        this.texId = r3;
        this.fboId = r4;
        this.rboId = r5;
        this.width = r6;
        this.height = r7;
    }

    public void release() throws GlUtil.GlException {
        int r3 = this.texId;
        if (r3 == (-1)) goto L5;
        GlUtil.deleteTexture(r3);
    L5:
        int r4 = this.fboId;
        if (r4 == (-1)) goto L8;
        GlUtil.deleteFbo(r4);
    L8:
        int r5 = this.rboId;
        if (r5 == (-1)) goto L12;
        GlUtil.deleteRbo(r5);
        return;
    }
}
