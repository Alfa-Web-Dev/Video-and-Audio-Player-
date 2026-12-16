package com.rareprob.core_pulgin.plugins.reward.di;

import android.app.Application;
import com.rareprob.core_pulgin.plugins.reward.data.local.RewardDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes5.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class RewardModule_ProvideRewardDatabaseFactory implements Factory<RewardDatabase> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f59453a;

    public static RewardDatabase b(Application r3) {
        return (RewardDatabase) Preconditions.d(RewardModule.f59451a.b(r3));
    }

    public RewardDatabase a() {
        return b((Application) this.f59453a.get());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return a();
    }
}
