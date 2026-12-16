package com.rareprob.core_pulgin.plugins.referral.presentation;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes5.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ReferralViewModel_Factory implements Factory<ReferralViewModel> {

    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final ReferralViewModel_Factory f59247a = null;

        static {
            f59247a = new ReferralViewModel_Factory();
        }
    }

    public ReferralViewModel_Factory() {
    }

    public static ReferralViewModel b() {
        return new ReferralViewModel();
    }

    public ReferralViewModel a() {
        return b();
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return a();
    }
}
