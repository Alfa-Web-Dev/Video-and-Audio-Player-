package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.auth.api.signin.internal.HashAccumulator;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "GoogleSignInOptionsCreator")
@Deprecated
public class GoogleSignInOptions extends AbstractSafeParcelable implements Api.ApiOptions.Optional, ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR = null;

    @NonNull
    public static final GoogleSignInOptions DEFAULT_GAMES_SIGN_IN = null;

    @NonNull
    public static final GoogleSignInOptions DEFAULT_SIGN_IN = null;

    @NonNull
    @VisibleForTesting
    public static final Scope zaa = null;

    @NonNull
    @VisibleForTesting
    public static final Scope zab = null;

    @NonNull
    @VisibleForTesting
    public static final Scope zac = null;

    @NonNull
    @VisibleForTesting
    public static final Scope zad = null;

    @NonNull
    @VisibleForTesting
    public static final Scope zae = null;
    private static final Comparator zaq = null;

    @SafeParcelable.VersionField(id = 1)
    final int zaf;

    @SafeParcelable.Field(getter = "getScopes", id = 2)
    private final ArrayList zag;

    @Nullable
    @SafeParcelable.Field(getter = "getAccount", id = 3)
    private Account zah;

    @SafeParcelable.Field(getter = "isIdTokenRequested", id = 4)
    private boolean zai;

    @SafeParcelable.Field(getter = "isServerAuthCodeRequested", id = 5)
    private final boolean zaj;

    @SafeParcelable.Field(getter = "isForceCodeForRefreshToken", id = 6)
    private final boolean zak;

    @Nullable
    @SafeParcelable.Field(getter = "getServerClientId", id = 7)
    private String zal;

    @Nullable
    @SafeParcelable.Field(getter = "getHostedDomain", id = 8)
    private String zam;

    @SafeParcelable.Field(getter = "getExtensions", id = 9)
    private ArrayList zan;

    @Nullable
    @SafeParcelable.Field(getter = "getLogSessionId", id = 10)
    private String zao;
    private Map zap;

    @Deprecated
    public static final class Builder {
        private Set zaa;
        private boolean zab;
        private boolean zac;
        private boolean zad;

        @Nullable
        private String zae;

        @Nullable
        private Account zaf;

        @Nullable
        private String zag;
        private Map zah;

        @Nullable
        private String zai;

        public Builder() {
            this.zaa = new HashSet();
            this.zah = new HashMap();
        }

        private final String zaa(String r3) {
            Preconditions.checkNotEmpty(r3);
            String r4 = this.zae;
            boolean r5 = true;
            if (r4 != null) goto L5;
        L8:
            Preconditions.checkArgument(r5, "two different server client ids provided");
            return r3;
        L5:
            if (r4.equals(r3) == true) goto L8;
            r5 = false;
            goto L8
        }

        @NonNull
        public Builder addExtension(@NonNull GoogleSignInOptionsExtension r4) {
            if (this.zah.containsKey(Integer.valueOf(r4.getExtensionType())) == true) goto L10;
            List<Scope> r3 = r4.getImpliedScopes();
            if (r3 == null) goto L7;
            this.zaa.addAll(r3);
        L7:
            this.zah.put(Integer.valueOf(r4.getExtensionType()), new GoogleSignInOptionsExtensionParcelable(r4));
            return this;
        L10:
            throw new IllegalStateException("Only one extension per type may be added");
        }

        @NonNull
        public GoogleSignInOptions build() {
            if (this.zaa.contains(GoogleSignInOptions.zae) == false) goto L8;
            Set r3 = this.zaa;
            Scope r4 = GoogleSignInOptions.zad;
            if (r3.contains(r4) == false) goto L8;
            this.zaa.remove(r4);
        L8:
            if (this.zad == true) goto L10;
        L14:
            int r5 = 3;
            return new GoogleSignInOptions(r5, new ArrayList(this.zaa), this.zaf, this.zad, this.zab, this.zac, this.zae, this.zag, this.zah, this.zai, null);
        L10:
            if (this.zaf != null) goto L12;
        L13:
            requestId();
            goto L14
        L12:
            if (this.zaa.isEmpty() == true) goto L14;
            goto L13
        }

        @NonNull
        public Builder requestEmail() {
            this.zaa.add(GoogleSignInOptions.zab);
            return this;
        }

        @NonNull
        public Builder requestId() {
            this.zaa.add(GoogleSignInOptions.zac);
            return this;
        }

        @NonNull
        public Builder requestIdToken(@NonNull String r3) {
            this.zad = true;
            zaa(r3);
            this.zae = r3;
            return this;
        }

        @NonNull
        public Builder requestProfile() {
            this.zaa.add(GoogleSignInOptions.zaa);
            return this;
        }

        @NonNull
        public Builder requestScopes(@NonNull Scope r3, @NonNull Scope... r4) {
            this.zaa.add(r3);
            this.zaa.addAll(Arrays.asList(r4));
            return this;
        }

        @NonNull
        public Builder requestServerAuthCode(@NonNull String r3) {
            requestServerAuthCode(r3, false);
            return this;
        }

        @NonNull
        public Builder setAccountName(@NonNull String r3) {
            this.zaf = new Account(Preconditions.checkNotEmpty(r3), "com.google");
            return this;
        }

        @NonNull
        public Builder setHostedDomain(@NonNull String r3) {
            this.zag = Preconditions.checkNotEmpty(r3);
            return this;
        }

        @NonNull
        @KeepForSdk
        public Builder setLogSessionId(@NonNull String r3) {
            this.zai = r3;
            return this;
        }

        @NonNull
        public Builder requestServerAuthCode(@NonNull String r3, boolean r4) {
            this.zab = true;
            zaa(r3);
            this.zae = r3;
            this.zac = r4;
            return this;
        }

        public Builder(@NonNull GoogleSignInOptions r3) {
            this.zaa = new HashSet();
            this.zah = new HashMap();
            Preconditions.checkNotNull(r3);
            this.zaa = new HashSet(r3.zad());
            this.zab = r3.zag();
            this.zac = r3.zah();
            this.zad = r3.zaf();
            this.zae = r3.zai();
            this.zaf = r3.zae();
            this.zag = r3.zaj();
            this.zah = GoogleSignInOptions.zac(r3.zak());
            this.zai = r3.zal();
        }
    }

    static {
        zaa = new Scope(Scopes.PROFILE);
        zab = new Scope("email");
        zac = new Scope(Scopes.OPEN_ID);
        Scope r3 = new Scope(Scopes.GAMES_LITE);
        zad = r3;
        zae = new Scope(Scopes.GAMES);
        Builder r4 = new Builder();
        r4.requestId();
        r4.requestProfile();
        DEFAULT_SIGN_IN = r4.build();
        Builder r5 = new Builder();
        r5.requestScopes(r3, new Scope[0]);
        DEFAULT_GAMES_SIGN_IN = r5.build();
        CREATOR = new zad();
        zaq = new zac();
    }

    /* synthetic */ GoogleSignInOptions(int r3, ArrayList r4, Account r5, boolean r6, boolean r7, boolean r8, String r9, String r10, Map r11, String r12, byte[] r13) {
        this(3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    @Nullable
    public static GoogleSignInOptions zaa(@Nullable String r17) throws JSONException {
        String r3 = null;
        if (TextUtils.isEmpty(r17) == false) goto L5;
        return null;
    L5:
        JSONObject r4 = new JSONObject(r17);
        HashSet r5 = new HashSet();
        JSONArray r6 = r4.getJSONArray("scopes");
        int r7 = r6.length();
        int r8 = 0;
    L6:
        if (r8 >= r7) goto L9;
        r5.add(new Scope(r6.getString(r8)));
        r8 = r8 + 1;
        goto L6
    L9:
        if (r4.has("accountName") == false) goto L11;
        String r9 = r4.optString("accountName");
    L13:
        if (TextUtils.isEmpty(r9) == true) goto L15;
        Account r10 = new Account(r9, "com.google");
    L16:
        ArrayList r11 = new ArrayList(r5);
        boolean r12 = r4.getBoolean("idTokenRequested");
        boolean r13 = r4.getBoolean("serverAuthRequested");
        boolean r14 = r4.getBoolean("forceCodeForRefreshToken");
        if (r4.has("serverClientId") == false) goto L19;
        String r15 = r4.optString("serverClientId");
    L21:
        if (r4.has("hostedDomain") == false) goto L24;
        r3 = r4.optString("hostedDomain");
    L24:
        return new GoogleSignInOptions(3, r11, r10, r12, r13, r14, r15, r3, new HashMap(), null);
    L19:
        r15 = null;
        goto L21
    L15:
        r10 = null;
        goto L16
    L11:
        r9 = null;
        goto L13
    }

    static /* synthetic */ Map zac(List r3) {
        return zam(r3);
    }

    private static Map zam(@Nullable List r3) {
        HashMap r4 = new HashMap();
        if (r3 == null) goto L9;
        Iterator r5 = r3.iterator();
    L7:
        if (r5.hasNext() == false) goto L9;
        GoogleSignInOptionsExtensionParcelable r6 = (GoogleSignInOptionsExtensionParcelable) r5.next();
        r4.put(Integer.valueOf(r6.getType()), r6);
    L9:
        return r4;
    }

    public boolean equals(@Nullable Object r5) {
        if (r5 != null) goto L42;
        return false;
    L42:
        GoogleSignInOptions r6 = (GoogleSignInOptions) r5;     // Catch: ClassCastException -> L41
        if (this.zan.isEmpty() == false) goto L40;
        if (r6.zan.isEmpty() == false) goto L40;
        ArrayList r3 = this.zag;     // Catch: ClassCastException -> L41
        if (r3.size() != r6.getScopes().size()) goto L40;
        if (r3.containsAll(r6.getScopes()) == false) goto L40;
        Account r4 = this.zah;     // Catch: ClassCastException -> L41
        if (r4 != null) goto L21;
        if (r6.getAccount() != null) goto L40;
    L23:
        if (TextUtils.isEmpty(this.zal) == false) goto L28;
        if (TextUtils.isEmpty(r6.getServerClientId()) == false) goto L40;
    L31:
        if (this.zak != r6.isForceCodeForRefreshToken()) goto L40;
        if (this.zai != r6.isIdTokenRequested()) goto L40;
        if (this.zaj != r6.isServerAuthCodeRequested()) goto L40;
        if (TextUtils.equals(this.zao, r6.getLogSessionId()) == false) goto L40;
        return true;
    L28:
        if (this.zal.equals(r6.getServerClientId()) == true) goto L31;
    L21:
        if (r4.equals(r6.getAccount()) == true) goto L23;
    L40:
        return false;
    }

    @Nullable
    @KeepForSdk
    public Account getAccount() {
        return this.zah;
    }

    @NonNull
    @KeepForSdk
    public ArrayList<GoogleSignInOptionsExtensionParcelable> getExtensions() {
        return this.zan;
    }

    @Nullable
    @KeepForSdk
    public String getLogSessionId() {
        return this.zao;
    }

    @NonNull
    public Scope[] getScopeArray() {
        ArrayList r3 = this.zag;
        return (Scope[]) r3.toArray(new Scope[r3.size()]);
    }

    @NonNull
    @KeepForSdk
    public ArrayList<Scope> getScopes() {
        return new ArrayList(this.zag);
    }

    @Nullable
    @KeepForSdk
    public String getServerClientId() {
        return this.zal;
    }

    public int hashCode() {
        ArrayList r3 = new ArrayList();
        ArrayList r4 = this.zag;
        int r5 = r4.size();
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        r3.add(((Scope) r4.get(r6)).getScopeUri());
        r6 = r6 + 1;
        goto L3
    L5:
        Collections.sort(r3);
        HashAccumulator r7 = new HashAccumulator();
        r7.addObject(r3);
        r7.addObject(this.zah);
        r7.addObject(this.zal);
        r7.zaa(this.zak);
        r7.zaa(this.zai);
        r7.zaa(this.zaj);
        r7.addObject(this.zao);
        return r7.hash();
    }

    @KeepForSdk
    public boolean isForceCodeForRefreshToken() {
        return this.zak;
    }

    @KeepForSdk
    public boolean isIdTokenRequested() {
        return this.zai;
    }

    @KeepForSdk
    public boolean isServerAuthCodeRequested() {
        return this.zaj;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = this.zaf;
        int r4 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, r3);
        SafeParcelWriter.writeTypedList(r5, 2, getScopes(), false);
        SafeParcelWriter.writeParcelable(r5, 3, getAccount(), r6, false);
        SafeParcelWriter.writeBoolean(r5, 4, isIdTokenRequested());
        SafeParcelWriter.writeBoolean(r5, 5, isServerAuthCodeRequested());
        SafeParcelWriter.writeBoolean(r5, 6, isForceCodeForRefreshToken());
        SafeParcelWriter.writeString(r5, 7, getServerClientId(), false);
        SafeParcelWriter.writeString(r5, 8, this.zam, false);
        SafeParcelWriter.writeTypedList(r5, 9, getExtensions(), false);
        SafeParcelWriter.writeString(r5, 10, getLogSessionId(), false);
        SafeParcelWriter.finishObjectHeader(r5, r4);
    }

    @NonNull
    public final String zab() {
        JSONObject r3 = new JSONObject();
        JSONArray r4 = new JSONArray();     // Catch: JSONException -> L7
        ArrayList r5 = this.zag;     // Catch: JSONException -> L7
        Collections.sort(r5, zaq);     // Catch: JSONException -> L7
        Iterator r6 = r5.iterator();     // Catch: JSONException -> L7
    L5:
        if (r6.hasNext() == false) goto L9;
        r4.put(((Scope) r6.next()).getScopeUri());     // Catch: JSONException -> L7
        goto L5
    L9:
        r3.put("scopes", r4);     // Catch: JSONException -> L7
        Account r7 = this.zah;     // Catch: JSONException -> L7
        if (r7 == null) goto L12;
        r3.put("accountName", r7.name);     // Catch: JSONException -> L7
    L12:
        r3.put("idTokenRequested", this.zai);     // Catch: JSONException -> L7
        r3.put("forceCodeForRefreshToken", this.zak);     // Catch: JSONException -> L7
        r3.put("serverAuthRequested", this.zaj);     // Catch: JSONException -> L7
        if (TextUtils.isEmpty(this.zal) == true) goto L16;
        r3.put("serverClientId", this.zal);     // Catch: JSONException -> L7
    L16:
        if (TextUtils.isEmpty(this.zam) == true) goto L19;
        r3.put("hostedDomain", this.zam);     // Catch: JSONException -> L7
    L19:
        return r3.toString();
    L7:
        e = move-exception;
        throw new RuntimeException(e);
    }

    final /* synthetic */ ArrayList zad() {
        return this.zag;
    }

    final /* synthetic */ Account zae() {
        return this.zah;
    }

    final /* synthetic */ boolean zaf() {
        return this.zai;
    }

    final /* synthetic */ boolean zag() {
        return this.zaj;
    }

    final /* synthetic */ boolean zah() {
        return this.zak;
    }

    final /* synthetic */ String zai() {
        return this.zal;
    }

    final /* synthetic */ String zaj() {
        return this.zam;
    }

    final /* synthetic */ ArrayList zak() {
        return this.zan;
    }

    final /* synthetic */ String zal() {
        return this.zao;
    }

    @SafeParcelable.Constructor
    GoogleSignInOptions(@SafeParcelable.Param(id = 1) int r12, @SafeParcelable.Param(id = 2) ArrayList r13, @Nullable @SafeParcelable.Param(id = 3) Account r14, @SafeParcelable.Param(id = 4) boolean r15, @SafeParcelable.Param(id = 5) boolean r16, @SafeParcelable.Param(id = 6) boolean r17, @Nullable @SafeParcelable.Param(id = 7) String r18, @Nullable @SafeParcelable.Param(id = 8) String r19, @SafeParcelable.Param(id = 9) ArrayList r20, @Nullable @SafeParcelable.Param(id = 10) String r21) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, zam(r20), r21);
    }

    private GoogleSignInOptions(int r3, ArrayList r4, @Nullable Account r5, boolean r6, boolean r7, boolean r8, @Nullable String r9, @Nullable String r10, Map r11, @Nullable String r12) {
        this.zaf = r3;
        this.zag = r4;
        this.zah = r5;
        this.zai = r6;
        this.zaj = r7;
        this.zak = r8;
        this.zal = r9;
        this.zam = r10;
        this.zan = new ArrayList(r11.values());
        this.zap = r11;
        this.zao = r12;
    }
}
