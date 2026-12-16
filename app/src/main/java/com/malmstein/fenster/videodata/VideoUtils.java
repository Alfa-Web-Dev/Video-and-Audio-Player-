package com.malmstein.fenster.videodata;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class VideoUtils {
    public static List a(ArrayList r4, ArrayList r5) {
        ArrayList r3 = new ArrayList();
        int r6 = 0;
    L4:
        if (r6 >= r4.size()) goto L9;
        int r7 = ((Integer) r4.get(r6)).intValue();     // Catch: Exception -> L10
        if (r7 >= r5.size()) goto L8;
        r3.add(r5.get(r7));     // Catch: Exception -> L10
    L8:
        r6 = r6 + 1;
        goto L4
    L9:
        return r3;
    }

    public static String b(String r3) {
        Matcher r4 = Pattern.compile("(?<=youtu.be/|watch\\?v=|/videos/|embed\\/)[^#\\&\\?]*").matcher(r3);
        if (r4.find() == true) goto L5;
        return "";
    L5:
        return r4.group();
    }
}
