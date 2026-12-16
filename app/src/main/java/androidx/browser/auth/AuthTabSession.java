package androidx.browser.auth;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.os.IBinder;
import android.support.customtabs.IAuthTabCallback;
import androidx.annotation.RestrictTo;
import androidx.browser.customtabs.ExperimentalPendingSession;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class AuthTabSession {
    private final IAuthTabCallback mCallback;
    private final ComponentName mComponentName;
    private final PendingIntent mId;

    @ExperimentalPendingSession
    public static class PendingSession {
        private final AuthTabCallback mCallback;
        private final Executor mExecutor;
        private final PendingIntent mId;

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public PendingSession(PendingIntent r3, Executor r4, AuthTabCallback r5) {
            this.mId = r3;
            this.mExecutor = r4;
            this.mCallback = r5;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public AuthTabCallback getCallback() {
            return this.mCallback;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public Executor getExecutor() {
            return this.mExecutor;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public PendingIntent getId() {
            return this.mId;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public AuthTabSession(IAuthTabCallback r3, ComponentName r4, PendingIntent r5) {
        this.mCallback = r3;
        this.mComponentName = r4;
        this.mId = r5;
    }

    IBinder getBinder() {
        return this.mCallback.asBinder();
    }

    ComponentName getComponentName() {
        return this.mComponentName;
    }

    PendingIntent getId() {
        return this.mId;
    }
}
