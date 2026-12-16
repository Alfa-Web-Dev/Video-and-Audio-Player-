package com.google.firebase.functions;

import com.google.firebase.functions.dagger.internal.DaggerGenerated;
import com.google.firebase.functions.dagger.internal.InstanceFactory;
import com.google.firebase.functions.dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
@DaggerGenerated
public final class FunctionsMultiResourceComponent_FirebaseFunctionsFactory_Impl implements FunctionsMultiResourceComponent.FirebaseFunctionsFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FirebaseFunctions_Factory f43924a;

    FunctionsMultiResourceComponent_FirebaseFunctionsFactory_Impl(FirebaseFunctions_Factory r3) {
        this.f43924a = r3;
    }

    public static Provider a(FirebaseFunctions_Factory r3) {
        return InstanceFactory.a(new FunctionsMultiResourceComponent_FirebaseFunctionsFactory_Impl(r3));
    }
}
