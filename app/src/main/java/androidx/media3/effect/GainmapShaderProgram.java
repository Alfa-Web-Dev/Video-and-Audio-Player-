package androidx.media3.effect;

import android.graphics.Gainmap;
import androidx.media3.common.util.GlUtil;

/* JADX INFO: loaded from: classes2.dex */
interface GainmapShaderProgram extends GlShaderProgram {
    void setGainmap(Gainmap r3) throws GlUtil.GlException;
}
