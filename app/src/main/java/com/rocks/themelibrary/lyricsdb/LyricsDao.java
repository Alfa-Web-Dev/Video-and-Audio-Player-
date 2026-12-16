package com.rocks.themelibrary.lyricsdb;

import androidx.room.Dao;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Dao
public interface LyricsDao {
    long a(LyricsModal r3);

    LyricsModal b(long r3);

    List c();
}
