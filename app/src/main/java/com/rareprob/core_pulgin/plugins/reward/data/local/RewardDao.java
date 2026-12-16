package com.rareprob.core_pulgin.plugins.reward.data.local;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rareprob.core_pulgin.plugins.reward.data.local.entity.RewardEntity;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Dao
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0006\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u000f\u0010\u0005J\u001f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000bH'¢\u0006\u0004\b\u0011\u0010\u000eJ\u001d\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0003H'¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0003H'¢\u0006\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/data/local/RewardDao;", "", "", "Lcom/rareprob/core_pulgin/plugins/reward/data/local/entity/RewardEntity;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/util/List;", "f", "", "rewardType", "c", "(Ljava/lang/String;)Lcom/rareprob/core_pulgin/plugins/reward/data/local/entity/RewardEntity;", "", "taskCompletionStatus", "e", "(Z)Ljava/util/List;", "d", "isRewardClaimed", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "rewards", "", "a", "(Ljava/util/List;)V", "g", "(Lcom/rareprob/core_pulgin/plugins/reward/data/local/entity/RewardEntity;)V", "obj", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RewardDao {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ List a(RewardDao r3, boolean r4, int r5, Object r6) {
            if (r6 != null) goto L9;
            if ((r5 & 1) == 0) goto L7;
            r4 = true;
        L7:
            return r3.b(r4);
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getClaimedTask");
        }

        public static /* synthetic */ List b(RewardDao r3, boolean r4, int r5, Object r6) {
            if (r6 != null) goto L9;
            if ((r5 & 1) == 0) goto L7;
            r4 = true;
        L7:
            return r3.e(r4);
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCompletedRewardTask");
        }
    }

    void a(List r3);

    List b(boolean r3);

    RewardEntity c(String r3);

    List d();

    List e(boolean r3);

    List f();

    void g(RewardEntity r3);

    List h();

    void i(RewardEntity r3);
}
