package com.example.common_player.videofilters;

import android.content.Context;
import android.opengl.GLES20;
import androidx.annotation.OptIn;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlProgram;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.effect.BaseGlShaderProgram;
import com.malmstein.fenster.hdr.CustomAdjustmentState;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@OptIn(markerClass = {UnstableApi.class})
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/example/common_player/videofilters/CustomAdjustmentShaderProgram;", "Landroidx/media3/effect/BaseGlShaderProgram;", "Landroid/content/Context;", "context", "", "useHdr", "<init>", "(Landroid/content/Context;Z)V", "", "inputWidth", "inputHeight", "Landroidx/media3/common/util/Size;", "configure", "(II)Landroidx/media3/common/util/Size;", "inputTexId", "", "presentationTimeUs", "", "drawFrame", "(IJ)V", "Landroidx/media3/common/util/GlProgram;", "a", "Landroidx/media3/common/util/GlProgram;", "glProgram", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomAdjustmentShaderProgram extends BaseGlShaderProgram {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f30319b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GlProgram f30320a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/example/common_player/videofilters/CustomAdjustmentShaderProgram$Companion;", "", "<init>", "()V", "VERTEX_SHADER_STR", "", "FRAGMENT_SHADER_STR", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f30319b = new Companion(null);
    }

    public CustomAdjustmentShaderProgram(Context r3, boolean r4) {
        Intrinsics.h(r3, "context");
        super(r4, 1);
        GlProgram r5 = new GlProgram("#version 300 es\n            in vec4 aFramePosition;\n            out vec2 vTexSamplingCoord;\n            void main() {\n               gl_Position = aFramePosition;\n               vTexSamplingCoord = vec2((aFramePosition.x + 1.0) * 0.5, (aFramePosition.y + 1.0) * 0.5);\n            }", "#version 300 es\n            precision mediump float;\n            in vec2 vTexSamplingCoord;\n            out vec4 outColor;\n            uniform sampler2D uTexSampler;\n            \n            uniform float uBrightness;\n            uniform float uContrast;\n            uniform float uSaturation;\n            uniform float uTemperature;\n\n            void main() {\n                vec4 texColor = texture(uTexSampler, vTexSamplingCoord);\n                vec3 color = texColor.rgb;\n\n                // 1. Map Brightness (Additive: default 0.0 adds nothing)\n                color = color + uBrightness;\n\n                // 2. Map Contrast (Multiplicative: default 1.0 does nothing)\n                color = (color - 0.5) * uContrast + 0.5;\n\n                // 3. Map Saturation (Mix: default 1.0 does nothing)\n                float luma = dot(color, vec3(0.2126, 0.7152, 0.0722));\n                color = mix(vec3(luma), color, uSaturation);\n\n                // 4. Map Temperature (Additive: already scaled in Activity)\n                color.r = color.r + uTemperature;\n                color.b = color.b - uTemperature;\n\n                outColor = vec4(clamp(color, 0.0, 1.0), texColor.a);\n            }");     // Catch: Exception -> L5
        this.f30320a = r5;     // Catch: Exception -> L5
        r5.setBufferAttribute("aFramePosition", GlUtil.getNormalizedCoordinateBounds(), 4);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        throw new VideoFrameProcessingException(e);
    }

    @Override // androidx.media3.effect.BaseGlShaderProgram
    public Size configure(int r3, int r4) {
        return new Size(r3, r4);
    }

    @Override // androidx.media3.effect.BaseGlShaderProgram
    public void drawFrame(int r3, long r4) {
        this.f30320a.use();     // Catch: Exception -> L4
        this.f30320a.setSamplerTexIdUniform("uTexSampler", r3, 0);     // Catch: Exception -> L4
        GLES20.glTexParameteri(3553, 10242, 33071);     // Catch: Exception -> L4
        GLES20.glTexParameteri(3553, 10243, 33071);     // Catch: Exception -> L4
        GlProgram r5 = this.f30320a;     // Catch: Exception -> L4
        CustomAdjustmentState r6 = CustomAdjustmentState.f50582a;     // Catch: Exception -> L4
        r5.setFloatUniform("uBrightness", r6.a());     // Catch: Exception -> L4
        this.f30320a.setFloatUniform("uContrast", r6.b());     // Catch: Exception -> L4
        this.f30320a.setFloatUniform("uSaturation", r6.c());     // Catch: Exception -> L4
        this.f30320a.setFloatUniform("uTemperature", r6.d());     // Catch: Exception -> L4
        this.f30320a.bindAttributesAndUniforms();     // Catch: Exception -> L4
        GLES20.glDrawArrays(5, 0, 4);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        throw new VideoFrameProcessingException(e);
    }
}
