package com.iab.omid.library.inmobi.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.inmobi.weakreference.a f45654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f45655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f45656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f45657d;

    public e(View r3, FriendlyObstructionPurpose r4, @Nullable String r5) {
        this.f45654a = new com.iab.omid.library.inmobi.weakreference.a(r3);
        this.f45655b = r3.getClass().getCanonicalName();
        this.f45656c = r4;
        this.f45657d = r5;
    }

    public String a() {
        return this.f45657d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f45656c;
    }

    public com.iab.omid.library.inmobi.weakreference.a c() {
        return this.f45654a;
    }

    public String d() {
        return this.f45655b;
    }
}
