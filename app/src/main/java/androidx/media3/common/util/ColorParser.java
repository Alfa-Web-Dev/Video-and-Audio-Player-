package androidx.media3.common.util;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ViewCompat;
import com.google.common.base.Ascii;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ColorParser {
    private static final Map<String, Integer> COLOR_MAP = null;
    private static final String RGB = "rgb";
    private static final String RGBA = "rgba";
    private static final Pattern RGBA_PATTERN_FLOAT_ALPHA = null;
    private static final Pattern RGBA_PATTERN_INT_ALPHA = null;
    private static final Pattern RGB_PATTERN = null;

    static {
        RGB_PATTERN = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
        RGBA_PATTERN_INT_ALPHA = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
        RGBA_PATTERN_FLOAT_ALPHA = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");
        HashMap r3 = new HashMap();
        COLOR_MAP = r3;
        r3.put("aliceblue", -984833);
        r3.put("antiquewhite", -332841);
        r3.put("aqua", -16711681);
        r3.put("aquamarine", -8388652);
        r3.put("azure", -983041);
        r3.put("beige", -657956);
        r3.put("bisque", -6972);
        r3.put("black", Integer.valueOf(ViewCompat.MEASURED_STATE_MASK));
        r3.put("blanchedalmond", -5171);
        r3.put("blue", -16776961);
        r3.put("blueviolet", -7722014);
        r3.put("brown", -5952982);
        r3.put("burlywood", -2180985);
        r3.put("cadetblue", -10510688);
        r3.put("chartreuse", -8388864);
        r3.put("chocolate", -2987746);
        r3.put("coral", -32944);
        r3.put("cornflowerblue", -10185235);
        r3.put("cornsilk", -1828);
        r3.put("crimson", -2354116);
        r3.put("cyan", -16711681);
        r3.put("darkblue", -16777077);
        r3.put("darkcyan", -16741493);
        r3.put("darkgoldenrod", -4684277);
        r3.put("darkgray", -5658199);
        r3.put("darkgreen", -16751616);
        r3.put("darkgrey", -5658199);
        r3.put("darkkhaki", -4343957);
        r3.put("darkmagenta", -7667573);
        r3.put("darkolivegreen", -11179217);
        r3.put("darkorange", -29696);
        r3.put("darkorchid", -6737204);
        r3.put("darkred", -7667712);
        r3.put("darksalmon", -1468806);
        r3.put("darkseagreen", -7357297);
        r3.put("darkslateblue", -12042869);
        r3.put("darkslategray", -13676721);
        r3.put("darkslategrey", -13676721);
        r3.put("darkturquoise", -16724271);
        r3.put("darkviolet", -7077677);
        r3.put("deeppink", -60269);
        r3.put("deepskyblue", -16728065);
        r3.put("dimgray", -9868951);
        r3.put("dimgrey", -9868951);
        r3.put("dodgerblue", -14774017);
        r3.put("firebrick", -5103070);
        r3.put("floralwhite", -1296);
        r3.put("forestgreen", -14513374);
        r3.put("fuchsia", -65281);
        r3.put("gainsboro", -2302756);
        r3.put("ghostwhite", -460545);
        r3.put("gold", -10496);
        r3.put("goldenrod", -2448096);
        r3.put("gray", -8355712);
        r3.put("green", -16744448);
        r3.put("greenyellow", -5374161);
        r3.put("grey", -8355712);
        r3.put("honeydew", -983056);
        r3.put("hotpink", -38476);
        r3.put("indianred", -3318692);
        r3.put("indigo", -11861886);
        r3.put("ivory", -16);
        r3.put("khaki", -989556);
        r3.put("lavender", -1644806);
        r3.put("lavenderblush", -3851);
        r3.put("lawngreen", -8586240);
        r3.put("lemonchiffon", -1331);
        r3.put("lightblue", -5383962);
        r3.put("lightcoral", -1015680);
        r3.put("lightcyan", -2031617);
        r3.put("lightgoldenrodyellow", -329006);
        r3.put("lightgray", -2894893);
        r3.put("lightgreen", -7278960);
        r3.put("lightgrey", -2894893);
        r3.put("lightpink", -18751);
        r3.put("lightsalmon", -24454);
        r3.put("lightseagreen", -14634326);
        r3.put("lightskyblue", -7876870);
        r3.put("lightslategray", -8943463);
        r3.put("lightslategrey", -8943463);
        r3.put("lightsteelblue", -5192482);
        r3.put("lightyellow", -32);
        r3.put("lime", -16711936);
        r3.put("limegreen", -13447886);
        r3.put("linen", -331546);
        r3.put("magenta", -65281);
        r3.put("maroon", -8388608);
        r3.put("mediumaquamarine", -10039894);
        r3.put("mediumblue", -16777011);
        r3.put("mediumorchid", -4565549);
        r3.put("mediumpurple", -7114533);
        r3.put("mediumseagreen", -12799119);
        r3.put("mediumslateblue", -8689426);
        r3.put("mediumspringgreen", -16713062);
        r3.put("mediumturquoise", -12004916);
        r3.put("mediumvioletred", -3730043);
        r3.put("midnightblue", -15132304);
        r3.put("mintcream", -655366);
        r3.put("mistyrose", -6943);
        r3.put("moccasin", -6987);
        r3.put("navajowhite", -8531);
        r3.put("navy", -16777088);
        r3.put("oldlace", -133658);
        r3.put("olive", -8355840);
        r3.put("olivedrab", -9728477);
        r3.put("orange", -23296);
        r3.put("orangered", -47872);
        r3.put("orchid", -2461482);
        r3.put("palegoldenrod", -1120086);
        r3.put("palegreen", -6751336);
        r3.put("paleturquoise", -5247250);
        r3.put("palevioletred", -2396013);
        r3.put("papayawhip", -4139);
        r3.put("peachpuff", -9543);
        r3.put("peru", -3308225);
        r3.put("pink", -16181);
        r3.put("plum", -2252579);
        r3.put("powderblue", -5185306);
        r3.put("purple", -8388480);
        r3.put("rebeccapurple", -10079335);
        r3.put("red", Integer.valueOf(SupportMenu.CATEGORY_MASK));
        r3.put("rosybrown", -4419697);
        r3.put("royalblue", -12490271);
        r3.put("saddlebrown", -7650029);
        r3.put("salmon", -360334);
        r3.put("sandybrown", -744352);
        r3.put("seagreen", -13726889);
        r3.put("seashell", -2578);
        r3.put("sienna", -6270419);
        r3.put("silver", -4144960);
        r3.put("skyblue", -7876885);
        r3.put("slateblue", -9807155);
        r3.put("slategray", -9404272);
        r3.put("slategrey", -9404272);
        r3.put("snow", -1286);
        r3.put("springgreen", -16711809);
        r3.put("steelblue", -12156236);
        r3.put("tan", -2968436);
        r3.put("teal", -16744320);
        r3.put("thistle", -2572328);
        r3.put("tomato", -40121);
        r3.put("transparent", 0);
        r3.put("turquoise", -12525360);
        r3.put("violet", -1146130);
        r3.put("wheat", -663885);
        r3.put("white", -1);
        r3.put("whitesmoke", -657931);
        r3.put("yellow", -256);
        r3.put("yellowgreen", -6632142);
    }

    private ColorParser() {
    }

    @ColorInt
    private static int parseColorInternal(String r5, boolean r6) {
        Preconditions.d(!TextUtils.isEmpty(r5));
        String r7 = r5.replace(" ", "");
        if (r7.charAt(0) != '#') goto L15;
        int r8 = (int) Long.parseLong(r7.substring(1), 16);
        if (r7.length() != 7) goto L9;
        return (-16777216) | r8;
    L9:
        if (r7.length() != 9) goto L13;
        return ((r8 & 255) << 24) | (r8 >>> 8);
    L13:
        throw new IllegalArgumentException();
    L15:
        if (r7.startsWith(RGBA) == false) goto L28;
        if (r6 == false) goto L18;
        Pattern r3 = RGBA_PATTERN_FLOAT_ALPHA;
    L19:
        Matcher r9 = r3.matcher(r7);
        if (r9.matches() == false) goto L38;
        if (r6 == false) goto L24;
        int r10 = (int) (Float.parseFloat((String) Preconditions.t(r9.group(4))) * 255.0f);
    L26:
        return Color.argb(r10, Integer.parseInt((String) Preconditions.t(r9.group(1)), 10), Integer.parseInt((String) Preconditions.t(r9.group(2)), 10), Integer.parseInt((String) Preconditions.t(r9.group(3)), 10));
    L24:
        r10 = Integer.parseInt((String) Preconditions.t(r9.group(4)), 10);
    L38:
        throw new IllegalArgumentException();
    L18:
        r3 = RGBA_PATTERN_INT_ALPHA;
        goto L19
    L28:
        if (r7.startsWith(RGB) == false) goto L33;
        Matcher r11 = RGB_PATTERN.matcher(r7);
        if (r11.matches() == false) goto L38;
        return Color.rgb(Integer.parseInt((String) Preconditions.t(r11.group(1)), 10), Integer.parseInt((String) Preconditions.t(r11.group(2)), 10), Integer.parseInt((String) Preconditions.t(r11.group(3)), 10));
    L33:
        Integer r12 = COLOR_MAP.get(Ascii.f(r7));
        if (r12 == null) goto L38;
        return r12.intValue();
    }

    @ColorInt
    public static int parseCssColor(String r3) {
        return parseColorInternal(r3, true);
    }

    @ColorInt
    public static int parseTtmlColor(String r3) {
        return parseColorInternal(r3, false);
    }
}
