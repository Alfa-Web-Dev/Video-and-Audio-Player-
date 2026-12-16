package com.google.firebase.functions;

import com.google.firebase.functions.dagger.internal.DaggerGenerated;
import com.google.firebase.functions.dagger.internal.Factory;
import com.google.firebase.functions.dagger.internal.QualifierMetadata;
import com.google.firebase.functions.dagger.internal.ScopeMetadata;
import com.google.firebase.inject.Deferred;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
@QualifierMetadata
@DaggerGenerated
@ScopeMetadata
public final class FirebaseContextProvider_Factory implements Factory<FirebaseContextProvider> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f43879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f43880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f43881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f43882d;

    public FirebaseContextProvider_Factory(Provider r3, Provider r4, Provider r5, Provider r6) {
        this.f43879a = r3;
        this.f43880b = r4;
        this.f43881c = r5;
        this.f43882d = r6;
    }

    public static FirebaseContextProvider_Factory a(Provider r3, Provider r4, Provider r5, Provider r6) {
        return new FirebaseContextProvider_Factory(r3, r4, r5, r6);
    }

    public static FirebaseContextProvider c(com.google.firebase.inject.Provider r3, com.google.firebase.inject.Provider r4, Deferred r5, Executor r6) {
        return new FirebaseContextProvider(r3, r4, r5, r6);
    }

    public FirebaseContextProvider b() {
        return c((com.google.firebase.inject.Provider) this.f43879a.get(), (com.google.firebase.inject.Provider) this.f43880b.get(), (Deferred) this.f43881c.get(), (Executor) this.f43882d.get());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
