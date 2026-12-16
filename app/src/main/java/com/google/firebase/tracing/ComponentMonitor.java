package com.google.firebase.tracing;

import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.ComponentRegistrarProcessor;
import f0.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ComponentMonitor implements ComponentRegistrarProcessor {
    public ComponentMonitor() {
    }

    public static /* synthetic */ Object b(String r3, Component r4, ComponentContainer r5) {
        FirebaseTrace.b(r3);     // Catch: Throwable -> L5
        Object r6 = r4.h().create(r5);     // Catch: Throwable -> L5
        FirebaseTrace.a();
        return r6;
    L5:
        th = move-exception;
        FirebaseTrace.a();
        throw th;
    }

    @Override // com.google.firebase.components.ComponentRegistrarProcessor
    public List a(ComponentRegistrar r5) {
        ArrayList r3 = new ArrayList();
        Iterator r6 = r5.getComponents().iterator();
    L4:
        if (r6.hasNext() == false) goto L9;
        final Component r4 = (Component) r6.next();
        final String r7 = r4.i();
        if (r7 == null) goto L8;
        r4 = r4.r(new a(r7, r4));
    L8:
        r3.add(r4);
        goto L4
    L9:
        return r3;
    }
}
