package com.malmstein.fenster.subtitle;

import android.content.Context;
import android.net.Uri;
import com.masterwok.opensubtitlesandroid.models.OpenSubtitleItem;
import com.masterwok.opensubtitlesandroid.services.OpenSubtitlesService;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class OnlineSubtitleUtils {
    public static Uri a(Context r3, String r4, OpenSubtitleItem r5) {
        OpenSubtitlesService r6 = new OpenSubtitlesService();
        Uri r7 = Uri.fromFile(new File(r4 + "/" + r5.getSubFileName()));
        r6.a(r3, r5, r7);
        return r7;
    }

    public static ArrayList b(String r4) {
        OpenSubtitleItem[] r5 = new OpenSubtitlesService().b("rocks_player_user_agent", r4);
        OpenSubtitleItem[] r3 = new OpenSubtitleItem[50];
        if (r5 == null) goto L11;
        if (r5.length <= 50) goto L11;
        int r6 = 0;
    L7:
        if (r6 >= 50) goto L9;
        r3[r6] = r5[r6];
        r6 = r6 + 1;
        goto L7
    L9:
        r5 = r3;
    L11:
        return new ArrayList(Arrays.asList(r5));
    }
}
