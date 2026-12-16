package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "UvmEntriesCreator")
public class UvmEntries extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<UvmEntries> CREATOR = null;

    @Nullable
    @SafeParcelable.Field(getter = "getUvmEntryList", id = 1)
    private final List zza;

    public static final class Builder {
        private final List zza;

        public Builder() {
            this.zza = new ArrayList();
        }

        @NonNull
        public Builder addAll(@NonNull List<UvmEntry> r3) {
            if ((this.zza.size() + r3.size()) > 3) goto L5;
            boolean r4 = true;
        L6:
            com.google.android.gms.internal.fido.zzam.zzc(r4);
            this.zza.addAll(r3);
            return this;
        L5:
            r4 = false;
            goto L6
        }

        @NonNull
        public Builder addUvmEntry(@Nullable UvmEntry r3) {
            if (this.zza.size() >= 3) goto L7;
            this.zza.add(r3);
            return this;
        L7:
            throw new IllegalStateException();
        }

        @NonNull
        public UvmEntries build() {
            return new UvmEntries(this.zza);
        }
    }

    static {
        CREATOR = new zzaz();
    }

    @SafeParcelable.Constructor
    UvmEntries(@Nullable @SafeParcelable.Param(id = 1) List r3) {
        this.zza = r3;
    }

    public boolean equals(@NonNull Object r5) {
        if ((r5 instanceof UvmEntries) == true) goto L5;
        return false;
    L5:
        UvmEntries r6 = (UvmEntries) r5;
        List r3 = this.zza;
        if (r3 == null) goto L8;
    L11:
        if (r3 == null) goto L19;
        List r4 = r6.zza;
        if (r4 == null) goto L19;
        if (r3.containsAll(r4) == false) goto L19;
        if (r6.zza.containsAll(this.zza) == false) goto L19;
        return true;
    L19:
        return false;
    L8:
        if (r6.zza != null) goto L11;
        return true;
    }

    @Nullable
    public List<UvmEntry> getUvmEntryList() {
        return this.zza;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{new HashSet(this.zza)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeTypedList(r4, 1, getUvmEntryList(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
