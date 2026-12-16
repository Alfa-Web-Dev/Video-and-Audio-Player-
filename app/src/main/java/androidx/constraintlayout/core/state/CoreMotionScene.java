package androidx.constraintlayout.core.state;

/* JADX INFO: loaded from: classes.dex */
public interface CoreMotionScene {
    String getConstraintSet(int r3);

    String getConstraintSet(String r3);

    String getTransition(String r3);

    void setConstraintSetContent(String r3, String r4);

    void setDebugName(String r3);

    void setTransitionContent(String r3, String r4);
}
