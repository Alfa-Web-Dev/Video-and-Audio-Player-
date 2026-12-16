package androidx.biometric;

import android.os.CancellationSignal;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes.dex */
class CancellationSignalProvider {
    private static final String TAG = "CancelSignalProvider";

    @Nullable
    private CancellationSignal mBiometricCancellationSignal;

    @Nullable
    private androidx.core.os.CancellationSignal mFingerprintCancellationSignal;
    private final Injector mInjector;

    @RequiresApi(16)
    private static class Api16Impl {
        private Api16Impl() {
        }

        static void cancel(CancellationSignal r3) {
            r3.cancel();
        }

        static CancellationSignal create() {
            return new CancellationSignal();
        }
    }

    @VisibleForTesting
    interface Injector {
        @NonNull
        @RequiresApi(16)
        CancellationSignal getBiometricCancellationSignal();

        @NonNull
        androidx.core.os.CancellationSignal getFingerprintCancellationSignal();
    }

    CancellationSignalProvider() {
        this.mInjector = new AnonymousClass1(this);
    }

    void cancel() {
        CancellationSignal r3 = this.mBiometricCancellationSignal;
        if (r3 != null) goto L19;
    L9:
        androidx.core.os.CancellationSignal r4 = this.mFingerprintCancellationSignal;
        if (r4 == null) goto L21;
        r4.cancel();     // Catch: NullPointerException -> L13
    L15:
        this.mFingerprintCancellationSignal = null;
        return;
    L13:
        e = move-exception;
        Log.e(TAG, "Got NPE while canceling fingerprint authentication.", e);
        goto L15
    L21:
        return;
    L19:
        Api16Impl.cancel(r3);     // Catch: NullPointerException -> L6
    L8:
        this.mBiometricCancellationSignal = null;
    L6:
        e = move-exception;
        Log.e(TAG, "Got NPE while canceling biometric authentication.", e);
        goto L8
    }

    @NonNull
    @RequiresApi(16)
    CancellationSignal getBiometricCancellationSignal() {
        if (this.mBiometricCancellationSignal != null) goto L6;
        this.mBiometricCancellationSignal = this.mInjector.getBiometricCancellationSignal();
    L6:
        return this.mBiometricCancellationSignal;
    }

    @NonNull
    androidx.core.os.CancellationSignal getFingerprintCancellationSignal() {
        if (this.mFingerprintCancellationSignal != null) goto L6;
        this.mFingerprintCancellationSignal = this.mInjector.getFingerprintCancellationSignal();
    L6:
        return this.mFingerprintCancellationSignal;
    }

    @VisibleForTesting
    CancellationSignalProvider(Injector r3) {
        this.mInjector = r3;
    }
}
