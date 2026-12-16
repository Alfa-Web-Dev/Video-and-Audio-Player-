package org.chromium.net;

import androidx.annotation.RequiresOptIn;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes7.dex */
public abstract class UrlRequest {

    public static abstract class Builder {
        public static final int REQUEST_PRIORITY_HIGHEST = 4;
        public static final int REQUEST_PRIORITY_IDLE = 0;
        public static final int REQUEST_PRIORITY_LOW = 2;
        public static final int REQUEST_PRIORITY_LOWEST = 1;
        public static final int REQUEST_PRIORITY_MEDIUM = 3;

        public Builder() {
        }

        public abstract Builder addHeader(String r3, String r4);

        public Builder addRequestAnnotation(Object r3) {
            return this;
        }

        public abstract Builder allowDirectExecutor();

        public Builder bindToNetwork(long r3) {
            return this;
        }

        public abstract UrlRequest build();

        public abstract Builder disableCache();

        public abstract Builder setHttpMethod(String r3);

        public abstract Builder setPriority(int r3);

        @Experimental
        public Builder setRawCompressionDictionary(byte[] r3, ByteBuffer r4, String r5) {
            return this;
        }

        public Builder setRequestFinishedListener(RequestFinishedInfo.Listener r3) {
            return this;
        }

        public Builder setTrafficStatsTag(int r3) {
            return this;
        }

        public Builder setTrafficStatsUid(int r3) {
            return this;
        }

        public abstract Builder setUploadDataProvider(UploadDataProvider r3, Executor r4);
    }

    public static abstract class Callback {
        public Callback() {
        }

        public void onCanceled(UrlRequest r3, UrlResponseInfo r4) {
        }

        public abstract void onFailed(UrlRequest r3, UrlResponseInfo r4, CronetException r5);

        public abstract void onReadCompleted(UrlRequest r3, UrlResponseInfo r4, ByteBuffer r5) throws Exception;

        public abstract void onRedirectReceived(UrlRequest r3, UrlResponseInfo r4, String r5) throws Exception;

        public abstract void onResponseStarted(UrlRequest r3, UrlResponseInfo r4) throws Exception;

        public abstract void onSucceeded(UrlRequest r3, UrlResponseInfo r4);
    }

    @RequiresOptIn
    public @interface Experimental {
    }

    public static class Status {
        public static final int CONNECTING = 10;
        public static final int DOWNLOADING_PAC_FILE = 5;
        public static final int ESTABLISHING_PROXY_TUNNEL = 8;
        public static final int IDLE = 0;
        public static final int INVALID = -1;
        public static final int READING_RESPONSE = 14;
        public static final int RESOLVING_HOST = 9;
        public static final int RESOLVING_HOST_IN_PAC_FILE = 7;
        public static final int RESOLVING_PROXY_FOR_URL = 6;
        public static final int SENDING_REQUEST = 12;
        public static final int SSL_HANDSHAKE = 11;
        public static final int WAITING_FOR_AVAILABLE_SOCKET = 2;
        public static final int WAITING_FOR_CACHE = 4;
        public static final int WAITING_FOR_DELEGATE = 3;
        public static final int WAITING_FOR_RESPONSE = 13;
        public static final int WAITING_FOR_STALLED_SOCKET_POOL = 1;

        private Status() {
        }
    }

    public static abstract class StatusListener {
        public StatusListener() {
        }

        public abstract void onStatus(int r3);
    }

    public UrlRequest() {
    }

    public abstract void cancel();

    public abstract void followRedirect();

    public abstract void getStatus(StatusListener r3);

    public abstract boolean isDone();

    public abstract void read(ByteBuffer r3);

    public abstract void start();
}
