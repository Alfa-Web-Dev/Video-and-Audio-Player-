package androidx.media3.exoplayer.dash.manifest;

import androidx.media3.common.util.UnstableApi;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class UrlTemplate {
    private static final String BANDWIDTH = "Bandwidth";
    private static final int BANDWIDTH_ID = 3;
    private static final String DEFAULT_FORMAT_TAG = "%01d";
    private static final String ESCAPED_DOLLAR = "$$";
    private static final String NUMBER = "Number";
    private static final int NUMBER_ID = 2;
    private static final String REPRESENTATION = "RepresentationID";
    private static final int REPRESENTATION_ID = 1;
    private static final String TIME = "Time";
    private static final int TIME_ID = 4;
    private final List<String> identifierFormatTags;
    private final List<Integer> identifiers;
    private final List<String> urlPieces;

    private UrlTemplate(List<String> r3, List<Integer> r4, List<String> r5) {
        this.urlPieces = r3;
        this.identifiers = r4;
        this.identifierFormatTags = r5;
    }

    public static UrlTemplate compile(String r3) {
        ArrayList r4 = new ArrayList();
        ArrayList r5 = new ArrayList();
        ArrayList r6 = new ArrayList();
        parseTemplate(r3, r4, r5, r6);
        return new UrlTemplate(r4, r5, r6);
    }

    private static void parseTemplate(String r10, List<String> r11, List<Integer> r12, List<String> r13) {
        r11.add("");
        int r3 = 0;
    L4:
        if (r3 >= r10.length()) goto L50;
        int r4 = r10.indexOf("$", r3);
        byte r5 = -1;
        if (r4 == (-1)) goto L7;
        if (r4 != r3) goto L9;
        if (r10.startsWith(ESCAPED_DOLLAR, r3) == true) goto L12;
        r13.add("");
        int r6 = r3 + 1;
        int r7 = r10.indexOf("$", r6);
        String r8 = r10.substring(r6, r7);
        if (r8.equals(REPRESENTATION) == false) goto L16;
        r12.add(1);
    L49:
        r11.add("");
        r3 = r7 + 1;
        goto L4
    L16:
        int r9 = r8.indexOf("%0");
        if (r9 == (-1)) goto L26;
        String r14 = r8.substring(r9);
        if (r14.endsWith("d") == false) goto L21;
    L25:
        r8 = r8.substring(0, r9);
    L27:
        r8.getClass();
        switch(r8.hashCode()) {
            case -1950496919: goto L39;
            case 2606829: goto L35;
            case 38199441: goto L31;
            default: goto L42;
        };
    L42:
        switch(r5) {
            case 0: goto L47;
            case 1: goto L46;
            case 2: goto L45;
            default: goto L44;
        };
    L45:
        r12.add(3);
    L48:
        r13.set(r12.size() - 1, r14);
        goto L49
    L46:
        r12.add(4);
        goto L48
    L47:
        r12.add(2);
        goto L48
    L44:
        throw new IllegalArgumentException("Invalid template: " + r10);
    L31:
        if (r8.equals(BANDWIDTH) == false) goto L42;
        r5 = 2;
        goto L42
    L35:
        if (r8.equals(TIME) == false) goto L42;
        r5 = 1;
        goto L42
    L39:
        if (r8.equals("Number") == false) goto L42;
        r5 = 0;
        goto L42
    L21:
        if (r14.endsWith("x") == true) goto L25;
        if (r14.endsWith("X") == true) goto L25;
        r14 = r14 + "d";
        goto L25
    L26:
        r14 = DEFAULT_FORMAT_TAG;
        goto L27
    L12:
        r11.set(r12.size(), r11.get(r12.size()) + "$");
        r3 = r3 + 2;
        goto L4
    L9:
        r11.set(r12.size(), r11.get(r12.size()) + r10.substring(r3, r4));
        r3 = r4;
        goto L4
    L7:
        r11.set(r12.size(), r11.get(r12.size()) + r10.substring(r3));
        r3 = r10.length();
        goto L4
    }

    public String buildUri(String r6, long r7, int r9, long r10) {
        StringBuilder r3 = new StringBuilder();
        int r4 = 0;
    L4:
        if (r4 >= this.identifiers.size()) goto L18;
        r3.append(this.urlPieces.get(r4));
        if (this.identifiers.get(r4).intValue() != 1) goto L9;
        r3.append(r6);
    L17:
        r4 = r4 + 1;
        goto L4
    L9:
        if (this.identifiers.get(r4).intValue() != 2) goto L12;
        r3.append(String.format(Locale.US, this.identifierFormatTags.get(r4), new Object[]{Long.valueOf(r7)}));
        goto L17
    L12:
        if (this.identifiers.get(r4).intValue() != 3) goto L15;
        r3.append(String.format(Locale.US, this.identifierFormatTags.get(r4), new Object[]{Integer.valueOf(r9)}));
        goto L17
    L15:
        if (this.identifiers.get(r4).intValue() != 4) goto L17;
        r3.append(String.format(Locale.US, this.identifierFormatTags.get(r4), new Object[]{Long.valueOf(r10)}));
        goto L17
    L18:
        r3.append(this.urlPieces.get(this.identifiers.size()));
        return r3.toString();
    }
}
