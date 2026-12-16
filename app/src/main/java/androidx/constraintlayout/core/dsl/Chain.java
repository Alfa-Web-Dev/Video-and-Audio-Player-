package androidx.constraintlayout.core.dsl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class Chain extends Helper {
    protected static final Map<Style, String> styleMap = null;
    private Style mStyle;
    protected ArrayList<Ref> references;

    public class Anchor {
        Constraint.Anchor mConnection;
        int mGoneMargin;
        int mMargin;
        final Constraint.Side mSide;
        final /* synthetic */ Chain this$0;

        Anchor(Chain r3, Constraint.Side r4) {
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
            return this.this$0.name;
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

    public static final enum Style extends Enum<Style> {
        private static final /* synthetic */ Style[] $VALUES = null;
        public static final Style PACKED = null;
        public static final Style SPREAD = null;
        public static final Style SPREAD_INSIDE = null;

        private static /* synthetic */ Style[] $values() {
            return new Style[]{PACKED, SPREAD, SPREAD_INSIDE};
        }

        static {
            PACKED = new Style("PACKED", 0);
            SPREAD = new Style("SPREAD", 1);
            SPREAD_INSIDE = new Style("SPREAD_INSIDE", 2);
            $VALUES = $values();
        }

        private Style(String r3, int r4) {
            super(r3, r4);
        }

        public static Style valueOf(String r3) {
            return (Style) Enum.valueOf(Style.class, r3);
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }
    }

    static {
        HashMap r3 = new HashMap();
        styleMap = r3;
        r3.put(Style.SPREAD, "'spread'");
        r3.put(Style.SPREAD_INSIDE, "'spread_inside'");
        r3.put(Style.PACKED, "'packed'");
    }

    public Chain(String r3) {
        super(r3, new Helper.HelperType(""));
        this.mStyle = null;
        this.references = new ArrayList();
    }

    public Chain addReference(Ref r3) {
        this.references.add(r3);
        this.configMap.put("contains", referencesToString());
        return this;
    }

    public Style getStyle() {
        return this.mStyle;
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

    public void setStyle(Style r3) {
        this.mStyle = r3;
        this.configMap.put("style", styleMap.get(r3));
    }

    public Chain addReference(String r3) {
        return addReference(Ref.parseStringToRef(r3));
    }
}
