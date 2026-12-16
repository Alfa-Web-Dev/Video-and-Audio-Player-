package com.rocks.smartplaylist.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Dao
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\b\u0010\u0005\u001a\u00020\u0006H'J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH'J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004H'J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH'¨\u0006\u000f"}, d2 = {"Lcom/rocks/smartplaylist/data/FavoriteAudioDao;", "", "getAll", "", "Lcom/rocks/smartplaylist/data/FavoriteAudioEntity;", "count", "", "isFavorite", "", "filePath", "", "add", "", "favorite", "remove", "smart_playlist_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FavoriteAudioDao {
    @Insert(onConflict = 1)
    void add(@NotNull FavoriteAudioEntity r3);

    @Query("SELECT COUNT(*) FROM smart_favorite_audio")
    int count();

    @Query("SELECT * FROM smart_favorite_audio ORDER BY favoritedAt DESC")
    @NotNull
    List<FavoriteAudioEntity> getAll();

    @Query("SELECT COUNT(*) != 0 FROM smart_favorite_audio WHERE filePath = :filePath")
    boolean isFavorite(@NotNull String r3);

    @Query("DELETE FROM smart_favorite_audio WHERE filePath = :filePath")
    void remove(@NotNull String r3);
}
