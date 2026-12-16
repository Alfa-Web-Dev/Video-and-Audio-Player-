package com.bumptech.glide.provider;

import com.bumptech.glide.load.ResourceEncoder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ResourceEncoderRegistry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f25393a;

    private static final class Entry<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f25394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ResourceEncoder f25395b;

        Entry(Class r3, ResourceEncoder r4) {
            this.f25394a = r3;
            this.f25395b = r4;
        }

        boolean a(Class r3) {
            return this.f25394a.isAssignableFrom(r3);
        }
    }

    public ResourceEncoderRegistry() {
        this.f25393a = new ArrayList();
    }

    public synchronized void a(Class r3, ResourceEncoder r4) {
        monitor-enter(this);
        this.f25393a.add(new Entry(r3, r4));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized ResourceEncoder b(Class r5) {
        monitor-enter(this);
        int r3 = this.f25393a.size();     // Catch: Throwable -> L10
        int r4 = 0;
    L4:
        if (r4 >= r3) goto L13;
        Entry r6 = (Entry) this.f25393a.get(r4);     // Catch: Throwable -> L10
        if (r6.a(r5) == true) goto L7;
        r4 = r4 + 1;
        goto L4
    L7:
        ResourceEncoder r7 = r6.f25395b;     // Catch: Throwable -> L10
        monitor-exit(this);
        return r7;
    L13:
        monitor-exit(this);
        return null;
    L10:
        th = move-exception;
        throw th;
    }
}
