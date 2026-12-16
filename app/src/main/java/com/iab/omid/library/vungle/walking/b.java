package com.iab.omid.library.vungle.walking;

import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.vungle.walking.async.d;
import com.iab.omid.library.vungle.walking.async.e;
import com.iab.omid.library.vungle.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class b implements com.iab.omid.library.vungle.walking.async.b.InterfaceC0218b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f46174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.vungle.walking.async.c f46175b;

    public b(com.iab.omid.library.vungle.walking.async.c r3) {
        this.f46175b = r3;
    }

    @Override // com.iab.omid.library.vungle.walking.async.b.InterfaceC0218b
    @VisibleForTesting
    public JSONObject a() {
        return this.f46174a;
    }

    public void b() {
        this.f46175b.b(new d(this));
    }

    @Override // com.iab.omid.library.vungle.walking.async.b.InterfaceC0218b
    @VisibleForTesting
    public void a(JSONObject r3) {
        this.f46174a = r3;
    }

    public void b(JSONObject r8, HashSet<String> r9, long r10) {
        this.f46175b.b(new f(this, r9, r8, r10));
    }

    public void a(JSONObject r8, HashSet<String> r9, long r10) {
        this.f46175b.b(new e(this, r9, r8, r10));
    }
}
