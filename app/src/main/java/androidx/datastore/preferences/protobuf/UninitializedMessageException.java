package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class UninitializedMessageException extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;
    private final List<String> missingFields;

    public UninitializedMessageException(MessageLite r3) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.missingFields = null;
    }

    private static String buildDescription(List<String> r4) {
        StringBuilder r3 = new StringBuilder("Message missing required fields: ");
        Iterator<String> r5 = r4.iterator();
        boolean r6 = true;
    L4:
        if (r5.hasNext() == false) goto L11;
        String r7 = r5.next();
        if (r6 == false) goto L8;
        r6 = false;
    L9:
        r3.append(r7);
        goto L4
    L8:
        r3.append(", ");
        goto L9
    L11:
        return r3.toString();
    }

    public InvalidProtocolBufferException asInvalidProtocolBufferException() {
        return new InvalidProtocolBufferException(getMessage());
    }

    public List<String> getMissingFields() {
        return Collections.unmodifiableList(this.missingFields);
    }

    public UninitializedMessageException(List<String> r3) {
        super(buildDescription(r3));
        this.missingFields = r3;
    }
}
