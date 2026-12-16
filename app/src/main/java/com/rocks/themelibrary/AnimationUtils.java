package com.rocks.themelibrary;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: classes6.dex */
public class AnimationUtils {

    /* JADX INFO: renamed from: com.rocks.themelibrary.AnimationUtils$1, reason: invalid class name */
    class AnonymousClass1 extends Animation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f74168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f74169b;

        @Override // android.view.animation.Animation
        protected void applyTransformation(float r3, Transformation r4) {
            ViewGroup.LayoutParams r5 = this.f74168a.getLayoutParams();
            if (r3 != 1.0f) goto L5;
            int r6 = -2;
        L6:
            r5.height = r6;
            this.f74168a.requestLayout();
            return;
        L5:
            r6 = (int) (this.f74169b * r3);
            goto L6
        }

        @Override // android.view.animation.Animation
        public boolean willChangeBounds() {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.rocks.themelibrary.AnimationUtils$2, reason: invalid class name */
    class AnonymousClass2 extends Animation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f74170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f74171b;

        @Override // android.view.animation.Animation
        protected void applyTransformation(float r3, Transformation r4) {
            if (r3 != 1.0f) goto L6;
            this.f74170a.setVisibility(8);
            return;
        L6:
            ViewGroup.LayoutParams r5 = this.f74170a.getLayoutParams();
            int r6 = this.f74171b;
            r5.height = r6 - ((int) (r6 * r3));
            this.f74170a.requestLayout();
        }

        @Override // android.view.animation.Animation
        public boolean willChangeBounds() {
            return true;
        }
    }
}
