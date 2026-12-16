package androidx.javascriptengine;

import android.os.Build;
import android.util.CloseGuard;
import androidx.annotation.RequiresApi;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes.dex */
final class CloseGuardHelper {
    private final CloseGuardImpl mImpl;

    @RequiresApi(30)
    static final class CloseGuardApi30Impl implements CloseGuardImpl {
        private final CloseGuard mPlatformImpl;

        CloseGuardApi30Impl() {
            this.mPlatformImpl = new CloseGuard();
        }

        @Override // androidx.javascriptengine.CloseGuardHelper.CloseGuardImpl
        public void close() {
            this.mPlatformImpl.close();
        }

        @Override // androidx.javascriptengine.CloseGuardHelper.CloseGuardImpl
        public void open(String r3) {
            this.mPlatformImpl.open(r3);
        }

        @Override // androidx.javascriptengine.CloseGuardHelper.CloseGuardImpl
        public void warnIfOpen() {
            this.mPlatformImpl.warnIfOpen();
        }
    }

    private interface CloseGuardImpl {
        void close();

        void open(String r3);

        void warnIfOpen();
    }

    static final class CloseGuardNoOpImpl implements CloseGuardImpl {
        CloseGuardNoOpImpl() {
        }

        @Override // androidx.javascriptengine.CloseGuardHelper.CloseGuardImpl
        public void close() {
        }

        @Override // androidx.javascriptengine.CloseGuardHelper.CloseGuardImpl
        public void open(String r3) {
            Preconditions.checkNotNull(r3, "CloseMethodName must not be null.");
        }

        @Override // androidx.javascriptengine.CloseGuardHelper.CloseGuardImpl
        public void warnIfOpen() {
        }
    }

    private CloseGuardHelper(CloseGuardImpl r3) {
        this.mImpl = r3;
    }

    public static CloseGuardHelper create() {
        if (Build.VERSION.SDK_INT < 30) goto L7;
        return new CloseGuardHelper(new CloseGuardApi30Impl());
    L7:
        return new CloseGuardHelper(new CloseGuardNoOpImpl());
    }

    public void close() {
        this.mImpl.close();
    }

    public void open(String r3) {
        this.mImpl.open(r3);
    }

    public void warnIfOpen() {
        this.mImpl.warnIfOpen();
    }
}
