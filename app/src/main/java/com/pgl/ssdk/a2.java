package com.pgl.ssdk;

import com.pgl.ssdk.a1;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes5.dex */
public class a2<T extends a1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f58593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BlockingQueue<T> f58594b;

    private a2(int r3) {
        this.f58594b = new LinkedBlockingQueue();
        this.f58593a = r3;
    }

    public T a() {
        return this.f58594b.poll();
    }

    public static a2 a(int r3) {
        return new a2(r3);
    }
}
