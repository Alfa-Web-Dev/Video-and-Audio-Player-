package com.google.firebase.functions;

import com.google.firebase.functions.dagger.internal.DaggerGenerated;
import com.google.firebase.functions.dagger.internal.Factory;
import com.google.firebase.functions.dagger.internal.QualifierMetadata;
import com.google.firebase.functions.dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
@QualifierMetadata
@DaggerGenerated
@ScopeMetadata
public final class FunctionsMultiResourceComponent_Factory implements Factory<FunctionsMultiResourceComponent> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f43923a;

    public FunctionsMultiResourceComponent_Factory(Provider r3) {
        this.f43923a = r3;
    }

    public static FunctionsMultiResourceComponent_Factory a(Provider r3) {
        return new FunctionsMultiResourceComponent_Factory(r3);
    }

    public static FunctionsMultiResourceComponent c(FunctionsMultiResourceComponent.FirebaseFunctionsFactory r3) {
        return new FunctionsMultiResourceComponent(r3);
    }

    public FunctionsMultiResourceComponent b() {
        return c((FunctionsMultiResourceComponent.FirebaseFunctionsFactory) this.f43923a.get());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
