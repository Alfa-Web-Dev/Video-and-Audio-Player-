package com.bumptech.glide.request.transition;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: classes2.dex */
public class DrawableCrossFadeFactory implements TransitionFactory<Drawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f25545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f25546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DrawableCrossFadeTransition f25547c;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f25548a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f25549b;

        public Builder() {
            this(300);
        }

        public DrawableCrossFadeFactory a() {
            return new DrawableCrossFadeFactory(this.f25548a, this.f25549b);
        }

        public Builder b(boolean r3) {
            this.f25549b = r3;
            return this;
        }

        public Builder(int r3) {
            this.f25548a = r3;
        }
    }

    protected DrawableCrossFadeFactory(int r3, boolean r4) {
        this.f25545a = r3;
        this.f25546b = r4;
    }

    private Transition b() {
        if (this.f25547c != null) goto L6;
        this.f25547c = new DrawableCrossFadeTransition(this.f25545a, this.f25546b);
    L6:
        return this.f25547c;
    }

    @Override // com.bumptech.glide.request.transition.TransitionFactory
    public Transition a(DataSource r3, boolean r4) {
        if (r3 != DataSource.f24539e) goto L7;
        return NoTransition.b();
    L7:
        return b();
    }
}
