package org.chromium.net;

import android.annotation.SuppressLint;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BidirectionalStream {

    public static abstract class Builder {
        public static final int STREAM_PRIORITY_HIGHEST = 4;
        public static final int STREAM_PRIORITY_IDLE = 0;
        public static final int STREAM_PRIORITY_LOW = 2;
        public static final int STREAM_PRIORITY_LOWEST = 1;
        public static final int STREAM_PRIORITY_MEDIUM = 3;

        public Builder() {
        }

        public abstract Builder addHeader(String r3, String r4);

        public Builder addRequestAnnotation(Object r3) {
            return this;
        }

        public Builder bindToNetwork(long r3) {
            return this;
        }

        @SuppressLint({"WrongConstant"})
        public abstract BidirectionalStream build();

        public abstract Builder delayRequestHeadersUntilFirstFlush(boolean r3);

        public abstract Builder setHttpMethod(String r3);

        public abstract Builder setPriority(int r3);

        public Builder setTrafficStatsTag(int r3) {
            return this;
        }

        public Builder setTrafficStatsUid(int r3) {
            return this;
        }
    }

    public static abstract class Callback {
        public Callback() {
        }

        public void onCanceled(BidirectionalStream r3, UrlResponseInfo r4) {
        }

        public abstract void onFailed(BidirectionalStream r3, UrlResponseInfo r4, CronetException r5);

        public abstract void onReadCompleted(BidirectionalStream r3, UrlResponseInfo r4, ByteBuffer r5, boolean r6);

        public abstract void onResponseHeadersReceived(BidirectionalStream r3, UrlResponseInfo r4);

        public void onResponseTrailersReceived(BidirectionalStream r3, UrlResponseInfo r4, UrlResponseInfo.HeaderBlock r5) {
        }

        public abstract void onStreamReady(BidirectionalStream r3);

        public abstract void onSucceeded(BidirectionalStream r3, UrlResponseInfo r4);

        public abstract void onWriteCompleted(BidirectionalStream r3, UrlResponseInfo r4, ByteBuffer r5, boolean r6);
    }

    public BidirectionalStream() {
    }

    public abstract void cancel();

    public abstract void flush();

    public abstract boolean isDone();

    public abstract void read(ByteBuffer r3);

    public abstract void start();

    public abstract void write(ByteBuffer r3, boolean r4);
}
