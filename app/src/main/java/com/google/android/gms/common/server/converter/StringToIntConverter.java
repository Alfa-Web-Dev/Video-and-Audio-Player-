package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
@SafeParcelable.Class(creator = "StringToIntConverterCreator")
public final class StringToIntConverter extends AbstractSafeParcelable implements FastJsonResponse.FieldConverter<String, Integer> {

    @NonNull
    public static final Parcelable.Creator<StringToIntConverter> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    final int zaa;
    private final HashMap zab;
    private final SparseArray zac;

    static {
        CREATOR = new zad();
    }

    @KeepForSdk
    public StringToIntConverter() {
        this.zaa = 1;
        this.zab = new HashMap();
        this.zac = new SparseArray();
    }

    @NonNull
    @KeepForSdk
    public StringToIntConverter add(@NonNull String r3, int r4) {
        Integer r5 = Integer.valueOf(r4);
        this.zab.put(r3, r5);
        this.zac.put(r4, r3);
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r7, int r8) {
        int r9 = this.zaa;
        int r3 = SafeParcelWriter.beginObjectHeader(r7);
        SafeParcelWriter.writeInt(r7, 1, r9);
        ArrayList r10 = new ArrayList();
        HashMap r4 = this.zab;
        Iterator r5 = r4.keySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        String r6 = (String) r5.next();
        r10.add(new zac(r6, ((Integer) r4.get(r6)).intValue()));
        goto L4
    L6:
        SafeParcelWriter.writeTypedList(r7, 2, r10, false);
        SafeParcelWriter.finishObjectHeader(r7, r3);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.FieldConverter
    public final int zaa() {
        return 7;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.FieldConverter
    public final int zab() {
        return 0;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.FieldConverter
    @NonNull
    public final /* bridge */ /* synthetic */ Object zac(@NonNull Object r3) {
        int r4 = ((Integer) r3).intValue();
        String r5 = (String) this.zac.get(r4);
        if (r5 == null) goto L5;
    L7:
        return r5;
    L5:
        if (this.zab.containsKey("gms_unknown") == false) goto L7;
        return "gms_unknown";
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.FieldConverter
    @Nullable
    public final /* bridge */ /* synthetic */ Object zad(@NonNull Object r3) {
        HashMap r4 = this.zab;
        Integer r5 = (Integer) r4.get((String) r3);
        if (r5 == null) goto L5;
        return r5;
    L5:
        return (Integer) r4.get("gms_unknown");
    }

    @SafeParcelable.Constructor
    StringToIntConverter(@SafeParcelable.Param(id = 1) int r4, @SafeParcelable.Param(id = 2) ArrayList r5) {
        this.zaa = r4;
        this.zab = new HashMap();
        this.zac = new SparseArray();
        int r6 = r5.size();
        int r3 = 0;
    L3:
        if (r3 >= r6) goto L5;
        zac r7 = (zac) r5.get(r3);
        add(r7.zab, r7.zac);
        r3 = r3 + 1;
        goto L3
    }
}
