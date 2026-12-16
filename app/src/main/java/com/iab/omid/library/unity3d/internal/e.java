package com.iab.omid.library.unity3d.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.unity3d.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.unity3d.weakreference.a f45925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f45926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f45927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f45928d;

    public e(View r3, FriendlyObstructionPurpose r4, @Nullable String r5) {
        this.f45925a = new com.iab.omid.library.unity3d.weakreference.a(r3);
        this.f45926b = r3.getClass().getCanonicalName();
        this.f45927c = r4;
        this.f45928d = r5;
    }

    public String a() {
        return this.f45928d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f45927c;
    }

    public com.iab.omid.library.unity3d.weakreference.a c() {
        return this.f45925a;
    }

    public String d() {
        return this.f45926b;
    }
}
