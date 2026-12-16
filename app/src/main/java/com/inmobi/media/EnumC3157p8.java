package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: renamed from: com.inmobi.media.p8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final enum EnumC3157p8 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC3157p8 f48952b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC3157p8 f48953c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC3157p8 f48954d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC3157p8 f48955e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC3157p8 f48956f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC3157p8 f48957g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC3157p8 f48958h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC3157p8 f48959i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final EnumC3157p8 f48960j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final EnumC3157p8 f48961k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final EnumC3157p8 f48962l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final EnumC3157p8 f48963m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final EnumC3157p8 f48964n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final EnumC3157p8 f48965o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ EnumC3157p8[] f48966p = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48967a;

    static {
        EnumC3157p8 r3 = new EnumC3157p8("VIDEO_READY", 0, "VideoReady");
        f48952b = r3;
        EnumC3157p8 r4 = new EnumC3157p8("VIDEO_COMPLETE", 1, "VideoComplete");
        f48953c = r4;
        EnumC3157p8 r5 = new EnumC3157p8("VIDEO_PLAYBACK_ERROR", 2, "VideoPlaybackError");
        f48954d = r5;
        EnumC3157p8 r6 = new EnumC3157p8("VIDEO_COMMAND_ERROR", 3, "VideoCommandError");
        f48955e = r6;
        EnumC3157p8 r7 = new EnumC3157p8("VIDEO_PLAYBACK_STATE", 4, "VideoPlaybackState");
        f48956f = r7;
        EnumC3157p8 r8 = new EnumC3157p8("VIDEO_PLAYBACK_UPDATE", 5, "VideoPlaybackUpdate");
        f48957g = r8;
        EnumC3157p8 r9 = new EnumC3157p8("VIDEO_QUARTILES_EVENT", 6, "VideoQuartilesEvent");
        f48958h = r9;
        EnumC3157p8 r10 = new EnumC3157p8("VIDEO_PLAYER_CREATED", 7, "VideoPlayerCreated");
        f48959i = r10;
        EnumC3157p8 r11 = new EnumC3157p8("VIDEO_PLAYER_POSITION_UPDATED", 8, "VideoPlayerPositionUpdated");
        f48960j = r11;
        EnumC3157p8 r12 = new EnumC3157p8("VIDEO_PLAYER_DESTROYED", 9, "VideoPlayerDestroyed");
        f48961k = r12;
        EnumC3157p8 r13 = new EnumC3157p8("VIDEO_PLAYER_ACTION_EXECUTED", 10, "VideoPlayerActionExecuted");
        f48962l = r13;
        EnumC3157p8 r14 = new EnumC3157p8("VIDEO_PLAYER_POSITION", 11, "VideoPlayerPosition");
        f48963m = r14;
        EnumC3157p8 r15 = new EnumC3157p8("VIDEO_CAN_PLAY_THROUGH", 12, "VideoCanPlayThrough");
        f48964n = r15;
        EnumC3157p8 r16 = new EnumC3157p8("VIDEO_LOADED_METADATA", 13, "VideoLoadedMetadata");
        f48965o = r16;
        EnumC3157p8[] r17 = {r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16};
        f48966p = r17;
        EnumEntriesKt.a(r17);
    }

    public EnumC3157p8(String r3, int r4, String r5) {
        super(r3, r4);
        this.f48967a = r5;
    }

    public static EnumC3157p8 valueOf(String r3) {
        return (EnumC3157p8) Enum.valueOf(EnumC3157p8.class, r3);
    }

    public static EnumC3157p8[] values() {
        return (EnumC3157p8[]) f48966p.clone();
    }
}
