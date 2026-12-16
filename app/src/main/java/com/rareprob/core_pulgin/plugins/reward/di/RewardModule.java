package com.rareprob.core_pulgin.plugins.reward.di;

import android.app.Application;
import androidx.room.Room;
import com.facebook.appevents.UserDataStore;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rareprob.core_pulgin.plugins.reward.data.local.RewardDatabase;
import com.rareprob.core_pulgin.plugins.reward.data.repository.RewardRepositoryImpl;
import com.rareprob.core_pulgin.plugins.reward.domain.repository.RewardRepository;
import com.rareprob.core_pulgin.plugins.reward.domain.use_case.RewardUseCase;
import com.rareprob.core_pulgin.plugins.reward.domain.use_case.ThemeUseCase;
import dagger.Module;
import dagger.hilt.InstallIn;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/di/RewardModule;", "", "<init>", "()V", "Lcom/rareprob/core_pulgin/plugins/reward/domain/repository/RewardRepository;", "repository", "Lcom/rareprob/core_pulgin/plugins/reward/domain/use_case/RewardUseCase;", "d", "(Lcom/rareprob/core_pulgin/plugins/reward/domain/repository/RewardRepository;)Lcom/rareprob/core_pulgin/plugins/reward/domain/use_case/RewardUseCase;", "Lcom/rareprob/core_pulgin/plugins/reward/domain/use_case/ThemeUseCase;", "e", "(Lcom/rareprob/core_pulgin/plugins/reward/domain/repository/RewardRepository;)Lcom/rareprob/core_pulgin/plugins/reward/domain/use_case/ThemeUseCase;", "Lcom/rareprob/core_pulgin/plugins/reward/data/local/RewardDatabase;", UserDataStore.DATE_OF_BIRTH, "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "remoteConfigInstance", "c", "(Lcom/rareprob/core_pulgin/plugins/reward/data/local/RewardDatabase;Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;)Lcom/rareprob/core_pulgin/plugins/reward/domain/repository/RewardRepository;", "a", "()Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "Landroid/app/Application;", MBridgeConstans.DYNAMIC_VIEW_WX_APP, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/app/Application;)Lcom/rareprob/core_pulgin/plugins/reward/data/local/RewardDatabase;", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Module
@InstallIn
public final class RewardModule {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RewardModule f59451a = null;

    static {
        f59451a = new RewardModule();
    }

    private RewardModule() {
    }

    public final FirebaseRemoteConfig a() {
        FirebaseRemoteConfig r3 = FirebaseRemoteConfig.n();
        Intrinsics.g(r3, "getInstance(...)");
        return r3;
    }

    public final RewardDatabase b(Application r3) {
        Intrinsics.h(r3, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        return (RewardDatabase) Room.databaseBuilder(r3, RewardDatabase.class, "reward_db").build();
    }

    public final RewardRepository c(RewardDatabase r3, FirebaseRemoteConfig r4) {
        Intrinsics.h(r3, UserDataStore.DATE_OF_BIRTH);
        Intrinsics.h(r4, "remoteConfigInstance");
        return new RewardRepositoryImpl(r4, r3.f());
    }

    public final RewardUseCase d(RewardRepository r3) {
        Intrinsics.h(r3, "repository");
        return new RewardUseCase(r3);
    }

    public final ThemeUseCase e(RewardRepository r3) {
        Intrinsics.h(r3, "repository");
        return new ThemeUseCase(r3);
    }
}
