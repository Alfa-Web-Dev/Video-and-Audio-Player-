package androidx.media3.exoplayer.drm;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.source.LoadEventInfo;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface MediaDrmCallback {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.MediaDrmCallback$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Response {
        public final byte[] data;

        @Nullable
        public final LoadEventInfo loadEventInfo;

        public static final class Builder {
            private final byte[] data;

            @Nullable
            private LoadEventInfo loadEventInfo;

            public Builder(byte[] r3) {
                this.data = r3;
            }

            static /* synthetic */ byte[] access$100(Builder r3) {
                return r3.data;
            }

            static /* synthetic */ LoadEventInfo access$200(Builder r3) {
                return r3.loadEventInfo;
            }

            public Response build() {
                return new Response(this, null);
            }

            @CanIgnoreReturnValue
            public Builder setLoadEventInfo(LoadEventInfo r3) {
                this.loadEventInfo = r3;
                return this;
            }
        }

        /* synthetic */ Response(Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        public Response(byte[] r3) {
            this.data = r3;
            this.loadEventInfo = null;
        }

        private Response(Builder r3) {
            this.data = Builder.access$100(r3);
            this.loadEventInfo = Builder.access$200(r3);
        }
    }

    Response executeKeyRequest(UUID r3, ExoMediaDrm.KeyRequest r4) throws MediaDrmCallbackException;

    Response executeProvisionRequest(UUID r3, ExoMediaDrm.ProvisionRequest r4) throws MediaDrmCallbackException;
}
