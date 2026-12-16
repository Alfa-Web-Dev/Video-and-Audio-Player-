package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "BeginSignInRequestCreator")
public final class BeginSignInRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<BeginSignInRequest> CREATOR = null;

    @SafeParcelable.Field(getter = "getPasswordRequestOptions", id = 1)
    private final PasswordRequestOptions zba;

    @SafeParcelable.Field(getter = "getGoogleIdTokenRequestOptions", id = 2)
    private final GoogleIdTokenRequestOptions zbb;

    @Nullable
    @SafeParcelable.Field(getter = "getSessionId", id = 3)
    private final String zbc;

    @SafeParcelable.Field(getter = "isAutoSelectEnabled", id = 4)
    private final boolean zbd;

    @SafeParcelable.Field(getter = "getTheme", id = 5)
    private final int zbe;

    @SafeParcelable.Field(getter = "getPasskeysRequestOptions", id = 6)
    private final PasskeysRequestOptions zbf;

    @SafeParcelable.Field(getter = "getPasskeyJsonRequestOptions", id = 7)
    private final PasskeyJsonRequestOptions zbg;

    public static final class Builder {
        private PasswordRequestOptions zba;
        private GoogleIdTokenRequestOptions zbb;
        private PasskeysRequestOptions zbc;
        private PasskeyJsonRequestOptions zbd;

        @Nullable
        private String zbe;
        private boolean zbf;
        private int zbg;

        public Builder() {
            PasswordRequestOptions.Builder r3 = PasswordRequestOptions.builder();
            r3.setSupported(false);
            this.zba = r3.build();
            GoogleIdTokenRequestOptions.Builder r4 = GoogleIdTokenRequestOptions.builder();
            r4.setSupported(false);
            this.zbb = r4.build();
            PasskeysRequestOptions.Builder r5 = PasskeysRequestOptions.builder();
            r5.setSupported(false);
            this.zbc = r5.build();
            PasskeyJsonRequestOptions.Builder r6 = PasskeyJsonRequestOptions.builder();
            r6.setSupported(false);
            this.zbd = r6.build();
        }

        @NonNull
        public BeginSignInRequest build() {
            return new BeginSignInRequest(this.zba, this.zbb, this.zbe, this.zbf, this.zbg, this.zbc, this.zbd);
        }

        @NonNull
        public Builder setAutoSelectEnabled(boolean r3) {
            this.zbf = r3;
            return this;
        }

        @NonNull
        public Builder setGoogleIdTokenRequestOptions(@NonNull GoogleIdTokenRequestOptions r3) {
            this.zbb = (GoogleIdTokenRequestOptions) Preconditions.checkNotNull(r3);
            return this;
        }

        @NonNull
        public Builder setPasskeyJsonSignInRequestOptions(@NonNull PasskeyJsonRequestOptions r3) {
            this.zbd = (PasskeyJsonRequestOptions) Preconditions.checkNotNull(r3);
            return this;
        }

        @NonNull
        @Deprecated
        public Builder setPasskeysSignInRequestOptions(@NonNull PasskeysRequestOptions r3) {
            this.zbc = (PasskeysRequestOptions) Preconditions.checkNotNull(r3);
            return this;
        }

        @NonNull
        public Builder setPasswordRequestOptions(@NonNull PasswordRequestOptions r3) {
            this.zba = (PasswordRequestOptions) Preconditions.checkNotNull(r3);
            return this;
        }

        @NonNull
        public final Builder zba(@NonNull String r3) {
            this.zbe = r3;
            return this;
        }

        @NonNull
        public final Builder zbb(int r3) {
            this.zbg = r3;
            return this;
        }
    }

    @SafeParcelable.Class(creator = "GoogleIdTokenRequestOptionsCreator")
    public static final class GoogleIdTokenRequestOptions extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<GoogleIdTokenRequestOptions> CREATOR = null;

        @SafeParcelable.Field(getter = "isSupported", id = 1)
        private final boolean zba;

        @Nullable
        @SafeParcelable.Field(getter = "getServerClientId", id = 2)
        private final String zbb;

        @Nullable
        @SafeParcelable.Field(getter = "getNonce", id = 3)
        private final String zbc;

        @SafeParcelable.Field(getter = "filterByAuthorizedAccounts", id = 4)
        private final boolean zbd;

        @Nullable
        @SafeParcelable.Field(getter = "getLinkedServiceId", id = 5)
        private final String zbe;

        @Nullable
        @SafeParcelable.Field(getter = "getIdTokenDepositionScopes", id = 6)
        private final List zbf;

        @SafeParcelable.Field(getter = "requestVerifiedPhoneNumber", id = 7)
        private final boolean zbg;

        public static final class Builder {
            private boolean zba;

            @Nullable
            private String zbb;

            @Nullable
            private String zbc;
            private boolean zbd;

            @Nullable
            private String zbe;

            @Nullable
            private List zbf;
            private boolean zbg;

            public Builder() {
                this.zba = false;
                this.zbb = null;
                this.zbc = null;
                this.zbd = true;
                this.zbe = null;
                this.zbf = null;
                this.zbg = false;
            }

            @NonNull
            public Builder associateLinkedAccounts(@NonNull String r3, @Nullable List<String> r4) {
                this.zbe = (String) Preconditions.checkNotNull(r3, "linkedServiceId must be provided if you want to associate linked accounts.");
                this.zbf = r4;
                return this;
            }

            @NonNull
            public GoogleIdTokenRequestOptions build() {
                return new GoogleIdTokenRequestOptions(this.zba, this.zbb, this.zbc, this.zbd, this.zbe, this.zbf, this.zbg);
            }

            @NonNull
            public Builder setFilterByAuthorizedAccounts(boolean r3) {
                this.zbd = r3;
                return this;
            }

            @NonNull
            public Builder setNonce(@Nullable String r3) {
                this.zbc = r3;
                return this;
            }

            @NonNull
            @Deprecated
            public Builder setRequestVerifiedPhoneNumber(boolean r3) {
                this.zbg = r3;
                return this;
            }

            @NonNull
            public Builder setServerClientId(@NonNull String r3) {
                this.zbb = Preconditions.checkNotEmpty(r3);
                return this;
            }

            @NonNull
            public Builder setSupported(boolean r3) {
                this.zba = r3;
                return this;
            }
        }

        static {
            CREATOR = new zbl();
        }

        @SafeParcelable.Constructor
        GoogleIdTokenRequestOptions(@SafeParcelable.Param(id = 1) boolean r3, @Nullable @SafeParcelable.Param(id = 2) String r4, @Nullable @SafeParcelable.Param(id = 3) String r5, @SafeParcelable.Param(id = 4) boolean r6, @Nullable @SafeParcelable.Param(id = 5) String r7, @Nullable @SafeParcelable.Param(id = 6) List r8, @SafeParcelable.Param(id = 7) boolean r9) {
            boolean r10 = true;
            if (r6 == false) goto L7;
            if (r9 == false) goto L7;
            r10 = false;
        L7:
            Preconditions.checkArgument(r10, "filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.");
            this.zba = r3;
            if (r3 == false) goto L10;
            Preconditions.checkNotNull(r4, "serverClientId must be provided if Google ID tokens are requested");
        L10:
            this.zbb = r4;
            this.zbc = r5;
            this.zbd = r6;
            Parcelable.Creator<BeginSignInRequest> r11 = BeginSignInRequest.CREATOR;
            ArrayList r12 = null;
            if (r8 != null) goto L13;
        L16:
            this.zbf = r12;
            this.zbe = r7;
            this.zbg = r9;
            return;
        L13:
            if (r8.isEmpty() == true) goto L16;
            r12 = new ArrayList(r8);
            Collections.sort(r12);
            goto L16
        }

        @NonNull
        public static Builder builder() {
            return new Builder();
        }

        public boolean equals(@Nullable Object r4) {
            if ((r4 instanceof GoogleIdTokenRequestOptions) == true) goto L5;
            return false;
        L5:
            GoogleIdTokenRequestOptions r5 = (GoogleIdTokenRequestOptions) r4;
            if (this.zba == r5.zba) goto L8;
        L21:
            return false;
        L8:
            if (Objects.equal(this.zbb, r5.zbb) == false) goto L21;
            if (Objects.equal(this.zbc, r5.zbc) == false) goto L21;
            if (this.zbd != r5.zbd) goto L21;
            if (Objects.equal(this.zbe, r5.zbe) == false) goto L21;
            if (Objects.equal(this.zbf, r5.zbf) == false) goto L21;
            if (this.zbg != r5.zbg) goto L21;
            return true;
        }

        public boolean filterByAuthorizedAccounts() {
            return this.zbd;
        }

        @Nullable
        public List<String> getIdTokenDepositionScopes() {
            return this.zbf;
        }

        @Nullable
        public String getLinkedServiceId() {
            return this.zbe;
        }

        @Nullable
        public String getNonce() {
            return this.zbc;
        }

        @Nullable
        public String getServerClientId() {
            return this.zbb;
        }

        public int hashCode() {
            return Objects.hashCode(new Object[]{Boolean.valueOf(this.zba), this.zbb, this.zbc, Boolean.valueOf(this.zbd), this.zbe, this.zbf, Boolean.valueOf(this.zbg)});
        }

        public boolean isSupported() {
            return this.zba;
        }

        @Deprecated
        public boolean requestVerifiedPhoneNumber() {
            return this.zbg;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel r4, int r5) {
            int r6 = SafeParcelWriter.beginObjectHeader(r4);
            SafeParcelWriter.writeBoolean(r4, 1, isSupported());
            SafeParcelWriter.writeString(r4, 2, getServerClientId(), false);
            SafeParcelWriter.writeString(r4, 3, getNonce(), false);
            SafeParcelWriter.writeBoolean(r4, 4, filterByAuthorizedAccounts());
            SafeParcelWriter.writeString(r4, 5, getLinkedServiceId(), false);
            SafeParcelWriter.writeStringList(r4, 6, getIdTokenDepositionScopes(), false);
            SafeParcelWriter.writeBoolean(r4, 7, requestVerifiedPhoneNumber());
            SafeParcelWriter.finishObjectHeader(r4, r6);
        }
    }

    @SafeParcelable.Class(creator = "PasskeyJsonRequestOptionsCreator")
    public static final class PasskeyJsonRequestOptions extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<PasskeyJsonRequestOptions> CREATOR = null;

        @SafeParcelable.Field(getter = "isSupported", id = 1)
        private final boolean zba;

        @SafeParcelable.Field(getter = "getRequestJson", id = 2)
        private final String zbb;

        public static final class Builder {
            private boolean zba;
            private String zbb;

            public Builder() {
                this.zba = false;
            }

            @NonNull
            public PasskeyJsonRequestOptions build() {
                return new PasskeyJsonRequestOptions(this.zba, this.zbb);
            }

            @NonNull
            public Builder setRequestJson(@NonNull String r3) {
                this.zbb = r3;
                return this;
            }

            @NonNull
            public Builder setSupported(boolean r3) {
                this.zba = r3;
                return this;
            }
        }

        static {
            CREATOR = new zbm();
        }

        @SafeParcelable.Constructor
        PasskeyJsonRequestOptions(@SafeParcelable.Param(id = 1) boolean r3, @SafeParcelable.Param(id = 2) String r4) {
            if (r3 == false) goto L5;
            Preconditions.checkNotNull(r4);
        L5:
            this.zba = r3;
            this.zbb = r4;
        }

        @NonNull
        public static Builder builder() {
            return new Builder();
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof PasskeyJsonRequestOptions) == true) goto L8;
            return false;
        L8:
            PasskeyJsonRequestOptions r6 = (PasskeyJsonRequestOptions) r5;
            if (this.zba == r6.zba) goto L11;
        L13:
            return false;
        L11:
            if (Objects.equal(this.zbb, r6.zbb) == false) goto L13;
            return true;
        }

        @NonNull
        public String getRequestJson() {
            return this.zbb;
        }

        public int hashCode() {
            return Objects.hashCode(new Object[]{Boolean.valueOf(this.zba), this.zbb});
        }

        public boolean isSupported() {
            return this.zba;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel r4, int r5) {
            int r6 = SafeParcelWriter.beginObjectHeader(r4);
            SafeParcelWriter.writeBoolean(r4, 1, isSupported());
            SafeParcelWriter.writeString(r4, 2, getRequestJson(), false);
            SafeParcelWriter.finishObjectHeader(r4, r6);
        }
    }

    @SafeParcelable.Class(creator = "PasskeysRequestOptionsCreator")
    @Deprecated
    public static final class PasskeysRequestOptions extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<PasskeysRequestOptions> CREATOR = null;

        @SafeParcelable.Field(getter = "isSupported", id = 1)
        private final boolean zba;

        @SafeParcelable.Field(getter = "getChallenge", id = 2)
        private final byte[] zbb;

        @SafeParcelable.Field(getter = "getRpId", id = 3)
        private final String zbc;

        public static final class Builder {
            private boolean zba;
            private byte[] zbb;
            private String zbc;

            public Builder() {
                this.zba = false;
            }

            @NonNull
            public PasskeysRequestOptions build() {
                return new PasskeysRequestOptions(this.zba, this.zbb, this.zbc);
            }

            @NonNull
            public Builder setChallenge(@NonNull byte[] r3) {
                this.zbb = r3;
                return this;
            }

            @NonNull
            public Builder setRpId(@NonNull String r3) {
                this.zbc = r3;
                return this;
            }

            @NonNull
            public Builder setSupported(boolean r3) {
                this.zba = r3;
                return this;
            }
        }

        static {
            CREATOR = new zbn();
        }

        @SafeParcelable.Constructor
        PasskeysRequestOptions(@SafeParcelable.Param(id = 1) boolean r3, @SafeParcelable.Param(id = 2) byte[] r4, @SafeParcelable.Param(id = 3) String r5) {
            if (r3 == false) goto L5;
            Preconditions.checkNotNull(r4);
            Preconditions.checkNotNull(r5);
        L5:
            this.zba = r3;
            this.zbb = r4;
            this.zbc = r5;
        }

        @NonNull
        public static Builder builder() {
            return new Builder();
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof PasskeysRequestOptions) == true) goto L8;
            return false;
        L8:
            PasskeysRequestOptions r6 = (PasskeysRequestOptions) r5;
            if (this.zba == r6.zba) goto L11;
        L18:
            return false;
        L11:
            if (Arrays.equals(this.zbb, r6.zbb) == false) goto L18;
            String r3 = this.zbc;
            String r7 = r6.zbc;
            if (r3 == r7) goto L17;
            if (r3 == null) goto L18;
            if (r3.equals(r7) == false) goto L18;
        L17:
            return true;
        }

        @NonNull
        public byte[] getChallenge() {
            return this.zbb;
        }

        @NonNull
        public String getRpId() {
            return this.zbc;
        }

        public int hashCode() {
            return (Arrays.hashCode(new Object[]{Boolean.valueOf(this.zba), this.zbc}) * 31) + Arrays.hashCode(this.zbb);
        }

        public boolean isSupported() {
            return this.zba;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel r4, int r5) {
            int r6 = SafeParcelWriter.beginObjectHeader(r4);
            SafeParcelWriter.writeBoolean(r4, 1, isSupported());
            SafeParcelWriter.writeByteArray(r4, 2, getChallenge(), false);
            SafeParcelWriter.writeString(r4, 3, getRpId(), false);
            SafeParcelWriter.finishObjectHeader(r4, r6);
        }
    }

    @SafeParcelable.Class(creator = "PasswordRequestOptionsCreator")
    public static final class PasswordRequestOptions extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<PasswordRequestOptions> CREATOR = null;

        @SafeParcelable.Field(getter = "isSupported", id = 1)
        private final boolean zba;

        public static final class Builder {
            private boolean zba;

            public Builder() {
                this.zba = false;
            }

            @NonNull
            public PasswordRequestOptions build() {
                return new PasswordRequestOptions(this.zba);
            }

            @NonNull
            public Builder setSupported(boolean r3) {
                this.zba = r3;
                return this;
            }
        }

        static {
            CREATOR = new zbo();
        }

        @SafeParcelable.Constructor
        PasswordRequestOptions(@SafeParcelable.Param(id = 1) boolean r3) {
            this.zba = r3;
        }

        @NonNull
        public static Builder builder() {
            return new Builder();
        }

        public boolean equals(@Nullable Object r3) {
            if ((r3 instanceof PasswordRequestOptions) == true) goto L6;
            return false;
        L6:
            if (this.zba != ((PasswordRequestOptions) r3).zba) goto L9;
            return true;
        L9:
            return false;
        }

        public int hashCode() {
            return Objects.hashCode(new Object[]{Boolean.valueOf(this.zba)});
        }

        public boolean isSupported() {
            return this.zba;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel r3, int r4) {
            int r5 = SafeParcelWriter.beginObjectHeader(r3);
            SafeParcelWriter.writeBoolean(r3, 1, isSupported());
            SafeParcelWriter.finishObjectHeader(r3, r5);
        }
    }

    static {
        CREATOR = new zbf();
    }

    @SafeParcelable.Constructor
    BeginSignInRequest(@SafeParcelable.Param(id = 1) PasswordRequestOptions r3, @SafeParcelable.Param(id = 2) GoogleIdTokenRequestOptions r4, @Nullable @SafeParcelable.Param(id = 3) String r5, @SafeParcelable.Param(id = 4) boolean r6, @SafeParcelable.Param(id = 5) int r7, @Nullable @SafeParcelable.Param(id = 6) PasskeysRequestOptions r8, @Nullable @SafeParcelable.Param(id = 7) PasskeyJsonRequestOptions r9) {
        this.zba = (PasswordRequestOptions) Preconditions.checkNotNull(r3);
        this.zbb = (GoogleIdTokenRequestOptions) Preconditions.checkNotNull(r4);
        this.zbc = r5;
        this.zbd = r6;
        this.zbe = r7;
        if (r8 != null) goto L5;
        PasskeysRequestOptions.Builder r10 = PasskeysRequestOptions.builder();
        r10.setSupported(false);
        r8 = r10.build();
    L5:
        this.zbf = r8;
        if (r9 != null) goto L8;
        PasskeyJsonRequestOptions.Builder r11 = PasskeyJsonRequestOptions.builder();
        r11.setSupported(false);
        r9 = r11.build();
    L8:
        this.zbg = r9;
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }

    @NonNull
    public static Builder zba(@NonNull BeginSignInRequest r3) {
        Preconditions.checkNotNull(r3);
        Builder r4 = builder();
        r4.setGoogleIdTokenRequestOptions(r3.getGoogleIdTokenRequestOptions());
        r4.setPasswordRequestOptions(r3.getPasswordRequestOptions());
        r4.setPasskeysSignInRequestOptions(r3.getPasskeysRequestOptions());
        r4.setPasskeyJsonSignInRequestOptions(r3.getPasskeyJsonRequestOptions());
        r4.setAutoSelectEnabled(r3.zbd);
        r4.zbb(r3.zbe);
        String r5 = r3.zbc;
        if (r5 == null) goto L5;
        r4.zba(r5);
    L5:
        return r4;
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof BeginSignInRequest) == true) goto L5;
        return false;
    L5:
        BeginSignInRequest r5 = (BeginSignInRequest) r4;
        if (Objects.equal(this.zba, r5.zba) == true) goto L8;
    L21:
        return false;
    L8:
        if (Objects.equal(this.zbb, r5.zbb) == false) goto L21;
        if (Objects.equal(this.zbf, r5.zbf) == false) goto L21;
        if (Objects.equal(this.zbg, r5.zbg) == false) goto L21;
        if (Objects.equal(this.zbc, r5.zbc) == false) goto L21;
        if (this.zbd != r5.zbd) goto L21;
        if (this.zbe != r5.zbe) goto L21;
        return true;
    }

    @NonNull
    public GoogleIdTokenRequestOptions getGoogleIdTokenRequestOptions() {
        return this.zbb;
    }

    @NonNull
    public PasskeyJsonRequestOptions getPasskeyJsonRequestOptions() {
        return this.zbg;
    }

    @NonNull
    public PasskeysRequestOptions getPasskeysRequestOptions() {
        return this.zbf;
    }

    @NonNull
    public PasswordRequestOptions getPasswordRequestOptions() {
        return this.zba;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zba, this.zbb, this.zbf, this.zbg, this.zbc, Boolean.valueOf(this.zbd)});
    }

    public boolean isAutoSelectEnabled() {
        return this.zbd;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 1, getPasswordRequestOptions(), r6, false);
        SafeParcelWriter.writeParcelable(r5, 2, getGoogleIdTokenRequestOptions(), r6, false);
        SafeParcelWriter.writeString(r5, 3, this.zbc, false);
        SafeParcelWriter.writeBoolean(r5, 4, isAutoSelectEnabled());
        SafeParcelWriter.writeInt(r5, 5, this.zbe);
        SafeParcelWriter.writeParcelable(r5, 6, getPasskeysRequestOptions(), r6, false);
        SafeParcelWriter.writeParcelable(r5, 7, getPasskeyJsonRequestOptions(), r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }
}
