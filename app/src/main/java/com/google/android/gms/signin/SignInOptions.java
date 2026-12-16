package com.google.android.gms.signin;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class SignInOptions implements Api.ApiOptions.Optional {

    @NonNull
    public static final SignInOptions zaa = null;
    private final boolean zab;
    private final boolean zac;

    @Nullable
    private final String zad;
    private final boolean zae;

    @Nullable
    private final String zaf;

    @Nullable
    private final String zag;
    private final boolean zah;

    @Nullable
    private final Long zai;

    @Nullable
    private final Long zaj;

    static {
        zaa = new SignInOptions(false, false, null, false, null, null, false, null, null);
    }

    private SignInOptions(boolean r3, boolean r4, @Nullable String r5, boolean r6, @Nullable String r7, @Nullable String r8, boolean r9, @Nullable Long r10, @Nullable Long r11) {
        this.zab = false;
        this.zac = false;
        this.zad = null;
        this.zae = false;
        this.zah = false;
        this.zaf = null;
        this.zag = null;
        this.zai = null;
        this.zaj = null;
    }

    public final boolean equals(@Nullable Object r4) {
        if (r4 != this) goto L6;
        return true;
    L6:
        if ((r4 instanceof SignInOptions) == true) goto L9;
        return false;
    L9:
        if (Objects.equal(null, null) == true) goto L11;
    L19:
        return false;
    L11:
        if (Objects.equal(null, null) == false) goto L19;
        if (Objects.equal(null, null) == false) goto L19;
        if (Objects.equal(null, null) == false) goto L19;
        if (Objects.equal(null, null) == false) goto L19;
        return true;
    }

    public final int hashCode() {
        Boolean r3 = Boolean.FALSE;
        return Objects.hashCode(new Object[]{r3, r3, null, r3, r3, null, null, null, null});
    }
}
