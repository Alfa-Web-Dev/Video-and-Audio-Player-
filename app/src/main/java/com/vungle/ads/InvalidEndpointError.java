package com.vungle.ads;

import androidx.core.app.NotificationCompat;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/vungle/ads/InvalidEndpointError;", "Lcom/vungle/ads/VungleError;", "reason", "Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;", NotificationCompat.CATEGORY_MESSAGE, "", "(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;)V", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class InvalidEndpointError extends VungleError {
    public InvalidEndpointError(@NotNull Sdk.SDKError.Reason r3, @NotNull String r4) {
        Intrinsics.h(r3, "reason");
        Intrinsics.h(r4, NotificationCompat.CATEGORY_MESSAGE);
        super(r3, r4, null);
    }
}
