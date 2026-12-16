package com.rocks.music;

import android.content.Context;
import com.example.common_player.subtitle_translation.TranslateFeatureGateway;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/rocks/music/TranslateFeatureGatewayImpl;", "Lcom/example/common_player/subtitle_translation/TranslateFeatureGateway;", "<init>", "()V", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "onReady", "Lkotlin/Function1;", "", "onError", "a", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TranslateFeatureGatewayImpl implements TranslateFeatureGateway {
    public TranslateFeatureGatewayImpl() {
    }

    @Override // com.example.common_player.subtitle_translation.TranslateFeatureGateway
    public void a(Context r3, Function0 r4, Function1 r5) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "onReady");
        Intrinsics.h(r5, "onError");
        SubtitleTranslateDownloader.f61892a.d(r3, r4, r5);
    }
}
