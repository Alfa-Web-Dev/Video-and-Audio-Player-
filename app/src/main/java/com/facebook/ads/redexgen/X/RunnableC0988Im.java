package com.facebook.ads.redexgen.X;

import android.os.Bundle;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Im, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC0988Im implements Runnable {
    public static String[] A02;
    public final /* synthetic */ Bundle A00;
    public final /* synthetic */ BinderC0989In A01;

    static {
        A02 = new String[]{"Gvz2hK", "1rIojERfVK3rt53vZqI6", "BSpmlkgSaKXi9tmDb5zA", "YLnhrolGJ7vL3tA5kypQ", "ZY45dIc9ttY4FGIEwOGgEqv3zJcz7KeS", "IxbXWG", "ISinlABUmmYsKY6wSWlYJYcMbtfoCqOH", "69JPO7cGcBaWHahQ25jfpFzKqOsmdCxZ"};
    }

    public RunnableC0988Im(BinderC0989In r3, Bundle r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L15;
        return;
    L15:
        this.A01.A01.A04(this.A00);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        String[] r3 = A02;
        String r4 = r3[0];
        String r5 = r3[5];
        if (r4.length() != r5.length()) goto L12;
        String[] r6 = A02;
        r6[7] = "ugGsrJziNPgAdY8YeUEdN5HBiaOGbg7z";
        r6[6] = "5JjX5z15lljrW4oydWnreK41PNq9lUZE";
        AbstractC2313oi.A00(th, this);
        return;
    L12:
        throw new RuntimeException();
    }
}
