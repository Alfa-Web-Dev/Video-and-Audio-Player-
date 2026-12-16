package com.bytedance.adsdk.ugeno.yoga;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@com.bytedance.adsdk.ugeno.yoga.qam.qam
public abstract class YogaNodeJNIBase extends nih implements Cloneable {

    @com.bytedance.adsdk.ugeno.yoga.qam.qam
    private float[] arr;
    private nf jdl;
    private List<YogaNodeJNIBase> lej;

    @com.bytedance.adsdk.ugeno.yoga.qam.qam
    private int mLayoutDirection;
    private YogaNodeJNIBase nf;
    private boolean no;
    protected long qam;
    private no sh;
    private Object wc;

    private YogaNodeJNIBase(long r3) {
        this.arr = null;
        this.mLayoutDirection = 0;
        this.no = true;
        if (r3 == 0) goto L7;
        this.qam = r3;
        return;
    L7:
        throw new IllegalStateException("Failed to allocate native memory");
    }

    @com.bytedance.adsdk.ugeno.yoga.qam.qam
    private final long replaceChild(YogaNodeJNIBase r3, int r4) {
        List<YogaNodeJNIBase> r5 = this.lej;
        if (r5 == null) goto L7;
        r5.remove(r4);
        this.lej.add(r4, r3);
        r3.nf = this;
        return r3.qam;
    L7:
        throw new IllegalStateException("Cannot replace child. YogaNode does not have children");
    }

    @com.bytedance.adsdk.ugeno.yoga.qam.qam
    public final float baseline(float r3, float r4) {
        return this.jdl.qam(this, r3, r4);
    }

