package com.rareprob.core_pulgin.plugins.reward.di;

import com.rareprob.core_pulgin.plugins.reward.domain.repository.RewardRepository;
import com.rareprob.core_pulgin.plugins.reward.domain.use_case.RewardUseCase;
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
public final class RewardModule_ProvideRewardUseCaseFactory implements Factory<RewardUseCase> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f59456a;

    public static RewardUseCase b(RewardRepository r3) {
        return (RewardUseCase) Preconditions.d(RewardModule.f59451a.d(r3));
    }

    public RewardUseCase a() {
        return b((RewardRepository) this.f59456a.get());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return a();
    }
}
