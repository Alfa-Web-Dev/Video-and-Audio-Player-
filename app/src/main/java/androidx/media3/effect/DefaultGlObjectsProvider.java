package androidx.media3.effect;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import androidx.annotation.Nullable;
import androidx.media3.common.GlObjectsProvider;
import androidx.media3.common.GlTextureInfo;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.UnstableApi;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class DefaultGlObjectsProvider implements GlObjectsProvider {
    private final List<EGLContext> createdEglContexts;
    private final EGLContext sharedEglContext;

    public DefaultGlObjectsProvider() {
        this(null);
    }

    @Override // androidx.media3.common.GlObjectsProvider
    public GlTextureInfo createBuffersForTexture(int r7, int r8, int r9) throws GlUtil.GlException {
        return new GlTextureInfo(r7, GlUtil.createFboForTexture(r7), -1, r8, r9);
    }

    @Override // androidx.media3.common.GlObjectsProvider
    public EGLContext createEglContext(EGLDisplay r3, int r4, int[] r5) throws GlUtil.GlException {
        EGLContext r6 = GlUtil.createEglContext(this.sharedEglContext, r3, r4, r5);
        this.createdEglContexts.add(r6);
        return r6;
    }

    @Override // androidx.media3.common.GlObjectsProvider
    public EGLSurface createEglSurface(EGLDisplay r3, Object r4, int r5, boolean r6) throws GlUtil.GlException {
        return GlUtil.createEglSurface(r3, r4, r5, r6);
    }

    @Override // androidx.media3.common.GlObjectsProvider
    public EGLSurface createFocusedPlaceholderEglSurface(EGLContext r3, EGLDisplay r4) throws GlUtil.GlException {
        return GlUtil.createFocusedPlaceholderEglSurface(r3, r4);
    }

    @Override // androidx.media3.common.GlObjectsProvider
    public void release(EGLDisplay r3) throws GlUtil.GlException {
        int r4 = 0;
    L4:
        if (r4 >= this.createdEglContexts.size()) goto L6;
        GlUtil.destroyEglContext(r3, this.createdEglContexts.get(r4));
        r4 = r4 + 1;
        goto L4
    L6:
        GlUtil.terminate(r3);
    }

    public DefaultGlObjectsProvider(@Nullable EGLContext r3) {
        if (r3 != null) goto L6;
        r3 = EGL14.EGL_NO_CONTEXT;
    L6:
        this.sharedEglContext = r3;
        this.createdEglContexts = new ArrayList();
    }
}
