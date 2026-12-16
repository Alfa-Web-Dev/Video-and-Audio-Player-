package com.rocks.music.notification.database;

import androidx.room.Dao;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Dao
public interface NotificationDaoInterface {
    List a(String r3, String r4, String r5, String r6);

    void b(NotificationDbModel... r3);

    void c(boolean r3, String r4);

    boolean d(String r3);
}
