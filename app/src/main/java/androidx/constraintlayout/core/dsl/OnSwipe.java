package androidx.constraintlayout.core.dsl;

/* JADX INFO: loaded from: classes.dex */
public class OnSwipe {
    public static final int FLAG_DISABLE_POST_SCROLL = 1;
    public static final int FLAG_DISABLE_SCROLL = 2;
    private Mode mAutoCompleteMode;
    private Drag mDragDirection;
    private float mDragScale;
    private float mDragThreshold;
    private String mLimitBoundsTo;
    private float mMaxAcceleration;
    private float mMaxVelocity;
    private TouchUp mOnTouchUp;
    private String mRotationCenterId;
    private Boundary mSpringBoundary;
    private float mSpringDamping;
    private float mSpringMass;
    private float mSpringStiffness;
    private float mSpringStopThreshold;
    private String mTouchAnchorId;
    private Side mTouchAnchorSide;

    public static final enum Boundary extends Enum<Boundary> {
        private static final /* synthetic */ Boundary[] $VALUES = null;
        public static final Boundary BOUNCE_BOTH = null;
        public static final Boundary BOUNCE_END = null;
        public static final Boundary BOUNCE_START = null;
        public static final Boundary OVERSHOOT = null;

        private static /* synthetic */ Boundary[] $values() {
            return new Boundary[]{OVERSHOOT, BOUNCE_START, BOUNCE_END, BOUNCE_BOTH};
        }

        static {
            OVERSHOOT = new Boundary("OVERSHOOT", 0);
            BOUNCE_START = new Boundary("BOUNCE_START", 1);
            BOUNCE_END = new Boundary("BOUNCE_END", 2);
            BOUNCE_BOTH = new Boundary("BOUNCE_BOTH", 3);
            $VALUES = $values();
        }

        private Boundary(String r3, int r4) {
            super(r3, r4);
        }

        public static Boundary valueOf(String r3) {
            return (Boundary) Enum.valueOf(Boundary.class, r3);
        }

        public static Boundary[] values() {
            return (Boundary[]) $VALUES.clone();
        }
    }

    public static final enum Drag extends Enum<Drag> {
        private static final /* synthetic */ Drag[] $VALUES = null;
        public static final Drag ANTICLOCKWISE = null;
        public static final Drag CLOCKWISE = null;
        public static final Drag DOWN = null;
        public static final Drag END = null;
        public static final Drag LEFT = null;
        public static final Drag RIGHT = null;
        public static final Drag START = null;
        public static final Drag UP = null;

        private static /* synthetic */ Drag[] $values() {
            return new Drag[]{UP, DOWN, LEFT, RIGHT, START, END, CLOCKWISE, ANTICLOCKWISE};
        }

        static {
            UP = new Drag("UP", 0);
            DOWN = new Drag("DOWN", 1);
            LEFT = new Drag("LEFT", 2);
            RIGHT = new Drag("RIGHT", 3);
            START = new Drag("START", 4);
            END = new Drag("END", 5);
            CLOCKWISE = new Drag("CLOCKWISE", 6);
            ANTICLOCKWISE = new Drag("ANTICLOCKWISE", 7);
            $VALUES = $values();
        }

        private Drag(String r3, int r4) {
            super(r3, r4);
        }

        public static Drag valueOf(String r3) {
            return (Drag) Enum.valueOf(Drag.class, r3);
        }

        public static Drag[] values() {
            return (Drag[]) $VALUES.clone();
        }
    }

    public static final enum Mode extends Enum<Mode> {
        private static final /* synthetic */ Mode[] $VALUES = null;
        public static final Mode SPRING = null;
        public static final Mode VELOCITY = null;

        private static /* synthetic */ Mode[] $values() {
            return new Mode[]{VELOCITY, SPRING};
        }

        static {
            VELOCITY = new Mode("VELOCITY", 0);
            SPRING = new Mode("SPRING", 1);
            $VALUES = $values();
        }

        private Mode(String r3, int r4) {
            super(r3, r4);
        }

        public static Mode valueOf(String r3) {
            return (Mode) Enum.valueOf(Mode.class, r3);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }
    }

    public static final enum Side extends Enum<Side> {
        private static final /* synthetic */ Side[] $VALUES = null;
        public static final Side BOTTOM = null;
        public static final Side END = null;
        public static final Side LEFT = null;
        public static final Side MIDDLE = null;
        public static final Side RIGHT = null;
        public static final Side START = null;
        public static final Side TOP = null;

        private static /* synthetic */ Side[] $values() {
            return new Side[]{TOP, LEFT, RIGHT, BOTTOM, MIDDLE, START, END};
        }

        static {
            TOP = new Side("TOP", 0);
            LEFT = new Side("LEFT", 1);
            RIGHT = new Side("RIGHT", 2);
            BOTTOM = new Side("BOTTOM", 3);
            MIDDLE = new Side("MIDDLE", 4);
            START = new Side("START", 5);
            END = new Side("END", 6);
            $VALUES = $values();
        }

