package com.google.android.gms.common.server.response;

import android.os.Parcel;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@KeepForSdk
public abstract class FastSafeParcelableJsonResponse extends FastJsonResponse implements SafeParcelable {
    @KeepForSdk
    public FastSafeParcelableJsonResponse() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @KeepForSdk
    public boolean equals(@Nullable Object r6) {
        if (r6 != null) goto L6;
        return false;
    L6:
        if (this != r6) goto L9;
        return true;
    L9:
        if (getClass().isInstance(r6) == true) goto L11;
        return false;
    L11:
        FastJsonResponse r7 = (FastJsonResponse) r6;
        Iterator<FastJsonResponse.Field<?, ?>> r3 = getFieldMappings().values().iterator();
    L13:
        if (r3.hasNext() == false) goto L24;
        FastJsonResponse.Field<?, ?> r4 = r3.next();
        if (isFieldSet(r4) == true) goto L17;
        if (r7.isFieldSet(r4) == false) goto L13;
        return false;
    L17:
        if (r7.isFieldSet(r4) == false) goto L20;
        if (Objects.equal(getFieldValue(r4), r7.getFieldValue(r4)) == true) goto L13;
    L20:
        return false;
    L24:
        return true;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @Nullable
    public Object getValueObject(@NonNull String r3) {
        return null;
    }

    @KeepForSdk
    public int hashCode() {
        Iterator<FastJsonResponse.Field<?, ?>> r3 = getFieldMappings().values().iterator();
        int r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L8;
        FastJsonResponse.Field<?, ?> r5 = r3.next();
        if (isFieldSet(r5) == false) goto L4;
        r4 = (r4 * 31) + Preconditions.checkNotNull(getFieldValue(r5)).hashCode();
        goto L4
    L8:
        return r4;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public boolean isPrimitiveFieldSet(@NonNull String r3) {
        return false;
    }

    @NonNull
    @KeepForSdk
    public byte[] toByteArray() {
        Parcel r3 = Parcel.obtain();
        writeToParcel(r3, 0);
        byte[] r4 = r3.marshall();
        r3.recycle();
        return r4;
    }
}
