package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.OptionalModuleApi;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.moduleinstall.ModuleInstallRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
@SafeParcelable.Class(creator = "ApiFeatureRequestCreator")
public class ApiFeatureRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ApiFeatureRequest> CREATOR = null;
    private static final Comparator zaa = null;

    @SafeParcelable.Field(getter = "getApiFeatures", id = 1)
    private final List zab;

    @SafeParcelable.Field(getter = "getIsUrgent", id = 2)
    private final boolean zac;

    @Nullable
    @SafeParcelable.Field(getter = "getFeatureRequestSessionId", id = 3)
    private final String zad;

    @Nullable
    @SafeParcelable.Field(getter = "getCallingPackage", id = 4)
    private final String zae;

    static {
        CREATOR = new zac();
        zaa = zab.zaa;
    }

    @SafeParcelable.Constructor
    public ApiFeatureRequest(@NonNull @SafeParcelable.Param(id = 1) List r3, @SafeParcelable.Param(id = 2) boolean r4, @Nullable @SafeParcelable.Param(id = 3) String r5, @Nullable @SafeParcelable.Param(id = 4) String r6) {
        Preconditions.checkNotNull(r3);
        this.zab = r3;
        this.zac = r4;
        this.zad = r5;
        this.zae = r6;
    }

    @NonNull
    @KeepForSdk
    public static ApiFeatureRequest fromModuleInstallRequest(@NonNull ModuleInstallRequest r3) {
        return zaa(r3.getApis(), true);
    }

    static ApiFeatureRequest zaa(List r3, boolean r4) {
        TreeSet r5 = new TreeSet(zaa);
        Iterator r6 = r3.iterator();
    L4:
        if (r6.hasNext() == false) goto L7;
        Collections.addAll(r5, ((OptionalModuleApi) r6.next()).getOptionalFeatures());
        goto L4
    L7:
        return new ApiFeatureRequest(new ArrayList(r5), r4, null, null);
    }

    public final boolean equals(@Nullable Object r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if ((r4 instanceof ApiFeatureRequest) == true) goto L8;
        return false;
    L8:
        ApiFeatureRequest r5 = (ApiFeatureRequest) r4;
        if (this.zac == r5.zac) goto L11;
    L18:
        return false;
    L11:
        if (Objects.equal(this.zab, r5.zab) == false) goto L18;
        if (Objects.equal(this.zad, r5.zad) == false) goto L18;
        if (Objects.equal(this.zae, r5.zae) == false) goto L18;
        return true;
    }

    @NonNull
    @KeepForSdk
    public List<Feature> getApiFeatures() {
        return this.zab;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{Boolean.valueOf(this.zac), this.zab, this.zad, this.zae});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeTypedList(r4, 1, getApiFeatures(), false);
        SafeParcelWriter.writeBoolean(r4, 2, this.zac);
        SafeParcelWriter.writeString(r4, 3, this.zad, false);
        SafeParcelWriter.writeString(r4, 4, this.zae, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
