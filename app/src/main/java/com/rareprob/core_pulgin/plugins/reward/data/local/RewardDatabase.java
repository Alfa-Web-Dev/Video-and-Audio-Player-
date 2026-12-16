package com.rareprob.core_pulgin.plugins.reward.data.local;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.rareprob.core_pulgin.plugins.reward.data.local.entity.RewardEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Database(entities = {RewardEntity.class}, exportSchema = false, version = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000 \b2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/data/local/RewardDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "Lcom/rareprob/core_pulgin/plugins/reward/data/local/RewardDao;", "f", "()Lcom/rareprob/core_pulgin/plugins/reward/data/local/RewardDao;", "rewardDao", "a", "Companion", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class RewardDatabase extends RoomDatabase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f59363a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile RewardDatabase f59364b;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/data/local/RewardDatabase$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/rareprob/core_pulgin/plugins/reward/data/local/RewardDatabase;", "a", "(Landroid/content/Context;)Lcom/rareprob/core_pulgin/plugins/reward/data/local/RewardDatabase;", "", "DB_NAME", "Ljava/lang/String;", "INSTANCE", "Lcom/rareprob/core_pulgin/plugins/reward/data/local/RewardDatabase;", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final RewardDatabase a(Context r3) {
            Intrinsics.h(r3, "context");
            RewardDatabase r4 = RewardDatabase.d();
            if (r4 != null) goto L11;
            monitor-enter(this);
            Context r5 = r3.getApplicationContext();     // Catch: Throwable -> L8
            Intrinsics.g(r5, "getApplicationContext(...)");     // Catch: Throwable -> L8
            RewardDatabase r6 = (RewardDatabase) Room.databaseBuilder(r5, RewardDatabase.class, "reward_db").build();     // Catch: Throwable -> L8
            RewardDatabase.e(r6);     // Catch: Throwable -> L8
            monitor-exit(this);
            return r6;
        L8:
            th = move-exception;
            throw th;
        L11:
            return r4;
        }

        private Companion() {
        }
    }

    static {
        f59363a = new Companion(null);
    }

    public RewardDatabase() {
    }

    public static final /* synthetic */ RewardDatabase d() {
        return f59364b;
    }

    public static final /* synthetic */ void e(RewardDatabase r3) {
        f59364b = r3;
    }

    public abstract RewardDao f();
}
