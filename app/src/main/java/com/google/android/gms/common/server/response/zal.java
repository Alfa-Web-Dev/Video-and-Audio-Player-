package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@SafeParcelable.Class(creator = "FieldMappingDictionaryEntryCreator")
public final class zal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zal> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    final int zaa;

    @SafeParcelable.Field(id = 2)
    final String zab;

    @Nullable
    @SafeParcelable.Field(id = 3)
    final ArrayList zac;

    static {
        CREATOR = new zap();
    }

    @SafeParcelable.Constructor
    zal(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) String r4, @SafeParcelable.Param(id = 3) ArrayList r5) {
        this.zaa = r3;
        this.zab = r4;
        this.zac = r5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = this.zaa;
        int r3 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, r6);
        SafeParcelWriter.writeString(r4, 2, this.zab, false);
        SafeParcelWriter.writeTypedList(r4, 3, this.zac, false);
        SafeParcelWriter.finishObjectHeader(r4, r3);
    }

    zal(String r5, Map r6) {
        this.zaa = 1;
        this.zab = r5;
        if (r6 != null) goto L5;
        ArrayList r7 = null;
    L9:
        this.zac = r7;
        return;
    L5:
        r7 = new ArrayList();
        Iterator r3 = r6.keySet().iterator();
    L7:
        if (r3.hasNext() == false) goto L9;
        String r4 = (String) r3.next();
        r7.add(new zam(r4, (FastJsonResponse.Field) r6.get(r4)));
        goto L7
    }
}
