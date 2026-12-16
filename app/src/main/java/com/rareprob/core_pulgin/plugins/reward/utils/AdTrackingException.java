package com.rareprob.core_pulgin.plugins.reward.utils;

import androidx.annotation.Keep;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/utils/AdTrackingException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", CmcdData.STREAMING_FORMAT_SS, "", "<init>", "(Ljava/lang/String;)V", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdTrackingException extends Exception {
    public AdTrackingException(@NotNull String r3) {
        Intrinsics.h(r3, CmcdData.STREAMING_FORMAT_SS);
        super(r3);
    }
}
