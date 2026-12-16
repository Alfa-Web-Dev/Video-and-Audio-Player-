package com.rocks.smartplaylist.data;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/rocks/smartplaylist/data/SmartPlaylistKeys;", "", "<init>", "()V", "DATABASE_NAME", "", "TABLE_PLAYLIST", "TABLE_PLAYLIST_ITEM", "TABLE_FAVORITE_AUDIO", "FAVORITES_PLAYLIST_NAME", "FAVORITES_PLAYLIST_ID", "", "MAX_NAME_LENGTH", "", "smart_playlist_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartPlaylistKeys {

    @NotNull
    public static final String DATABASE_NAME = "smartPlaylistDatabase";
    public static final long FAVORITES_PLAYLIST_ID = -1;

    @NotNull
    public static final String FAVORITES_PLAYLIST_NAME = "My Favorites";

    @NotNull
    public static final SmartPlaylistKeys INSTANCE = null;
    public static final int MAX_NAME_LENGTH = 35;

    @NotNull
    public static final String TABLE_FAVORITE_AUDIO = "smart_favorite_audio";

    @NotNull
    public static final String TABLE_PLAYLIST = "smart_playlist";

    @NotNull
    public static final String TABLE_PLAYLIST_ITEM = "smart_playlist_item";

    static {
        INSTANCE = new SmartPlaylistKeys();
    }

    private SmartPlaylistKeys() {
    }
}
