package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.widget.AbsListView;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public class ListPreloader<T> implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PreloadTargetQueue f24387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RequestManager f24388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PreloadModelProvider f24389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PreloadSizeProvider f24390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f24391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f24392g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f24393h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f24394i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f24395j;

    public interface PreloadModelProvider<U> {
        List a(int r3);

        RequestBuilder b(Object r3);
    }

    public interface PreloadSizeProvider<T> {
        int[] a(Object r3, int r4, int r5);
    }

    private static final class PreloadTarget implements Target<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f24397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Request f24398c;

        @Override // com.bumptech.glide.request.target.Target
        public Request b() {
            return this.f24398c;
        }

        @Override // com.bumptech.glide.request.target.Target
        public void c(SizeReadyCallback r3) {
        }

        @Override // com.bumptech.glide.request.target.Target
        public void d(Drawable r3) {
        }

        @Override // com.bumptech.glide.request.target.Target
        public void e(Object r3, Transition r4) {
        }

        @Override // com.bumptech.glide.request.target.Target
        public void g(Drawable r3) {
        }

        @Override // com.bumptech.glide.request.target.Target
        public void h(Request r3) {
            this.f24398c = r3;
        }

        @Override // com.bumptech.glide.request.target.Target
        public void i(Drawable r3) {
        }

        @Override // com.bumptech.glide.request.target.Target
        public void j(SizeReadyCallback r3) {
            r3.d(this.f24397b, this.f24396a);
        }

        @Override // com.bumptech.glide.manager.LifecycleListener
        public void onDestroy() {
        }

        @Override // com.bumptech.glide.manager.LifecycleListener
        public void onStart() {
        }

        @Override // com.bumptech.glide.manager.LifecycleListener
        public void onStop() {
        }
    }

    private static final class PreloadTargetQueue {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Queue f24399a;

        public PreloadTarget a(int r3, int r4) {
            PreloadTarget r5 = (PreloadTarget) this.f24399a.poll();
            this.f24399a.offer(r5);
            r5.f24397b = r3;
            r5.f24396a = r4;
            return r5;
        }
    }

    private void a() {
        int r3 = 0;
    L4:
        if (r3 >= this.f24387b.f24399a.size()) goto L6;
        this.f24388c.n(this.f24387b.a(0, 0));
        r3 = r3 + 1;
        goto L4
    }

    private void b(int r5, int r6) {
        if (r5 >= r6) goto L4;
        int r3 = Math.max(this.f24391f, r5);
        int r4 = r6;
    L5:
        int r7 = Math.min(this.f24394i, r4);
        int r8 = Math.min(this.f24394i, Math.max(0, r3));
        if (r5 >= r6) goto L10;
        int r9 = r8;
    L8:
        if (r9 >= r7) goto L13;
        d(this.f24389d.a(r9), r9, true);
        r9 = r9 + 1;
    L13:
        this.f24392g = r8;
        this.f24391f = r7;
        return;
    L10:
        int r10 = r7 - 1;
    L11:
        if (r10 < r8) goto L13;
        d(this.f24389d.a(r10), r10, false);
        r10 = r10 - 1;
        goto L11
    L4:
        r4 = Math.min(this.f24392g, r5);
        r3 = r6;
        goto L5
    }

    private void c(int r3, boolean r4) {
        if (this.f24395j == r4) goto L5;
        this.f24395j = r4;
        a();
    L5:
        if (r4 == false) goto L7;
        int r5 = this.f24386a;
    L8:
        b(r3, r5 + r3);
        return;
    L7:
        r5 = -this.f24386a;
        goto L8
    }

    private void d(List r3, int r4, boolean r5) {
        int r6 = r3.size();
        if (r5 == false) goto L7;
        int r7 = 0;
    L5:
        if (r7 >= r6) goto L10;
        e(r3.get(r7), r4, r7);
        r7 = r7 + 1;
        goto L5
    L10:
        return;
    L7:
        int r8 = r6 - 1;
    L8:
        if (r8 < 0) goto L13;
        e(r3.get(r8), r4, r8);
        r8 = r8 - 1;
        goto L8
    }

    private void e(Object r3, int r4, int r5) {
        if (r3 == null) goto L12;
        int[] r6 = this.f24390e.a(r3, r4, r5);
        if (r6 == null) goto L13;
        RequestBuilder r7 = this.f24389d.b(r3);
        if (r7 != null) goto L10;
        return;
    L10:
        r7.Q0(this.f24387b.a(r6[0], r6[1]));
        return;
    L13:
        return;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView r3, int r4, int r5, int r6) {
        if (this.f24394i != 0) goto L6;
        if (r6 != 0) goto L6;
        return;
    L6:
        this.f24394i = r6;
        int r7 = this.f24393h;
        if (r4 <= r7) goto L9;
        c(r5 + r4, true);
    L11:
        this.f24393h = r4;
        return;
    L9:
        if (r4 >= r7) goto L11;
        c(r4, false);
        goto L11
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView r3, int r4) {
    }
}
