package androidx.appcompat.view;

import android.view.animation.Interpolator;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class ViewPropertyAnimatorCompatSet {
    final ArrayList<ViewPropertyAnimatorCompat> mAnimators;
    private long mDuration;
    private Interpolator mInterpolator;
    private boolean mIsStarted;
    ViewPropertyAnimatorListener mListener;
    private final ViewPropertyAnimatorListenerAdapter mProxyListener;

    public ViewPropertyAnimatorCompatSet() {
        this.mDuration = -1;
        this.mProxyListener = new AnonymousClass1(this);
        this.mAnimators = new ArrayList();
    }

    public void cancel() {
        if (this.mIsStarted == true) goto L5;
        return;
    L5:
        Iterator<ViewPropertyAnimatorCompat> r3 = this.mAnimators.iterator();
    L7:
        if (r3.hasNext() == false) goto L9;
        r3.next().cancel();
        goto L7
    L9:
        this.mIsStarted = false;
    }

    void onAnimationsEnded() {
        this.mIsStarted = false;
    }

    public ViewPropertyAnimatorCompatSet play(ViewPropertyAnimatorCompat r3) {
        if (this.mIsStarted == true) goto L5;
        this.mAnimators.add(r3);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompatSet playSequentially(ViewPropertyAnimatorCompat r3, ViewPropertyAnimatorCompat r4) {
        this.mAnimators.add(r3);
        r4.setStartDelay(r3.getDuration());
        this.mAnimators.add(r4);
        return this;
    }

    public ViewPropertyAnimatorCompatSet setDuration(long r3) {
        if (this.mIsStarted == true) goto L5;
        this.mDuration = r3;
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompatSet setInterpolator(Interpolator r3) {
        if (this.mIsStarted == true) goto L5;
        this.mInterpolator = r3;
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompatSet setListener(ViewPropertyAnimatorListener r3) {
        if (this.mIsStarted == true) goto L5;
        this.mListener = r3;
    L5:
        return this;
    }

    public void start() {
        if (this.mIsStarted == false) goto L5;
        return;
    L5:
        Iterator<ViewPropertyAnimatorCompat> r3 = this.mAnimators.iterator();
    L7:
        if (r3.hasNext() == false) goto L18;
        ViewPropertyAnimatorCompat r4 = r3.next();
        long r5 = this.mDuration;
        if (r5 < 0) goto L11;
        r4.setDuration(r5);
    L11:
        Interpolator r6 = this.mInterpolator;
        if (r6 == null) goto L15;
        r4.setInterpolator(r6);
    L15:
        if (this.mListener == null) goto L17;
        r4.setListener(this.mProxyListener);
    L17:
        r4.start();
        goto L7
    L18:
        this.mIsStarted = true;
    }
}