    public YogaNodeJNIBase dvi() {
        return this.nf;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void jdl(float r3) {
        YogaNative.jni_YGNodeStyleSetWidthPercentJNI(this.qam, r3);
    }

    public YogaNodeJNIBase lej(int r3) {
        List<YogaNodeJNIBase> r4 = this.lej;
        if (r4 == null) goto L7;
        return r4.get(r3);
    L7:
        throw new IllegalStateException("YogaNode does not have children");
    }

    @com.bytedance.adsdk.ugeno.yoga.qam.qam
    public final long measure(float r8, int r9, float r10, int r11) {
        if (oe() == false) goto L7;
        return this.sh.qam(this, r8, qgq.qam(r9), r10, qgq.qam(r11));
    L7:
        throw new RuntimeException("Measure function isn't defined!");
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public /* synthetic */ nih nf() {
        return dvi();
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void nih(float r3) {
        YogaNative.jni_YGNodeStyleSetMaxWidthJNI(this.qam, r3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void no(float r3) {
        YogaNative.jni_YGNodeStyleSetHeightPercentJNI(this.qam, r3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void oe(float r3) {
        YogaNative.jni_YGNodeStyleSetAspectRatioJNI(this.qam, r3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public /* synthetic */ nih qam(int r3) {
        return lej(r3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void qgq(float r3) {
        YogaNative.jni_YGNodeStyleSetMinWidthJNI(this.qam, r3);
    }

    public YogaNodeJNIBase sh(int r5) {
        List<YogaNodeJNIBase> r3 = this.lej;
        if (r3 == null) goto L7;
        YogaNodeJNIBase r6 = r3.remove(r5);
        r6.nf = null;
        YogaNative.jni_YGNodeRemoveChildJNI(this.qam, r6.qam);
        return r6;
    L7:
        throw new IllegalStateException("Trying to remove a child of a YogaNode that does not have children");
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void wc(float r3) {
        YogaNative.jni_YGNodeStyleSetHeightJNI(this.qam, r3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void xi(float r3) {
        YogaNative.jni_YGNodeStyleSetMinHeightJNI(this.qam, r3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void dvi(float r3) {
        YogaNative.jni_YGNodeStyleSetMaxHeightJNI(this.qam, r3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void jdl() {
        YogaNative.jni_YGNodeStyleSetHeightAutoJNI(this.qam);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public /* synthetic */ nih nf(int r3) {
        return sh(r3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public Object nih() {
        return this.wc;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public float no() {
        float[] r3 = this.arr;
        if (r3 != null) goto L5;
        return 0.0f;
    L5:
        return r3[4];
    }

    public boolean oe() {
        if (this.sh == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public int qam() {
        List<YogaNodeJNIBase> r3 = this.lej;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.size();
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public float qgq() {
        float[] r3 = this.arr;
        if (r3 != null) goto L5;
        return 0.0f;
    L5:
        return r3[1];
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public float wc() {
        float[] r3 = this.arr;
        if (r3 != null) goto L5;
        return 0.0f;
    L5:
        return r3[3];
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public float xi() {
        float[] r3 = this.arr;
        if (r3 != null) goto L5;
        return 0.0f;
    L5:
        return r3[2];
    }

    private void nf(nih r3) {
        nih();
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void qam(nih r5, int r6) {
        if ((r5 instanceof YogaNodeJNIBase) == true) goto L5;
        return;
    L5:
        YogaNodeJNIBase r7 = (YogaNodeJNIBase) r5;
        if (r7.nf != null) goto L13;
        if (this.lej != null) goto L10;
        this.lej = new ArrayList(4);
    L10:
        this.lej.add(r6, r7);
        r7.nf = this;
        YogaNative.jni_YGNodeInsertChildJNI(this.qam, r7.qam, r6);
        return;
    L13:
        throw new IllegalStateException("Child already has a parent, it must be removed first.");
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void lej(qam r3) {
        YogaNative.jni_YGNodeStyleSetAlignContentJNI(this.qam, r3.qam());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void nf(qam r3) {
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(this.qam, r3.qam());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void lej(float r3) {
        YogaNative.jni_YGNodeStyleSetFlexBasisJNI(this.qam, r3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void nf(float r3) {
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(this.qam, r3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void lej() {
        YogaNative.jni_YGNodeStyleSetFlexBasisAutoJNI(this.qam);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void nf(sh r3, float r4) {
        YogaNative.jni_YGNodeStyleSetPaddingJNI(this.qam, r3.qam(), r4);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void sh(float r3) {
        YogaNative.jni_YGNodeStyleSetWidthJNI(this.qam, r3);
    }

    YogaNodeJNIBase() {
        this(YogaNative.jni_YGNodeNewJNI());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void lej(sh r3, float r4) {
        YogaNative.jni_YGNodeStyleSetPositionJNI(this.qam, r3.qam(), r4);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void sh() {
        YogaNative.jni_YGNodeStyleSetWidthAutoJNI(this.qam);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public int qam(nih r3) {
        List<YogaNodeJNIBase> r4 = this.lej;
        if (r4 != null) goto L7;
        return -1;
    L7:
        return r4.indexOf(r3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void qam(float r9, float r10) {
        nf(null);
        ArrayList r3 = new ArrayList();
        r3.add(this);
        int r4 = 0;
        int r5 = 0;
    L4:
        if (r5 >= r3.size()) goto L12;
        YogaNodeJNIBase r6 = (YogaNodeJNIBase) r3.get(r5);
        List<YogaNodeJNIBase> r7 = r6.lej;
        if (r7 == null) goto L11;
        Iterator<YogaNodeJNIBase> r8 = r7.iterator();
    L9:
        if (r8.hasNext() == false) goto L11;
        YogaNodeJNIBase r11 = r8.next();
        r11.nf(r6);
        r3.add(r11);
    L11:
        r5 = r5 + 1;
        goto L4
    L12:
        YogaNodeJNIBase[] r12 = (YogaNodeJNIBase[]) r3.toArray(new YogaNodeJNIBase[r3.size()]);
        long[] r13 = new long[r12.length];
    L14:
        if (r4 >= r12.length) goto L16;
        r13[r4] = r12[r4].qam;
        r4 = r4 + 1;
        goto L14
    L16:
        YogaNative.jni_YGNodeCalculateLayoutJNI(this.qam, r9, r10, r13, r12);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void qam(lej r3) {
        YogaNative.jni_YGNodeStyleSetDirectionJNI(this.qam, r3.qam());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void qam(jdl r3) {
        YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(this.qam, r3.qam());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void qam(wc r3) {
        YogaNative.jni_YGNodeStyleSetJustifyContentJNI(this.qam, r3.qam());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void qam(qam r3) {
        YogaNative.jni_YGNodeStyleSetAlignItemsJNI(this.qam, r3.qam());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void qam(mug r3) {
        YogaNative.jni_YGNodeStyleSetPositionTypeJNI(this.qam, r3.qam());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void qam(cd r3) {
        YogaNative.jni_YGNodeStyleSetFlexWrapJNI(this.qam, r3.qam());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void qam(float r3) {
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(this.qam, r3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void qam(sh r3, float r4) {
        YogaNative.jni_YGNodeStyleSetMarginJNI(this.qam, r3.qam(), r4);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void qam(no r3) {
        this.sh = r3;
        long r4 = this.qam;
        if (r3 == null) goto L5;
        boolean r5 = true;
    L6:
        YogaNative.jni_YGNodeSetHasMeasureFuncJNI(r4, r5);
        return;
    L5:
        r5 = false;
        goto L6
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void qam(boolean r3) {
        YogaNative.jni_YGNodeSetAlwaysFormsContainingBlockJNI(this.qam, r3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.nih
    public void qam(Object r3) {
        this.wc = r3;
    }
}
