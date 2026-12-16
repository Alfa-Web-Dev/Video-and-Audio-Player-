package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public class COSEAlgorithmIdentifier implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<COSEAlgorithmIdentifier> CREATOR = null;

    @NonNull
    private final Algorithm zza;

    public static class UnsupportedAlgorithmIdentifierException extends Exception {
        public UnsupportedAlgorithmIdentifierException(int r3) {
            super("Algorithm with COSE value " + r3 + " not supported");
        }
    }

    static {
        CREATOR = new zzp();
    }

    COSEAlgorithmIdentifier(@NonNull Algorithm r3) {
        this.zza = (Algorithm) Preconditions.checkNotNull(r3);
    }

    @NonNull
    public static COSEAlgorithmIdentifier fromCoseValue(int r7) throws UnsupportedAlgorithmIdentifierException {
        if (r7 != RSAAlgorithm.LEGACY_RS1.getAlgoValue()) goto L5;
        Algorithm r8 = RSAAlgorithm.RS1;
    L17:
        return new COSEAlgorithmIdentifier(r8);
    L5:
        RSAAlgorithm[] r3 = RSAAlgorithm.values();
        int r4 = r3.length;
        int r5 = 0;
        int r6 = 0;
    L6:
        if (r6 >= r4) goto L11;
        RSAAlgorithm r9 = r3[r6];
        if (r9.getAlgoValue() == r7) goto L9;
        r6 = r6 + 1;
        goto L6
    L9:
        r8 = r9;
        goto L17
    L11:
        EC2Algorithm[] r10 = EC2Algorithm.values();
        int r11 = r10.length;
    L12:
        if (r5 >= r11) goto L20;
        EC2Algorithm r12 = r10[r5];
        if (r12.getAlgoValue() == r7) goto L15;
        r5 = r5 + 1;
        goto L12
    L15:
        r8 = r12;
        goto L17
    L20:
        throw new UnsupportedAlgorithmIdentifierException(r7);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@NonNull Object r3) {
        if ((r3 instanceof COSEAlgorithmIdentifier) == true) goto L6;
        return false;
    L6:
        if (this.zza.getAlgoValue() != ((COSEAlgorithmIdentifier) r3).zza.getAlgoValue()) goto L9;
        return true;
    L9:
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zza});
    }

    public int toCoseValue() {
        return this.zza.getAlgoValue();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r3, int r4) {
        r3.writeInt(this.zza.getAlgoValue());
    }
}
