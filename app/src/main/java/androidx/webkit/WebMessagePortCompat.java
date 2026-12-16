package androidx.webkit;

import android.os.Handler;
import android.webkit.WebMessagePort;
import androidx.annotation.AnyThread;
import androidx.annotation.RestrictTo;
import java.lang.reflect.InvocationHandler;

/* JADX INFO: loaded from: classes2.dex */
@AnyThread
public abstract class WebMessagePortCompat {

    public static abstract class WebMessageCallbackCompat {
        public WebMessageCallbackCompat() {
        }

        public void onMessage(WebMessagePortCompat r3, WebMessageCompat r4) {
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public WebMessagePortCompat() {
    }

    public abstract void close();

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public abstract WebMessagePort getFrameworkPort();

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public abstract InvocationHandler getInvocationHandler();

    public abstract void postMessage(WebMessageCompat r3);

    public abstract void setWebMessageCallback(Handler r3, WebMessageCallbackCompat r4);

    public abstract void setWebMessageCallback(WebMessageCallbackCompat r3);
}
