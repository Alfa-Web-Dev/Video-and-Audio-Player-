package com.rocks.music.videoplaylist;

import androidx.room.Dao;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Dao
public interface VideoPlayllistDaoInterface {
    void a(String r3);

    boolean b(String r3);

    List c();

    int d();

    void e(PlaylistDbModel... r3);

    void f(String r3);

    int g(String r3, boolean r4, Long r5);

    List getFavVideoDetails();

    boolean h(String r3, String r4);

    int i(String r3);

    void j(String r3, String r4);

    List k(String r3);

    void l(String r3, String r4);

    boolean m(String r3);

    boolean n(String r3);

    List o();

    void updateIsFav(String r3, Boolean r4, Long r5);
}
