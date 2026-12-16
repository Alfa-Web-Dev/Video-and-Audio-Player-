package androidx.constraintlayout.core.state;

import androidx.annotation.NonNull;
import androidx.constraintlayout.core.state.helpers.AlignHorizontallyReference;
import androidx.constraintlayout.core.state.helpers.AlignVerticallyReference;
import androidx.constraintlayout.core.state.helpers.BarrierReference;
import androidx.constraintlayout.core.state.helpers.FlowReference;
import androidx.constraintlayout.core.state.helpers.GridReference;
import androidx.constraintlayout.core.state.helpers.GuidelineReference;
import androidx.constraintlayout.core.state.helpers.HorizontalChainReference;
import androidx.constraintlayout.core.state.helpers.VerticalChainReference;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.HelperWidget;
import com.rareprob.adsengine.ListAdTypeShortCode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class State {
    static final int CONSTRAINT_RATIO = 2;
    static final int CONSTRAINT_SPREAD = 0;
    static final int CONSTRAINT_WRAP = 1;
    public static final Integer PARENT = null;
    static final int UNKNOWN = -1;
    ArrayList<Object> mBaselineNeeded;
    ArrayList<ConstraintWidget> mBaselineNeededWidgets;
    boolean mDirtyBaselineNeededWidgets;
    private CorePixelDp mDpToPixel;
    protected HashMap<Object, HelperReference> mHelperReferences;
    private boolean mIsLtr;
    private int mNumHelpers;
    public final ConstraintReference mParent;
    protected HashMap<Object, Reference> mReferences;
    HashMap<String, ArrayList<String>> mTags;

    public static final enum Chain extends Enum<Chain> {
        private static final /* synthetic */ Chain[] $VALUES = null;
        public static final Chain PACKED = null;
        public static final Chain SPREAD = null;
        public static final Chain SPREAD_INSIDE = null;
        public static Map<String, Chain> chainMap;
        public static Map<String, Integer> valueMap;

        private static /* synthetic */ Chain[] $values() {
            return new Chain[]{SPREAD, SPREAD_INSIDE, PACKED};
        }

        static {
            Chain r3 = new Chain("SPREAD", 0);
            SPREAD = r3;
            Chain r4 = new Chain("SPREAD_INSIDE", 1);
            SPREAD_INSIDE = r4;
            Chain r5 = new Chain("PACKED", 2);
            PACKED = r5;
            $VALUES = $values();
            chainMap = new HashMap();
            valueMap = new HashMap();
            chainMap.put("packed", r5);
            chainMap.put("spread_inside", r4);
            chainMap.put("spread", r3);
            valueMap.put("packed", 2);
            valueMap.put("spread_inside", 1);
            valueMap.put("spread", 0);
        }

        private Chain(String r3, int r4) {
            super(r3, r4);
        }

        public static Chain getChainByString(String r3) {
            if (chainMap.containsKey(r3) == true) goto L5;
            return null;
        L5:
            return chainMap.get(r3);
        }

        public static int getValueByString(String r3) {
            if (valueMap.containsKey(r3) == true) goto L5;
            return -1;
        L5:
            return valueMap.get(r3).intValue();
        }

        public static Chain valueOf(String r3) {
            return (Chain) Enum.valueOf(Chain.class, r3);
        }

        public static Chain[] values() {
            return (Chain[]) $VALUES.clone();
        }
    }

    public static final enum Constraint extends Enum<Constraint> {
        private static final /* synthetic */ Constraint[] $VALUES = null;
        public static final Constraint BASELINE_TO_BASELINE = null;
        public static final Constraint BASELINE_TO_BOTTOM = null;
        public static final Constraint BASELINE_TO_TOP = null;
        public static final Constraint BOTTOM_TO_BASELINE = null;
        public static final Constraint BOTTOM_TO_BOTTOM = null;
        public static final Constraint BOTTOM_TO_TOP = null;
        public static final Constraint CENTER_HORIZONTALLY = null;
        public static final Constraint CENTER_VERTICALLY = null;
        public static final Constraint CIRCULAR_CONSTRAINT = null;
        public static final Constraint END_TO_END = null;
        public static final Constraint END_TO_START = null;
        public static final Constraint LEFT_TO_LEFT = null;
        public static final Constraint LEFT_TO_RIGHT = null;
        public static final Constraint RIGHT_TO_LEFT = null;
        public static final Constraint RIGHT_TO_RIGHT = null;
        public static final Constraint START_TO_END = null;
        public static final Constraint START_TO_START = null;
        public static final Constraint TOP_TO_BASELINE = null;
        public static final Constraint TOP_TO_BOTTOM = null;
        public static final Constraint TOP_TO_TOP = null;

        private static /* synthetic */ Constraint[] $values() {
            return new Constraint[]{LEFT_TO_LEFT, LEFT_TO_RIGHT, RIGHT_TO_LEFT, RIGHT_TO_RIGHT, START_TO_START, START_TO_END, END_TO_START, END_TO_END, TOP_TO_TOP, TOP_TO_BOTTOM, TOP_TO_BASELINE, BOTTOM_TO_TOP, BOTTOM_TO_BOTTOM, BOTTOM_TO_BASELINE, BASELINE_TO_BASELINE, BASELINE_TO_TOP, BASELINE_TO_BOTTOM, CENTER_HORIZONTALLY, CENTER_VERTICALLY, CIRCULAR_CONSTRAINT};
        }

        static {
            LEFT_TO_LEFT = new Constraint("LEFT_TO_LEFT", 0);
            LEFT_TO_RIGHT = new Constraint("LEFT_TO_RIGHT", 1);
            RIGHT_TO_LEFT = new Constraint("RIGHT_TO_LEFT", 2);
            RIGHT_TO_RIGHT = new Constraint("RIGHT_TO_RIGHT", 3);
            START_TO_START = new Constraint("START_TO_START", 4);
            START_TO_END = new Constraint("START_TO_END", 5);
            END_TO_START = new Constraint("END_TO_START", 6);
            END_TO_END = new Constraint("END_TO_END", 7);
            TOP_TO_TOP = new Constraint("TOP_TO_TOP", 8);
            TOP_TO_BOTTOM = new Constraint("TOP_TO_BOTTOM", 9);
            TOP_TO_BASELINE = new Constraint("TOP_TO_BASELINE", 10);
            BOTTOM_TO_TOP = new Constraint("BOTTOM_TO_TOP", 11);
            BOTTOM_TO_BOTTOM = new Constraint("BOTTOM_TO_BOTTOM", 12);
            BOTTOM_TO_BASELINE = new Constraint("BOTTOM_TO_BASELINE", 13);
            BASELINE_TO_BASELINE = new Constraint("BASELINE_TO_BASELINE", 14);
            BASELINE_TO_TOP = new Constraint("BASELINE_TO_TOP", 15);
            BASELINE_TO_BOTTOM = new Constraint("BASELINE_TO_BOTTOM", 16);
            CENTER_HORIZONTALLY = new Constraint("CENTER_HORIZONTALLY", 17);
            CENTER_VERTICALLY = new Constraint("CENTER_VERTICALLY", 18);
            CIRCULAR_CONSTRAINT = new Constraint("CIRCULAR_CONSTRAINT", 19);
            $VALUES = $values();
        }

        private Constraint(String r3, int r4) {
            super(r3, r4);
        }

        public static Constraint valueOf(String r3) {
            return (Constraint) Enum.valueOf(Constraint.class, r3);
        }

        public static Constraint[] values() {
            return (Constraint[]) $VALUES.clone();
        }
    }

    public static final enum Direction extends Enum<Direction> {
        private static final /* synthetic */ Direction[] $VALUES = null;
        public static final Direction BOTTOM = null;
        public static final Direction END = null;
        public static final Direction LEFT = null;
        public static final Direction RIGHT = null;
        public static final Direction START = null;
        public static final Direction TOP = null;

        private static /* synthetic */ Direction[] $values() {
            return new Direction[]{LEFT, RIGHT, START, END, TOP, BOTTOM};
        }

        static {
            LEFT = new Direction("LEFT", 0);
            RIGHT = new Direction("RIGHT", 1);
            START = new Direction("START", 2);
            END = new Direction("END", 3);
            TOP = new Direction("TOP", 4);
            BOTTOM = new Direction("BOTTOM", 5);
            $VALUES = $values();
        }

        private Direction(String r3, int r4) {
            super(r3, r4);
        }

        public static Direction valueOf(String r3) {
            return (Direction) Enum.valueOf(Direction.class, r3);
        }

        public static Direction[] values() {
            return (Direction[]) $VALUES.clone();
        }
    }

    public static final enum Helper extends Enum<Helper> {
        private static final /* synthetic */ Helper[] $VALUES = null;
        public static final Helper ALIGN_HORIZONTALLY = null;
        public static final Helper ALIGN_VERTICALLY = null;
        public static final Helper BARRIER = null;
        public static final Helper COLUMN = null;
        public static final Helper FLOW = null;
        public static final Helper GRID = null;
        public static final Helper HORIZONTAL_CHAIN = null;
        public static final Helper HORIZONTAL_FLOW = null;
        public static final Helper LAYER = null;
        public static final Helper ROW = null;
        public static final Helper VERTICAL_CHAIN = null;
        public static final Helper VERTICAL_FLOW = null;

        private static /* synthetic */ Helper[] $values() {
            return new Helper[]{HORIZONTAL_CHAIN, VERTICAL_CHAIN, ALIGN_HORIZONTALLY, ALIGN_VERTICALLY, BARRIER, LAYER, HORIZONTAL_FLOW, VERTICAL_FLOW, GRID, ROW, COLUMN, FLOW};
        }

        static {
            HORIZONTAL_CHAIN = new Helper("HORIZONTAL_CHAIN", 0);
            VERTICAL_CHAIN = new Helper("VERTICAL_CHAIN", 1);
            ALIGN_HORIZONTALLY = new Helper("ALIGN_HORIZONTALLY", 2);
            ALIGN_VERTICALLY = new Helper("ALIGN_VERTICALLY", 3);
            BARRIER = new Helper("BARRIER", 4);
            LAYER = new Helper("LAYER", 5);
            HORIZONTAL_FLOW = new Helper("HORIZONTAL_FLOW", 6);
            VERTICAL_FLOW = new Helper("VERTICAL_FLOW", 7);
            GRID = new Helper("GRID", 8);
            ROW = new Helper("ROW", 9);
            COLUMN = new Helper("COLUMN", 10);
            FLOW = new Helper("FLOW", 11);
            $VALUES = $values();
        }

        private Helper(String r3, int r4) {
            super(r3, r4);
        }

        public static Helper valueOf(String r3) {
            return (Helper) Enum.valueOf(Helper.class, r3);
        }

        public static Helper[] values() {
            return (Helper[]) $VALUES.clone();
        }
    }

    public static final enum Wrap extends Enum<Wrap> {
        private static final /* synthetic */ Wrap[] $VALUES = null;
        public static final Wrap ALIGNED = null;
        public static final Wrap CHAIN = null;
        public static final Wrap NONE = null;
        public static Map<String, Integer> valueMap;
        public static Map<String, Wrap> wrapMap;

        private static /* synthetic */ Wrap[] $values() {
            return new Wrap[]{NONE, CHAIN, ALIGNED};
        }

        static {
            Wrap r3 = new Wrap(ListAdTypeShortCode.NONE, 0);
            NONE = r3;
            Wrap r4 = new Wrap("CHAIN", 1);
            CHAIN = r4;
            Wrap r5 = new Wrap("ALIGNED", 2);
            ALIGNED = r5;
            $VALUES = $values();
            wrapMap = new HashMap();
            valueMap = new HashMap();
            wrapMap.put("none", r3);
            wrapMap.put("chain", r4);
            wrapMap.put("aligned", r5);
            valueMap.put("none", 0);
            valueMap.put("chain", 3);
            valueMap.put("aligned", 2);
        }

        private Wrap(String r3, int r4) {
            super(r3, r4);
        }

        public static Wrap getChainByString(String r3) {
            if (wrapMap.containsKey(r3) == true) goto L5;
            return null;
        L5:
            return wrapMap.get(r3);
        }

        public static int getValueByString(String r3) {
            if (valueMap.containsKey(r3) == true) goto L5;
            return -1;
        L5:
            return valueMap.get(r3).intValue();
        }

        public static Wrap valueOf(String r3) {
            return (Wrap) Enum.valueOf(Wrap.class, r3);
        }

        public static Wrap[] values() {
            return (Wrap[]) $VALUES.clone();
        }
    }

    static {
        PARENT = 0;
    }

    public State() {
        this.mIsLtr = true;
        this.mReferences = new HashMap();
        this.mHelperReferences = new HashMap();
        this.mTags = new HashMap();
        ConstraintReference r3 = new ConstraintReference(this);
        this.mParent = r3;
        this.mNumHelpers = 0;
        this.mBaselineNeeded = new ArrayList();
        this.mBaselineNeededWidgets = new ArrayList();
        this.mDirtyBaselineNeededWidgets = true;
        Integer r4 = PARENT;
        r3.setKey(r4);
        this.mReferences.put(r4, r3);
    }

    private String createHelperKey() {
        StringBuilder r3 = new StringBuilder();
        r3.append("__HELPER_KEY_");
        int r4 = this.mNumHelpers;
        this.mNumHelpers = r4 + 1;
        r3.append(r4);
        r3.append("__");
        return r3.toString();
    }

    public void apply(ConstraintWidgetContainer r8) {
        r8.removeAllChildren();
        this.mParent.getWidth().apply(this, r8, 0);
        this.mParent.getHeight().apply(this, r8, 1);
        Iterator<Object> r3 = this.mHelperReferences.keySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L11;
        Object r4 = r3.next();
        HelperWidget r5 = this.mHelperReferences.get(r4).getHelperWidget();
        if (r5 == null) goto L4;
        Reference r6 = this.mReferences.get(r4);
        if (r6 != null) goto L10;
        r6 = constraints(r4);
    L10:
        r6.setConstraintWidget(r5);
        goto L4
    L11:
        Iterator<Object> r7 = this.mReferences.keySet().iterator();
    L13:
        if (r7.hasNext() == false) goto L24;
        Object r9 = r7.next();
        Reference r10 = this.mReferences.get(r9);
        if (r10 == this.mParent) goto L13;
        if ((r10.getFacade() instanceof HelperReference) == false) goto L13;
        HelperWidget r11 = ((HelperReference) r10.getFacade()).getHelperWidget();
        if (r11 == null) goto L13;
        Reference r12 = this.mReferences.get(r9);
        if (r12 != null) goto L23;
        r12 = constraints(r9);
    L23:
        r12.setConstraintWidget(r11);
        goto L13
    L24:
        Iterator<Object> r13 = this.mReferences.keySet().iterator();
    L26:
        if (r13.hasNext() == false) goto L34;
        Reference r14 = this.mReferences.get(r13.next());
        if (r14 != this.mParent) goto L29;
        r14.setConstraintWidget(r8);
        goto L26
    L29:
        ConstraintWidget r15 = r14.getConstraintWidget();
        r15.setDebugName(r14.getKey().toString());
        r15.setParent(null);
        if ((r14.getFacade() instanceof GuidelineReference) == false) goto L32;
        r14.apply();
    L32:
        r8.add(r15);
        goto L26
    L34:
        Iterator<Object> r16 = this.mHelperReferences.keySet().iterator();
    L36:
        if (r16.hasNext() == false) goto L45;
        HelperReference r17 = this.mHelperReferences.get(r16.next());
        if (r17.getHelperWidget() != null) goto L39;
        r17.apply();
        goto L36
    L39:
        Iterator<Object> r18 = r17.mReferences.iterator();
    L41:
        if (r18.hasNext() == false) goto L43;
        r17.getHelperWidget().add(this.mReferences.get(r18.next()).getConstraintWidget());
        goto L41
    L43:
        r17.apply();
        goto L36
    L45:
        Iterator<Object> r19 = this.mReferences.keySet().iterator();
    L47:
        if (r19.hasNext() == false) goto L65;
        Reference r20 = this.mReferences.get(r19.next());
        if (r20 == this.mParent) goto L47;
        if ((r20.getFacade() instanceof HelperReference) == false) goto L47;
        HelperReference r21 = (HelperReference) r20.getFacade();
        HelperWidget r22 = r21.getHelperWidget();
        if (r22 == null) goto L47;
        Iterator<Object> r23 = r21.mReferences.iterator();
    L56:
        if (r23.hasNext() == false) goto L64;
        Object r24 = r23.next();
        Reference r25 = this.mReferences.get(r24);
        if (r25 != null) goto L59;
        if ((r24 instanceof Reference) == true) goto L62;
        System.out.println("couldn't find reference for " + r24);
        goto L56
    L62:
        r22.add(((Reference) r24).getConstraintWidget());
        goto L56
    L59:
        r22.add(r25.getConstraintWidget());
        goto L56
    L64:
        r20.apply();
        goto L47
    L65:
        Iterator<Object> r26 = this.mReferences.keySet().iterator();
    L67:
        if (r26.hasNext() == false) goto L72;
        Object r27 = r26.next();
        Reference r28 = this.mReferences.get(r27);
        r28.apply();
        ConstraintWidget r29 = r28.getConstraintWidget();
        if (r29 == null) goto L67;
        if (r27 == null) goto L67;
        r29.stringId = r27.toString();
        goto L67
    }

    public BarrierReference barrier(Object r3, Direction r4) {
        ConstraintReference r5 = constraints(r3);
        if (r5.getFacade() != null) goto L5;
    L6:
        BarrierReference r6 = new BarrierReference(this);
        r6.setBarrierDirection(r4);
        r5.setFacade(r6);
    L8:
        return (BarrierReference) r5.getFacade();
    L5:
        if ((r5.getFacade() instanceof BarrierReference) == true) goto L8;
        goto L6
    }

    public void baselineNeededFor(Object r3) {
        this.mBaselineNeeded.add(r3);
        this.mDirtyBaselineNeededWidgets = true;
    }

    public AlignHorizontallyReference centerHorizontally(Object... r3) {
        AlignHorizontallyReference r4 = (AlignHorizontallyReference) helper(null, Helper.ALIGN_HORIZONTALLY);
        r4.add(r3);
        return r4;
    }

    public AlignVerticallyReference centerVertically(Object... r3) {
        AlignVerticallyReference r4 = (AlignVerticallyReference) helper(null, Helper.ALIGN_VERTICALLY);
        r4.add(r3);
        return r4;
    }

    public ConstraintReference constraints(Object r3) {
        Reference r4 = this.mReferences.get(r3);
        if (r4 != null) goto L6;
        r4 = createConstraintReference(r3);
        this.mReferences.put(r3, r4);
        r4.setKey(r3);
    L6:
        if ((r4 instanceof ConstraintReference) == true) goto L8;
        return null;
    L8:
        return (ConstraintReference) r4;
    }

    public int convertDimension(Object r3) {
        if ((r3 instanceof Float) == false) goto L7;
        return Math.round(((Float) r3).floatValue());
    L7:
        if ((r3 instanceof Integer) == true) goto L9;
        return 0;
    L9:
        return ((Integer) r3).intValue();
    }

    public ConstraintReference createConstraintReference(Object r3) {
        return new ConstraintReference(this);
    }

    public void directMapping() {
        Iterator<Object> r3 = this.mReferences.keySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        Object r4 = r3.next();
        ConstraintReference r5 = constraints(r4);
        if (r5 == null) goto L4;
        r5.setView(r4);
        goto L4
    }

    CorePixelDp getDpToPixel() {
        return this.mDpToPixel;
    }

    public FlowReference getFlow(Object r3, boolean r4) {
        ConstraintReference r5 = constraints(r3);
        if (r5.getFacade() != null) goto L5;
    L6:
        if (r4 == false) goto L8;
        FlowReference r6 = new FlowReference(this, Helper.VERTICAL_FLOW);
    L9:
        r5.setFacade(r6);
    L11:
        return (FlowReference) r5.getFacade();
    L8:
        r6 = new FlowReference(this, Helper.HORIZONTAL_FLOW);
        goto L9
    L5:
        if ((r5.getFacade() instanceof FlowReference) == true) goto L11;
        goto L6
    }

    @NonNull
    public GridReference getGrid(@NonNull Object r5, @NonNull String r6) {
        ConstraintReference r7 = constraints(r5);
        if (r7.getFacade() != null) goto L5;
    L6:
        Helper r3 = Helper.GRID;
        if (r6.charAt(0) != 'r') goto L10;
        r3 = Helper.ROW;
    L12:
        r7.setFacade(new GridReference(this, r3));
    L14:
        return (GridReference) r7.getFacade();
    L10:
        if (r6.charAt(0) != 'c') goto L12;
        r3 = Helper.COLUMN;
        goto L12
    L5:
        if ((r7.getFacade() instanceof GridReference) == true) goto L14;
        goto L6
    }

    public FlowReference getHorizontalFlow() {
        return (FlowReference) helper(null, Helper.HORIZONTAL_FLOW);
    }

    public ArrayList<String> getIdsForTag(String r3) {
        if (this.mTags.containsKey(r3) == true) goto L5;
        return null;
    L5:
        return this.mTags.get(r3);
    }

    public FlowReference getVerticalFlow() {
        return (FlowReference) helper(null, Helper.VERTICAL_FLOW);
    }

    public GuidelineReference guideline(Object r3, int r4) {
        ConstraintReference r5 = constraints(r3);
        if (r5.getFacade() != null) goto L5;
    L6:
        GuidelineReference r6 = new GuidelineReference(this);
        r6.setOrientation(r4);
        r6.setKey(r3);
        r5.setFacade(r6);
    L8:
        return (GuidelineReference) r5.getFacade();
    L5:
        if ((r5.getFacade() instanceof GuidelineReference) == true) goto L8;
        goto L6
    }

    public State height(Dimension r3) {
        return setHeight(r3);
    }

    public HelperReference helper(Object r3, Helper r4) {
        if (r3 != null) goto L4;
        r3 = createHelperKey();
    L4:
        HelperReference r5 = this.mHelperReferences.get(r3);
        if (r5 == null) goto L7;
    L17:
        return r5;
    L7:
        switch(r4.ordinal()) {
            case 0: goto L15;
            case 1: goto L14;
            case 2: goto L13;
            case 3: goto L12;
            case 4: goto L11;
            case 5: goto L8;
            case 6: goto L10;
            case 7: goto L10;
            case 8: goto L9;
            case 9: goto L9;
            case 10: goto L9;
            default: goto L8;
        };
    L8:
        r5 = new HelperReference(this, r4);
    L16:
        r5.setKey(r3);
        this.mHelperReferences.put(r3, r5);
        goto L17
    L9:
        r5 = new GridReference(this, r4);
        goto L16
    L10:
        r5 = new FlowReference(this, r4);
        goto L16
    L11:
        r5 = new BarrierReference(this);
        goto L16
    L12:
        r5 = new AlignVerticallyReference(this);
        goto L16
    L13:
        r5 = new AlignHorizontallyReference(this);
        goto L16
    L14:
        r5 = new VerticalChainReference(this);
        goto L16
    L15:
        r5 = new HorizontalChainReference(this);
        goto L16
    }

    public HorizontalChainReference horizontalChain() {
        return (HorizontalChainReference) helper(null, Helper.HORIZONTAL_CHAIN);
    }

    public GuidelineReference horizontalGuideline(Object r3) {
        return guideline(r3, 0);
    }

    public boolean isBaselineNeeded(ConstraintWidget r4) {
        if (this.mDirtyBaselineNeededWidgets == false) goto L12;
        this.mBaselineNeededWidgets.clear();
        Iterator<Object> r3 = this.mBaselineNeeded.iterator();
    L6:
        if (r3.hasNext() == false) goto L10;
        Object r5 = r3.next();
        ConstraintWidget r6 = this.mReferences.get(r5).getConstraintWidget();
        if (r6 == null) goto L6;
        this.mBaselineNeededWidgets.add(r6);
        goto L6
    L10:
        this.mDirtyBaselineNeededWidgets = false;
    L12:
        return this.mBaselineNeededWidgets.contains(r4);
    }

    @Deprecated
    public boolean isLtr() {
        return this.mIsLtr;
    }

    public boolean isRtl() {
        return !this.mIsLtr;
    }

    public void map(Object r3, Object r4) {
        ConstraintReference r5 = constraints(r3);
        if (r5 == null) goto L6;
        r5.setView(r4);
        return;
    }

    Reference reference(Object r3) {
        return this.mReferences.get(r3);
    }

    public void reset() {
        Iterator<Object> r3 = this.mReferences.keySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        Object r4 = r3.next();
        this.mReferences.get(r4).getConstraintWidget().reset();
        goto L4
    L6:
        this.mReferences.clear();
        this.mReferences.put(PARENT, this.mParent);
        this.mHelperReferences.clear();
        this.mTags.clear();
        this.mBaselineNeeded.clear();
        this.mDirtyBaselineNeededWidgets = true;
    }

    public boolean sameFixedHeight(int r3) {
        return this.mParent.getHeight().equalsFixedValue(r3);
    }

    public boolean sameFixedWidth(int r3) {
        return this.mParent.getWidth().equalsFixedValue(r3);
    }

    public void setDpToPixel(CorePixelDp r3) {
        this.mDpToPixel = r3;
    }

    public State setHeight(Dimension r3) {
        this.mParent.setHeight(r3);
        return this;
    }

    @Deprecated
    public void setLtr(boolean r3) {
        this.mIsLtr = r3;
    }

    public void setRtl(boolean r3) {
        this.mIsLtr = !r3;
    }

    public void setTag(String r3, String r4) {
        ConstraintReference r5 = constraints(r3);
        if (r5 == null) goto L10;
        r5.setTag(r4);
        if (this.mTags.containsKey(r4) == true) goto L7;
        ArrayList<String> r6 = new ArrayList();
        this.mTags.put(r4, r6);
    L8:
        r6.add(r3);
        return;
    L7:
        r6 = this.mTags.get(r4);
        goto L8
    }

    public State setWidth(Dimension r3) {
        this.mParent.setWidth(r3);
        return this;
    }

    public VerticalChainReference verticalChain() {
        return (VerticalChainReference) helper(null, Helper.VERTICAL_CHAIN);
    }

    public GuidelineReference verticalGuideline(Object r3) {
        return guideline(r3, 1);
    }

    public State width(Dimension r3) {
        return setWidth(r3);
    }

    public FlowReference getHorizontalFlow(Object... r3) {
        FlowReference r4 = (FlowReference) helper(null, Helper.HORIZONTAL_FLOW);
        r4.add(r3);
        return r4;
    }

    public FlowReference getVerticalFlow(Object... r3) {
        FlowReference r4 = (FlowReference) helper(null, Helper.VERTICAL_FLOW);
        r4.add(r3);
        return r4;
    }

    public HorizontalChainReference horizontalChain(Object... r3) {
        HorizontalChainReference r4 = (HorizontalChainReference) helper(null, Helper.HORIZONTAL_CHAIN);
        r4.add(r3);
        return r4;
    }

    public VerticalChainReference verticalChain(Object... r3) {
        VerticalChainReference r4 = (VerticalChainReference) helper(null, Helper.VERTICAL_CHAIN);
        r4.add(r3);
        return r4;
    }
}