        private Side(String r3, int r4) {
            super(r3, r4);
        }

        public static Side valueOf(String r3) {
            return (Side) Enum.valueOf(Side.class, r3);
        }

        public static Side[] values() {
            return (Side[]) $VALUES.clone();
        }
    }

    public static final enum TouchUp extends Enum<TouchUp> {
        private static final /* synthetic */ TouchUp[] $VALUES = null;
        public static final TouchUp AUTOCOMPLETE = null;
        public static final TouchUp DECELERATE = null;
        public static final TouchUp DECELERATE_COMPLETE = null;
        public static final TouchUp NEVER_COMPLETE_END = null;
        public static final TouchUp NEVER_COMPLETE_START = null;
        public static final TouchUp STOP = null;
        public static final TouchUp TO_END = null;
        public static final TouchUp TO_START = null;

        private static /* synthetic */ TouchUp[] $values() {
            return new TouchUp[]{AUTOCOMPLETE, TO_START, NEVER_COMPLETE_END, TO_END, STOP, DECELERATE, DECELERATE_COMPLETE, NEVER_COMPLETE_START};
        }

        static {
            AUTOCOMPLETE = new TouchUp("AUTOCOMPLETE", 0);
            TO_START = new TouchUp("TO_START", 1);
            NEVER_COMPLETE_END = new TouchUp("NEVER_COMPLETE_END", 2);
            TO_END = new TouchUp("TO_END", 3);
            STOP = new TouchUp("STOP", 4);
            DECELERATE = new TouchUp("DECELERATE", 5);
            DECELERATE_COMPLETE = new TouchUp("DECELERATE_COMPLETE", 6);
            NEVER_COMPLETE_START = new TouchUp("NEVER_COMPLETE_START", 7);
            $VALUES = $values();
        }

        private TouchUp(String r3, int r4) {
            super(r3, r4);
        }

        public static TouchUp valueOf(String r3) {
            return (TouchUp) Enum.valueOf(TouchUp.class, r3);
        }

        public static TouchUp[] values() {
            return (TouchUp[]) $VALUES.clone();
        }
    }

    public OnSwipe() {
        this.mDragDirection = null;
        this.mTouchAnchorSide = null;
        this.mTouchAnchorId = null;
        this.mLimitBoundsTo = null;
        this.mOnTouchUp = null;
        this.mRotationCenterId = null;
        this.mMaxVelocity = Float.NaN;
        this.mMaxAcceleration = Float.NaN;
        this.mDragScale = Float.NaN;
        this.mDragThreshold = Float.NaN;
        this.mSpringDamping = Float.NaN;
        this.mSpringMass = Float.NaN;
        this.mSpringStiffness = Float.NaN;
        this.mSpringStopThreshold = Float.NaN;
        this.mSpringBoundary = null;
        this.mAutoCompleteMode = null;
    }

    public Mode getAutoCompleteMode() {
        return this.mAutoCompleteMode;
    }

    public Drag getDragDirection() {
        return this.mDragDirection;
    }

    public float getDragScale() {
        return this.mDragScale;
    }

    public float getDragThreshold() {
        return this.mDragThreshold;
    }

    public String getLimitBoundsTo() {
        return this.mLimitBoundsTo;
    }

    public float getMaxAcceleration() {
        return this.mMaxAcceleration;
    }

    public float getMaxVelocity() {
        return this.mMaxVelocity;
    }

    public TouchUp getOnTouchUp() {
        return this.mOnTouchUp;
    }

    public String getRotationCenterId() {
        return this.mRotationCenterId;
    }

    public Boundary getSpringBoundary() {
        return this.mSpringBoundary;
    }

    public float getSpringDamping() {
        return this.mSpringDamping;
    }

    public float getSpringMass() {
        return this.mSpringMass;
    }

    public float getSpringStiffness() {
        return this.mSpringStiffness;
    }

    public float getSpringStopThreshold() {
        return this.mSpringStopThreshold;
    }

    public String getTouchAnchorId() {
        return this.mTouchAnchorId;
    }

    public Side getTouchAnchorSide() {
        return this.mTouchAnchorSide;
    }

    public void setAutoCompleteMode(Mode r3) {
        this.mAutoCompleteMode = r3;
    }

    public OnSwipe setDragDirection(Drag r3) {
        this.mDragDirection = r3;
        return this;
    }

    public OnSwipe setDragScale(int r3) {
        this.mDragScale = r3;
        return this;
    }

    public OnSwipe setDragThreshold(int r3) {
        this.mDragThreshold = r3;
        return this;
    }

    public OnSwipe setLimitBoundsTo(String r3) {
        this.mLimitBoundsTo = r3;
        return this;
    }

    public OnSwipe setMaxAcceleration(int r3) {
        this.mMaxAcceleration = r3;
        return this;
    }

    public OnSwipe setMaxVelocity(int r3) {
        this.mMaxVelocity = r3;
        return this;
    }

