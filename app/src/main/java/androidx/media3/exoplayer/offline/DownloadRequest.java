package androidx.media3.exoplayer.offline;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class DownloadRequest implements Parcelable {
    public static final Parcelable.Creator<DownloadRequest> CREATOR = null;

    @Nullable
    public final ByteRange byteRange;

    @Nullable
    public final String customCacheKey;
    public final byte[] data;
    public final String id;

    @Nullable
    public final byte[] keySetId;

    @Nullable
    public final String mimeType;
    public final List<StreamKey> streamKeys;

    @Nullable
    public final TimeRange timeRange;
    public final Uri uri;

    public static class Builder {

        @Nullable
        private ByteRange byteRange;

        @Nullable
        private String customCacheKey;

        @Nullable
        private byte[] data;
        private final String id;

        @Nullable
        private byte[] keySetId;

        @Nullable
        private String mimeType;

        @Nullable
        private List<StreamKey> streamKeys;

        @Nullable
        private TimeRange timeRange;
        private final Uri uri;

        public Builder(String r3, Uri r4) {
            this.id = r3;
            this.uri = r4;
            this.byteRange = null;
            this.timeRange = null;
        }

        public DownloadRequest build() {
            String r3 = this.id;
            Uri r4 = this.uri;
            String r5 = this.mimeType;
            List r6 = this.streamKeys;
            if (r6 != null) goto L7;
            r6 = ImmutableList.F();
        L7:
            return new DownloadRequest(r3, r4, r5, r6, this.keySetId, this.customCacheKey, this.data, this.byteRange, this.timeRange, null);
        }

        @CanIgnoreReturnValue
        public Builder setByteRange(long r3, long r4) {
            this.byteRange = new ByteRange(r3, r4);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setCustomCacheKey(@Nullable String r3) {
            this.customCacheKey = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setData(@Nullable byte[] r3) {
            this.data = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setKeySetId(@Nullable byte[] r3) {
            this.keySetId = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setMimeType(@Nullable String r3) {
            this.mimeType = MimeTypes.normalizeMimeType(r3);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setStreamKeys(@Nullable List<StreamKey> r3) {
            this.streamKeys = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setTimeRange(long r3, long r4) {
            this.timeRange = new TimeRange(r3, r4);
            return this;
        }
    }

    public static final class ByteRange implements Parcelable {
        public static final Parcelable.Creator<ByteRange> CREATOR = null;
        public final long length;
        public final long offset;

        static {
            CREATOR = new AnonymousClass1();
        }

        ByteRange(long r6, long r8) {
            boolean r3 = false;
            if (r6 < 0) goto L5;
            boolean r4 = true;
        L6:
            Preconditions.d(r4);
            if (r8 < 0) goto L9;
        L10:
            r3 = true;
        L11:
            Preconditions.d(r3);
            this.offset = r6;
            this.length = r8;
            return;
        L9:
            if (r8 != (-1)) goto L11;
        L5:
            r4 = false;
            goto L6
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object r7) {
            if ((r7 instanceof ByteRange) == true) goto L5;
            return false;
        L5:
            ByteRange r8 = (ByteRange) r7;
            if (this.offset == r8.offset) goto L8;
        L11:
            return false;
        L8:
            if (this.length != r8.length) goto L11;
            return true;
        }

        public int hashCode() {
            return (((int) this.offset) * 961) + ((int) this.length);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            r3.writeLong(this.offset);
            r3.writeLong(this.length);
        }

        ByteRange(Parcel r5) {
            this(r5.readLong(), r5.readLong());
        }
    }

    public static final class TimeRange implements Parcelable {
        public static final Parcelable.Creator<TimeRange> CREATOR = null;
        public final long durationUs;
        public final long startPositionUs;

        static {
            CREATOR = new AnonymousClass1();
        }

        TimeRange(long r3, long r5) {
            if (r5 < 0) goto L5;
        L8:
            boolean r4 = true;
        L9:
            Preconditions.d(r4);
            this.startPositionUs = r3;
            this.durationUs = r5;
            return;
        L5:
            if (r5 == (-9223372036854775807L)) goto L8;
            r4 = false;
            goto L9
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object r7) {
            if ((r7 instanceof TimeRange) == true) goto L5;
            return false;
        L5:
            TimeRange r8 = (TimeRange) r7;
            if (this.startPositionUs == r8.startPositionUs) goto L8;
        L11:
            return false;
        L8:
            if (this.durationUs != r8.durationUs) goto L11;
            return true;
        }

        public int hashCode() {
            return (((int) this.startPositionUs) * 961) + ((int) this.durationUs);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            r3.writeLong(this.startPositionUs);
            r3.writeLong(this.durationUs);
        }

        TimeRange(Parcel r5) {
            this(r5.readLong(), r5.readLong());
        }
    }

    public static class UnsupportedRequestException extends IOException {
        public UnsupportedRequestException() {
        }
    }

    static {
        CREATOR = new AnonymousClass1();
    }

    /* synthetic */ DownloadRequest(String r3, Uri r4, String r5, List r6, byte[] r7, String r8, byte[] r9, ByteRange r10, TimeRange r11, AnonymousClass1 r12) {
        this(r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    public DownloadRequest copyWithId(String r11) {
        return new DownloadRequest(r11, this.uri, this.mimeType, this.streamKeys, this.keySetId, this.customCacheKey, this.data, this.byteRange, this.timeRange);
    }

    public DownloadRequest copyWithKeySetId(@Nullable byte[] r11) {
        return new DownloadRequest(this.id, this.uri, this.mimeType, this.streamKeys, r11, this.customCacheKey, this.data, this.byteRange, this.timeRange);
    }

    public DownloadRequest copyWithMergedRequest(DownloadRequest r12) {
        Preconditions.d(this.id.equals(r12.id));
        if (this.streamKeys.isEmpty() == false) goto L5;
    L15:
        List r3 = Collections.EMPTY_LIST;
    L14:
        List r5 = r3;
        return new DownloadRequest(this.id, r12.uri, r12.mimeType, r5, r12.keySetId, r12.customCacheKey, r12.data, r12.byteRange, r12.timeRange);
    L5:
        if (r12.streamKeys.isEmpty() == true) goto L15;
        r3 = new ArrayList(this.streamKeys);
        int r4 = 0;
    L9:
        if (r4 >= r12.streamKeys.size()) goto L14;
        StreamKey r6 = r12.streamKeys.get(r4);
        if (r3.contains(r6) == true) goto L13;
        r3.add(r6);
    L13:
        r4 = r4 + 1;
        goto L9
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof DownloadRequest) == true) goto L5;
        return false;
    L5:
        DownloadRequest r5 = (DownloadRequest) r4;
        if (this.id.equals(r5.id) == true) goto L8;
    L25:
        return false;
    L8:
        if (this.uri.equals(r5.uri) == false) goto L25;
        if (Objects.equals(this.mimeType, r5.mimeType) == false) goto L25;
        if (this.streamKeys.equals(r5.streamKeys) == false) goto L25;
        if (Arrays.equals(this.keySetId, r5.keySetId) == false) goto L25;
        if (Objects.equals(this.customCacheKey, r5.customCacheKey) == false) goto L25;
        if (Arrays.equals(this.data, r5.data) == false) goto L25;
        if (Objects.equals(this.byteRange, r5.byteRange) == false) goto L25;
        if (Objects.equals(this.timeRange, r5.timeRange) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r3 = ((this.id.hashCode() * 961) + this.uri.hashCode()) * 31;
        String r4 = this.mimeType;
        int r5 = 0;
        if (r4 == null) goto L5;
        int r6 = r4.hashCode();
    L6:
        int r7 = (((((r3 + r6) * 31) + this.streamKeys.hashCode()) * 31) + Arrays.hashCode(this.keySetId)) * 31;
        String r8 = this.customCacheKey;
        if (r8 == null) goto L9;
        int r9 = r8.hashCode();
    L10:
        int r10 = (((r7 + r9) * 31) + Arrays.hashCode(this.data)) * 31;
        ByteRange r11 = this.byteRange;
        if (r11 == null) goto L13;
        int r12 = r11.hashCode();
    L14:
        int r13 = (r10 + r12) * 31;
        TimeRange r14 = this.timeRange;
        if (r14 == null) goto L18;
        r5 = r14.hashCode();
    L18:
        return r13 + r5;
    L13:
        r12 = 0;
        goto L14
    L9:
        r9 = 0;
        goto L10
    L5:
        r6 = 0;
        goto L6
    }

    public MediaItem toMediaItem() {
        return toMediaItem(new MediaItem.Builder());
    }

    public String toString() {
        return this.mimeType + ":" + this.id;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.id);
        r3.writeString(this.uri.toString());
        r3.writeString(this.mimeType);
        r3.writeInt(this.streamKeys.size());
        int r5 = 0;
    L4:
        if (r5 >= this.streamKeys.size()) goto L6;
        r3.writeParcelable(this.streamKeys.get(r5), 0);
        r5 = r5 + 1;
        goto L4
    L6:
        r3.writeByteArray(this.keySetId);
        r3.writeString(this.customCacheKey);
        r3.writeByteArray(this.data);
        r3.writeParcelable(this.byteRange, 0);
        r3.writeParcelable(this.timeRange, 0);
    }

    private DownloadRequest(String r5, Uri r6, @Nullable String r7, List<StreamKey> r8, @Nullable byte[] r9, @Nullable String r10, @Nullable byte[] r11, @Nullable ByteRange r12, @Nullable TimeRange r13) {
        int r3 = Util.inferContentTypeForUriAndMimeType(r6, r7);
        boolean r4 = true;
        byte[] r14 = null;
        if (r3 != 0) goto L5;
    L9:
        if (r10 == null) goto L12;
        r4 = false;
    L12:
        Preconditions.g(r4, "customCacheKey must be null for type: %s", r3);
        this.byteRange = null;
        this.timeRange = r13;
    L13:
        this.id = r5;
        this.uri = r6;
        this.mimeType = r7;
        ArrayList r15 = new ArrayList(r8);
        Collections.sort(r15);
        this.streamKeys = Collections.unmodifiableList(r15);
        if (r9 == null) goto L16;
        r14 = Arrays.copyOf(r9, r9.length);
    L16:
        this.keySetId = r14;
        this.customCacheKey = r10;
        if (r11 == null) goto L19;
        byte[] r16 = Arrays.copyOf(r11, r11.length);
    L20:
        this.data = r16;
        return;
    L19:
        r16 = Util.EMPTY_BYTE_ARRAY;
        goto L20
    L5:
        if (r3 == 2) goto L9;
        if (r3 == 1) goto L9;
        this.byteRange = r12;
        this.timeRange = null;
        goto L13
    }

    public MediaItem toMediaItem(MediaItem.Builder r3) {
        return r3.setMediaId(this.id).setUri(this.uri).setCustomCacheKey(this.customCacheKey).setMimeType(this.mimeType).setStreamKeys(this.streamKeys).build();
    }

    DownloadRequest(Parcel r5) {
        this.id = (String) Util.castNonNull(r5.readString());
        this.uri = Uri.parse((String) Util.castNonNull(r5.readString()));
        this.mimeType = r5.readString();
        int r3 = r5.readInt();
        ArrayList r4 = new ArrayList(r3);
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        r4.add((StreamKey) r5.readParcelable(StreamKey.class.getClassLoader()));
        r6 = r6 + 1;
        goto L3
    L5:
        this.streamKeys = Collections.unmodifiableList(r4);
        this.keySetId = r5.createByteArray();
        this.customCacheKey = r5.readString();
        this.data = (byte[]) Util.castNonNull(r5.createByteArray());
        this.byteRange = (ByteRange) r5.readParcelable(ByteRange.class.getClassLoader());
        this.timeRange = (TimeRange) r5.readParcelable(TimeRange.class.getClassLoader());
    }
}
