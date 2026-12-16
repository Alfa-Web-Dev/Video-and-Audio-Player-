package androidx.constraintlayout.core.dsl;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class VChain extends Chain {
    private VAnchor mBaseline;
    private VAnchor mBottom;
    private VAnchor mTop;

    public class VAnchor extends Chain.Anchor {
        final /* synthetic */ VChain this$0;

        VAnchor(VChain r3, Constraint.VSide r4) {
            this.this$0 = r3;
            super(r3, Constraint.Side.valueOf(r4.name()));
        }
    }

    public VChain(String r3) {
        super(r3);
        this.mTop = new VAnchor(this, Constraint.VSide.TOP);
        this.mBottom = new VAnchor(this, Constraint.VSide.BOTTOM);
        this.mBaseline = new VAnchor(this, Constraint.VSide.BASELINE);
        this.type = new Helper.HelperType(Helper.typeMap.get(Helper.Type.VERTICAL_CHAIN));
    }

    public VAnchor getBaseline() {
        return this.mBaseline;
    }

    public VAnchor getBottom() {
        return this.mBottom;
    }

    public VAnchor getTop() {
        return this.mTop;
    }

    public void linkToBaseline(Constraint.VAnchor r3) {
        linkToBaseline(r3, 0);
    }

    public void linkToBottom(Constraint.VAnchor r3) {
        linkToBottom(r3, 0);
    }

    public void linkToTop(Constraint.VAnchor r3) {
        linkToTop(r3, 0);
    }

    public void linkToBaseline(Constraint.VAnchor r3, int r4) {
        linkToBaseline(r3, r4, Integer.MIN_VALUE);
    }

    public void linkToBottom(Constraint.VAnchor r3, int r4) {
        linkToBottom(r3, r4, Integer.MIN_VALUE);
    }

    public void linkToTop(Constraint.VAnchor r3, int r4) {
        linkToTop(r3, r4, Integer.MIN_VALUE);
    }

    public void linkToBaseline(Constraint.VAnchor r3, int r4, int r5) {
        VAnchor r6 = this.mBaseline;
        r6.mConnection = r3;
        r6.mMargin = r4;
        r6.mGoneMargin = r5;
        this.configMap.put("baseline", r6.toString());
    }

    public void linkToBottom(Constraint.VAnchor r3, int r4, int r5) {
        VAnchor r6 = this.mBottom;
        r6.mConnection = r3;
        r6.mMargin = r4;
        r6.mGoneMargin = r5;
        this.configMap.put("bottom", r6.toString());
    }

    public void linkToTop(Constraint.VAnchor r3, int r4, int r5) {
        VAnchor r6 = this.mTop;
        r6.mConnection = r3;
        r6.mMargin = r4;
        r6.mGoneMargin = r5;
        this.configMap.put(ViewHierarchyConstants.DIMENSION_TOP_KEY, r6.toString());
    }

    public VChain(String r3, String r4) {
        super(r3);
        this.mTop = new VAnchor(this, Constraint.VSide.TOP);
        this.mBottom = new VAnchor(this, Constraint.VSide.BOTTOM);
        this.mBaseline = new VAnchor(this, Constraint.VSide.BASELINE);
        this.config = r4;
        this.type = new Helper.HelperType(Helper.typeMap.get(Helper.Type.VERTICAL_CHAIN));
        Map<String, String> r5 = convertConfigToMap();
        this.configMap = r5;
        if (r5.containsKey("contains") == false) goto L6;
        Ref.addStringToReferences(this.configMap.get("contains"), this.references);
        return;
    }
}
