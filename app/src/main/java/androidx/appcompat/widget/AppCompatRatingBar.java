package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatRatingBar extends RatingBar {
    private final AppCompatProgressBarHelper mAppCompatProgressBarHelper;

    public AppCompatRatingBar(@NonNull Context r3) {
        this(r3, null);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int r3, int r4) {
        monitor-enter(this);
        super.onMeasure(r3, r4);     // Catch: Throwable -> L7
        Bitmap r5 = this.mAppCompatProgressBarHelper.getSampleTile();     // Catch: Throwable -> L7
        if (r5 == null) goto L9;
        setMeasuredDimension(View.resolveSizeAndState(r5.getWidth() * getNumStars(), r3, 0), getMeasuredHeight());     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public AppCompatRatingBar(@NonNull Context r3, @Nullable AttributeSet r4) {
        this(r3, r4, R.attr.ratingBarStyle);
    }

    public AppCompatRatingBar(@NonNull Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        ThemeUtils.checkAppCompatTheme(this, getContext());
        AppCompatProgressBarHelper r6 = new AppCompatProgressBarHelper(this);
        this.mAppCompatProgressBarHelper = r6;
        r6.loadFromAttributes(r4, r5);
    }
}
