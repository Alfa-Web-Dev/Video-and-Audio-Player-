package androidx.constraintlayout.core.dsl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Helper {
    protected static final Map<Constraint.Side, String> sideMap = null;
    protected static final Map<Type, String> typeMap = null;
    protected String config;
    protected Map<String, String> configMap;
    protected final String name;
    protected HelperType type;

    public static final class HelperType {
        final String mName;

        public HelperType(String r3) {
            this.mName = r3;
        }

        public String toString() {
            return this.mName;
        }
    }

    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type BARRIER = null;
        public static final Type HORIZONTAL_CHAIN = null;
        public static final Type HORIZONTAL_GUIDELINE = null;
        public static final Type VERTICAL_CHAIN = null;
        public static final Type VERTICAL_GUIDELINE = null;

        private static /* synthetic */ Type[] $values() {
            return new Type[]{VERTICAL_GUIDELINE, HORIZONTAL_GUIDELINE, VERTICAL_CHAIN, HORIZONTAL_CHAIN, BARRIER};
        }

        static {
            VERTICAL_GUIDELINE = new Type("VERTICAL_GUIDELINE", 0);
            HORIZONTAL_GUIDELINE = new Type("HORIZONTAL_GUIDELINE", 1);
            VERTICAL_CHAIN = new Type("VERTICAL_CHAIN", 2);
            HORIZONTAL_CHAIN = new Type("HORIZONTAL_CHAIN", 3);
            BARRIER = new Type("BARRIER", 4);
            $VALUES = $values();
        }

        private Type(String r3, int r4) {
            super(r3, r4);
        }

        public static Type valueOf(String r3) {
            return (Type) Enum.valueOf(Type.class, r3);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    static {
        HashMap r3 = new HashMap();
        sideMap = r3;
        r3.put(Constraint.Side.LEFT, "'left'");
        r3.put(Constraint.Side.RIGHT, "'right'");
        r3.put(Constraint.Side.TOP, "'top'");
        r3.put(Constraint.Side.BOTTOM, "'bottom'");
        r3.put(Constraint.Side.START, "'start'");
        r3.put(Constraint.Side.END, "'end'");
        r3.put(Constraint.Side.BASELINE, "'baseline'");
        HashMap r4 = new HashMap();
        typeMap = r4;
        r4.put(Type.VERTICAL_GUIDELINE, "vGuideline");
        r4.put(Type.HORIZONTAL_GUIDELINE, "hGuideline");
        r4.put(Type.VERTICAL_CHAIN, "vChain");
        r4.put(Type.HORIZONTAL_CHAIN, "hChain");
        r4.put(Type.BARRIER, "barrier");
    }

    public Helper(String r3, HelperType r4) {
        this.type = null;
        this.configMap = new HashMap();
        this.name = r3;
        this.type = r4;
    }

    public static void main(String[] r3) {
        Barrier r4 = new Barrier("abc", "['a1', 'b2']");
        System.out.println(r4.toString());
    }

    public void append(Map<String, String> r4, StringBuilder r5) {
        if (r4.isEmpty() == true) goto L9;
        Iterator<String> r3 = r4.keySet().iterator();
    L7:
        if (r3.hasNext() == false) goto L11;
        String r6 = r3.next();
        r5.append(r6);
        r5.append(":");
        r5.append(r4.get(r6));
        r5.append(",\n");
        goto L7
    L11:
        return;
    }

    public Map<String, String> convertConfigToMap() {
        String r3 = this.config;
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r3.length() == 0) goto L44;
        HashMap r4 = new HashMap();
        StringBuilder r5 = new StringBuilder();
        String r6 = "";
        int r7 = 0;
        int r8 = 0;
        int r9 = 0;
    L9:
        if (r7 >= this.config.length()) goto L35;
        char r10 = this.config.charAt(r7);
        if (r10 != ':') goto L14;
        r6 = r5.toString();
        r5.setLength(0);
    L34:
        r7 = r7 + 1;
        goto L9
    L14:
        if (r10 != ',') goto L19;
        if (r8 != 0) goto L19;
        if (r9 != 0) goto L19;
        r4.put(r6, r5.toString());
        r5.setLength(0);
        r6 = "";
    L19:
        if (r10 == ' ') goto L34;
        if (r10 != '[') goto L23;
        r8 = r8 + 1;
    L33:
        r5.append(r10);
        goto L34
    L23:
        if (r10 != ']') goto L25;
        r8 = r8 - 1;
        goto L33
    L25:
        if (r10 != '{') goto L27;
        r9 = r9 + 1;
        goto L33
    L27:
        if (r10 != '}') goto L33;
        r9 = r9 - 1;
        goto L33
    L35:
        r4.put(r6, r5.toString());
        return r4;
    L44:
        return null;
    }

    public String getConfig() {
        return this.config;
    }

    public String getId() {
        return this.name;
    }

    public HelperType getType() {
        return this.type;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder(this.name + ":{\n");
        if (this.type == null) goto L5;
        r3.append("type:'");
        r3.append(this.type.toString());
        r3.append("',\n");
    L5:
        Map<String, String> r4 = this.configMap;
        if (r4 == null) goto L8;
        append(r4, r3);
    L8:
        r3.append("},\n");
        return r3.toString();
    }

    public Helper(String r3, HelperType r4, String r5) {
        this.type = null;
        this.configMap = new HashMap();
        this.name = r3;
        this.type = r4;
        this.config = r5;
        this.configMap = convertConfigToMap();
    }
}
