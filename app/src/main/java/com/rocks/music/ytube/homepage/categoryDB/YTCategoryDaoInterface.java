package com.rocks.music.ytube.homepage.categoryDB;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Dao
public interface YTCategoryDaoInterface {
    @Query("Select * from YTCategoryTable")
    List<CategoryDbModel> getCategoryList();

    @Insert(onConflict = 1)
    void insert(CategoryDbModel... r3);
}
