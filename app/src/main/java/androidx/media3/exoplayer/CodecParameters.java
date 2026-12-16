package androidx.media3.exoplayer;

import android.media.MediaFormat;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.media3.common.util.UnstableApi;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class CodecParameters {
    public static final CodecParameters EMPTY = null;
    private final Map<String, Object> params;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.CodecParameters$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private final Map<String, Object> params;

        /* synthetic */ Builder(CodecParameters r3, AnonymousClass1 r4) {
            this(r3);
        }

        public CodecParameters build() {
            return new CodecParameters(this.params, null);
        }

        @CanIgnoreReturnValue
        public Builder remove(String r3) {
            this.params.remove(r3);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setByteBuffer(String r3, @Nullable ByteBuffer r4) {
            if (r4 != null) goto L5;
            this.params.put(r3, null);
            return this;
        L5:
            ByteBuffer r5 = ByteBuffer.allocate(r4.remaining());
            r5.put(r4.duplicate());
            r5.flip();
            this.params.put(r3, r5);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setFloat(String r3, float r4) {
            this.params.put(r3, Float.valueOf(r4));
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setInteger(String r3, int r4) {
            this.params.put(r3, Integer.valueOf(r4));
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setLong(String r3, long r4) {
            this.params.put(r3, Long.valueOf(r4));
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setString(String r3, @Nullable String r4) {
            this.params.put(r3, r4);
            return this;
        }

        public Builder() {
            this.params = new HashMap();
        }

        private Builder(CodecParameters r3) {
            this.params = new HashMap(CodecParameters.access$100(r3));
        }
    }

    static {
        EMPTY = new Builder().build();
    }

    /* synthetic */ CodecParameters(Map r3, AnonymousClass1 r4) {
        this(r3);
    }

    static /* synthetic */ Map access$100(CodecParameters r3) {
        return r3.params;
    }

    @RequiresApi(29)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static Builder createFrom(MediaFormat r4, Set<String> r5) {
        Builder r3 = new Builder();
        Iterator<String> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L23;
        String r7 = r6.next();
        if (r4.containsKey(r7) == false) goto L4;
        int r8 = androidx.media3.common.util.f.a(r4, r7);
        if (r8 != 1) goto L10;
        r3.setInteger(r7, r4.getInteger(r7));
        goto L4
    L10:
        if (r8 != 2) goto L12;
        r3.setLong(r7, r4.getLong(r7));
        goto L4
    L12:
        if (r8 != 3) goto L14;
        r3.setFloat(r7, r4.getFloat(r7));
        goto L4
    L14:
        if (r8 != 4) goto L16;
        r3.setString(r7, r4.getString(r7));
        goto L4
    L16:
        if (r8 != 5) goto L4;
        r3.setByteBuffer(r7, r4.getByteBuffer(r7));
        goto L4
    L23:
        return r3;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void applyTo(MediaFormat r6) {
        Iterator<Map.Entry<String, Object>> r3 = this.params.entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L23;
        Map.Entry<String, Object> r4 = r3.next();
        String r5 = r4.getKey();
        Object r7 = r4.getValue();
        if (r7 == null) goto L7;
        if ((r7 instanceof Integer) == true) goto L10;
        if ((r7 instanceof Long) == true) goto L13;
        if ((r7 instanceof Float) == true) goto L16;
        if ((r7 instanceof String) == true) goto L19;
        if ((r7 instanceof ByteBuffer) == false) goto L4;
        r6.setByteBuffer(r5, (ByteBuffer) r7);
        goto L4
    L19:
        r6.setString(r5, (String) r7);
        goto L4
    L16:
        r6.setFloat(r5, ((Float) r7).floatValue());
        goto L4
    L13:
        r6.setLong(r5, ((Long) r7).longValue());
        goto L4
    L10:
        r6.setInteger(r5, ((Integer) r7).intValue());
        goto L4
    L7:
        r6.setString(r5, null);
        goto L4
    }

    public Builder buildUpon() {
        return new Builder(this, null);
    }

    public boolean equals(@Nullable Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof CodecParameters) == true) goto L10;
        return false;
    L10:
        return this.params.equals(((CodecParameters) r3).params);
    }

    @Nullable
    public Object get(String r3) {
        return this.params.get(r3);
    }

    public int hashCode() {
        return this.params.hashCode();
    }

    public Set<String> keySet() {
        return this.params.keySet();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Bundle toBundle() {
        Bundle r3 = new Bundle();
        Iterator<Map.Entry<String, Object>> r4 = this.params.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L23;
        Map.Entry<String, Object> r5 = r4.next();
        String r6 = r5.getKey();
        Object r7 = r5.getValue();
        if (r7 == null) goto L4;
        if ((r7 instanceof Integer) == true) goto L10;
        if ((r7 instanceof Long) == true) goto L13;
        if ((r7 instanceof Float) == true) goto L16;
        if ((r7 instanceof String) == true) goto L19;
        if ((r7 instanceof ByteBuffer) == false) goto L4;
        ByteBuffer r8 = (ByteBuffer) r7;
        byte[] r9 = new byte[r8.remaining()];
        r8.duplicate().get(r9);
        r3.putByteArray(r6, r9);
        goto L4
    L19:
        r3.putString(r6, (String) r7);
        goto L4
    L16:
        r3.putFloat(r6, ((Float) r7).floatValue());
        goto L4
    L13:
        r3.putLong(r6, ((Long) r7).longValue());
        goto L4
    L10:
        r3.putInt(r6, ((Integer) r7).intValue());
        goto L4
    L23:
        return r3;
    }

    private CodecParameters(Map<String, Object> r3) {
        this.params = Collections.unmodifiableMap(r3);
    }
}
