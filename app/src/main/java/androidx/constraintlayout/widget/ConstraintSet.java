package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.HelperWidget;
import androidx.constraintlayout.motion.widget.Debug;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.MotionScene;
import androidx.constraintlayout.motion.widget.ViewTransition;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.ads.AdError;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintSet {
    private static final int ALPHA = 43;
    private static final int ANIMATE_CIRCLE_ANGLE_TO = 82;
    private static final int ANIMATE_RELATIVE_TO = 64;
    private static final int BARRIER_ALLOWS_GONE_WIDGETS = 75;
    private static final int BARRIER_DIRECTION = 72;
    private static final int BARRIER_MARGIN = 73;
    private static final int BARRIER_TYPE = 1;
    public static final int BASELINE = 5;
    private static final int BASELINE_MARGIN = 93;
    private static final int BASELINE_TO_BASELINE = 1;
    private static final int BASELINE_TO_BOTTOM = 92;
    private static final int BASELINE_TO_TOP = 91;
    public static final int BOTTOM = 4;
    private static final int BOTTOM_MARGIN = 2;
    private static final int BOTTOM_TO_BOTTOM = 3;
    private static final int BOTTOM_TO_TOP = 4;
    public static final int CHAIN_PACKED = 2;
    public static final int CHAIN_SPREAD = 0;
    public static final int CHAIN_SPREAD_INSIDE = 1;
    private static final int CHAIN_USE_RTL = 71;
    private static final int CIRCLE = 61;
    private static final int CIRCLE_ANGLE = 63;
    private static final int CIRCLE_RADIUS = 62;
    public static final int CIRCLE_REFERENCE = 8;
    private static final int CONSTRAINED_HEIGHT = 81;
    private static final int CONSTRAINED_WIDTH = 80;
    private static final int CONSTRAINT_REFERENCED_IDS = 74;
    private static final int CONSTRAINT_TAG = 77;
    private static final boolean DEBUG = false;
    private static final int DIMENSION_RATIO = 5;
    private static final int DRAW_PATH = 66;
    private static final int EDITOR_ABSOLUTE_X = 6;
    private static final int EDITOR_ABSOLUTE_Y = 7;
    private static final int ELEVATION = 44;
    public static final int END = 7;
    private static final int END_MARGIN = 8;
    private static final int END_TO_END = 9;
    private static final int END_TO_START = 10;
    private static final String ERROR_MESSAGE = "XML parser error must be within a Constraint ";
    public static final int GONE = 8;
    private static final int GONE_BASELINE_MARGIN = 94;
    private static final int GONE_BOTTOM_MARGIN = 11;
    private static final int GONE_END_MARGIN = 12;
    private static final int GONE_LEFT_MARGIN = 13;
    private static final int GONE_RIGHT_MARGIN = 14;
    private static final int GONE_START_MARGIN = 15;
    private static final int GONE_TOP_MARGIN = 16;
    private static final int GUIDELINE_USE_RTL = 99;
    private static final int GUIDE_BEGIN = 17;
    private static final int GUIDE_END = 18;
    private static final int GUIDE_PERCENT = 19;
    private static final int HEIGHT_DEFAULT = 55;
    private static final int HEIGHT_MAX = 57;
    private static final int HEIGHT_MIN = 59;
    private static final int HEIGHT_PERCENT = 70;
    public static final int HORIZONTAL = 0;
    private static final int HORIZONTAL_BIAS = 20;
    public static final int HORIZONTAL_GUIDELINE = 0;
    private static final int HORIZONTAL_STYLE = 41;
    private static final int HORIZONTAL_WEIGHT = 39;
    private static final int INTERNAL_MATCH_CONSTRAINT = -3;
    private static final int INTERNAL_MATCH_PARENT = -1;
    private static final int INTERNAL_WRAP_CONTENT = -2;
    private static final int INTERNAL_WRAP_CONTENT_CONSTRAINED = -4;
    public static final int INVISIBLE = 4;
    private static final String KEY_PERCENT_PARENT = "parent";
    private static final String KEY_RATIO = "ratio";
    private static final String KEY_WEIGHT = "weight";
    private static final int LAYOUT_CONSTRAINT_HEIGHT = 96;
    private static final int LAYOUT_CONSTRAINT_WIDTH = 95;
    private static final int LAYOUT_HEIGHT = 21;
    private static final int LAYOUT_VISIBILITY = 22;
    private static final int LAYOUT_WIDTH = 23;
    private static final int LAYOUT_WRAP_BEHAVIOR = 97;
    public static final int LEFT = 1;
    private static final int LEFT_MARGIN = 24;
    private static final int LEFT_TO_LEFT = 25;
    private static final int LEFT_TO_RIGHT = 26;
    public static final int MATCH_CONSTRAINT = 0;
    public static final int MATCH_CONSTRAINT_PERCENT = 2;
    public static final int MATCH_CONSTRAINT_SPREAD = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    private static final int MOTION_STAGGER = 79;
    private static final int MOTION_TARGET = 98;
    private static final int ORIENTATION = 27;
    public static final int PARENT_ID = 0;
    private static final int PATH_MOTION_ARC = 76;
    private static final int PROGRESS = 68;
    private static final int QUANTIZE_MOTION_INTERPOLATOR = 86;
    private static final int QUANTIZE_MOTION_INTERPOLATOR_ID = 89;
    private static final int QUANTIZE_MOTION_INTERPOLATOR_STR = 90;
    private static final int QUANTIZE_MOTION_INTERPOLATOR_TYPE = 88;
    private static final int QUANTIZE_MOTION_PHASE = 85;
    private static final int QUANTIZE_MOTION_STEPS = 84;
    public static final int RIGHT = 2;
    private static final int RIGHT_MARGIN = 28;
    private static final int RIGHT_TO_LEFT = 29;
    private static final int RIGHT_TO_RIGHT = 30;
    public static final int ROTATE_LEFT_OF_PORTRATE = 4;
    public static final int ROTATE_NONE = 0;
    public static final int ROTATE_PORTRATE_OF_LEFT = 2;
    public static final int ROTATE_PORTRATE_OF_RIGHT = 1;
    public static final int ROTATE_RIGHT_OF_PORTRATE = 3;
    private static final int ROTATION = 60;
    private static final int ROTATION_X = 45;
    private static final int ROTATION_Y = 46;
    private static final int SCALE_X = 47;
    private static final int SCALE_Y = 48;
    public static final int START = 6;
    private static final int START_MARGIN = 31;
    private static final int START_TO_END = 32;
    private static final int START_TO_START = 33;
    private static final String TAG = "ConstraintSet";
    public static final int TOP = 3;
    private static final int TOP_MARGIN = 34;
    private static final int TOP_TO_BOTTOM = 35;
    private static final int TOP_TO_TOP = 36;
    private static final int TRANSFORM_PIVOT_TARGET = 83;
    private static final int TRANSFORM_PIVOT_X = 49;
    private static final int TRANSFORM_PIVOT_Y = 50;
    private static final int TRANSITION_EASING = 65;
    private static final int TRANSITION_PATH_ROTATE = 67;
    private static final int TRANSLATION_X = 51;
    private static final int TRANSLATION_Y = 52;
    private static final int TRANSLATION_Z = 53;
    public static final int UNSET = -1;
    private static final int UNUSED = 87;
    public static final int VERTICAL = 1;
    private static final int VERTICAL_BIAS = 37;
    public static final int VERTICAL_GUIDELINE = 1;
    private static final int VERTICAL_STYLE = 42;
    private static final int VERTICAL_WEIGHT = 40;
    private static final int VIEW_ID = 38;
    private static final int[] VISIBILITY_FLAGS = null;
    private static final int VISIBILITY_MODE = 78;
    public static final int VISIBILITY_MODE_IGNORE = 1;
    public static final int VISIBILITY_MODE_NORMAL = 0;
    public static final int VISIBLE = 0;
    private static final int WIDTH_DEFAULT = 54;
    private static final int WIDTH_MAX = 56;
    private static final int WIDTH_MIN = 58;
    private static final int WIDTH_PERCENT = 69;
    public static final int WRAP_CONTENT = -2;
    private static SparseIntArray sMapToConstant;
    private static SparseIntArray sOverrideMapToConstant;
    public String derivedState;
    private HashMap<Integer, Constraint> mConstraints;
    private boolean mForceId;
    public String mIdString;
    private String[] mMatchLabels;
    public int mRotate;
    private HashMap<String, ConstraintAttribute> mSavedAttributes;
    private boolean mValidate;

    public static class Constraint {
        public final Layout layout;
        public HashMap<String, ConstraintAttribute> mCustomConstraints;
        Delta mDelta;
        String mTargetString;
        int mViewId;
        public final Motion motion;
        public final PropertySet propertySet;
        public final Transform transform;

        static class Delta {
            private static final int INITIAL_BOOLEAN = 4;
            private static final int INITIAL_FLOAT = 10;
            private static final int INITIAL_INT = 10;
            private static final int INITIAL_STRING = 5;
            int mCountBoolean;
            int mCountFloat;
            int mCountInt;
            int mCountString;
            int[] mTypeBoolean;
            int[] mTypeFloat;
            int[] mTypeInt;
            int[] mTypeString;
            boolean[] mValueBoolean;
            float[] mValueFloat;
            int[] mValueInt;
            String[] mValueString;

            Delta() {
                this.mTypeInt = new int[10];
                this.mValueInt = new int[10];
                this.mCountInt = 0;
                this.mTypeFloat = new int[10];
                this.mValueFloat = new float[10];
                this.mCountFloat = 0;
                this.mTypeString = new int[5];
                this.mValueString = new String[5];
                this.mCountString = 0;
                this.mTypeBoolean = new int[4];
                this.mValueBoolean = new boolean[4];
                this.mCountBoolean = 0;
            }

            void add(int r4, int r5) {
                int r3 = this.mCountInt;
                int[] r6 = this.mTypeInt;
                if (r3 < r6.length) goto L5;
                this.mTypeInt = Arrays.copyOf(r6, r6.length * 2);
                int[] r7 = this.mValueInt;
                this.mValueInt = Arrays.copyOf(r7, r7.length * 2);
            L5:
                int[] r8 = this.mTypeInt;
                int r9 = this.mCountInt;
                r8[r9] = r4;
                int[] r10 = this.mValueInt;
                this.mCountInt = r9 + 1;
                r10[r9] = r5;
            }

            void applyDelta(Constraint r5) {
                int r3 = 0;
                int r4 = 0;
            L4:
                if (r4 >= this.mCountInt) goto L6;
                ConstraintSet.access$300(r5, this.mTypeInt[r4], this.mValueInt[r4]);
                r4 = r4 + 1;
                goto L4
            L6:
                int r6 = 0;
            L8:
                if (r6 >= this.mCountFloat) goto L10;
                ConstraintSet.access$400(r5, this.mTypeFloat[r6], this.mValueFloat[r6]);
                r6 = r6 + 1;
                goto L8
            L10:
                int r7 = 0;
            L12:
                if (r7 >= this.mCountString) goto L15;
                ConstraintSet.access$500(r5, this.mTypeString[r7], this.mValueString[r7]);
                r7 = r7 + 1;
            L15:
                if (r3 >= this.mCountBoolean) goto L17;
                ConstraintSet.access$600(r5, this.mTypeBoolean[r3], this.mValueBoolean[r3]);
                r3 = r3 + 1;
                goto L15
            }

            @SuppressLint({"LogConditional"})
            void printDelta(String r6) {
                Log.v(r6, "int");
                int r3 = 0;
                int r4 = 0;
            L4:
                if (r4 >= this.mCountInt) goto L6;
                Log.v(r6, this.mTypeInt[r4] + " = " + this.mValueInt[r4]);
                r4 = r4 + 1;
                goto L4
            L6:
                Log.v(r6, TypedValues.Custom.S_FLOAT);
                int r5 = 0;
            L8:
                if (r5 >= this.mCountFloat) goto L10;
                Log.v(r6, this.mTypeFloat[r5] + " = " + this.mValueFloat[r5]);
                r5 = r5 + 1;
                goto L8
            L10:
                Log.v(r6, "strings");
                int r7 = 0;
            L12:
                if (r7 >= this.mCountString) goto L14;
                Log.v(r6, this.mTypeString[r7] + " = " + this.mValueString[r7]);
                r7 = r7 + 1;
                goto L12
            L14:
                Log.v(r6, TypedValues.Custom.S_BOOLEAN);
            L16:
                if (r3 >= this.mCountBoolean) goto L18;
                Log.v(r6, this.mTypeBoolean[r3] + " = " + this.mValueBoolean[r3]);
                r3 = r3 + 1;
                goto L16
            }

            void add(int r4, float r5) {
                int r3 = this.mCountFloat;
                int[] r6 = this.mTypeFloat;
                if (r3 < r6.length) goto L5;
                this.mTypeFloat = Arrays.copyOf(r6, r6.length * 2);
                float[] r7 = this.mValueFloat;
                this.mValueFloat = Arrays.copyOf(r7, r7.length * 2);
            L5:
                int[] r8 = this.mTypeFloat;
                int r9 = this.mCountFloat;
                r8[r9] = r4;
                float[] r10 = this.mValueFloat;
                this.mCountFloat = r9 + 1;
                r10[r9] = r5;
            }

            void add(int r4, String r5) {
                int r3 = this.mCountString;
                int[] r6 = this.mTypeString;
                if (r3 < r6.length) goto L5;
                this.mTypeString = Arrays.copyOf(r6, r6.length * 2);
                String[] r7 = this.mValueString;
                this.mValueString = (String[]) Arrays.copyOf(r7, r7.length * 2);
            L5:
                int[] r8 = this.mTypeString;
                int r9 = this.mCountString;
                r8[r9] = r4;
                String[] r10 = this.mValueString;
                this.mCountString = r9 + 1;
                r10[r9] = r5;
            }

            void add(int r4, boolean r5) {
                int r3 = this.mCountBoolean;
                int[] r6 = this.mTypeBoolean;
                if (r3 < r6.length) goto L5;
                this.mTypeBoolean = Arrays.copyOf(r6, r6.length * 2);
                boolean[] r7 = this.mValueBoolean;
                this.mValueBoolean = Arrays.copyOf(r7, r7.length * 2);
            L5:
                int[] r8 = this.mTypeBoolean;
                int r9 = this.mCountBoolean;
                r8[r9] = r4;
                boolean[] r10 = this.mValueBoolean;
                this.mCountBoolean = r9 + 1;
                r10[r9] = r5;
            }
        }

        public Constraint() {
            this.propertySet = new PropertySet();
            this.motion = new Motion();
            this.layout = new Layout();
            this.transform = new Transform();
            this.mCustomConstraints = new HashMap();
        }

        static /* synthetic */ void access$000(Constraint r3, int r4, ConstraintLayout.LayoutParams r5) {
            r3.fillFrom(r4, r5);
        }

        static /* synthetic */ void access$1000(Constraint r3, String r4, int r5) {
            r3.setColorValue(r4, r5);
        }

        static /* synthetic */ void access$1100(Constraint r3, String r4, float r5) {
            r3.setFloatValue(r4, r5);
        }

        static /* synthetic */ void access$1200(Constraint r3, String r4, String r5) {
            r3.setStringValue(r4, r5);
        }

        static /* synthetic */ void access$700(Constraint r3, ConstraintHelper r4, int r5, Constraints.LayoutParams r6) {
            r3.fillFromConstraints(r4, r5, r6);
        }

        static /* synthetic */ void access$800(Constraint r3, int r4, Constraints.LayoutParams r5) {
            r3.fillFromConstraints(r4, r5);
        }

        static /* synthetic */ void access$900(Constraint r3, String r4, int r5) {
            r3.setIntValue(r4, r5);
        }

        private void fillFrom(int r3, ConstraintLayout.LayoutParams r4) {
            this.mViewId = r3;
            Layout r5 = this.layout;
            r5.leftToLeft = r4.leftToLeft;
            r5.leftToRight = r4.leftToRight;
            r5.rightToLeft = r4.rightToLeft;
            r5.rightToRight = r4.rightToRight;
            r5.topToTop = r4.topToTop;
            r5.topToBottom = r4.topToBottom;
            r5.bottomToTop = r4.bottomToTop;
            r5.bottomToBottom = r4.bottomToBottom;
            r5.baselineToBaseline = r4.baselineToBaseline;
            r5.baselineToTop = r4.baselineToTop;
            r5.baselineToBottom = r4.baselineToBottom;
            r5.startToEnd = r4.startToEnd;
            r5.startToStart = r4.startToStart;
            r5.endToStart = r4.endToStart;
            r5.endToEnd = r4.endToEnd;
            r5.horizontalBias = r4.horizontalBias;
            r5.verticalBias = r4.verticalBias;
            r5.dimensionRatio = r4.dimensionRatio;
            r5.circleConstraint = r4.circleConstraint;
            r5.circleRadius = r4.circleRadius;
            r5.circleAngle = r4.circleAngle;
            r5.editorAbsoluteX = r4.editorAbsoluteX;
            r5.editorAbsoluteY = r4.editorAbsoluteY;
            r5.orientation = r4.orientation;
            r5.guidePercent = r4.guidePercent;
            r5.guideBegin = r4.guideBegin;
            r5.guideEnd = r4.guideEnd;
            r5.mWidth = ((ViewGroup.MarginLayoutParams) r4).width;
            r5.mHeight = ((ViewGroup.MarginLayoutParams) r4).height;
            r5.leftMargin = ((ViewGroup.MarginLayoutParams) r4).leftMargin;
            r5.rightMargin = ((ViewGroup.MarginLayoutParams) r4).rightMargin;
            r5.topMargin = ((ViewGroup.MarginLayoutParams) r4).topMargin;
            r5.bottomMargin = ((ViewGroup.MarginLayoutParams) r4).bottomMargin;
            r5.baselineMargin = r4.baselineMargin;
            r5.verticalWeight = r4.verticalWeight;
            r5.horizontalWeight = r4.horizontalWeight;
            r5.verticalChainStyle = r4.verticalChainStyle;
            r5.horizontalChainStyle = r4.horizontalChainStyle;
            r5.constrainedWidth = r4.constrainedWidth;
            r5.constrainedHeight = r4.constrainedHeight;
            r5.widthDefault = r4.matchConstraintDefaultWidth;
            r5.heightDefault = r4.matchConstraintDefaultHeight;
            r5.widthMax = r4.matchConstraintMaxWidth;
            r5.heightMax = r4.matchConstraintMaxHeight;
            r5.widthMin = r4.matchConstraintMinWidth;
            r5.heightMin = r4.matchConstraintMinHeight;
            r5.widthPercent = r4.matchConstraintPercentWidth;
            r5.heightPercent = r4.matchConstraintPercentHeight;
            r5.mConstraintTag = r4.constraintTag;
            r5.goneTopMargin = r4.goneTopMargin;
            r5.goneBottomMargin = r4.goneBottomMargin;
            r5.goneLeftMargin = r4.goneLeftMargin;
            r5.goneRightMargin = r4.goneRightMargin;
            r5.goneStartMargin = r4.goneStartMargin;
            r5.goneEndMargin = r4.goneEndMargin;
            r5.goneBaselineMargin = r4.goneBaselineMargin;
            r5.mWrapBehavior = r4.wrapBehaviorInParent;
            r5.endMargin = r4.getMarginEnd();
            Layout r6 = this.layout;
            r6.startMargin = r4.getMarginStart();
        }

        private void fillFromConstraints(ConstraintHelper r3, int r4, Constraints.LayoutParams r5) {
            fillFromConstraints(r4, r5);
            if ((r3 instanceof Barrier) == false) goto L6;
            Layout r6 = this.layout;
            r6.mHelperType = 1;
            Barrier r7 = (Barrier) r3;
            r6.mBarrierDirection = r7.getType();
            Layout r8 = this.layout;
            r8.mReferenceIds = r7.getReferencedIds();
            Layout r9 = this.layout;
            r9.mBarrierMargin = r7.getMargin();
            return;
        }

        private ConstraintAttribute get(String r3, ConstraintAttribute.AttributeType r4) {
            if (this.mCustomConstraints.containsKey(r3) == false) goto L9;
            ConstraintAttribute r5 = this.mCustomConstraints.get(r3);
            if (r5.getType() != r4) goto L8;
            return r5;
        L8:
            throw new IllegalArgumentException("ConstraintAttribute is already a " + r5.getType().name());
        L9:
            ConstraintAttribute r6 = new ConstraintAttribute(r3, r4);
            this.mCustomConstraints.put(r3, r6);
            return r6;
        }

        private void setColorValue(String r3, int r4) {
            get(r3, ConstraintAttribute.AttributeType.COLOR_TYPE).setColorValue(r4);
        }

        private void setFloatValue(String r3, float r4) {
            get(r3, ConstraintAttribute.AttributeType.FLOAT_TYPE).setFloatValue(r4);
        }

        private void setIntValue(String r3, int r4) {
            get(r3, ConstraintAttribute.AttributeType.INT_TYPE).setIntValue(r4);
        }

        private void setStringValue(String r3, String r4) {
            get(r3, ConstraintAttribute.AttributeType.STRING_TYPE).setStringValue(r4);
        }

        public void applyDelta(Constraint r3) {
            Delta r4 = this.mDelta;
            if (r4 == null) goto L6;
            r4.applyDelta(r3);
            return;
        }

        public void applyTo(ConstraintLayout.LayoutParams r3) {
            Layout r4 = this.layout;
            r3.leftToLeft = r4.leftToLeft;
            r3.leftToRight = r4.leftToRight;
            r3.rightToLeft = r4.rightToLeft;
            r3.rightToRight = r4.rightToRight;
            r3.topToTop = r4.topToTop;
            r3.topToBottom = r4.topToBottom;
            r3.bottomToTop = r4.bottomToTop;
            r3.bottomToBottom = r4.bottomToBottom;
            r3.baselineToBaseline = r4.baselineToBaseline;
            r3.baselineToTop = r4.baselineToTop;
            r3.baselineToBottom = r4.baselineToBottom;
            r3.startToEnd = r4.startToEnd;
            r3.startToStart = r4.startToStart;
            r3.endToStart = r4.endToStart;
            r3.endToEnd = r4.endToEnd;
            ((ViewGroup.MarginLayoutParams) r3).leftMargin = r4.leftMargin;
            ((ViewGroup.MarginLayoutParams) r3).rightMargin = r4.rightMargin;
            ((ViewGroup.MarginLayoutParams) r3).topMargin = r4.topMargin;
            ((ViewGroup.MarginLayoutParams) r3).bottomMargin = r4.bottomMargin;
            r3.goneStartMargin = r4.goneStartMargin;
            r3.goneEndMargin = r4.goneEndMargin;
            r3.goneTopMargin = r4.goneTopMargin;
            r3.goneBottomMargin = r4.goneBottomMargin;
            r3.horizontalBias = r4.horizontalBias;
            r3.verticalBias = r4.verticalBias;
            r3.circleConstraint = r4.circleConstraint;
            r3.circleRadius = r4.circleRadius;
            r3.circleAngle = r4.circleAngle;
            r3.dimensionRatio = r4.dimensionRatio;
            r3.editorAbsoluteX = r4.editorAbsoluteX;
            r3.editorAbsoluteY = r4.editorAbsoluteY;
            r3.verticalWeight = r4.verticalWeight;
            r3.horizontalWeight = r4.horizontalWeight;
            r3.verticalChainStyle = r4.verticalChainStyle;
            r3.horizontalChainStyle = r4.horizontalChainStyle;
            r3.constrainedWidth = r4.constrainedWidth;
            r3.constrainedHeight = r4.constrainedHeight;
            r3.matchConstraintDefaultWidth = r4.widthDefault;
            r3.matchConstraintDefaultHeight = r4.heightDefault;
            r3.matchConstraintMaxWidth = r4.widthMax;
            r3.matchConstraintMaxHeight = r4.heightMax;
            r3.matchConstraintMinWidth = r4.widthMin;
            r3.matchConstraintMinHeight = r4.heightMin;
            r3.matchConstraintPercentWidth = r4.widthPercent;
            r3.matchConstraintPercentHeight = r4.heightPercent;
            r3.orientation = r4.orientation;
            r3.guidePercent = r4.guidePercent;
            r3.guideBegin = r4.guideBegin;
            r3.guideEnd = r4.guideEnd;
            ((ViewGroup.MarginLayoutParams) r3).width = r4.mWidth;
            ((ViewGroup.MarginLayoutParams) r3).height = r4.mHeight;
            String r5 = r4.mConstraintTag;
            if (r5 == null) goto L5;
            r3.constraintTag = r5;
        L5:
            r3.wrapBehaviorInParent = r4.mWrapBehavior;
            r3.setMarginStart(r4.startMargin);
            r3.setMarginEnd(this.layout.endMargin);
            r3.validate();
        }

        /* JADX INFO: renamed from: clone, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ Object m43clone() throws CloneNotSupportedException {
            return clone();
        }

        public void printDelta(String r3) {
            Delta r4 = this.mDelta;
            if (r4 == null) goto L6;
            r4.printDelta(r3);
            return;
        L6:
            Log.v(r3, "DELTA IS NULL");
        }

        public Constraint clone() {
            Constraint r3 = new Constraint();
            r3.layout.copyFrom(this.layout);
            r3.motion.copyFrom(this.motion);
            r3.propertySet.copyFrom(this.propertySet);
            r3.transform.copyFrom(this.transform);
            r3.mViewId = this.mViewId;
            r3.mDelta = this.mDelta;
            return r3;
        }

        private void fillFromConstraints(int r3, Constraints.LayoutParams r4) {
            fillFrom(r3, r4);
            PropertySet r5 = this.propertySet;
            r5.alpha = r4.alpha;
            Transform r6 = this.transform;
            r6.rotation = r4.rotation;
            r6.rotationX = r4.rotationX;
            r6.rotationY = r4.rotationY;
            r6.scaleX = r4.scaleX;
            r6.scaleY = r4.scaleY;
            r6.transformPivotX = r4.transformPivotX;
            r6.transformPivotY = r4.transformPivotY;
            r6.translationX = r4.translationX;
            r6.translationY = r4.translationY;
            r6.translationZ = r4.translationZ;
            r6.elevation = r4.elevation;
            r6.applyElevation = r4.applyElevation;
        }
    }

    public static class Layout {
        private static final int BARRIER_ALLOWS_GONE_WIDGETS = 75;
        private static final int BARRIER_DIRECTION = 72;
        private static final int BARRIER_MARGIN = 73;
        private static final int BASELINE_MARGIN = 80;
        private static final int BASELINE_TO_BASELINE = 1;
        private static final int BASELINE_TO_BOTTOM = 78;
        private static final int BASELINE_TO_TOP = 77;
        private static final int BOTTOM_MARGIN = 2;
        private static final int BOTTOM_TO_BOTTOM = 3;
        private static final int BOTTOM_TO_TOP = 4;
        private static final int CHAIN_USE_RTL = 71;
        private static final int CIRCLE = 61;
        private static final int CIRCLE_ANGLE = 63;
        private static final int CIRCLE_RADIUS = 62;
        private static final int CONSTRAINED_HEIGHT = 88;
        private static final int CONSTRAINED_WIDTH = 87;
        private static final int CONSTRAINT_REFERENCED_IDS = 74;
        private static final int CONSTRAINT_TAG = 89;
        private static final int DIMENSION_RATIO = 5;
        private static final int EDITOR_ABSOLUTE_X = 6;
        private static final int EDITOR_ABSOLUTE_Y = 7;
        private static final int END_MARGIN = 8;
        private static final int END_TO_END = 9;
        private static final int END_TO_START = 10;
        private static final int GONE_BASELINE_MARGIN = 79;
        private static final int GONE_BOTTOM_MARGIN = 11;
        private static final int GONE_END_MARGIN = 12;
        private static final int GONE_LEFT_MARGIN = 13;
        private static final int GONE_RIGHT_MARGIN = 14;
        private static final int GONE_START_MARGIN = 15;
        private static final int GONE_TOP_MARGIN = 16;
        private static final int GUIDE_BEGIN = 17;
        private static final int GUIDE_END = 18;
        private static final int GUIDE_PERCENT = 19;
        private static final int GUIDE_USE_RTL = 90;
        private static final int HEIGHT_DEFAULT = 82;
        private static final int HEIGHT_MAX = 83;
        private static final int HEIGHT_MIN = 85;
        private static final int HEIGHT_PERCENT = 70;
        private static final int HORIZONTAL_BIAS = 20;
        private static final int HORIZONTAL_STYLE = 39;
        private static final int HORIZONTAL_WEIGHT = 37;
        private static final int LAYOUT_CONSTRAINT_HEIGHT = 42;
        private static final int LAYOUT_CONSTRAINT_WIDTH = 41;
        private static final int LAYOUT_HEIGHT = 21;
        private static final int LAYOUT_WIDTH = 22;
        private static final int LAYOUT_WRAP_BEHAVIOR = 76;
        private static final int LEFT_MARGIN = 23;
        private static final int LEFT_TO_LEFT = 24;
        private static final int LEFT_TO_RIGHT = 25;
        private static final int ORIENTATION = 26;
        private static final int RIGHT_MARGIN = 27;
        private static final int RIGHT_TO_LEFT = 28;
        private static final int RIGHT_TO_RIGHT = 29;
        private static final int START_MARGIN = 30;
        private static final int START_TO_END = 31;
        private static final int START_TO_START = 32;
        private static final int TOP_MARGIN = 33;
        private static final int TOP_TO_BOTTOM = 34;
        private static final int TOP_TO_TOP = 35;
        public static final int UNSET = -1;
        public static final int UNSET_GONE_MARGIN = Integer.MIN_VALUE;
        private static final int UNUSED = 91;
        private static final int VERTICAL_BIAS = 36;
        private static final int VERTICAL_STYLE = 40;
        private static final int VERTICAL_WEIGHT = 38;
        private static final int WIDTH_DEFAULT = 81;
        private static final int WIDTH_MAX = 84;
        private static final int WIDTH_MIN = 86;
        private static final int WIDTH_PERCENT = 69;
        private static SparseIntArray sMapToConstant;
        public int baselineMargin;
        public int baselineToBaseline;
        public int baselineToBottom;
        public int baselineToTop;
        public int bottomMargin;
        public int bottomToBottom;
        public int bottomToTop;
        public float circleAngle;
        public int circleConstraint;
        public int circleRadius;
        public boolean constrainedHeight;
        public boolean constrainedWidth;
        public String dimensionRatio;
        public int editorAbsoluteX;
        public int editorAbsoluteY;
        public int endMargin;
        public int endToEnd;
        public int endToStart;
        public int goneBaselineMargin;
        public int goneBottomMargin;
        public int goneEndMargin;
        public int goneLeftMargin;
        public int goneRightMargin;
        public int goneStartMargin;
        public int goneTopMargin;
        public int guideBegin;
        public int guideEnd;
        public float guidePercent;
        public boolean guidelineUseRtl;
        public int heightDefault;
        public int heightMax;
        public int heightMin;
        public float heightPercent;
        public float horizontalBias;
        public int horizontalChainStyle;
        public float horizontalWeight;
        public int leftMargin;
        public int leftToLeft;
        public int leftToRight;
        public boolean mApply;
        public boolean mBarrierAllowsGoneWidgets;
        public int mBarrierDirection;
        public int mBarrierMargin;
        public String mConstraintTag;
        public int mHeight;
        public int mHelperType;
        public boolean mIsGuideline;
        public boolean mOverride;
        public String mReferenceIdString;
        public int[] mReferenceIds;
        public int mWidth;
        public int mWrapBehavior;
        public int orientation;
        public int rightMargin;
        public int rightToLeft;
        public int rightToRight;
        public int startMargin;
        public int startToEnd;
        public int startToStart;
        public int topMargin;
        public int topToBottom;
        public int topToTop;
        public float verticalBias;
        public int verticalChainStyle;
        public float verticalWeight;
        public int widthDefault;
        public int widthMax;
        public int widthMin;
        public float widthPercent;

        static {
            SparseIntArray r3 = new SparseIntArray();
            sMapToConstant = r3;
            r3.append(R.styleable.Layout_layout_constraintLeft_toLeftOf, 24);
            sMapToConstant.append(R.styleable.Layout_layout_constraintLeft_toRightOf, 25);
            sMapToConstant.append(R.styleable.Layout_layout_constraintRight_toLeftOf, 28);
            sMapToConstant.append(R.styleable.Layout_layout_constraintRight_toRightOf, 29);
            sMapToConstant.append(R.styleable.Layout_layout_constraintTop_toTopOf, 35);
            sMapToConstant.append(R.styleable.Layout_layout_constraintTop_toBottomOf, 34);
            sMapToConstant.append(R.styleable.Layout_layout_constraintBottom_toTopOf, 4);
            sMapToConstant.append(R.styleable.Layout_layout_constraintBottom_toBottomOf, 3);
            sMapToConstant.append(R.styleable.Layout_layout_constraintBaseline_toBaselineOf, 1);
            sMapToConstant.append(R.styleable.Layout_layout_editor_absoluteX, 6);
            sMapToConstant.append(R.styleable.Layout_layout_editor_absoluteY, 7);
            sMapToConstant.append(R.styleable.Layout_layout_constraintGuide_begin, 17);
            sMapToConstant.append(R.styleable.Layout_layout_constraintGuide_end, 18);
            sMapToConstant.append(R.styleable.Layout_layout_constraintGuide_percent, 19);
            sMapToConstant.append(R.styleable.Layout_guidelineUseRtl, 90);
            sMapToConstant.append(R.styleable.Layout_android_orientation, 26);
            sMapToConstant.append(R.styleable.Layout_layout_constraintStart_toEndOf, 31);
            sMapToConstant.append(R.styleable.Layout_layout_constraintStart_toStartOf, 32);
            sMapToConstant.append(R.styleable.Layout_layout_constraintEnd_toStartOf, 10);
            sMapToConstant.append(R.styleable.Layout_layout_constraintEnd_toEndOf, 9);
            sMapToConstant.append(R.styleable.Layout_layout_goneMarginLeft, 13);
            sMapToConstant.append(R.styleable.Layout_layout_goneMarginTop, 16);
            sMapToConstant.append(R.styleable.Layout_layout_goneMarginRight, 14);
            sMapToConstant.append(R.styleable.Layout_layout_goneMarginBottom, 11);
            sMapToConstant.append(R.styleable.Layout_layout_goneMarginStart, 15);
            sMapToConstant.append(R.styleable.Layout_layout_goneMarginEnd, 12);
            sMapToConstant.append(R.styleable.Layout_layout_constraintVertical_weight, 38);
            sMapToConstant.append(R.styleable.Layout_layout_constraintHorizontal_weight, 37);
            sMapToConstant.append(R.styleable.Layout_layout_constraintHorizontal_chainStyle, 39);
            sMapToConstant.append(R.styleable.Layout_layout_constraintVertical_chainStyle, 40);
            sMapToConstant.append(R.styleable.Layout_layout_constraintHorizontal_bias, 20);
            sMapToConstant.append(R.styleable.Layout_layout_constraintVertical_bias, 36);
            sMapToConstant.append(R.styleable.Layout_layout_constraintDimensionRatio, 5);
            sMapToConstant.append(R.styleable.Layout_layout_constraintLeft_creator, 91);
            sMapToConstant.append(R.styleable.Layout_layout_constraintTop_creator, 91);
            sMapToConstant.append(R.styleable.Layout_layout_constraintRight_creator, 91);
            sMapToConstant.append(R.styleable.Layout_layout_constraintBottom_creator, 91);
            sMapToConstant.append(R.styleable.Layout_layout_constraintBaseline_creator, 91);
            sMapToConstant.append(R.styleable.Layout_android_layout_marginLeft, 23);
            sMapToConstant.append(R.styleable.Layout_android_layout_marginRight, 27);
            sMapToConstant.append(R.styleable.Layout_android_layout_marginStart, 30);
            sMapToConstant.append(R.styleable.Layout_android_layout_marginEnd, 8);
            sMapToConstant.append(R.styleable.Layout_android_layout_marginTop, 33);
            sMapToConstant.append(R.styleable.Layout_android_layout_marginBottom, 2);
            sMapToConstant.append(R.styleable.Layout_android_layout_width, 22);
            sMapToConstant.append(R.styleable.Layout_android_layout_height, 21);
            sMapToConstant.append(R.styleable.Layout_layout_constraintWidth, 41);
            sMapToConstant.append(R.styleable.Layout_layout_constraintHeight, 42);
            sMapToConstant.append(R.styleable.Layout_layout_constrainedWidth, 87);
            sMapToConstant.append(R.styleable.Layout_layout_constrainedHeight, 88);
            sMapToConstant.append(R.styleable.Layout_layout_wrapBehaviorInParent, 76);
            sMapToConstant.append(R.styleable.Layout_layout_constraintCircle, 61);
            sMapToConstant.append(R.styleable.Layout_layout_constraintCircleRadius, 62);
            sMapToConstant.append(R.styleable.Layout_layout_constraintCircleAngle, 63);
            sMapToConstant.append(R.styleable.Layout_layout_constraintWidth_percent, 69);
            sMapToConstant.append(R.styleable.Layout_layout_constraintHeight_percent, 70);
            sMapToConstant.append(R.styleable.Layout_chainUseRtl, 71);
            sMapToConstant.append(R.styleable.Layout_barrierDirection, 72);
            sMapToConstant.append(R.styleable.Layout_barrierMargin, 73);
            sMapToConstant.append(R.styleable.Layout_constraint_referenced_ids, 74);
            sMapToConstant.append(R.styleable.Layout_barrierAllowsGoneWidgets, 75);
            sMapToConstant.append(R.styleable.Layout_layout_constraintWidth_max, 84);
            sMapToConstant.append(R.styleable.Layout_layout_constraintWidth_min, 86);
            sMapToConstant.append(R.styleable.Layout_layout_constraintWidth_max, 83);
            sMapToConstant.append(R.styleable.Layout_layout_constraintHeight_min, 85);
            sMapToConstant.append(R.styleable.Layout_layout_constraintWidth, 87);
            sMapToConstant.append(R.styleable.Layout_layout_constraintHeight, 88);
            sMapToConstant.append(R.styleable.ConstraintLayout_Layout_layout_constraintTag, 89);
            sMapToConstant.append(R.styleable.Layout_guidelineUseRtl, 90);
        }

        public Layout() {
            this.mIsGuideline = false;
            this.mApply = false;
            this.mOverride = false;
            this.guideBegin = -1;
            this.guideEnd = -1;
            this.guidePercent = -1.0f;
            this.guidelineUseRtl = true;
            this.leftToLeft = -1;
            this.leftToRight = -1;
            this.rightToLeft = -1;
            this.rightToRight = -1;
            this.topToTop = -1;
            this.topToBottom = -1;
            this.bottomToTop = -1;
            this.bottomToBottom = -1;
            this.baselineToBaseline = -1;
            this.baselineToTop = -1;
            this.baselineToBottom = -1;
            this.startToEnd = -1;
            this.startToStart = -1;
            this.endToStart = -1;
            this.endToEnd = -1;
            this.horizontalBias = 0.5f;
            this.verticalBias = 0.5f;
            this.dimensionRatio = null;
            this.circleConstraint = -1;
            this.circleRadius = 0;
            this.circleAngle = 0.0f;
            this.editorAbsoluteX = -1;
            this.editorAbsoluteY = -1;
            this.orientation = -1;
            this.leftMargin = 0;
            this.rightMargin = 0;
            this.topMargin = 0;
            this.bottomMargin = 0;
            this.endMargin = 0;
            this.startMargin = 0;
            this.baselineMargin = 0;
            this.goneLeftMargin = Integer.MIN_VALUE;
            this.goneTopMargin = Integer.MIN_VALUE;
            this.goneRightMargin = Integer.MIN_VALUE;
            this.goneBottomMargin = Integer.MIN_VALUE;
            this.goneEndMargin = Integer.MIN_VALUE;
            this.goneStartMargin = Integer.MIN_VALUE;
            this.goneBaselineMargin = Integer.MIN_VALUE;
            this.verticalWeight = -1.0f;
            this.horizontalWeight = -1.0f;
            this.horizontalChainStyle = 0;
            this.verticalChainStyle = 0;
            this.widthDefault = 0;
            this.heightDefault = 0;
            this.widthMax = 0;
            this.heightMax = 0;
            this.widthMin = 0;
            this.heightMin = 0;
            this.widthPercent = 1.0f;
            this.heightPercent = 1.0f;
            this.mBarrierDirection = -1;
            this.mBarrierMargin = 0;
            this.mHelperType = -1;
            this.constrainedWidth = false;
            this.constrainedHeight = false;
            this.mBarrierAllowsGoneWidgets = true;
            this.mWrapBehavior = 0;
        }

        public void copyFrom(Layout r3) {
            this.mIsGuideline = r3.mIsGuideline;
            this.mWidth = r3.mWidth;
            this.mApply = r3.mApply;
            this.mHeight = r3.mHeight;
            this.guideBegin = r3.guideBegin;
            this.guideEnd = r3.guideEnd;
            this.guidePercent = r3.guidePercent;
            this.guidelineUseRtl = r3.guidelineUseRtl;
            this.leftToLeft = r3.leftToLeft;
            this.leftToRight = r3.leftToRight;
            this.rightToLeft = r3.rightToLeft;
            this.rightToRight = r3.rightToRight;
            this.topToTop = r3.topToTop;
            this.topToBottom = r3.topToBottom;
            this.bottomToTop = r3.bottomToTop;
            this.bottomToBottom = r3.bottomToBottom;
            this.baselineToBaseline = r3.baselineToBaseline;
            this.baselineToTop = r3.baselineToTop;
            this.baselineToBottom = r3.baselineToBottom;
            this.startToEnd = r3.startToEnd;
            this.startToStart = r3.startToStart;
            this.endToStart = r3.endToStart;
            this.endToEnd = r3.endToEnd;
            this.horizontalBias = r3.horizontalBias;
            this.verticalBias = r3.verticalBias;
            this.dimensionRatio = r3.dimensionRatio;
            this.circleConstraint = r3.circleConstraint;
            this.circleRadius = r3.circleRadius;
            this.circleAngle = r3.circleAngle;
            this.editorAbsoluteX = r3.editorAbsoluteX;
            this.editorAbsoluteY = r3.editorAbsoluteY;
            this.orientation = r3.orientation;
            this.leftMargin = r3.leftMargin;
            this.rightMargin = r3.rightMargin;
            this.topMargin = r3.topMargin;
            this.bottomMargin = r3.bottomMargin;
            this.endMargin = r3.endMargin;
            this.startMargin = r3.startMargin;
            this.baselineMargin = r3.baselineMargin;
            this.goneLeftMargin = r3.goneLeftMargin;
            this.goneTopMargin = r3.goneTopMargin;
            this.goneRightMargin = r3.goneRightMargin;
            this.goneBottomMargin = r3.goneBottomMargin;
            this.goneEndMargin = r3.goneEndMargin;
            this.goneStartMargin = r3.goneStartMargin;
            this.goneBaselineMargin = r3.goneBaselineMargin;
            this.verticalWeight = r3.verticalWeight;
            this.horizontalWeight = r3.horizontalWeight;
            this.horizontalChainStyle = r3.horizontalChainStyle;
            this.verticalChainStyle = r3.verticalChainStyle;
            this.widthDefault = r3.widthDefault;
            this.heightDefault = r3.heightDefault;
            this.widthMax = r3.widthMax;
            this.heightMax = r3.heightMax;
            this.widthMin = r3.widthMin;
            this.heightMin = r3.heightMin;
            this.widthPercent = r3.widthPercent;
            this.heightPercent = r3.heightPercent;
            this.mBarrierDirection = r3.mBarrierDirection;
            this.mBarrierMargin = r3.mBarrierMargin;
            this.mHelperType = r3.mHelperType;
            this.mConstraintTag = r3.mConstraintTag;
            int[] r4 = r3.mReferenceIds;
            if (r4 != null) goto L5;
        L7:
            this.mReferenceIds = null;
        L8:
            this.mReferenceIdString = r3.mReferenceIdString;
            this.constrainedWidth = r3.constrainedWidth;
            this.constrainedHeight = r3.constrainedHeight;
            this.mBarrierAllowsGoneWidgets = r3.mBarrierAllowsGoneWidgets;
            this.mWrapBehavior = r3.mWrapBehavior;
            return;
        L5:
            if (r3.mReferenceIdString != null) goto L7;
            this.mReferenceIds = Arrays.copyOf(r4, r4.length);
            goto L8
        }

        public void dump(MotionScene r10, StringBuilder r11) {
            Field[] r3 = getClass().getDeclaredFields();
            r11.append("\n");
            int r4 = 0;
        L4:
            if (r4 >= r3.length) goto L28;
            Field r5 = r3[r4];
            String r6 = r5.getName();
            if (Modifier.isStatic(r5.getModifiers()) == true) goto L27;
            Object r7 = r5.get(this);     // Catch: IllegalAccessException -> L18
            Class<?> r8 = r5.getType();     // Catch: IllegalAccessException -> L18
            if (r8 != Integer.TYPE) goto L21;
            Integer r9 = (Integer) r7;     // Catch: IllegalAccessException -> L18
            if (r9.intValue() == (-1)) goto L27;
            Object r12 = r10.lookUpConstraintName(r9.intValue());     // Catch: IllegalAccessException -> L18
            r11.append("    ");     // Catch: IllegalAccessException -> L18
            r11.append(r6);     // Catch: IllegalAccessException -> L18
            r11.append(" = \"");     // Catch: IllegalAccessException -> L18
            if (r12 != null) goto L16;
            Object r13 = r9;
        L17:
            r11.append(r13);     // Catch: IllegalAccessException -> L18
            r11.append("\"\n");     // Catch: IllegalAccessException -> L18
            goto L27
        L16:
            r13 = r12;
            goto L17
        L21:
            if (r8 != Float.TYPE) goto L27;
            Float r14 = (Float) r7;     // Catch: IllegalAccessException -> L18
            if (r14.floatValue() == (-1.0f)) goto L27;
            r11.append("    ");     // Catch: IllegalAccessException -> L18
            r11.append(r6);     // Catch: IllegalAccessException -> L18
            r11.append(" = \"");     // Catch: IllegalAccessException -> L18
            r11.append(r14);     // Catch: IllegalAccessException -> L18
            r11.append("\"\n");     // Catch: IllegalAccessException -> L18
        L18:
            e = move-exception;
            Log.e(ConstraintSet.TAG, "Error accessing ConstraintSet field", e);
        L27:
            r4 = r4 + 1;
            goto L4
        }

        void fillFromAttributeList(Context r9, AttributeSet r10) {
            TypedArray r11 = r9.obtainStyledAttributes(r10, R.styleable.Layout);
            this.mApply = true;
            int r3 = r11.getIndexCount();
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L79;
            int r5 = r11.getIndex(r4);
            int r6 = sMapToConstant.get(r5);
            switch(r6) {
                case 1: goto L77;
                case 2: goto L76;
                case 3: goto L75;
                case 4: goto L74;
                case 5: goto L73;
                case 6: goto L72;
                case 7: goto L71;
                case 8: goto L70;
                case 9: goto L69;
                case 10: goto L68;
                case 11: goto L67;
                case 12: goto L66;
                case 13: goto L65;
                case 14: goto L64;
                case 15: goto L63;
                case 16: goto L62;
                case 17: goto L61;
                case 18: goto L60;
                case 19: goto L59;
                case 20: goto L58;
                case 21: goto L57;
                case 22: goto L56;
                case 23: goto L55;
                case 24: goto L54;
                case 25: goto L53;
                case 26: goto L52;
                case 27: goto L51;
                case 28: goto L50;
                case 29: goto L49;
                case 30: goto L48;
                case 31: goto L47;
                case 32: goto L46;
                case 33: goto L45;
                case 34: goto L44;
                case 35: goto L43;
                case 36: goto L42;
                case 37: goto L41;
                case 38: goto L40;
                case 39: goto L39;
                case 40: goto L38;
                case 41: goto L37;
                case 42: goto L36;
                default: goto L6;
            };
        L6:
            switch(r6) {
                case 61: goto L35;
                case 62: goto L34;
                case 63: goto L33;
                default: goto L8;
            };
        L33:
            this.circleAngle = r11.getFloat(r5, this.circleAngle);
        L78:
            r4 = r4 + 1;
            goto L3
        L34:
            this.circleRadius = r11.getDimensionPixelSize(r5, this.circleRadius);
            goto L78
        L35:
            this.circleConstraint = ConstraintSet.access$100(r11, r5, this.circleConstraint);
            goto L78
        L8:
            switch(r6) {
                case 69: goto L32;
                case 70: goto L31;
                case 71: goto L30;
                case 72: goto L29;
                case 73: goto L28;
                case 74: goto L27;
                case 75: goto L26;
                case 76: goto L25;
                case 77: goto L24;
                case 78: goto L23;
                case 79: goto L22;
                case 80: goto L21;
                case 81: goto L20;
                case 82: goto L19;
                case 83: goto L18;
                case 84: goto L17;
                case 85: goto L16;
                case 86: goto L15;
                case 87: goto L14;
                case 88: goto L13;
                case 89: goto L12;
                case 90: goto L11;
                case 91: goto L10;
                default: goto L9;
            };
        L9:
            Log.w(ConstraintSet.TAG, "Unknown attribute 0x" + Integer.toHexString(r5) + "   " + sMapToConstant.get(r5));
            goto L78
        L10:
            Log.w(ConstraintSet.TAG, "unused attribute 0x" + Integer.toHexString(r5) + "   " + sMapToConstant.get(r5));
            goto L78
        L11:
            this.guidelineUseRtl = r11.getBoolean(r5, this.guidelineUseRtl);
            goto L78
        L12:
            this.mConstraintTag = r11.getString(r5);
            goto L78
        L13:
            this.constrainedHeight = r11.getBoolean(r5, this.constrainedHeight);
            goto L78
        L14:
            this.constrainedWidth = r11.getBoolean(r5, this.constrainedWidth);
            goto L78
        L15:
            this.widthMin = r11.getDimensionPixelSize(r5, this.widthMin);
            goto L78
        L16:
            this.heightMin = r11.getDimensionPixelSize(r5, this.heightMin);
            goto L78
        L17:
            this.widthMax = r11.getDimensionPixelSize(r5, this.widthMax);
            goto L78
        L18:
            this.heightMax = r11.getDimensionPixelSize(r5, this.heightMax);
            goto L78
        L19:
            this.heightDefault = r11.getInt(r5, this.heightDefault);
            goto L78
        L20:
            this.widthDefault = r11.getInt(r5, this.widthDefault);
            goto L78
        L21:
            this.baselineMargin = r11.getDimensionPixelSize(r5, this.baselineMargin);
            goto L78
        L22:
            this.goneBaselineMargin = r11.getDimensionPixelSize(r5, this.goneBaselineMargin);
            goto L78
        L23:
            this.baselineToBottom = ConstraintSet.access$100(r11, r5, this.baselineToBottom);
            goto L78
        L24:
            this.baselineToTop = ConstraintSet.access$100(r11, r5, this.baselineToTop);
            goto L78
        L25:
            this.mWrapBehavior = r11.getInt(r5, this.mWrapBehavior);
            goto L78
        L26:
            this.mBarrierAllowsGoneWidgets = r11.getBoolean(r5, this.mBarrierAllowsGoneWidgets);
            goto L78
        L27:
            this.mReferenceIdString = r11.getString(r5);
            goto L78
        L28:
            this.mBarrierMargin = r11.getDimensionPixelSize(r5, this.mBarrierMargin);
            goto L78
        L29:
            this.mBarrierDirection = r11.getInt(r5, this.mBarrierDirection);
            goto L78
        L30:
            Log.e(ConstraintSet.TAG, "CURRENTLY UNSUPPORTED");
            goto L78
        L31:
            this.heightPercent = r11.getFloat(r5, 1.0f);
            goto L78
        L32:
            this.widthPercent = r11.getFloat(r5, 1.0f);
            goto L78
        L36:
            ConstraintSet.parseDimensionConstraints(this, r11, r5, 1);
            goto L78
        L37:
            ConstraintSet.parseDimensionConstraints(this, r11, r5, 0);
            goto L78
        L38:
            this.verticalChainStyle = r11.getInt(r5, this.verticalChainStyle);
            goto L78
        L39:
            this.horizontalChainStyle = r11.getInt(r5, this.horizontalChainStyle);
            goto L78
        L40:
            this.verticalWeight = r11.getFloat(r5, this.verticalWeight);
            goto L78
        L41:
            this.horizontalWeight = r11.getFloat(r5, this.horizontalWeight);
            goto L78
        L42:
            this.verticalBias = r11.getFloat(r5, this.verticalBias);
            goto L78
        L43:
            this.topToTop = ConstraintSet.access$100(r11, r5, this.topToTop);
            goto L78
        L44:
            this.topToBottom = ConstraintSet.access$100(r11, r5, this.topToBottom);
            goto L78
        L45:
            this.topMargin = r11.getDimensionPixelSize(r5, this.topMargin);
            goto L78
        L46:
            this.startToStart = ConstraintSet.access$100(r11, r5, this.startToStart);
            goto L78
        L47:
            this.startToEnd = ConstraintSet.access$100(r11, r5, this.startToEnd);
            goto L78
        L48:
            this.startMargin = r11.getDimensionPixelSize(r5, this.startMargin);
            goto L78
        L49:
            this.rightToRight = ConstraintSet.access$100(r11, r5, this.rightToRight);
            goto L78
        L50:
            this.rightToLeft = ConstraintSet.access$100(r11, r5, this.rightToLeft);
            goto L78
        L51:
            this.rightMargin = r11.getDimensionPixelSize(r5, this.rightMargin);
            goto L78
        L52:
            this.orientation = r11.getInt(r5, this.orientation);
            goto L78
        L53:
            this.leftToRight = ConstraintSet.access$100(r11, r5, this.leftToRight);
            goto L78
        L54:
            this.leftToLeft = ConstraintSet.access$100(r11, r5, this.leftToLeft);
            goto L78
        L55:
            this.leftMargin = r11.getDimensionPixelSize(r5, this.leftMargin);
            goto L78
        L56:
            this.mWidth = r11.getLayoutDimension(r5, this.mWidth);
            goto L78
        L57:
            this.mHeight = r11.getLayoutDimension(r5, this.mHeight);
            goto L78
        L58:
            this.horizontalBias = r11.getFloat(r5, this.horizontalBias);
            goto L78
        L59:
            this.guidePercent = r11.getFloat(r5, this.guidePercent);
            goto L78
        L60:
            this.guideEnd = r11.getDimensionPixelOffset(r5, this.guideEnd);
            goto L78
        L61:
            this.guideBegin = r11.getDimensionPixelOffset(r5, this.guideBegin);
            goto L78
        L62:
            this.goneTopMargin = r11.getDimensionPixelSize(r5, this.goneTopMargin);
            goto L78
        L63:
            this.goneStartMargin = r11.getDimensionPixelSize(r5, this.goneStartMargin);
            goto L78
        L64:
            this.goneRightMargin = r11.getDimensionPixelSize(r5, this.goneRightMargin);
            goto L78
        L65:
            this.goneLeftMargin = r11.getDimensionPixelSize(r5, this.goneLeftMargin);
            goto L78
        L66:
            this.goneEndMargin = r11.getDimensionPixelSize(r5, this.goneEndMargin);
            goto L78
        L67:
            this.goneBottomMargin = r11.getDimensionPixelSize(r5, this.goneBottomMargin);
            goto L78
        L68:
            this.endToStart = ConstraintSet.access$100(r11, r5, this.endToStart);
            goto L78
        L69:
            this.endToEnd = ConstraintSet.access$100(r11, r5, this.endToEnd);
            goto L78
        L70:
            this.endMargin = r11.getDimensionPixelSize(r5, this.endMargin);
            goto L78
        L71:
            this.editorAbsoluteY = r11.getDimensionPixelOffset(r5, this.editorAbsoluteY);
            goto L78
        L72:
            this.editorAbsoluteX = r11.getDimensionPixelOffset(r5, this.editorAbsoluteX);
            goto L78
        L73:
            this.dimensionRatio = r11.getString(r5);
            goto L78
        L74:
            this.bottomToTop = ConstraintSet.access$100(r11, r5, this.bottomToTop);
            goto L78
        L75:
            this.bottomToBottom = ConstraintSet.access$100(r11, r5, this.bottomToBottom);
            goto L78
        L76:
            this.bottomMargin = r11.getDimensionPixelSize(r5, this.bottomMargin);
            goto L78
        L77:
            this.baselineToBaseline = ConstraintSet.access$100(r11, r5, this.baselineToBaseline);
            goto L78
        L79:
            r11.recycle();
        }
    }

    public static class Motion {
        private static final int ANIMATE_CIRCLE_ANGLE_TO = 6;
        private static final int ANIMATE_RELATIVE_TO = 5;
        private static final int INTERPOLATOR_REFERENCE_ID = -2;
        private static final int INTERPOLATOR_UNDEFINED = -3;
        private static final int MOTION_DRAW_PATH = 4;
        private static final int MOTION_STAGGER = 7;
        private static final int PATH_MOTION_ARC = 2;
        private static final int QUANTIZE_MOTION_INTERPOLATOR = 10;
        private static final int QUANTIZE_MOTION_PHASE = 9;
        private static final int QUANTIZE_MOTION_STEPS = 8;
        private static final int SPLINE_STRING = -1;
        private static final int TRANSITION_EASING = 3;
        private static final int TRANSITION_PATH_ROTATE = 1;
        private static SparseIntArray sMapToConstant;
        public int mAnimateCircleAngleTo;
        public int mAnimateRelativeTo;
        public boolean mApply;
        public int mDrawPath;
        public float mMotionStagger;
        public int mPathMotionArc;
        public float mPathRotate;
        public int mPolarRelativeTo;
        public int mQuantizeInterpolatorID;
        public String mQuantizeInterpolatorString;
        public int mQuantizeInterpolatorType;
        public float mQuantizeMotionPhase;
        public int mQuantizeMotionSteps;
        public String mTransitionEasing;

        static {
            SparseIntArray r3 = new SparseIntArray();
            sMapToConstant = r3;
            r3.append(R.styleable.Motion_motionPathRotate, 1);
            sMapToConstant.append(R.styleable.Motion_pathMotionArc, 2);
            sMapToConstant.append(R.styleable.Motion_transitionEasing, 3);
            sMapToConstant.append(R.styleable.Motion_drawPath, 4);
            sMapToConstant.append(R.styleable.Motion_animateRelativeTo, 5);
            sMapToConstant.append(R.styleable.Motion_animateCircleAngleTo, 6);
            sMapToConstant.append(R.styleable.Motion_motionStagger, 7);
            sMapToConstant.append(R.styleable.Motion_quantizeMotionSteps, 8);
            sMapToConstant.append(R.styleable.Motion_quantizeMotionPhase, 9);
            sMapToConstant.append(R.styleable.Motion_quantizeMotionInterpolator, 10);
        }

        public Motion() {
            this.mApply = false;
            this.mAnimateRelativeTo = -1;
            this.mAnimateCircleAngleTo = 0;
            this.mTransitionEasing = null;
            this.mPathMotionArc = -1;
            this.mDrawPath = 0;
            this.mMotionStagger = Float.NaN;
            this.mPolarRelativeTo = -1;
            this.mPathRotate = Float.NaN;
            this.mQuantizeMotionPhase = Float.NaN;
            this.mQuantizeMotionSteps = -1;
            this.mQuantizeInterpolatorString = null;
            this.mQuantizeInterpolatorType = -3;
            this.mQuantizeInterpolatorID = -1;
        }

        public void copyFrom(Motion r3) {
            this.mApply = r3.mApply;
            this.mAnimateRelativeTo = r3.mAnimateRelativeTo;
            this.mTransitionEasing = r3.mTransitionEasing;
            this.mPathMotionArc = r3.mPathMotionArc;
            this.mDrawPath = r3.mDrawPath;
            this.mPathRotate = r3.mPathRotate;
            this.mMotionStagger = r3.mMotionStagger;
            this.mPolarRelativeTo = r3.mPolarRelativeTo;
        }

        void fillFromAttributeList(Context r9, AttributeSet r10) {
            TypedArray r11 = r9.obtainStyledAttributes(r10, R.styleable.Motion);
            this.mApply = true;
            int r3 = r11.getIndexCount();
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L31;
            int r5 = r11.getIndex(r4);
            switch(sMapToConstant.get(r5)) {
                case 1: goto L29;
                case 2: goto L28;
                case 3: goto L25;
                case 4: goto L23;
                case 5: goto L22;
                case 6: goto L21;
                case 7: goto L20;
                case 8: goto L19;
                case 9: goto L18;
                case 10: goto L7;
                default: goto L30;
            };
        L7:
            int r6 = r11.peekValue(r5).type;
            if (r6 != 1) goto L12;
            int r7 = r11.getResourceId(r5, -1);
            this.mQuantizeInterpolatorID = r7;
            if (r7 == (-1)) goto L30;
            this.mQuantizeInterpolatorType = -2;
            goto L30
        L12:
            if (r6 != 3) goto L17;
            String r8 = r11.getString(r5);
            this.mQuantizeInterpolatorString = r8;
            if (r8.indexOf("/") <= 0) goto L16;
            this.mQuantizeInterpolatorID = r11.getResourceId(r5, -1);
            this.mQuantizeInterpolatorType = -2;
            goto L30
        L16:
            this.mQuantizeInterpolatorType = -1;
            goto L30
        L17:
            this.mQuantizeInterpolatorType = r11.getInteger(r5, this.mQuantizeInterpolatorID);
            goto L30
        L18:
            this.mQuantizeMotionPhase = r11.getFloat(r5, this.mQuantizeMotionPhase);
            goto L30
        L19:
            this.mQuantizeMotionSteps = r11.getInteger(r5, this.mQuantizeMotionSteps);
            goto L30
        L20:
            this.mMotionStagger = r11.getFloat(r5, this.mMotionStagger);
            goto L30
        L21:
            this.mAnimateCircleAngleTo = r11.getInteger(r5, this.mAnimateCircleAngleTo);
            goto L30
        L22:
            this.mAnimateRelativeTo = ConstraintSet.access$100(r11, r5, this.mAnimateRelativeTo);
            goto L30
        L23:
            this.mDrawPath = r11.getInt(r5, 0);
            goto L30
        L28:
            this.mPathMotionArc = r11.getInt(r5, this.mPathMotionArc);
            goto L30
        L29:
            this.mPathRotate = r11.getFloat(r5, this.mPathRotate);
            goto L30
        L25:
            if (r11.peekValue(r5).type != 3) goto L27;
            this.mTransitionEasing = r11.getString(r5);
            goto L30
        L27:
            this.mTransitionEasing = Easing.NAMED_EASING[r11.getInteger(r5, 0)];
        L30:
            r4 = r4 + 1;
            goto L3
        L31:
            r11.recycle();
        }
    }

    public static class PropertySet {
        public float alpha;
        public boolean mApply;
        public float mProgress;
        public int mVisibilityMode;
        public int visibility;

        public PropertySet() {
            this.mApply = false;
            this.visibility = 0;
            this.mVisibilityMode = 0;
            this.alpha = 1.0f;
            this.mProgress = Float.NaN;
        }

        public void copyFrom(PropertySet r3) {
            this.mApply = r3.mApply;
            this.visibility = r3.visibility;
            this.alpha = r3.alpha;
            this.mProgress = r3.mProgress;
            this.mVisibilityMode = r3.mVisibilityMode;
        }

        void fillFromAttributeList(Context r4, AttributeSet r5) {
            TypedArray r6 = r4.obtainStyledAttributes(r5, R.styleable.PropertySet);
            this.mApply = true;
            int r7 = r6.getIndexCount();
            int r3 = 0;
        L3:
            if (r3 >= r7) goto L17;
            int r8 = r6.getIndex(r3);
            if (r8 != R.styleable.PropertySet_android_alpha) goto L8;
            this.alpha = r6.getFloat(r8, this.alpha);
        L16:
            r3 = r3 + 1;
            goto L3
        L8:
            if (r8 != R.styleable.PropertySet_android_visibility) goto L11;
            this.visibility = r6.getInt(r8, this.visibility);
            this.visibility = ConstraintSet.access$200()[this.visibility];
            goto L16
        L11:
            if (r8 != R.styleable.PropertySet_visibilityMode) goto L14;
            this.mVisibilityMode = r6.getInt(r8, this.mVisibilityMode);
            goto L16
        L14:
            if (r8 != R.styleable.PropertySet_motionProgress) goto L16;
            this.mProgress = r6.getFloat(r8, this.mProgress);
            goto L16
        L17:
            r6.recycle();
        }
    }

    public static class Transform {
        private static final int ELEVATION = 11;
        private static final int ROTATION = 1;
        private static final int ROTATION_X = 2;
        private static final int ROTATION_Y = 3;
        private static final int SCALE_X = 4;
        private static final int SCALE_Y = 5;
        private static final int TRANSFORM_PIVOT_TARGET = 12;
        private static final int TRANSFORM_PIVOT_X = 6;
        private static final int TRANSFORM_PIVOT_Y = 7;
        private static final int TRANSLATION_X = 8;
        private static final int TRANSLATION_Y = 9;
        private static final int TRANSLATION_Z = 10;
        private static SparseIntArray sMapToConstant;
        public boolean applyElevation;
        public float elevation;
        public boolean mApply;
        public float rotation;
        public float rotationX;
        public float rotationY;
        public float scaleX;
        public float scaleY;
        public int transformPivotTarget;
        public float transformPivotX;
        public float transformPivotY;
        public float translationX;
        public float translationY;
        public float translationZ;

        static {
            SparseIntArray r3 = new SparseIntArray();
            sMapToConstant = r3;
            r3.append(R.styleable.Transform_android_rotation, 1);
            sMapToConstant.append(R.styleable.Transform_android_rotationX, 2);
            sMapToConstant.append(R.styleable.Transform_android_rotationY, 3);
            sMapToConstant.append(R.styleable.Transform_android_scaleX, 4);
            sMapToConstant.append(R.styleable.Transform_android_scaleY, 5);
            sMapToConstant.append(R.styleable.Transform_android_transformPivotX, 6);
            sMapToConstant.append(R.styleable.Transform_android_transformPivotY, 7);
            sMapToConstant.append(R.styleable.Transform_android_translationX, 8);
            sMapToConstant.append(R.styleable.Transform_android_translationY, 9);
            sMapToConstant.append(R.styleable.Transform_android_translationZ, 10);
            sMapToConstant.append(R.styleable.Transform_android_elevation, 11);
            sMapToConstant.append(R.styleable.Transform_transformPivotTarget, 12);
        }

        public Transform() {
            this.mApply = false;
            this.rotation = 0.0f;
            this.rotationX = 0.0f;
            this.rotationY = 0.0f;
            this.scaleX = 1.0f;
            this.scaleY = 1.0f;
            this.transformPivotX = Float.NaN;
            this.transformPivotY = Float.NaN;
            this.transformPivotTarget = -1;
            this.translationX = 0.0f;
            this.translationY = 0.0f;
            this.translationZ = 0.0f;
            this.applyElevation = false;
            this.elevation = 0.0f;
        }

        public void copyFrom(Transform r3) {
            this.mApply = r3.mApply;
            this.rotation = r3.rotation;
            this.rotationX = r3.rotationX;
            this.rotationY = r3.rotationY;
            this.scaleX = r3.scaleX;
            this.scaleY = r3.scaleY;
            this.transformPivotX = r3.transformPivotX;
            this.transformPivotY = r3.transformPivotY;
            this.transformPivotTarget = r3.transformPivotTarget;
            this.translationX = r3.translationX;
            this.translationY = r3.translationY;
            this.translationZ = r3.translationZ;
            this.applyElevation = r3.applyElevation;
            this.elevation = r3.elevation;
        }

        void fillFromAttributeList(Context r5, AttributeSet r6) {
            TypedArray r7 = r5.obtainStyledAttributes(r6, R.styleable.Transform);
            this.mApply = true;
            int r3 = r7.getIndexCount();
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L20;
            int r8 = r7.getIndex(r4);
            switch(sMapToConstant.get(r8)) {
                case 1: goto L18;
                case 2: goto L17;
                case 3: goto L16;
                case 4: goto L15;
                case 5: goto L14;
                case 6: goto L13;
                case 7: goto L12;
                case 8: goto L11;
                case 9: goto L10;
                case 10: goto L9;
                case 11: goto L8;
                case 12: goto L7;
                default: goto L19;
            };
        L7:
            this.transformPivotTarget = ConstraintSet.access$100(r7, r8, this.transformPivotTarget);
            goto L19
        L8:
            this.applyElevation = true;
            this.elevation = r7.getDimension(r8, this.elevation);
            goto L19
        L9:
            this.translationZ = r7.getDimension(r8, this.translationZ);
            goto L19
        L10:
            this.translationY = r7.getDimension(r8, this.translationY);
            goto L19
        L11:
            this.translationX = r7.getDimension(r8, this.translationX);
            goto L19
        L12:
            this.transformPivotY = r7.getDimension(r8, this.transformPivotY);
            goto L19
        L13:
            this.transformPivotX = r7.getDimension(r8, this.transformPivotX);
            goto L19
        L14:
            this.scaleY = r7.getFloat(r8, this.scaleY);
            goto L19
        L15:
            this.scaleX = r7.getFloat(r8, this.scaleX);
            goto L19
        L16:
            this.rotationY = r7.getFloat(r8, this.rotationY);
            goto L19
        L17:
            this.rotationX = r7.getFloat(r8, this.rotationX);
            goto L19
        L18:
            this.rotation = r7.getFloat(r8, this.rotation);
        L19:
            r4 = r4 + 1;
            goto L3
        L20:
            r7.recycle();
        }
    }

    class WriteJsonEngine {
        private static final String SPACE = "       ";
        final String mBASELINE;
        final String mBOTTOM;
        Context mContext;
        final String mEND;
        int mFlags;
        HashMap<Integer, String> mIdMap;
        final String mLEFT;
        ConstraintLayout mLayout;
        final String mRIGHT;
        final String mSTART;
        final String mTOP;
        int mUnknownCount;
        Writer mWriter;
        final /* synthetic */ ConstraintSet this$0;

        WriteJsonEngine(ConstraintSet r3, Writer r4, ConstraintLayout r5, int r6) throws IOException {
            this.this$0 = r3;
            this.mUnknownCount = 0;
            this.mLEFT = "'left'";
            this.mRIGHT = "'right'";
            this.mBASELINE = "'baseline'";
            this.mBOTTOM = "'bottom'";
            this.mTOP = "'top'";
            this.mSTART = "'start'";
            this.mEND = "'end'";
            this.mIdMap = new HashMap();
            this.mWriter = r4;
            this.mLayout = r5;
            this.mContext = r5.getContext();
            this.mFlags = r6;
        }

        private void writeDimension(String r4, int r5, int r6, float r7, int r8, int r9, boolean r10) throws IOException {
            if (r5 != 0) goto L27;
            if (r9 != (-1)) goto L16;
            if (r8 != (-1)) goto L16;
            if (r6 == 1) goto L13;
            if (r6 != 2) goto L35;
            this.mWriter.write(SPACE + r4 + ": '" + r7 + "%',\n");
            return;
        L35:
            return;
        L13:
            this.mWriter.write(SPACE + r4 + ": '???????????',\n");
            return;
        L16:
            if (r6 == 0) goto L24;
            if (r6 == 1) goto L22;
            if (r6 == 2) goto L20;
            return;
        L20:
            this.mWriter.write(SPACE + r4 + ": {'" + r7 + "'% ," + r8 + ", " + r9 + "}\n");
            return;
        L22:
            this.mWriter.write(SPACE + r4 + ": {'wrap' ," + r8 + ", " + r9 + "}\n");
            return;
        L24:
            this.mWriter.write(SPACE + r4 + ": {'spread' ," + r8 + ", " + r9 + "}\n");
            return;
        L27:
            if (r5 != (-2)) goto L30;
            this.mWriter.write(SPACE + r4 + ": 'wrap'\n");
            return;
        L30:
            if (r5 != (-1)) goto L33;
            this.mWriter.write(SPACE + r4 + ": 'parent'\n");
            return;
        L33:
            this.mWriter.write(SPACE + r4 + ": " + r5 + ",\n");
        }

        private void writeGuideline(int r3, int r4, int r5, float r6) throws IOException {
            writeVariable("'orientation'", r3);
            writeVariable("'guideBegin'", r4);
            writeVariable("'guideEnd'", r5);
            writeVariable("'guidePercent'", r6);
        }

        String getName(int r4) {
            if (this.mIdMap.containsKey(Integer.valueOf(r4)) == true) goto L5;
            if (r4 != 0) goto L9;
            return "'parent'";
        L9:
            String r3 = lookup(r4);
            this.mIdMap.put(Integer.valueOf(r4), r3);
            return "'" + r3 + "'";
        L5:
            return "'" + this.mIdMap.get(Integer.valueOf(r4)) + "'";
        }

        String lookup(int r3) {
            if (r3 != (-1)) goto L5;
            StringBuilder r4 = new StringBuilder();     // Catch: Exception -> L8
            r4.append("unknown");     // Catch: Exception -> L8
            int r5 = this.mUnknownCount + 1;     // Catch: Exception -> L8
            this.mUnknownCount = r5;     // Catch: Exception -> L8
            r4.append(r5);     // Catch: Exception -> L8
            return r4.toString();
        L5:
            return this.mContext.getResources().getResourceEntryName(r3);
        L8:
            StringBuilder r6 = new StringBuilder();
            r6.append("unknown");
            int r7 = this.mUnknownCount + 1;
            this.mUnknownCount = r7;
            r6.append(r7);
            return r6.toString();
        }

        void writeCircle(int r3, float r4, int r5) throws IOException {
            if (r3 != (-1)) goto L5;
            return;
        L5:
            this.mWriter.write("       circle");
            this.mWriter.write(":[");
            this.mWriter.write(getName(r3));
            this.mWriter.write(", " + r4);
            this.mWriter.write(r5 + "]");
        }

        void writeConstraint(String r3, int r4, String r5, int r6, int r7) throws IOException {
            if (r4 != (-1)) goto L5;
            return;
        L5:
            this.mWriter.write(SPACE + r3);
            this.mWriter.write(":[");
            this.mWriter.write(getName(r4));
            this.mWriter.write(" , ");
            this.mWriter.write(r5);
            if (r6 == 0) goto L8;
            this.mWriter.write(" , " + r6);
        L8:
            this.mWriter.write("],\n");
        }

        void writeLayout() throws IOException {
            this.mWriter.write("\n'ConstraintSet':{\n");
            Iterator r8 = ConstraintSet.access$1300(this.this$0).keySet().iterator();
        L4:
            if (r8.hasNext() == false) goto L9;
            Integer r3 = (Integer) r8.next();
            Constraint r4 = (Constraint) ConstraintSet.access$1300(this.this$0).get(r3);
            String r5 = getName(r3.intValue());
            this.mWriter.write(r5 + ":{\n");
            Layout r10 = r4.layout;
            writeDimension("height", r10.mHeight, r10.heightDefault, r10.heightPercent, r10.heightMin, r10.heightMax, r10.constrainedHeight);
            writeDimension("width", r10.mWidth, r10.widthDefault, r10.widthPercent, r10.widthMin, r10.widthMax, r10.constrainedWidth);
            writeConstraint("'left'", r10.leftToLeft, "'left'", r10.leftMargin, r10.goneLeftMargin);
            writeConstraint("'left'", r10.leftToRight, "'right'", r10.leftMargin, r10.goneLeftMargin);
            writeConstraint("'right'", r10.rightToLeft, "'left'", r10.rightMargin, r10.goneRightMargin);
            writeConstraint("'right'", r10.rightToRight, "'right'", r10.rightMargin, r10.goneRightMargin);
            writeConstraint("'baseline'", r10.baselineToBaseline, "'baseline'", -1, r10.goneBaselineMargin);
            writeConstraint("'baseline'", r10.baselineToTop, "'top'", -1, r10.goneBaselineMargin);
            writeConstraint("'baseline'", r10.baselineToBottom, "'bottom'", -1, r10.goneBaselineMargin);
            writeConstraint("'top'", r10.topToBottom, "'bottom'", r10.topMargin, r10.goneTopMargin);
            writeConstraint("'top'", r10.topToTop, "'top'", r10.topMargin, r10.goneTopMargin);
            writeConstraint("'bottom'", r10.bottomToBottom, "'bottom'", r10.bottomMargin, r10.goneBottomMargin);
            writeConstraint("'bottom'", r10.bottomToTop, "'top'", r10.bottomMargin, r10.goneBottomMargin);
            writeConstraint("'start'", r10.startToStart, "'start'", r10.startMargin, r10.goneStartMargin);
            writeConstraint("'start'", r10.startToEnd, "'end'", r10.startMargin, r10.goneStartMargin);
            writeConstraint("'end'", r10.endToStart, "'start'", r10.endMargin, r10.goneEndMargin);
            writeConstraint("'end'", r10.endToEnd, "'end'", r10.endMargin, r10.goneEndMargin);
            writeVariable("'horizontalBias'", r10.horizontalBias, 0.5f);
            writeVariable("'verticalBias'", r10.verticalBias, 0.5f);
            writeCircle(r10.circleConstraint, r10.circleAngle, r10.circleRadius);
            writeGuideline(r10.orientation, r10.guideBegin, r10.guideEnd, r10.guidePercent);
            writeVariable("'dimensionRatio'", r10.dimensionRatio);
            writeVariable("'barrierMargin'", r10.mBarrierMargin);
            writeVariable("'type'", r10.mHelperType);
            writeVariable("'ReferenceId'", r10.mReferenceIdString);
            writeVariable("'mBarrierAllowsGoneWidgets'", r10.mBarrierAllowsGoneWidgets, true);
            writeVariable("'WrapBehavior'", r10.mWrapBehavior);
            writeVariable("'verticalWeight'", r10.verticalWeight);
            writeVariable("'horizontalWeight'", r10.horizontalWeight);
            writeVariable("'horizontalChainStyle'", r10.horizontalChainStyle);
            writeVariable("'verticalChainStyle'", r10.verticalChainStyle);
            writeVariable("'barrierDirection'", r10.mBarrierDirection);
            int[] r6 = r10.mReferenceIds;
            if (r6 == null) goto L8;
            writeVariable("'ReferenceIds'", r6);
        L8:
            this.mWriter.write("}\n");
            goto L4
        L9:
            this.mWriter.write("}\n");
        }

        void writeVariable(String r4, int r5) throws IOException {
            if (r5 != 0) goto L4;
            return;
        L4:
            if (r5 == (-1)) goto L9;
            this.mWriter.write(SPACE + r4);
            this.mWriter.write(":");
            this.mWriter.write(", " + r5);
            this.mWriter.write("\n");
            return;
        }

        void writeVariable(String r4, float r5) throws IOException {
            if (r5 != (-1.0f)) goto L5;
            return;
        L5:
            this.mWriter.write(SPACE + r4);
            this.mWriter.write(": " + r5);
            this.mWriter.write(",\n");
        }

        void writeVariable(String r3, float r4, float r5) throws IOException {
            if (r4 != r5) goto L5;
            return;
        L5:
            this.mWriter.write(SPACE + r3);
            this.mWriter.write(": " + r4);
            this.mWriter.write(",\n");
        }

        void writeVariable(String r4, boolean r5) throws IOException {
            if (r5 == true) goto L4;
            return;
        L4:
            this.mWriter.write(SPACE + r4);
            this.mWriter.write(": " + r5);
            this.mWriter.write(",\n");
        }

        void writeVariable(String r3, boolean r4, boolean r5) throws IOException {
            if (r4 != r5) goto L4;
            return;
        L4:
            this.mWriter.write(SPACE + r3);
            this.mWriter.write(": " + r4);
            this.mWriter.write(",\n");
        }

        void writeVariable(String r4, int[] r5) throws IOException {
            if (r5 != null) goto L4;
            return;
        L4:
            this.mWriter.write(SPACE + r4);
            this.mWriter.write(": ");
            int r6 = 0;
        L6:
            if (r6 >= r5.length) goto L12;
            Writer r3 = this.mWriter;
            StringBuilder r7 = new StringBuilder();
            if (r6 != 0) goto L10;
            String r8 = "[";
        L11:
            r7.append(r8);
            r7.append(getName(r5[r6]));
            r3.write(r7.toString());
            r6 = r6 + 1;
            goto L6
        L10:
            r8 = ", ";
            goto L11
        L12:
            this.mWriter.write("],\n");
        }

        void writeVariable(String r4, String r5) throws IOException {
            if (r5 != null) goto L4;
            return;
        L4:
            this.mWriter.write(SPACE + r4);
            this.mWriter.write(":");
            this.mWriter.write(", " + r5);
            this.mWriter.write("\n");
        }
    }

    class WriteXmlEngine {
        private static final String SPACE = "\n       ";
        final String mBASELINE;
        final String mBOTTOM;
        Context mContext;
        final String mEND;
        int mFlags;
        HashMap<Integer, String> mIdMap;
        final String mLEFT;
        ConstraintLayout mLayout;
        final String mRIGHT;
        final String mSTART;
        final String mTOP;
        int mUnknownCount;
        Writer mWriter;
        final /* synthetic */ ConstraintSet this$0;

        WriteXmlEngine(ConstraintSet r3, Writer r4, ConstraintLayout r5, int r6) throws IOException {
            this.this$0 = r3;
            this.mUnknownCount = 0;
            this.mLEFT = "'left'";
            this.mRIGHT = "'right'";
            this.mBASELINE = "'baseline'";
            this.mBOTTOM = "'bottom'";
            this.mTOP = "'top'";
            this.mSTART = "'start'";
            this.mEND = "'end'";
            this.mIdMap = new HashMap();
            this.mWriter = r4;
            this.mLayout = r5;
            this.mContext = r5.getContext();
            this.mFlags = r6;
        }

        private void writeBaseDimension(String r3, int r4, int r5) throws IOException {
            if (r4 != r5) goto L4;
            return;
        L4:
            if (r4 != (-2)) goto L8;
            this.mWriter.write(SPACE + r3 + "=\"wrap_content\"");
            return;
        L8:
            if (r4 != (-1)) goto L11;
            this.mWriter.write(SPACE + r3 + "=\"match_parent\"");
            return;
        L11:
            this.mWriter.write(SPACE + r3 + "=\"" + r4 + "dp\"");
        }

        private void writeBoolen(String r3, boolean r4, boolean r5) throws IOException {
            if (r4 == r5) goto L5;
            this.mWriter.write(SPACE + r3 + "=\"" + r4 + "dp\"");
            return;
        }

        private void writeDimension(String r3, int r4, int r5) throws IOException {
            if (r4 == r5) goto L5;
            this.mWriter.write(SPACE + r3 + "=\"" + r4 + "dp\"");
            return;
        }

        private void writeEnum(String r3, int r4, String[] r5, int r6) throws IOException {
            if (r4 == r6) goto L5;
            this.mWriter.write(SPACE + r3 + "=\"" + r5[r4] + "\"");
            return;
        }

        String getName(int r5) {
            if (this.mIdMap.containsKey(Integer.valueOf(r5)) == true) goto L5;
            if (r5 != 0) goto L9;
            return ConstraintSet.KEY_PERCENT_PARENT;
        L9:
            String r3 = lookup(r5);
            this.mIdMap.put(Integer.valueOf(r5), r3);
            return "@+id/" + r3 + "";
        L5:
            return "@+id/" + this.mIdMap.get(Integer.valueOf(r5)) + "";
        }

        String lookup(int r3) {
            if (r3 != (-1)) goto L5;
            StringBuilder r4 = new StringBuilder();     // Catch: Exception -> L8
            r4.append("unknown");     // Catch: Exception -> L8
            int r5 = this.mUnknownCount + 1;     // Catch: Exception -> L8
            this.mUnknownCount = r5;     // Catch: Exception -> L8
            r4.append(r5);     // Catch: Exception -> L8
            return r4.toString();
        L5:
            return this.mContext.getResources().getResourceEntryName(r3);
        L8:
            StringBuilder r6 = new StringBuilder();
            r6.append("unknown");
            int r7 = this.mUnknownCount + 1;
            this.mUnknownCount = r7;
            r6.append(r7);
            return r6.toString();
        }

        void writeCircle(int r3, float r4, int r5) throws IOException {
            if (r3 != (-1)) goto L5;
            return;
        L5:
            this.mWriter.write(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
            this.mWriter.write(":[");
            this.mWriter.write(getName(r3));
            this.mWriter.write(", " + r4);
            this.mWriter.write(r5 + "]");
        }

        void writeConstraint(String r3, int r4, String r5, int r6, int r7) throws IOException {
            if (r4 != (-1)) goto L5;
            return;
        L5:
            this.mWriter.write(SPACE + r3);
            this.mWriter.write(":[");
            this.mWriter.write(getName(r4));
            this.mWriter.write(" , ");
            this.mWriter.write(r5);
            if (r6 == 0) goto L8;
            this.mWriter.write(" , " + r6);
        L8:
            this.mWriter.write("],\n");
        }

        void writeLayout() throws IOException {
            this.mWriter.write("\n<ConstraintSet>\n");
            Iterator r3 = ConstraintSet.access$1300(this.this$0).keySet().iterator();
        L4:
            if (r3.hasNext() == false) goto L9;
            Integer r4 = (Integer) r3.next();
            Constraint r5 = (Constraint) ConstraintSet.access$1300(this.this$0).get(r4);
            String r6 = getName(r4.intValue());
            this.mWriter.write("  <Constraint");
            this.mWriter.write("\n       android:id=\"" + r6 + "\"");
            Layout r7 = r5.layout;
            writeBaseDimension("android:layout_width", r7.mWidth, -5);
            writeBaseDimension("android:layout_height", r7.mHeight, -5);
            writeVariable("app:layout_constraintGuide_begin", (float) r7.guideBegin, -1.0f);
            writeVariable("app:layout_constraintGuide_end", r7.guideEnd, -1.0f);
            writeVariable("app:layout_constraintGuide_percent", r7.guidePercent, -1.0f);
            writeVariable("app:layout_constraintHorizontal_bias", r7.horizontalBias, 0.5f);
            writeVariable("app:layout_constraintVertical_bias", r7.verticalBias, 0.5f);
            writeVariable("app:layout_constraintDimensionRatio", r7.dimensionRatio, null);
            writeXmlConstraint("app:layout_constraintCircle", r7.circleConstraint);
            writeVariable("app:layout_constraintCircleRadius", r7.circleRadius, 0.0f);
            writeVariable("app:layout_constraintCircleAngle", r7.circleAngle, 0.0f);
            writeVariable("android:orientation", r7.orientation, -1.0f);
            writeVariable("app:layout_constraintVertical_weight", r7.verticalWeight, -1.0f);
            writeVariable("app:layout_constraintHorizontal_weight", r7.horizontalWeight, -1.0f);
            writeVariable("app:layout_constraintHorizontal_chainStyle", r7.horizontalChainStyle, 0.0f);
            writeVariable("app:layout_constraintVertical_chainStyle", r7.verticalChainStyle, 0.0f);
            writeVariable("app:barrierDirection", r7.mBarrierDirection, -1.0f);
            writeVariable("app:barrierMargin", r7.mBarrierMargin, 0.0f);
            writeDimension("app:layout_marginLeft", r7.leftMargin, 0);
            writeDimension("app:layout_goneMarginLeft", r7.goneLeftMargin, Integer.MIN_VALUE);
            writeDimension("app:layout_marginRight", r7.rightMargin, 0);
            writeDimension("app:layout_goneMarginRight", r7.goneRightMargin, Integer.MIN_VALUE);
            writeDimension("app:layout_marginStart", r7.startMargin, 0);
            writeDimension("app:layout_goneMarginStart", r7.goneStartMargin, Integer.MIN_VALUE);
            writeDimension("app:layout_marginEnd", r7.endMargin, 0);
            writeDimension("app:layout_goneMarginEnd", r7.goneEndMargin, Integer.MIN_VALUE);
            writeDimension("app:layout_marginTop", r7.topMargin, 0);
            writeDimension("app:layout_goneMarginTop", r7.goneTopMargin, Integer.MIN_VALUE);
            writeDimension("app:layout_marginBottom", r7.bottomMargin, 0);
            writeDimension("app:layout_goneMarginBottom", r7.goneBottomMargin, Integer.MIN_VALUE);
            writeDimension("app:goneBaselineMargin", r7.goneBaselineMargin, Integer.MIN_VALUE);
            writeDimension("app:baselineMargin", r7.baselineMargin, 0);
            writeBoolen("app:layout_constrainedWidth", r7.constrainedWidth, false);
            writeBoolen("app:layout_constrainedHeight", r7.constrainedHeight, false);
            writeBoolen("app:barrierAllowsGoneWidgets", r7.mBarrierAllowsGoneWidgets, true);
            writeVariable("app:layout_wrapBehaviorInParent", r7.mWrapBehavior, 0.0f);
            writeXmlConstraint("app:baselineToBaseline", r7.baselineToBaseline);
            writeXmlConstraint("app:baselineToBottom", r7.baselineToBottom);
            writeXmlConstraint("app:baselineToTop", r7.baselineToTop);
            writeXmlConstraint("app:layout_constraintBottom_toBottomOf", r7.bottomToBottom);
            writeXmlConstraint("app:layout_constraintBottom_toTopOf", r7.bottomToTop);
            writeXmlConstraint("app:layout_constraintEnd_toEndOf", r7.endToEnd);
            writeXmlConstraint("app:layout_constraintEnd_toStartOf", r7.endToStart);
            writeXmlConstraint("app:layout_constraintLeft_toLeftOf", r7.leftToLeft);
            writeXmlConstraint("app:layout_constraintLeft_toRightOf", r7.leftToRight);
            writeXmlConstraint("app:layout_constraintRight_toLeftOf", r7.rightToLeft);
            writeXmlConstraint("app:layout_constraintRight_toRightOf", r7.rightToRight);
            writeXmlConstraint("app:layout_constraintStart_toEndOf", r7.startToEnd);
            writeXmlConstraint("app:layout_constraintStart_toStartOf", r7.startToStart);
            writeXmlConstraint("app:layout_constraintTop_toBottomOf", r7.topToBottom);
            writeXmlConstraint("app:layout_constraintTop_toTopOf", r7.topToTop);
            String[] r8 = {"spread", "wrap", "percent"};
            writeEnum("app:layout_constraintHeight_default", r7.heightDefault, r8, 0);
            writeVariable("app:layout_constraintHeight_percent", r7.heightPercent, 1.0f);
            writeDimension("app:layout_constraintHeight_min", r7.heightMin, 0);
            writeDimension("app:layout_constraintHeight_max", r7.heightMax, 0);
            writeBoolen("android:layout_constrainedHeight", r7.constrainedHeight, false);
            writeEnum("app:layout_constraintWidth_default", r7.widthDefault, r8, 0);
            writeVariable("app:layout_constraintWidth_percent", r7.widthPercent, 1.0f);
            writeDimension("app:layout_constraintWidth_min", r7.widthMin, 0);
            writeDimension("app:layout_constraintWidth_max", r7.widthMax, 0);
            writeBoolen("android:layout_constrainedWidth", r7.constrainedWidth, false);
            writeVariable("app:layout_constraintVertical_weight", r7.verticalWeight, -1.0f);
            writeVariable("app:layout_constraintHorizontal_weight", r7.horizontalWeight, -1.0f);
            writeVariable("app:layout_constraintHorizontal_chainStyle", r7.horizontalChainStyle);
            writeVariable("app:layout_constraintVertical_chainStyle", r7.verticalChainStyle);
            writeEnum("app:barrierDirection", r7.mBarrierDirection, new String[]{"left", "right", ViewHierarchyConstants.DIMENSION_TOP_KEY, "bottom", "start", "end"}, -1);
            writeVariable("app:layout_constraintTag", r7.mConstraintTag, null);
            int[] r9 = r7.mReferenceIds;
            if (r9 == null) goto L8;
            writeVariable("'ReferenceIds'", r9);
        L8:
            this.mWriter.write(" />\n");
            goto L4
        L9:
            this.mWriter.write("</ConstraintSet>\n");
        }

        void writeVariable(String r4, int r5) throws IOException {
            if (r5 != 0) goto L4;
            return;
        L4:
            if (r5 == (-1)) goto L9;
            this.mWriter.write(SPACE + r4 + "=\"" + r5 + "\"\n");
            return;
        }

        void writeXmlConstraint(String r4, int r5) throws IOException {
            if (r5 != (-1)) goto L5;
            return;
        L5:
            this.mWriter.write(SPACE + r4);
            this.mWriter.write("=\"" + getName(r5) + "\"");
        }

        void writeVariable(String r3, float r4, float r5) throws IOException {
            if (r4 != r5) goto L5;
            return;
        L5:
            this.mWriter.write(SPACE + r3);
            this.mWriter.write("=\"" + r4 + "\"");
        }

        void writeVariable(String r3, String r4, String r5) throws IOException {
            if (r4 != null) goto L4;
            return;
        L4:
            if (r4.equals(r5) == true) goto L9;
            this.mWriter.write(SPACE + r3);
            this.mWriter.write("=\"" + r4 + "\"");
            return;
        }

        void writeVariable(String r4, int[] r5) throws IOException {
            if (r5 != null) goto L4;
            return;
        L4:
            this.mWriter.write(SPACE + r4);
            this.mWriter.write(":");
            int r6 = 0;
        L6:
            if (r6 >= r5.length) goto L12;
            Writer r3 = this.mWriter;
            StringBuilder r7 = new StringBuilder();
            if (r6 != 0) goto L10;
            String r8 = "[";
        L11:
            r7.append(r8);
            r7.append(getName(r5[r6]));
            r3.write(r7.toString());
            r6 = r6 + 1;
            goto L6
        L10:
            r8 = ", ";
            goto L11
        L12:
            this.mWriter.write("],\n");
        }

        void writeVariable(String r3, String r4) throws IOException {
            if (r4 != null) goto L4;
            return;
        L4:
            this.mWriter.write(r3);
            this.mWriter.write(":");
            this.mWriter.write(", " + r4);
            this.mWriter.write("\n");
        }
    }

    static {
        VISIBILITY_FLAGS = new int[]{0, 4, 8};
        sMapToConstant = new SparseIntArray();
        sOverrideMapToConstant = new SparseIntArray();
        sMapToConstant.append(R.styleable.Constraint_layout_constraintLeft_toLeftOf, 25);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintLeft_toRightOf, 26);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintRight_toLeftOf, 29);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintRight_toRightOf, 30);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintTop_toTopOf, 36);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintTop_toBottomOf, 35);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintBottom_toTopOf, 4);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintBottom_toBottomOf, 3);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintBaseline_toTopOf, 91);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintBaseline_toBottomOf, 92);
        sMapToConstant.append(R.styleable.Constraint_layout_editor_absoluteX, 6);
        sMapToConstant.append(R.styleable.Constraint_layout_editor_absoluteY, 7);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintGuide_begin, 17);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintGuide_end, 18);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintGuide_percent, 19);
        sMapToConstant.append(R.styleable.Constraint_guidelineUseRtl, 99);
        sMapToConstant.append(R.styleable.Constraint_android_orientation, 27);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintStart_toEndOf, 32);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintStart_toStartOf, 33);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintEnd_toStartOf, 10);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintEnd_toEndOf, 9);
        sMapToConstant.append(R.styleable.Constraint_layout_goneMarginLeft, 13);
        sMapToConstant.append(R.styleable.Constraint_layout_goneMarginTop, 16);
        sMapToConstant.append(R.styleable.Constraint_layout_goneMarginRight, 14);
        sMapToConstant.append(R.styleable.Constraint_layout_goneMarginBottom, 11);
        sMapToConstant.append(R.styleable.Constraint_layout_goneMarginStart, 15);
        sMapToConstant.append(R.styleable.Constraint_layout_goneMarginEnd, 12);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintVertical_weight, 40);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintHorizontal_weight, 39);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintHorizontal_chainStyle, 41);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintVertical_chainStyle, 42);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintHorizontal_bias, 20);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintVertical_bias, 37);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintDimensionRatio, 5);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintLeft_creator, 87);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintTop_creator, 87);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintRight_creator, 87);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintBottom_creator, 87);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintBaseline_creator, 87);
        sMapToConstant.append(R.styleable.Constraint_android_layout_marginLeft, 24);
        sMapToConstant.append(R.styleable.Constraint_android_layout_marginRight, 28);
        sMapToConstant.append(R.styleable.Constraint_android_layout_marginStart, 31);
        sMapToConstant.append(R.styleable.Constraint_android_layout_marginEnd, 8);
        sMapToConstant.append(R.styleable.Constraint_android_layout_marginTop, 34);
        sMapToConstant.append(R.styleable.Constraint_android_layout_marginBottom, 2);
        sMapToConstant.append(R.styleable.Constraint_android_layout_width, 23);
        sMapToConstant.append(R.styleable.Constraint_android_layout_height, 21);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintWidth, 95);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintHeight, 96);
        sMapToConstant.append(R.styleable.Constraint_android_visibility, 22);
        sMapToConstant.append(R.styleable.Constraint_android_alpha, 43);
        sMapToConstant.append(R.styleable.Constraint_android_elevation, 44);
        sMapToConstant.append(R.styleable.Constraint_android_rotationX, 45);
        sMapToConstant.append(R.styleable.Constraint_android_rotationY, 46);
        sMapToConstant.append(R.styleable.Constraint_android_rotation, 60);
        sMapToConstant.append(R.styleable.Constraint_android_scaleX, 47);
        sMapToConstant.append(R.styleable.Constraint_android_scaleY, 48);
        sMapToConstant.append(R.styleable.Constraint_android_transformPivotX, 49);
        sMapToConstant.append(R.styleable.Constraint_android_transformPivotY, 50);
        sMapToConstant.append(R.styleable.Constraint_android_translationX, 51);
        sMapToConstant.append(R.styleable.Constraint_android_translationY, 52);
        sMapToConstant.append(R.styleable.Constraint_android_translationZ, 53);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintWidth_default, 54);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintHeight_default, 55);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintWidth_max, 56);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintHeight_max, 57);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintWidth_min, 58);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintHeight_min, 59);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintCircle, 61);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintCircleRadius, 62);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintCircleAngle, 63);
        sMapToConstant.append(R.styleable.Constraint_animateRelativeTo, 64);
        sMapToConstant.append(R.styleable.Constraint_transitionEasing, 65);
        sMapToConstant.append(R.styleable.Constraint_drawPath, 66);
        sMapToConstant.append(R.styleable.Constraint_transitionPathRotate, 67);
        sMapToConstant.append(R.styleable.Constraint_motionStagger, 79);
        sMapToConstant.append(R.styleable.Constraint_android_id, 38);
        sMapToConstant.append(R.styleable.Constraint_motionProgress, 68);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintWidth_percent, 69);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintHeight_percent, 70);
        sMapToConstant.append(R.styleable.Constraint_layout_wrapBehaviorInParent, 97);
        sMapToConstant.append(R.styleable.Constraint_chainUseRtl, 71);
        sMapToConstant.append(R.styleable.Constraint_barrierDirection, 72);
        sMapToConstant.append(R.styleable.Constraint_barrierMargin, 73);
        sMapToConstant.append(R.styleable.Constraint_constraint_referenced_ids, 74);
        sMapToConstant.append(R.styleable.Constraint_barrierAllowsGoneWidgets, 75);
        sMapToConstant.append(R.styleable.Constraint_pathMotionArc, 76);
        sMapToConstant.append(R.styleable.Constraint_layout_constraintTag, 77);
        sMapToConstant.append(R.styleable.Constraint_visibilityMode, 78);
        sMapToConstant.append(R.styleable.Constraint_layout_constrainedWidth, 80);
        sMapToConstant.append(R.styleable.Constraint_layout_constrainedHeight, 81);
        sMapToConstant.append(R.styleable.Constraint_polarRelativeTo, 82);
        sMapToConstant.append(R.styleable.Constraint_transformPivotTarget, 83);
        sMapToConstant.append(R.styleable.Constraint_quantizeMotionSteps, 84);
        sMapToConstant.append(R.styleable.Constraint_quantizeMotionPhase, 85);
        sMapToConstant.append(R.styleable.Constraint_quantizeMotionInterpolator, 86);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_editor_absoluteY, 6);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_editor_absoluteY, 7);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_orientation, 27);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_goneMarginLeft, 13);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_goneMarginTop, 16);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_goneMarginRight, 14);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_goneMarginBottom, 11);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_goneMarginStart, 15);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_goneMarginEnd, 12);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintVertical_weight, 40);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintHorizontal_weight, 39);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintHorizontal_chainStyle, 41);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintVertical_chainStyle, 42);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintHorizontal_bias, 20);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintVertical_bias, 37);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintDimensionRatio, 5);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintLeft_creator, 87);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintTop_creator, 87);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintRight_creator, 87);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintBottom_creator, 87);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintBaseline_creator, 87);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_layout_marginLeft, 24);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_layout_marginRight, 28);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_layout_marginStart, 31);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_layout_marginEnd, 8);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_layout_marginTop, 34);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_layout_marginBottom, 2);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_layout_width, 23);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_layout_height, 21);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintWidth, 95);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintHeight, 96);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_visibility, 22);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_alpha, 43);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_elevation, 44);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_rotationX, 45);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_rotationY, 46);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_rotation, 60);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_scaleX, 47);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_scaleY, 48);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_transformPivotX, 49);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_transformPivotY, 50);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_translationX, 51);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_translationY, 52);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_translationZ, 53);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintWidth_default, 54);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintHeight_default, 55);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintWidth_max, 56);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintHeight_max, 57);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintWidth_min, 58);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintHeight_min, 59);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintCircleRadius, 62);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintCircleAngle, 63);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_animateRelativeTo, 64);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_transitionEasing, 65);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_drawPath, 66);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_transitionPathRotate, 67);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_motionStagger, 79);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_android_id, 38);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_motionTarget, 98);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_motionProgress, 68);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintWidth_percent, 69);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintHeight_percent, 70);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_chainUseRtl, 71);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_barrierDirection, 72);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_barrierMargin, 73);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_constraint_referenced_ids, 74);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_barrierAllowsGoneWidgets, 75);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_pathMotionArc, 76);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintTag, 77);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_visibilityMode, 78);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constrainedWidth, 80);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constrainedHeight, 81);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_polarRelativeTo, 82);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_transformPivotTarget, 83);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_quantizeMotionSteps, 84);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_quantizeMotionPhase, 85);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_quantizeMotionInterpolator, 86);
        sOverrideMapToConstant.append(R.styleable.ConstraintOverride_layout_wrapBehaviorInParent, 97);
    }

    public ConstraintSet() {
        this.derivedState = "";
        this.mMatchLabels = new String[0];
        this.mRotate = 0;
        this.mSavedAttributes = new HashMap();
        this.mForceId = true;
        this.mConstraints = new HashMap();
    }

    static /* synthetic */ int access$100(TypedArray r3, int r4, int r5) {
        return lookupID(r3, r4, r5);
    }

    static /* synthetic */ HashMap access$1300(ConstraintSet r3) {
        return r3.mConstraints;
    }

    static /* synthetic */ int[] access$200() {
        return VISIBILITY_FLAGS;
    }

    static /* synthetic */ void access$300(Constraint r3, int r4, int r5) {
        setDeltaValue(r3, r4, r5);
    }

    static /* synthetic */ void access$400(Constraint r3, int r4, float r5) {
        setDeltaValue(r3, r4, r5);
    }

    static /* synthetic */ void access$500(Constraint r3, int r4, String r5) {
        setDeltaValue(r3, r4, r5);
    }

    static /* synthetic */ void access$600(Constraint r3, int r4, boolean r5) {
        setDeltaValue(r3, r4, r5);
    }

    private void addAttributes(ConstraintAttribute.AttributeType r5, String... r6) {
        int r3 = 0;
    L4:
        if (r3 >= r6.length) goto L17;
        if (this.mSavedAttributes.containsKey(r6[r3]) == false) goto L15;
        ConstraintAttribute r4 = this.mSavedAttributes.get(r6[r3]);
        if (r4 == null) goto L16;
        if (r4.getType() == r5) goto L16;
        throw new IllegalArgumentException("ConstraintAttribute is already a " + r4.getType().name());
    L16:
        r3 = r3 + 1;
        goto L4
    L15:
        this.mSavedAttributes.put(r6[r3], new ConstraintAttribute(r6[r3], r5));
        goto L16
    }

    public static Constraint buildDelta(Context r3, XmlPullParser r4) {
        AttributeSet r5 = Xml.asAttributeSet(r4);
        Constraint r6 = new Constraint();
        TypedArray r7 = r3.obtainStyledAttributes(r5, R.styleable.ConstraintOverride);
        populateOverride(r6, r7);
        r7.recycle();
        return r6;
    }

    private int[] convertReferenceString(View r10, String r11) {
        String[] r12 = r11.split(",");
        Context r3 = r10.getContext();
        int[] r4 = new int[r12.length];
        int r5 = 0;
        int r6 = 0;
    L4:
        if (r5 >= r12.length) goto L23;
        String r7 = r12[r5].trim();
        int r8 = R.id.class.getField(r7).getInt(null);     // Catch: Exception -> L8
    L9:
        if (r8 != 0) goto L11;
        r8 = r3.getResources().getIdentifier(r7, "id", r3.getPackageName());
    L11:
        if (r8 != 0) goto L21;
        if (r10.isInEditMode() == false) goto L21;
        if ((r10.getParent() instanceof ConstraintLayout) == false) goto L21;
        Object r9 = ((ConstraintLayout) r10.getParent()).getDesignInformation(0, r7);
        if (r9 == null) goto L21;
        if ((r9 instanceof Integer) == false) goto L21;
        r8 = ((Integer) r9).intValue();
    L21:
        r4[r6] = r8;
        r5 = r5 + 1;
        r6 = r6 + 1;
    L8:
        r8 = 0;
        goto L9
    L23:
        if (r6 != r12.length) goto L25;
        return r4;
    L25:
        return Arrays.copyOf(r4, r6);
    }

    private Constraint fillFromAttributeList(Context r3, AttributeSet r4, boolean r5) {
        Constraint r6 = new Constraint();
        if (r5 == false) goto L5;
        int[] r7 = R.styleable.ConstraintOverride;
    L6:
        TypedArray r8 = r3.obtainStyledAttributes(r4, r7);
        populateConstraint(r6, r8, r5);
        r8.recycle();
        return r6;
    L5:
        r7 = R.styleable.Constraint;
        goto L6
    }

    private Constraint get(int r4) {
        if (this.mConstraints.containsKey(Integer.valueOf(r4)) == true) goto L6;
        this.mConstraints.put(Integer.valueOf(r4), new Constraint());
    L6:
        return this.mConstraints.get(Integer.valueOf(r4));
    }

    static String getDebugName(int r6) {
        Field[] r3 = ConstraintSet.class.getDeclaredFields();
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L20;
        Field r7 = r3[r5];
        if (r7.getName().contains("_") == false) goto L19;
        if (r7.getType() != Integer.TYPE) goto L19;
        if (Modifier.isStatic(r7.getModifiers()) == false) goto L19;
        if (Modifier.isFinal(r7.getModifiers()) == false) goto L19;
    L17:
        e = move-exception;
        Log.e(TAG, "Error accessing ConstraintSet field", e);
        goto L19
    L14:
        if (r7.getInt(null) != r6) goto L19;
        return r7.getName();
    L19:
        r5 = r5 + 1;
        goto L3
    L20:
        return "UNKNOWN";
    }

    static String getLine(Context r3, int r4, XmlPullParser r5) {
        return ".(" + Debug.getName(r3, r4) + ".xml:" + r5.getLineNumber() + ") \"" + r5.getName() + "\"";
    }

    private static int lookupID(TypedArray r3, int r4, int r5) {
        int r6 = r3.getResourceId(r4, r5);
        if (r6 == (-1)) goto L5;
        return r6;
    L5:
        return r3.getInt(r4, -1);
    }

    static void parseDimensionConstraints(Object r4, TypedArray r5, int r6, int r7) {
        if (r4 == null) goto L46;
        int r3 = r5.peekValue(r6).type;
        if (r3 == 3) goto L43;
        int r8 = 0;
        if (r3 == 5) goto L18;
        int r9 = r5.getInt(r6, 0);
        if (r9 != (-4)) goto L11;
        boolean r10 = true;
        r8 = -2;
    L20:
        if ((r4 instanceof ConstraintLayout.LayoutParams) == false) goto L28;
        ConstraintLayout.LayoutParams r11 = (ConstraintLayout.LayoutParams) r4;
        if (r7 != 0) goto L25;
        ((ViewGroup.MarginLayoutParams) r11).width = r8;
        r11.constrainedWidth = r10;
        return;
    L25:
        ((ViewGroup.MarginLayoutParams) r11).height = r8;
        r11.constrainedHeight = r10;
        return;
    L28:
        if ((r4 instanceof Layout) == false) goto L36;
        Layout r12 = (Layout) r4;
        if (r7 != 0) goto L33;
        r12.mWidth = r8;
        r12.constrainedWidth = r10;
        return;
    L33:
        r12.mHeight = r8;
        r12.constrainedHeight = r10;
        return;
    L36:
        if ((r4 instanceof Constraint.Delta) == false) goto L45;
        Constraint.Delta r13 = (Constraint.Delta) r4;
        if (r7 != 0) goto L41;
        r13.add(23, r8);
        r13.add(80, r10);
        return;
    L41:
        r13.add(21, r8);
        r13.add(81, r10);
        return;
    L45:
        return;
    L11:
        if (r9 == (-3)) goto L15;
        if (r9 != (-2)) goto L14;
    L16:
        r8 = r9;
        r10 = false;
        goto L20
    L14:
        if (r9 == (-1)) goto L16;
    L15:
        r10 = false;
        goto L20
    L18:
        r9 = r5.getDimensionPixelSize(r6, 0);
        goto L16
    L43:
        parseDimensionConstraintsString(r4, r5.getString(r6), r7);
        return;
    }

    static void parseDimensionConstraintsString(Object r5, String r6, int r7) {
        if (r6 == null) goto L89;
        int r3 = r6.indexOf(61);
        int r4 = r6.length();
        if (r3 > 0) goto L7;
        return;
    L7:
        if (r3 >= (r4 - 1)) goto L83;
        String r8 = r6.substring(0, r3);
        String r9 = r6.substring(r3 + 1);
        if (r9.length() <= 0) goto L84;
        String r10 = r8.trim();
        String r11 = r9.trim();
        if (KEY_RATIO.equalsIgnoreCase(r10) == false) goto L81;
        if ((r5 instanceof ConstraintLayout.LayoutParams) == false) goto L21;
        ConstraintLayout.LayoutParams r12 = (ConstraintLayout.LayoutParams) r5;
        if (r7 != 0) goto L17;
        ((ViewGroup.MarginLayoutParams) r12).width = 0;
    L18:
        parseDimensionRatioString(r12, r11);
        return;
    L17:
        ((ViewGroup.MarginLayoutParams) r12).height = 0;
        goto L18
    L21:
        if ((r5 instanceof Layout) == false) goto L25;
        ((Layout) r5).dimensionRatio = r11;
        return;
    L25:
        if ((r5 instanceof Constraint.Delta) == false) goto L85;
        ((Constraint.Delta) r5).add(5, r11);
        return;
    L85:
        return;
    L81:
        if (KEY_WEIGHT.equalsIgnoreCase(r10) == false) goto L55;
        float r13 = Float.parseFloat(r11);     // Catch: NumberFormatException -> L80
        if ((r5 instanceof ConstraintLayout.LayoutParams) == false) goto L39;
        ConstraintLayout.LayoutParams r14 = (ConstraintLayout.LayoutParams) r5;     // Catch: NumberFormatException -> L80
        if (r7 != 0) goto L36;
        ((ViewGroup.MarginLayoutParams) r14).width = 0;     // Catch: NumberFormatException -> L80
        r14.horizontalWeight = r13;     // Catch: NumberFormatException -> L80
        return;
    L36:
        ((ViewGroup.MarginLayoutParams) r14).height = 0;     // Catch: NumberFormatException -> L80
        r14.verticalWeight = r13;     // Catch: NumberFormatException -> L80
        return;
    L39:
        if ((r5 instanceof Layout) == false) goto L47;
        Layout r15 = (Layout) r5;     // Catch: NumberFormatException -> L80
        if (r7 != 0) goto L44;
        r15.mWidth = 0;     // Catch: NumberFormatException -> L80
        r15.horizontalWeight = r13;     // Catch: NumberFormatException -> L80
        return;
    L44:
        r15.mHeight = 0;     // Catch: NumberFormatException -> L80
        r15.verticalWeight = r13;     // Catch: NumberFormatException -> L80
        return;
    L47:
        if ((r5 instanceof Constraint.Delta) == false) goto L86;
        Constraint.Delta r16 = (Constraint.Delta) r5;     // Catch: NumberFormatException -> L80
        if (r7 != 0) goto L52;
        r16.add(23, 0);     // Catch: NumberFormatException -> L80
        r16.add(39, r13);     // Catch: NumberFormatException -> L80
        return;
    L52:
        r16.add(21, 0);     // Catch: NumberFormatException -> L80
        r16.add(40, r13);     // Catch: NumberFormatException -> L80
        return;
    L86:
        return;
    L55:
        if (KEY_PERCENT_PARENT.equalsIgnoreCase(r10) == false) goto L87;
        float r17 = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(r11)));     // Catch: NumberFormatException -> L80
        if ((r5 instanceof ConstraintLayout.LayoutParams) == false) goto L65;
        ConstraintLayout.LayoutParams r18 = (ConstraintLayout.LayoutParams) r5;     // Catch: NumberFormatException -> L80
        if (r7 != 0) goto L62;
        ((ViewGroup.MarginLayoutParams) r18).width = 0;     // Catch: NumberFormatException -> L80
        r18.matchConstraintPercentWidth = r17;     // Catch: NumberFormatException -> L80
        r18.matchConstraintDefaultWidth = 2;     // Catch: NumberFormatException -> L80
        return;
    L62:
        ((ViewGroup.MarginLayoutParams) r18).height = 0;     // Catch: NumberFormatException -> L80
        r18.matchConstraintPercentHeight = r17;     // Catch: NumberFormatException -> L80
        r18.matchConstraintDefaultHeight = 2;     // Catch: NumberFormatException -> L80
        return;
    L65:
        if ((r5 instanceof Layout) == false) goto L73;
        Layout r19 = (Layout) r5;     // Catch: NumberFormatException -> L80
        if (r7 != 0) goto L70;
        r19.mWidth = 0;     // Catch: NumberFormatException -> L80
        r19.widthPercent = r17;     // Catch: NumberFormatException -> L80
        r19.widthDefault = 2;     // Catch: NumberFormatException -> L80
        return;
    L70:
        r19.mHeight = 0;     // Catch: NumberFormatException -> L80
        r19.heightPercent = r17;     // Catch: NumberFormatException -> L80
        r19.heightDefault = 2;     // Catch: NumberFormatException -> L80
        return;
    L73:
        if ((r5 instanceof Constraint.Delta) == false) goto L88;
        Constraint.Delta r20 = (Constraint.Delta) r5;     // Catch: NumberFormatException -> L80
        if (r7 != 0) goto L78;
        r20.add(23, 0);     // Catch: NumberFormatException -> L80
        r20.add(54, 2);     // Catch: NumberFormatException -> L80
        return;
    L78:
        r20.add(21, 0);     // Catch: NumberFormatException -> L80
        r20.add(55, 2);     // Catch: NumberFormatException -> L80
        return;
    L88:
        return;
    L87:
        return;
    L90:
        return;
    L84:
        return;
    L83:
        return;
    }

    static void parseDimensionRatioString(ConstraintLayout.LayoutParams r8, String r9) {
        float r3 = Float.NaN;
        int r4 = -1;
        if (r9 == null) goto L34;
        int r5 = r9.length();
        int r6 = r9.indexOf(44);
        int r7 = 0;
        if (r6 > 0) goto L7;
    L15:
        int r10 = r9.indexOf(58);
        if (r10 >= 0) goto L18;
    L31:
        String r11 = r9.substring(r7);
        if (r11.length() <= 0) goto L34;
        r3 = Float.parseFloat(r11);     // Catch: NumberFormatException -> L36
    L37:
        goto L34
    L18:
        if (r10 >= (r5 - 1)) goto L31;
        String r12 = r9.substring(r7, r10);
        String r13 = r9.substring(r10 + 1);
        if (r12.length() <= 0) goto L34;
        if (r13.length() <= 0) goto L34;
        float r14 = Float.parseFloat(r12);     // Catch: NumberFormatException -> L36
        float r15 = Float.parseFloat(r13);     // Catch: NumberFormatException -> L36
        if (r14 <= 0.0f) goto L37;
        if (r15 <= 0.0f) goto L37;
        if (r4 != 1) goto L29;
        r3 = Math.abs(r15 / r14);     // Catch: NumberFormatException -> L36
        goto L37
    L29:
        r3 = Math.abs(r14 / r15);     // Catch: NumberFormatException -> L36
        goto L37
    L7:
        if (r6 >= (r5 - 1)) goto L15;
        String r16 = r9.substring(0, r6);
        if (r16.equalsIgnoreCase(ExifInterface.LONGITUDE_WEST) == false) goto L12;
        r4 = 0;
    L14:
        r7 = r6 + 1;
        goto L15
    L12:
        if (r16.equalsIgnoreCase("H") == false) goto L14;
        r4 = 1;
    L34:
        r8.dimensionRatio = r9;
        r8.mDimensionRatioValue = r3;
        r8.mDimensionRatioSide = r4;
    }

    private void populateConstraint(Constraint r10, TypedArray r11, boolean r12) {
        if (r12 == false) goto L5;
        populateOverride(r10, r11);
        return;
    L5:
        int r13 = r11.getIndexCount();
        int r3 = 0;
    L6:
        if (r3 >= r13) goto L125;
        int r4 = r11.getIndex(r3);
        if (r4 == R.styleable.Constraint_android_id) goto L15;
        if (R.styleable.Constraint_android_layout_marginStart == r4) goto L15;
        if (R.styleable.Constraint_android_layout_marginEnd == r4) goto L15;
        r10.motion.mApply = true;
        r10.layout.mApply = true;
        r10.propertySet.mApply = true;
        r10.transform.mApply = true;
    L15:
        switch(sMapToConstant.get(r4)) {
            case 1: goto L123;
            case 2: goto L122;
            case 3: goto L121;
            case 4: goto L120;
            case 5: goto L119;
            case 6: goto L118;
            case 7: goto L117;
            case 8: goto L116;
            case 9: goto L115;
            case 10: goto L114;
            case 11: goto L113;
            case 12: goto L112;
            case 13: goto L111;
            case 14: goto L110;
            case 15: goto L109;
            case 16: goto L108;
            case 17: goto L107;
            case 18: goto L106;
            case 19: goto L105;
            case 20: goto L104;
            case 21: goto L103;
            case 22: goto L102;
            case 23: goto L101;
            case 24: goto L100;
            case 25: goto L99;
            case 26: goto L98;
            case 27: goto L97;
            case 28: goto L96;
            case 29: goto L95;
            case 30: goto L94;
            case 31: goto L93;
            case 32: goto L92;
            case 33: goto L91;
            case 34: goto L90;
            case 35: goto L89;
            case 36: goto L88;
            case 37: goto L87;
            case 38: goto L86;
            case 39: goto L85;
            case 40: goto L84;
            case 41: goto L83;
            case 42: goto L82;
            case 43: goto L81;
            case 44: goto L80;
            case 45: goto L79;
            case 46: goto L78;
            case 47: goto L77;
            case 48: goto L76;
            case 49: goto L75;
            case 50: goto L74;
            case 51: goto L73;
            case 52: goto L72;
            case 53: goto L71;
            case 54: goto L70;
            case 55: goto L69;
            case 56: goto L68;
            case 57: goto L67;
            case 58: goto L66;
            case 59: goto L65;
            case 60: goto L64;
            case 61: goto L63;
            case 62: goto L62;
            case 63: goto L61;
            case 64: goto L60;
            case 65: goto L57;
            case 66: goto L55;
            case 67: goto L54;
            case 68: goto L53;
            case 69: goto L52;
            case 70: goto L51;
            case 71: goto L50;
            case 72: goto L49;
            case 73: goto L48;
            case 74: goto L47;
            case 75: goto L46;
            case 76: goto L45;
            case 77: goto L44;
            case 78: goto L43;
            case 79: goto L42;
            case 80: goto L41;
            case 81: goto L40;
            case 82: goto L39;
            case 83: goto L38;
            case 84: goto L37;
            case 85: goto L36;
            case 86: goto L25;
            case 87: goto L24;
            case 88: goto L16;
            case 89: goto L16;
            case 90: goto L16;
            case 91: goto L23;
            case 92: goto L22;
            case 93: goto L21;
            case 94: goto L20;
            case 95: goto L19;
            case 96: goto L18;
            case 97: goto L17;
            default: goto L16;
        };
    L16:
        Log.w(TAG, "Unknown attribute 0x" + Integer.toHexString(r4) + "   " + sMapToConstant.get(r4));
    L124:
        r3 = r3 + 1;
        goto L6
    L17:
        Layout r5 = r10.layout;
        r5.mWrapBehavior = r11.getInt(r4, r5.mWrapBehavior);
        goto L124
    L18:
        parseDimensionConstraints(r10.layout, r11, r4, 1);
        goto L124
    L19:
        parseDimensionConstraints(r10.layout, r11, r4, 0);
        goto L124
    L20:
        Layout r6 = r10.layout;
        r6.goneBaselineMargin = r11.getDimensionPixelSize(r4, r6.goneBaselineMargin);
        goto L124
    L21:
        Layout r7 = r10.layout;
        r7.baselineMargin = r11.getDimensionPixelSize(r4, r7.baselineMargin);
        goto L124
    L22:
        Layout r8 = r10.layout;
        r8.baselineToBottom = lookupID(r11, r4, r8.baselineToBottom);
        goto L124
    L23:
        Layout r9 = r10.layout;
        r9.baselineToTop = lookupID(r11, r4, r9.baselineToTop);
        goto L124
    L24:
        Log.w(TAG, "unused attribute 0x" + Integer.toHexString(r4) + "   " + sMapToConstant.get(r4));
        goto L124
    L25:
        int r14 = r11.peekValue(r4).type;
        if (r14 != 1) goto L30;
        r10.motion.mQuantizeInterpolatorID = r11.getResourceId(r4, -1);
        Motion r15 = r10.motion;
        if (r15.mQuantizeInterpolatorID == (-1)) goto L124;
        r15.mQuantizeInterpolatorType = -2;
        goto L124
    L30:
        if (r14 != 3) goto L35;
        r10.motion.mQuantizeInterpolatorString = r11.getString(r4);
        if (r10.motion.mQuantizeInterpolatorString.indexOf("/") <= 0) goto L34;
        r10.motion.mQuantizeInterpolatorID = r11.getResourceId(r4, -1);
        r10.motion.mQuantizeInterpolatorType = -2;
        goto L124
    L34:
        r10.motion.mQuantizeInterpolatorType = -1;
        goto L124
    L35:
        Motion r16 = r10.motion;
        r16.mQuantizeInterpolatorType = r11.getInteger(r4, r16.mQuantizeInterpolatorID);
        goto L124
    L36:
        Motion r17 = r10.motion;
        r17.mQuantizeMotionPhase = r11.getFloat(r4, r17.mQuantizeMotionPhase);
        goto L124
    L37:
        Motion r18 = r10.motion;
        r18.mQuantizeMotionSteps = r11.getInteger(r4, r18.mQuantizeMotionSteps);
        goto L124
    L38:
        Transform r19 = r10.transform;
        r19.transformPivotTarget = lookupID(r11, r4, r19.transformPivotTarget);
        goto L124
    L39:
        Motion r20 = r10.motion;
        r20.mAnimateCircleAngleTo = r11.getInteger(r4, r20.mAnimateCircleAngleTo);
        goto L124
    L40:
        Layout r21 = r10.layout;
        r21.constrainedHeight = r11.getBoolean(r4, r21.constrainedHeight);
        goto L124
    L41:
        Layout r22 = r10.layout;
        r22.constrainedWidth = r11.getBoolean(r4, r22.constrainedWidth);
        goto L124
    L42:
        Motion r23 = r10.motion;
        r23.mMotionStagger = r11.getFloat(r4, r23.mMotionStagger);
        goto L124
    L43:
        PropertySet r24 = r10.propertySet;
        r24.mVisibilityMode = r11.getInt(r4, r24.mVisibilityMode);
        goto L124
    L44:
        r10.layout.mConstraintTag = r11.getString(r4);
        goto L124
    L45:
        Motion r25 = r10.motion;
        r25.mPathMotionArc = r11.getInt(r4, r25.mPathMotionArc);
        goto L124
    L46:
        Layout r26 = r10.layout;
        r26.mBarrierAllowsGoneWidgets = r11.getBoolean(r4, r26.mBarrierAllowsGoneWidgets);
        goto L124
    L47:
        r10.layout.mReferenceIdString = r11.getString(r4);
        goto L124
    L48:
        Layout r27 = r10.layout;
        r27.mBarrierMargin = r11.getDimensionPixelSize(r4, r27.mBarrierMargin);
        goto L124
    L49:
        Layout r28 = r10.layout;
        r28.mBarrierDirection = r11.getInt(r4, r28.mBarrierDirection);
        goto L124
    L50:
        Log.e(TAG, "CURRENTLY UNSUPPORTED");
        goto L124
    L51:
        r10.layout.heightPercent = r11.getFloat(r4, 1.0f);
        goto L124
    L52:
        r10.layout.widthPercent = r11.getFloat(r4, 1.0f);
        goto L124
    L53:
        PropertySet r29 = r10.propertySet;
        r29.mProgress = r11.getFloat(r4, r29.mProgress);
        goto L124
    L54:
        Motion r30 = r10.motion;
        r30.mPathRotate = r11.getFloat(r4, r30.mPathRotate);
        goto L124
    L55:
        r10.motion.mDrawPath = r11.getInt(r4, 0);
        goto L124
    L60:
        Motion r31 = r10.motion;
        r31.mAnimateRelativeTo = lookupID(r11, r4, r31.mAnimateRelativeTo);
        goto L124
    L61:
        Layout r32 = r10.layout;
        r32.circleAngle = r11.getFloat(r4, r32.circleAngle);
        goto L124
    L62:
        Layout r33 = r10.layout;
        r33.circleRadius = r11.getDimensionPixelSize(r4, r33.circleRadius);
        goto L124
    L63:
        Layout r34 = r10.layout;
        r34.circleConstraint = lookupID(r11, r4, r34.circleConstraint);
        goto L124
    L64:
        Transform r35 = r10.transform;
        r35.rotation = r11.getFloat(r4, r35.rotation);
        goto L124
    L65:
        Layout r36 = r10.layout;
        r36.heightMin = r11.getDimensionPixelSize(r4, r36.heightMin);
        goto L124
    L66:
        Layout r37 = r10.layout;
        r37.widthMin = r11.getDimensionPixelSize(r4, r37.widthMin);
        goto L124
    L67:
        Layout r38 = r10.layout;
        r38.heightMax = r11.getDimensionPixelSize(r4, r38.heightMax);
        goto L124
    L68:
        Layout r39 = r10.layout;
        r39.widthMax = r11.getDimensionPixelSize(r4, r39.widthMax);
        goto L124
    L69:
        Layout r40 = r10.layout;
        r40.heightDefault = r11.getInt(r4, r40.heightDefault);
        goto L124
    L70:
        Layout r41 = r10.layout;
        r41.widthDefault = r11.getInt(r4, r41.widthDefault);
        goto L124
    L71:
        Transform r42 = r10.transform;
        r42.translationZ = r11.getDimension(r4, r42.translationZ);
        goto L124
    L72:
        Transform r43 = r10.transform;
        r43.translationY = r11.getDimension(r4, r43.translationY);
        goto L124
    L73:
        Transform r44 = r10.transform;
        r44.translationX = r11.getDimension(r4, r44.translationX);
        goto L124
    L74:
        Transform r45 = r10.transform;
        r45.transformPivotY = r11.getDimension(r4, r45.transformPivotY);
        goto L124
    L75:
        Transform r46 = r10.transform;
        r46.transformPivotX = r11.getDimension(r4, r46.transformPivotX);
        goto L124
    L76:
        Transform r47 = r10.transform;
        r47.scaleY = r11.getFloat(r4, r47.scaleY);
        goto L124
    L77:
        Transform r48 = r10.transform;
        r48.scaleX = r11.getFloat(r4, r48.scaleX);
        goto L124
    L78:
        Transform r49 = r10.transform;
        r49.rotationY = r11.getFloat(r4, r49.rotationY);
        goto L124
    L79:
        Transform r50 = r10.transform;
        r50.rotationX = r11.getFloat(r4, r50.rotationX);
        goto L124
    L80:
        Transform r51 = r10.transform;
        r51.applyElevation = true;
        r51.elevation = r11.getDimension(r4, r51.elevation);
        goto L124
    L81:
        PropertySet r52 = r10.propertySet;
        r52.alpha = r11.getFloat(r4, r52.alpha);
        goto L124
    L82:
        Layout r53 = r10.layout;
        r53.verticalChainStyle = r11.getInt(r4, r53.verticalChainStyle);
        goto L124
    L83:
        Layout r54 = r10.layout;
        r54.horizontalChainStyle = r11.getInt(r4, r54.horizontalChainStyle);
        goto L124
    L84:
        Layout r55 = r10.layout;
        r55.verticalWeight = r11.getFloat(r4, r55.verticalWeight);
        goto L124
    L85:
        Layout r56 = r10.layout;
        r56.horizontalWeight = r11.getFloat(r4, r56.horizontalWeight);
        goto L124
    L86:
        r10.mViewId = r11.getResourceId(r4, r10.mViewId);
        goto L124
    L87:
        Layout r57 = r10.layout;
        r57.verticalBias = r11.getFloat(r4, r57.verticalBias);
        goto L124
    L88:
        Layout r58 = r10.layout;
        r58.topToTop = lookupID(r11, r4, r58.topToTop);
        goto L124
    L89:
        Layout r59 = r10.layout;
        r59.topToBottom = lookupID(r11, r4, r59.topToBottom);
        goto L124
    L90:
        Layout r60 = r10.layout;
        r60.topMargin = r11.getDimensionPixelSize(r4, r60.topMargin);
        goto L124
    L91:
        Layout r61 = r10.layout;
        r61.startToStart = lookupID(r11, r4, r61.startToStart);
        goto L124
    L92:
        Layout r62 = r10.layout;
        r62.startToEnd = lookupID(r11, r4, r62.startToEnd);
        goto L124
    L93:
        Layout r63 = r10.layout;
        r63.startMargin = r11.getDimensionPixelSize(r4, r63.startMargin);
        goto L124
    L94:
        Layout r64 = r10.layout;
        r64.rightToRight = lookupID(r11, r4, r64.rightToRight);
        goto L124
    L95:
        Layout r65 = r10.layout;
        r65.rightToLeft = lookupID(r11, r4, r65.rightToLeft);
        goto L124
    L96:
        Layout r66 = r10.layout;
        r66.rightMargin = r11.getDimensionPixelSize(r4, r66.rightMargin);
        goto L124
    L97:
        Layout r67 = r10.layout;
        r67.orientation = r11.getInt(r4, r67.orientation);
        goto L124
    L98:
        Layout r68 = r10.layout;
        r68.leftToRight = lookupID(r11, r4, r68.leftToRight);
        goto L124
    L99:
        Layout r69 = r10.layout;
        r69.leftToLeft = lookupID(r11, r4, r69.leftToLeft);
        goto L124
    L100:
        Layout r70 = r10.layout;
        r70.leftMargin = r11.getDimensionPixelSize(r4, r70.leftMargin);
        goto L124
    L101:
        Layout r71 = r10.layout;
        r71.mWidth = r11.getLayoutDimension(r4, r71.mWidth);
        goto L124
    L102:
        PropertySet r72 = r10.propertySet;
        r72.visibility = r11.getInt(r4, r72.visibility);
        PropertySet r73 = r10.propertySet;
        r73.visibility = VISIBILITY_FLAGS[r73.visibility];
        goto L124
    L103:
        Layout r74 = r10.layout;
        r74.mHeight = r11.getLayoutDimension(r4, r74.mHeight);
        goto L124
    L104:
        Layout r75 = r10.layout;
        r75.horizontalBias = r11.getFloat(r4, r75.horizontalBias);
        goto L124
    L105:
        Layout r76 = r10.layout;
        r76.guidePercent = r11.getFloat(r4, r76.guidePercent);
        goto L124
    L106:
        Layout r77 = r10.layout;
        r77.guideEnd = r11.getDimensionPixelOffset(r4, r77.guideEnd);
        goto L124
    L107:
        Layout r78 = r10.layout;
        r78.guideBegin = r11.getDimensionPixelOffset(r4, r78.guideBegin);
        goto L124
    L108:
        Layout r79 = r10.layout;
        r79.goneTopMargin = r11.getDimensionPixelSize(r4, r79.goneTopMargin);
        goto L124
    L109:
        Layout r80 = r10.layout;
        r80.goneStartMargin = r11.getDimensionPixelSize(r4, r80.goneStartMargin);
        goto L124
    L110:
        Layout r81 = r10.layout;
        r81.goneRightMargin = r11.getDimensionPixelSize(r4, r81.goneRightMargin);
        goto L124
    L111:
        Layout r82 = r10.layout;
        r82.goneLeftMargin = r11.getDimensionPixelSize(r4, r82.goneLeftMargin);
        goto L124
    L112:
        Layout r83 = r10.layout;
        r83.goneEndMargin = r11.getDimensionPixelSize(r4, r83.goneEndMargin);
        goto L124
    L113:
        Layout r84 = r10.layout;
        r84.goneBottomMargin = r11.getDimensionPixelSize(r4, r84.goneBottomMargin);
        goto L124
    L114:
        Layout r85 = r10.layout;
        r85.endToStart = lookupID(r11, r4, r85.endToStart);
        goto L124
    L115:
        Layout r86 = r10.layout;
        r86.endToEnd = lookupID(r11, r4, r86.endToEnd);
        goto L124
    L116:
        Layout r87 = r10.layout;
        r87.endMargin = r11.getDimensionPixelSize(r4, r87.endMargin);
        goto L124
    L117:
        Layout r88 = r10.layout;
        r88.editorAbsoluteY = r11.getDimensionPixelOffset(r4, r88.editorAbsoluteY);
        goto L124
    L118:
        Layout r89 = r10.layout;
        r89.editorAbsoluteX = r11.getDimensionPixelOffset(r4, r89.editorAbsoluteX);
        goto L124
    L119:
        r10.layout.dimensionRatio = r11.getString(r4);
        goto L124
    L120:
        Layout r90 = r10.layout;
        r90.bottomToTop = lookupID(r11, r4, r90.bottomToTop);
        goto L124
    L121:
        Layout r91 = r10.layout;
        r91.bottomToBottom = lookupID(r11, r4, r91.bottomToBottom);
        goto L124
    L122:
        Layout r92 = r10.layout;
        r92.bottomMargin = r11.getDimensionPixelSize(r4, r92.bottomMargin);
        goto L124
    L123:
        Layout r93 = r10.layout;
        r93.baselineToBaseline = lookupID(r11, r4, r93.baselineToBaseline);
        goto L124
    L57:
        if (r11.peekValue(r4).type != 3) goto L59;
        r10.motion.mTransitionEasing = r11.getString(r4);
        goto L124
    L59:
        r10.motion.mTransitionEasing = Easing.NAMED_EASING[r11.getInteger(r4, 0)];
        goto L124
    L125:
        Layout r110 = r10.layout;
        if (r110.mReferenceIdString == null) goto L230;
        r110.mReferenceIds = null;
        return;
    }

    private static void populateOverride(Constraint r12, TypedArray r13) {
        int r3 = r13.getIndexCount();
        Constraint.Delta r4 = new Constraint.Delta();
        r12.mDelta = r4;
        r12.motion.mApply = false;
        r12.layout.mApply = false;
        r12.propertySet.mApply = false;
        r12.transform.mApply = false;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L109;
        int r6 = r13.getIndex(r5);
        switch(sOverrideMapToConstant.get(r6)) {
            case 2: goto L107;
            case 3: goto L6;
            case 4: goto L6;
            case 5: goto L106;
            case 6: goto L105;
            case 7: goto L104;
            case 8: goto L103;
            case 9: goto L6;
            case 10: goto L6;
            case 11: goto L102;
            case 12: goto L101;
            case 13: goto L100;
            case 14: goto L99;
            case 15: goto L98;
            case 16: goto L97;
            case 17: goto L96;
            case 18: goto L95;
            case 19: goto L94;
            case 20: goto L93;
            case 21: goto L92;
            case 22: goto L91;
            case 23: goto L90;
            case 24: goto L89;
            case 25: goto L6;
            case 26: goto L6;
            case 27: goto L88;
            case 28: goto L87;
            case 29: goto L6;
            case 30: goto L6;
            case 31: goto L86;
            case 32: goto L6;
            case 33: goto L6;
            case 34: goto L85;
            case 35: goto L6;
            case 36: goto L6;
            case 37: goto L84;
            case 38: goto L83;
            case 39: goto L82;
            case 40: goto L81;
            case 41: goto L80;
            case 42: goto L79;
            case 43: goto L78;
            case 44: goto L77;
            case 45: goto L76;
            case 46: goto L75;
            case 47: goto L74;
            case 48: goto L73;
            case 49: goto L72;
            case 50: goto L71;
            case 51: goto L70;
            case 52: goto L69;
            case 53: goto L68;
            case 54: goto L67;
            case 55: goto L66;
            case 56: goto L65;
            case 57: goto L64;
            case 58: goto L63;
            case 59: goto L62;
            case 60: goto L61;
            case 61: goto L6;
            case 62: goto L60;
            case 63: goto L59;
            case 64: goto L58;
            case 65: goto L55;
            case 66: goto L53;
            case 67: goto L52;
            case 68: goto L51;
            case 69: goto L50;
            case 70: goto L49;
            case 71: goto L48;
            case 72: goto L47;
            case 73: goto L46;
            case 74: goto L45;
            case 75: goto L44;
            case 76: goto L43;
            case 77: goto L42;
            case 78: goto L41;
            case 79: goto L40;
            case 80: goto L39;
            case 81: goto L38;
            case 82: goto L37;
            case 83: goto L36;
            case 84: goto L35;
            case 85: goto L34;
            case 86: goto L23;
            case 87: goto L22;
            case 88: goto L6;
            case 89: goto L6;
            case 90: goto L6;
            case 91: goto L6;
            case 92: goto L6;
            case 93: goto L21;
            case 94: goto L20;
            case 95: goto L19;
            case 96: goto L18;
            case 97: goto L17;
            case 98: goto L9;
            case 99: goto L7;
            default: goto L6;
        };
    L6:
        Log.w(TAG, "Unknown attribute 0x" + Integer.toHexString(r6) + "   " + sMapToConstant.get(r6));
    L108:
        r5 = r5 + 1;
        goto L3
    L7:
        r4.add(99, r13.getBoolean(r6, r12.layout.guidelineUseRtl));
        goto L108
    L17:
        r4.add(97, r13.getInt(r6, r12.layout.mWrapBehavior));
        goto L108
    L18:
        parseDimensionConstraints(r4, r13, r6, 1);
        goto L108
    L19:
        parseDimensionConstraints(r4, r13, r6, 0);
        goto L108
    L20:
        r4.add(94, r13.getDimensionPixelSize(r6, r12.layout.goneBaselineMargin));
        goto L108
    L21:
        r4.add(93, r13.getDimensionPixelSize(r6, r12.layout.baselineMargin));
        goto L108
    L22:
        Log.w(TAG, "unused attribute 0x" + Integer.toHexString(r6) + "   " + sMapToConstant.get(r6));
        goto L108
    L23:
        int r7 = r13.peekValue(r6).type;
        if (r7 != 1) goto L28;
        r12.motion.mQuantizeInterpolatorID = r13.getResourceId(r6, -1);
        r4.add(89, r12.motion.mQuantizeInterpolatorID);
        Motion r8 = r12.motion;
        if (r8.mQuantizeInterpolatorID == (-1)) goto L108;
        r8.mQuantizeInterpolatorType = -2;
        r4.add(88, -2);
        goto L108
    L28:
        if (r7 != 3) goto L33;
        r12.motion.mQuantizeInterpolatorString = r13.getString(r6);
        r4.add(90, r12.motion.mQuantizeInterpolatorString);
        if (r12.motion.mQuantizeInterpolatorString.indexOf("/") <= 0) goto L32;
        r12.motion.mQuantizeInterpolatorID = r13.getResourceId(r6, -1);
        r4.add(89, r12.motion.mQuantizeInterpolatorID);
        r12.motion.mQuantizeInterpolatorType = -2;
        r4.add(88, -2);
        goto L108
    L32:
        r12.motion.mQuantizeInterpolatorType = -1;
        r4.add(88, -1);
        goto L108
    L33:
        Motion r9 = r12.motion;
        r9.mQuantizeInterpolatorType = r13.getInteger(r6, r9.mQuantizeInterpolatorID);
        r4.add(88, r12.motion.mQuantizeInterpolatorType);
        goto L108
    L34:
        r4.add(85, r13.getFloat(r6, r12.motion.mQuantizeMotionPhase));
        goto L108
    L35:
        r4.add(84, r13.getInteger(r6, r12.motion.mQuantizeMotionSteps));
        goto L108
    L36:
        r4.add(83, lookupID(r13, r6, r12.transform.transformPivotTarget));
        goto L108
    L37:
        r4.add(82, r13.getInteger(r6, r12.motion.mAnimateCircleAngleTo));
        goto L108
    L38:
        r4.add(81, r13.getBoolean(r6, r12.layout.constrainedHeight));
        goto L108
    L39:
        r4.add(80, r13.getBoolean(r6, r12.layout.constrainedWidth));
        goto L108
    L40:
        r4.add(79, r13.getFloat(r6, r12.motion.mMotionStagger));
        goto L108
    L41:
        r4.add(78, r13.getInt(r6, r12.propertySet.mVisibilityMode));
        goto L108
    L42:
        r4.add(77, r13.getString(r6));
        goto L108
    L43:
        r4.add(76, r13.getInt(r6, r12.motion.mPathMotionArc));
        goto L108
    L44:
        r4.add(75, r13.getBoolean(r6, r12.layout.mBarrierAllowsGoneWidgets));
        goto L108
    L45:
        r4.add(74, r13.getString(r6));
        goto L108
    L46:
        r4.add(73, r13.getDimensionPixelSize(r6, r12.layout.mBarrierMargin));
        goto L108
    L47:
        r4.add(72, r13.getInt(r6, r12.layout.mBarrierDirection));
        goto L108
    L48:
        Log.e(TAG, "CURRENTLY UNSUPPORTED");
        goto L108
    L49:
        r4.add(70, r13.getFloat(r6, 1.0f));
        goto L108
    L50:
        r4.add(69, r13.getFloat(r6, 1.0f));
        goto L108
    L51:
        r4.add(68, r13.getFloat(r6, r12.propertySet.mProgress));
        goto L108
    L52:
        r4.add(67, r13.getFloat(r6, r12.motion.mPathRotate));
        goto L108
    L53:
        r4.add(66, r13.getInt(r6, 0));
        goto L108
    L58:
        r4.add(64, lookupID(r13, r6, r12.motion.mAnimateRelativeTo));
        goto L108
    L59:
        r4.add(63, r13.getFloat(r6, r12.layout.circleAngle));
        goto L108
    L60:
        r4.add(62, r13.getDimensionPixelSize(r6, r12.layout.circleRadius));
        goto L108
    L61:
        r4.add(60, r13.getFloat(r6, r12.transform.rotation));
        goto L108
    L62:
        r4.add(59, r13.getDimensionPixelSize(r6, r12.layout.heightMin));
        goto L108
    L63:
        r4.add(58, r13.getDimensionPixelSize(r6, r12.layout.widthMin));
        goto L108
    L64:
        r4.add(57, r13.getDimensionPixelSize(r6, r12.layout.heightMax));
        goto L108
    L65:
        r4.add(56, r13.getDimensionPixelSize(r6, r12.layout.widthMax));
        goto L108
    L66:
        r4.add(55, r13.getInt(r6, r12.layout.heightDefault));
        goto L108
    L67:
        r4.add(54, r13.getInt(r6, r12.layout.widthDefault));
        goto L108
    L68:
        r4.add(53, r13.getDimension(r6, r12.transform.translationZ));
        goto L108
    L69:
        r4.add(52, r13.getDimension(r6, r12.transform.translationY));
        goto L108
    L70:
        r4.add(51, r13.getDimension(r6, r12.transform.translationX));
        goto L108
    L71:
        r4.add(50, r13.getDimension(r6, r12.transform.transformPivotY));
        goto L108
    L72:
        r4.add(49, r13.getDimension(r6, r12.transform.transformPivotX));
        goto L108
    L73:
        r4.add(48, r13.getFloat(r6, r12.transform.scaleY));
        goto L108
    L74:
        r4.add(47, r13.getFloat(r6, r12.transform.scaleX));
        goto L108
    L75:
        r4.add(46, r13.getFloat(r6, r12.transform.rotationY));
        goto L108
    L76:
        r4.add(45, r13.getFloat(r6, r12.transform.rotationX));
        goto L108
    L77:
        r4.add(44, true);
        r4.add(44, r13.getDimension(r6, r12.transform.elevation));
        goto L108
    L78:
        r4.add(43, r13.getFloat(r6, r12.propertySet.alpha));
        goto L108
    L79:
        r4.add(42, r13.getInt(r6, r12.layout.verticalChainStyle));
        goto L108
    L80:
        r4.add(41, r13.getInt(r6, r12.layout.horizontalChainStyle));
        goto L108
    L81:
        r4.add(40, r13.getFloat(r6, r12.layout.verticalWeight));
        goto L108
    L82:
        r4.add(39, r13.getFloat(r6, r12.layout.horizontalWeight));
        goto L108
    L83:
        int r10 = r13.getResourceId(r6, r12.mViewId);
        r12.mViewId = r10;
        r4.add(38, r10);
        goto L108
    L84:
        r4.add(37, r13.getFloat(r6, r12.layout.verticalBias));
        goto L108
    L85:
        r4.add(34, r13.getDimensionPixelSize(r6, r12.layout.topMargin));
        goto L108
    L86:
        r4.add(31, r13.getDimensionPixelSize(r6, r12.layout.startMargin));
        goto L108
    L87:
        r4.add(28, r13.getDimensionPixelSize(r6, r12.layout.rightMargin));
        goto L108
    L88:
        r4.add(27, r13.getInt(r6, r12.layout.orientation));
        goto L108
    L89:
        r4.add(24, r13.getDimensionPixelSize(r6, r12.layout.leftMargin));
        goto L108
    L90:
        r4.add(23, r13.getLayoutDimension(r6, r12.layout.mWidth));
        goto L108
    L91:
        r4.add(22, VISIBILITY_FLAGS[r13.getInt(r6, r12.propertySet.visibility)]);
        goto L108
    L92:
        r4.add(21, r13.getLayoutDimension(r6, r12.layout.mHeight));
        goto L108
    L93:
        r4.add(20, r13.getFloat(r6, r12.layout.horizontalBias));
        goto L108
    L94:
        r4.add(19, r13.getFloat(r6, r12.layout.guidePercent));
        goto L108
    L95:
        r4.add(18, r13.getDimensionPixelOffset(r6, r12.layout.guideEnd));
        goto L108
    L96:
        r4.add(17, r13.getDimensionPixelOffset(r6, r12.layout.guideBegin));
        goto L108
    L97:
        r4.add(16, r13.getDimensionPixelSize(r6, r12.layout.goneTopMargin));
        goto L108
    L98:
        r4.add(15, r13.getDimensionPixelSize(r6, r12.layout.goneStartMargin));
        goto L108
    L99:
        r4.add(14, r13.getDimensionPixelSize(r6, r12.layout.goneRightMargin));
        goto L108
    L100:
        r4.add(13, r13.getDimensionPixelSize(r6, r12.layout.goneLeftMargin));
        goto L108
    L101:
        r4.add(12, r13.getDimensionPixelSize(r6, r12.layout.goneEndMargin));
        goto L108
    L102:
        r4.add(11, r13.getDimensionPixelSize(r6, r12.layout.goneBottomMargin));
        goto L108
    L103:
        r4.add(8, r13.getDimensionPixelSize(r6, r12.layout.endMargin));
        goto L108
    L104:
        r4.add(7, r13.getDimensionPixelOffset(r6, r12.layout.editorAbsoluteY));
        goto L108
    L105:
        r4.add(6, r13.getDimensionPixelOffset(r6, r12.layout.editorAbsoluteX));
        goto L108
    L106:
        r4.add(5, r13.getString(r6));
        goto L108
    L107:
        r4.add(2, r13.getDimensionPixelSize(r6, r12.layout.bottomMargin));
        goto L108
    L9:
        if (MotionLayout.IS_IN_EDIT_MODE == false) goto L14;
        int r11 = r13.getResourceId(r6, r12.mViewId);
        r12.mViewId = r11;
        if (r11 != (-1)) goto L108;
        r12.mTargetString = r13.getString(r6);
        goto L108
    L14:
        if (r13.peekValue(r6).type != 3) goto L16;
        r12.mTargetString = r13.getString(r6);
        goto L108
    L16:
        r12.mViewId = r13.getResourceId(r6, r12.mViewId);
        goto L108
    L55:
        if (r13.peekValue(r6).type != 3) goto L57;
        r4.add(65, r13.getString(r6));
        goto L108
    L57:
        r4.add(65, Easing.NAMED_EASING[r13.getInteger(r6, 0)]);
        goto L108
    }

    private static void setDeltaValue(Constraint r3, int r4, float r5) {
        if (r4 != 19) goto L5;
        r3.layout.guidePercent = r5;
        return;
    L5:
        if (r4 != 20) goto L7;
        r3.layout.horizontalBias = r5;
        return;
    L7:
        if (r4 != 37) goto L9;
        r3.layout.verticalBias = r5;
        return;
    L9:
        if (r4 != 60) goto L11;
        r3.transform.rotation = r5;
        return;
    L11:
        if (r4 != 63) goto L13;
        r3.layout.circleAngle = r5;
        return;
    L13:
        if (r4 != 79) goto L15;
        r3.motion.mMotionStagger = r5;
        return;
    L15:
        if (r4 != 85) goto L17;
        r3.motion.mQuantizeMotionPhase = r5;
        return;
    L17:
        if (r4 != 87) goto L19;
        return;
    L19:
        if (r4 != 39) goto L21;
        r3.layout.horizontalWeight = r5;
        return;
    L21:
        if (r4 == 40) goto L56;
        switch(r4) {
            case 43: goto L54;
            case 44: goto L52;
            case 45: goto L50;
            case 46: goto L48;
            case 47: goto L46;
            case 48: goto L44;
            case 49: goto L42;
            case 50: goto L40;
            case 51: goto L38;
            case 52: goto L36;
            case 53: goto L34;
            default: goto L23;
        };
    L23:
        switch(r4) {
            case 67: goto L32;
            case 68: goto L30;
            case 69: goto L28;
            case 70: goto L26;
            default: goto L24;
        };
    L24:
        Log.w(TAG, "Unknown attribute 0x");
        return;
    L26:
        r3.layout.heightPercent = r5;
        return;
    L28:
        r3.layout.widthPercent = r5;
        return;
    L30:
        r3.propertySet.mProgress = r5;
        return;
    L32:
        r3.motion.mPathRotate = r5;
        return;
    L34:
        r3.transform.translationZ = r5;
        return;
    L36:
        r3.transform.translationY = r5;
        return;
    L38:
        r3.transform.translationX = r5;
        return;
    L40:
        r3.transform.transformPivotY = r5;
        return;
    L42:
        r3.transform.transformPivotX = r5;
        return;
    L44:
        r3.transform.scaleY = r5;
        return;
    L46:
        r3.transform.scaleX = r5;
        return;
    L48:
        r3.transform.rotationY = r5;
        return;
    L50:
        r3.transform.rotationX = r5;
        return;
    L52:
        Transform r6 = r3.transform;
        r6.elevation = r5;
        r6.applyElevation = true;
        return;
    L54:
        r3.propertySet.alpha = r5;
        return;
    L56:
        r3.layout.verticalWeight = r5;
    }

    private String sideToString(int r3) {
        switch(r3) {
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            case 7: goto L5;
            default: goto L3;
        };
    L3:
        return AdError.UNDEFINED_DOMAIN;
    L5:
        return "end";
    L7:
        return "start";
    L9:
        return "baseline";
    L11:
        return "bottom";
    L13:
        return ViewHierarchyConstants.DIMENSION_TOP_KEY;
    L15:
        return "right";
    L17:
        return "left";
    }

    private static String[] splitString(String r6) {
        char[] r7 = r6.toCharArray();
        ArrayList r3 = new ArrayList();
        int r4 = 0;
        int r5 = 0;
        boolean r8 = false;
    L4:
        if (r4 >= r7.length) goto L13;
        char r9 = r7[r4];
        if (r9 != ',') goto L10;
        if (r8 == true) goto L10;
        r3.add(new String(r7, r5, r4 - r5));
        r5 = r4 + 1;
    L12:
        r4 = r4 + 1;
    L10:
        if (r9 != '\"') goto L12;
        r8 = !r8;
        goto L12
    L13:
        r3.add(new String(r7, r5, r7.length - r5));
        return (String[]) r3.toArray(new String[r3.size()]);
    }

    public void addColorAttributes(String... r3) {
        addAttributes(ConstraintAttribute.AttributeType.COLOR_TYPE, r3);
    }

    public void addFloatAttributes(String... r3) {
        addAttributes(ConstraintAttribute.AttributeType.FLOAT_TYPE, r3);
    }

    public void addIntAttributes(String... r3) {
        addAttributes(ConstraintAttribute.AttributeType.INT_TYPE, r3);
    }

    public void addStringAttributes(String... r3) {
        addAttributes(ConstraintAttribute.AttributeType.STRING_TYPE, r3);
    }

    public void addToHorizontalChain(int r15, int r16, int r17) {
        if (r16 != 0) goto L5;
        int r6 = 1;
    L6:
        connect(r15, 1, r16, r6, 0);
        if (r17 != 0) goto L9;
        int r12 = 2;
    L10:
        connect(r15, 2, r17, r12, 0);
        if (r16 == 0) goto L13;
        connect(r16, 2, r15, 1, 0);
    L13:
        if (r17 == 0) goto L16;
        connect(r17, 1, r15, 2, 0);
        return;
    L16:
        return;
    L9:
        r12 = 1;
        goto L10
    L5:
        r6 = 2;
        goto L6
    }

    public void addToHorizontalChainRTL(int r15, int r16, int r17) {
        if (r16 != 0) goto L5;
        int r6 = 6;
    L6:
        connect(r15, 6, r16, r6, 0);
        if (r17 != 0) goto L9;
        int r12 = 7;
    L10:
        connect(r15, 7, r17, r12, 0);
        if (r16 == 0) goto L13;
        connect(r16, 7, r15, 6, 0);
    L13:
        if (r17 == 0) goto L16;
        connect(r17, 6, r15, 7, 0);
        return;
    L16:
        return;
    L9:
        r12 = 6;
        goto L10
    L5:
        r6 = 7;
        goto L6
    }

    public void addToVerticalChain(int r15, int r16, int r17) {
        if (r16 != 0) goto L5;
        int r6 = 3;
    L6:
        connect(r15, 3, r16, r6, 0);
        if (r17 != 0) goto L9;
        int r12 = 4;
    L10:
        connect(r15, 4, r17, r12, 0);
        if (r16 == 0) goto L13;
        connect(r16, 4, r15, 3, 0);
    L13:
        if (r17 == 0) goto L16;
        connect(r17, 3, r15, 4, 0);
        return;
    L16:
        return;
    L9:
        r12 = 3;
        goto L10
    L5:
        r6 = 4;
        goto L6
    }

    public void applyCustomAttributes(ConstraintLayout r7) {
        int r3 = r7.getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L21;
        View r5 = r7.getChildAt(r4);
        int r6 = r5.getId();
        if (this.mConstraints.containsKey(Integer.valueOf(r6)) == true) goto L8;
        Log.w(TAG, "id unknown " + Debug.getName(r5));
    L20:
        r4 = r4 + 1;
        goto L3
    L8:
        if (this.mForceId == false) goto L15;
        if (r6 != (-1)) goto L15;
        throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
    L15:
        if (this.mConstraints.containsKey(Integer.valueOf(r6)) == false) goto L20;
        Constraint r8 = this.mConstraints.get(Integer.valueOf(r6));
        if (r8 == null) goto L20;
        ConstraintAttribute.setAttributes(r5, r8.mCustomConstraints);
        goto L20
    }

    public void applyDeltaFrom(ConstraintSet r6) {
        Iterator<Constraint> r7 = r6.mConstraints.values().iterator();
    L4:
        if (r7.hasNext() == false) goto L20;
        Constraint r3 = r7.next();
        if (r3.mDelta == null) goto L4;
        if (r3.mTargetString == null) goto L10;
        Iterator<Integer> r4 = this.mConstraints.keySet().iterator();
    L13:
        if (r4.hasNext() == false) goto L4;
        Constraint r5 = getConstraint(r4.next().intValue());
        String r8 = r5.layout.mConstraintTag;
        if (r8 == null) goto L13;
        if (r3.mTargetString.matches(r8) == false) goto L13;
        r3.mDelta.applyDelta(r5);
        HashMap r9 = (HashMap) r3.mCustomConstraints.clone();
        r5.mCustomConstraints.putAll(r9);
        goto L13
    L10:
        Constraint r10 = getConstraint(r3.mViewId);
        r3.mDelta.applyDelta(r10);
        goto L4
    }

    public void applyTo(ConstraintLayout r3) {
        applyToInternal(r3, true);
        r3.setConstraintSet(null);
        r3.requestLayout();
    }

    public void applyToHelper(ConstraintHelper r4, ConstraintWidget r5, ConstraintLayout.LayoutParams r6, SparseArray<ConstraintWidget> r7) {
        int r3 = r4.getId();
        if (this.mConstraints.containsKey(Integer.valueOf(r3)) == false) goto L10;
        Constraint r8 = this.mConstraints.get(Integer.valueOf(r3));
        if (r8 != null) goto L7;
        return;
    L7:
        if ((r5 instanceof HelperWidget) == false) goto L12;
        r4.loadParameters(r8, (HelperWidget) r5, r6, r7);
        return;
    L12:
        return;
    }

    void applyToInternal(ConstraintLayout r12, boolean r13) {
        int r3 = r12.getChildCount();
        HashSet r4 = new HashSet(this.mConstraints.keySet());
        int r5 = 0;
        int r6 = 0;
    L4:
        if (r6 >= r3) goto L55;
        View r7 = r12.getChildAt(r6);
        int r8 = r7.getId();
        if (this.mConstraints.containsKey(Integer.valueOf(r8)) == true) goto L9;
        Log.w(TAG, "id unknown " + Debug.getName(r7));
    L54:
        r6 = r6 + 1;
        goto L4
    L9:
        if (this.mForceId == false) goto L14;
        if (r8 != (-1)) goto L14;
        throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
    L14:
        if (r8 == (-1)) goto L54;
        if (this.mConstraints.containsKey(Integer.valueOf(r8)) == false) goto L53;
        r4.remove(Integer.valueOf(r8));
        Constraint r9 = this.mConstraints.get(Integer.valueOf(r8));
        if (r9 == null) goto L54;
        if ((r7 instanceof Barrier) == false) goto L29;
        r9.layout.mHelperType = 1;
        Barrier r10 = (Barrier) r7;
        r10.setId(r8);
        r10.setType(r9.layout.mBarrierDirection);
        r10.setMargin(r9.layout.mBarrierMargin);
        r10.setAllowsGoneWidget(r9.layout.mBarrierAllowsGoneWidgets);
        Layout r11 = r9.layout;
        int[] r14 = r11.mReferenceIds;
        if (r14 == null) goto L26;
        r10.setReferencedIds(r14);
        goto L29
    L26:
        String r15 = r11.mReferenceIdString;
        if (r15 == null) goto L29;
        r11.mReferenceIds = convertReferenceString(r10, r15);
        r10.setReferencedIds(r9.layout.mReferenceIds);
    L29:
        ConstraintLayout.LayoutParams r16 = (ConstraintLayout.LayoutParams) r7.getLayoutParams();
        r16.validate();
        r9.applyTo(r16);
        if (r13 == false) goto L32;
        ConstraintAttribute.setAttributes(r7, r9.mCustomConstraints);
    L32:
        r7.setLayoutParams(r16);
        PropertySet r17 = r9.propertySet;
        if (r17.mVisibilityMode != 0) goto L35;
        r7.setVisibility(r17.visibility);
    L35:
        r7.setAlpha(r9.propertySet.alpha);
        r7.setRotation(r9.transform.rotation);
        r7.setRotationX(r9.transform.rotationX);
        r7.setRotationY(r9.transform.rotationY);
        r7.setScaleX(r9.transform.scaleX);
        r7.setScaleY(r9.transform.scaleY);
        Transform r18 = r9.transform;
        if (r18.transformPivotTarget == (-1)) goto L45;
        View r19 = ((View) r7.getParent()).findViewById(r9.transform.transformPivotTarget);
        if (r19 == null) goto L50;
        float r20 = (r19.getTop() + r19.getBottom()) / 2.0f;
        float r21 = (r19.getLeft() + r19.getRight()) / 2.0f;
        if ((r7.getRight() - r7.getLeft()) <= 0) goto L50;
        if ((r7.getBottom() - r7.getTop()) <= 0) goto L50;
        float r22 = r21 - r7.getLeft();
        float r23 = r20 - r7.getTop();
        r7.setPivotX(r22);
        r7.setPivotY(r23);
    L50:
        r7.setTranslationX(r9.transform.translationX);
        r7.setTranslationY(r9.transform.translationY);
        r7.setTranslationZ(r9.transform.translationZ);
        Transform r24 = r9.transform;
        if (r24.applyElevation == false) goto L54;
        r7.setElevation(r24.elevation);
        goto L54
    L45:
        if (Float.isNaN(r18.transformPivotX) == true) goto L48;
        r7.setPivotX(r9.transform.transformPivotX);
    L48:
        if (Float.isNaN(r9.transform.transformPivotY) == true) goto L50;
        r7.setPivotY(r9.transform.transformPivotY);
        goto L50
    L53:
        Log.v(TAG, "WARNING NO CONSTRAINTS for view " + r8);
        goto L54
    L55:
        Iterator r110 = r4.iterator();
    L57:
        if (r110.hasNext() == false) goto L73;
        Integer r25 = (Integer) r110.next();
        Constraint r26 = this.mConstraints.get(r25);
        if (r26 == null) goto L57;
        if (r26.layout.mHelperType != 1) goto L71;
        Barrier r27 = new Barrier(r12.getContext());
        r27.setId(r25.intValue());
        Layout r28 = r26.layout;
        int[] r29 = r28.mReferenceIds;
        if (r29 == null) goto L66;
        r27.setReferencedIds(r29);
    L69:
        r27.setType(r26.layout.mBarrierDirection);
        r27.setMargin(r26.layout.mBarrierMargin);
        ConstraintLayout.LayoutParams r30 = r12.generateDefaultLayoutParams();
        r27.validateParams();
        r26.applyTo(r30);
        r12.addView(r27, r30);
        goto L71
    L66:
        String r31 = r28.mReferenceIdString;
        if (r31 == null) goto L69;
        r28.mReferenceIds = convertReferenceString(r27, r31);
        r27.setReferencedIds(r26.layout.mReferenceIds);
    L71:
        if (r26.layout.mIsGuideline == false) goto L57;
        View r32 = new Guideline(r12.getContext());
        r32.setId(r25.intValue());
        ConstraintLayout.LayoutParams r33 = r12.generateDefaultLayoutParams();
        r26.applyTo(r33);
        r12.addView(r32, r33);
    L73:
        if (r5 >= r3) goto L78;
        View r111 = r12.getChildAt(r5);
        if ((r111 instanceof ConstraintHelper) == false) goto L77;
        ((ConstraintHelper) r111).applyLayoutFeaturesInConstraintSet(r12);
    L77:
        r5 = r5 + 1;
        goto L73
    }

    public void applyToLayoutParams(int r3, ConstraintLayout.LayoutParams r4) {
        if (this.mConstraints.containsKey(Integer.valueOf(r3)) == false) goto L8;
        Constraint r5 = this.mConstraints.get(Integer.valueOf(r3));
        if (r5 == null) goto L9;
        r5.applyTo(r4);
        return;
    L9:
        return;
    }

    public void applyToWithoutCustom(ConstraintLayout r3) {
        applyToInternal(r3, false);
        r3.setConstraintSet(null);
    }

    public void center(int r8, int r9, int r10, int r11, int r12, int r13, int r14, float r15) {
        if (r11 < 0) goto L36;
        if (r14 < 0) goto L34;
        if (r15 <= 0.0f) goto L32;
        if (r15 > 1.0f) goto L32;
        if (r10 == 1) goto L27;
        if (r10 == 2) goto L27;
        if (r10 == 6) goto L23;
        if (r10 == 7) goto L23;
        connect(r8, 3, r9, r10, r11);
        connect(r8, 4, r12, r13, r14);
        Constraint r16 = this.mConstraints.get(Integer.valueOf(r8));
        if (r16 == null) goto L37;
        r16.layout.verticalBias = r15;
        return;
    L37:
        return;
    L23:
        connect(r8, 6, r9, r10, r11);
        connect(r8, 7, r12, r13, r14);
        Constraint r17 = this.mConstraints.get(Integer.valueOf(r8));
        if (r17 == null) goto L38;
        r17.layout.horizontalBias = r15;
        return;
    L38:
        return;
    L27:
        connect(r8, 1, r9, r10, r11);
        connect(r8, 2, r12, r13, r14);
        Constraint r18 = this.mConstraints.get(Integer.valueOf(r8));
        if (r18 == null) goto L39;
        r18.layout.horizontalBias = r15;
        return;
    L39:
        return;
    L32:
        throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
    L34:
        throw new IllegalArgumentException("margin must be > 0");
    L36:
        throw new IllegalArgumentException("margin must be > 0");
    }

    public void centerHorizontally(int r7, int r8, int r9, int r10, int r11, int r12, int r13, float r14) {
        connect(r7, 1, r8, r9, r10);
        connect(r7, 2, r11, r12, r13);
        Constraint r15 = this.mConstraints.get(Integer.valueOf(r7));
        if (r15 == null) goto L6;
        r15.layout.horizontalBias = r14;
        return;
    }

    public void centerHorizontallyRtl(int r7, int r8, int r9, int r10, int r11, int r12, int r13, float r14) {
        connect(r7, 6, r8, r9, r10);
        connect(r7, 7, r11, r12, r13);
        Constraint r15 = this.mConstraints.get(Integer.valueOf(r7));
        if (r15 == null) goto L6;
        r15.layout.horizontalBias = r14;
        return;
    }

    public void centerVertically(int r7, int r8, int r9, int r10, int r11, int r12, int r13, float r14) {
        connect(r7, 3, r8, r9, r10);
        connect(r7, 4, r11, r12, r13);
        Constraint r15 = this.mConstraints.get(Integer.valueOf(r7));
        if (r15 == null) goto L6;
        r15.layout.verticalBias = r14;
        return;
    }

    public void clear(int r3) {
        this.mConstraints.remove(Integer.valueOf(r3));
    }

    public void clone(Context r3, int r4) {
        clone((ConstraintLayout) LayoutInflater.from(r3).inflate(r4, null));
    }

    public void connect(int r10, int r11, int r12, int r13, int r14) {
        if (this.mConstraints.containsKey(Integer.valueOf(r10)) == true) goto L5;
        this.mConstraints.put(Integer.valueOf(r10), new Constraint());
    L5:
        Constraint r15 = this.mConstraints.get(Integer.valueOf(r10));
        if (r15 != null) goto L9;
        return;
    L9:
        switch(r11) {
            case 1: goto L64;
            case 2: goto L56;
            case 3: goto L48;
            case 4: goto L40;
            case 5: goto L29;
            case 6: goto L20;
            case 7: goto L12;
            default: goto L11;
        };
    L12:
        if (r13 != 7) goto L14;
        Layout r16 = r15.layout;
        r16.endToEnd = r12;
        r16.endToStart = -1;
    L16:
        r15.layout.endMargin = r14;
        return;
    L14:
        if (r13 != 6) goto L19;
        Layout r17 = r15.layout;
        r17.endToStart = r12;
        r17.endToEnd = -1;
        goto L16
    L19:
        throw new IllegalArgumentException("right to " + sideToString(r13) + " undefined");
    L20:
        if (r13 != 6) goto L22;
        Layout r18 = r15.layout;
        r18.startToStart = r12;
        r18.startToEnd = -1;
    L24:
        r15.layout.startMargin = r14;
        return;
    L22:
        if (r13 != 7) goto L27;
        Layout r19 = r15.layout;
        r19.startToEnd = r12;
        r19.startToStart = -1;
        goto L24
    L27:
        throw new IllegalArgumentException("right to " + sideToString(r13) + " undefined");
    L40:
        if (r13 != 4) goto L42;
        Layout r110 = r15.layout;
        r110.bottomToBottom = r12;
        r110.bottomToTop = -1;
        r110.baselineToBaseline = -1;
        r110.baselineToTop = -1;
        r110.baselineToBottom = -1;
    L44:
        r15.layout.bottomMargin = r14;
        return;
    L42:
        if (r13 != 3) goto L47;
        Layout r111 = r15.layout;
        r111.bottomToTop = r12;
        r111.bottomToBottom = -1;
        r111.baselineToBaseline = -1;
        r111.baselineToTop = -1;
        r111.baselineToBottom = -1;
        goto L44
    L47:
        throw new IllegalArgumentException("right to " + sideToString(r13) + " undefined");
    L48:
        if (r13 != 3) goto L50;
        Layout r112 = r15.layout;
        r112.topToTop = r12;
        r112.topToBottom = -1;
        r112.baselineToBaseline = -1;
        r112.baselineToTop = -1;
        r112.baselineToBottom = -1;
    L52:
        r15.layout.topMargin = r14;
        return;
    L50:
        if (r13 != 4) goto L55;
        Layout r113 = r15.layout;
        r113.topToBottom = r12;
        r113.topToTop = -1;
        r113.baselineToBaseline = -1;
        r113.baselineToTop = -1;
        r113.baselineToBottom = -1;
        goto L52
    L55:
        throw new IllegalArgumentException("right to " + sideToString(r13) + " undefined");
    L56:
        if (r13 != 1) goto L58;
        Layout r114 = r15.layout;
        r114.rightToLeft = r12;
        r114.rightToRight = -1;
    L60:
        r15.layout.rightMargin = r14;
        return;
    L58:
        if (r13 != 2) goto L63;
        Layout r115 = r15.layout;
        r115.rightToRight = r12;
        r115.rightToLeft = -1;
        goto L60
    L63:
        throw new IllegalArgumentException("right to " + sideToString(r13) + " undefined");
    L64:
        if (r13 != 1) goto L66;
        Layout r116 = r15.layout;
        r116.leftToLeft = r12;
        r116.leftToRight = -1;
    L68:
        r15.layout.leftMargin = r14;
        return;
    L66:
        if (r13 != 2) goto L71;
        Layout r117 = r15.layout;
        r117.leftToRight = r12;
        r117.leftToLeft = -1;
        goto L68
    L71:
        throw new IllegalArgumentException("Left to " + sideToString(r13) + " undefined");
    L11:
        throw new IllegalArgumentException(sideToString(r11) + " to " + sideToString(r13) + " unknown");
    L29:
        if (r13 != 5) goto L32;
        Layout r118 = r15.layout;
        r118.baselineToBaseline = r12;
        r118.bottomToBottom = -1;
        r118.bottomToTop = -1;
        r118.topToTop = -1;
        r118.topToBottom = -1;
        return;
    L32:
        if (r13 != 3) goto L35;
        Layout r119 = r15.layout;
        r119.baselineToTop = r12;
        r119.bottomToBottom = -1;
        r119.bottomToTop = -1;
        r119.topToTop = -1;
        r119.topToBottom = -1;
        return;
    L35:
        if (r13 != 4) goto L39;
        Layout r120 = r15.layout;
        r120.baselineToBottom = r12;
        r120.bottomToBottom = -1;
        r120.bottomToTop = -1;
        r120.topToTop = -1;
        r120.topToBottom = -1;
        return;
    L39:
        throw new IllegalArgumentException("right to " + sideToString(r13) + " undefined");
    }

    public void constrainCircle(int r3, int r4, int r5, float r6) {
        Layout r7 = get(r3).layout;
        r7.circleConstraint = r4;
        r7.circleRadius = r5;
        r7.circleAngle = r6;
    }

    public void constrainDefaultHeight(int r3, int r4) {
        get(r3).layout.heightDefault = r4;
    }

    public void constrainDefaultWidth(int r3, int r4) {
        get(r3).layout.widthDefault = r4;
    }

    public void constrainHeight(int r3, int r4) {
        get(r3).layout.mHeight = r4;
    }

    public void constrainMaxHeight(int r3, int r4) {
        get(r3).layout.heightMax = r4;
    }

    public void constrainMaxWidth(int r3, int r4) {
        get(r3).layout.widthMax = r4;
    }

    public void constrainMinHeight(int r3, int r4) {
        get(r3).layout.heightMin = r4;
    }

    public void constrainMinWidth(int r3, int r4) {
        get(r3).layout.widthMin = r4;
    }

    public void constrainPercentHeight(int r3, float r4) {
        get(r3).layout.heightPercent = r4;
    }

    public void constrainPercentWidth(int r3, float r4) {
        get(r3).layout.widthPercent = r4;
    }

    public void constrainWidth(int r3, int r4) {
        get(r3).layout.mWidth = r4;
    }

    public void constrainedHeight(int r3, boolean r4) {
        get(r3).layout.constrainedHeight = r4;
    }

    public void constrainedWidth(int r3, boolean r4) {
        get(r3).layout.constrainedWidth = r4;
    }

    public void create(int r3, int r4) {
        Layout r5 = get(r3).layout;
        r5.mIsGuideline = true;
        r5.orientation = r4;
    }

    public void createBarrier(int r3, int r4, int r5, int... r6) {
        Layout r7 = get(r3).layout;
        r7.mHelperType = 1;
        r7.mBarrierDirection = r4;
        r7.mBarrierMargin = r5;
        r7.mIsGuideline = false;
        r7.mReferenceIds = r6;
    }

    public void createHorizontalChain(int r11, int r12, int r13, int r14, int[] r15, float[] r16, int r17) {
        createHorizontalChain(r11, r12, r13, r14, r15, r16, r17, 1, 2);
    }

    public void createHorizontalChainRtl(int r11, int r12, int r13, int r14, int[] r15, float[] r16, int r17) {
        createHorizontalChain(r11, r12, r13, r14, r15, r16, r17, 6, 7);
    }

    public void createVerticalChain(int r12, int r13, int r14, int r15, int[] r16, float[] r17, int r18) {
        if (r16.length < 2) goto L23;
        if (r17 == null) goto L11;
        if (r17.length == r16.length) goto L11;
        throw new IllegalArgumentException("must have 2 or more widgets in a chain");
    L11:
        if (r17 == null) goto L13;
        get(r16[0]).layout.verticalWeight = r17[0];
    L13:
        get(r16[0]).layout.verticalChainStyle = r18;
        connect(r16[0], 3, r12, r13, 0);
        int r9 = 1;
    L15:
        if (r9 >= r16.length) goto L20;
        int r10 = r9 - 1;
        connect(r16[r9], 3, r16[r10], 4, 0);
        connect(r16[r10], 4, r16[r9], 3, 0);
        if (r17 == null) goto L19;
        get(r16[r9]).layout.verticalWeight = r17[r9];
    L19:
        r9 = r9 + 1;
        goto L15
    L20:
        connect(r16[r16.length - 1], 4, r14, r15, 0);
        return;
    L23:
        throw new IllegalArgumentException("must have 2 or more widgets in a chain");
    }

    public void dump(MotionScene r7, int... r8) {
        Set<Integer> r3 = this.mConstraints.keySet();
        int r4 = 0;
        if (r8.length == 0) goto L7;
        HashSet r5 = new HashSet();
        int r6 = r8.length;
        int r9 = 0;
    L5:
        if (r9 >= r6) goto L8;
        r5.add(Integer.valueOf(r8[r9]));
        r9 = r9 + 1;
    L8:
        System.out.println(r5.size() + " constraints");
        StringBuilder r10 = new StringBuilder();
        Integer[] r11 = (Integer[]) r5.toArray(new Integer[0]);
        int r12 = r11.length;
    L9:
        if (r4 >= r12) goto L15;
        Integer r13 = r11[r4];
        Constraint r14 = this.mConstraints.get(r13);
        if (r14 == null) goto L14;
        r10.append("<Constraint id=");
        r10.append(r13);
        r10.append(" \n");
        r14.layout.dump(r7, r10);
        r10.append("/>\n");
    L14:
        r4 = r4 + 1;
        goto L9
    L15:
        System.out.println(r10.toString());
        return;
    L7:
        r5 = new HashSet(r3);
        goto L8
    }

    public boolean getApplyElevation(int r3) {
        return get(r3).transform.applyElevation;
    }

    public Constraint getConstraint(int r3) {
        if (this.mConstraints.containsKey(Integer.valueOf(r3)) == true) goto L5;
        return null;
    L5:
        return this.mConstraints.get(Integer.valueOf(r3));
    }

    public HashMap<String, ConstraintAttribute> getCustomAttributeSet() {
        return this.mSavedAttributes;
    }

    public int getHeight(int r3) {
        return get(r3).layout.mHeight;
    }

    public int[] getKnownIds() {
        int r3 = 0;
        Integer[] r4 = (Integer[]) this.mConstraints.keySet().toArray(new Integer[0]);
        int r5 = r4.length;
        int[] r6 = new int[r5];
    L3:
        if (r3 >= r5) goto L5;
        r6[r3] = r4[r3].intValue();
        r3 = r3 + 1;
        goto L3
    L5:
        return r6;
    }

    public Constraint getParameters(int r3) {
        return get(r3);
    }

    public int[] getReferencedIds(int r3) {
        int[] r4 = get(r3).layout.mReferenceIds;
        if (r4 != null) goto L7;
        return new int[0];
    L7:
        return Arrays.copyOf(r4, r4.length);
    }

    public String[] getStateLabels() {
        String[] r3 = this.mMatchLabels;
        return (String[]) Arrays.copyOf(r3, r3.length);
    }

    public int getVisibility(int r3) {
        return get(r3).propertySet.visibility;
    }

    public int getVisibilityMode(int r3) {
        return get(r3).propertySet.mVisibilityMode;
    }

    public int getWidth(int r3) {
        return get(r3).layout.mWidth;
    }

    public boolean isForceId() {
        return this.mForceId;
    }

    public boolean isValidateOnParse() {
        return this.mValidate;
    }

    public void load(Context r8, int r9) {
        XmlResourceParser r3 = r8.getResources().getXml(r9);
        int r4 = r3.getEventType();     // Catch: IOException -> L12 XmlPullParserException -> L14
    L5:
        if (r4 == 1) goto L29;
        if (r4 != 2) goto L17;
        String r5 = r3.getName();     // Catch: IOException -> L12 XmlPullParserException -> L14
        Constraint r6 = fillFromAttributeList(r8, Xml.asAttributeSet(r3), false);     // Catch: IOException -> L12 XmlPullParserException -> L14
        if (r5.equalsIgnoreCase("Guideline") == false) goto L16;
        r6.layout.mIsGuideline = true;     // Catch: IOException -> L12 XmlPullParserException -> L14
    L16:
        this.mConstraints.put(Integer.valueOf(r6.mViewId), r6);     // Catch: IOException -> L12 XmlPullParserException -> L14
    L17:
        r4 = r3.next();     // Catch: IOException -> L12 XmlPullParserException -> L14
    L29:
        return;
    L12:
        e = move-exception;
        Log.e(TAG, "Error parsing resource: " + r9, e);
        return;
    L14:
        e = move-exception;
        Log.e(TAG, "Error parsing resource: " + r9, e);
    }

    public boolean matchesLabels(String... r9) {
        int r3 = r9.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L11;
        String r5 = r9[r4];
        String[] r6 = this.mMatchLabels;
        int r7 = r6.length;
        int r8 = 0;
    L5:
        if (r8 >= r7) goto L10;
        if (r6[r8].equals(r5) == true) goto L8;
        r8 = r8 + 1;
        goto L5
    L8:
        r4 = r4 + 1;
        goto L3
    L10:
        return false;
    L11:
        return true;
    }

    public void parseColorAttributes(Constraint r6, String r7) {
        String[] r8 = r7.split(",");
        int r3 = 0;
    L4:
        if (r3 >= r8.length) goto L10;
        String[] r4 = r8[r3].split("=");
        if (r4.length == 2) goto L8;
        Log.w(TAG, " Unable to parse " + r8[r3]);
    L9:
        r3 = r3 + 1;
        goto L4
    L8:
        Constraint.access$1000(r6, r4[0], Color.parseColor(r4[1]));
        goto L9
    }

    public void parseFloatAttributes(Constraint r6, String r7) {
        String[] r8 = r7.split(",");
        int r3 = 0;
    L4:
        if (r3 >= r8.length) goto L10;
        String[] r4 = r8[r3].split("=");
        if (r4.length == 2) goto L8;
        Log.w(TAG, " Unable to parse " + r8[r3]);
    L9:
        r3 = r3 + 1;
        goto L4
    L8:
        Constraint.access$1100(r6, r4[0], Float.parseFloat(r4[1]));
        goto L9
    }

    public void parseIntAttributes(Constraint r6, String r7) {
        String[] r8 = r7.split(",");
        int r3 = 0;
    L4:
        if (r3 >= r8.length) goto L10;
        String[] r4 = r8[r3].split("=");
        if (r4.length == 2) goto L8;
        Log.w(TAG, " Unable to parse " + r8[r3]);
    L9:
        r3 = r3 + 1;
        goto L4
    L8:
        Constraint.access$1100(r6, r4[0], Integer.decode(r4[1]).intValue());
        goto L9
    }

    public void parseStringAttributes(Constraint r6, String r7) {
        String[] r8 = splitString(r7);
        int r3 = 0;
    L4:
        if (r3 >= r8.length) goto L6;
        String[] r4 = r8[r3].split("=");
        Log.w(TAG, " Unable to parse " + r8[r3]);
        Constraint.access$1200(r6, r4[0], r4[1]);
        r3 = r3 + 1;
        goto L4
    }

    public void readFallback(ConstraintSet r8) {
        Iterator<Integer> r3 = r8.mConstraints.keySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L29;
        Integer r4 = r3.next();
        r4.intValue();
        Constraint r5 = r8.mConstraints.get(r4);
        if (this.mConstraints.containsKey(r4) == true) goto L8;
        this.mConstraints.put(r4, new Constraint());
    L8:
        Constraint r6 = this.mConstraints.get(r4);
        if (r6 == null) goto L4;
        Layout r7 = r6.layout;
        if (r7.mApply == true) goto L14;
        r7.copyFrom(r5.layout);
    L14:
        PropertySet r9 = r6.propertySet;
        if (r9.mApply == true) goto L17;
        r9.copyFrom(r5.propertySet);
    L17:
        Transform r10 = r6.transform;
        if (r10.mApply == true) goto L20;
        r10.copyFrom(r5.transform);
    L20:
        Motion r11 = r6.motion;
        if (r11.mApply == true) goto L23;
        r11.copyFrom(r5.motion);
    L23:
        Iterator<String> r12 = r5.mCustomConstraints.keySet().iterator();
    L25:
        if (r12.hasNext() == false) goto L4;
        String r13 = r12.next();
        if (r6.mCustomConstraints.containsKey(r13) == true) goto L25;
        r6.mCustomConstraints.put(r13, r5.mCustomConstraints.get(r13));
        goto L25
    }

    public void removeAttribute(String r3) {
        this.mSavedAttributes.remove(r3);
    }

    public void removeFromHorizontalChain(int r14) {
        if (this.mConstraints.containsKey(Integer.valueOf(r14)) == false) goto L40;
        Constraint r3 = this.mConstraints.get(Integer.valueOf(r14));
        if (r3 == null) goto L40;
        Layout r4 = r3.layout;
        int r5 = r4.leftToRight;
        int r6 = r4.rightToLeft;
        if (r5 != (-1)) goto L28;
        if (r6 != (-1)) goto L28;
        int r7 = r4.startToEnd;
        int r8 = r4.endToStart;
        if (r7 != (-1)) goto L16;
        if (r8 != (-1)) goto L16;
    L26:
        clear(r14, 6);
        clear(r14, 7);
        return;
    L16:
        if (r7 == (-1)) goto L19;
        if (r8 == (-1)) goto L19;
        connect(r7, 7, r8, 6, 0);
        connect(r8, 6, r5, 7, 0);
    L19:
        if (r8 == (-1)) goto L26;
        int r9 = r4.rightToRight;
        if (r9 == (-1)) goto L23;
        connect(r5, 7, r9, 7, 0);
        goto L26
    L23:
        int r10 = r4.leftToLeft;
        if (r10 == (-1)) goto L26;
        connect(r8, 6, r10, 6, 0);
    L28:
        if (r5 == (-1)) goto L31;
        if (r6 == (-1)) goto L31;
        connect(r5, 2, r6, 1, 0);
        connect(r6, 1, r5, 2, 0);
    L38:
        clear(r14, 1);
        clear(r14, 2);
        return;
    L31:
        int r11 = r4.rightToRight;
        if (r11 == (-1)) goto L34;
        connect(r5, 2, r11, 2, 0);
        goto L38
    L34:
        int r12 = r4.leftToLeft;
        if (r12 == (-1)) goto L38;
        connect(r6, 1, r12, 1, 0);
    }

    public void removeFromVerticalChain(int r10) {
        if (this.mConstraints.containsKey(Integer.valueOf(r10)) == false) goto L21;
        Constraint r3 = this.mConstraints.get(Integer.valueOf(r10));
        if (r3 != null) goto L7;
        return;
    L7:
        Layout r4 = r3.layout;
        int r5 = r4.topToBottom;
        int r6 = r4.bottomToTop;
        if (r5 != (-1)) goto L12;
        if (r6 == (-1)) goto L21;
    L12:
        if (r5 == (-1)) goto L15;
        if (r6 == (-1)) goto L15;
        connect(r5, 4, r6, 3, 0);
        connect(r6, 3, r5, 4, 0);
    L15:
        int r7 = r4.bottomToBottom;
        if (r7 == (-1)) goto L18;
        connect(r5, 4, r7, 4, 0);
        goto L21
    L18:
        int r8 = r4.topToTop;
        if (r8 == (-1)) goto L21;
        connect(r6, 3, r8, 3, 0);
    L21:
        clear(r10, 3);
        clear(r10, 4);
    }

    public void setAlpha(int r3, float r4) {
        get(r3).propertySet.alpha = r4;
    }

    public void setApplyElevation(int r3, boolean r4) {
        get(r3).transform.applyElevation = r4;
    }

    public void setBarrierType(int r3, int r4) {
        get(r3).layout.mHelperType = r4;
    }

    public void setColorValue(int r3, String r4, int r5) {
        Constraint.access$1000(get(r3), r4, r5);
    }

    public void setDimensionRatio(int r3, String r4) {
        get(r3).layout.dimensionRatio = r4;
    }

    public void setEditorAbsoluteX(int r3, int r4) {
        get(r3).layout.editorAbsoluteX = r4;
    }

    public void setEditorAbsoluteY(int r3, int r4) {
        get(r3).layout.editorAbsoluteY = r4;
    }

    public void setElevation(int r3, float r4) {
        get(r3).transform.elevation = r4;
        get(r3).transform.applyElevation = true;
    }

    public void setFloatValue(int r3, String r4, float r5) {
        Constraint.access$1100(get(r3), r4, r5);
    }

    public void setForceId(boolean r3) {
        this.mForceId = r3;
    }

    public void setGoneMargin(int r3, int r4, int r5) {
        Constraint r6 = get(r3);
        switch(r4) {
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L5;
        };
    L6:
        r6.layout.goneEndMargin = r5;
        return;
    L8:
        r6.layout.goneStartMargin = r5;
        return;
    L10:
        r6.layout.goneBaselineMargin = r5;
        return;
    L12:
        r6.layout.goneBottomMargin = r5;
        return;
    L14:
        r6.layout.goneTopMargin = r5;
        return;
    L16:
        r6.layout.goneRightMargin = r5;
        return;
    L18:
        r6.layout.goneLeftMargin = r5;
        return;
    L5:
        throw new IllegalArgumentException("unknown constraint");
    }

    public void setGuidelineBegin(int r3, int r4) {
        get(r3).layout.guideBegin = r4;
        get(r3).layout.guideEnd = -1;
        get(r3).layout.guidePercent = -1.0f;
    }

    public void setGuidelineEnd(int r3, int r4) {
        get(r3).layout.guideEnd = r4;
        get(r3).layout.guideBegin = -1;
        get(r3).layout.guidePercent = -1.0f;
    }

    public void setGuidelinePercent(int r3, float r4) {
        get(r3).layout.guidePercent = r4;
        get(r3).layout.guideEnd = -1;
        get(r3).layout.guideBegin = -1;
    }

    public void setHorizontalBias(int r3, float r4) {
        get(r3).layout.horizontalBias = r4;
    }

    public void setHorizontalChainStyle(int r3, int r4) {
        get(r3).layout.horizontalChainStyle = r4;
    }

    public void setHorizontalWeight(int r3, float r4) {
        get(r3).layout.horizontalWeight = r4;
    }

    public void setIntValue(int r3, String r4, int r5) {
        Constraint.access$900(get(r3), r4, r5);
    }

    public void setLayoutWrapBehavior(int r3, int r4) {
        if (r4 >= 0) goto L4;
        return;
    L4:
        if (r4 > 3) goto L8;
        get(r3).layout.mWrapBehavior = r4;
        return;
    }

    public void setMargin(int r3, int r4, int r5) {
        Constraint r6 = get(r3);
        switch(r4) {
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L5;
        };
    L6:
        r6.layout.endMargin = r5;
        return;
    L8:
        r6.layout.startMargin = r5;
        return;
    L10:
        r6.layout.baselineMargin = r5;
        return;
    L12:
        r6.layout.bottomMargin = r5;
        return;
    L14:
        r6.layout.topMargin = r5;
        return;
    L16:
        r6.layout.rightMargin = r5;
        return;
    L18:
        r6.layout.leftMargin = r5;
        return;
    L5:
        throw new IllegalArgumentException("unknown constraint");
    }

    public void setReferencedIds(int r3, int... r4) {
        get(r3).layout.mReferenceIds = r4;
    }

    public void setRotation(int r3, float r4) {
        get(r3).transform.rotation = r4;
    }

    public void setRotationX(int r3, float r4) {
        get(r3).transform.rotationX = r4;
    }

    public void setRotationY(int r3, float r4) {
        get(r3).transform.rotationY = r4;
    }

    public void setScaleX(int r3, float r4) {
        get(r3).transform.scaleX = r4;
    }

    public void setScaleY(int r3, float r4) {
        get(r3).transform.scaleY = r4;
    }

    public void setStateLabels(String r3) {
        this.mMatchLabels = r3.split(",");
        int r4 = 0;
    L3:
        String[] r5 = this.mMatchLabels;
        if (r4 >= r5.length) goto L6;
        r5[r4] = r5[r4].trim();
        r4 = r4 + 1;
        goto L3
    }

    public void setStateLabelsList(String... r3) {
        this.mMatchLabels = r3;
        int r4 = 0;
    L3:
        String[] r5 = this.mMatchLabels;
        if (r4 >= r5.length) goto L6;
        r5[r4] = r5[r4].trim();
        r4 = r4 + 1;
        goto L3
    }

    public void setStringValue(int r3, String r4, String r5) {
        Constraint.access$1200(get(r3), r4, r5);
    }

    public void setTransformPivot(int r3, float r4, float r5) {
        Transform r6 = get(r3).transform;
        r6.transformPivotY = r5;
        r6.transformPivotX = r4;
    }

    public void setTransformPivotX(int r3, float r4) {
        get(r3).transform.transformPivotX = r4;
    }

    public void setTransformPivotY(int r3, float r4) {
        get(r3).transform.transformPivotY = r4;
    }

    public void setTranslation(int r3, float r4, float r5) {
        Transform r6 = get(r3).transform;
        r6.translationX = r4;
        r6.translationY = r5;
    }

    public void setTranslationX(int r3, float r4) {
        get(r3).transform.translationX = r4;
    }

    public void setTranslationY(int r3, float r4) {
        get(r3).transform.translationY = r4;
    }

    public void setTranslationZ(int r3, float r4) {
        get(r3).transform.translationZ = r4;
    }

    public void setValidateOnParse(boolean r3) {
        this.mValidate = r3;
    }

    public void setVerticalBias(int r3, float r4) {
        get(r3).layout.verticalBias = r4;
    }

    public void setVerticalChainStyle(int r3, int r4) {
        get(r3).layout.verticalChainStyle = r4;
    }

    public void setVerticalWeight(int r3, float r4) {
        get(r3).layout.verticalWeight = r4;
    }

    public void setVisibility(int r3, int r4) {
        get(r3).propertySet.visibility = r4;
    }

    public void setVisibilityMode(int r3, int r4) {
        get(r3).propertySet.mVisibilityMode = r4;
    }

    public void writeState(Writer r4, ConstraintLayout r5, int r6) throws IOException {
        r4.write("\n---------------------------------------------\n");
        if ((r6 & 1) != 1) goto L5;
        new WriteXmlEngine(this, r4, r5, r6).writeLayout();
    L6:
        r4.write("\n---------------------------------------------\n");
        return;
    L5:
        new WriteJsonEngine(this, r4, r5, r6).writeLayout();
        goto L6
    }

    private void createHorizontalChain(int r12, int r13, int r14, int r15, int[] r16, float[] r17, int r18, int r19, int r20) {
        if (r16.length < 2) goto L23;
        if (r17 == null) goto L11;
        if (r17.length == r16.length) goto L11;
        throw new IllegalArgumentException("must have 2 or more widgets in a chain");
    L11:
        if (r17 == null) goto L13;
        get(r16[0]).layout.horizontalWeight = r17[0];
    L13:
        get(r16[0]).layout.horizontalChainStyle = r18;
        connect(r16[0], r19, r12, r13, -1);
        int r9 = 1;
    L15:
        if (r9 >= r16.length) goto L20;
        int r10 = r9 - 1;
        connect(r16[r9], r19, r16[r10], r20, -1);
        connect(r16[r10], r20, r16[r9], r19, -1);
        if (r17 == null) goto L19;
        get(r16[r9]).layout.horizontalWeight = r17[r9];
    L19:
        r9 = r9 + 1;
        goto L15
    L20:
        connect(r16[r16.length - 1], r20, r14, r15, -1);
        return;
    L23:
        throw new IllegalArgumentException("must have 2 or more widgets in a chain");
    }

    public void clear(int r4, int r5) {
        if (this.mConstraints.containsKey(Integer.valueOf(r4)) == false) goto L27;
        Constraint r6 = this.mConstraints.get(Integer.valueOf(r4));
        if (r6 != null) goto L8;
        return;
    L8:
        switch(r5) {
            case 1: goto L25;
            case 2: goto L23;
            case 3: goto L21;
            case 4: goto L19;
            case 5: goto L17;
            case 6: goto L15;
            case 7: goto L13;
            case 8: goto L11;
            default: goto L10;
        };
    L11:
        Layout r7 = r6.layout;
        r7.circleAngle = -1.0f;
        r7.circleRadius = -1;
        r7.circleConstraint = -1;
        return;
    L13:
        Layout r8 = r6.layout;
        r8.endToStart = -1;
        r8.endToEnd = -1;
        r8.endMargin = 0;
        r8.goneEndMargin = Integer.MIN_VALUE;
        return;
    L15:
        Layout r9 = r6.layout;
        r9.startToEnd = -1;
        r9.startToStart = -1;
        r9.startMargin = 0;
        r9.goneStartMargin = Integer.MIN_VALUE;
        return;
    L17:
        Layout r10 = r6.layout;
        r10.baselineToBaseline = -1;
        r10.baselineToTop = -1;
        r10.baselineToBottom = -1;
        r10.baselineMargin = 0;
        r10.goneBaselineMargin = Integer.MIN_VALUE;
        return;
    L19:
        Layout r11 = r6.layout;
        r11.bottomToTop = -1;
        r11.bottomToBottom = -1;
        r11.bottomMargin = 0;
        r11.goneBottomMargin = Integer.MIN_VALUE;
        return;
    L21:
        Layout r12 = r6.layout;
        r12.topToBottom = -1;
        r12.topToTop = -1;
        r12.topMargin = 0;
        r12.goneTopMargin = Integer.MIN_VALUE;
        return;
    L23:
        Layout r13 = r6.layout;
        r13.rightToRight = -1;
        r13.rightToLeft = -1;
        r13.rightMargin = -1;
        r13.goneRightMargin = Integer.MIN_VALUE;
        return;
    L25:
        Layout r14 = r6.layout;
        r14.leftToRight = -1;
        r14.leftToLeft = -1;
        r14.leftMargin = -1;
        r14.goneLeftMargin = Integer.MIN_VALUE;
        return;
    L10:
        throw new IllegalArgumentException("unknown constraint");
    }

    public void clone(ConstraintSet r5) {
        this.mConstraints.clear();
        Iterator<Integer> r3 = r5.mConstraints.keySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        Integer r4 = r3.next();
        Constraint r6 = r5.mConstraints.get(r4);
        if (r6 == null) goto L4;
        this.mConstraints.put(r4, r6.clone());
        goto L4
    }

    public void centerHorizontally(int r19, int r20) {
        if (r20 != 0) goto L5;
        center(r19, 0, 1, 0, 0, 2, 0, 0.5f);
        return;
    L5:
        center(r19, r20, 2, 0, r20, 1, 0, 0.5f);
    }

    public void centerHorizontallyRtl(int r19, int r20) {
        if (r20 != 0) goto L5;
        center(r19, 0, 6, 0, 0, 7, 0, 0.5f);
        return;
    L5:
        center(r19, r20, 7, 0, r20, 6, 0, 0.5f);
    }

    public void centerVertically(int r19, int r20) {
        if (r20 != 0) goto L5;
        center(r19, 0, 3, 0, 0, 4, 0, 0.5f);
        return;
    L5:
        center(r19, r20, 4, 0, r20, 3, 0, 0.5f);
    }

    public void clone(ConstraintLayout r11) {
        int r3 = r11.getChildCount();
        this.mConstraints.clear();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L29;
        View r5 = r11.getChildAt(r4);
        ConstraintLayout.LayoutParams r6 = (ConstraintLayout.LayoutParams) r5.getLayoutParams();
        int r7 = r5.getId();
        if (this.mForceId == false) goto L12;
        if (r7 != (-1)) goto L12;
        throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
    L12:
        if (this.mConstraints.containsKey(Integer.valueOf(r7)) == true) goto L14;
        this.mConstraints.put(Integer.valueOf(r7), new Constraint());
    L14:
        Constraint r8 = this.mConstraints.get(Integer.valueOf(r7));
        if (r8 == null) goto L28;
        r8.mCustomConstraints = ConstraintAttribute.extractAttributes(this.mSavedAttributes, r5);
        Constraint.access$000(r8, r7, r6);
        r8.propertySet.visibility = r5.getVisibility();
        r8.propertySet.alpha = r5.getAlpha();
        r8.transform.rotation = r5.getRotation();
        r8.transform.rotationX = r5.getRotationX();
        r8.transform.rotationY = r5.getRotationY();
        r8.transform.scaleX = r5.getScaleX();
        r8.transform.scaleY = r5.getScaleY();
        float r9 = r5.getPivotX();
        float r10 = r5.getPivotY();
        if (r9 == 0.0d) goto L20;
    L21:
        Transform r12 = r8.transform;
        r12.transformPivotX = r9;
        r12.transformPivotY = r10;
    L22:
        r8.transform.translationX = r5.getTranslationX();
        r8.transform.translationY = r5.getTranslationY();
        r8.transform.translationZ = r5.getTranslationZ();
        Transform r13 = r8.transform;
        if (r13.applyElevation == false) goto L26;
        r13.elevation = r5.getElevation();
    L26:
        if ((r5 instanceof Barrier) == false) goto L28;
        Barrier r14 = (Barrier) r5;
        r8.layout.mBarrierAllowsGoneWidgets = r14.getAllowsGoneWidget();
        r8.layout.mReferenceIds = r14.getReferencedIds();
        r8.layout.mBarrierDirection = r14.getType();
        r8.layout.mBarrierMargin = r14.getMargin();
        goto L28
    L20:
        if (r10 == 0.0d) goto L22;
    L28:
        r4 = r4 + 1;
        goto L3
    }

    public void load(Context r10, XmlPullParser r11) {
        int r3 = r11.getEventType();     // Catch: IOException -> L18 XmlPullParserException -> L20
        Constraint r4 = null;
    L5:
        if (r3 == 1) goto L123;
        if (r3 != 0) goto L8;
        r11.getName();     // Catch: IOException -> L18 XmlPullParserException -> L20
    L81:
        r3 = r11.next();     // Catch: IOException -> L18 XmlPullParserException -> L20
        goto L5
    L8:
        if (r3 != 2) goto L10;
        String r5 = r11.getName();     // Catch: IOException -> L18 XmlPullParserException -> L20
        switch(r5.hashCode()) {
            case -2025855158: goto L75;
            case -1984451626: goto L69;
            case -1962203927: goto L66;
            case -1269513683: goto L60;
            case -1238332596: goto L54;
            case -71750448: goto L51;
            case 366511058: goto L45;
            case 1331510167: goto L42;
            case 1791837707: goto L39;
            case 1803088381: goto L36;
            default: goto L81;
        };
    L36:
        if (r5.equals("Constraint") == false) goto L81;
        r4 = fillFromAttributeList(r10, Xml.asAttributeSet(r11), false);     // Catch: IOException -> L18 XmlPullParserException -> L20
        goto L81
    L39:
        if (r5.equals(ViewTransition.CUSTOM_ATTRIBUTE) == false) goto L81;
    L46:
        if (r4 == null) goto L49;
        ConstraintAttribute.parse(r10, r11, r4.mCustomConstraints);     // Catch: IOException -> L18 XmlPullParserException -> L20
        goto L81
    L49:
        throw new RuntimeException(ERROR_MESSAGE + r11.getLineNumber());     // Catch: IOException -> L18 XmlPullParserException -> L20
    L42:
        if (r5.equals("Barrier") == false) goto L81;
        r4 = fillFromAttributeList(r10, Xml.asAttributeSet(r11), false);     // Catch: IOException -> L18 XmlPullParserException -> L20
        r4.layout.mHelperType = 1;     // Catch: IOException -> L18 XmlPullParserException -> L20
        goto L81
    L45:
        if (r5.equals(ViewTransition.CUSTOM_METHOD) == false) goto L81;
    L51:
        if (r5.equals("Guideline") == false) goto L81;
        r4 = fillFromAttributeList(r10, Xml.asAttributeSet(r11), false);     // Catch: IOException -> L18 XmlPullParserException -> L20
        Layout r6 = r4.layout;     // Catch: IOException -> L18 XmlPullParserException -> L20
        r6.mIsGuideline = true;     // Catch: IOException -> L18 XmlPullParserException -> L20
        r6.mApply = true;     // Catch: IOException -> L18 XmlPullParserException -> L20
        goto L81
    L54:
        if (r5.equals("Transform") == false) goto L81;
        if (r4 == null) goto L58;
        r4.transform.fillFromAttributeList(r10, Xml.asAttributeSet(r11));     // Catch: IOException -> L18 XmlPullParserException -> L20
        goto L81
    L58:
        throw new RuntimeException(ERROR_MESSAGE + r11.getLineNumber());     // Catch: IOException -> L18 XmlPullParserException -> L20
    L60:
        if (r5.equals("PropertySet") == false) goto L81;
        if (r4 == null) goto L64;
        r4.propertySet.fillFromAttributeList(r10, Xml.asAttributeSet(r11));     // Catch: IOException -> L18 XmlPullParserException -> L20
        goto L81
    L64:
        throw new RuntimeException(ERROR_MESSAGE + r11.getLineNumber());     // Catch: IOException -> L18 XmlPullParserException -> L20
    L66:
        if (r5.equals(ViewTransition.CONSTRAINT_OVERRIDE) == false) goto L81;
        r4 = fillFromAttributeList(r10, Xml.asAttributeSet(r11), true);     // Catch: IOException -> L18 XmlPullParserException -> L20
        goto L81
    L69:
        if (r5.equals(TypedValues.MotionType.NAME) == false) goto L81;
        if (r4 == null) goto L73;
        r4.motion.fillFromAttributeList(r10, Xml.asAttributeSet(r11));     // Catch: IOException -> L18 XmlPullParserException -> L20
        goto L81
    L73:
        throw new RuntimeException(ERROR_MESSAGE + r11.getLineNumber());     // Catch: IOException -> L18 XmlPullParserException -> L20
    L75:
        if (r5.equals("Layout") == false) goto L81;
        if (r4 == null) goto L79;
        r4.layout.fillFromAttributeList(r10, Xml.asAttributeSet(r11));     // Catch: IOException -> L18 XmlPullParserException -> L20
        goto L81
    L79:
        throw new RuntimeException(ERROR_MESSAGE + r11.getLineNumber());     // Catch: IOException -> L18 XmlPullParserException -> L20
    L10:
        if (r3 != 3) goto L81;
        String r7 = r11.getName().toLowerCase(Locale.ROOT);     // Catch: IOException -> L18 XmlPullParserException -> L20
        switch(r7.hashCode()) {
            case -2075718416: goto L29;
            case -190376483: goto L26;
            case 426575017: goto L23;
            case 2146106725: goto L16;
            default: goto L81;
        };     // Catch: IOException -> L18 XmlPullParserException -> L20
    L16:
        if (r7.equals("constraintset") == false) goto L81;
        return;
    L23:
        if (r7.equals("constraintoverride") == false) goto L81;
    L30:
        this.mConstraints.put(Integer.valueOf(r4.mViewId), r4);     // Catch: IOException -> L18 XmlPullParserException -> L20
        r4 = null;
        goto L81
    L26:
        if (r7.equals("constraint") == false) goto L81;
    L29:
        if (r7.equals("guideline") == false) goto L81;
    L123:
        return;
    L18:
        e = move-exception;
        Log.e(TAG, "Error parsing XML resource", e);
        return;
    L20:
        e = move-exception;
        Log.e(TAG, "Error parsing XML resource", e);
    }

    public void readFallback(ConstraintLayout r11) {
        int r3 = r11.getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L39;
        View r5 = r11.getChildAt(r4);
        ConstraintLayout.LayoutParams r6 = (ConstraintLayout.LayoutParams) r5.getLayoutParams();
        int r7 = r5.getId();
        if (this.mForceId == false) goto L12;
        if (r7 != (-1)) goto L12;
        throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
    L12:
        if (this.mConstraints.containsKey(Integer.valueOf(r7)) == true) goto L14;
        this.mConstraints.put(Integer.valueOf(r7), new Constraint());
    L14:
        Constraint r8 = this.mConstraints.get(Integer.valueOf(r7));
        if (r8 == null) goto L38;
        if (r8.layout.mApply == true) goto L25;
        Constraint.access$000(r8, r7, r6);
        if ((r5 instanceof ConstraintHelper) == false) goto L24;
        r8.layout.mReferenceIds = ((ConstraintHelper) r5).getReferencedIds();
        if ((r5 instanceof Barrier) == false) goto L24;
        Barrier r9 = (Barrier) r5;
        r8.layout.mBarrierAllowsGoneWidgets = r9.getAllowsGoneWidget();
        r8.layout.mBarrierDirection = r9.getType();
        r8.layout.mBarrierMargin = r9.getMargin();
    L24:
        r8.layout.mApply = true;
    L25:
        PropertySet r10 = r8.propertySet;
        if (r10.mApply == true) goto L28;
        r10.visibility = r5.getVisibility();
        r8.propertySet.alpha = r5.getAlpha();
        r8.propertySet.mApply = true;
    L28:
        Transform r12 = r8.transform;
        if (r12.mApply == true) goto L38;
        r12.mApply = true;
        r12.rotation = r5.getRotation();
        r8.transform.rotationX = r5.getRotationX();
        r8.transform.rotationY = r5.getRotationY();
        r8.transform.scaleX = r5.getScaleX();
        r8.transform.scaleY = r5.getScaleY();
        float r13 = r5.getPivotX();
        float r14 = r5.getPivotY();
        if (r13 == 0.0d) goto L33;
    L34:
        Transform r15 = r8.transform;
        r15.transformPivotX = r13;
        r15.transformPivotY = r14;
    L35:
        r8.transform.translationX = r5.getTranslationX();
        r8.transform.translationY = r5.getTranslationY();
        r8.transform.translationZ = r5.getTranslationZ();
        Transform r16 = r8.transform;
        if (r16.applyElevation == false) goto L38;
        r16.elevation = r5.getElevation();
        goto L38
    L33:
        if (r14 == 0.0d) goto L35;
    L38:
        r4 = r4 + 1;
        goto L3
    }

    private static void setDeltaValue(Constraint r3, int r4, int r5) {
        if (r4 != 6) goto L5;
        r3.layout.editorAbsoluteX = r5;
        return;
    L5:
        if (r4 != 7) goto L7;
        r3.layout.editorAbsoluteY = r5;
        return;
    L7:
        if (r4 != 8) goto L9;
        r3.layout.endMargin = r5;
        return;
    L9:
        if (r4 != 27) goto L11;
        r3.layout.orientation = r5;
        return;
    L11:
        if (r4 != 28) goto L13;
        r3.layout.rightMargin = r5;
        return;
    L13:
        if (r4 != 41) goto L15;
        r3.layout.horizontalChainStyle = r5;
        return;
    L15:
        if (r4 != 42) goto L17;
        r3.layout.verticalChainStyle = r5;
        return;
    L17:
        if (r4 != 61) goto L19;
        r3.layout.circleConstraint = r5;
        return;
    L19:
        if (r4 != 62) goto L21;
        r3.layout.circleRadius = r5;
        return;
    L21:
        if (r4 != 72) goto L23;
        r3.layout.mBarrierDirection = r5;
        return;
    L23:
        if (r4 == 73) goto L99;
        switch(r4) {
            case 2: goto L97;
            case 11: goto L95;
            case 12: goto L93;
            case 13: goto L91;
            case 14: goto L89;
            case 15: goto L87;
            case 16: goto L85;
            case 17: goto L83;
            case 18: goto L81;
            case 31: goto L79;
            case 34: goto L77;
            case 38: goto L75;
            case 64: goto L73;
            case 66: goto L71;
            case 76: goto L69;
            case 78: goto L67;
            case 93: goto L65;
            case 94: goto L63;
            case 97: goto L61;
            default: goto L25;
        };
    L25:
        switch(r4) {
            case 21: goto L59;
            case 22: goto L57;
            case 23: goto L55;
            case 24: goto L53;
            default: goto L26;
        };
    L26:
        switch(r4) {
            case 54: goto L51;
            case 55: goto L49;
            case 56: goto L47;
            case 57: goto L45;
            case 58: goto L43;
            case 59: goto L41;
            default: goto L27;
        };
    L27:
        switch(r4) {
            case 82: goto L39;
            case 83: goto L37;
            case 84: goto L35;
            default: goto L28;
        };
    L28:
        switch(r4) {
            case 87: goto L121;
            case 88: goto L33;
            case 89: goto L31;
            default: goto L29;
        };
    L29:
        Log.w(TAG, "Unknown attribute 0x");
        return;
    L31:
        r3.motion.mQuantizeInterpolatorID = r5;
        return;
    L33:
        r3.motion.mQuantizeInterpolatorType = r5;
        return;
    L121:
        return;
    L35:
        r3.motion.mQuantizeMotionSteps = r5;
        return;
    L37:
        r3.transform.transformPivotTarget = r5;
        return;
    L39:
        r3.motion.mAnimateCircleAngleTo = r5;
        return;
    L41:
        r3.layout.heightMin = r5;
        return;
    L43:
        r3.layout.widthMin = r5;
        return;
    L45:
        r3.layout.heightMax = r5;
        return;
    L47:
        r3.layout.widthMax = r5;
        return;
    L49:
        r3.layout.heightDefault = r5;
        return;
    L51:
        r3.layout.widthDefault = r5;
        return;
    L53:
        r3.layout.leftMargin = r5;
        return;
    L55:
        r3.layout.mWidth = r5;
        return;
    L57:
        r3.propertySet.visibility = r5;
        return;
    L59:
        r3.layout.mHeight = r5;
        return;
    L61:
        r3.layout.mWrapBehavior = r5;
        return;
    L63:
        r3.layout.goneBaselineMargin = r5;
        return;
    L65:
        r3.layout.baselineMargin = r5;
        return;
    L67:
        r3.propertySet.mVisibilityMode = r5;
        return;
    L69:
        r3.motion.mPathMotionArc = r5;
        return;
    L71:
        r3.motion.mDrawPath = r5;
        return;
    L73:
        r3.motion.mAnimateRelativeTo = r5;
        return;
    L75:
        r3.mViewId = r5;
        return;
    L77:
        r3.layout.topMargin = r5;
        return;
    L79:
        r3.layout.startMargin = r5;
        return;
    L81:
        r3.layout.guideEnd = r5;
        return;
    L83:
        r3.layout.guideBegin = r5;
        return;
    L85:
        r3.layout.goneTopMargin = r5;
        return;
    L87:
        r3.layout.goneStartMargin = r5;
        return;
    L89:
        r3.layout.goneRightMargin = r5;
        return;
    L91:
        r3.layout.goneLeftMargin = r5;
        return;
    L93:
        r3.layout.goneEndMargin = r5;
        return;
    L95:
        r3.layout.goneBottomMargin = r5;
        return;
    L97:
        r3.layout.bottomMargin = r5;
        return;
    L99:
        r3.layout.mBarrierMargin = r5;
    }

    public void clone(Constraints r9) {
        int r3 = r9.getChildCount();
        this.mConstraints.clear();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L22;
        View r5 = r9.getChildAt(r4);
        Constraints.LayoutParams r6 = (Constraints.LayoutParams) r5.getLayoutParams();
        int r7 = r5.getId();
        if (this.mForceId == false) goto L12;
        if (r7 != (-1)) goto L12;
        throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
    L12:
        if (this.mConstraints.containsKey(Integer.valueOf(r7)) == true) goto L14;
        this.mConstraints.put(Integer.valueOf(r7), new Constraint());
    L14:
        Constraint r8 = this.mConstraints.get(Integer.valueOf(r7));
        if (r8 == null) goto L21;
        if ((r5 instanceof ConstraintHelper) == false) goto L20;
        Constraint.access$700(r8, (ConstraintHelper) r5, r7, r6);
    L20:
        Constraint.access$800(r8, r7, r6);
    L21:
        r4 = r4 + 1;
        goto L3
    }

    private static void setDeltaValue(Constraint r3, int r4, String r5) {
        if (r4 != 5) goto L5;
        r3.layout.dimensionRatio = r5;
        return;
    L5:
        if (r4 != 65) goto L7;
        r3.motion.mTransitionEasing = r5;
        return;
    L7:
        if (r4 != 74) goto L9;
        Layout r6 = r3.layout;
        r6.mReferenceIdString = r5;
        r6.mReferenceIds = null;
        return;
    L9:
        if (r4 != 77) goto L11;
        r3.layout.mConstraintTag = r5;
        return;
    L11:
        if (r4 != 87) goto L13;
        return;
    L13:
        if (r4 == 90) goto L16;
        Log.w(TAG, "Unknown attribute 0x");
        return;
    L16:
        r3.motion.mQuantizeInterpolatorString = r5;
    }

    public void connect(int r10, int r11, int r12, int r13) {
        if (this.mConstraints.containsKey(Integer.valueOf(r10)) == true) goto L5;
        this.mConstraints.put(Integer.valueOf(r10), new Constraint());
    L5:
        Constraint r14 = this.mConstraints.get(Integer.valueOf(r10));
        if (r14 != null) goto L9;
        return;
    L9:
        switch(r11) {
            case 1: goto L64;
            case 2: goto L56;
            case 3: goto L48;
            case 4: goto L40;
            case 5: goto L29;
            case 6: goto L20;
            case 7: goto L12;
            default: goto L11;
        };
    L12:
        if (r13 != 7) goto L15;
        Layout r15 = r14.layout;
        r15.endToEnd = r12;
        r15.endToStart = -1;
        return;
    L15:
        if (r13 != 6) goto L19;
        Layout r16 = r14.layout;
        r16.endToStart = r12;
        r16.endToEnd = -1;
        return;
    L19:
        throw new IllegalArgumentException("right to " + sideToString(r13) + " undefined");
    L20:
        if (r13 != 6) goto L23;
        Layout r17 = r14.layout;
        r17.startToStart = r12;
        r17.startToEnd = -1;
        return;
    L23:
        if (r13 != 7) goto L27;
        Layout r18 = r14.layout;
        r18.startToEnd = r12;
        r18.startToStart = -1;
        return;
    L27:
        throw new IllegalArgumentException("right to " + sideToString(r13) + " undefined");
    L40:
        if (r13 != 4) goto L43;
        Layout r19 = r14.layout;
        r19.bottomToBottom = r12;
        r19.bottomToTop = -1;
        r19.baselineToBaseline = -1;
        r19.baselineToTop = -1;
        r19.baselineToBottom = -1;
        return;
    L43:
        if (r13 != 3) goto L47;
        Layout r110 = r14.layout;
        r110.bottomToTop = r12;
        r110.bottomToBottom = -1;
        r110.baselineToBaseline = -1;
        r110.baselineToTop = -1;
        r110.baselineToBottom = -1;
        return;
    L47:
        throw new IllegalArgumentException("right to " + sideToString(r13) + " undefined");
    L48:
        if (r13 != 3) goto L51;
        Layout r111 = r14.layout;
        r111.topToTop = r12;
        r111.topToBottom = -1;
        r111.baselineToBaseline = -1;
        r111.baselineToTop = -1;
        r111.baselineToBottom = -1;
        return;
    L51:
        if (r13 != 4) goto L55;
        Layout r112 = r14.layout;
        r112.topToBottom = r12;
        r112.topToTop = -1;
        r112.baselineToBaseline = -1;
        r112.baselineToTop = -1;
        r112.baselineToBottom = -1;
        return;
    L55:
        throw new IllegalArgumentException("right to " + sideToString(r13) + " undefined");
    L56:
        if (r13 != 1) goto L59;
        Layout r113 = r14.layout;
        r113.rightToLeft = r12;
        r113.rightToRight = -1;
        return;
    L59:
        if (r13 != 2) goto L63;
        Layout r114 = r14.layout;
        r114.rightToRight = r12;
        r114.rightToLeft = -1;
        return;
    L63:
        throw new IllegalArgumentException("right to " + sideToString(r13) + " undefined");
    L64:
        if (r13 != 1) goto L67;
        Layout r115 = r14.layout;
        r115.leftToLeft = r12;
        r115.leftToRight = -1;
        return;
    L67:
        if (r13 != 2) goto L71;
        Layout r116 = r14.layout;
        r116.leftToRight = r12;
        r116.leftToLeft = -1;
        return;
    L71:
        throw new IllegalArgumentException("left to " + sideToString(r13) + " undefined");
    L11:
        throw new IllegalArgumentException(sideToString(r11) + " to " + sideToString(r13) + " unknown");
    L29:
        if (r13 != 5) goto L32;
        Layout r117 = r14.layout;
        r117.baselineToBaseline = r12;
        r117.bottomToBottom = -1;
        r117.bottomToTop = -1;
        r117.topToTop = -1;
        r117.topToBottom = -1;
        return;
    L32:
        if (r13 != 3) goto L35;
        Layout r118 = r14.layout;
        r118.baselineToTop = r12;
        r118.bottomToBottom = -1;
        r118.bottomToTop = -1;
        r118.topToTop = -1;
        r118.topToBottom = -1;
        return;
    L35:
        if (r13 != 4) goto L39;
        Layout r119 = r14.layout;
        r119.baselineToBottom = r12;
        r119.bottomToBottom = -1;
        r119.bottomToTop = -1;
        r119.topToTop = -1;
        r119.topToBottom = -1;
        return;
    L39:
        throw new IllegalArgumentException("right to " + sideToString(r13) + " undefined");
    }

    private static void setDeltaValue(Constraint r3, int r4, boolean r5) {
        if (r4 != 44) goto L5;
        r3.transform.applyElevation = r5;
        return;
    L5:
        if (r4 != 75) goto L7;
        r3.layout.mBarrierAllowsGoneWidgets = r5;
        return;
    L7:
        if (r4 != 87) goto L9;
        return;
    L9:
        if (r4 != 80) goto L11;
        r3.layout.constrainedWidth = r5;
        return;
    L11:
        if (r4 == 81) goto L14;
        Log.w(TAG, "Unknown attribute 0x");
        return;
    L14:
        r3.layout.constrainedHeight = r5;
    }
}
