package androidx.test.internal.platform.os;

import android.view.View;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface ControlledLooper {
    public static final ControlledLooper NO_OP_CONTROLLED_LOOPER = null;

    static {
        NO_OP_CONTROLLED_LOOPER = new AnonymousClass1();
    }

    default boolean areDrawCallbacksSupported() {
        return false;
    }

    void drainMainThreadUntilIdle();

    void simulateWindowFocus(View r3);
}
