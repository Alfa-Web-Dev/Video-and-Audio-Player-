package org.apache.http.message;

import java.util.NoSuchElementException;
import org.apache.http.HeaderIterator;
import org.apache.http.ParseException;
import org.apache.http.TokenIterator;

/* JADX INFO: loaded from: classes7.dex */
public class BasicTokenIterator implements TokenIterator {
    public static final String HTTP_SEPARATORS = " ,;=()<>@:\\\"/[]?{}\t";
    protected String currentHeader;
    protected String currentToken;
    protected final HeaderIterator headerIt;
    protected int searchPos;

    public BasicTokenIterator(HeaderIterator r3) {
        if (r3 == null) goto L7;
        this.headerIt = r3;
        this.searchPos = findNext(-1);
        return;
    L7:
        throw new IllegalArgumentException("Header iterator must not be null.");
    }

    protected String createToken(String r3, int r4, int r5) {
        return r3.substring(r4, r5);
    }

    protected int findNext(int r3) throws ParseException {
        if (r3 < 0) goto L5;
        int r4 = findTokenSeparator(r3);
    L9:
        int r5 = findTokenStart(r4);
        if (r5 >= 0) goto L13;
        this.currentToken = null;
        return -1;
    L13:
        int r6 = findTokenEnd(r5);
        this.currentToken = createToken(this.currentHeader, r5, r6);
        return r6;
    L5:
        if (this.headerIt.hasNext() == true) goto L7;
        return -1;
    L7:
        this.currentHeader = this.headerIt.nextHeader().getValue();
        r4 = 0;
        goto L9
    }

    protected int findTokenEnd(int r4) {
        if (r4 < 0) goto L10;
        int r3 = this.currentHeader.length();
    L4:
        r4 = r4 + 1;
        if (r4 >= r3) goto L9;
        if (isTokenChar(this.currentHeader.charAt(r4)) == true) goto L4;
    L9:
        return r4;
    L10:
        StringBuffer r5 = new StringBuffer();
        r5.append("Token start position must not be negative: ");
        r5.append(r4);
        throw new IllegalArgumentException(r5.toString());
    }

    protected int findTokenSeparator(int r5) {
        if (r5 < 0) goto L19;
        int r3 = this.currentHeader.length();
        boolean r4 = false;
    L4:
        if (r4 == true) goto L18;
        if (r5 >= r3) goto L18;
        char r6 = this.currentHeader.charAt(r5);
        if (isTokenSeparator(r6) == true) goto L8;
        if (isWhitespace(r6) == false) goto L13;
        r5 = r5 + 1;
        goto L4
    L13:
        if (isTokenChar(r6) == false) goto L16;
        StringBuffer r7 = new StringBuffer();
        r7.append("Tokens without separator (pos ");
        r7.append(r5);
        r7.append("): ");
        r7.append(this.currentHeader);
        throw new ParseException(r7.toString());
    L16:
        StringBuffer r8 = new StringBuffer();
        r8.append("Invalid character after token (pos ");
        r8.append(r5);
        r8.append("): ");
        r8.append(this.currentHeader);
        throw new ParseException(r8.toString());
    L8:
        r4 = true;
    L18:
        return r5;
    L19:
        StringBuffer r9 = new StringBuffer();
        r9.append("Search position must not be negative: ");
        r9.append(r5);
        throw new IllegalArgumentException(r9.toString());
    }

    protected int findTokenStart(int r6) {
        if (r6 < 0) goto L30;
        boolean r3 = false;
    L4:
        if (r3 == true) goto L26;
        String r4 = this.currentHeader;
        if (r4 == null) goto L26;
        int r5 = r4.length();
    L8:
        if (r3 == true) goto L21;
        if (r6 >= r5) goto L21;
        char r7 = this.currentHeader.charAt(r6);
        if (isTokenSeparator(r7) == true) goto L20;
        if (isWhitespace(r7) == true) goto L20;
        if (isTokenChar(this.currentHeader.charAt(r6)) == false) goto L18;
        r3 = true;
        goto L8
    L18:
        StringBuffer r8 = new StringBuffer();
        r8.append("Invalid character before token (pos ");
        r8.append(r6);
        r8.append("): ");
        r8.append(this.currentHeader);
        throw new ParseException(r8.toString());
    L20:
        r6 = r6 + 1;
    L21:
        if (r3 == true) goto L4;
        if (this.headerIt.hasNext() == true) goto L24;
        this.currentHeader = null;
        goto L4
    L24:
        this.currentHeader = this.headerIt.nextHeader().getValue();
        r6 = 0;
    L26:
        if (r3 == false) goto L28;
        return r6;
    L28:
        return -1;
    L30:
        StringBuffer r9 = new StringBuffer();
        r9.append("Search position must not be negative: ");
        r9.append(r6);
        throw new IllegalArgumentException(r9.toString());
    }

    @Override // org.apache.http.TokenIterator, java.util.Iterator
    public boolean hasNext() {
        if (this.currentToken == null) goto L6;
        return true;
    L6:
        return false;
    }

    protected boolean isHttpSeparator(char r3) {
        if (" ,;=()<>@:\\\"/[]?{}\t".indexOf(r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    protected boolean isTokenChar(char r4) {
        if (Character.isLetterOrDigit(r4) == false) goto L6;
        return true;
    L6:
        if (Character.isISOControl(r4) == false) goto L9;
        return false;
    L9:
        if (isHttpSeparator(r4) == false) goto L11;
        return false;
    L11:
        return true;
    }

    protected boolean isTokenSeparator(char r3) {
        if (r3 != ',') goto L6;
        return true;
    L6:
        return false;
    }

    protected boolean isWhitespace(char r3) {
        if (r3 != '\t') goto L5;
        return true;
    L5:
        if (Character.isSpaceChar(r3) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() throws NoSuchElementException, ParseException {
        return nextToken();
    }

    @Override // org.apache.http.TokenIterator
    public String nextToken() throws NoSuchElementException, ParseException {
        String r3 = this.currentToken;
        if (r3 == null) goto L7;
        this.searchPos = findNext(this.searchPos);
        return r3;
    L7:
        throw new NoSuchElementException("Iteration already finished.");
    }

    @Override // java.util.Iterator
    public final void remove() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Removing tokens is not supported.");
    }
}
