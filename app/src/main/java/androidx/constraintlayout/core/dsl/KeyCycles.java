package androidx.constraintlayout.core.dsl;

import androidx.constraintlayout.core.motion.utils.TypedValues;

/* JADX INFO: loaded from: classes.dex */
public class KeyCycles extends KeyAttributes {
    private float[] mWaveOffset;
    private float[] mWavePeriod;
    private float[] mWavePhase;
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

    KeyCycles(int r3, String... r4) {
        super(r3, r4);
        this.mWaveShape = null;
        this.mWavePeriod = null;
        this.mWaveOffset = null;
        this.mWavePhase = null;
        this.TYPE = TypedValues.CycleType.NAME;
    }

    @Override // androidx.constraintlayout.core.dsl.KeyAttributes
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

    public float[] getWaveOffset() {
        return this.mWaveOffset;
    }

    public float[] getWavePeriod() {
        return this.mWavePeriod;
    }

    public float[] getWavePhase() {
        return this.mWavePhase;
    }

    public Wave getWaveShape() {
        return this.mWaveShape;
    }

    public void setWaveOffset(float... r3) {
        this.mWaveOffset = r3;
    }

    public void setWavePeriod(float... r3) {
        this.mWavePeriod = r3;
    }

    public void setWavePhase(float... r3) {
        this.mWavePhase = r3;
    }

    public void setWaveShape(Wave r3) {
        this.mWaveShape = r3;
    }
}
