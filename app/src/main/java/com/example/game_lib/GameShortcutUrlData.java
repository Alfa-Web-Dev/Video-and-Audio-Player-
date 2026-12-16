package com.example.game_lib;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rj\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/example/game_lib/GameShortcutUrlData;", "", "", "gameUrl", "gameName", "gameImg", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getGameUrl", "()Ljava/lang/String;", "setGameUrl", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getGameName", "setGameName", "c", "getGameImg", "setGameImg", "d", "Game_lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum GameShortcutUrlData extends Enum<GameShortcutUrlData> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final GameShortcutUrlData f31069d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ GameShortcutUrlData[] f31070e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f31071f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f31072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f31073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f31074c;

    static {
        f31069d = new GameShortcutUrlData("FIRST", 0, "gameUrl", "gameName", "gameImg");
        GameShortcutUrlData[] r3 = d();
        f31070e = r3;
        f31071f = EnumEntriesKt.a(r3);
    }

    private GameShortcutUrlData(String r3, int r4, String r5, String r6, String r7) {
        super(r3, r4);
        this.f31072a = r5;
        this.f31073b = r6;
        this.f31074c = r7;
    }

    private static final /* synthetic */ GameShortcutUrlData[] d() {
        return new GameShortcutUrlData[]{f31069d};
    }

    public static GameShortcutUrlData valueOf(String r3) {
        return (GameShortcutUrlData) Enum.valueOf(GameShortcutUrlData.class, r3);
    }

    public static GameShortcutUrlData[] values() {
        return (GameShortcutUrlData[]) f31070e.clone();
    }
}
