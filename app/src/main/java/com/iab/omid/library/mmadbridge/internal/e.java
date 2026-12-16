package com.iab.omid.library.mmadbridge.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.mmadbridge.weakreference.a f45789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f45790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f45791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f45792d;

    public e(View r3, FriendlyObstructionPurpose r4, @Nullable String r5) {
        this.f45789a = new com.iab.omid.library.mmadbridge.weakreference.a(r3);
        this.f45790b = r3.getClass().getCanonicalName();
        this.f45791c = r4;
        this.f45792d = r5;
    }

    public String a() {
        return this.f45792d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f45791c;
    }

    public com.iab.omid.library.mmadbridge.weakreference.a c() {
        return this.f45789a;
    }

    public String d() {
        return this.f45790b;
    }
}
