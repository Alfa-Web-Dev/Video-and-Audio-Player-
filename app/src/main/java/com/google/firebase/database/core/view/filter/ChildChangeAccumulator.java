package com.google.firebase.database.core.view.filter;

import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.Change;
import com.google.firebase.database.core.view.Event;
import com.google.firebase.database.snapshot.ChildKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ChildChangeAccumulator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f43590a;

    public ChildChangeAccumulator() {
        this.f43590a = new HashMap();
    }

    public List a() {
        return new ArrayList(this.f43590a.values());
    }

    public void b(Change r7) {
        Event.EventType r3 = r7.j();
        ChildKey r4 = r7.i();
        Event.EventType r5 = Event.EventType.f43546b;
        if (r3 != r5) goto L5;
    L10:
        boolean r6 = true;
    L11:
        Utilities.g(r6, "Only child changes supported for tracking");
        Utilities.f(true ^ r7.i().s());
        if (this.f43590a.containsKey(r4) == false) goto L40;
        Change r8 = (Change) this.f43590a.get(r4);
        Event.EventType r9 = r8.j();
        if (r3 == r5) goto L16;
    L19:
        Event.EventType r10 = Event.EventType.f43545a;
        if (r3 != r10) goto L24;
        if (r9 != r5) goto L24;
        this.f43590a.remove(r4);
        return;
    L24:
        if (r3 == r10) goto L26;
    L29:
        Event.EventType r11 = Event.EventType.f43548d;
        if (r3 != r11) goto L34;
        if (r9 != r5) goto L34;
        this.f43590a.put(r4, Change.b(r4, r7.k()));
        return;
    L34:
        if (r3 != r11) goto L39;
        if (r9 != r11) goto L39;
        this.f43590a.put(r4, Change.d(r4, r7.k(), r8.l()));
        return;
    L39:
        throw new IllegalStateException("Illegal combination of changes: " + r7 + " occurred after " + r8);
    L26:
        if (r9 != Event.EventType.f43548d) goto L29;
        this.f43590a.put(r4, Change.g(r4, r8.l()));
        return;
    L16:
        if (r9 != Event.EventType.f43545a) goto L19;
        this.f43590a.put(r7.i(), Change.d(r4, r7.k(), r8.k()));
        return;
    L40:
        this.f43590a.put(r7.i(), r7);
        return;
    L5:
        if (r3 == Event.EventType.f43548d) goto L10;
        if (r3 == Event.EventType.f43545a) goto L10;
        r6 = false;
        goto L11
    }
}
