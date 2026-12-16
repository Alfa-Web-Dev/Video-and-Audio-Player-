package com.rocks.music.ytube.homepage.database;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/rocks/music/ytube/homepage/database/Keys;", "", "<init>", "()V", "DATABASE_NAME", "", "TABLE_NAME", "CATEGORY_TABLE_NAME", "CATEGORY_DATABASE_NAME", "YT_VIDEO_TABLE_NAME", "YT_VIDEO_DATABASE_NAME", "NOTIFICATION_TABLE_NAME", "NOTIFICATION_DATABASE_NAME", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Keys {

    @NotNull
    public static final String CATEGORY_DATABASE_NAME = "YTCategoryDatabase";

    @NotNull
    public static final String CATEGORY_TABLE_NAME = "YTCategoryTable";

    @NotNull
    public static final String DATABASE_NAME = "youTubeDatabase";

    @NotNull
    public static final Keys INSTANCE = null;

    @NotNull
    public static final String NOTIFICATION_DATABASE_NAME = "NotificationDatabase";

    @NotNull
    public static final String NOTIFICATION_TABLE_NAME = "NotificationTable";

    @NotNull
    public static final String TABLE_NAME = "youTubeVideoHistoryTable";

    @NotNull
    public static final String YT_VIDEO_DATABASE_NAME = "YTPlaylistVideoDatabase";

    @NotNull
    public static final String YT_VIDEO_TABLE_NAME = "YTPlaylistVideoTable";

    static {
        INSTANCE = new Keys();
    }

    private Keys() {
    }
}
