package com.rareprob.core_pulgin.plugins.referral.data.local;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import com.rareprob.core_pulgin.core.base.BaseDao;
import com.rareprob.core_pulgin.plugins.referral.data.local.entity.ReferralEntity;
import com.rareprob.core_pulgin.plugins.referral.data.local.entity.ReferralMetaDataEntity;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Dao
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0003H'¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u0003H'¢\u0006\u0004\b\u000f\u0010\u0005J\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\nH'¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/data/local/ReferralDao;", "Lcom/rareprob/core_pulgin/core/base/BaseDao;", "Lcom/rareprob/core_pulgin/plugins/referral/data/local/entity/ReferralEntity;", "", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/util/List;", "", "referrerUid", "g", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/rareprob/core_pulgin/plugins/referral/data/local/entity/ReferralMetaDataEntity;", "rewards", "", "d", "(Ljava/util/List;)V", "c", "referralEntity", "e", "(Lcom/rareprob/core_pulgin/plugins/referral/data/local/entity/ReferralEntity;)V", "referralMetaData", "a", "(Lcom/rareprob/core_pulgin/plugins/referral/data/local/entity/ReferralMetaDataEntity;)V", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ReferralDao extends BaseDao<ReferralEntity> {
    void a(ReferralMetaDataEntity r3);

    List c();

    void d(List r3);

    void e(ReferralEntity r3);

    List g(String r3);

    List h();
}
