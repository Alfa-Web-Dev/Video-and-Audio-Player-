package com.facebook.appevents.codeless.internal;

import android.util.Log;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0007J\f\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\fH\u0002J\u0012\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0007J&\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \b*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/facebook/appevents/codeless/internal/UnityReflection;", "", "()V", "CAPTURE_VIEW_HIERARCHY_METHOD", "", "EVENT_MAPPING_METHOD", "FB_UNITY_GAME_OBJECT", AbstractID3v1Tag.TAG, "kotlin.jvm.PlatformType", "UNITY_PLAYER_CLASS", "UNITY_SEND_MESSAGE_METHOD", "unityPlayer", "Ljava/lang/Class;", "captureViewHierarchy", "", "getUnityPlayerClass", "sendEventMapping", "eventMapping", "sendMessage", "unityObject", "unityMethod", PglCryptUtils.KEY_MESSAGE, "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UnityReflection {

    @NotNull
    private static final String CAPTURE_VIEW_HIERARCHY_METHOD = "CaptureViewHierarchy";

    @NotNull
    private static final String EVENT_MAPPING_METHOD = "OnReceiveMapping";

    @NotNull
    private static final String FB_UNITY_GAME_OBJECT = "UnityFacebookSDKPlugin";

    @NotNull
    public static final UnityReflection INSTANCE = null;
    private static final String TAG = null;

    @NotNull
    private static final String UNITY_PLAYER_CLASS = "com.unity3d.player.UnityPlayer";

    @NotNull
    private static final String UNITY_SEND_MESSAGE_METHOD = "UnitySendMessage";
    private static Class<?> unityPlayer;

    static {
        INSTANCE = new UnityReflection();
        TAG = UnityReflection.class.getCanonicalName();
    }

    private UnityReflection() {
    }

    @JvmStatic
    public static final void captureViewHierarchy() {
        sendMessage(FB_UNITY_GAME_OBJECT, CAPTURE_VIEW_HIERARCHY_METHOD, "");
    }

    private final Class<?> getUnityPlayerClass() {
        Class<?> r3 = Class.forName("com.unity3d.player.UnityPlayer");
        Intrinsics.g(r3, "forName(UNITY_PLAYER_CLASS)");
        return r3;
    }

    @JvmStatic
    public static final void sendEventMapping(@Nullable String r3) {
        sendMessage(FB_UNITY_GAME_OBJECT, EVENT_MAPPING_METHOD, r3);
    }

    @JvmStatic
    public static final void sendMessage(@Nullable String r5, @Nullable String r6, @Nullable String r7) {
    L16:
        e = move-exception;
        Log.e(TAG, "Failed to send message to Unity", e);
        return;
    L4:
        if (unityPlayer != null) goto L6;
        unityPlayer = INSTANCE.getUnityPlayerClass();     // Catch: Exception -> L16
    L6:
        Class<?> r3 = unityPlayer;     // Catch: Exception -> L16
        Class<?> r4 = null;
        if (r3 != null) goto L10;
        Intrinsics.y("unityPlayer");     // Catch: Exception -> L16
        r3 = null;
    L10:
        Method r8 = r3.getMethod(UNITY_SEND_MESSAGE_METHOD, new Class[]{String.class, String.class, String.class});     // Catch: Exception -> L16
        Class<?> r9 = unityPlayer;     // Catch: Exception -> L16
        if (r9 != null) goto L13;
        Intrinsics.y("unityPlayer");     // Catch: Exception -> L16
    L14:
        r8.invoke(r4, new Object[]{r5, r6, r7});     // Catch: Exception -> L16
        return;
    L13:
        r4 = r9;
        goto L14
    }
}
