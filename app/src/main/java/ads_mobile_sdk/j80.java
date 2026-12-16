package ads_mobile_sdk;

import android.content.Context;
import java.util.Optional;

/* JADX INFO: loaded from: classes.dex */
public final class j80 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f7606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f7607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n03 f7608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n03 f7609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n03 f7610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n03 f7611f;

    public j80(ok1 r3, n03 r4, n03 r5, n03 r6, n03 r7, n03 r8) {
        this.f7606a = r3;
        this.f7607b = r4;
        this.f7608c = r5;
        this.f7609d = r6;
        this.f7610e = r7;
        this.f7611f = r8;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new i80((Context) this.f7606a.get(), (String) this.f7607b.get(), (String) this.f7608c.get(), (fn) this.f7609d.get(), (Optional) this.f7610e.get(), (zy) this.f7611f.get());
    }
}
