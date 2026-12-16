package com.example.common_player.subtitle_translation;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/example/common_player/subtitle_translation/TranslateFeatureProvider;", "", "<init>", "()V", "Lcom/example/common_player/subtitle_translation/TranslateFeatureGateway;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/example/common_player/subtitle_translation/TranslateFeatureGateway;", "a", "()Lcom/example/common_player/subtitle_translation/TranslateFeatureGateway;", "setGateway", "(Lcom/example/common_player/subtitle_translation/TranslateFeatureGateway;)V", "gateway", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TranslateFeatureProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TranslateFeatureProvider f29959a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static TranslateFeatureGateway f29960b;

    static {
        f29959a = new TranslateFeatureProvider();
    }

    private TranslateFeatureProvider() {
    }

    public final TranslateFeatureGateway a() {
        TranslateFeatureGateway r3 = f29960b;
        if (r3 == null) goto L5;
        return r3;
    L5:
        Intrinsics.y("gateway");
        return null;
    }
}
