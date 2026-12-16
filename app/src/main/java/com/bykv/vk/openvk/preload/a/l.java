package com.bykv.vk.openvk.preload.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
abstract class l<IN, OUT> extends d<IN, OUT> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, a> f25639d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        List<h> f25640a;

        public a() {
            this.f25640a = new ArrayList();
        }

        public final a a(h r3) {
            this.f25640a.add(r3);
            return this;
        }

        public final a a(List<h> r3) {
            this.f25640a.addAll(r3);
            return this;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map<String, a> f25641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.bykv.vk.openvk.preload.a.b.a f25642b;

        public b() {
            this.f25641a = new HashMap();
        }

        public final a a(String r3) {
            if (this.f25641a.containsKey(r3) == true) goto L7;
            a r4 = new a();
            this.f25641a.put(r3, r4);
            return r4;
        L7:
            throw new IllegalArgumentException("duplicated branch name");
        }

        public final h a(Class<? extends l> r3) {
            return h.a.a().a(r3).a(new Object[]{this.f25641a}).a(this.f25642b).b();
        }
    }

    l() {
    }

    final Map<String, a> a() {
        return this.f25639d;
    }

    static boolean a(List<h> r3) {
        if (r3.isEmpty() == false) goto L6;
        return false;
    L6:
        if (r3.get(r3.size() - 1).f25627a != f.class) goto L8;
        return true;
    L8:
        return false;
    }

    @Override // com.bykv.vk.openvk.preload.a.d
    protected final void a(Object... r3) {
        super.a(r3);
        if (r3 == null) goto L14;
        if (r3.length != 1) goto L14;
        Object r4 = r3[0];
        if (r4 == null) goto L14;
        this.f25639d = (Map) r4;     // Catch: ClassCastException -> L10
        return;
    L10:
        e = move-exception;
        throw new IllegalArgumentException(e);
    L14:
        throw new IllegalStateException("args error");
    }
}
