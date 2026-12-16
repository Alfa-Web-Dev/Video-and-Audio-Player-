package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@SafeParcelable.Class(creator = "FieldMappingDictionaryCreator")
public final class zan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zan> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    final int zaa;
    private final HashMap zab;

    @SafeParcelable.Field(getter = "getRootClassName", id = 3)
    private final String zac;

    static {
        CREATOR = new zao();
    }

    @SafeParcelable.Constructor
    zan(@SafeParcelable.Param(id = 1) int r11, @SafeParcelable.Param(id = 2) ArrayList r12, @SafeParcelable.Param(id = 3) String r13) {
        this.zaa = r11;
        HashMap r14 = new HashMap();
        int r3 = r12.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        zal r5 = (zal) r12.get(r4);
        String r6 = r5.zab;
        HashMap r7 = new HashMap();
        int r8 = ((ArrayList) Preconditions.checkNotNull(r5.zac)).size();
        int r9 = 0;
    L5:
        if (r9 >= r8) goto L7;
        zam r10 = (zam) r5.zac.get(r9);
        r7.put(r10.zab, r10.zac);
        r9 = r9 + 1;
        goto L5
    L7:
        r14.put(r6, r7);
        r4 = r4 + 1;
        goto L3
    L8:
        this.zab = r14;
        this.zac = (String) Preconditions.checkNotNull(r13);
        zaa();
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder();
        HashMap r4 = this.zab;
        Iterator r5 = r4.keySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L10;
        String r6 = (String) r5.next();
        r3.append(r6);
        r3.append(":\n");
        Map r7 = (Map) r4.get(r6);
        Iterator r8 = r7.keySet().iterator();
    L7:
        if (r8.hasNext() == false) goto L4;
        String r9 = (String) r8.next();
        r3.append("  ");
        r3.append(r9);
        r3.append(": ");
        r3.append(r7.get(r9));
        goto L7
    L10:
        return r3.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r7, int r8) {
        int r9 = SafeParcelWriter.beginObjectHeader(r7);
        SafeParcelWriter.writeInt(r7, 1, this.zaa);
        ArrayList r3 = new ArrayList();
        HashMap r4 = this.zab;
        Iterator r5 = r4.keySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        String r6 = (String) r5.next();
        r3.add(new zal(r6, (Map) r4.get(r6)));
        goto L4
    L6:
        SafeParcelWriter.writeTypedList(r7, 2, r3, false);
        SafeParcelWriter.writeString(r7, 3, this.zac, false);
        SafeParcelWriter.finishObjectHeader(r7, r9);
    }

    public final void zaa() {
        HashMap r3 = this.zab;
        Iterator r4 = r3.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        Map r5 = (Map) r3.get((String) r4.next());
        Iterator r6 = r5.keySet().iterator();
    L7:
        if (r6.hasNext() == false) goto L4;
        ((FastJsonResponse.Field) r5.get((String) r6.next())).zad(this);
        goto L7
    }

    public final void zab() {
        HashMap r3 = this.zab;
        Iterator r4 = r3.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        String r5 = (String) r4.next();
        Map r6 = (Map) r3.get(r5);
        HashMap r7 = new HashMap();
        Iterator r8 = r6.keySet().iterator();
    L7:
        if (r8.hasNext() == false) goto L9;
        String r9 = (String) r8.next();
        r7.put(r9, ((FastJsonResponse.Field) r6.get(r9)).zaa());
        goto L7
    L9:
        r3.put(r5, r7);
        goto L4
    }

    public final void zac(Class r3, Map r4) {
        String r5 = (String) Preconditions.checkNotNull(r3.getCanonicalName());
        this.zab.put(r5, r4);
    }

    @Nullable
    public final Map zad(String r3) {
        return (Map) this.zab.get(r3);
    }

    public final boolean zae(Class r3) {
        Object r4 = Preconditions.checkNotNull(r3.getCanonicalName());
        return this.zab.containsKey(r4);
    }

    public final String zaf() {
        return this.zac;
    }

    public zan(Class r3) {
        this.zaa = 1;
        this.zab = new HashMap();
        this.zac = (String) Preconditions.checkNotNull(r3.getCanonicalName());
    }
}
