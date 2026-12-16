package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes.dex */
public class CLToken extends CLElement {
    int mIndex;
    char[] mTokenFalse;
    char[] mTokenNull;
    char[] mTokenTrue;
    Type mType;

    static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type FALSE = null;
        public static final Type NULL = null;
        public static final Type TRUE = null;
        public static final Type UNKNOWN = null;

        private static /* synthetic */ Type[] $values() {
            return new Type[]{UNKNOWN, TRUE, FALSE, NULL};
        }

        static {
            UNKNOWN = new Type("UNKNOWN", 0);
            TRUE = new Type("TRUE", 1);
            FALSE = new Type("FALSE", 2);
            NULL = new Type("NULL", 3);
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

    public CLToken(char[] r3) {
        super(r3);
        this.mIndex = 0;
        this.mType = Type.UNKNOWN;
        this.mTokenTrue = "true".toCharArray();
        this.mTokenFalse = "false".toCharArray();
        this.mTokenNull = "null".toCharArray();
    }

    public static CLElement allocate(char[] r3) {
        return new CLToken(r3);
    }

    public boolean getBoolean() throws CLParsingException {
        Type r3 = this.mType;
        if (r3 != Type.TRUE) goto L7;
        return true;
    L7:
        if (r3 != Type.FALSE) goto L11;
        return false;
    L11:
        throw new CLParsingException("this token is not a boolean: <" + content() + ">", this);
    }

    public Type getType() {
        return this.mType;
    }

    public boolean isNull() throws CLParsingException {
        if (this.mType != Type.NULL) goto L7;
        return true;
    L7:
        throw new CLParsingException("this token is not a null: <" + content() + ">", this);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    protected String toFormattedJSON(int r3, int r4) {
        StringBuilder r5 = new StringBuilder();
        addIndent(r5, r3);
        r5.append(content());
        return r5.toString();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    protected String toJSON() {
        if (CLParser.sDebug == false) goto L7;
        return "<" + content() + ">";
    L7:
        return content();
    }

    public boolean validate(char r6, long r7) {
        int r3 = this.mType.ordinal();
        boolean r4 = false;
        if (r3 == 0) goto L31;
        if (r3 != 1) goto L6;
        char[] r5 = this.mTokenTrue;
        int r8 = this.mIndex;
        if (r5[r8] != r6) goto L27;
        r4 = true;
    L27:
        if (r4 == true) goto L29;
    L41:
        this.mIndex++;
        return r4;
    L29:
        if ((r8 + 1) != r5.length) goto L41;
        setEnd(r7);
        goto L41
    L6:
        if (r3 != 2) goto L8;
        char[] r9 = this.mTokenFalse;
        int r10 = this.mIndex;
        if (r9[r10] != r6) goto L20;
        r4 = true;
    L20:
        if (r4 == false) goto L41;
        if ((r10 + 1) != r9.length) goto L41;
        setEnd(r7);
        goto L41
    L8:
        if (r3 != 3) goto L41;
        char[] r11 = this.mTokenNull;
        int r12 = this.mIndex;
        if (r11[r12] != r6) goto L13;
        r4 = true;
    L13:
        if (r4 == false) goto L41;
        if ((r12 + 1) != r11.length) goto L41;
        setEnd(r7);
        goto L41
    L31:
        char[] r13 = this.mTokenTrue;
        int r14 = this.mIndex;
        if (r13[r14] != r6) goto L36;
        this.mType = Type.TRUE;
    L34:
        r4 = true;
        goto L41
    L36:
        if (this.mTokenFalse[r14] != r6) goto L39;
        this.mType = Type.FALSE;
        goto L34
    L39:
        if (this.mTokenNull[r14] != r6) goto L41;
        this.mType = Type.NULL;
        goto L34
    }
}
