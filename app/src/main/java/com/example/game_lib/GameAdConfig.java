package com.example.game_lib;

import androidx.annotation.Keep;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0007J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R*\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/example/game_lib/GameAdConfig;", "", "<init>", "()V", "NATIVE_LOADING_SCREEN_AD_ID_RC_KEY", "", GameAdConfig.NATIVE_HOME_AD_ID_RC_KEY, GameAdConfig.INTERSTITIAL_AD_ID_RC_KEY, GameAdConfig.BANNER_AD_ID_KEY, GameAdConfig.REWARDED_AD_ID_KEY, GameAdConfig.IS_NIGHT_MODE, "adsIdMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "putAdId", "", "key", "value", "getAdId", "Game_lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GameAdConfig {

    @NotNull
    public static final String BANNER_AD_ID_KEY = "BANNER_AD_ID_KEY";

    @NotNull
    public static final GameAdConfig INSTANCE = null;

    @NotNull
    public static final String INTERSTITIAL_AD_ID_RC_KEY = "INTERSTITIAL_AD_ID_RC_KEY";

    @NotNull
    public static final String IS_NIGHT_MODE = "IS_NIGHT_MODE";

    @NotNull
    public static final String NATIVE_HOME_AD_ID_RC_KEY = "NATIVE_HOME_AD_ID_RC_KEY";

    @NotNull
    public static final String NATIVE_LOADING_SCREEN_AD_ID_RC_KEY = "NATIVE_AD_ID_RC_KEY";

    @NotNull
    public static final String REWARDED_AD_ID_KEY = "REWARDED_AD_ID_KEY";

    @NotNull
    private static final HashMap<String, String> adsIdMap = null;

    static {
        INSTANCE = new GameAdConfig();
        adsIdMap = new HashMap();
    }

    private GameAdConfig() {
    }

    @JvmStatic
    @Nullable
    public static final String getAdId(@NotNull String r3) {
        Intrinsics.h(r3, "key");
        return adsIdMap.get(r3);
    }

    @JvmStatic
    public static final void putAdId(@NotNull String r3, @NotNull String r4) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r4, "value");
        adsIdMap.put(r3, r4);
    }
}
