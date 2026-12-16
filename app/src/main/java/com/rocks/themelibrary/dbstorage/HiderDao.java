package com.rocks.themelibrary.dbstorage;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Dao
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u0006H'J\u0018\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tH'J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H'J\b\u0010\f\u001a\u00020\rH'J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u000f"}, d2 = {"Lcom/rocks/themelibrary/dbstorage/HiderDao;", "", "insertHider", "", "hiderDbEntity", "Lcom/rocks/themelibrary/dbstorage/HiderDbEntity;", "", "getItemForPath", "newPath", "", "delete", "filepathDatabase", "getUserCount", "", "insert", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface HiderDao {
    @Delete
    void delete(@NotNull HiderDbEntity r3);

    @Query("SELECT * FROM HiderDbEntity WHERE newPath =:newPath ")
    @Nullable
    List<HiderDbEntity> getItemForPath(@NotNull String r3);

    @Query("SELECT COUNT(*) FROM HiderDbEntity")
    int getUserCount();

    @Insert
    void insert(@NotNull HiderDbEntity r3);

    @Insert(onConflict = 1)
    void insertHider(@NotNull HiderDbEntity r3);

    @Insert(onConflict = 1)
    void insertHider(@NotNull List<HiderDbEntity> r3);
}
