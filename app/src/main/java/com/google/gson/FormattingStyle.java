package com.google.gson;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class FormattingStyle {
    public static final FormattingStyle COMPACT = null;
    public static final FormattingStyle PRETTY = null;
    private final String indent;
    private final String newline;
    private final boolean spaceAfterSeparators;

    static {
        COMPACT = new FormattingStyle("", "", false);
        PRETTY = new FormattingStyle("\n", "  ", true);
    }

    private FormattingStyle(String r3, String r4, boolean r5) {
        Objects.requireNonNull(r3, "newline == null");
        Objects.requireNonNull(r4, "indent == null");
        if (r3.matches("[\r\n]*") == false) goto L11;
        if (r4.matches("[ \t]*") == false) goto L9;
        this.newline = r3;
        this.indent = r4;
        this.spaceAfterSeparators = r5;
        return;
    L9:
        throw new IllegalArgumentException("Only combinations of spaces and tabs are allowed in indent.");
    L11:
        throw new IllegalArgumentException("Only combinations of \\n and \\r are allowed in newline.");
    }

    public String getIndent() {
        return this.indent;
    }

    public String getNewline() {
        return this.newline;
    }

    public boolean usesSpaceAfterSeparators() {
        return this.spaceAfterSeparators;
    }

    public FormattingStyle withIndent(String r4) {
        return new FormattingStyle(this.newline, r4, this.spaceAfterSeparators);
    }

    public FormattingStyle withNewline(String r4) {
        return new FormattingStyle(r4, this.indent, this.spaceAfterSeparators);
    }

    public FormattingStyle withSpaceAfterSeparators(boolean r4) {
        return new FormattingStyle(this.newline, this.indent, r4);
    }
}
