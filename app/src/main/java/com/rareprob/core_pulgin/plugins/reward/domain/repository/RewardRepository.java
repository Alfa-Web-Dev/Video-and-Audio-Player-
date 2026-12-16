package com.rareprob.core_pulgin.plugins.reward.domain.repository;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rareprob.core_pulgin.plugins.reward.data.local.entity.RewardEntity;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J+\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\tJ1\u0010\r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\r\u0010\tJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u000bH&¢\u0006\u0004\b\u0014\u0010\u0015JM\u0010 \u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001bH&¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/domain/repository/RewardRepository;", "", "Landroid/content/Context;", "context", "Lkotlinx/coroutines/flow/Flow;", "Lcom/rareprob/core_pulgin/core/utils/Resource;", "", "Lcom/rareprob/core_pulgin/plugins/reward/domain/model/RewardData;", "e", "(Landroid/content/Context;)Lkotlinx/coroutines/flow/Flow;", "", "", "Lcom/rareprob/core_pulgin/plugins/reward/domain/model/ThemeData;", "d", "Lcom/rareprob/core_pulgin/plugins/reward/data/local/entity/RewardEntity;", "rewardData", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;Lcom/rareprob/core_pulgin/plugins/reward/data/local/entity/RewardEntity;)V", "redeemedCoin", "c", "(Landroid/content/Context;J)V", "Landroidx/fragment/app/FragmentActivity;", "activity", "", "taskType", "watchedDurationOrFileOperatedCount", "", "isShowDialog", "fromReward", "rewardAdCount", "autoClaim", "a", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;JZZJZ)V", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RewardRepository {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    void a(FragmentActivity r3, String r4, long r5, boolean r6, boolean r7, long r8, boolean r9);

    void b(Context r3, RewardEntity r4);

    void c(Context r3, long r4);

    Flow d(Context r3);

    Flow e(Context r3);
}
