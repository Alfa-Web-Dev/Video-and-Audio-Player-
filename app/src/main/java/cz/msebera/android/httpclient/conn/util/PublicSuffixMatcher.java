package cz.msebera.android.httpclient.conn.util;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;
import java.net.IDN;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
public final class PublicSuffixMatcher {
    private final Map<String, DomainType> exceptions;
    private final Map<String, DomainType> rules;

    public PublicSuffixMatcher(Collection<String> r3, Collection<String> r4) {
        this(DomainType.UNKNOWN, r3, r4);
    }

    private static boolean hasEntry(Map<String, DomainType> r3, String r4, DomainType r5) {
        if (r3 != null) goto L5;
        return false;
    L5:
        DomainType r6 = r3.get(r4);
        if (r6 != null) goto L8;
        return false;
    L8:
        if (r5 != null) goto L10;
        return true;
    L10:
        if (r6.equals(r5) == true) goto L15;
        return false;
    L15:
        return true;
    }

    private boolean hasException(String r3, DomainType r4) {
        return hasEntry(this.exceptions, r3, r4);
    }

    private boolean hasRule(String r3, DomainType r4) {
        return hasEntry(this.rules, r3, r4);
    }

    public String getDomainRoot(String r3) {
        return getDomainRoot(r3, null);
    }

    public boolean matches(String r3) {
        return matches(r3, null);
    }

    public PublicSuffixMatcher(DomainType r3, Collection<String> r4, Collection<String> r5) {
        Args.notNull(r3, "Domain type");
        Args.notNull(r4, "Domain suffix rules");
        this.rules = new ConcurrentHashMap(r4.size());
        Iterator<String> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        String r7 = r6.next();
        this.rules.put(r7, r3);
        goto L4
    L6:
        this.exceptions = new ConcurrentHashMap();
        if (r5 == null) goto L12;
        Iterator<String> r8 = r5.iterator();
    L10:
        if (r8.hasNext() == false) goto L15;
        String r9 = r8.next();
        this.exceptions.put(r9, r3);
        goto L10
    L15:
        return;
    }

    public String getDomainRoot(String r8, DomainType r9) {
        if (r8 != null) goto L6;
        return null;
    L6:
        if (r8.startsWith(".") == false) goto L8;
        return null;
    L8:
        String r10 = r8.toLowerCase(Locale.ROOT);
        String r3 = null;
    L9:
        if (r10 == null) goto L27;
        if (hasException(IDN.toUnicode(r10), r9) == true) goto L12;
        if (hasRule(IDN.toUnicode(r10), r9) == true) goto L27;
        int r4 = r10.indexOf(46);
        if (r4 == (-1)) goto L19;
        String r5 = r10.substring(r4 + 1);
    L20:
        if (r5 != null) goto L22;
    L24:
        if (r4 == (-1)) goto L26;
        r3 = r10;
    L26:
        r10 = r5;
        goto L9
    L22:
        if (hasRule("*." + IDN.toUnicode(r5), r9) == false) goto L24;
    L19:
        r5 = null;
        goto L20
    L12:
        return r10;
    L27:
        return r3;
    }

    public boolean matches(String r4, DomainType r5) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (r4.startsWith(".") == false) goto L9;
        r4 = r4.substring(1);
    L9:
        if (getDomainRoot(r4, r5) != null) goto L11;
        return true;
    L11:
        return false;
    }

    public PublicSuffixMatcher(Collection<PublicSuffixList> r6) {
        Args.notNull(r6, "Domain suffix lists");
        this.rules = new ConcurrentHashMap();
        this.exceptions = new ConcurrentHashMap();
        Iterator<PublicSuffixList> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L15;
        PublicSuffixList r3 = r7.next();
        DomainType r4 = r3.getType();
        Iterator<String> r5 = r3.getRules().iterator();
    L7:
        if (r5.hasNext() == false) goto L9;
        String r8 = r5.next();
        this.rules.put(r8, r4);
        goto L7
    L9:
        List<String> r9 = r3.getExceptions();
        if (r9 == null) goto L4;
        Iterator<String> r10 = r9.iterator();
    L13:
        if (r10.hasNext() == false) goto L4;
        String r11 = r10.next();
        this.exceptions.put(r11, r4);
        goto L13
    }
}
