package com.google.android.gms.common.data;

import android.database.CharArrayBuffer;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public abstract class DataBufferRef {

    @NonNull
    @KeepForSdk
    protected final DataHolder mDataHolder;

    @KeepForSdk
    protected int mDataRow;
    private int zaa;

    @KeepForSdk
    public DataBufferRef(@NonNull DataHolder r3, int r4) {
        this.mDataHolder = (DataHolder) Preconditions.checkNotNull(r3);
        zaa(r4);
    }

    @KeepForSdk
    protected void copyToBuffer(@NonNull String r4, @NonNull CharArrayBuffer r5) {
        int r3 = this.mDataRow;
        int r6 = this.zaa;
        this.mDataHolder.zad(r4, r3, r6, r5);
    }

    @KeepForSdk
    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof DataBufferRef) == false) goto L12;
        DataBufferRef r5 = (DataBufferRef) r4;
        if (Objects.equal(Integer.valueOf(r5.mDataRow), Integer.valueOf(this.mDataRow)) == false) goto L12;
        if (Objects.equal(Integer.valueOf(r5.zaa), Integer.valueOf(this.zaa)) == false) goto L12;
        if (r5.mDataHolder != this.mDataHolder) goto L12;
        return true;
    L12:
        return false;
    }

    @KeepForSdk
    protected boolean getBoolean(@NonNull String r4) {
        int r3 = this.mDataRow;
        int r5 = this.zaa;
        return this.mDataHolder.getBoolean(r4, r3, r5);
    }

    @NonNull
    @KeepForSdk
    protected byte[] getByteArray(@NonNull String r4) {
        int r3 = this.mDataRow;
        int r5 = this.zaa;
        return this.mDataHolder.getByteArray(r4, r3, r5);
    }

    @KeepForSdk
    protected int getDataRow() {
        return this.mDataRow;
    }

    @KeepForSdk
    protected double getDouble(@NonNull String r4) {
        int r3 = this.mDataRow;
        int r5 = this.zaa;
        return this.mDataHolder.zac(r4, r3, r5);
    }

    @KeepForSdk
    protected float getFloat(@NonNull String r4) {
        int r3 = this.mDataRow;
        int r5 = this.zaa;
        return this.mDataHolder.zab(r4, r3, r5);
    }

    @KeepForSdk
    protected int getInteger(@NonNull String r4) {
        int r3 = this.mDataRow;
        int r5 = this.zaa;
        return this.mDataHolder.getInteger(r4, r3, r5);
    }

    @KeepForSdk
    protected long getLong(@NonNull String r4) {
        int r3 = this.mDataRow;
        int r5 = this.zaa;
        return this.mDataHolder.getLong(r4, r3, r5);
    }

    @NonNull
    @KeepForSdk
    protected String getString(@NonNull String r4) {
        int r3 = this.mDataRow;
        int r5 = this.zaa;
        return this.mDataHolder.getString(r4, r3, r5);
    }

    @KeepForSdk
    public boolean hasColumn(@NonNull String r3) {
        return this.mDataHolder.hasColumn(r3);
    }

    @KeepForSdk
    protected boolean hasNull(@NonNull String r4) {
        int r3 = this.mDataRow;
        int r5 = this.zaa;
        return this.mDataHolder.hasNull(r4, r3, r5);
    }

    @KeepForSdk
    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.mDataRow), Integer.valueOf(this.zaa), this.mDataHolder});
    }

    @KeepForSdk
    public boolean isDataValid() {
        if (this.mDataHolder.isClosed() == true) goto L6;
        return true;
    L6:
        return false;
    }

    @Nullable
    @KeepForSdk
    protected Uri parseUri(@NonNull String r4) {
        int r3 = this.mDataRow;
        int r5 = this.zaa;
        String r6 = this.mDataHolder.getString(r4, r3, r5);
        if (r6 != null) goto L7;
        return null;
    L7:
        return Uri.parse(r6);
    }

    protected final void zaa(int r3) {
        boolean r4 = false;
        if (r3 >= 0) goto L5;
    L7:
        Preconditions.checkState(r4);
        this.mDataRow = r3;
        this.zaa = this.mDataHolder.getWindowIndex(r3);
        return;
    L5:
        if (r3 >= this.mDataHolder.getCount()) goto L7;
        r4 = true;
        goto L7
    }
}
