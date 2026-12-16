package com.iab.omid.library.vungle.adsession;

import androidx.annotation.NonNull;
import com.iab.omid.library.vungle.utils.g;

/* JADX INFO: loaded from: classes5.dex */
public final class UniversalAdId {
    private final String idRegistry;
    private final String universalAdIdValue;

    private UniversalAdId(String r3, String r4) {
        this.universalAdIdValue = r3;
        this.idRegistry = r4;
    }

    public static UniversalAdId createUniversalAdId(String r3, String r4) {
        g.a(r3, "UniversalADID is null or empty");
        g.a(r4, "UniversalADID registry is null or empty");
        return new UniversalAdId(r3, r4);
    }

    @NonNull
    public String toString() {
        return String.format("%s; %s", new Object[]{this.universalAdIdValue, this.idRegistry});
    }
}
