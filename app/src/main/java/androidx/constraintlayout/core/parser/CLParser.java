package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes.dex */
public class CLParser {
    static boolean sDebug = false;
    private String mContent;
    private boolean mHasComment;
    private int mLineNumber;

    static final enum TYPE extends Enum<TYPE> {
        private static final /* synthetic */ TYPE[] $VALUES = null;
        public static final TYPE ARRAY = null;
        public static final TYPE KEY = null;
        public static final TYPE NUMBER = null;
        public static final TYPE OBJECT = null;
        public static final TYPE STRING = null;
        public static final TYPE TOKEN = null;
        public static final TYPE UNKNOWN = null;

        private static /* synthetic */ TYPE[] $values() {
            return new TYPE[]{UNKNOWN, OBJECT, ARRAY, NUMBER, STRING, KEY, TOKEN};
        }

        static {
            UNKNOWN = new TYPE("UNKNOWN", 0);
            OBJECT = new TYPE("OBJECT", 1);
            ARRAY = new TYPE("ARRAY", 2);
            NUMBER = new TYPE("NUMBER", 3);
            STRING = new TYPE("STRING", 4);
            KEY = new TYPE("KEY", 5);
            TOKEN = new TYPE("TOKEN", 6);
            $VALUES = $values();
        }

        private TYPE(String r3, int r4) {
            super(r3, r4);
        }

        public static TYPE valueOf(String r3) {
            return (TYPE) Enum.valueOf(TYPE.class, r3);
        }

        public static TYPE[] values() {
            return (TYPE[]) $VALUES.clone();
        }
    }

    static {
    }

    public CLParser(String r3) {
        this.mHasComment = false;
        this.mContent = r3;
    }

    private CLElement createElement(CLElement r4, int r5, TYPE r6, boolean r7, char[] r8) {
        if (sDebug == false) goto L6;
        System.out.println("CREATE " + r6 + " at " + r8[r5]);
    L6:
        switch(r6.ordinal()) {
            case 1: goto L14;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            default: goto L7;
        };
    L7:
        CLElement r9 = null;
    L15:
        if (r9 != null) goto L17;
        return null;
    L17:
        r9.setLine(this.mLineNumber);
        if (r7 == false) goto L21;
        r9.setStart(r5);
    L21:
        if ((r4 instanceof CLContainer) == false) goto L23;
        r9.setContainer((CLContainer) r4);
    L23:
        return r9;
    L8:
        r9 = CLToken.allocate(r8);
        goto L15
    L9:
        r9 = CLKey.allocate(r8);
        goto L15
    L10:
        r9 = CLString.allocate(r8);
        goto L15
    L11:
        r9 = CLNumber.allocate(r8);
        goto L15
    L12:
        r9 = CLArray.allocate(r8);
    L13:
        r5 = r5 + 1;
        goto L15
    L14:
        r9 = CLObject.allocate(r8);
        goto L13
    }

    private CLElement getNextJsonElement(int r8, char r9, CLElement r10, char[] r11) throws CLParsingException {
        if (r9 == '\t') goto L59;
        if (r9 == '\n') goto L59;
        if (r9 == '\r') goto L59;
        if (r9 == ' ') goto L59;
        if (r9 == '\"') goto L52;
        if (r9 == '\'') goto L52;
        if (r9 == '[') goto L50;
        if (r9 == ']') goto L47;
        if (r9 == '{') goto L46;
        if (r9 == '}') goto L47;
        switch(r9) {
            case 43: goto L43;
            case 44: goto L59;
            case 45: goto L43;
            case 46: goto L43;
            case 47: goto L34;
            case 48: goto L43;
            case 49: goto L43;
            case 50: goto L43;
            case 51: goto L43;
            case 52: goto L43;
            case 53: goto L43;
            case 54: goto L43;
            case 55: goto L43;
            case 56: goto L43;
            case 57: goto L43;
            case 58: goto L59;
            default: goto L24;
        };
    L34:
        int r12 = r8 + 1;
        if (r12 < r11.length) goto L37;
        return r10;
    L37:
        if (r11[r12] != '/') goto L58;
        this.mHasComment = true;
        return r10;
    L58:
        return r10;
    L24:
        if ((r10 instanceof CLContainer) == false) goto L33;
        if ((r10 instanceof CLObject) == true) goto L33;
        CLElement r13 = createElement(r10, r8, TYPE.TOKEN, true, r11);
        CLToken r14 = (CLToken) r13;
        if (r14.validate(r9, r8) == false) goto L31;
        return r13;
    L31:
        throw new CLParsingException("incorrect token <" + r9 + "> at line " + this.mLineNumber, r14);
    L33:
        return createElement(r10, r8, TYPE.KEY, true, r11);
    L43:
        return createElement(r10, r8, TYPE.NUMBER, true, r11);
    L46:
        return createElement(r10, r8, TYPE.OBJECT, true, r11);
    L47:
        r10.setEnd(r8 - 1);
        CLElement r15 = r10.getContainer();
        r15.setEnd(r8);
        return r15;
    L50:
        return createElement(r10, r8, TYPE.ARRAY, true, r11);
    L52:
        if ((r10 instanceof CLObject) == false) goto L56;
        return createElement(r10, r8, TYPE.KEY, true, r11);
    L56:
        return createElement(r10, r8, TYPE.STRING, true, r11);
    L59:
        return r10;
    }

