package com.google.android.gms.common.sqlite;

import android.database.AbstractWindowedCursor;
import android.database.CrossProcessCursor;
import android.database.Cursor;
import android.database.CursorWindow;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class CursorWrapper extends android.database.CursorWrapper implements CrossProcessCursor {
    private AbstractWindowedCursor zza;

    @KeepForSdk
    public CursorWrapper(@NonNull Cursor r3) {
        super(r3);
        int r4 = 0;
    L4:
        if (r4 >= 10) goto L9;
        if ((r3 instanceof android.database.CursorWrapper) == false) goto L9;
        r3 = ((android.database.CursorWrapper) r3).getWrappedCursor();
        r4 = r4 + 1;
    L9:
        if ((r3 instanceof AbstractWindowedCursor) == false) goto L13;
        this.zza = (AbstractWindowedCursor) r3;
        return;
    L13:
        throw new IllegalArgumentException("Unknown type: ".concat(r3.getClass().getName()));
    }

    @Override // android.database.CrossProcessCursor
    @KeepForSdk
    public void fillWindow(int r3, @NonNull CursorWindow r4) {
        this.zza.fillWindow(r3, r4);
    }

    @Override // android.database.CrossProcessCursor
    @Nullable
    @KeepForSdk
    public CursorWindow getWindow() {
        return this.zza.getWindow();
    }

    @Override // android.database.CursorWrapper
    @NonNull
    public final /* synthetic */ Cursor getWrappedCursor() {
        return this.zza;
    }

    @Override // android.database.CrossProcessCursor
    public final boolean onMove(int r3, int r4) {
        return this.zza.onMove(r3, r4);
    }

    @KeepForSdk
    public void setWindow(@Nullable CursorWindow r3) {
        this.zza.setWindow(r3);
    }
}
