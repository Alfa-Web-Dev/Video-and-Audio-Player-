package androidx.constraintlayout.core.dsl;

import androidx.constraintlayout.core.motion.utils.TypedValues;

/* JADX INFO: loaded from: classes.dex */
public class KeyCycle extends KeyAttribute {
    private static final String TAG = "KeyCycle";
    private float mWaveOffset;
    private float mWavePeriod;
    private float mWavePhase;
    private Wave mWaveShape;

    public static final enum Wave extends Enum<Wave> {
        private static final /* synthetic */ Wave[] $VALUES = null;
        public static final Wave COS = null;
        public static final Wave REVERSE_SAW = null;
        public static final Wave SAW = null;
        public static final Wave SIN = null;
        public static final Wave SQUARE = null;
        public static final Wave TRIANGLE = null;

        private static /* synthetic */ Wave[] $values() {
            return new Wave[]{SIN, SQUARE, TRIANGLE, SAW, REVERSE_SAW, COS};
        }

        static {
            SIN = new Wave("SIN", 0);
            SQUARE = new Wave("SQUARE", 1);
            TRIANGLE = new Wave("TRIANGLE", 2);
            SAW = new Wave("SAW", 3);
            REVERSE_SAW = new Wave("REVERSE_SAW", 4);
            COS = new Wave("COS", 5);
            $VALUES = $values();
        }

        private Wave(String r3, int r4) {
            super(r3, r4);
        }

        public static Wave valueOf(String r3) {
            return (Wave) Enum.valueOf(Wave.class, r3);
        }

        public static Wave[] values() {
            return (Wave[]) $VALUES.clone();
        }
    }

    KeyCycle(int r3, String r4) {
        super(r3, r4);
        this.mWaveShape = null;
        this.mWavePeriod = Float.NaN;
        this.mWaveOffset = Float.NaN;
        this.mWavePhase = Float.NaN;
        this.TYPE = "KeyCycle";
    }

    @Override // androidx.constraintlayout.core.dsl.KeyAttribute
    protected void attributesToString(StringBuilder r3) {
        super.attributesToString(r3);
        if (this.mWaveShape == null) goto L5;
        r3.append("shape:'");
        r3.append(this.mWaveShape);
        r3.append("',\n");
    L5:
        append(r3, TypedValues.CycleType.S_WAVE_PERIOD, this.mWavePeriod);
        append(r3, "offset", this.mWaveOffset);
        append(r3, TypedValues.CycleType.S_WAVE_PHASE, this.mWavePhase);
    }

    public float getOffset() {
        return this.mWaveOffset;
    }

    public float getPeriod() {
        return this.mWavePeriod;
    }

    public float getPhase() {
        return this.mWavePhase;
    }

    public Wave getShape() {
        return this.mWaveShape;
    }

    public void setOffset(float r3) {
        this.mWaveOffset = r3;
    }

    public void setPeriod(float r3) {
        this.mWavePeriod = r3;
    }

    public void setPhase(float r3) {
        this.mWavePhase = r3;
    }

    public void setShape(Wave r3) {
        this.mWaveShape = r3;
    }
}
