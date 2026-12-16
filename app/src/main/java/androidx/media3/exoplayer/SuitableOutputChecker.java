package androidx.media3.exoplayer;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.RestrictTo;
import androidx.media3.common.util.Clock;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface SuitableOutputChecker {

    public interface Callback {
        void onSelectedOutputSuitabilityChanged(boolean r3);
    }

    void disable();

    void enable(Callback r3, Context r4, Looper r5, Looper r6, Clock r7);

    boolean isSelectedOutputSuitableForPlayback();
}
