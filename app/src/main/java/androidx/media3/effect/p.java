package androidx.media3.effect;

import androidx.media3.common.GlTextureInfo;
import androidx.media3.common.util.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GlShaderProgram f20915a;

    public /* synthetic */ p(GlShaderProgram r3) {
        this.f20915a = r3;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object r3) {
        this.f20915a.releaseOutputFrame((GlTextureInfo) r3);
    }
}
