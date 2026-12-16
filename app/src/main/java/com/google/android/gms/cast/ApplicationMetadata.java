package com.google.android.gms.cast;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.CastUtils;
import com.google.android.gms.common.images.WebImage;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "ApplicationMetadataCreator")
@SafeParcelable.Reserved({1})
public class ApplicationMetadata extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ApplicationMetadata> CREATOR = null;

    @SafeParcelable.Field(getter = "getApplicationId", id = 2)
    String zza;

    @SafeParcelable.Field(getter = "getName", id = 3)
    String zzb;

    @SafeParcelable.Field(getter = "getSupportedNamespaces", id = 5)
    final List zzc;

    @SafeParcelable.Field(getter = "getSenderAppIdentifier", id = 6)
    String zzd;

    @SafeParcelable.Field(getter = "getSenderAppLaunchUrl", id = 7)
    Uri zze;

    @Nullable
    @SafeParcelable.Field(getter = "getIconUrl", id = 8)
    String zzf;

    @Nullable
    @SafeParcelable.Field(getter = "getApplicationType", id = 9)
    private String zzg;

    static {
        CREATOR = new zzd();
    }

    private ApplicationMetadata() {
        this.zzc = new ArrayList();
    }

    public boolean areNamespacesSupported(@NonNull List<String> r3) {
        List r4 = this.zzc;
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.containsAll(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean equals(@Nullable Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ApplicationMetadata) == true) goto L8;
        return false;
    L8:
        ApplicationMetadata r6 = (ApplicationMetadata) r5;
        if (CastUtils.zze(this.zza, r6.zza) == true) goto L11;
    L23:
        return false;
    L11:
        if (CastUtils.zze(this.zzb, r6.zzb) == false) goto L23;
        if (CastUtils.zze(this.zzc, r6.zzc) == false) goto L23;
        if (CastUtils.zze(this.zzd, r6.zzd) == false) goto L23;
        if (CastUtils.zze(this.zze, r6.zze) == false) goto L23;
        if (CastUtils.zze(this.zzf, r6.zzf) == false) goto L23;
        if (CastUtils.zze(this.zzg, r6.zzg) == false) goto L23;
        return true;
    }

    @NonNull
    public String getApplicationId() {
        return this.zza;
    }

    @Nullable
    public String getIconUrl() {
        return this.zzf;
    }

    @Nullable
    @Deprecated
    public List<WebImage> getImages() {
        return null;
    }

    @NonNull
    public String getName() {
        return this.zzb;
    }

    @NonNull
    public String getSenderAppIdentifier() {
        return this.zzd;
    }

    @NonNull
    public List<String> getSupportedNamespaces() {
        return Collections.unmodifiableList(this.zzc);
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf});
    }

    public boolean isNamespaceSupported(@NonNull String r3) {
        List r4 = this.zzc;
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.contains(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public void setIconUrl(@Nullable String r3) {
        this.zzf = r3;
    }

    @NonNull
    public String toString() {
        String r3 = this.zza;
        String r4 = this.zzb;
        List r5 = this.zzc;
        if (r5 != null) goto L5;
        int r6 = 0;
    L7:
        return "applicationId: " + r3 + ", name: " + r4 + ", namespaces.count: " + r6 + ", senderAppIdentifier: " + this.zzd + ", senderAppLaunchUrl: " + String.valueOf(this.zze) + ", iconUrl: " + this.zzf + ", type: " + this.zzg;
    L5:
        r6 = r5.size();
        goto L7
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeString(r5, 2, getApplicationId(), false);
        SafeParcelWriter.writeString(r5, 3, getName(), false);
        SafeParcelWriter.writeTypedList(r5, 4, getImages(), false);
        SafeParcelWriter.writeStringList(r5, 5, getSupportedNamespaces(), false);
        SafeParcelWriter.writeString(r5, 6, getSenderAppIdentifier(), false);
        SafeParcelWriter.writeParcelable(r5, 7, this.zze, r6, false);
        SafeParcelWriter.writeString(r5, 8, getIconUrl(), false);
        SafeParcelWriter.writeString(r5, 9, this.zzg, false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }

    @SafeParcelable.Constructor
    ApplicationMetadata(@SafeParcelable.Param(id = 2) String r3, @SafeParcelable.Param(id = 3) String r4, @Nullable @SafeParcelable.Param(id = 4) List r5, @SafeParcelable.Param(id = 5) List r6, @SafeParcelable.Param(id = 6) String r7, @SafeParcelable.Param(id = 7) Uri r8, @Nullable @SafeParcelable.Param(id = 8) String r9, @Nullable @SafeParcelable.Param(id = 9) String r10) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r6;
        this.zzd = r7;
        this.zze = r8;
        this.zzf = r9;
        this.zzg = r10;
    }
}
