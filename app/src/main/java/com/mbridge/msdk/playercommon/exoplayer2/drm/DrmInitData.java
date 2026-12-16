package com.mbridge.msdk.playercommon.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = null;
    private int hashCode;
    public final int schemeDataCount;
    private final SchemeData[] schemeDatas;

    @Nullable
    public final String schemeType;

    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = null;
        public final byte[] data;
        private int hashCode;

        @Nullable
        public final String licenseServerUrl;
        public final String mimeType;
        public final boolean requiresSecureDecryption;
        private final UUID uuid;

        static {
            CREATOR = new AnonymousClass1();
        }

        public SchemeData(UUID r3, String r4, byte[] r5) {
            this(r3, r4, r5, false);
        }

        static /* synthetic */ UUID access$000(SchemeData r3) {
            return r3.uuid;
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
            if (Util.areEqual(this.licenseServerUrl, r6.licenseServerUrl) == true) goto L11;
        L17:
            return false;
        L11:
            if (Util.areEqual(this.mimeType, r6.mimeType) == false) goto L17;
            if (Util.areEqual(this.uuid, r6.uuid) == false) goto L17;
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
            r3.writeByte(this.requiresSecureDecryption ? 1 : 0);
        }

        public SchemeData(UUID r7, String r8, byte[] r9, boolean r10) {
            this(r7, null, r8, r9, r10);
        }

        public SchemeData(UUID r3, @Nullable String r4, String r5, byte[] r6, boolean r7) {
            this.uuid = (UUID) Assertions.checkNotNull(r3);
            this.licenseServerUrl = r4;
            this.mimeType = (String) Assertions.checkNotNull(r5);
            this.data = r6;
            this.requiresSecureDecryption = r7;
        }

        SchemeData(Parcel r6) {
            this.uuid = new UUID(r6.readLong(), r6.readLong());
            this.licenseServerUrl = r6.readString();
            this.mimeType = r6.readString();
            this.data = r6.createByteArray();
            if (r6.readByte() == 0) goto L5;
            boolean r7 = true;
        L6:
            this.requiresSecureDecryption = r7;
            return;
        L5:
            r7 = false;
            goto L6
        }
    }

    static {
        CREATOR = new AnonymousClass1();
    }

    public DrmInitData(List<SchemeData> r3) {
        this(null, false, (SchemeData[]) r3.toArray(new SchemeData[r3.size()]));
    }

    private static boolean containsSchemeDataWithUuid(ArrayList<SchemeData> r3, int r4, UUID r5) {
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        if (SchemeData.access$000(r3.get(r6)).equals(r5) == true) goto L6;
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
        if (containsSchemeDataWithUuid(r3, r12, SchemeData.access$000(r15)) == true) goto L21;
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

    public DrmInitData copyWithSchemeType(@Nullable String r4) {
        if (Util.areEqual(this.schemeType, r4) == false) goto L6;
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
        if (Util.areEqual(this.schemeType, r6.schemeType) == false) goto L15;
        if (Arrays.equals(this.schemeDatas, r6.schemeDatas) == false) goto L15;
        return true;
    }

    @Deprecated
    public SchemeData get(UUID r6) {
        SchemeData[] r3 = this.schemeDatas;
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L8;
        SchemeData r7 = r3[r5];
        if (r7.matches(r6) == true) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return r7;
    L8:
        return null;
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.schemeType);
        r3.writeTypedArray(this.schemeDatas, 0);
    }

    public DrmInitData(String r3, List<SchemeData> r4) {
        this(r3, false, (SchemeData[]) r4.toArray(new SchemeData[r4.size()]));
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(SchemeData r3, SchemeData r4) {
        UUID r5 = C.UUID_NIL;
        if (r5.equals(SchemeData.access$000(r3)) == false) goto L11;
        if (r5.equals(SchemeData.access$000(r4)) == false) goto L8;
        return 0;
    L8:
        return 1;
    L11:
        return SchemeData.access$000(r3).compareTo(SchemeData.access$000(r4));
    }

    public DrmInitData(SchemeData... r3) {
        this(null, r3);
    }

    public SchemeData get(int r3) {
        return this.schemeDatas[r3];
    }

    public DrmInitData(@Nullable String r3, SchemeData... r4) {
        this(r3, true, r4);
    }

    private DrmInitData(@Nullable String r3, boolean r4, SchemeData... r5) {
        this.schemeType = r3;
        if (r4 == false) goto L5;
        r5 = (SchemeData[]) r5.clone();
    L5:
        Arrays.sort(r5, this);
        this.schemeDatas = r5;
        this.schemeDataCount = r5.length;
    }

    DrmInitData(Parcel r3) {
        this.schemeType = r3.readString();
        SchemeData[] r4 = (SchemeData[]) r3.createTypedArray(SchemeData.CREATOR);
        this.schemeDatas = r4;
        this.schemeDataCount = r4.length;
    }
}
