package com.rareprob.core_pulgin.core.di;

import android.app.Application;
import androidx.room.Room;
import com.mbridge.msdk.MBridgeConstans;
import com.rareprob.core_pulgin.core.base.CoreDatabase;
import dagger.Module;
import dagger.hilt.InstallIn;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/rareprob/core_pulgin/core/di/CoreModule;", "", "<init>", "()V", "Landroid/app/Application;", MBridgeConstans.DYNAMIC_VIEW_WX_APP, "Lcom/rareprob/core_pulgin/core/base/CoreDatabase;", "a", "(Landroid/app/Application;)Lcom/rareprob/core_pulgin/core/base/CoreDatabase;", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Module
@InstallIn
public final class CoreModule {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CoreModule f58917a = null;

    static {
        f58917a = new CoreModule();
    }

    private CoreModule() {
    }

    public final CoreDatabase a(Application r3) {
        Intrinsics.h(r3, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        return (CoreDatabase) Room.databaseBuilder(r3, CoreDatabase.class, "core_db").build();
    }
}
