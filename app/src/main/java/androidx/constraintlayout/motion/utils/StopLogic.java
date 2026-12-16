package androidx.constraintlayout.motion.utils;

import androidx.constraintlayout.core.motion.utils.SpringStopEngine;
import androidx.constraintlayout.core.motion.utils.StopEngine;
import androidx.constraintlayout.core.motion.utils.StopLogicEngine;
import androidx.constraintlayout.motion.widget.MotionInterpolator;

/* JADX INFO: loaded from: classes.dex */
public class StopLogic extends MotionInterpolator {
    private StopEngine mEngine;
    private SpringStopEngine mSpringStopEngine;
    private StopLogicEngine mStopLogicEngine;

    public StopLogic() {
        StopLogicEngine r3 = new StopLogicEngine();
        this.mStopLogicEngine = r3;
        this.mEngine = r3;
    }

    public void config(float r8, float r9, float r10, float r11, float r12, float r13) {
        StopLogicEngine r3 = this.mStopLogicEngine;
        this.mEngine = r3;
        r3.config(r8, r9, r10, r11, r12, r13);
    }

    public String debug(String r3, float r4) {
        return this.mEngine.debug(r3, r4);
    }

    @Override // androidx.constraintlayout.motion.widget.MotionInterpolator, android.animation.TimeInterpolator
    public float getInterpolation(float r3) {
        return this.mEngine.getInterpolation(r3);
    }

    public float getVelocity(float r3) {
        return this.mEngine.getVelocity(r3);
    }

    public boolean isStopped() {
        return this.mEngine.isStopped();
    }

    public void springConfig(float r11, float r12, float r13, float r14, float r15, float r16, float r17, int r18) {
        if (this.mSpringStopEngine != null) goto L5;
        this.mSpringStopEngine = new SpringStopEngine();
    L5:
        SpringStopEngine r3 = this.mSpringStopEngine;
        this.mEngine = r3;
        r3.springConfig(r11, r12, r13, r14, r15, r16, r17, r18);
    }

    @Override // androidx.constraintlayout.motion.widget.MotionInterpolator
    public float getVelocity() {
        return this.mEngine.getVelocity();
    }
}
