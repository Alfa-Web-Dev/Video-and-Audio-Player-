package org.slf4j.helpers;

import java.util.HashMap;
import java.util.Map;
import org.slf4j.spi.MDCAdapter;

/* JADX INFO: loaded from: classes4.dex */
public class BasicMDCAdapter implements MDCAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InheritableThreadLocal f99695a;

    /* JADX INFO: renamed from: org.slf4j.helpers.BasicMDCAdapter$1, reason: invalid class name */
    class AnonymousClass1 extends InheritableThreadLocal<Map<String, String>> {
        protected Map a(Map r3) {
            if (r3 != null) goto L6;
            return null;
        L6:
            return new HashMap(r3);
        }

        @Override // java.lang.InheritableThreadLocal
        protected /* bridge */ /* synthetic */ Map<String, String> childValue(Map<String, String> r3) {
            return a(r3);
        }
    }

    @Override // org.slf4j.spi.MDCAdapter
    public Map a() {
        Map r3 = (Map) this.f99695a.get();
        if (r3 != null) goto L5;
        return null;
    L5:
        return new HashMap(r3);
    }

    @Override // org.slf4j.spi.MDCAdapter
    public void b(Map r3) {
        this.f99695a.set(new HashMap(r3));
    }

    @Override // org.slf4j.spi.MDCAdapter
    public void clear() {
        Map r3 = (Map) this.f99695a.get();
        if (r3 == null) goto L6;
        r3.clear();
        this.f99695a.remove();
        return;
    }

    @Override // org.slf4j.spi.MDCAdapter
    public void remove(String r3) {
        Map r4 = (Map) this.f99695a.get();
        if (r4 == null) goto L6;
        r4.remove(r3);
        return;
    }
}
