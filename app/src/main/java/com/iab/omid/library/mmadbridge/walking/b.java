package com.iab.omid.library.mmadbridge.walking;

import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.mmadbridge.walking.async.d;
import com.iab.omid.library.mmadbridge.walking.async.e;
import com.iab.omid.library.mmadbridge.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class b implements com.iab.omid.library.mmadbridge.walking.async.b.InterfaceC0207b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f45876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.mmadbridge.walking.async.c f45877b;

    public b(com.iab.omid.library.mmadbridge.walking.async.c r3) {
        this.f45877b = r3;
    }

    @Override // com.iab.omid.library.mmadbridge.walking.async.b.InterfaceC0207b
    @VisibleForTesting
    public JSONObject a() {
        return this.f45876a;
    }

    public void b() {
        this.f45877b.b(new d(this));
    }

    @Override // com.iab.omid.library.mmadbridge.walking.async.b.InterfaceC0207b
    @VisibleForTesting
    public void a(JSONObject r3) {
        this.f45876a = r3;
    }

    public void b(JSONObject r8, HashSet<String> r9, long r10) {
        this.f45877b.b(new f(this, r9, r8, r10));
    }

    public void a(JSONObject r8, HashSet<String> r9, long r10) {
        this.f45877b.b(new e(this, r9, r8, r10));
    }
}
