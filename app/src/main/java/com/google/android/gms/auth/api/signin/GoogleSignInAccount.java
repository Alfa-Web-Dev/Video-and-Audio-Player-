package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.collection.ArraySet;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "GoogleSignInAccountCreator")
@Deprecated
public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = null;

    @NonNull
    @VisibleForTesting
    public static final Clock zaa = null;

    @SafeParcelable.Field(id = 10)
    final List zab;

    @Nullable
    @SafeParcelable.Field(getter = "getId", id = 2)
    private final String zac;

    @Nullable
    @SafeParcelable.Field(getter = "getIdToken", id = 3)
    private final String zad;

    @Nullable
    @SafeParcelable.Field(getter = "getEmail", id = 4)
    private final String zae;

    @Nullable
    @SafeParcelable.Field(getter = "getDisplayName", id = 5)
    private final String zaf;

    @Nullable
    @SafeParcelable.Field(getter = "getPhotoUrl", id = 6)
    private final Uri zag;

    @Nullable
    @SafeParcelable.Field(getter = "getServerAuthCode", id = 7)
    private String zah;

    @SafeParcelable.Field(getter = "getExpirationTimeSecs", id = 8)
    private final long zai;

    @SafeParcelable.Field(getter = "getObfuscatedIdentifier", id = 9)
    private final String zaj;

    @Nullable
    @SafeParcelable.Field(getter = "getGivenName", id = 11)
    private final String zak;

    @Nullable
    @SafeParcelable.Field(getter = "getFamilyName", id = 12)
    private final String zal;
    private final Set zam;

    static {
        CREATOR = new zab();
        zaa = DefaultClock.getInstance();
    }

    @SafeParcelable.Constructor
    GoogleSignInAccount(@Nullable @SafeParcelable.Param(id = 2) String r3, @Nullable @SafeParcelable.Param(id = 3) String r4, @Nullable @SafeParcelable.Param(id = 4) String r5, @Nullable @SafeParcelable.Param(id = 5) String r6, @Nullable @SafeParcelable.Param(id = 6) Uri r7, @Nullable @SafeParcelable.Param(id = 7) String r8, @SafeParcelable.Param(id = 8) long r9, @SafeParcelable.Param(id = 9) String r10, @SafeParcelable.Param(id = 10) List r11, @Nullable @SafeParcelable.Param(id = 11) String r12, @Nullable @SafeParcelable.Param(id = 12) String r13) {
        this.zam = new HashSet();
        this.zac = r3;
        this.zad = r4;
        this.zae = r5;
        this.zaf = r6;
        this.zag = r7;
        this.zah = r8;
        this.zai = r9;
        this.zaj = r10;
        this.zab = r11;
        this.zak = r12;
        this.zal = r13;
    }

    @NonNull
    @KeepForSdk
    public static GoogleSignInAccount createDefault() {
        return zae(new Account("<<default account>>", "com.google"), new HashSet());
    }

    @NonNull
    @KeepForSdk
    public static GoogleSignInAccount fromAccount(@NonNull Account r3) {
        return zae(r3, new ArraySet());
    }

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public static GoogleSignInAccount fromAccountAndScopes(@NonNull Account r3, @NonNull Scope r4, @NonNull Scope... r5) {
        Preconditions.checkNotNull(r3);
        Preconditions.checkNotNull(r4);
        HashSet r6 = new HashSet();
        r6.add(r4);
        r6.addAll(Arrays.asList(r5));
        return zae(r3, r6);
    }

    @Nullable
    public static GoogleSignInAccount zaa(@Nullable String r12) throws JSONException {
        String r3 = null;
        if (TextUtils.isEmpty(r12) == false) goto L5;
        return null;
    L5:
        JSONObject r4 = new JSONObject(r12);
        String r13 = r4.optString("photoUrl");
        if (TextUtils.isEmpty(r13) == true) goto L8;
        Uri r8 = Uri.parse(r13);
    L9:
        long r5 = Long.parseLong(r4.getString("expirationTime"));
        HashSet r11 = new HashSet();
        JSONArray r14 = r4.getJSONArray("grantedScopes");
        int r6 = r14.length();
        int r7 = 0;
    L10:
        if (r7 >= r6) goto L12;
        r11.add(new Scope(r14.getString(r7)));
        r7 = r7 + 1;
        goto L10
    L12:
        String r15 = r4.optString("id");
        if (r4.has("tokenId") == false) goto L15;
        String r9 = r4.optString("tokenId");
    L17:
        if (r4.has("email") == false) goto L19;
        String r10 = r4.optString("email");
    L21:
        if (r4.has("displayName") == false) goto L23;
        String r16 = r4.optString("displayName");
    L25:
        if (r4.has("givenName") == false) goto L27;
        String r17 = r4.optString("givenName");
    L29:
        if (r4.has("familyName") == false) goto L31;
        String r18 = r4.optString("familyName");
    L32:
        GoogleSignInAccount r19 = zab(r15, r9, r10, r16, r17, r18, r8, Long.valueOf(r5), r4.getString("obfuscatedIdentifier"), r11);
        if (r4.has("serverAuthCode") == false) goto L35;
        r3 = r4.optString("serverAuthCode");
    L35:
        r19.zah = r3;
        return r19;
    L31:
        r18 = null;
        goto L32
    L27:
        r17 = null;
        goto L29
    L23:
        r16 = null;
        goto L25
    L19:
        r10 = null;
        goto L21
    L15:
        r9 = null;
        goto L17
    L8:
        r8 = null;
        goto L9
    }

    @NonNull
    public static GoogleSignInAccount zab(@Nullable String r13, @Nullable String r14, @Nullable String r15, @Nullable String r16, @Nullable String r17, @Nullable String r18, @Nullable Uri r19, @Nullable Long r20, @NonNull String r21, @NonNull Set r22) {
        return new GoogleSignInAccount(r13, r14, r15, r16, r19, null, r20.longValue(), Preconditions.checkNotEmpty(r21), new ArrayList((Collection) Preconditions.checkNotNull(r22)), r17, r18);
    }

    private static GoogleSignInAccount zae(Account r10, Set r11) {
        return zab(null, null, r10.name, null, null, null, null, 0L, r10.name, r11);
    }

    public boolean equals(@Nullable Object r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r5 != this) goto L9;
        return true;
    L9:
        if ((r5 instanceof GoogleSignInAccount) == true) goto L11;
        return false;
    L11:
        GoogleSignInAccount r6 = (GoogleSignInAccount) r5;
        if (r6.zaj.equals(this.zaj) == true) goto L14;
    L16:
        return false;
    L14:
        if (r6.getRequestedScopes().equals(getRequestedScopes()) == false) goto L16;
        return true;
    }

    @Nullable
    public Account getAccount() {
        String r3 = this.zae;
        if (r3 != null) goto L7;
        return null;
    L7:
        return new Account(r3, "com.google");
    }

    @Nullable
    public String getDisplayName() {
        return this.zaf;
    }

    @Nullable
    public String getEmail() {
        return this.zae;
    }

    @Nullable
    public String getFamilyName() {
        return this.zal;
    }

    @Nullable
    public String getGivenName() {
        return this.zak;
    }

    @NonNull
    public Set<Scope> getGrantedScopes() {
        return new HashSet(this.zab);
    }

    @Nullable
    public String getId() {
        return this.zac;
    }

    @Nullable
    public String getIdToken() {
        return this.zad;
    }

    @Nullable
    public Uri getPhotoUrl() {
        return this.zag;
    }

    @NonNull
    @KeepForSdk
    public Set<Scope> getRequestedScopes() {
        HashSet r3 = new HashSet(this.zab);
        r3.addAll(this.zam);
        return r3;
    }

    @Nullable
    public String getServerAuthCode() {
        return this.zah;
    }

    public int hashCode() {
        int r3 = this.zaj.hashCode() + 527;
        int r4 = r3 * 31;
        return r4 + getRequestedScopes().hashCode();
    }

    @KeepForSdk
    public boolean isExpired() {
        if ((zaa.currentTimeMillis() / 1000) < (this.zai - 300)) goto L6;
        return true;
    L6:
        return false;
    }

    @NonNull
    @KeepForSdk
    public GoogleSignInAccount requestExtraScopes(@NonNull Scope... r3) {
        if (r3 == null) goto L4;
        Collections.addAll(this.zam, r3);
    L4:
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeString(r5, 2, getId(), false);
        SafeParcelWriter.writeString(r5, 3, getIdToken(), false);
        SafeParcelWriter.writeString(r5, 4, getEmail(), false);
        SafeParcelWriter.writeString(r5, 5, getDisplayName(), false);
        SafeParcelWriter.writeParcelable(r5, 6, getPhotoUrl(), r6, false);
        SafeParcelWriter.writeString(r5, 7, getServerAuthCode(), false);
        SafeParcelWriter.writeLong(r5, 8, this.zai);
        SafeParcelWriter.writeString(r5, 9, this.zaj, false);
        SafeParcelWriter.writeTypedList(r5, 10, this.zab, false);
        SafeParcelWriter.writeString(r5, 11, getGivenName(), false);
        SafeParcelWriter.writeString(r5, 12, getFamilyName(), false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }

    @NonNull
    public final String zac() {
        return this.zaj;
    }

    @NonNull
    public final String zad() {
        JSONObject r3 = new JSONObject();
    L6:
        e = move-exception;
        throw new RuntimeException(e);
    L4:
        if (getId() == null) goto L9;
        r3.put("id", getId());     // Catch: JSONException -> L6
    L9:
        if (getIdToken() == null) goto L12;
        r3.put("tokenId", getIdToken());     // Catch: JSONException -> L6
    L12:
        if (getEmail() == null) goto L15;
        r3.put("email", getEmail());     // Catch: JSONException -> L6
    L15:
        if (getDisplayName() == null) goto L18;
        r3.put("displayName", getDisplayName());     // Catch: JSONException -> L6
    L18:
        if (getGivenName() == null) goto L21;
        r3.put("givenName", getGivenName());     // Catch: JSONException -> L6
    L21:
        if (getFamilyName() == null) goto L23;
        r3.put("familyName", getFamilyName());     // Catch: JSONException -> L6
    L23:
        Uri r4 = getPhotoUrl();     // Catch: JSONException -> L6
        if (r4 == null) goto L28;
        r3.put("photoUrl", r4.toString());     // Catch: JSONException -> L6
    L28:
        if (getServerAuthCode() == null) goto L30;
        r3.put("serverAuthCode", getServerAuthCode());     // Catch: JSONException -> L6
    L30:
        r3.put("expirationTime", this.zai);     // Catch: JSONException -> L6
        r3.put("obfuscatedIdentifier", this.zaj);     // Catch: JSONException -> L6
        JSONArray r5 = new JSONArray();     // Catch: JSONException -> L6
        List r6 = this.zab;     // Catch: JSONException -> L6
        Scope[] r7 = (Scope[]) r6.toArray(new Scope[r6.size()]);     // Catch: JSONException -> L6
        Arrays.sort(r7, zaa.zaa);     // Catch: JSONException -> L6
        int r8 = r7.length;     // Catch: JSONException -> L6
        int r9 = 0;
    L31:
        if (r9 >= r8) goto L33;
        r5.put(r7[r9].getScopeUri());     // Catch: JSONException -> L6
        r9 = r9 + 1;     // Catch: JSONException -> L6
        goto L31
    L33:
        r3.put("grantedScopes", r5);     // Catch: JSONException -> L6
        r3.remove("serverAuthCode");
        return r3.toString();
    }
}
