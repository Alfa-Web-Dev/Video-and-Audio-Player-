package androidx.constraintlayout.core.dsl;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;

/* JADX INFO: loaded from: classes.dex */
public class KeyPosition extends Keys {
    private int mFrame;
    private float mPercentHeight;
    private float mPercentWidth;
    private float mPercentX;
    private float mPercentY;
    private Type mPositionType;
    private String mTarget;
    private String mTransitionEasing;

    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type CARTESIAN = null;
        public static final Type PATH = null;
        public static final Type SCREEN = null;

        private static /* synthetic */ Type[] $values() {
            return new Type[]{CARTESIAN, SCREEN, PATH};
        }

        static {
            CARTESIAN = new Type("CARTESIAN", 0);
            SCREEN = new Type("SCREEN", 1);
            PATH = new Type(AndroidStaticDeviceInfoDataSource.ENVIRONMENT_VARIABLE_PATH, 2);
            $VALUES = $values();
        }

        private Type(String r3, int r4) {
            super(r3, r4);
        }

        public static Type valueOf(String r3) {
            return (Type) Enum.valueOf(Type.class, r3);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public KeyPosition(String r3, int r4) {
        this.mTarget = null;
        this.mTransitionEasing = null;
        this.mFrame = 0;
        this.mPercentWidth = Float.NaN;
        this.mPercentHeight = Float.NaN;
        this.mPercentX = Float.NaN;
        this.mPercentY = Float.NaN;
        this.mPositionType = Type.CARTESIAN;
        this.mTarget = r3;
        this.mFrame = r4;
    }

    public int getFrames() {
        return this.mFrame;
    }

    public float getPercentHeight() {
        return this.mPercentHeight;
    }

    public float getPercentWidth() {
        return this.mPercentWidth;
    }

    public float getPercentX() {
        return this.mPercentX;
    }

    public float getPercentY() {
        return this.mPercentY;
    }

    public Type getPositionType() {
        return this.mPositionType;
    }

    public String getTarget() {
        return this.mTarget;
    }

    public String getTransitionEasing() {
        return this.mTransitionEasing;
    }

    public void setFrames(int r3) {
        this.mFrame = r3;
    }

    public void setPercentHeight(float r3) {
        this.mPercentHeight = r3;
    }

    public void setPercentWidth(float r3) {
        this.mPercentWidth = r3;
    }

    public void setPercentX(float r3) {
        this.mPercentX = r3;
    }

    public void setPercentY(float r3) {
        this.mPercentY = r3;
    }

    public void setPositionType(Type r3) {
        this.mPositionType = r3;
    }

    public void setTarget(String r3) {
        this.mTarget = r3;
    }

    public void setTransitionEasing(String r3) {
        this.mTransitionEasing = r3;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("KeyPositions:{\n");
        append(r3, TypedValues.AttributesType.S_TARGET, this.mTarget);
        r3.append("frame:");
        r3.append(this.mFrame);
        r3.append(",\n");
        if (this.mPositionType == null) goto L5;
        r3.append("type:'");
        r3.append(this.mPositionType);
        r3.append("',\n");
    L5:
        append(r3, "easing", this.mTransitionEasing);
        append(r3, "percentX", this.mPercentX);
        append(r3, "percentY", this.mPercentY);
        append(r3, "percentWidth", this.mPercentWidth);
        append(r3, "percentHeight", this.mPercentHeight);
        r3.append("},\n");
        return r3.toString();
    }
}
