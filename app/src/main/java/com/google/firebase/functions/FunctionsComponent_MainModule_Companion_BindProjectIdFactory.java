package com.google.firebase.functions;

import com.google.firebase.FirebaseOptions;
import com.google.firebase.functions.dagger.internal.DaggerGenerated;
import com.google.firebase.functions.dagger.internal.Factory;
import com.google.firebase.functions.dagger.internal.QualifierMetadata;
import com.google.firebase.functions.dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
@QualifierMetadata
@DaggerGenerated
@ScopeMetadata
public final class FunctionsComponent_MainModule_Companion_BindProjectIdFactory implements Factory<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f43920a;

    public FunctionsComponent_MainModule_Companion_BindProjectIdFactory(Provider r3) {
        this.f43920a = r3;
    }

    public static String a(FirebaseOptions r3) {
        return FunctionsComponent.MainModule.f43918a.a(r3);
    }

    public static FunctionsComponent_MainModule_Companion_BindProjectIdFactory b(Provider r3) {
        return new FunctionsComponent_MainModule_Companion_BindProjectIdFactory(r3);
    }

    public String c() {
        return a((FirebaseOptions) this.f43920a.get());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return c();
    }
}
