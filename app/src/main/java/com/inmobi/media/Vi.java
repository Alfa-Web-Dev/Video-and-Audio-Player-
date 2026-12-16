package com.inmobi.media;

import android.net.Uri;
import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import java.util.Objects;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Vi implements AppLovinCommunicatorSubscriber {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function2 f47619a;

    public Vi(Function2 r3) {
        this.f47619a = r3;
    }

    public final String getCommunicatorId() {
        return "AdInfoInterceptor";
    }

    public final void onMessageReceived(AppLovinCommunicatorMessage r4) {
        Intrinsics.h(r4, PglCryptUtils.KEY_MESSAGE);
        Uri r3 = r4.getData();
        r4.getTopic();
        Objects.toString(r3);
        Function2 r5 = this.f47619a;
        Bundle r6 = r4.getMessageData();
        String r7 = r4.getTopic();
        Intrinsics.g(r7, "getTopic(...)");
        r5.invoke(r6, r7);
    }
}
