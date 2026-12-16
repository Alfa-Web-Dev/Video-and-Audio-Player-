package com.iab.omid.library.vungle.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.vungle.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.vungle.weakreference.a f46078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f46079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f46080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f46081d;

    public e(View r3, FriendlyObstructionPurpose r4, @Nullable String r5) {
        this.f46078a = new com.iab.omid.library.vungle.weakreference.a(r3);
        this.f46079b = r3.getClass().getCanonicalName();
        this.f46080c = r4;
        this.f46081d = r5;
    }

    public String a() {
        return this.f46081d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f46080c;
    }

    public com.iab.omid.library.vungle.weakreference.a c() {
        return this.f46078a;
    }

    public String d() {
        return this.f46079b;
    }
}
