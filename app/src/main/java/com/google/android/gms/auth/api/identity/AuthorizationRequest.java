package com.google.android.gms.auth.api.identity;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "AuthorizationRequestCreator")
public class AuthorizationRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthorizationRequest> CREATOR = null;

    @SafeParcelable.Field(getter = "getRequestedScopes", id = 1)
    private final List zba;

    @Nullable
    @SafeParcelable.Field(getter = "getServerClientId", id = 2)
    private final String zbb;

    @SafeParcelable.Field(getter = "isOfflineAccessRequested", id = 3)
    private final boolean zbc;

    @SafeParcelable.Field(getter = "isIdTokenRequested", id = 4)
    private final boolean zbd;

    @Nullable
    @SafeParcelable.Field(getter = "getAccount", id = 5)
    private final Account zbe;

    @Nullable
    @SafeParcelable.Field(getter = "getHostedDomain", id = 6)
    private final String zbf;

    @Nullable
    @SafeParcelable.Field(getter = "getSessionId", id = 7)
    private final String zbg;

    @SafeParcelable.Field(getter = "isForceCodeForRefreshToken", id = 8)
    private final boolean zbh;

    public static final class Builder {
        private List zba;

        @Nullable
        private String zbb;
        private boolean zbc;
        private boolean zbd;

        @Nullable
        private Account zbe;

        @Nullable
        private String zbf;

        @Nullable
        private String zbg;
        private boolean zbh;

        public Builder() {
        }

        private final String zbc(String r3) {
            Preconditions.checkNotNull(r3);
            String r4 = this.zbb;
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
        public AuthorizationRequest build() {
            return new AuthorizationRequest(this.zba, this.zbb, this.zbc, this.zbd, this.zbe, this.zbf, this.zbg, this.zbh);
        }

        @NonNull
        public Builder filterByHostedDomain(@NonNull String r3) {
            this.zbf = Preconditions.checkNotEmpty(r3);
            return this;
        }

        @NonNull
        public Builder requestOfflineAccess(@NonNull String r3) {
            requestOfflineAccess(r3, false);
            return this;
        }

        @NonNull
        public Builder setAccount(@NonNull Account r3) {
            this.zbe = (Account) Preconditions.checkNotNull(r3);
            return this;
        }

        @NonNull
        public Builder setRequestedScopes(@NonNull List<Scope> r3) {
            boolean r4 = false;
            if (r3 != null) goto L5;
        L7:
            Preconditions.checkArgument(r4, "requestedScopes cannot be null or empty");
            this.zba = r3;
            return this;
        L5:
            if (r3.isEmpty() == true) goto L7;
            r4 = true;
            goto L7
        }

        @NonNull
        @ShowFirstParty
        public final Builder zba(@NonNull String r3) {
            zbc(r3);
            this.zbb = r3;
            this.zbd = true;
            return this;
        }

        @NonNull
        public final Builder zbb(@NonNull String r3) {
            this.zbg = r3;
            return this;
        }

        @NonNull
        public Builder requestOfflineAccess(@NonNull String r3, boolean r4) {
            zbc(r3);
            this.zbb = r3;
            this.zbc = true;
            this.zbh = r4;
            return this;
        }
    }

    static {
        CREATOR = new zbd();
    }

    @SafeParcelable.Constructor
    AuthorizationRequest(@SafeParcelable.Param(id = 1) List r3, @Nullable @SafeParcelable.Param(id = 2) String r4, @SafeParcelable.Param(id = 3) boolean r5, @SafeParcelable.Param(id = 4) boolean r6, @Nullable @SafeParcelable.Param(id = 5) Account r7, @Nullable @SafeParcelable.Param(id = 6) String r8, @Nullable @SafeParcelable.Param(id = 7) String r9, @SafeParcelable.Param(id = 8) boolean r10) {
        boolean r11 = false;
        if (r3 != null) goto L5;
    L7:
        Preconditions.checkArgument(r11, "requestedScopes cannot be null or empty");
        this.zba = r3;
        this.zbb = r4;
        this.zbc = r5;
        this.zbd = r6;
        this.zbe = r7;
        this.zbf = r8;
        this.zbg = r9;
        this.zbh = r10;
        return;
    L5:
        if (r3.isEmpty() == true) goto L7;
        r11 = true;
        goto L7
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }

    @NonNull
    public static Builder zba(@NonNull AuthorizationRequest r6) {
        Preconditions.checkNotNull(r6);
        Builder r3 = builder();
        r3.setRequestedScopes(r6.getRequestedScopes());
        boolean r4 = r6.isForceCodeForRefreshToken();
        String r5 = r6.getHostedDomain();
        Account r7 = r6.getAccount();
        String r8 = r6.getServerClientId();
        String r9 = r6.zbg;
        if (r9 == null) goto L5;
        r3.zbb(r9);
    L5:
        if (r5 == null) goto L7;
        r3.filterByHostedDomain(r5);
    L7:
        if (r7 == null) goto L10;
        r3.setAccount(r7);
    L10:
        if (r6.zbd == false) goto L14;
        if (r8 == null) goto L14;
        r3.zba(r8);
    L14:
        if (r6.isOfflineAccessRequested() == false) goto L17;
        if (r8 == null) goto L17;
        r3.requestOfflineAccess(r8, r4);
    L17:
        return r3;
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof AuthorizationRequest) == true) goto L5;
        return false;
    L5:
        AuthorizationRequest r5 = (AuthorizationRequest) r4;
        if (this.zba.size() == r5.zba.size()) goto L8;
    L26:
        return false;
    L8:
        if (this.zba.containsAll(r5.zba) == false) goto L26;
        if (this.zbc != r5.zbc) goto L26;
        if (this.zbh != r5.zbh) goto L26;
        if (this.zbd != r5.zbd) goto L26;
        if (Objects.equal(this.zbb, r5.zbb) == false) goto L26;
        if (Objects.equal(this.zbe, r5.zbe) == false) goto L26;
        if (Objects.equal(this.zbf, r5.zbf) == false) goto L26;
        if (Objects.equal(this.zbg, r5.zbg) == false) goto L26;
        return true;
    }

    @Nullable
    public Account getAccount() {
        return this.zbe;
    }

    @Nullable
    public String getHostedDomain() {
        return this.zbf;
    }

    @NonNull
    public List<Scope> getRequestedScopes() {
        return this.zba;
    }

    @Nullable
    public String getServerClientId() {
        return this.zbb;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zba, this.zbb, Boolean.valueOf(this.zbc), Boolean.valueOf(this.zbh), Boolean.valueOf(this.zbd), this.zbe, this.zbf, this.zbg});
    }

    public boolean isForceCodeForRefreshToken() {
        return this.zbh;
    }

    public boolean isOfflineAccessRequested() {
        return this.zbc;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeTypedList(r5, 1, getRequestedScopes(), false);
        SafeParcelWriter.writeString(r5, 2, getServerClientId(), false);
        SafeParcelWriter.writeBoolean(r5, 3, isOfflineAccessRequested());
        SafeParcelWriter.writeBoolean(r5, 4, this.zbd);
        SafeParcelWriter.writeParcelable(r5, 5, getAccount(), r6, false);
        SafeParcelWriter.writeString(r5, 6, getHostedDomain(), false);
        SafeParcelWriter.writeString(r5, 7, this.zbg, false);
        SafeParcelWriter.writeBoolean(r5, 8, isForceCodeForRefreshToken());
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }
}
