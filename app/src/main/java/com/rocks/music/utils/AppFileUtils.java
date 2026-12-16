package com.rocks.music.utils;

import android.graphics.Point;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.malmstein.fenster.activity.MyApplication;
import java.io.FileFilter;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public class AppFileUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Comparator f69167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static FileFilter f69168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static FileFilter f69169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static float f69170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Point f69171e;

    static {
        f69167a = new AnonymousClass1();
        f69168b = new AnonymousClass2();
        f69169c = new AnonymousClass3();
        f69170d = 1.0f;
        f69171e = new Point();
        f69170d = MyApplication.d().getResources().getDisplayMetrics().density;
        a();
    }

    private static void a() {
        WindowManager r3 = (WindowManager) MyApplication.d().getSystemService("window");     // Catch: Exception -> L8
        if (r3 == null) goto L13;
        Display r4 = r3.getDefaultDisplay();     // Catch: Exception -> L8
        if (r4 == null) goto L14;
        r4.getSize(f69171e);     // Catch: Exception -> L8
        return;
    L14:
        return;
    L13:
        return;
    L8:
        e = move-exception;
        Log.e("tmessages", e.toString());
    }
}
