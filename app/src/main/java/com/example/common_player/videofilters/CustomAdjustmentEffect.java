package com.example.common_player.videofilters;

import android.content.Context;
import androidx.annotation.OptIn;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.effect.GlEffect;
import androidx.media3.effect.GlShaderProgram;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@OptIn(markerClass = {UnstableApi.class})
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/example/common_player/videofilters/CustomAdjustmentEffect;", "Landroidx/media3/effect/GlEffect;", "Landroid/content/Context;", "context", "", "useHdr", "Landroidx/media3/effect/GlShaderProgram;", "toGlShaderProgram", "(Landroid/content/Context;Z)Landroidx/media3/effect/GlShaderProgram;", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomAdjustmentEffect implements GlEffect {
    @Override // androidx.media3.effect.GlEffect
    public GlShaderProgram toGlShaderProgram(Context r3, boolean r4) {
        Intrinsics.h(r3, "context");
        return new CustomAdjustmentShaderProgram(r3, r4);
    }
}
