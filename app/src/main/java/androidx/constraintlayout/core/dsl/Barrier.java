package androidx.constraintlayout.core.dsl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends Helper {
    private Constraint.Side mDirection;
    private int mMargin;
    private ArrayList<Ref> references;

    public Barrier(String r4) {
        super(r4, new Helper.HelperType(Helper.typeMap.get(Helper.Type.BARRIER)));
        this.mDirection = null;
        this.mMargin = Integer.MIN_VALUE;
        this.references = new ArrayList();
    }

    public Barrier addReference(Ref r3) {
        this.references.add(r3);
        this.configMap.put("contains", referencesToString());
        return this;
    }

    public Constraint.Side getDirection() {
        return this.mDirection;
    }

    public int getMargin() {
        return this.mMargin;
    }

    public String referencesToString() {
        if (this.references.isEmpty() == false) goto L6;
        return "";
    L6:
        StringBuilder r3 = new StringBuilder("[");
        Iterator<Ref> r4 = this.references.iterator();
    L8:
        if (r4.hasNext() == false) goto L10;
        r3.append(r4.next().toString());
        goto L8
    L10:
        r3.append("]");
        return r3.toString();
    }

    public void setDirection(Constraint.Side r3) {
        this.mDirection = r3;
        this.configMap.put("direction", Helper.sideMap.get(r3));
    }

    public void setMargin(int r3) {
        this.mMargin = r3;
        this.configMap.put("margin", String.valueOf(r3));
    }

    public Barrier addReference(String r3) {
        return addReference(Ref.parseStringToRef(r3));
    }

    public Barrier(String r4, String r5) {
        super(r4, new Helper.HelperType(Helper.typeMap.get(Helper.Type.BARRIER)), r5);
        this.mDirection = null;
        this.mMargin = Integer.MIN_VALUE;
        this.references = new ArrayList();
        Map<String, String> r6 = convertConfigToMap();
        this.configMap = r6;
        if (r6.containsKey("contains") == false) goto L6;
        Ref.addStringToReferences(this.configMap.get("contains"), this.references);
        return;
    }
}
