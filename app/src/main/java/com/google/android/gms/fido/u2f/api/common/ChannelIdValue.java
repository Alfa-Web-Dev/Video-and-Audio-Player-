package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "ChannelIdValueCreator")
@SafeParcelable.Reserved({1})
@Deprecated
public class ChannelIdValue extends AbstractSafeParcelable {

    @NonNull
    public static final ChannelIdValue ABSENT = null;

    @NonNull
    public static final Parcelable.Creator<ChannelIdValue> CREATOR = null;

    @NonNull
    public static final ChannelIdValue UNAVAILABLE = null;

    @NonNull
    public static final ChannelIdValue UNUSED = null;

    @SafeParcelable.Field(getter = "getTypeAsInt", id = 2, type = "int")
    private final ChannelIdValueType zza;

    @SafeParcelable.Field(getter = "getStringValue", id = 3)
    private final String zzb;

    @SafeParcelable.Field(getter = "getObjectValueAsString", id = 4)
    private final String zzc;

    public static final enum ChannelIdValueType extends Enum<ChannelIdValueType> implements Parcelable {

        @NonNull
        public static final ChannelIdValueType ABSENT = null;

        @NonNull
        public static final Parcelable.Creator<ChannelIdValueType> CREATOR = null;

        @NonNull
        public static final ChannelIdValueType OBJECT = null;

        @NonNull
        public static final ChannelIdValueType STRING = null;
        private static final /* synthetic */ ChannelIdValueType[] zza = null;
        private final int zzb;

        static {
            ChannelIdValueType r3 = new ChannelIdValueType("ABSENT", 0, 0);
            ABSENT = r3;
            ChannelIdValueType r4 = new ChannelIdValueType("STRING", 1, 1);
            STRING = r4;
            ChannelIdValueType r5 = new ChannelIdValueType("OBJECT", 2, 2);
            OBJECT = r5;
            zza = new ChannelIdValueType[]{r3, r4, r5};
            CREATOR = new zza();
        }

        private ChannelIdValueType(String r3, int r4, int r5) {
            super(r3, r4);
            this.zzb = r5;
        }

        @NonNull
        public static ChannelIdValueType valueOf(@NonNull String r3) {
            return (ChannelIdValueType) Enum.valueOf(ChannelIdValueType.class, r3);
        }

        @NonNull
        public static ChannelIdValueType[] values() {
            return (ChannelIdValueType[]) zza.clone();
        }

        static /* bridge */ /* synthetic */ int zza(ChannelIdValueType r3) {
            return r3.zzb;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel r3, int r4) {
            r3.writeInt(this.zzb);
        }
    }

    public static class UnsupportedChannelIdValueTypeException extends Exception {
        public UnsupportedChannelIdValueTypeException(int r3) {
            super(String.format("ChannelIdValueType %s not supported", new Object[]{Integer.valueOf(r3)}));
        }
    }

    static {
        CREATOR = new zzb();
        ABSENT = new ChannelIdValue();
        UNAVAILABLE = new ChannelIdValue("unavailable");
        UNUSED = new ChannelIdValue("unused");
    }

    private ChannelIdValue() {
        this.zza = ChannelIdValueType.ABSENT;
        this.zzc = null;
        this.zzb = null;
    }

    @NonNull
    public static ChannelIdValueType toChannelIdValueType(int r5) throws UnsupportedChannelIdValueTypeException {
        ChannelIdValueType[] r3 = ChannelIdValueType.values();
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        ChannelIdValueType r7 = r3[r6];
        if (r5 == ChannelIdValueType.zza(r7)) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L9:
        throw new UnsupportedChannelIdValueTypeException(r5);
    }

    public boolean equals(@NonNull Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelIdValue) == true) goto L8;
        return false;
    L8:
        ChannelIdValue r6 = (ChannelIdValue) r5;
        if (this.zza.equals(r6.zza) == true) goto L11;
        return false;
    L11:
        int r3 = this.zza.ordinal();
        if (r3 == 0) goto L21;
        if (r3 == 1) goto L20;
        if (r3 == 2) goto L18;
        return false;
    L18:
        return this.zzc.equals(r6.zzc);
    L20:
        return this.zzb.equals(r6.zzb);
    L21:
        return true;
    }

    @NonNull
    public JSONObject getObjectValue() {
        if (this.zzc != null) goto L11;
        return null;
    L11:
        return new JSONObject(this.zzc);
    L8:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @NonNull
    public String getObjectValueAsString() {
        return this.zzc;
    }

    @NonNull
    public String getStringValue() {
        return this.zzb;
    }

    @NonNull
    public ChannelIdValueType getType() {
        return this.zza;
    }

    public int getTypeAsInt() {
        return ChannelIdValueType.zza(this.zza);
    }

    public int hashCode() {
        int r3 = this.zza.hashCode() + 31;
        int r4 = this.zza.ordinal();
        if (r4 != 1) goto L5;
        int r5 = r3 * 31;
        int r6 = this.zzb.hashCode();
    L9:
        return r5 + r6;
    L5:
        if (r4 == 2) goto L7;
        return r3;
    L7:
        r5 = r3 * 31;
        r6 = this.zzc.hashCode();
        goto L9
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 2, getTypeAsInt());
        SafeParcelWriter.writeString(r4, 3, getStringValue(), false);
        SafeParcelWriter.writeString(r4, 4, getObjectValueAsString(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    @SafeParcelable.Constructor
    ChannelIdValue(@SafeParcelable.Param(id = 2) int r3, @SafeParcelable.Param(id = 3) String r4, @SafeParcelable.Param(id = 4) String r5) {
        this.zza = toChannelIdValueType(r3);     // Catch: UnsupportedChannelIdValueTypeException -> L6
        this.zzb = r4;
        this.zzc = r5;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    private ChannelIdValue(String r3) {
        this.zzb = (String) Preconditions.checkNotNull(r3);
        this.zza = ChannelIdValueType.STRING;
        this.zzc = null;
    }

    public ChannelIdValue(@NonNull JSONObject r3) {
        this.zzc = (String) Preconditions.checkNotNull(r3.toString());
        this.zza = ChannelIdValueType.OBJECT;
        this.zzb = null;
    }
}
