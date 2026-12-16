package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.facebook.ads.internal.context.Repairable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0952Hc extends C2097lA {
    public static String[] A06;
    public WeakReference<Activity> A00;
    public WeakHashMap<Repairable, Boolean> A01;
    public final C2095l8 A02;
    public final AtomicReference<InterfaceC2094l7> A03;
    public final AtomicReference<Object> A04;
    public final AtomicReference<InterfaceC1642df> A05;

    static {
        A06 = new String[]{"X2XwTp9cKPrsKt8nnsNrr4kzY8H6fo9U", "SYDx4pa2oLtOnCxt4l9slcAsJVX17", "Ktbncp6BUHUyG8VpVa87zDZ4pVgXb", "697llskWaiD0", "zjkPaZGeICZRQbBHOdPJm8zqRs5ofq42", "OjtN7hHvLZrci2lMJuqCcc7IsxYWRGMj", "Pfr7ktMWLkOUKtldLLax33ooDo", "AIe8uS1x9EYXvM4HhYe86uhhSayJeZWe"};
    }

    public C0952Hc(Activity r3, InterfaceC2099lC r4, InterfaceC1642df r5) {
        super(r3.getApplicationContext(), r4);
        this.A01 = new WeakHashMap();
        this.A05 = new AtomicReference();
        this.A03 = new AtomicReference();
        this.A02 = new C2095l8();
        this.A04 = new AtomicReference();
        this.A05.set(r5);
        this.A00 = new WeakReference(r3);
    }

    public C0952Hc(Context r3, InterfaceC2099lC r4, InterfaceC1642df r5) {
        super(r3.getApplicationContext(), r4);
        this.A01 = new WeakHashMap();
        this.A05 = new AtomicReference();
        this.A03 = new AtomicReference();
        this.A02 = new C2095l8();
        this.A04 = new AtomicReference();
        this.A05.set(r5);
        Activity r6 = A00(r3);
        if (r6 == null) goto L6;
        this.A00 = new WeakReference(r6);
        return;
    L6:
        this.A00 = new WeakReference(null);
    }

    public static Activity A00(Context r4) {
    L2:
        boolean r3 = r4 instanceof ContextWrapper;
        if (A06[3].length() != 12) goto L5;
        A06[6] = "yJQbBA22nGzLcakEAa6nG1va8g";
        if (r3 == false) goto L19;
        if ((r4 instanceof Activity) == true) goto L11;
        if ((r4 instanceof C0952Hc) == false) goto L18;
        if (((C0952Hc) r4).A0E() == null) goto L18;
        return ((C0952Hc) r4).A0E();
    L18:
        r4 = ((ContextWrapper) r4).getBaseContext();
        goto L2
    L11:
        return (Activity) r4;
    L19:
        return null;
    L5:
        throw new RuntimeException();
    }

    public final Activity A0E() {
        return this.A00.get();
    }

    public InterfaceC1642df A0F() {
        InterfaceC1642df funnel = this.A05.get();
        if (funnel == null) goto L5;
        return funnel;
    L5:
        return new C1082Mi();
    }

    public final InterfaceC2094l7 A0G() {
        return this.A03.get();
    }

    public final C2095l8 A0H() {
        return this.A02;
    }

    public final Object A0I() {
        return this.A04.get();
    }

    public final void A0J(Activity r3) {
        this.A00 = new WeakReference(r3);
    }

    public final void A0K(InterfaceC1642df r3) {
        this.A05.set(r3);
    }

    public final void A0L(C0952Hc r3) {
        r3.A01.putAll(this.A01);
        this.A01 = r3.A01;
    }

    public final void A0M(C0952Hc r3) {
        A0K(r3.A0F());
        A0D(r3.A0C());
        A0N(r3.A0G());
    }

    public final void A0N(InterfaceC2094l7 r3) {
        this.A03.set(r3);
    }

    public final void A0O(Repairable r3) {
        this.A01.put(r3, true);
    }

    public final void A0P(Object r3) {
        this.A04.set(r3);
    }

    public final void A0Q(Throwable r6) {
        Iterator<Map.Entry<Repairable, Boolean>> r4 = this.A01.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        Map.Entry<Repairable, Boolean> r3 = r4.next();
        if (A06[3].length() != 12) goto L8;
        A06[7] = "uNK1zxgBt2FFcnYPdsvApaChXeSIkfOy";
        r3.getKey().repair(r6);
        goto L4
    L8:
        throw new RuntimeException();
    }
}
