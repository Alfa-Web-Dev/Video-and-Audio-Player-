package com.iab.omid.library.bytedance2.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.bytedance2.weakreference.a f45518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f45519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f45520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f45521d;

    public e(View r3, FriendlyObstructionPurpose r4, @Nullable String r5) {
        this.f45518a = new com.iab.omid.library.bytedance2.weakreference.a(r3);
        this.f45519b = r3.getClass().getCanonicalName();
        this.f45520c = r4;
        this.f45521d = r5;
    }

    public String a() {
        return this.f45521d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f45520c;
    }

    public com.iab.omid.library.bytedance2.weakreference.a c() {
        return this.f45518a;
    }

    public String d() {
        return this.f45519b;
    }
}
