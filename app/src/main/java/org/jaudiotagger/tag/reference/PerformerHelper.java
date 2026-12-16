package org.jaudiotagger.tag.reference;

/* JADX INFO: loaded from: classes6.dex */
public class PerformerHelper {
    public PerformerHelper() {
    }

    public static String formatForId3(String r3, String r4) {
        return r4.toLowerCase() + 0 + r3;
    }

    public static String formatForNonId3(String r3, String r4) {
        return r3 + " (" + r4.toLowerCase() + ")";
    }
}
