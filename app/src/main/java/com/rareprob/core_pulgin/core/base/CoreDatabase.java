package com.rareprob.core_pulgin.core.base;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.rareprob.core_pulgin.plugins.reward.data.local.entity.RewardEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
@Database(entities = {RewardEntity.class}, version = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/rareprob/core_pulgin/core/base/CoreDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "a", "Companion", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class CoreDatabase extends RoomDatabase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f58908a = null;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/rareprob/core_pulgin/core/base/CoreDatabase$Companion;", "", "<init>", "()V", "DB_NAME", "", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f58908a = new Companion(null);
    }

    public CoreDatabase() {
    }
}
