package androidx.media3.datasource;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class DataSpec {
    public static final int FLAG_ALLOW_CACHE_FRAGMENTATION = 4;
    public static final int FLAG_ALLOW_GZIP = 1;
    public static final int FLAG_DONT_CACHE_IF_LENGTH_UNKNOWN = 2;
    public static final int FLAG_MIGHT_NOT_USE_FULL_NETWORK_SPEED = 8;
    public static final int HTTP_METHOD_GET = 1;
    public static final int HTTP_METHOD_HEAD = 3;
    public static final int HTTP_METHOD_POST = 2;

    @Deprecated
    public final long absoluteStreamPosition;

    @Nullable
    public final Object customData;
    public final int flags;

    @Nullable
    public final byte[] httpBody;
    public final int httpMethod;
    public final Map<String, String> httpRequestHeaders;

    @Nullable
    public final String key;
    public final long length;
    public final long position;
    public final Uri uri;
    public final long uriPositionOffset;

    /* JADX INFO: renamed from: androidx.media3.datasource.DataSpec$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {

        @Nullable
        private Object customData;
        private int flags;

        @Nullable
        private byte[] httpBody;
        private int httpMethod;
        private Map<String, String> httpRequestHeaders;

        @Nullable
        private String key;
        private long length;
        private long position;

        @Nullable
        private Uri uri;
        private long uriPositionOffset;

        /* synthetic */ Builder(DataSpec r3, AnonymousClass1 r4) {
            this(r3);
        }

        public DataSpec build() {
            Preconditions.u(this.uri, "The uri must be set.");
            return new DataSpec(this.uri, this.uriPositionOffset, this.httpMethod, this.httpBody, this.httpRequestHeaders, this.position, this.length, this.key, this.flags, this.customData, null);
        }

        @CanIgnoreReturnValue
        public Builder setCustomData(@Nullable Object r3) {
            this.customData = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setFlags(int r3) {
            this.flags = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setHttpBody(@Nullable byte[] r3) {
            this.httpBody = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setHttpMethod(int r3) {
            this.httpMethod = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setHttpRequestHeaders(Map<String, String> r3) {
            this.httpRequestHeaders = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setKey(@Nullable String r3) {
            this.key = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setLength(long r3) {
            this.length = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setPosition(long r3) {
            this.position = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setUri(String r3) {
            this.uri = Uri.parse(r3);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setUriPositionOffset(long r3) {
            this.uriPositionOffset = r3;
            return this;
        }

        public Builder() {
            this.httpMethod = 1;
            this.httpRequestHeaders = Collections.EMPTY_MAP;
            this.length = -1;
        }

        @CanIgnoreReturnValue
        public Builder setUri(Uri r3) {
            this.uri = r3;
            return this;
        }

        private Builder(DataSpec r3) {
            this.uri = r3.uri;
            this.uriPositionOffset = r3.uriPositionOffset;
            this.httpMethod = r3.httpMethod;
            this.httpBody = r3.httpBody;
            this.httpRequestHeaders = r3.httpRequestHeaders;
            this.position = r3.position;
            this.length = r3.length;
            this.key = r3.key;
            this.flags = r3.flags;
            this.customData = r3.customData;
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface HttpMethod {
    }

    static {
        MediaLibraryInfo.registerModule("media3.datasource");
    }

    /* synthetic */ DataSpec(Uri r3, long r4, int r5, byte[] r6, Map r7, long r8, long r9, String r11, int r12, Object r13, AnonymousClass1 r14) {
        this(r3, r4, r5, r6, r7, r8, r9, r11, r12, r13);
    }

    public static String getStringForHttpMethod(int r3) {
        if (r3 != 1) goto L5;
        return "GET";
    L5:
        if (r3 != 2) goto L7;
        return "POST";
    L7:
        if (r3 != 3) goto L11;
        return "HEAD";
    L11:
        throw new IllegalStateException();
    }

    public Builder buildUpon() {
        return new Builder(this, null);
    }

    public final String getHttpMethodString() {
        return getStringForHttpMethod(this.httpMethod);
    }

    public boolean isFlagSet(int r3) {
        if ((this.flags & r3) != r3) goto L6;
        return true;
    L6:
        return false;
    }

    public DataSpec subrange(long r6) {
        long r3 = this.length;
        long r4 = -1;
        if (r3 == (-1)) goto L7;
        r4 = r3 - r6;
    L7:
        return subrange(r6, r4);
    }

    public String toString() {
        return "DataSpec[" + getHttpMethodString() + " " + this.uri + ", " + this.position + ", " + this.length + ", " + this.key + ", " + this.flags + "]";
    }

    public DataSpec withAdditionalHeaders(Map<String, String> r15) {
        HashMap r6 = new HashMap(this.httpRequestHeaders);
        r6.putAll(r15);
        return new DataSpec(this.uri, this.uriPositionOffset, this.httpMethod, this.httpBody, r6, this.position, this.length, this.key, this.flags, this.customData);
    }

    public DataSpec withRequestHeaders(Map<String, String> r15) {
        return new DataSpec(this.uri, this.uriPositionOffset, this.httpMethod, this.httpBody, r15, this.position, this.length, this.key, this.flags, this.customData);
    }

    public DataSpec withUri(Uri r15) {
        return new DataSpec(r15, this.uriPositionOffset, this.httpMethod, this.httpBody, this.httpRequestHeaders, this.position, this.length, this.key, this.flags, this.customData);
    }

    public DataSpec(Uri r7) {
        this(r7, 0, -1);
    }

    public DataSpec subrange(long r17, long r19) {
        if (r17 != 0) goto L8;
        if (this.length != r19) goto L8;
        return this;
    L8:
        return new DataSpec(this.uri, this.uriPositionOffset, this.httpMethod, this.httpBody, this.httpRequestHeaders, this.position + r17, r19, this.key, this.flags, this.customData);
    }

    public DataSpec(Uri r8, long r9, long r11) {
        this(r8, r9, r11, null);
    }

    @Deprecated
    public DataSpec(Uri r15, long r16, long r18, @Nullable String r20) {
        this(r15, 0, 1, null, Collections.EMPTY_MAP, r16, r18, r20, 0, null);
    }

    private DataSpec(Uri r15, long r16, int r18, @Nullable byte[] r19, Map<String, String> r20, long r21, long r23, @Nullable String r25, int r26, @Nullable Object r27) {
        byte[] r3 = r19;
        long r7 = r16 + r21;
        boolean r12 = false;
        if (r7 < 0) goto L5;
        boolean r11 = true;
    L6:
        Preconditions.d(r11);
        if (r21 < 0) goto L9;
        boolean r13 = true;
    L10:
        Preconditions.d(r13);
        if (r23 <= 0) goto L13;
    L14:
        r12 = true;
    L15:
        Preconditions.d(r12);
        this.uri = (Uri) Preconditions.t(r15);
        this.uriPositionOffset = r16;
        this.httpMethod = r18;
        if (r3 != null) goto L18;
    L20:
        r3 = null;
    L21:
        this.httpBody = r3;
        this.httpRequestHeaders = Collections.unmodifiableMap(new HashMap(r20));
        this.position = r21;
        this.absoluteStreamPosition = r7;
        this.length = r23;
        this.key = r25;
        this.flags = r26;
        this.customData = r27;
        return;
    L18:
        if (r3.length == 0) goto L20;
    L13:
        if (r23 != (-1)) goto L15;
    L9:
        r13 = false;
        goto L10
    L5:
        r11 = false;
        goto L6
    }
}
