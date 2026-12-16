package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "WebImageCreator")
public final class WebImage extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<WebImage> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    final int zaa;

    @SafeParcelable.Field(getter = "getUrl", id = 2)
    private final Uri zab;

    @SafeParcelable.Field(getter = "getWidth", id = 3)
    private final int zac;

    @SafeParcelable.Field(getter = "getHeight", id = 4)
    private final int zad;

    static {
        CREATOR = new zah();
    }

    @SafeParcelable.Constructor
    WebImage(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) Uri r4, @SafeParcelable.Param(id = 3) int r5, @SafeParcelable.Param(id = 4) int r6) {
        this.zaa = r3;
        this.zab = r4;
        this.zac = r5;
        this.zad = r6;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if ((r5 instanceof WebImage) == false) goto L17;
        WebImage r6 = (WebImage) r5;
        if (Objects.equal(this.zab, r6.zab) == false) goto L17;
        if (this.zac != r6.zac) goto L17;
        if (this.zad != r6.zad) goto L17;
        return true;
    }

    public int getHeight() {
        return this.zad;
    }

    @NonNull
    public Uri getUrl() {
        return this.zab;
    }

    public int getWidth() {
        return this.zac;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zab, Integer.valueOf(this.zac), Integer.valueOf(this.zad)});
    }

    @NonNull
    @KeepForSdk
    public JSONObject toJson() {
        JSONObject r3 = new JSONObject();
        r3.put("url", this.zab.toString());     // Catch: JSONException -> L5
        r3.put("width", this.zac);     // Catch: JSONException -> L5
        r3.put("height", this.zad);     // Catch: JSONException -> L5
    L4:
        return r3;
    }

    @NonNull
    public String toString() {
        return String.format(Locale.US, "Image %dx%d %s", new Object[]{Integer.valueOf(this.zac), Integer.valueOf(this.zad), this.zab.toString()});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = this.zaa;
        int r4 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, r3);
        SafeParcelWriter.writeParcelable(r5, 2, getUrl(), r6, false);
        SafeParcelWriter.writeInt(r5, 3, getWidth());
        SafeParcelWriter.writeInt(r5, 4, getHeight());
        SafeParcelWriter.finishObjectHeader(r5, r4);
    }

    public WebImage(@NonNull Uri r3) throws IllegalArgumentException {
        this(r3, 0, 0);
    }

    public WebImage(@NonNull Uri r3, int r4, int r5) throws IllegalArgumentException {
        this(1, r3, r4, r5);
        if (r3 == null) goto L10;
        if (r4 < 0) goto L8;
        if (r5 < 0) goto L8;
        return;
    L8:
        throw new IllegalArgumentException("width and height must not be negative");
    L10:
        throw new IllegalArgumentException("url cannot be null");
    }

    @KeepForSdk
    public WebImage(@NonNull JSONObject r5) throws IllegalArgumentException {
        Uri r3 = Uri.EMPTY;
        if (r5.has("url") == true) goto L8;
    L5:
        this(r3, r5.optInt("width", 0), r5.optInt("height", 0));
        return;
    L8:
        r3 = Uri.parse(r5.getString("url"));     // Catch: JSONException -> L7
        goto L5
    }
}
