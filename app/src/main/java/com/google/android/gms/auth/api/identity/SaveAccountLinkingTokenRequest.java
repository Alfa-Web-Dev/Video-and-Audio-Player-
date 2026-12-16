package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "SaveAccountLinkingTokenRequestCreator")
public class SaveAccountLinkingTokenRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<SaveAccountLinkingTokenRequest> CREATOR = null;

    @NonNull
    public static final String EXTRA_TOKEN = "extra_token";

    @NonNull
    public static final String TOKEN_TYPE_AUTH_CODE = "auth_code";

    @SafeParcelable.Field(getter = "getConsentPendingIntent", id = 1)
    private final PendingIntent zba;

    @SafeParcelable.Field(getter = "getTokenType", id = 2)
    private final String zbb;

    @SafeParcelable.Field(getter = "getServiceId", id = 3)
    private final String zbc;

    @SafeParcelable.Field(getter = "getScopes", id = 4)
    private final List zbd;

    @Nullable
    @SafeParcelable.Field(getter = "getSessionId", id = 5)
    private final String zbe;

    @SafeParcelable.Field(getter = "getTheme", id = 6)
    private final int zbf;

    public static final class Builder {
        private PendingIntent zba;
        private String zbb;
        private String zbc;
        private List zbd;
        private String zbe;
        private int zbf;

        public Builder() {
            this.zbd = new ArrayList();
        }

        @NonNull
        public SaveAccountLinkingTokenRequest build() {
            boolean r3 = false;
            if (this.zba == null) goto L5;
            boolean r4 = true;
        L6:
            Preconditions.checkArgument(r4, "Consent PendingIntent cannot be null");
            Preconditions.checkArgument(SaveAccountLinkingTokenRequest.TOKEN_TYPE_AUTH_CODE.equals(this.zbb), "Invalid tokenType");
            Preconditions.checkArgument(!TextUtils.isEmpty(this.zbc), "serviceId cannot be null or empty");
            if (this.zbd == null) goto L9;
            r3 = true;
        L9:
            Preconditions.checkArgument(r3, "scopes cannot be null");
            return new SaveAccountLinkingTokenRequest(this.zba, this.zbb, this.zbc, this.zbd, this.zbe, this.zbf);
        L5:
            r4 = false;
            goto L6
        }

        @NonNull
        public Builder setConsentPendingIntent(@NonNull PendingIntent r3) {
            this.zba = r3;
            return this;
        }

        @NonNull
        public Builder setScopes(@NonNull List<String> r3) {
            this.zbd = r3;
            return this;
        }

        @NonNull
        public Builder setServiceId(@NonNull String r3) {
            this.zbc = r3;
            return this;
        }

        @NonNull
        public Builder setTokenType(@NonNull String r3) {
            this.zbb = r3;
            return this;
        }

        @NonNull
        public final Builder zba(@NonNull String r3) {
            this.zbe = r3;
            return this;
        }

        @NonNull
        public final Builder zbb(int r3) {
            this.zbf = r3;
            return this;
        }
    }

    static {
        CREATOR = new zbp();
    }

    @SafeParcelable.Constructor
    SaveAccountLinkingTokenRequest(@SafeParcelable.Param(id = 1) PendingIntent r3, @SafeParcelable.Param(id = 2) String r4, @SafeParcelable.Param(id = 3) String r5, @SafeParcelable.Param(id = 4) List r6, @Nullable @SafeParcelable.Param(id = 5) String r7, @SafeParcelable.Param(id = 6) int r8) {
        this.zba = r3;
        this.zbb = r4;
        this.zbc = r5;
        this.zbd = r6;
        this.zbe = r7;
        this.zbf = r8;
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }

    @NonNull
    public static Builder zba(@NonNull SaveAccountLinkingTokenRequest r3) {
        Preconditions.checkNotNull(r3);
        Builder r4 = builder();
        r4.setScopes(r3.getScopes());
        r4.setServiceId(r3.getServiceId());
        r4.setConsentPendingIntent(r3.getConsentPendingIntent());
        r4.setTokenType(r3.getTokenType());
        r4.zbb(r3.zbf);
        String r5 = r3.zbe;
        if (TextUtils.isEmpty(r5) == true) goto L5;
        r4.zba(r5);
    L5:
        return r4;
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof SaveAccountLinkingTokenRequest) == true) goto L5;
        return false;
    L5:
        SaveAccountLinkingTokenRequest r5 = (SaveAccountLinkingTokenRequest) r4;
        if (this.zbd.size() == r5.zbd.size()) goto L8;
    L22:
        return false;
    L8:
        if (this.zbd.containsAll(r5.zbd) == false) goto L22;
        if (Objects.equal(this.zba, r5.zba) == false) goto L22;
        if (Objects.equal(this.zbb, r5.zbb) == false) goto L22;
        if (Objects.equal(this.zbc, r5.zbc) == false) goto L22;
        if (Objects.equal(this.zbe, r5.zbe) == false) goto L22;
        if (this.zbf != r5.zbf) goto L22;
        return true;
    }

    @NonNull
    public PendingIntent getConsentPendingIntent() {
        return this.zba;
    }

    @NonNull
    public List<String> getScopes() {
        return this.zbd;
    }

    @NonNull
    public String getServiceId() {
        return this.zbc;
    }

    @NonNull
    public String getTokenType() {
        return this.zbb;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zba, this.zbb, this.zbc, this.zbd, this.zbe});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 1, getConsentPendingIntent(), r6, false);
        SafeParcelWriter.writeString(r5, 2, getTokenType(), false);
        SafeParcelWriter.writeString(r5, 3, getServiceId(), false);
        SafeParcelWriter.writeStringList(r5, 4, getScopes(), false);
        SafeParcelWriter.writeString(r5, 5, this.zbe, false);
        SafeParcelWriter.writeInt(r5, 6, this.zbf);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }
}
