package com.unity3d.services.core.properties;

/* JADX INFO: loaded from: classes6.dex */
public class MadeWithUnityDetector {
    public static final String UNITY_PLAYER_CLASS_NAME = "com.unity3d.player.UnityPlayer";

    public MadeWithUnityDetector() {
    }

    public static boolean isMadeWithUnity() {
        Class.forName(UNITY_PLAYER_CLASS_NAME);     // Catch: ClassNotFoundException -> L5
        return true;
    L5:
        return false;
    }
}
