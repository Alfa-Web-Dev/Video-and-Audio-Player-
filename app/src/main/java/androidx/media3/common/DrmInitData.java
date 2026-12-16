package androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = null;
    private int hashCode;
    public final int schemeDataCount;
    private final SchemeData[] schemeDatas;

    @Nullable
    public final String schemeType;

    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = null;

        @Nullable
        public final byte[] data;
        private int hashCode;

        @Nullable
        public final String licenseServerUrl;
        public final String mimeType;
        public final UUID uuid;

        static {
            CREATOR = new AnonymousClass1();
        }

        public SchemeData(UUID r3, String r4, @Nullable byte[] r5) {
            this(r3, null, r4, r5);
        }

        public boolean canReplace(SchemeData r3) {
            if (hasData() == true) goto L5;
            return false;
        L5:
            if (r3.hasData() == false) goto L7;
            return false;
        L7:
            if (matches(r3.uuid) == false) goto L13;
            return true;
        L13:
            return false;
        }

        @CheckResult
        public SchemeData copyWithData(@Nullable byte[] r5) {
            return new SchemeData(this.uuid, this.licenseServerUrl, this.mimeType, r5);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object r5) {
            if ((r5 instanceof SchemeData) == true) goto L6;
            return false;
        L6:
            if (r5 != this) goto L8;
            return true;
        L8:
            SchemeData r6 = (SchemeData) r5;
            if (Objects.equals(this.licenseServerUrl, r6.licenseServerUrl) == true) goto L11;
        L17:
            return false;
        L11:
            if (Objects.equals(this.mimeType, r6.mimeType) == false) goto L17;
            if (Objects.equals(this.uuid, r6.uuid) == false) goto L17;
            if (Arrays.equals(this.data, r6.data) == false) goto L17;
            return true;
        }

        public boolean hasData() {
            if (this.data == null) goto L6;
            return true;
        L6:
            return false;
        }

        public int hashCode() {
            if (this.hashCode != 0) goto L10;
            int r3 = this.uuid.hashCode() * 31;
            String r4 = this.licenseServerUrl;
            if (r4 != null) goto L7;
            int r5 = 0;
        L8:
            this.hashCode = ((((r3 + r5) * 31) + this.mimeType.hashCode()) * 31) + Arrays.hashCode(this.data);
            goto L10
        L7:
            r5 = r4.hashCode();
        L10:
            return this.hashCode;
        }

        public boolean matches(UUID r3) {
            if (C.UUID_NIL.equals(this.uuid) == false) goto L5;
            return true;
        L5:
            if (r3.equals(this.uuid) == true) goto L11;
            return false;
        L11:
            return true;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            r3.writeLong(this.uuid.getMostSignificantBits());
            r3.writeLong(this.uuid.getLeastSignificantBits());
            r3.writeString(this.licenseServerUrl);
            r3.writeString(this.mimeType);
            r3.writeByteArray(this.data);
        }

        public SchemeData(UUID r3, @Nullable String r4, String r5, @Nullable byte[] r6) {
            this.uuid = (UUID) Preconditions.t(r3);
            this.licenseServerUrl = r4;
            this.mimeType = MimeTypes.normalizeMimeType((String) Preconditions.t(r5));
            this.data = r6;
        }

        SchemeData(Parcel r6) {
            this.uuid = new UUID(r6.readLong(), r6.readLong());
            this.licenseServerUrl = r6.readString();
            this.mimeType = (String) Util.castNonNull(r6.readString());
            this.data = r6.createByteArray();
        }
    }

    static {
        CREATOR = new AnonymousClass1();
    }

    public DrmInitData(List<SchemeData> r3) {
        this(null, false, (SchemeData[]) r3.toArray(new SchemeData[0]));
    }

    private static boolean containsSchemeDataWithUuid(ArrayList<SchemeData> r3, int r4, UUID r5) {
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        if (r3.get(r6).uuid.equals(r5) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    @Nullable
    public static DrmInitData createSessionCreationData(@Nullable DrmInitData r8, @Nullable DrmInitData r9) {
        ArrayList r3 = new ArrayList();
        int r4 = 0;
        if (r8 == null) goto L10;
        String r5 = r8.schemeType;
        SchemeData[] r10 = r8.schemeDatas;
        int r6 = r10.length;
        int r7 = 0;
    L5:
        if (r7 >= r6) goto L11;
        SchemeData r11 = r10[r7];
        if (r11.hasData() == false) goto L9;
        r3.add(r11);
    L9:
        r7 = r7 + 1;
    L11:
        if (r9 == null) goto L23;
        if (r5 != null) goto L14;
        r5 = r9.schemeType;
    L14:
        int r12 = r3.size();
        SchemeData[] r13 = r9.schemeDatas;
        int r14 = r13.length;
    L15:
        if (r4 >= r14) goto L23;
        SchemeData r15 = r13[r4];
        if (r15.hasData() == false) goto L21;
        if (containsSchemeDataWithUuid(r3, r12, r15.uuid) == true) goto L21;
        r3.add(r15);
    L21:
        r4 = r4 + 1;
    L23:
        if (r3.isEmpty() == false) goto L26;
        return null;
    L26:
        return new DrmInitData(r5, r3);
    L10:
        r5 = null;
        goto L11
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(SchemeData r3, SchemeData r4) {
        return compare2(r3, r4);
    }

    @CheckResult
    public DrmInitData copyWithSchemeType(@Nullable String r4) {
        if (Objects.equals(this.schemeType, r4) == false) goto L6;
        return this;
    L6:
        return new DrmInitData(r4, false, this.schemeDatas);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (DrmInitData.class != r5.getClass()) goto L15;
        DrmInitData r6 = (DrmInitData) r5;
        if (Objects.equals(this.schemeType, r6.schemeType) == false) goto L15;
        if (Arrays.equals(this.schemeDatas, r6.schemeDatas) == false) goto L15;
        return true;
    }

    public SchemeData get(int r3) {
        return this.schemeDatas[r3];
    }

    public int hashCode() {
        if (this.hashCode != 0) goto L10;
        String r3 = this.schemeType;
        if (r3 != null) goto L7;
        int r4 = 0;
    L8:
        this.hashCode = (r4 * 31) + Arrays.hashCode(this.schemeDatas);
        goto L10
    L7:
        r4 = r3.hashCode();
    L10:
        return this.hashCode;
    }

    public DrmInitData merge(DrmInitData r3) {
        String r4 = this.schemeType;
        if (r4 == null) goto L10;
        String r5 = r3.schemeType;
        if (r5 == null) goto L10;
        if (TextUtils.equals(r4, r5) == true) goto L10;
        boolean r6 = false;
    L11:
        Preconditions.z(r6);
        String r7 = this.schemeType;
        if (r7 != null) goto L16;
        r7 = r3.schemeType;
    L16:
        return new DrmInitData(r7, (SchemeData[]) Util.nullSafeArrayConcatenation(this.schemeDatas, r3.schemeDatas));
    L10:
        r6 = true;
        goto L11
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.schemeType);
        r3.writeTypedArray(this.schemeDatas, 0);
    }

    public DrmInitData(@Nullable String r3, List<SchemeData> r4) {
        this(r3, false, (SchemeData[]) r4.toArray(new SchemeData[0]));
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(SchemeData r3, SchemeData r4) {
        UUID r5 = C.UUID_NIL;
        if (r5.equals(r3.uuid) == false) goto L11;
        if (r5.equals(r4.uuid) == false) goto L8;
        return 0;
    L8:
        return 1;
    L11:
        return r3.uuid.compareTo(r4.uuid);
    }

    public DrmInitData(SchemeData... r3) {
        this(null, r3);
    }

    public DrmInitData(@Nullable String r3, SchemeData... r4) {
        this(r3, true, r4);
    }

    private DrmInitData(@Nullable String r3, boolean r4, SchemeData... r5) {
        this.schemeType = r3;
        if (r4 == false) goto L5;
        r5 = (SchemeData[]) r5.clone();
    L5:
        this.schemeDatas = r5;
        this.schemeDataCount = r5.length;
        Arrays.sort(r5, this);
    }

    DrmInitData(Parcel r3) {
        this.schemeType = r3.readString();
        SchemeData[] r4 = (SchemeData[]) Util.castNonNull((SchemeData[]) r3.createTypedArray(SchemeData.CREATOR));
        this.schemeDatas = r4;
        this.schemeDataCount = r4.length;
    }
}
