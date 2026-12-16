package org.jsoup.parser;

import org.jsoup.helper.Validate;
import org.jsoup.nodes.Attributes;

/* JADX INFO: loaded from: classes6.dex */
abstract class Token {

    /* JADX INFO: renamed from: org.jsoup.parser.Token$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class CData extends Character {
        @Override // org.jsoup.parser.Token.Character
        public String toString() {
            return "<![CDATA[" + a() + "]]>";
        }
    }

    static class Character extends Token {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f99145a;

        String a() {
            return this.f99145a;
        }

        public String toString() {
            return a();
        }
    }

    static final class Comment extends Token {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final StringBuilder f99146a;

        String a() {
            return this.f99146a.toString();
        }

        public String toString() {
            return "<!--" + a() + "-->";
        }
    }

    static final class Doctype extends Token {
    }

    static final class EOF extends Token {
    }

    static final class EndTag extends Tag {
        public String toString() {
            return "</" + a() + ">";
        }
    }

    static final class StartTag extends Tag {
        public String toString() {
            Attributes r3 = this.f99148b;
            if (r3 == null) goto L9;
            if (r3.size() <= 0) goto L9;
            return "<" + a() + " " + this.f99148b.toString() + ">";
        L9:
            return "<" + a() + ">";
        }
    }

    static abstract class Tag extends Token {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected String f99147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Attributes f99148b;

        final String a() {
            String r3 = this.f99147a;
            if (r3 != null) goto L5;
        L8:
            boolean r4 = true;
        L9:
            Validate.a(r4);
            return this.f99147a;
        L5:
            if (r3.length() == 0) goto L8;
            r4 = false;
            goto L9
        }
    }

    public static final enum TokenType extends Enum<TokenType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final TokenType f99149a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final TokenType f99150b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final TokenType f99151c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final TokenType f99152d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final TokenType f99153e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final TokenType f99154f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ TokenType[] f99155g = null;

        static {
            TokenType r3 = new TokenType("Doctype", 0);
            f99149a = r3;
            TokenType r4 = new TokenType("StartTag", 1);
            f99150b = r4;
            TokenType r5 = new TokenType("EndTag", 2);
            f99151c = r5;
            TokenType r6 = new TokenType("Comment", 3);
            f99152d = r6;
            TokenType r7 = new TokenType("Character", 4);
            f99153e = r7;
            TokenType r8 = new TokenType("EOF", 5);
            f99154f = r8;
            f99155g = new TokenType[]{r3, r4, r5, r6, r7, r8};
        }

        private TokenType(String r3, int r4) {
            super(r3, r4);
        }

        public static TokenType valueOf(String r3) {
            return (TokenType) Enum.valueOf(TokenType.class, r3);
        }

        public static TokenType[] values() {
            return (TokenType[]) f99155g.clone();
        }
    }
}
