package com.mbridge.msdk.foundation.download.database;

import android.database.Cursor;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface IDatabaseHelper {
    public static final String TAG = "DatabaseHelper";

    public interface IDatabaseListener {
        void onDatabase(DownloadModel r3);
    }

    void clear();

    void find(String r3, String r4, IDatabaseListener r5);

    List<DownloadModel> findAll();

    void findByDownloadUrl(String r3, IDatabaseListener r4);

    List<DownloadModel> getUnwantedModels(long r3);

    void insert(DownloadModel r3);

    Cursor rawQuery(String r3, String[] r4);

    void remove(String r3);

    void remove(String r3, String r4);

    void update(DownloadModel r3, String r4);

    void updateProgress(String r3, String r4, DownloadModel r5);

    void updateUnzipResource(String r3, String r4, long r5);
}