    public OnSwipe setOnTouchUp(TouchUp r3) {
        this.mOnTouchUp = r3;
        return this;
    }

    public OnSwipe setRotateCenter(String r3) {
        this.mRotationCenterId = r3;
        return this;
    }

    public OnSwipe setSpringBoundary(Boundary r3) {
        this.mSpringBoundary = r3;
        return this;
    }

    public OnSwipe setSpringDamping(float r3) {
        this.mSpringDamping = r3;
        return this;
    }

    public OnSwipe setSpringMass(float r3) {
        this.mSpringMass = r3;
        return this;
    }

    public OnSwipe setSpringStiffness(float r3) {
        this.mSpringStiffness = r3;
        return this;
    }

    public OnSwipe setSpringStopThreshold(float r3) {
        this.mSpringStopThreshold = r3;
        return this;
    }

    public OnSwipe setTouchAnchorId(String r3) {
        this.mTouchAnchorId = r3;
        return this;
    }

    public OnSwipe setTouchAnchorSide(Side r3) {
        this.mTouchAnchorSide = r3;
        return this;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("OnSwipe:{\n");
        if (this.mTouchAnchorId == null) goto L6;
        r3.append("anchor:'");
        r3.append(this.mTouchAnchorId);
        r3.append("',\n");
    L6:
        if (this.mDragDirection == null) goto L9;
        r3.append("direction:'");
        r3.append(this.mDragDirection.toString().toLowerCase());
        r3.append("',\n");
    L9:
        if (this.mTouchAnchorSide == null) goto L12;
        r3.append("side:'");
        r3.append(this.mTouchAnchorSide.toString().toLowerCase());
        r3.append("',\n");
    L12:
        if (Float.isNaN(this.mDragScale) == true) goto L15;
        r3.append("scale:'");
        r3.append(this.mDragScale);
        r3.append("',\n");
    L15:
        if (Float.isNaN(this.mDragThreshold) == true) goto L18;
        r3.append("threshold:'");
        r3.append(this.mDragThreshold);
        r3.append("',\n");
    L18:
        if (Float.isNaN(this.mMaxVelocity) == true) goto L21;
        r3.append("maxVelocity:'");
        r3.append(this.mMaxVelocity);
        r3.append("',\n");
    L21:
        if (Float.isNaN(this.mMaxAcceleration) == true) goto L24;
        r3.append("maxAccel:'");
        r3.append(this.mMaxAcceleration);
        r3.append("',\n");
    L24:
        if (this.mLimitBoundsTo == null) goto L27;
        r3.append("limitBounds:'");
        r3.append(this.mLimitBoundsTo);
        r3.append("',\n");
    L27:
        if (this.mAutoCompleteMode == null) goto L30;
        r3.append("mode:'");
        r3.append(this.mAutoCompleteMode.toString().toLowerCase());
        r3.append("',\n");
    L30:
        if (this.mOnTouchUp == null) goto L33;
        r3.append("touchUp:'");
        r3.append(this.mOnTouchUp.toString().toLowerCase());
        r3.append("',\n");
    L33:
        if (Float.isNaN(this.mSpringMass) == true) goto L36;
        r3.append("springMass:'");
        r3.append(this.mSpringMass);
        r3.append("',\n");
    L36:
        if (Float.isNaN(this.mSpringStiffness) == true) goto L39;
        r3.append("springStiffness:'");
        r3.append(this.mSpringStiffness);
        r3.append("',\n");
    L39:
        if (Float.isNaN(this.mSpringDamping) == true) goto L42;
        r3.append("springDamping:'");
        r3.append(this.mSpringDamping);
        r3.append("',\n");
    L42:
        if (Float.isNaN(this.mSpringStopThreshold) == true) goto L45;
        r3.append("stopThreshold:'");
        r3.append(this.mSpringStopThreshold);
        r3.append("',\n");
    L45:
        if (this.mSpringBoundary == null) goto L48;
        r3.append("springBoundary:'");
        r3.append(this.mSpringBoundary);
        r3.append("',\n");
    L48:
        if (this.mRotationCenterId == null) goto L50;
        r3.append("around:'");
        r3.append(this.mRotationCenterId);
        r3.append("',\n");
    L50:
        r3.append("},\n");
        return r3.toString();
    }

    public OnSwipe(String r3, Side r4, Drag r5) {
        this.mLimitBoundsTo = null;
        this.mOnTouchUp = null;
        this.mRotationCenterId = null;
        this.mMaxVelocity = Float.NaN;
        this.mMaxAcceleration = Float.NaN;
        this.mDragScale = Float.NaN;
        this.mDragThreshold = Float.NaN;
        this.mSpringDamping = Float.NaN;
        this.mSpringMass = Float.NaN;
        this.mSpringStiffness = Float.NaN;
        this.mSpringStopThreshold = Float.NaN;
        this.mSpringBoundary = null;
        this.mAutoCompleteMode = null;
        this.mTouchAnchorId = r3;
        this.mTouchAnchorSide = r4;
        this.mDragDirection = r5;
    }
}
