package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes2.dex */
@com.bytedance.adsdk.ugeno.yoga.qam.qam
public class YogaNative {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f25976a = 0;

    static {
        System.loadLibrary("tt_ugen_layout");
    }

    public YogaNative() {
    }

    static native void jni_YGConfigFreeJNI(long r3);

    static native int jni_YGConfigGetErrataJNI(long r3);

    static native long jni_YGConfigNewJNI();

    static native void jni_YGConfigSetErrataJNI(long r3, int r4);

    static native void jni_YGConfigSetExperimentalFeatureEnabledJNI(long r3, int r4, boolean r5);

    static native void jni_YGConfigSetLoggerJNI(long r3, YogaLogger r4);

    static native void jni_YGConfigSetPointScaleFactorJNI(long r3, float r4);

    static native void jni_YGConfigSetUseWebDefaultsJNI(long r3, boolean r4);

    static native void jni_YGNodeCalculateLayoutJNI(long r3, float r4, float r5, long[] r6, YogaNodeJNIBase[] r7);

    static native long jni_YGNodeCloneJNI(long r3);

    static native void jni_YGNodeCopyStyleJNI(long r3, long r4);

    static native void jni_YGNodeFinalizeJNI(long r3);

    static native void jni_YGNodeInsertChildJNI(long r3, long r4, int r5);

    static native boolean jni_YGNodeIsDirtyJNI(long r3);

    static native boolean jni_YGNodeIsReferenceBaselineJNI(long r3);

    static native void jni_YGNodeMarkDirtyJNI(long r3);

    static native long jni_YGNodeNewJNI();

    static native long jni_YGNodeNewWithConfigJNI(long r3);

    static native void jni_YGNodeRemoveAllChildrenJNI(long r3);

    static native void jni_YGNodeRemoveChildJNI(long r3, long r4);

    static native void jni_YGNodeResetJNI(long r3);

    static native void jni_YGNodeSetAlwaysFormsContainingBlockJNI(long r3, boolean r4);

    static native void jni_YGNodeSetHasBaselineFuncJNI(long r3, boolean r4);

    static native void jni_YGNodeSetHasMeasureFuncJNI(long r3, boolean r4);

    static native void jni_YGNodeSetIsReferenceBaselineJNI(long r3, boolean r4);

    static native void jni_YGNodeSetStyleInputsJNI(long r3, float[] r4, int r5);

    static native int jni_YGNodeStyleGetAlignContentJNI(long r3);

    static native int jni_YGNodeStyleGetAlignItemsJNI(long r3);

    static native int jni_YGNodeStyleGetAlignSelfJNI(long r3);

    static native float jni_YGNodeStyleGetAspectRatioJNI(long r3);

    static native float jni_YGNodeStyleGetBorderJNI(long r3, int r4);

    static native int jni_YGNodeStyleGetBoxSizingJNI(long r3);

    static native int jni_YGNodeStyleGetDirectionJNI(long r3);

    static native int jni_YGNodeStyleGetDisplayJNI(long r3);

    static native long jni_YGNodeStyleGetFlexBasisJNI(long r3);

    static native int jni_YGNodeStyleGetFlexDirectionJNI(long r3);

    static native float jni_YGNodeStyleGetFlexGrowJNI(long r3);

    static native float jni_YGNodeStyleGetFlexJNI(long r3);

    static native float jni_YGNodeStyleGetFlexShrinkJNI(long r3);

    static native int jni_YGNodeStyleGetFlexWrapJNI(long r3);

    static native float jni_YGNodeStyleGetGapJNI(long r3, int r4);

    static native long jni_YGNodeStyleGetHeightJNI(long r3);

    static native int jni_YGNodeStyleGetJustifyContentJNI(long r3);

    static native long jni_YGNodeStyleGetMarginJNI(long r3, int r4);

    static native long jni_YGNodeStyleGetMaxHeightJNI(long r3);

    static native long jni_YGNodeStyleGetMaxWidthJNI(long r3);

    static native long jni_YGNodeStyleGetMinHeightJNI(long r3);

    static native long jni_YGNodeStyleGetMinWidthJNI(long r3);

    static native int jni_YGNodeStyleGetOverflowJNI(long r3);

    static native long jni_YGNodeStyleGetPaddingJNI(long r3, int r4);

