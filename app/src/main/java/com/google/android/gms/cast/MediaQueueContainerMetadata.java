package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.CastUtils;
import com.google.android.gms.common.images.WebImage;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "MediaQueueContainerMetadataCreator")
@SafeParcelable.Reserved({1})
public class MediaQueueContainerMetadata extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<MediaQueueContainerMetadata> CREATOR = null;
    public static final int MEDIA_QUEUE_CONTAINER_TYPE_AUDIO_BOOK = 1;
    public static final int MEDIA_QUEUE_CONTAINER_TYPE_GENERIC = 0;

    @SafeParcelable.Field(getter = "getContainerType", id = 2)
    private int zza;

    @Nullable
    @SafeParcelable.Field(getter = "getTitle", id = 3)
    private String zzb;

    @Nullable
    @SafeParcelable.Field(getter = "getSections", id = 4)
    private List zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getContainerImages", id = 5)
    private List zzd;

    @SafeParcelable.Field(getter = "getContainerDuration", id = 6)
    private double zze;

    public static class Builder {
        private final MediaQueueContainerMetadata zza;

        public Builder() {
            this.zza = new MediaQueueContainerMetadata(null);
        }

        @NonNull
        public MediaQueueContainerMetadata build() {
            return new MediaQueueContainerMetadata(this.zza, null);
        }

        @NonNull
        public Builder setContainerDuration(double r3) {
            MediaQueueContainerMetadata.zzc(this.zza, r3);
            return this;
        }

        @NonNull
        public Builder setContainerImages(@Nullable List<WebImage> r3) {
            MediaQueueContainerMetadata.zzd(this.zza, r3);
            return this;
        }

        @NonNull
        public Builder setContainerType(int r3) {
            MediaQueueContainerMetadata.zze(this.zza, r3);
            return this;
        }

        @NonNull
        public Builder setSections(@Nullable List<MediaMetadata> r3) {
            this.zza.zzg(r3);
            return this;
        }

        @NonNull
        public Builder setTitle(@Nullable String r3) {
            MediaQueueContainerMetadata.zzf(this.zza, r3);
            return this;
        }

        @NonNull
        public final Builder zza(@NonNull JSONObject r3) {
            MediaQueueContainerMetadata.zzb(this.zza, r3);
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MediaQueueContainerType {
    }

    static {
        CREATOR = new zzcg();
    }

    private MediaQueueContainerMetadata() {
        zzh();
    }

    static /* bridge */ /* synthetic */ void zzb(MediaQueueContainerMetadata r5, JSONObject r6) {
        r5.zzh();
        String r3 = r6.optString("containerType", "");
        int r4 = r3.hashCode();
        int r7 = 0;
        if (r4 == 6924225) goto L11;
        if (r4 == 828666841) goto L8;
    L13:
        r5.zzb = CastUtils.optStringOrNull(r6, "title");
        JSONArray r8 = r6.optJSONArray("sections");
        if (r8 == null) goto L22;
        ArrayList r9 = new ArrayList();
        r5.zzc = r9;
    L17:
        if (r7 >= r8.length()) goto L22;
        JSONObject r10 = r8.optJSONObject(r7);
        if (r10 == null) goto L21;
        MediaMetadata r11 = new MediaMetadata();
        r11.zzc(r10);
        r9.add(r11);
    L21:
        r7 = r7 + 1;
    L22:
        JSONArray r12 = r6.optJSONArray("containerImages");
        if (r12 == null) goto L25;
        ArrayList r13 = new ArrayList();
        r5.zzd = r13;
        com.google.android.gms.cast.internal.media.zza.zzd(r13, r12);
    L25:
        r5.zze = r6.optDouble("containerDuration", r5.zze);
        return;
    L8:
        if (r3.equals("GENERIC_CONTAINER") == false) goto L13;
        r5.zza = 0;
        goto L13
    L11:
        if (r3.equals("AUDIOBOOK_CONTAINER") == false) goto L13;
        r5.zza = 1;
        goto L13
    }

    static /* synthetic */ void zzc(MediaQueueContainerMetadata r3, double r4) {
        r3.zze = r4;
    }

    static /* bridge */ /* synthetic */ void zzd(MediaQueueContainerMetadata r3, List r4) {
        if (r4 != null) goto L4;
        ArrayList r5 = null;
    L5:
        r3.zzd = r5;
        return;
    L4:
        r5 = new ArrayList(r4);
        goto L5
    }

    static /* synthetic */ void zze(MediaQueueContainerMetadata r3, int r4) {
        r3.zza = r4;
    }

    static /* synthetic */ void zzf(MediaQueueContainerMetadata r3, String r4) {
        r3.zzb = r4;
    }

    private final void zzh() {
        this.zza = 0;
        this.zzb = null;
        this.zzc = null;
        this.zzd = null;
        this.zze = 0.0d;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof MediaQueueContainerMetadata) == true) goto L8;
        return false;
    L8:
        MediaQueueContainerMetadata r9 = (MediaQueueContainerMetadata) r8;
        if (this.zza == r9.zza) goto L11;
    L19:
        return false;
    L11:
        if (TextUtils.equals(this.zzb, r9.zzb) == false) goto L19;
        if (Objects.equal(this.zzc, r9.zzc) == false) goto L19;
        if (Objects.equal(this.zzd, r9.zzd) == false) goto L19;
        if (this.zze != r9.zze) goto L19;
        return true;
    }

    public double getContainerDuration() {
        return this.zze;
    }

    @Nullable
    public List<WebImage> getContainerImages() {
        List r3 = this.zzd;
        if (r3 != null) goto L7;
        return null;
    L7:
        return Collections.unmodifiableList(r3);
    }

    public int getContainerType() {
        return this.zza;
    }

    @Nullable
    public List<MediaMetadata> getSections() {
        List r3 = this.zzc;
        if (r3 != null) goto L7;
        return null;
    L7:
        return Collections.unmodifiableList(r3);
    }

    @Nullable
    public String getTitle() {
        return this.zzb;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zza), this.zzb, this.zzc, this.zzd, Double.valueOf(this.zze)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 2, getContainerType());
        SafeParcelWriter.writeString(r4, 3, getTitle(), false);
        SafeParcelWriter.writeTypedList(r4, 4, getSections(), false);
        SafeParcelWriter.writeTypedList(r4, 5, getContainerImages(), false);
        SafeParcelWriter.writeDouble(r4, 6, getContainerDuration());
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    @NonNull
    public final JSONObject zza() {
        JSONObject r3 = new JSONObject();
        int r4 = this.zza;     // Catch: JSONException -> L30
        if (r4 != 0) goto L7;
        r3.put("containerType", "GENERIC_CONTAINER");     // Catch: JSONException -> L30
    L12:
        if (TextUtils.isEmpty(this.zzb) == true) goto L14;
        r3.put("title", this.zzb);     // Catch: JSONException -> L30
    L14:
        List r5 = this.zzc;     // Catch: JSONException -> L30
        if (r5 != null) goto L17;
    L23:
        List r6 = this.zzd;     // Catch: JSONException -> L30
        if (r6 != null) goto L26;
    L28:
        r3.put("containerDuration", this.zze);     // Catch: JSONException -> L30
        goto L29
    L26:
        if (r6.isEmpty() == true) goto L28;
        r3.put("containerImages", com.google.android.gms.cast.internal.media.zza.zzc(this.zzd));     // Catch: JSONException -> L30
        goto L28
    L17:
        if (r5.isEmpty() == true) goto L23;
        JSONArray r7 = new JSONArray();     // Catch: JSONException -> L30
        Iterator r8 = this.zzc.iterator();     // Catch: JSONException -> L30
    L20:
        if (r8.hasNext() == false) goto L22;
        r7.put(((MediaMetadata) r8.next()).zza());     // Catch: JSONException -> L30
        goto L20
    L22:
        r3.put("sections", r7);     // Catch: JSONException -> L30
        goto L23
    L7:
        if (r4 != 1) goto L12;
        r3.put("containerType", "AUDIOBOOK_CONTAINER");     // Catch: JSONException -> L30
    L29:
        return r3;
    }

    final void zzg(@Nullable List r3) {
        if (r3 != null) goto L4;
        ArrayList r4 = null;
    L5:
        this.zzc = r4;
        return;
    L4:
        r4 = new ArrayList(r3);
        goto L5
    }

    @SafeParcelable.Constructor
    MediaQueueContainerMetadata(@SafeParcelable.Param(id = 2) int r3, @Nullable @SafeParcelable.Param(id = 3) String r4, @Nullable @SafeParcelable.Param(id = 4) List r5, @Nullable @SafeParcelable.Param(id = 5) List r6, @SafeParcelable.Param(id = 6) double r7) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
    }

    /* synthetic */ MediaQueueContainerMetadata(zzcf r3) {
        zzh();
    }

    /* synthetic */ MediaQueueContainerMetadata(MediaQueueContainerMetadata r3, zzcf r4) {
        this.zza = r3.zza;
        this.zzb = r3.zzb;
        this.zzc = r3.zzc;
        this.zzd = r3.zzd;
        this.zze = r3.zze;
    }
}
