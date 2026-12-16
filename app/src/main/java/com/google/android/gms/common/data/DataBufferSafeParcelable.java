package com.google.android.gms.common.data;

import android.content.ContentValues;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class DataBufferSafeParcelable<T extends SafeParcelable> extends AbstractDataBuffer<T> {
    private static final String[] zaa = null;
    private final Parcelable.Creator zab;

    static {
        zaa = new String[]{"data"};
    }

    @KeepForSdk
    public DataBufferSafeParcelable(@NonNull DataHolder r3, @NonNull Parcelable.Creator<T> r4) {
        super(r3);
        this.zab = r4;
    }

    @KeepForSdk
    public static <T extends SafeParcelable> void addValue(@NonNull DataHolder.Builder r3, @NonNull T r4) {
        Parcel r5 = Parcel.obtain();
        r4.writeToParcel(r5, 0);
        ContentValues r6 = new ContentValues();
        r6.put("data", r5.marshall());
        r3.withRow(r6);
        r5.recycle();
    }

    @NonNull
    @KeepForSdk
    public static DataHolder.Builder buildDataHolder() {
        return DataHolder.builder(zaa);
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    @NonNull
    @KeepForSdk
    public T get(int r4) {
        DataHolder r3 = (DataHolder) Preconditions.checkNotNull(this.mDataHolder);
        byte[] r5 = r3.getByteArray("data", r4, r3.getWindowIndex(r4));
        Parcel r6 = Parcel.obtain();
        r6.unmarshall(r5, 0, r5.length);
        r6.setDataPosition(0);
        T r7 = (T) this.zab.createFromParcel(r6);
        r6.recycle();
        return r7;
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    @NonNull
    @KeepForSdk
    public final /* bridge */ /* synthetic */ Object get(int r3) {
        return get(r3);
    }
}
