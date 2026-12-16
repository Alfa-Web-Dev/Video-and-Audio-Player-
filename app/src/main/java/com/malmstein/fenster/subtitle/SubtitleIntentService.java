package com.malmstein.fenster.subtitle;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.ResultReceiver;
import com.masterwok.opensubtitlesandroid.models.OpenSubtitleItem;
import com.rocks.themelibrary.AppThemePrefrences;
import com.rocks.themelibrary.dbstorage.StorageUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class SubtitleIntentService extends IntentService {
    public SubtitleIntentService() {
        super("SubtitleIntentService");
    }

    private Uri a(String r3, OpenSubtitleItem r4) {
        return OnlineSubtitleUtils.a(this, r3, r4);
    }

    public static void b(Context r3, String r4, ResultReceiver r5, OpenSubtitleItem r6) {
        Intent r7 = new Intent(r3, SubtitleIntentService.class);
        r7.setAction("com.malmstein.fenster.subtitle.action.ACTION_DOWNLOAD_SUBTITLE");
        r7.putExtra("CALLBACK", r5);
        r7.putExtra("DESTINATION_DIRECTORY_URI", r4);
        r7.putExtra("SUBTITLE_ITEM", r6);
        r3.startService(r7);
    }

    private ArrayList c(String r3) {
        return OnlineSubtitleUtils.b(r3);
    }

    public static void d(Context r3, String r4, ResultReceiver r5) {
        Intent r6 = new Intent(r3, SubtitleIntentService.class);
        r6.setAction("com.malmstein.fenster.subtitle.action.ACTION_SEARCH_SUBTITLE");
        r6.putExtra("SEARCH_SUBTTITLE_URL", r4);
        r6.putExtra("CALLBACK", r5);
        r3.startService(r6);
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent r7) {
        if (r7 == null) goto L30;
        String r3 = r7.getAction();
    L23:
        ResultReceiver r8 = (ResultReceiver) r7.getParcelableExtra("CALLBACK");
        if (r8 == null) goto L35;
        r8.send(3, null);
        return;
    L35:
        return;
    L6:
        if ("com.malmstein.fenster.subtitle.action.ACTION_DOWNLOAD_SUBTITLE".equals(r3) == false) goto L18;
        String r4 = r7.getStringExtra("DESTINATION_DIRECTORY_URI");     // Catch: Exception -> L23
        OpenSubtitleItem r5 = (OpenSubtitleItem) r7.getParcelableExtra("SUBTITLE_ITEM");     // Catch: Exception -> L23
        if (AppThemePrefrences.c(getApplicationContext(), "IS_SUBTITLE_NEW_PATH_ENABLE", false) == false) goto L28;
        Uri r6 = a(StorageUtils.getSubtitleStorageDir(getApplicationContext()), r5);     // Catch: Exception -> L23
    L14:
        ResultReceiver r9 = (ResultReceiver) r7.getParcelableExtra("CALLBACK");     // Catch: Exception -> L23
        Bundle r10 = new Bundle();     // Catch: Exception -> L23
        r10.putParcelable("SUBTITLE_URI", r6);     // Catch: Exception -> L23
        if (r9 == null) goto L31;
        r9.send(1, r10);     // Catch: Exception -> L23
        return;
    L31:
        return;
    L28:
        r6 = a(r4, r5);     // Catch: Exception -> L13
    L13:
        AppThemePrefrences.s(getApplicationContext(), "IS_SUBTITLE_NEW_PATH_ENABLE", true);     // Catch: Exception -> L23
        r6 = a(StorageUtils.getSubtitleStorageDir(getApplicationContext()), r5);     // Catch: Exception -> L23
        goto L14
    L18:
        if ("com.malmstein.fenster.subtitle.action.ACTION_SEARCH_SUBTITLE".equals(r3) == false) goto L33;
        ArrayList<? extends Parcelable> r11 = c(r7.getStringExtra("SEARCH_SUBTTITLE_URL"));     // Catch: Exception -> L23
        ResultReceiver r12 = (ResultReceiver) r7.getParcelableExtra("CALLBACK");     // Catch: Exception -> L23
        Bundle r13 = new Bundle();     // Catch: Exception -> L23
        r13.putParcelableArrayList("SUBTITLE_LIST", r11);     // Catch: Exception -> L23
        if (r12 == null) goto L34;
        r12.send(2, r13);     // Catch: Exception -> L23
        return;
    L34:
        return;
    L33:
        return;
    }
}
