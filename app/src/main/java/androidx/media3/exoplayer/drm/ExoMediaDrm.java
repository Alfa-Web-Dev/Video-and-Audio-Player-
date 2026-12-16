package androidx.media3.exoplayer.drm;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.os.PersistableBundle;
import androidx.annotation.Nullable;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.CryptoConfig;
import androidx.media3.exoplayer.analytics.PlayerId;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface ExoMediaDrm {

    @UnstableApi
    public static final int EVENT_KEY_EXPIRED = 3;

    @UnstableApi
    public static final int EVENT_KEY_REQUIRED = 2;

    @UnstableApi
    public static final int EVENT_PROVISION_REQUIRED = 1;

    @UnstableApi
    public static final int KEY_TYPE_OFFLINE = 2;

    @UnstableApi
    public static final int KEY_TYPE_RELEASE = 3;

    @UnstableApi
    public static final int KEY_TYPE_STREAMING = 1;

    public static final class AppManagedProvider implements Provider {
        private final ExoMediaDrm exoMediaDrm;

        public AppManagedProvider(ExoMediaDrm r3) {
            this.exoMediaDrm = r3;
        }

        @Override // androidx.media3.exoplayer.drm.ExoMediaDrm.Provider
        public ExoMediaDrm acquireExoMediaDrm(UUID r3) {
            this.exoMediaDrm.acquire();
            return this.exoMediaDrm;
        }
    }

    public static final class KeyRequest {
        public static final int REQUEST_TYPE_INITIAL = 0;
        public static final int REQUEST_TYPE_NONE = 3;
        public static final int REQUEST_TYPE_RELEASE = 2;
        public static final int REQUEST_TYPE_RENEWAL = 1;
        public static final int REQUEST_TYPE_UNKNOWN = Integer.MIN_VALUE;
        public static final int REQUEST_TYPE_UPDATE = 4;
        private final byte[] data;
        private final String licenseServerUrl;
        private final int requestType;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface RequestType {
        }

        public KeyRequest(byte[] r3, String r4) {
            this(r3, r4, Integer.MIN_VALUE);
        }

        public byte[] getData() {
            return this.data;
        }

        public String getLicenseServerUrl() {
            return this.licenseServerUrl;
        }

        public int getRequestType() {
            return this.requestType;
        }

        public KeyRequest(byte[] r3, String r4, int r5) {
            this.data = r3;
            this.licenseServerUrl = r4;
            this.requestType = r5;
        }
    }

    public static final class KeyStatus {
        private final byte[] keyId;
        private final int statusCode;

        public KeyStatus(int r3, byte[] r4) {
            this.statusCode = r3;
            this.keyId = r4;
        }

        public byte[] getKeyId() {
            return this.keyId;
        }

        public int getStatusCode() {
            return this.statusCode;
        }
    }

    public interface OnEventListener {
        void onEvent(ExoMediaDrm r3, @Nullable byte[] r4, int r5, int r6, @Nullable byte[] r7);
    }

    public interface OnExpirationUpdateListener {
        void onExpirationUpdate(ExoMediaDrm r3, byte[] r4, long r5);
    }

    public interface OnKeyStatusChangeListener {
        void onKeyStatusChange(ExoMediaDrm r3, byte[] r4, List<KeyStatus> r5, boolean r6);
    }

    public interface Provider {
        ExoMediaDrm acquireExoMediaDrm(UUID r3);
    }

    public static final class ProvisionRequest {
        private final byte[] data;
        private final String defaultUrl;

        public ProvisionRequest(byte[] r3, String r4) {
            this.data = r3;
            this.defaultUrl = r4;
        }

        public byte[] getData() {
            return this.data;
        }

        public String getDefaultUrl() {
            return this.defaultUrl;
        }
    }

    void acquire();

    void closeSession(byte[] r3);

    CryptoConfig createCryptoConfig(byte[] r3) throws MediaCryptoException;

    int getCryptoType();

    KeyRequest getKeyRequest(byte[] r3, @Nullable List<DrmInitData.SchemeData> r4, int r5, @Nullable HashMap<String, String> r6) throws NotProvisionedException;

    @Nullable
    PersistableBundle getMetrics();

    default List<byte[]> getOfflineLicenseKeySetIds() {
        throw new UnsupportedOperationException();
    }

    byte[] getPropertyByteArray(String r3);

    String getPropertyString(String r3);

    ProvisionRequest getProvisionRequest();

    byte[] openSession() throws MediaDrmException;

    @Nullable
    byte[] provideKeyResponse(byte[] r3, byte[] r4) throws NotProvisionedException, DeniedByServerException;

    void provideProvisionResponse(byte[] r3) throws DeniedByServerException;

    Map<String, String> queryKeyStatus(byte[] r3);

    void release();

    default void removeOfflineLicense(byte[] r3) {
        throw new UnsupportedOperationException();
    }

    boolean requiresSecureDecoder(byte[] r3, String r4);

    void restoreKeys(byte[] r3, byte[] r4);

    void setOnEventListener(@Nullable OnEventListener r3);

    void setOnExpirationUpdateListener(@Nullable OnExpirationUpdateListener r3);

    void setOnKeyStatusChangeListener(@Nullable OnKeyStatusChangeListener r3);

    default void setPlayerIdForSession(byte[] r3, PlayerId r4) {
    }

    void setPropertyByteArray(String r3, byte[] r4);

    void setPropertyString(String r3, String r4);
}
