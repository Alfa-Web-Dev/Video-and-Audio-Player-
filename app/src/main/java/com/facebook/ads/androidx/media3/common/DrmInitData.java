package com.facebook.ads.androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.AbstractC1062Ln;
import com.facebook.ads.redexgen.X.KN;
import com.facebook.ads.redexgen.X.KT;
import com.facebook.ads.redexgen.X.KU;
import com.facebook.ads.redexgen.X.N1;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = null;
    public int A00;
    public final int A01;
    public final String A02;

    @MetaExoPlayerCustomization
    public final SchemeData[] A03;

    public static final class SchemeData implements Parcelable {
        public static String[] A05;
        public static final Parcelable.Creator<SchemeData> CREATOR = null;
        public int A00;
        public final String A01;
        public final String A02;
        public final UUID A03;
        public final byte[] A04;

        static {
            A05 = new String[]{"oAeTEtAlyOup82kPMjCYy1oN1eNrefs", "QGGjAQe4Z8olu0cK5dOrsz8HTXnFZt8z", "u7yWEKrQ4besBW1akJBVvOd3m0RM11Y2", "mody2ULE", "jJZkWtj0BLVOZjPweF7bXhvdfUcsBGoO", "RBKqD8N9vp5NXHJGFGOpqbqufiZtAmHe", "57g0LXZV4yahChJV2Cc4Y1iuA02OcqCN", "qSKdrSyp7RZs"};
            CREATOR = new KU();
        }

        public SchemeData(Parcel r6) {
            this.A03 = new UUID(r6.readLong(), r6.readLong());
            this.A01 = r6.readString();
            this.A02 = (String) N1.A0f(r6.readString());
            this.A04 = r6.createByteArray();
        }

        public SchemeData(UUID r3, String r4, String r5, byte[] r6) {
            this.A03 = (UUID) AbstractC1062Ln.A01(r3);
            this.A01 = r4;
            this.A02 = (String) AbstractC1062Ln.A01(r5);
            this.A04 = r6;
        }

        public SchemeData(UUID r3, String r4, byte[] r5) {
            this(r3, null, r4, r5);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object r6) {
            if ((r6 instanceof SchemeData) == true) goto L6;
            return false;
        L6:
            if (r6 != this) goto L8;
            return true;
        L8:
            SchemeData r7 = (SchemeData) r6;
            if (N1.A1E(this.A01, r7.A01) == false) goto L25;
            boolean r3 = N1.A1E(this.A02, r7.A02);
            if (A05[5].charAt(14) != 'J') goto L13;
            String[] r4 = A05;
            r4[2] = "nwzcIeoHX5G1x91stdhKFsj670J8g56s";
            r4[6] = "bs6fqAatAEid7ZT4S3XpFwQ770ggyBjp";
            if (r3 == true) goto L17;
            return false;
        L17:
            if (N1.A1E(this.A03, r7.A03) == false) goto L27;
            byte[] r5 = this.A04;
            if (A05[1].charAt(13) != '0') goto L13;
            A05[5] = "kP6BuVeT4sNageJ64kijP1V3zOkf5MC7";
            if (Arrays.equals(r5, r7.A04) == false) goto L28;
            return true;
        L28:
            return false;
        L27:
            return false;
        L13:
            throw new RuntimeException();
        L25:
            return false;
        }

        public final int hashCode() {
            if (this.A00 != 0) goto L9;
            int result = this.A03.hashCode();
            int r3 = result * 31;
            if (this.A01 != null) goto L10;
            int result2 = 0;
        L7:
            int result3 = (((r3 + result2) * 31) + this.A02.hashCode()) * 31;
            int result4 = Arrays.hashCode(this.A04);
            this.A00 = result3 + result4;
            goto L9
        L10:
            result2 = this.A01.hashCode();
        L9:
            return this.A00;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel r3, int r4) {
            r3.writeLong(this.A03.getMostSignificantBits());
            r3.writeLong(this.A03.getLeastSignificantBits());
            r3.writeString(this.A01);
            r3.writeString(this.A02);
            r3.writeByteArray(this.A04);
        }
    }

    static {
        CREATOR = new KT();
    }

    public DrmInitData(Parcel r3) {
        this.A02 = r3.readString();
        this.A03 = (SchemeData[]) N1.A0f((SchemeData[]) r3.createTypedArray(SchemeData.CREATOR));
        this.A01 = this.A03.length;
    }

    public DrmInitData(String r3, boolean r4, SchemeData... r5) {
        this.A02 = r3;
        if (r4 == false) goto L5;
        r5 = (SchemeData[]) r5.clone();
    L5:
        this.A03 = r5;
        this.A01 = r5.length;
        Arrays.sort(this.A03, this);
    }

    public DrmInitData(String r3, SchemeData... r4) {
        this(r3, true, r4);
    }

    public DrmInitData(List<SchemeData> schemeDatas) {
        this(null, false, (SchemeData[]) schemeDatas.toArray(new SchemeData[0]));
    }

    public DrmInitData(SchemeData... r3) {
        this(null, r3);
    }

    private final int A00(SchemeData r3, SchemeData r4) {
        if (KN.A03.equals(r3.A03) == false) goto L11;
        if (KN.A03.equals(r4.A03) == false) goto L8;
        return 0;
    L8:
        return 1;
    L11:
        return r3.A03.compareTo(r4.A03);
    }

    public final DrmInitData A01(String r4) {
        if (N1.A1E(this.A02, r4) == false) goto L6;
        return this;
    L6:
        return new DrmInitData(r4, false, this.A03);
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(SchemeData r3, SchemeData r4) {
        return A00(r3, r4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L9;
        DrmInitData r6 = (DrmInitData) r5;
        if (N1.A1E(this.A02, r6.A02) == true) goto L13;
    L15:
        return false;
    L13:
        if (Arrays.equals(this.A03, r6.A03) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        if (this.A00 != 0) goto L9;
        if (this.A02 != null) goto L10;
        int result = 0;
    L7:
        int r3 = result * 31;
        int result2 = Arrays.hashCode(this.A03);
        this.A00 = r3 + result2;
        goto L9
    L10:
        result = this.A02.hashCode();
    L9:
        return this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.A02);
        r3.writeTypedArray(this.A03, 0);
    }
}
