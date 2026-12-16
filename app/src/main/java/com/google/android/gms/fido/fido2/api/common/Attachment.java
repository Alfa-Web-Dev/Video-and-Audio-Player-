package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final enum Attachment extends Enum<Attachment> implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<Attachment> CREATOR = null;

    @NonNull
    public static final Attachment CROSS_PLATFORM = null;

    @NonNull
    public static final Attachment PLATFORM = null;
    private static final /* synthetic */ Attachment[] zza = null;

    @NonNull
    private final String zzb;

    public static class UnsupportedAttachmentException extends Exception {
        public UnsupportedAttachmentException(@NonNull String r3) {
            super(String.format("Attachment %s not supported", new Object[]{r3}));
        }
    }

    static {
        Attachment r3 = new Attachment("PLATFORM", 0, "platform");
        PLATFORM = r3;
        Attachment r4 = new Attachment("CROSS_PLATFORM", 1, "cross-platform");
        CROSS_PLATFORM = r4;
        zza = new Attachment[]{r3, r4};
        CREATOR = new zza();
    }

    private Attachment(String r3, int r4, String r5) {
        super(r3, r4);
        this.zzb = r5;
    }

    @NonNull
    public static Attachment fromString(@NonNull String r5) throws UnsupportedAttachmentException {
        Attachment[] r3 = values();
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        Attachment r7 = r3[r6];
        if (r5.equals(r7.zzb) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L9:
        throw new UnsupportedAttachmentException(r5);
    }

    @NonNull
    public static Attachment valueOf(@NonNull String r3) {
        return (Attachment) Enum.valueOf(Attachment.class, r3);
    }

    @NonNull
    public static Attachment[] values() {
        return (Attachment[]) zza.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return this.zzb;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r3, int r4) {
        r3.writeString(this.zzb);
    }
}
