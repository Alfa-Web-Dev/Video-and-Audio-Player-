package com.rocks.themelibrary.dbstorage;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Dao
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u0006H'J\u0010\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0006H'J\b\u0010\b\u001a\u00020\u0003H'J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH'J \u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH'J\b\u0010\u0010\u001a\u00020\u0011H'¨\u0006\u0012"}, d2 = {"Lcom/rocks/themelibrary/dbstorage/VideoHistoryDao;", "", "insertOrReplace", "", "videoHistoryDatabase", "Lcom/rocks/themelibrary/dbstorage/VideoHistoryDatabaseEntity;", "", "getAllHistory", "deleteAll", "deletePath", "path", "", "renameFile", "oldPath", "newPath", "newName", "getUserCount", "", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VideoHistoryDao {
    @Query("DELETE FROM VideoHistoryDatabaseEntity")
    void deleteAll();

    @Query("DELETE FROM VideoHistoryDatabaseEntity where filePath=:path")
    void deletePath(@NotNull String r3);

    @Query("SELECT * FROM VideoHistoryDatabaseEntity order by timeStamp desc")
    @Nullable
    List<VideoHistoryDatabaseEntity> getAllHistory();

    @Query("SELECT COUNT(*) FROM VideoHistoryDatabaseEntity")
    int getUserCount();

    @Insert(onConflict = 1)
    void insertOrReplace(@NotNull VideoHistoryDatabaseEntity r3);

    @Insert(onConflict = 1)
    void insertOrReplace(@NotNull List<VideoHistoryDatabaseEntity> r3);

    @Query("UPDATE VideoHistoryDatabaseEntity SET filePath = :newPath, fileName = :newName WHERE filePath = :oldPath")
    void renameFile(@NotNull String r3, @NotNull String r4, @NotNull String r5);
}
