package com.rareprob.core_pulgin.plugins.reward.domain.use_case;

import android.content.Context;
import com.rareprob.core_pulgin.plugins.reward.domain.repository.RewardRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\t0\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/domain/use_case/ThemeUseCase;", "", "Lcom/rareprob/core_pulgin/plugins/reward/domain/repository/RewardRepository;", "repository", "<init>", "(Lcom/rareprob/core_pulgin/plugins/reward/domain/repository/RewardRepository;)V", "Landroid/content/Context;", "context", "Lkotlinx/coroutines/flow/Flow;", "Lcom/rareprob/core_pulgin/core/utils/Resource;", "", "", "Lcom/rareprob/core_pulgin/plugins/reward/domain/model/ThemeData;", "a", "(Landroid/content/Context;)Lkotlinx/coroutines/flow/Flow;", "Lcom/rareprob/core_pulgin/plugins/reward/domain/repository/RewardRepository;", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThemeUseCase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RewardRepository f59459a;

    public ThemeUseCase(RewardRepository r3) {
        Intrinsics.h(r3, "repository");
        this.f59459a = r3;
    }

    public final Flow a(Context r3) {
        return this.f59459a.d(r3);
    }
}
