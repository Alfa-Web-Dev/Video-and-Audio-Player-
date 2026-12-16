package androidx.transition;

import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.core.util.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public interface TransitionSeekController {
    void addOnProgressChangedListener(@NonNull Consumer<TransitionSeekController> r3);

    void addOnReadyListener(@NonNull Consumer<TransitionSeekController> r3);

    void animateToEnd();

    void animateToStart(@NonNull Runnable r3);

    @FloatRange(from = 0.0d, to = 1.0d)
    float getCurrentFraction();

    @IntRange(from = 0)
    long getCurrentPlayTimeMillis();

    @IntRange(from = 0)
    long getDurationMillis();

    boolean isReady();

    void removeOnProgressChangedListener(@NonNull Consumer<TransitionSeekController> r3);

    void removeOnReadyListener(@NonNull Consumer<TransitionSeekController> r3);

    void setCurrentFraction(@FloatRange(from = 0.0d, to = 1.0d) float r3);

    void setCurrentPlayTimeMillis(@IntRange(from = 0) long r3);
}
