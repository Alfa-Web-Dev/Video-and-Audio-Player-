package com.rocks.themelibrary.mediaplaylist;

import androidx.room.Dao;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Dao
public interface MediaPlaylistDao {
    void a(String r3, String r4);

    List b();

    boolean c(String r3, long r4);

    int d(ArrayList r3);

    List e(String r3);

    void f(long r3);

    void g(ArrayList r3);

    void h(String r3, long r4);

    void i(Long r3, String r4, String r5);

    void j(String r3, String r4);

    void k(MediaPlaylistDbModel... r3);

    List l(String r3);

    int m(String r3);

    void n(String r3, List r4);

    List o();

    void p(String r3);
}