    public static CLObject parse(String r3) throws CLParsingException {
        return new CLParser(r3).parse();
    }

    public CLObject parse() throws CLParsingException {
        char[] r3 = this.mContent.toCharArray();
        int r4 = r3.length;
        int r5 = 1;
        this.mLineNumber = 1;
        boolean r6 = false;
        int r7 = 0;
    L4:
        if (r7 >= r4) goto L11;
        char r8 = r3[r7];
        if (r8 == '{') goto L12;
        if (r8 != '\n') goto L10;
        this.mLineNumber++;
    L10:
        r7 = r7 + 1;
    L12:
        if (r7 == (-1)) goto L102;
        CLObject r9 = CLObject.allocate(r3);
        r9.setLine(this.mLineNumber);
        r9.setStart(r7);
        int r10 = r7 + 1;
        CLElement r11 = r9;
    L14:
        if (r10 >= r4) goto L90;
        char r12 = r3[r10];
        if (r12 != '\n') goto L19;
        this.mLineNumber += r5;
    L19:
        if (this.mHasComment == false) goto L23;
        if (r12 != '\n') goto L22;
        this.mHasComment = r6;
        goto L23
    L22:
        r5 = r5;
    L89:
        r10 = r10 + 1;
        r5 = r5;
        r6 = false;
    L23:
        if (r11 == null) goto L90;
        if (r11.isDone() == false) goto L30;
        r11 = getNextJsonElement(r10, r12, r11, r3);
    L28:
        r5 = r5;
    L83:
        if (r11.isDone() == false) goto L89;
        if ((r11 instanceof CLKey) == true) goto L87;
    L88:
        r11 = r11.getContainer();
        goto L89
    L87:
        if (((CLKey) r11).mElements.size() <= 0) goto L89;
    L30:
        if ((r11 instanceof CLObject) == false) goto L35;
        if (r12 != '}') goto L33;
        r11.setEnd(r10 - 1);
        goto L28
    L33:
        r11 = getNextJsonElement(r10, r12, r11, r3);
        goto L28
    L35:
        if ((r11 instanceof CLArray) == false) goto L39;
        if (r12 != ']') goto L38;
        r11.setEnd(r10 - 1);
        goto L28
    L38:
        r11 = getNextJsonElement(r10, r12, r11, r3);
        goto L28
    L39:
        boolean r13 = r11 instanceof CLString;
        if (r13 == false) goto L45;
        long r14 = r11.mStart;
        if (r3[(int) r14] != r12) goto L28;
        r11.setStart(r14 + 1);
        r11.setEnd(r10 - 1);
        goto L28
    L45:
        if ((r11 instanceof CLToken) == false) goto L53;
        CLToken r15 = (CLToken) r11;
        if (r15.validate(r12, r10) == true) goto L53;
        throw new CLParsingException("parsing incorrect token " + r15.content() + " at line " + this.mLineNumber, r15);
    L53:
        if ((r11 instanceof CLKey) == true) goto L55;
        if (r13 == true) goto L55;
    L62:
        if (r11.isDone() == true) goto L83;
        if (r12 == '}') goto L76;
        if (r12 == ']') goto L76;
        if (r12 == ',') goto L76;
        if (r12 == ' ') goto L76;
        if (r12 == '\t') goto L76;
        if (r12 == '\r') goto L76;
        if (r12 == '\n') goto L76;
        if (r12 != ':') goto L83;
    L76:
        long r16 = r10 - 1;
        r11.setEnd(r16);
        if (r12 == '}') goto L79;
        if (r12 != ']') goto L83;
    L79:
        r11 = r11.getContainer();
        r11.setEnd(r16);
        if ((r11 instanceof CLKey) == false) goto L83;
        r11 = r11.getContainer();
        r11.setEnd(r16);
    L55:
        long r17 = r11.mStart;
        char r18 = r3[(int) r17];
        if (r18 != '\'') goto L58;
    L59:
        if (r18 != r12) goto L62;
        r11.setStart(r17 + 1);
        r11.setEnd(r10 - 1);
        goto L62
    L58:
        if (r18 != '\"') goto L62;
    L90:
        if (r11 == null) goto L98;
        if (r11.isDone() == true) goto L98;
        if ((r11 instanceof CLString) == false) goto L96;
        r11.setStart(((int) r11.mStart) + 1);
    L96:
        r11.setEnd(r4 - 1);
        r11 = r11.getContainer();
    L98:
        if (sDebug == false) goto L100;
        System.out.println("Root: " + r9.toJSON());
    L100:
        return r9;
    L102:
        throw new CLParsingException("invalid json content", null);
    L11:
        r7 = -1;
        goto L12
    }
}
