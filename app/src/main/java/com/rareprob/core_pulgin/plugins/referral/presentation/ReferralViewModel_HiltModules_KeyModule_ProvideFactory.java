package com.rareprob.core_pulgin.plugins.referral.presentation;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes5.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ReferralViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {

    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final ReferralViewModel_HiltModules_KeyModule_ProvideFactory f59248a = null;

        static {
            f59248a = new ReferralViewModel_HiltModules_KeyModule_ProvideFactory();
        }
    }

    public ReferralViewModel_HiltModules_KeyModule_ProvideFactory() {
    }

    public static boolean b() {
        return ReferralViewModel_HiltModules.KeyModule.a();
    }

    public Boolean a() {
        return Boolean.valueOf(b());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return a();
    }
}
