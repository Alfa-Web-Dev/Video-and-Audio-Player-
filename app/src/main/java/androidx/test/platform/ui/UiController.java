package androidx.test.platform.ui;

import android.view.KeyEvent;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes2.dex */
public interface UiController {
    boolean injectKeyEvent(KeyEvent r3) throws InjectEventSecurityException;

    boolean injectMotionEvent(MotionEvent r3) throws InjectEventSecurityException;

    boolean injectString(String r3) throws InjectEventSecurityException;

    void loopMainThreadForAtLeast(long r3);

    void loopMainThreadUntilIdle();
}
