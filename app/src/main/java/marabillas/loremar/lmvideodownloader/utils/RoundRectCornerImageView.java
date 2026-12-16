package marabillas.loremar.lmvideodownloader.utils;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"AppCompatCustomView"})
public class RoundRectCornerImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f96046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Path f96047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RectF f96048c;

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r5) {
        RectF r3 = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        this.f96048c = r3;
        Path r4 = this.f96047b;
        float r6 = this.f96046a;
        r4.addRoundRect(r3, r6, r6, Path.Direction.CW);
        r5.clipPath(this.f96047b);
        super.onDraw(r5);
    }
}
