package com.rareprob.core_pulgin.plugins.reward.domain.use_case;

import android.content.Context;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rareprob.core_pulgin.plugins.reward.data.local.entity.RewardEntity;
import com.rareprob.core_pulgin.plugins.reward.domain.repository.RewardRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J=\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/domain/use_case/RewardUseCase;", "", "Lcom/rareprob/core_pulgin/plugins/reward/domain/repository/RewardRepository;", "repository", "<init>", "(Lcom/rareprob/core_pulgin/plugins/reward/domain/repository/RewardRepository;)V", "Landroid/content/Context;", "context", "Lkotlinx/coroutines/flow/Flow;", "Lcom/rareprob/core_pulgin/core/utils/Resource;", "", "Lcom/rareprob/core_pulgin/plugins/reward/domain/model/RewardData;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)Lkotlinx/coroutines/flow/Flow;", "Lcom/rareprob/core_pulgin/plugins/reward/data/local/entity/RewardEntity;", "rewardData", "", "a", "(Landroid/content/Context;Lcom/rareprob/core_pulgin/plugins/reward/data/local/entity/RewardEntity;)V", "Landroidx/fragment/app/FragmentActivity;", "activity", "", "watchAd", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", "b1", "i1", "d", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;JZZJ)V", "redeemedCoin", "c", "(Landroid/content/Context;J)V", "Lcom/rareprob/core_pulgin/plugins/reward/domain/repository/RewardRepository;", "getRepository", "()Lcom/rareprob/core_pulgin/plugins/reward/domain/repository/RewardRepository;", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RewardUseCase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RewardRepository f59458a;

    public RewardUseCase(RewardRepository r3) {
        Intrinsics.h(r3, "repository");
        this.f59458a = r3;
    }

    public final void a(Context r3, RewardEntity r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "rewardData");
        Log.d("sync_tag", "claimRewardCoins: ");
        this.f59458a.b(r3, r4);
    }

    public final Flow b(Context r3) {
        return this.f59458a.e(r3);
    }

    public final void c(Context r3, long r4) {
        Intrinsics.h(r3, "context");
        this.f59458a.c(r3, r4);
    }

    public final void d(FragmentActivity r12, String r13, long r14, boolean r16, boolean r17, long r18) {
        Intrinsics.h(r12, "activity");
        Intrinsics.h(r13, "watchAd");
        this.f59458a.a(r12, r13, r14, r16, r17, r18, true);
    }
}
