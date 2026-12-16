package cz.msebera.android.httpclient.conn.util;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public final class PublicSuffixList {
    private final List<String> exceptions;
    private final List<String> rules;
    private final DomainType type;

    public PublicSuffixList(DomainType r3, List<String> r4, List<String> r5) {
        this.type = (DomainType) Args.notNull(r3, "Domain type");
        this.rules = Collections.unmodifiableList((List) Args.notNull(r4, "Domain suffix rules"));
        if (r5 != null) goto L6;
        r5 = Collections.EMPTY_LIST;
    L6:
        this.exceptions = Collections.unmodifiableList(r5);
    }

    public List<String> getExceptions() {
        return this.exceptions;
    }

    public List<String> getRules() {
        return this.rules;
    }

    public DomainType getType() {
        return this.type;
    }

    public PublicSuffixList(List<String> r3, List<String> r4) {
        this(DomainType.UNKNOWN, r3, r4);
    }
}
