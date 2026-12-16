package com.rareprob.core_pulgin.plugins.reward.di;

import com.rareprob.core_pulgin.plugins.reward.domain.repository.RewardRepository;
import com.rareprob.core_pulgin.plugins.reward.domain.use_case.ThemeUseCase;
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
public final class RewardModule_ProvideThemeUseCaseFactory implements Factory<ThemeUseCase> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f59457a;

    public static ThemeUseCase b(RewardRepository r3) {
        return (ThemeUseCase) Preconditions.d(RewardModule.f59451a.e(r3));
    }

    public ThemeUseCase a() {
        return b((RewardRepository) this.f59457a.get());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return a();
    }
}
