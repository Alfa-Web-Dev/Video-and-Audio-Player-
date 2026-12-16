package com.iab.omid.library.unity3d.walking;

import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.unity3d.walking.async.d;
import com.iab.omid.library.unity3d.walking.async.e;
import com.iab.omid.library.unity3d.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class b implements com.iab.omid.library.unity3d.walking.async.b.InterfaceC0211b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f46004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.unity3d.walking.async.c f46005b;

    public b(com.iab.omid.library.unity3d.walking.async.c r3) {
        this.f46005b = r3;
    }

    @Override // com.iab.omid.library.unity3d.walking.async.b.InterfaceC0211b
    @VisibleForTesting
    public JSONObject a() {
        return this.f46004a;
    }

    public void b() {
        this.f46005b.b(new d(this));
    }

    @Override // com.iab.omid.library.unity3d.walking.async.b.InterfaceC0211b
    @VisibleForTesting
    public void a(JSONObject r3) {
        this.f46004a = r3;
    }

    public void b(JSONObject r8, HashSet<String> r9, long r10) {
        this.f46005b.b(new f(this, r9, r8, r10));
    }

    public void a(JSONObject r8, HashSet<String> r9, long r10) {
        this.f46005b.b(new e(this, r9, r8, r10));
    }
}
