package androidx.media3.common;

import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import androidx.annotation.IntRange;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface GlObjectsProvider {
    GlTextureInfo createBuffersForTexture(int r3, int r4, int r5) throws GlUtil.GlException;

    EGLContext createEglContext(EGLDisplay r3, @IntRange(from = 2, to = 3) int r4, int[] r5) throws GlUtil.GlException;

    EGLSurface createEglSurface(EGLDisplay r3, Object r4, int r5, boolean r6) throws GlUtil.GlException;

    EGLSurface createFocusedPlaceholderEglSurface(EGLContext r3, EGLDisplay r4) throws GlUtil.GlException;

    void release(EGLDisplay r3) throws GlUtil.GlException;
}
