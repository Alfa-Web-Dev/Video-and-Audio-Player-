package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.ConstraintReference;
import androidx.constraintlayout.core.state.HelperReference;
import androidx.constraintlayout.core.state.State;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class AlignVerticallyReference extends HelperReference {
    private float mBias;

    public AlignVerticallyReference(State r3) {
        super(r3, State.Helper.ALIGN_VERTICALLY);
        this.mBias = 0.5f;
    }

    @Override // androidx.constraintlayout.core.state.HelperReference, androidx.constraintlayout.core.state.ConstraintReference, androidx.constraintlayout.core.state.Reference
    public void apply() {
        Iterator<Object> r3 = this.mReferences.iterator();
    L4:
        if (r3.hasNext() == false) goto L22;
        Object r4 = r3.next();
        ConstraintReference r5 = this.mHelperState.constraints(r4);
        r5.clearVertical();
        Object r6 = this.mTopToTop;
        if (r6 == null) goto L8;
        r5.topToTop(r6);
    L12:
        Object r7 = this.mBottomToTop;
        if (r7 == null) goto L15;
        r5.bottomToTop(r7);
    L19:
        float r8 = this.mBias;
        if (r8 == 0.5f) goto L4;
        r5.verticalBias(r8);
        goto L4
    L15:
        Object r9 = this.mBottomToBottom;
        if (r9 == null) goto L18;
        r5.bottomToBottom(r9);
        goto L19
    L18:
        r5.bottomToBottom(State.PARENT);
        goto L19
    L8:
        Object r10 = this.mTopToBottom;
        if (r10 == null) goto L11;
        r5.topToBottom(r10);
        goto L12
    L11:
        r5.topToTop(State.PARENT);
        goto L12
    }
}
