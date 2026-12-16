package com.unity3d.services.core.reflection;

import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.unity3d.ads.core.log.Logger;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0002\u0018\u0019B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\f\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0016J2\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0002\u0010\u0014J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/unity3d/services/core/reflection/CommunicatorSubscriberProxy;", "Lcom/unity3d/services/core/reflection/GenericListenerProxy;", "communicatorId", "", "topic", "messageListener", "Lcom/unity3d/services/core/reflection/CommunicatorSubscriberProxy$CommunicatorMessageListener;", "logger", "Lcom/unity3d/ads/core/log/Logger;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/services/core/reflection/CommunicatorSubscriberProxy$CommunicatorMessageListener;Lcom/unity3d/ads/core/log/Logger;)V", "getProxyClass", "Ljava/lang/Class;", "invoke", "", "proxy", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/reflect/Method;", "args", "", "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;", "handleMessage", "", PglCryptUtils.KEY_MESSAGE, "CommunicatorMessageListener", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommunicatorSubscriberProxy extends GenericListenerProxy {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final String GET_COMMUNICATOR_ID = "getCommunicatorId";

    @NotNull
    private static final String MESSAGE_CLASS = "com.applovin.communicator.AppLovinCommunicatorMessage";

    @NotNull
    private static final String ON_MESSAGE_RECEIVED = "onMessageReceived";

    @NotNull
    private static final String SUBSCRIBER_CLASS = "com.applovin.communicator.AppLovinCommunicatorSubscriber";

    @NotNull
    private final String communicatorId;

    @NotNull
    private final Logger logger;

    @NotNull
    private final CommunicatorMessageListener messageListener;

    @NotNull
    private final String topic;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/unity3d/services/core/reflection/CommunicatorSubscriberProxy$CommunicatorMessageListener;", "", CommunicatorSubscriberProxy.ON_MESSAGE_RECEIVED, "", "messageData", "Landroid/os/Bundle;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface CommunicatorMessageListener {
        void onMessageReceived(@NotNull Bundle r3);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/unity3d/services/core/reflection/CommunicatorSubscriberProxy$Companion;", "", "<init>", "()V", "ON_MESSAGE_RECEIVED", "", "GET_COMMUNICATOR_ID", "SUBSCRIBER_CLASS", "MESSAGE_CLASS", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public CommunicatorSubscriberProxy(@NotNull String r3, @NotNull String r4, @NotNull CommunicatorMessageListener r5, @NotNull Logger r6) {
        Intrinsics.h(r3, "communicatorId");
        Intrinsics.h(r4, "topic");
        Intrinsics.h(r5, "messageListener");
        Intrinsics.h(r6, "logger");
        this.communicatorId = r3;
        this.topic = r4;
        this.messageListener = r5;
        this.logger = r6;
    }

    private final void handleMessage(Object r5) {
        Class<?> r3 = Class.forName(MESSAGE_CLASS);     // Catch: Exception -> L5
        Object r4 = r3.getMethod("getTopic", null).invoke(r5, null);     // Catch: Exception -> L5
        if ((r4 instanceof String) == false) goto L7;
        String r6 = (String) r4;     // Catch: Exception -> L5
    L9:
        if (Intrinsics.c(this.topic, r6) == false) goto L18;
        Object r7 = r3.getMethod("getMessageData", null).invoke(r5, null);     // Catch: Exception -> L5
        if ((r7 instanceof Bundle) == false) goto L19;
        this.messageListener.onMessageReceived((Bundle) r7);     // Catch: Exception -> L5
        return;
    L19:
        return;
    L18:
        return;
    L7:
        r6 = null;
    L5:
        e = move-exception;
        this.logger.trace("Failed to handle proxy communicator message", e);
    }

    @Override // com.unity3d.services.core.reflection.GenericListenerProxy
    @NotNull
    public Class<?> getProxyClass() throws ClassNotFoundException {
        Class<?> r3 = Class.forName(SUBSCRIBER_CLASS);
        Intrinsics.g(r3, "forName(...)");
        return r3;
    }

    @Override // com.unity3d.services.core.reflection.GenericListenerProxy, java.lang.reflect.InvocationHandler
    @Nullable
    public Object invoke(@NotNull Object r4, @NotNull Method r5, @Nullable Object[] r6) throws Throwable {
        Intrinsics.h(r4, "proxy");
        Intrinsics.h(r5, CmcdData.OBJECT_TYPE_MANIFEST);
        String r7 = r5.getName();
        if (r7 == null) goto L42;
        boolean r3 = false;
        switch(r7.hashCode()) {
            case -1776922004: goto L38;
            case -1437096151: goto L29;
            case -1295482945: goto L18;
            case 147696667: goto L13;
            case 1974057286: goto L8;
            default: goto L42;
        };
    L8:
        if (r7.equals(GET_COMMUNICATOR_ID) == false) goto L42;
        return this.communicatorId;
    L13:
        if (r7.equals("hashCode") == false) goto L42;
        return Integer.valueOf(System.identityHashCode(r4));
    L18:
        if (r7.equals("equals") == false) goto L42;
        if (r6 == null) goto L27;
        if (r6.length != 1) goto L27;
        if (r4 != r6[0]) goto L27;
        r3 = true;
    L27:
        return Boolean.valueOf(r3);
    L29:
        if (r7.equals(ON_MESSAGE_RECEIVED) == false) goto L42;
        if (r6 != null) goto L33;
    L36:
        return null;
    L33:
        if (r6.length == 0) goto L36;
        handleMessage(r6[0]);
        goto L36
    L38:
        if (r7.equals(InAppPurchaseConstants.METHOD_TO_STRING) == false) goto L42;
        return "CommunicatorSubscriber(" + this.communicatorId + ')';
    L42:
        return null;
    }
}