    static native long jni_YGNodeStyleGetPositionJNI(long r3, int r4);

    static native int jni_YGNodeStyleGetPositionTypeJNI(long r3);

    static native long jni_YGNodeStyleGetWidthJNI(long r3);

    static native void jni_YGNodeStyleSetAlignContentJNI(long r3, int r4);

    static native void jni_YGNodeStyleSetAlignItemsJNI(long r3, int r4);

    static native void jni_YGNodeStyleSetAlignSelfJNI(long r3, int r4);

    static native void jni_YGNodeStyleSetAspectRatioJNI(long r3, float r4);

    static native void jni_YGNodeStyleSetBorderJNI(long r3, int r4, float r5);

    static native void jni_YGNodeStyleSetBoxSizingJNI(long r3, int r4);

    static native void jni_YGNodeStyleSetDirectionJNI(long r3, int r4);

    static native void jni_YGNodeStyleSetDisplayJNI(long r3, int r4);

    static native void jni_YGNodeStyleSetFlexBasisAutoJNI(long r3);

    static native void jni_YGNodeStyleSetFlexBasisJNI(long r3, float r4);

    static native void jni_YGNodeStyleSetFlexBasisPercentJNI(long r3, float r4);

    static native void jni_YGNodeStyleSetFlexDirectionJNI(long r3, int r4);

    static native void jni_YGNodeStyleSetFlexGrowJNI(long r3, float r4);

    static native void jni_YGNodeStyleSetFlexJNI(long r3, float r4);

    static native void jni_YGNodeStyleSetFlexShrinkJNI(long r3, float r4);

    static native void jni_YGNodeStyleSetFlexWrapJNI(long r3, int r4);

    static native void jni_YGNodeStyleSetGapJNI(long r3, int r4, float r5);

    static native void jni_YGNodeStyleSetGapPercentJNI(long r3, int r4, float r5);

    static native void jni_YGNodeStyleSetHeightAutoJNI(long r3);

    static native void jni_YGNodeStyleSetHeightJNI(long r3, float r4);

    static native void jni_YGNodeStyleSetHeightPercentJNI(long r3, float r4);

    static native void jni_YGNodeStyleSetJustifyContentJNI(long r3, int r4);

    static native void jni_YGNodeStyleSetMarginAutoJNI(long r3, int r4);

    static native void jni_YGNodeStyleSetMarginJNI(long r3, int r4, float r5);

    static native void jni_YGNodeStyleSetMarginPercentJNI(long r3, int r4, float r5);

    static native void jni_YGNodeStyleSetMaxHeightJNI(long r3, float r4);

    static native void jni_YGNodeStyleSetMaxHeightPercentJNI(long r3, float r4);

    static native void jni_YGNodeStyleSetMaxWidthJNI(long r3, float r4);

    static native void jni_YGNodeStyleSetMaxWidthPercentJNI(long r3, float r4);

    static native void jni_YGNodeStyleSetMinHeightJNI(long r3, float r4);

    static native void jni_YGNodeStyleSetMinHeightPercentJNI(long r3, float r4);

    static native void jni_YGNodeStyleSetMinWidthJNI(long r3, float r4);

    static native void jni_YGNodeStyleSetMinWidthPercentJNI(long r3, float r4);

    static native void jni_YGNodeStyleSetOverflowJNI(long r3, int r4);

    static native void jni_YGNodeStyleSetPaddingJNI(long r3, int r4, float r5);

    static native void jni_YGNodeStyleSetPaddingPercentJNI(long r3, int r4, float r5);

    static native void jni_YGNodeStyleSetPositionAutoJNI(long r3, int r4);

    static native void jni_YGNodeStyleSetPositionJNI(long r3, int r4, float r5);

    static native void jni_YGNodeStyleSetPositionPercentJNI(long r3, int r4, float r5);

    static native void jni_YGNodeStyleSetPositionTypeJNI(long r3, int r4);

    static native void jni_YGNodeStyleSetWidthAutoJNI(long r3);

    static native void jni_YGNodeStyleSetWidthJNI(long r3, float r4);

    static native void jni_YGNodeStyleSetWidthPercentJNI(long r3, float r4);

    static native void jni_YGNodeSwapChildJNI(long r3, long r4, int r5);
}
