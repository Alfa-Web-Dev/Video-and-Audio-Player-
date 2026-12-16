package com.facebook.ads.redexgen.X;

import android.app.ActivityManager;
import android.content.Context;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.p3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2334p3 {
    public static byte[] A00;
    public static String[] A01;

    public static String A02(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = r7[r8] ^ r6;
        if (A01[4].charAt(13) == '3') goto L9;
        A01[2] = "lr9od7US3THgayVRC3YximplGEeGYREs";
        r7[r8] = (byte) (r3 ^ 10);
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A03() {
        A00 = new byte[]{60, 62, 41, 52, 43, 52, 41, 36, 54, 57, 51, 37, 56, 62, 51, 121, 62, 57, 35, 50, 57, 35, 121, 52, 54, 35, 50, 48, 56, 37, 46, 121, 27, 22, 2, 25, 20, 31, 18, 5};
    }

    static {
        A01 = new String[]{"4Hyw1ld0", "fEzx6YE0SeCvem7jc58qc1uowK5CeHyF", "mKjUZIiYyhCBAWVMkGfhIPNFhY8yjY7b", "XoO13E9Z", "T5DEyuoaMCuUHewoghibS1K19XR2WHTa", "iIUB3596vuf", "PRfLmBQ8OOom6oFwc8jxiiNxNKuVVsiK", "TWoMGSFYHQz"};
        A03();
    }

    public static EnumC2333p2 A00(Context r3) {
        return A01(r3);
    L5:
        return EnumC2333p2.A04;
    }

    public static EnumC2333p2 A01(Context r5) {
        if (r5 == null) goto L4;
        ActivityManager mgr = (ActivityManager) r5.getSystemService(A02(0, 8, 87));
        if (mgr == null) goto L8;
        List<ActivityManager.AppTask> tasks = mgr.getAppTasks();
        if (tasks.isEmpty() == true) goto L12;
        Iterator<ActivityManager.AppTask> r6 = tasks.iterator();
    L15:
        if (r6.hasNext() == false) goto L32;
        ActivityManager.RecentTaskInfo taskInfo = r6.next().getTaskInfo();
        if (taskInfo == null) goto L15;
        if (taskInfo.baseIntent == null) goto L15;
        Set<String> r3 = taskInfo.baseIntent.getCategories();
        if (A01[4].charAt(13) == '3') goto L30;
        String[] r4 = A01;
        r4[7] = "rbRaEFWiZz7";
        r4[5] = "WgbgXmtUXm5";
        if (r3 == null) goto L15;
        if (taskInfo.baseIntent.getCategories().contains(A02(8, 32, 93)) == false) goto L15;
        return EnumC2333p2.A05;
    L30:
        throw new RuntimeException();
    L32:
        return EnumC2333p2.A08;
    L12:
        return EnumC2333p2.A0A;
    L8:
        return EnumC2333p2.A07;
    L4:
        return EnumC2333p2.A0C;
    }
}
