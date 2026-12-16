package org.jaudiotagger.tag.id3.valuepair;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final enum StandardIPLSKey extends Enum<StandardIPLSKey> {
    private static final /* synthetic */ StandardIPLSKey[] $VALUES = null;
    public static final StandardIPLSKey ARRANGER = null;
    public static final StandardIPLSKey DJMIXER = null;
    public static final StandardIPLSKey ENGINEER = null;
    public static final StandardIPLSKey MIXER = null;
    public static final StandardIPLSKey PRODUCER = null;
    private static final Map<String, StandardIPLSKey> lookup = null;
    private String key;

    static {
        StandardIPLSKey r3 = new StandardIPLSKey("ENGINEER", 0, "engineer");
        ENGINEER = r3;
        StandardIPLSKey r4 = new StandardIPLSKey("MIXER", 1, "mix");
        MIXER = r4;
        StandardIPLSKey r5 = new StandardIPLSKey("DJMIXER", 2, "DJ-mix");
        DJMIXER = r5;
        StandardIPLSKey r6 = new StandardIPLSKey("PRODUCER", 3, "producer");
        PRODUCER = r6;
        StandardIPLSKey r7 = new StandardIPLSKey("ARRANGER", 4, "arranger");
        ARRANGER = r7;
        $VALUES = new StandardIPLSKey[]{r3, r4, r5, r6, r7};
        lookup = new HashMap();
        Iterator r8 = EnumSet.allOf(StandardIPLSKey.class).iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        StandardIPLSKey r9 = (StandardIPLSKey) r8.next();
        lookup.put(r9.getKey(), r9);
        goto L4
    }

    private StandardIPLSKey(String r3, int r4, String r5) {
        super(r3, r4);
        this.key = r5;
    }

    public static StandardIPLSKey get(String r3) {
        return lookup.get(r3);
    }

    public static boolean isKey(String r3) {
        if (get(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    public static StandardIPLSKey valueOf(String r3) {
        return (StandardIPLSKey) Enum.valueOf(StandardIPLSKey.class, r3);
    }

    public static StandardIPLSKey[] values() {
        return (StandardIPLSKey[]) $VALUES.clone();
    }

    public String getKey() {
        return this.key;
    }
}
