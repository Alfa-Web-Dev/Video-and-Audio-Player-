package androidx.transition;

import android.content.Context;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PathMotion {
    public PathMotion() {
    }

    @NonNull
    public abstract Path getPath(float r3, float r4, float r5, float r6);

    public PathMotion(@NonNull Context r3, @NonNull AttributeSet r4) {
    }
}
