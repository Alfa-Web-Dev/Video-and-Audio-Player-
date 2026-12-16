package com.rocks.lockscreenwidget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/rocks/lockscreenwidget/RoundRectCornerImageView;", "Landroid/widget/ImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "a", "()V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "", "F", "radius", "Landroid/graphics/Path;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/graphics/Path;", "path", "Landroid/graphics/RectF;", "c", "Landroid/graphics/RectF;", "rect", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"AppCompatCustomView"})
public final class RoundRectCornerImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f61100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Path f61101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RectF f61102c;

    public RoundRectCornerImageView(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        this.f61100a = 12.0f;
        a();
    }

    private final void a() {
        this.f61101b = new Path();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r5) {
        Intrinsics.h(r5, "canvas");
        this.f61102c = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        Path r3 = this.f61101b;
        Intrinsics.e(r3);
        RectF r4 = this.f61102c;
        Intrinsics.e(r4);
        float r6 = this.f61100a;
        r3.addRoundRect(r4, r6, r6, Path.Direction.CW);
        Path r7 = this.f61101b;
        Intrinsics.e(r7);
        r5.clipPath(r7);
        super.onDraw(r5);
    }
}
