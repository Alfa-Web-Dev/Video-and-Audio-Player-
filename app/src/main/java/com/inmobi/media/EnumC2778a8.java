package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: renamed from: com.inmobi.media.a8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final enum EnumC2778a8 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EnumC2778a8[] f47876a = null;

    static {
        EnumC2778a8[] r3 = {new EnumC2778a8("CREATE_VIDEO_PLAYER", 0, "createVideoPlayer"), new EnumC2778a8("EXECUTE_VIDEO_PLAYER_ACTION", 1, "executeVideoPlayerActions"), new EnumC2778a8("UPDATE_VIDEO_PLAYER_POSITION", 2, "updateVideoPlayerPosition"), new EnumC2778a8("GET_VIDEO_PLAYER_STATE", 3, "getVideoPlayerState"), new EnumC2778a8("UNKNOWN", 4, "unknown")};
        f47876a = r3;
        EnumEntriesKt.a(r3);
    }

    public EnumC2778a8(String r3, int r4, String r5) {
        super(r3, r4);
    }

    public static EnumC2778a8 valueOf(String r3) {
        return (EnumC2778a8) Enum.valueOf(EnumC2778a8.class, r3);
    }

    public static EnumC2778a8[] values() {
        return (EnumC2778a8[]) f47876a.clone();
    }
}
