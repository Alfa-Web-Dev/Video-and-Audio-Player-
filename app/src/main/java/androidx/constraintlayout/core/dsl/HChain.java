package androidx.constraintlayout.core.dsl;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class HChain extends Chain {
    private HAnchor mEnd;
    private HAnchor mLeft;
    private HAnchor mRight;
    private HAnchor mStart;

    public class HAnchor extends Chain.Anchor {
        final /* synthetic */ HChain this$0;

        HAnchor(HChain r3, Constraint.HSide r4) {
            this.this$0 = r3;
            super(r3, Constraint.Side.valueOf(r4.name()));
        }
    }

    public HChain(String r3) {
        super(r3);
        this.mLeft = new HAnchor(this, Constraint.HSide.LEFT);
        this.mRight = new HAnchor(this, Constraint.HSide.RIGHT);
        this.mStart = new HAnchor(this, Constraint.HSide.START);
        this.mEnd = new HAnchor(this, Constraint.HSide.END);
        this.type = new Helper.HelperType(Helper.typeMap.get(Helper.Type.HORIZONTAL_CHAIN));
    }

    public HAnchor getEnd() {
        return this.mEnd;
    }

    public HAnchor getLeft() {
        return this.mLeft;
    }

    public HAnchor getRight() {
        return this.mRight;
    }

    public HAnchor getStart() {
        return this.mStart;
    }

    public void linkToEnd(Constraint.HAnchor r3) {
        linkToEnd(r3, 0);
    }

    public void linkToLeft(Constraint.HAnchor r3) {
        linkToLeft(r3, 0);
    }

    public void linkToRight(Constraint.HAnchor r3) {
        linkToRight(r3, 0);
    }

    public void linkToStart(Constraint.HAnchor r3) {
        linkToStart(r3, 0);
    }

    public void linkToEnd(Constraint.HAnchor r3, int r4) {
        linkToEnd(r3, r4, Integer.MIN_VALUE);
    }

    public void linkToLeft(Constraint.HAnchor r3, int r4) {
        linkToLeft(r3, r4, Integer.MIN_VALUE);
    }

    public void linkToRight(Constraint.HAnchor r3, int r4) {
        linkToRight(r3, r4, Integer.MIN_VALUE);
    }

    public void linkToStart(Constraint.HAnchor r3, int r4) {
        linkToStart(r3, r4, Integer.MIN_VALUE);
    }

    public void linkToEnd(Constraint.HAnchor r3, int r4, int r5) {
        HAnchor r6 = this.mEnd;
        r6.mConnection = r3;
        r6.mMargin = r4;
        r6.mGoneMargin = r5;
        this.configMap.put("end", r6.toString());
    }

    public void linkToLeft(Constraint.HAnchor r3, int r4, int r5) {
        HAnchor r6 = this.mLeft;
        r6.mConnection = r3;
        r6.mMargin = r4;
        r6.mGoneMargin = r5;
        this.configMap.put("left", r6.toString());
    }

    public void linkToRight(Constraint.HAnchor r3, int r4, int r5) {
        HAnchor r6 = this.mRight;
        r6.mConnection = r3;
        r6.mMargin = r4;
        r6.mGoneMargin = r5;
        this.configMap.put("right", r6.toString());
    }

    public void linkToStart(Constraint.HAnchor r3, int r4, int r5) {
        HAnchor r6 = this.mStart;
        r6.mConnection = r3;
        r6.mMargin = r4;
        r6.mGoneMargin = r5;
        this.configMap.put("start", r6.toString());
    }

    public HChain(String r3, String r4) {
        super(r3);
        this.mLeft = new HAnchor(this, Constraint.HSide.LEFT);
        this.mRight = new HAnchor(this, Constraint.HSide.RIGHT);
        this.mStart = new HAnchor(this, Constraint.HSide.START);
        this.mEnd = new HAnchor(this, Constraint.HSide.END);
        this.config = r4;
        this.type = new Helper.HelperType(Helper.typeMap.get(Helper.Type.HORIZONTAL_CHAIN));
        Map<String, String> r5 = convertConfigToMap();
        this.configMap = r5;
        if (r5.containsKey("contains") == false) goto L6;
        Ref.addStringToReferences(this.configMap.get("contains"), this.references);
        return;
    }
}
