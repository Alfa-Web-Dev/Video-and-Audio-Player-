package org.chromium.net;

import android.util.Pair;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes7.dex */
public final class Proxy {
    public static final int SCHEME_HTTP = 0;
    public static final int SCHEME_HTTPS = 1;

    @NonNull
    private final HttpConnectCallback mCallback;

    @NonNull
    private final Executor mExecutor;

    @NonNull
    private final String mHost;
    private final int mPort;
    private final int mScheme;

    public static abstract class HttpConnectCallback {
        public static final int RESPONSE_ACTION_CLOSE = 0;
        public static final int RESPONSE_ACTION_PROCEED = 1;

        @Retention(RetentionPolicy.SOURCE)
        public @interface OnResponseReceivedAction {
        }

        public static abstract class Request implements AutoCloseable {
            public Request() {
            }

            @Override // java.lang.AutoCloseable
            public abstract void close();

            public abstract void proceed(@NonNull List<Pair<String, String>> r3);
        }

        public HttpConnectCallback() {
        }

        public abstract void onBeforeRequest(@NonNull Request r3);

        public abstract int onResponseReceived(@NonNull List<Pair<String, String>> r3, int r4);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Scheme {
    }

    private Proxy(int r3, @NonNull String r4, int r5, @NonNull Executor r6, @NonNull HttpConnectCallback r7) {
        if (r3 == 0) goto L10;
        if (r3 == 1) goto L10;
        throw new IllegalArgumentException(String.format("Unknown scheme %s", new Object[]{Integer.valueOf(r3)}));
    L10:
        if (r4.equals("") == true) goto L19;
        if (r5 < 0) goto L17;
        if (r5 > 65535) goto L17;
        this.mScheme = r3;
        this.mHost = r4;
        this.mPort = r5;
        Objects.requireNonNull(r6);
        this.mExecutor = r6;
        Objects.requireNonNull(r7);
        this.mCallback = r7;
        return;
    L17:
        throw new IllegalArgumentException(String.format("port must be within [0, 65535] but it was: %d", new Object[]{Integer.valueOf(r5)}));
    L19:
        throw new IllegalArgumentException("host cannot be an empty string");
    }

    @NonNull
    public static Proxy createHttpProxy(int r6, @NonNull String r7, @IntRange(from = 0, to = 65535) int r8, @NonNull Executor r9, @NonNull HttpConnectCallback r10) {
        return new Proxy(r6, r7, r8, r9, r10);
    }

    @NonNull
    HttpConnectCallback getCallback() {
        return this.mCallback;
    }

    @NonNull
    Executor getExecutor() {
        return this.mExecutor;
    }

    @NonNull
    String getHost() {
        return this.mHost;
    }

    int getPort() {
        return this.mPort;
    }

    int getScheme() {
        return this.mScheme;
    }
}
