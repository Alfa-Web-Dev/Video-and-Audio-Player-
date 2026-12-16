package com.android.installreferrer.api;

import android.content.Context;
import android.os.RemoteException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public abstract class InstallReferrerClient {

    /* JADX INFO: renamed from: com.android.installreferrer.api.InstallReferrerClient$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private final Context mContext;

        private Builder(Context r3) {
            this.mContext = r3;
        }

        public InstallReferrerClient build() {
            Context r3 = this.mContext;
            if (r3 == null) goto L7;
            return new InstallReferrerClientImpl(r3);
        L7:
            throw new IllegalArgumentException("Please provide a valid Context.");
        }

        /* synthetic */ Builder(Context r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface InstallReferrerResponse {
        public static final int DEVELOPER_ERROR = 3;
        public static final int FEATURE_NOT_SUPPORTED = 2;
        public static final int OK = 0;
        public static final int PERMISSION_ERROR = 4;
        public static final int SERVICE_DISCONNECTED = -1;
        public static final int SERVICE_UNAVAILABLE = 1;
    }

    public InstallReferrerClient() {
    }

    public static Builder newBuilder(Context r3) {
        return new Builder(r3, null);
    }

    public abstract void endConnection();

    public abstract ReferrerDetails getInstallReferrer() throws RemoteException;

    public abstract boolean isReady();

    public abstract void startConnection(InstallReferrerStateListener r3);
}
