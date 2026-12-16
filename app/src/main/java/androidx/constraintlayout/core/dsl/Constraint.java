package androidx.constraintlayout.core.dsl;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Constraint {
    public static final Constraint PARENT = null;
    static int UNSET;
    static Map<ChainMode, String> chainModeMap;
    String helperJason;
    String helperType;
    private VAnchor mBaseline;
    private VAnchor mBottom;
    private float mCircleAngle;
    private String mCircleConstraint;
    private int mCircleRadius;
    private boolean mConstrainedHeight;
    private boolean mConstrainedWidth;
    private String mDimensionRatio;
    private int mEditorAbsoluteX;
    private int mEditorAbsoluteY;
    private HAnchor mEnd;
    private int mHeight;
    private Behaviour mHeightDefault;
    private int mHeightMax;
    private int mHeightMin;
    private float mHeightPercent;
    private float mHorizontalBias;
    private ChainMode mHorizontalChainStyle;
    private float mHorizontalWeight;
    private final String mId;
    private HAnchor mLeft;
    private String[] mReferenceIds;
    private HAnchor mRight;
    private HAnchor mStart;
    private VAnchor mTop;
    private float mVerticalBias;
    private ChainMode mVerticalChainStyle;
    private float mVerticalWeight;
    private int mWidth;
    private Behaviour mWidthDefault;
    private int mWidthMax;
    private int mWidthMin;
    private float mWidthPercent;

    public class Anchor {
        Anchor mConnection;
        int mGoneMargin;
        int mMargin;
        final Side mSide;
        final /* synthetic */ Constraint this$0;

        Anchor(Constraint r3, Side r4) {
            this.this$0 = r3;
            this.mConnection = null;
            this.mGoneMargin = Integer.MIN_VALUE;
            this.mSide = r4;
        }

        public void build(StringBuilder r3) {
            if (this.mConnection == null) goto L6;
            r3.append(this.mSide.toString().toLowerCase());
            r3.append(":");
            r3.append(this);
            r3.append(",\n");
            return;
        }

        public String getId() {
            return Constraint.access$000(this.this$0);
        }

        Constraint getParent() {
            return this.this$0;
        }

        public String toString() {
            StringBuilder r3 = new StringBuilder("[");
            if (this.mConnection == null) goto L6;
            r3.append("'");
            r3.append(this.mConnection.getId());
            r3.append("',");
            r3.append("'");
            r3.append(this.mConnection.mSide.toString().toLowerCase());
            r3.append("'");
        L6:
            if (this.mMargin == 0) goto L9;
            r3.append(",");
            r3.append(this.mMargin);
        L9:
            if (this.mGoneMargin != Integer.MIN_VALUE) goto L11;
        L14:
            r3.append("]");
            return r3.toString();
        L11:
            if (this.mMargin != 0) goto L13;
            r3.append(",0,");
            r3.append(this.mGoneMargin);
            goto L14
        L13:
            r3.append(",");
            r3.append(this.mGoneMargin);
            goto L14
        }
    }

    public static final enum Behaviour extends Enum<Behaviour> {
        private static final /* synthetic */ Behaviour[] $VALUES = null;
        public static final Behaviour PERCENT = null;
        public static final Behaviour RATIO = null;
        public static final Behaviour RESOLVED = null;
        public static final Behaviour SPREAD = null;
        public static final Behaviour WRAP = null;

        private static /* synthetic */ Behaviour[] $values() {
            return new Behaviour[]{SPREAD, WRAP, PERCENT, RATIO, RESOLVED};
        }

        static {
            SPREAD = new Behaviour("SPREAD", 0);
            WRAP = new Behaviour("WRAP", 1);
            PERCENT = new Behaviour("PERCENT", 2);
            RATIO = new Behaviour("RATIO", 3);
            RESOLVED = new Behaviour("RESOLVED", 4);
            $VALUES = $values();
        }

        private Behaviour(String r3, int r4) {
            super(r3, r4);
        }

        public static Behaviour valueOf(String r3) {
            return (Behaviour) Enum.valueOf(Behaviour.class, r3);
        }

        public static Behaviour[] values() {
            return (Behaviour[]) $VALUES.clone();
        }
    }

    public static final enum ChainMode extends Enum<ChainMode> {
        private static final /* synthetic */ ChainMode[] $VALUES = null;
        public static final ChainMode PACKED = null;
        public static final ChainMode SPREAD = null;
        public static final ChainMode SPREAD_INSIDE = null;

        private static /* synthetic */ ChainMode[] $values() {
            return new ChainMode[]{SPREAD, SPREAD_INSIDE, PACKED};
        }

        static {
            SPREAD = new ChainMode("SPREAD", 0);
            SPREAD_INSIDE = new ChainMode("SPREAD_INSIDE", 1);
            PACKED = new ChainMode("PACKED", 2);
            $VALUES = $values();
        }

        private ChainMode(String r3, int r4) {
            super(r3, r4);
        }

        public static ChainMode valueOf(String r3) {
            return (ChainMode) Enum.valueOf(ChainMode.class, r3);
        }

        public static ChainMode[] values() {
            return (ChainMode[]) $VALUES.clone();
        }
    }

    public class HAnchor extends Anchor {
        final /* synthetic */ Constraint this$0;

        HAnchor(Constraint r3, HSide r4) {
            this.this$0 = r3;
            super(r3, Side.valueOf(r4.name()));
        }
    }

    public static final enum HSide extends Enum<HSide> {
        private static final /* synthetic */ HSide[] $VALUES = null;
        public static final HSide END = null;
        public static final HSide LEFT = null;
        public static final HSide RIGHT = null;
        public static final HSide START = null;

        private static /* synthetic */ HSide[] $values() {
            return new HSide[]{LEFT, RIGHT, START, END};
        }

        static {
            LEFT = new HSide("LEFT", 0);
            RIGHT = new HSide("RIGHT", 1);
            START = new HSide("START", 2);
            END = new HSide("END", 3);
            $VALUES = $values();
        }

        private HSide(String r3, int r4) {
            super(r3, r4);
        }

        public static HSide valueOf(String r3) {
            return (HSide) Enum.valueOf(HSide.class, r3);
        }

        public static HSide[] values() {
            return (HSide[]) $VALUES.clone();
        }
    }

    public static final enum Side extends Enum<Side> {
        private static final /* synthetic */ Side[] $VALUES = null;
        public static final Side BASELINE = null;
        public static final Side BOTTOM = null;
        public static final Side END = null;
        public static final Side LEFT = null;
        public static final Side RIGHT = null;
        public static final Side START = null;
        public static final Side TOP = null;

        private static /* synthetic */ Side[] $values() {
            return new Side[]{LEFT, RIGHT, TOP, BOTTOM, START, END, BASELINE};
        }

        static {
            LEFT = new Side("LEFT", 0);
            RIGHT = new Side("RIGHT", 1);
            TOP = new Side("TOP", 2);
            BOTTOM = new Side("BOTTOM", 3);
            START = new Side("START", 4);
            END = new Side("END", 5);
            BASELINE = new Side("BASELINE", 6);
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

    public class VAnchor extends Anchor {
        final /* synthetic */ Constraint this$0;

        VAnchor(Constraint r3, VSide r4) {
            this.this$0 = r3;
            super(r3, Side.valueOf(r4.name()));
        }
    }

    public static final enum VSide extends Enum<VSide> {
        private static final /* synthetic */ VSide[] $VALUES = null;
        public static final VSide BASELINE = null;
        public static final VSide BOTTOM = null;
        public static final VSide TOP = null;

        private static /* synthetic */ VSide[] $values() {
            return new VSide[]{TOP, BOTTOM, BASELINE};
        }

        static {
            TOP = new VSide("TOP", 0);
            BOTTOM = new VSide("BOTTOM", 1);
            BASELINE = new VSide("BASELINE", 2);
            $VALUES = $values();
        }

        private VSide(String r3, int r4) {
            super(r3, r4);
        }

        public static VSide valueOf(String r3) {
            return (VSide) Enum.valueOf(VSide.class, r3);
        }

        public static VSide[] values() {
            return (VSide[]) $VALUES.clone();
        }
    }

    static {
        PARENT = new Constraint("parent");
        UNSET = Integer.MIN_VALUE;
        HashMap r3 = new HashMap();
        chainModeMap = r3;
        r3.put(ChainMode.SPREAD, "spread");
        chainModeMap.put(ChainMode.SPREAD_INSIDE, "spread_inside");
        chainModeMap.put(ChainMode.PACKED, "packed");
    }

    public Constraint(String r5) {
        this.helperType = null;
        this.helperJason = null;
        this.mLeft = new HAnchor(this, HSide.LEFT);
        this.mRight = new HAnchor(this, HSide.RIGHT);
        this.mTop = new VAnchor(this, VSide.TOP);
        this.mBottom = new VAnchor(this, VSide.BOTTOM);
        this.mStart = new HAnchor(this, HSide.START);
        this.mEnd = new HAnchor(this, HSide.END);
        this.mBaseline = new VAnchor(this, VSide.BASELINE);
        int r3 = UNSET;
        this.mWidth = r3;
        this.mHeight = r3;
        this.mHorizontalBias = Float.NaN;
        this.mVerticalBias = Float.NaN;
        this.mDimensionRatio = null;
        this.mCircleConstraint = null;
        this.mCircleRadius = Integer.MIN_VALUE;
        this.mCircleAngle = Float.NaN;
        this.mEditorAbsoluteX = Integer.MIN_VALUE;
        this.mEditorAbsoluteY = Integer.MIN_VALUE;
        this.mVerticalWeight = Float.NaN;
        this.mHorizontalWeight = Float.NaN;
        this.mHorizontalChainStyle = null;
        this.mVerticalChainStyle = null;
        this.mWidthDefault = null;
        this.mHeightDefault = null;
        this.mWidthMax = r3;
        this.mHeightMax = r3;
        this.mWidthMin = r3;
        this.mHeightMin = r3;
        this.mWidthPercent = Float.NaN;
        this.mHeightPercent = Float.NaN;
        this.mReferenceIds = null;
        this.mConstrainedWidth = false;
        this.mConstrainedHeight = false;
        this.mId = r5;
    }

    static /* synthetic */ String access$000(Constraint r3) {
        return r3.mId;
    }

    protected void append(StringBuilder r3, String r4, float r5) {
        if (Float.isNaN(r5) == false) goto L5;
        return;
    L5:
        r3.append(r4);
        r3.append(":");
        r3.append(r5);
        r3.append(",\n");
    }

    public String convertStringArrayToString(String[] r5) {
        StringBuilder r3 = new StringBuilder("[");
        int r4 = 0;
    L4:
        if (r4 >= r5.length) goto L10;
        if (r4 != 0) goto L8;
        String r6 = "'";
    L9:
        r3.append(r6);
        r3.append(r5[r4]);
        r3.append("'");
        r4 = r4 + 1;
        goto L4
    L8:
        r6 = ",'";
        goto L9
    L10:
        r3.append("]");
        return r3.toString();
    }

    public VAnchor getBaseline() {
        return this.mBaseline;
    }

    public VAnchor getBottom() {
        return this.mBottom;
    }

    public float getCircleAngle() {
        return this.mCircleAngle;
    }

    public String getCircleConstraint() {
        return this.mCircleConstraint;
    }

    public int getCircleRadius() {
        return this.mCircleRadius;
    }

    public String getDimensionRatio() {
        return this.mDimensionRatio;
    }

    public int getEditorAbsoluteX() {
        return this.mEditorAbsoluteX;
    }

    public int getEditorAbsoluteY() {
        return this.mEditorAbsoluteY;
    }

    public HAnchor getEnd() {
        return this.mEnd;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public Behaviour getHeightDefault() {
        return this.mHeightDefault;
    }

    public int getHeightMax() {
        return this.mHeightMax;
    }

    public int getHeightMin() {
        return this.mHeightMin;
    }

    public float getHeightPercent() {
        return this.mHeightPercent;
    }

    public float getHorizontalBias() {
        return this.mHorizontalBias;
    }

    public ChainMode getHorizontalChainStyle() {
        return this.mHorizontalChainStyle;
    }

    public float getHorizontalWeight() {
        return this.mHorizontalWeight;
    }

    public HAnchor getLeft() {
        return this.mLeft;
    }

    public String[] getReferenceIds() {
        return this.mReferenceIds;
    }

    public HAnchor getRight() {
        return this.mRight;
    }

    public HAnchor getStart() {
        return this.mStart;
    }

    public VAnchor getTop() {
        return this.mTop;
    }

    public float getVerticalBias() {
        return this.mVerticalBias;
    }

    public ChainMode getVerticalChainStyle() {
        return this.mVerticalChainStyle;
    }

    public float getVerticalWeight() {
        return this.mVerticalWeight;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public Behaviour getWidthDefault() {
        return this.mWidthDefault;
    }

    public int getWidthMax() {
        return this.mWidthMax;
    }

    public int getWidthMin() {
        return this.mWidthMin;
    }

    public float getWidthPercent() {
        return this.mWidthPercent;
    }

    public boolean isConstrainedHeight() {
        return this.mConstrainedHeight;
    }

    public boolean isConstrainedWidth() {
        return this.mConstrainedWidth;
    }

    public void linkToBaseline(VAnchor r3) {
        linkToBaseline(r3, 0);
    }

    public void linkToBottom(VAnchor r3) {
        linkToBottom(r3, 0);
    }

    public void linkToEnd(HAnchor r3) {
        linkToEnd(r3, 0);
    }

    public void linkToLeft(HAnchor r3) {
        linkToLeft(r3, 0);
    }

    public void linkToRight(HAnchor r3) {
        linkToRight(r3, 0);
    }

    public void linkToStart(HAnchor r3) {
        linkToStart(r3, 0);
    }

    public void linkToTop(VAnchor r3) {
        linkToTop(r3, 0);
    }

    public void setCircleAngle(float r3) {
        this.mCircleAngle = r3;
    }

    public void setCircleConstraint(String r3) {
        this.mCircleConstraint = r3;
    }

    public void setCircleRadius(int r3) {
        this.mCircleRadius = r3;
    }

    public void setConstrainedHeight(boolean r3) {
        this.mConstrainedHeight = r3;
    }

    public void setConstrainedWidth(boolean r3) {
        this.mConstrainedWidth = r3;
    }

    public void setDimensionRatio(String r3) {
        this.mDimensionRatio = r3;
    }

    public void setEditorAbsoluteX(int r3) {
        this.mEditorAbsoluteX = r3;
    }

    public void setEditorAbsoluteY(int r3) {
        this.mEditorAbsoluteY = r3;
    }

    public void setHeight(int r3) {
        this.mHeight = r3;
    }

    public void setHeightDefault(Behaviour r3) {
        this.mHeightDefault = r3;
    }

    public void setHeightMax(int r3) {
        this.mHeightMax = r3;
    }

    public void setHeightMin(int r3) {
        this.mHeightMin = r3;
    }

    public void setHeightPercent(float r3) {
        this.mHeightPercent = r3;
    }

    public void setHorizontalBias(float r3) {
        this.mHorizontalBias = r3;
    }

    public void setHorizontalChainStyle(ChainMode r3) {
        this.mHorizontalChainStyle = r3;
    }

    public void setHorizontalWeight(float r3) {
        this.mHorizontalWeight = r3;
    }

    public void setReferenceIds(String[] r3) {
        this.mReferenceIds = r3;
    }

    public void setVerticalBias(float r3) {
        this.mVerticalBias = r3;
    }

    public void setVerticalChainStyle(ChainMode r3) {
        this.mVerticalChainStyle = r3;
    }

    public void setVerticalWeight(float r3) {
        this.mVerticalWeight = r3;
    }

    public void setWidth(int r3) {
        this.mWidth = r3;
    }

    public void setWidthDefault(Behaviour r3) {
        this.mWidthDefault = r3;
    }

    public void setWidthMax(int r3) {
        this.mWidthMax = r3;
    }

    public void setWidthMin(int r3) {
        this.mWidthMin = r3;
    }

    public void setWidthPercent(float r3) {
        this.mWidthPercent = r3;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder(this.mId + ":{\n");
        this.mLeft.build(r3);
        this.mRight.build(r3);
        this.mTop.build(r3);
        this.mBottom.build(r3);
        this.mStart.build(r3);
        this.mEnd.build(r3);
        this.mBaseline.build(r3);
        if (this.mWidth == UNSET) goto L6;
        r3.append("width:");
        r3.append(this.mWidth);
        r3.append(",\n");
    L6:
        if (this.mHeight == UNSET) goto L8;
        r3.append("height:");
        r3.append(this.mHeight);
        r3.append(",\n");
    L8:
        append(r3, "horizontalBias", this.mHorizontalBias);
        append(r3, "verticalBias", this.mVerticalBias);
        if (this.mDimensionRatio == null) goto L12;
        r3.append("dimensionRatio:'");
        r3.append(this.mDimensionRatio);
        r3.append("',\n");
    L12:
        if (this.mCircleConstraint != null) goto L14;
    L27:
        append(r3, "verticalWeight", this.mVerticalWeight);
        append(r3, "horizontalWeight", this.mHorizontalWeight);
        if (this.mHorizontalChainStyle == null) goto L31;
        r3.append("horizontalChainStyle:'");
        r3.append(chainModeMap.get(this.mHorizontalChainStyle));
        r3.append("',\n");
    L31:
        if (this.mVerticalChainStyle == null) goto L34;
        r3.append("verticalChainStyle:'");
        r3.append(chainModeMap.get(this.mVerticalChainStyle));
        r3.append("',\n");
    L34:
        if (this.mWidthDefault == null) goto L48;
        int r4 = this.mWidthMax;
        int r9 = UNSET;
        if (r4 == r9) goto L38;
    L40:
        r3.append("width:{value:'");
        r3.append(this.mWidthDefault.toString().toLowerCase());
        r3.append("'");
        if (this.mWidthMax == UNSET) goto L44;
        r3.append(",max:");
        r3.append(this.mWidthMax);
    L44:
        if (this.mWidthMin == UNSET) goto L46;
        r3.append(",min:");
        r3.append(this.mWidthMin);
    L46:
        r3.append("},\n");
        goto L48
    L38:
        if (this.mWidthMin != r9) goto L40;
        r3.append("width:'");
        r3.append(this.mWidthDefault.toString().toLowerCase());
        r3.append("',\n");
    L48:
        if (this.mHeightDefault == null) goto L62;
        int r5 = this.mHeightMax;
        int r10 = UNSET;
        if (r5 == r10) goto L52;
    L54:
        r3.append("height:{value:'");
        r3.append(this.mHeightDefault.toString().toLowerCase());
        r3.append("'");
        if (this.mHeightMax == UNSET) goto L58;
        r3.append(",max:");
        r3.append(this.mHeightMax);
    L58:
        if (this.mHeightMin == UNSET) goto L60;
        r3.append(",min:");
        r3.append(this.mHeightMin);
    L60:
        r3.append("},\n");
        goto L62
    L52:
        if (this.mHeightMin != r10) goto L54;
        r3.append("height:'");
        r3.append(this.mHeightDefault.toString().toLowerCase());
        r3.append("',\n");
    L62:
        if (Double.isNaN(this.mWidthPercent) == true) goto L65;
        r3.append("width:'");
        r3.append((int) this.mWidthPercent);
        r3.append("%',\n");
    L65:
        if (Double.isNaN(this.mHeightPercent) == true) goto L68;
        r3.append("height:'");
        r3.append((int) this.mHeightPercent);
        r3.append("%',\n");
    L68:
        if (this.mReferenceIds == null) goto L71;
        r3.append("referenceIds:");
        r3.append(convertStringArrayToString(this.mReferenceIds));
        r3.append(",\n");
    L71:
        if (this.mConstrainedWidth == false) goto L74;
        r3.append("constrainedWidth:");
        r3.append(this.mConstrainedWidth);
        r3.append(",\n");
    L74:
        if (this.mConstrainedHeight == false) goto L76;
        r3.append("constrainedHeight:");
        r3.append(this.mConstrainedHeight);
        r3.append(",\n");
    L76:
        r3.append("},\n");
        return r3.toString();
    L14:
        if (Float.isNaN(this.mCircleAngle) == true) goto L16;
    L17:
        r3.append("circular:['");
        r3.append(this.mCircleConstraint);
        r3.append("'");
        if (Float.isNaN(this.mCircleAngle) == true) goto L21;
        r3.append(",");
        r3.append(this.mCircleAngle);
    L21:
        if (this.mCircleRadius != Integer.MIN_VALUE) goto L23;
    L26:
        r3.append("],\n");
        goto L27
    L23:
        if (Float.isNaN(this.mCircleAngle) == false) goto L25;
        r3.append(",0,");
        r3.append(this.mCircleRadius);
        goto L26
    L25:
        r3.append(",");
        r3.append(this.mCircleRadius);
        goto L26
    L16:
        if (this.mCircleRadius == Integer.MIN_VALUE) goto L27;
        goto L17
    }

    public void linkToBaseline(VAnchor r3, int r4) {
        linkToBaseline(r3, r4, Integer.MIN_VALUE);
    }

    public void linkToBottom(VAnchor r3, int r4) {
        linkToBottom(r3, r4, Integer.MIN_VALUE);
    }

    public void linkToEnd(HAnchor r3, int r4) {
        linkToEnd(r3, r4, Integer.MIN_VALUE);
    }

    public void linkToLeft(HAnchor r3, int r4) {
        linkToLeft(r3, r4, Integer.MIN_VALUE);
    }

    public void linkToRight(HAnchor r3, int r4) {
        linkToRight(r3, r4, Integer.MIN_VALUE);
    }

    public void linkToStart(HAnchor r3, int r4) {
        linkToStart(r3, r4, Integer.MIN_VALUE);
    }

    public void linkToTop(VAnchor r3, int r4) {
        linkToTop(r3, r4, Integer.MIN_VALUE);
    }

    public void linkToBaseline(VAnchor r3, int r4, int r5) {
        VAnchor r6 = this.mBaseline;
        r6.mConnection = r3;
        r6.mMargin = r4;
        r6.mGoneMargin = r5;
    }

    public void linkToBottom(VAnchor r3, int r4, int r5) {
        VAnchor r6 = this.mBottom;
        r6.mConnection = r3;
        r6.mMargin = r4;
        r6.mGoneMargin = r5;
    }

    public void linkToEnd(HAnchor r3, int r4, int r5) {
        HAnchor r6 = this.mEnd;
        r6.mConnection = r3;
        r6.mMargin = r4;
        r6.mGoneMargin = r5;
    }

    public void linkToLeft(HAnchor r3, int r4, int r5) {
        HAnchor r6 = this.mLeft;
        r6.mConnection = r3;
        r6.mMargin = r4;
        r6.mGoneMargin = r5;
    }

    public void linkToRight(HAnchor r3, int r4, int r5) {
        HAnchor r6 = this.mRight;
        r6.mConnection = r3;
        r6.mMargin = r4;
        r6.mGoneMargin = r5;
    }

    public void linkToStart(HAnchor r3, int r4, int r5) {
        HAnchor r6 = this.mStart;
        r6.mConnection = r3;
        r6.mMargin = r4;
        r6.mGoneMargin = r5;
    }

    public void linkToTop(VAnchor r3, int r4, int r5) {
        VAnchor r6 = this.mTop;
        r6.mConnection = r3;
        r6.mMargin = r4;
        r6.mGoneMargin = r5;
    }
}
