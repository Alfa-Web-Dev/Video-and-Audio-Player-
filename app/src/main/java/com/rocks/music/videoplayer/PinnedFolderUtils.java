package com.rocks.music.videoplayer;

import android.content.Context;
import android.content.SharedPreferences;
import com.malmstein.fenster.model.VideoFolderinfo;
import com.rocks.themelibrary.AppThemePrefrences;
import com.rocks.utils.CustomComparatorFolder;
import com.rocks.utils.FiolderNameComparator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class PinnedFolderUtils {
    public static Set a(Context r3) {
        return new LinkedHashSet(b(r3));
    }

    public static List b(Context r5) {
        if (r5 == null) goto L4;
        int r3 = 0;
        SharedPreferences r6 = r5.getSharedPreferences("pinned_folders_pref", 0);
        String r4 = r6.getString("pinned_folder_paths_ordered", null);
        if (r4 == null) goto L16;
        ArrayList r7 = new ArrayList();
        String[] r8 = r4.split("\n");
        int r9 = r8.length;
    L8:
        if (r3 >= r9) goto L15;
        String r10 = r8[r3];
        if (r10 == null) goto L14;
        if (r10.isEmpty() == true) goto L14;
        r7.add(r10);
    L14:
        r3 = r3 + 1;
        goto L8
    L15:
        return r7;
    L16:
        Set<String> r11 = r6.getStringSet("pinned_folder_paths", null);
        if (r11 == null) goto L19;
        ArrayList r12 = new ArrayList(r11);
    L21:
        if (r12.isEmpty() == true) goto L23;
        r6.edit().putString("pinned_folder_paths_ordered", d(r12)).apply();
    L23:
        return r12;
    L19:
        r12 = new ArrayList();
        goto L21
    L4:
        return new ArrayList();
    }

    public static void c(Context r5, List r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.isEmpty() == true) goto L34;
        if (r5 == null) goto L8;
        final List r7 = b(r5);
    L10:
        if (r7.isEmpty() == true) goto L33;
        ArrayList r3 = new ArrayList();
        ArrayList r4 = new ArrayList();
        Iterator r8 = r6.iterator();
    L13:
        if (r8.hasNext() == false) goto L22;
        VideoFolderinfo r9 = (VideoFolderinfo) r8.next();
        if (r9 == null) goto L21;
        String r10 = r9.folderPath;
        if (r10 == null) goto L21;
        if (r7.contains(r10) == false) goto L21;
        r3.add(r9);
    L21:
        r4.add(r9);
        goto L13
    L22:
        Collections.sort(r3, new AnonymousClass1(r7));
        r6.clear();
        r6.addAll(r3);
        r6.addAll(r4);
        return;
    L33:
        return;
    L8:
        r7 = new ArrayList();
        goto L10
    }

    private static String d(List r3) {
        StringBuilder r4 = new StringBuilder();
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L15;
        String r6 = (String) r5.next();
        if (r6 == null) goto L4;
        if (r6.isEmpty() == true) goto L4;
        if (r4.length() <= 0) goto L13;
        r4.append("\n");
    L13:
        r4.append(r6);
        goto L4
    L15:
        return r4.toString();
    }

    public static void e(Context r3, String r4, boolean r5) {
        if (r3 == null) goto L10;
        if (r4 == null) goto L11;
        SharedPreferences r6 = r3.getSharedPreferences("pinned_folders_pref", 0);
        List r7 = b(r3);
        r7.remove(r4);
        if (r5 == false) goto L8;
        r7.add(0, r4);
    L8:
        r6.edit().putString("pinned_folder_paths_ordered", d(r7)).putStringSet("pinned_folder_paths", new HashSet(r7)).apply();
        return;
    L11:
        return;
    }

    public static void f(Context r3, List r4, int r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isEmpty() == true) goto L26;
        if (r5 != 0) goto L8;
        Collections.sort(r4, new CustomComparatorFolder());     // Catch: Exception -> L23
        return;
    L8:
        if (r5 != 1) goto L10;
        Collections.sort(r4, new CustomComparatorFolder());     // Catch: Exception -> L23
        Collections.reverse(r4);     // Catch: Exception -> L23
        return;
    L10:
        if (r5 != 2) goto L12;
        Collections.sort(r4, new FiolderNameComparator());     // Catch: Exception -> L23
        Collections.reverse(r4);     // Catch: Exception -> L23
        return;
    L12:
        if (r5 == 3) goto L15;
        Collections.sort(r4, new FiolderNameComparator());     // Catch: Exception -> L23
        Collections.reverse(r4);     // Catch: Exception -> L23
        return;
    L15:
        Collections.sort(r4, new FiolderNameComparator());     // Catch: Exception -> L23
        return;
    L27:
        return;
    }

    public static void g(Context r3, List r4) {
        if (r3 == null) goto L9;
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.isEmpty() == true) goto L11;
        f(r3, r4, AppThemePrefrences.g(r3, "VIDEO_FOLDER_SORT_BY", 2));
        c(r3, r4);
        return;
    L11:
        return;
    }
}
