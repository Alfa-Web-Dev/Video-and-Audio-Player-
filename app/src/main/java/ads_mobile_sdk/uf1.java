package ads_mobile_sdk;

import android.view.InputEvent;
import android.view.MotionEvent;
import java.util.ArrayDeque;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class uf1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f16028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InputEvent f16029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MotionEvent f16030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public sf1 f16031d;

    public uf1() {
        this.f16028a = new ArrayDeque();
        this.f16031d = new sf1();
    }

    public final synchronized void a(HashMap r3) {
        monitor-enter(this);
        InputEvent r4 = this.f16029b;     // Catch: Throwable -> L6
        if (r4 == null) goto L8;
        r3.put("evt", r4);     // Catch: Throwable -> L6
    L8:
        MotionEvent r5 = this.f16030c;     // Catch: Throwable -> L6
        if (r5 == null) goto L11;
        r3.put("nv", r5);     // Catch: Throwable -> L6
    L11:
        r3.put("oe", this.f16031d);     // Catch: Throwable -> L6
        ArrayDeque r6 = this.f16028a;     // Catch: Throwable -> L6
        r3.put("ro", r6.toArray(new tf1[r6.size()]));     // Catch: Throwable -> L6
        this.f16031d = new sf1();     // Catch: Throwable -> L6
        this.f16028a.clear();     // Catch: Throwable -> L6
        this.f16030c = null;     // Catch: Throwable -> L6
        this.f16029b = null;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void a(InputEvent r10) {
        monitor-enter(this);
        this.f16029b = r10;     // Catch: Throwable -> L8
        if ((r10 instanceof MotionEvent) == false) goto L26;
        MotionEvent r11 = (MotionEvent) r10;     // Catch: Throwable -> L8
        if (r11.getAction() != 1) goto L10;
        this.f16030c = MotionEvent.obtain(r11);     // Catch: Throwable -> L8
    L10:
        sf1 r3 = this.f16031d;     // Catch: Throwable -> L8
        r3.getClass();     // Catch: Throwable -> L8
        int r4 = r11.getAction();     // Catch: Throwable -> L8
        if (r4 == 0) goto L21;
        if (r4 != 1) goto L14;
        r3.f14472c++;     // Catch: Throwable -> L8
        double r5 = r3.f14474e;     // Catch: Throwable -> L8
        double r6 = r3.f14475f;     // Catch: Throwable -> L8
        r3.f14476g = Math.hypot(((double) r11.getRawX()) - r5, ((double) r11.getRawY()) - r6) + r3.f14476g;     // Catch: Throwable -> L8
        r3.f14474e = r11.getRawX();     // Catch: Throwable -> L8
        r3.f14475f = r11.getRawY();     // Catch: Throwable -> L8
    L23:
        if (this.f16028a.size() < 6) goto L25;
        this.f16028a.remove();     // Catch: Throwable -> L8
    L25:
        this.f16028a.add(new tf1(r11));     // Catch: Throwable -> L8
        goto L26
    L14:
        if (r4 != 2) goto L16;
        r3.f14471b += (long) (r11.getHistorySize() + 1);     // Catch: Throwable -> L8
        double r7 = r3.f14474e;     // Catch: Throwable -> L8
        double r8 = r3.f14475f;     // Catch: Throwable -> L8
        r3.f14476g = Math.hypot(((double) r11.getRawX()) - r7, ((double) r11.getRawY()) - r8) + r3.f14476g;     // Catch: Throwable -> L8
        r3.f14474e = r11.getRawX();     // Catch: Throwable -> L8
        r3.f14475f = r11.getRawY();     // Catch: Throwable -> L8
        goto L23
    L16:
        if (r4 != 3) goto L23;
        r3.f14473d++;     // Catch: Throwable -> L8
        goto L23
    L21:
        r3.f14470a++;     // Catch: Throwable -> L8
        r3.f14476g = 0.0d;     // Catch: Throwable -> L8
        r3.f14474e = r11.getRawX();     // Catch: Throwable -> L8
        r3.f14475f = r11.getRawY();     // Catch: Throwable -> L8
        r3.f14477h = r11.getX();     // Catch: Throwable -> L8
        r3.f14478i = r11.getY();     // Catch: Throwable -> L8
        r3.f14479j = r11.getRawX();     // Catch: Throwable -> L8
        r3.f14480k = r11.getRawY();     // Catch: Throwable -> L8
    L26:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
