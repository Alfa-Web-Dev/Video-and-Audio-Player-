package com.google.android.gms.cast;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.accessibility.CaptioningManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.CastUtils;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.PlatformVersion;
import com.rareprob.adsengine.ListAdTypeShortCode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "TextTrackStyleCreator")
@SafeParcelable.Reserved({1})
public final class TextTrackStyle extends AbstractSafeParcelable {
    public static final int COLOR_UNSPECIFIED = 0;

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<TextTrackStyle> CREATOR = null;
    public static final float DEFAULT_FONT_SCALE = 1.0f;
    public static final int EDGE_TYPE_DEPRESSED = 4;
    public static final int EDGE_TYPE_DROP_SHADOW = 2;
    public static final int EDGE_TYPE_NONE = 0;
    public static final int EDGE_TYPE_OUTLINE = 1;
    public static final int EDGE_TYPE_RAISED = 3;
    public static final int EDGE_TYPE_UNSPECIFIED = -1;
    public static final int FONT_FAMILY_CASUAL = 4;
    public static final int FONT_FAMILY_CURSIVE = 5;
    public static final int FONT_FAMILY_MONOSPACED_SANS_SERIF = 1;
    public static final int FONT_FAMILY_MONOSPACED_SERIF = 3;
    public static final int FONT_FAMILY_SANS_SERIF = 0;
    public static final int FONT_FAMILY_SERIF = 2;
    public static final int FONT_FAMILY_SMALL_CAPITALS = 6;
    public static final int FONT_FAMILY_UNSPECIFIED = -1;
    public static final int FONT_STYLE_BOLD = 1;
    public static final int FONT_STYLE_BOLD_ITALIC = 3;
    public static final int FONT_STYLE_ITALIC = 2;
    public static final int FONT_STYLE_NORMAL = 0;
    public static final int FONT_STYLE_UNSPECIFIED = -1;
    public static final int WINDOW_TYPE_NONE = 0;
    public static final int WINDOW_TYPE_NORMAL = 1;
    public static final int WINDOW_TYPE_ROUNDED = 2;
    public static final int WINDOW_TYPE_UNSPECIFIED = -1;

    @Nullable
    @SafeParcelable.Field(id = 13)
    String zza;

    @SafeParcelable.Field(getter = "getFontScale", id = 2)
    private float zzb;

    @SafeParcelable.Field(getter = "getForegroundColor", id = 3)
    private int zzc;

    @SafeParcelable.Field(getter = "getBackgroundColor", id = 4)
    private int zzd;

    @SafeParcelable.Field(getter = "getEdgeType", id = 5)
    private int zze;

    @SafeParcelable.Field(getter = "getEdgeColor", id = 6)
    private int zzf;

    @SafeParcelable.Field(getter = "getWindowType", id = 7)
    private int zzg;

    @SafeParcelable.Field(getter = "getWindowColor", id = 8)
    private int zzh;

    @SafeParcelable.Field(getter = "getWindowCornerRadius", id = 9)
    private int zzi;

    @Nullable
    @SafeParcelable.Field(getter = "getFontFamily", id = 10)
    private String zzj;

    @SafeParcelable.Field(getter = "getFontGenericFamily", id = 11)
    private int zzk;

    @SafeParcelable.Field(getter = "getFontStyle", id = 12)
    private int zzl;

    @Nullable
    private JSONObject zzm;

    static {
        CREATOR = new zzds();
    }

    public TextTrackStyle() {
        this(1.0f, 0, 0, -1, 0, -1, 0, 0, null, -1, -1, null);
    }

    @NonNull
    @TargetApi(19)
    public static TextTrackStyle fromSystemSettings(@NonNull Context r5) {
        TextTrackStyle r3 = new TextTrackStyle();
        if (PlatformVersion.isAtLeastKitKat() == false) goto L38;
        CaptioningManager r6 = (CaptioningManager) r5.getSystemService("captioning");
        if (r6 == null) goto L38;
        r3.setFontScale(r6.getFontScale());
        CaptioningManager.CaptionStyle r7 = r6.getUserStyle();
        r3.setBackgroundColor(r7.backgroundColor);
        r3.setForegroundColor(r7.foregroundColor);
        int r4 = r7.edgeType;
        if (r4 == 1) goto L13;
        if (r4 == 2) goto L12;
        r3.setEdgeType(0);
    L14:
        r3.setEdgeColor(r7.edgeColor);
        Typeface r8 = r7.getTypeface();
        if (r8 == null) goto L38;
        if (Typeface.MONOSPACE.equals(r8) == false) goto L20;
        r3.setFontGenericFamily(1);
    L26:
        boolean r9 = r8.isBold();
        boolean r10 = r8.isItalic();
        if (r9 == false) goto L31;
        if (r10 == false) goto L31;
        r3.setFontStyle(3);
        return r3;
    L31:
        if (r9 == false) goto L34;
        r3.setFontStyle(1);
        return r3;
    L34:
        if (r10 == false) goto L37;
        r3.setFontStyle(2);
        return r3;
    L37:
        r3.setFontStyle(0);
        goto L38
    L20:
        if (Typeface.SANS_SERIF.equals(r8) == false) goto L23;
        r3.setFontGenericFamily(0);
        goto L26
    L23:
        if (Typeface.SERIF.equals(r8) == false) goto L25;
        r3.setFontGenericFamily(2);
        goto L26
    L25:
        r3.setFontGenericFamily(0);
        goto L26
    L12:
        r3.setEdgeType(2);
        goto L14
    L13:
        r3.setEdgeType(1);
    L38:
        return r3;
    }

    private static final int zzb(String r7) {
        if (r7 != null) goto L5;
    L11:
        return 0;
    L5:
        if (r7.length() != 9) goto L11;
        if (r7.charAt(0) != '#') goto L11;
        int r3 = Integer.parseInt(r7.substring(1, 3), 16);     // Catch: NumberFormatException -> L12
        int r4 = Integer.parseInt(r7.substring(3, 5), 16);     // Catch: NumberFormatException -> L12
        int r5 = Integer.parseInt(r7.substring(5, 7), 16);     // Catch: NumberFormatException -> L12
        return Color.argb(Integer.parseInt(r7.substring(7, 9), 16), r3, r4, r5);
    }

    private static final String zzc(int r3) {
        return String.format("#%02X%02X%02X%02X", new Object[]{Integer.valueOf(Color.red(r3)), Integer.valueOf(Color.green(r3)), Integer.valueOf(Color.blue(r3)), Integer.valueOf(Color.alpha(r3))});
    }

    public boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if ((r7 instanceof TextTrackStyle) == true) goto L8;
        return false;
    L8:
        TextTrackStyle r8 = (TextTrackStyle) r7;
        JSONObject r3 = this.zzm;
        if (r3 == null) goto L11;
        boolean r4 = false;
    L12:
        JSONObject r5 = r8.zzm;
        if (r5 == null) goto L15;
        boolean r6 = false;
    L16:
        if (r4 == r6) goto L18;
        return false;
    L18:
        if (r3 == null) goto L25;
        if (r5 == null) goto L25;
        if (JsonUtils.areJsonValuesEquivalent(r3, r5) == true) goto L25;
        return false;
    L25:
        if (this.zzb == r8.zzb) goto L27;
    L47:
        return false;
    L27:
        if (this.zzc != r8.zzc) goto L47;
        if (this.zzd != r8.zzd) goto L47;
        if (this.zze != r8.zze) goto L47;
        if (this.zzf != r8.zzf) goto L47;
        if (this.zzg != r8.zzg) goto L47;
        if (this.zzh != r8.zzh) goto L47;
        if (this.zzi != r8.zzi) goto L47;
        if (CastUtils.zze(this.zzj, r8.zzj) == false) goto L47;
        if (this.zzk != r8.zzk) goto L47;
        if (this.zzl != r8.zzl) goto L47;
        return true;
    L15:
        r6 = true;
        goto L16
    L11:
        r4 = true;
        goto L12
    }

    @KeepForSdk
    public void fromJson(@NonNull JSONObject r10) throws JSONException {
        this.zzb = (float) r10.optDouble("fontScale", 1.0d);
        this.zzc = zzb(r10.optString("foregroundColor"));
        this.zzd = zzb(r10.optString("backgroundColor"));
        if (r10.has("edgeType") == false) goto L19;
        String r3 = r10.getString("edgeType");
        if (ListAdTypeShortCode.NONE.equals(r3) == false) goto L8;
        this.zze = 0;
        goto L19
    L8:
        if ("OUTLINE".equals(r3) == false) goto L11;
        this.zze = 1;
        goto L19
    L11:
        if ("DROP_SHADOW".equals(r3) == false) goto L14;
        this.zze = 2;
        goto L19
    L14:
        if ("RAISED".equals(r3) == false) goto L17;
        this.zze = 3;
        goto L19
    L17:
        if ("DEPRESSED".equals(r3) == false) goto L19;
        this.zze = 4;
    L19:
        this.zzf = zzb(r10.optString("edgeColor"));
        if (r10.has("windowType") == false) goto L30;
        String r4 = r10.getString("windowType");
        if (ListAdTypeShortCode.NONE.equals(r4) == false) goto L25;
        this.zzg = 0;
        goto L30
    L25:
        if ("NORMAL".equals(r4) == false) goto L28;
        this.zzg = 1;
        goto L30
    L28:
        if ("ROUNDED_CORNERS".equals(r4) == false) goto L30;
        this.zzg = 2;
    L30:
        this.zzh = zzb(r10.optString("windowColor"));
        if (this.zzg != 2) goto L33;
        this.zzi = r10.optInt("windowRoundedCornerRadius", 0);
    L33:
        this.zzj = CastUtils.optStringOrNull(r10, "fontFamily");
        if (r10.has("fontGenericFamily") == false) goto L57;
        String r5 = r10.getString("fontGenericFamily");
        if ("SANS_SERIF".equals(r5) == false) goto L39;
        this.zzk = 0;
        goto L57
    L39:
        if ("MONOSPACED_SANS_SERIF".equals(r5) == false) goto L42;
        this.zzk = 1;
        goto L57
    L42:
        if ("SERIF".equals(r5) == false) goto L45;
        this.zzk = 2;
        goto L57
    L45:
        if ("MONOSPACED_SERIF".equals(r5) == false) goto L48;
        this.zzk = 3;
        goto L57
    L48:
        if ("CASUAL".equals(r5) == false) goto L51;
        this.zzk = 4;
        goto L57
    L51:
        if ("CURSIVE".equals(r5) == false) goto L54;
        this.zzk = 5;
        goto L57
    L54:
        if ("SMALL_CAPITALS".equals(r5) == false) goto L57;
        this.zzk = 6;
    L57:
        if (r10.has("fontStyle") == false) goto L70;
        String r6 = r10.getString("fontStyle");
        if ("NORMAL".equals(r6) == false) goto L62;
        this.zzl = 0;
        goto L70
    L62:
        if ("BOLD".equals(r6) == false) goto L65;
        this.zzl = 1;
        goto L70
    L65:
        if ("ITALIC".equals(r6) == false) goto L68;
        this.zzl = 2;
        goto L70
    L68:
        if ("BOLD_ITALIC".equals(r6) == false) goto L70;
        this.zzl = 3;
    L70:
        this.zzm = r10.optJSONObject("customData");
    }

    public int getBackgroundColor() {
        return this.zzd;
    }

    @Nullable
    public JSONObject getCustomData() {
        return this.zzm;
    }

    public int getEdgeColor() {
        return this.zzf;
    }

    public int getEdgeType() {
        return this.zze;
    }

    @Nullable
    public String getFontFamily() {
        return this.zzj;
    }

    public int getFontGenericFamily() {
        return this.zzk;
    }

    public float getFontScale() {
        return this.zzb;
    }

    public int getFontStyle() {
        return this.zzl;
    }

    public int getForegroundColor() {
        return this.zzc;
    }

    public int getWindowColor() {
        return this.zzh;
    }

    public int getWindowCornerRadius() {
        return this.zzi;
    }

    public int getWindowType() {
        return this.zzg;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Float.valueOf(this.zzb), Integer.valueOf(this.zzc), Integer.valueOf(this.zzd), Integer.valueOf(this.zze), Integer.valueOf(this.zzf), Integer.valueOf(this.zzg), Integer.valueOf(this.zzh), Integer.valueOf(this.zzi), this.zzj, Integer.valueOf(this.zzk), Integer.valueOf(this.zzl), String.valueOf(this.zzm)});
    }

    public void setBackgroundColor(int r3) {
        this.zzd = r3;
    }

    public void setCustomData(@NonNull JSONObject r3) {
        this.zzm = r3;
    }

    public void setEdgeColor(int r3) {
        this.zzf = r3;
    }

    public void setEdgeType(int r3) {
        if (r3 < 0) goto L8;
        if (r3 > 4) goto L8;
        this.zze = r3;
        return;
    L8:
        throw new IllegalArgumentException("invalid edgeType");
    }

    public void setFontFamily(@NonNull String r3) {
        this.zzj = r3;
    }

    public void setFontGenericFamily(int r3) {
        if (r3 < 0) goto L8;
        if (r3 > 6) goto L8;
        this.zzk = r3;
        return;
    L8:
        throw new IllegalArgumentException("invalid fontGenericFamily");
    }

    public void setFontScale(float r3) {
        this.zzb = r3;
    }

    public void setFontStyle(int r3) {
        if (r3 < 0) goto L8;
        if (r3 > 3) goto L8;
        this.zzl = r3;
        return;
    L8:
        throw new IllegalArgumentException("invalid fontStyle");
    }

    public void setForegroundColor(int r3) {
        this.zzc = r3;
    }

    public void setWindowColor(int r3) {
        this.zzh = r3;
    }

    public void setWindowCornerRadius(int r3) {
        if (r3 < 0) goto L6;
        this.zzi = r3;
        return;
    L6:
        throw new IllegalArgumentException("invalid windowCornerRadius");
    }

    public void setWindowType(int r3) {
        if (r3 < 0) goto L8;
        if (r3 > 2) goto L8;
        this.zzg = r3;
        return;
    L8:
        throw new IllegalArgumentException("invalid windowType");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        JSONObject r6 = this.zzm;
        if (r6 != null) goto L5;
        String r7 = null;
    L6:
        this.zza = r7;
        int r8 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeFloat(r4, 2, getFontScale());
        SafeParcelWriter.writeInt(r4, 3, getForegroundColor());
        SafeParcelWriter.writeInt(r4, 4, getBackgroundColor());
        SafeParcelWriter.writeInt(r4, 5, getEdgeType());
        SafeParcelWriter.writeInt(r4, 6, getEdgeColor());
        SafeParcelWriter.writeInt(r4, 7, getWindowType());
        SafeParcelWriter.writeInt(r4, 8, getWindowColor());
        SafeParcelWriter.writeInt(r4, 9, getWindowCornerRadius());
        SafeParcelWriter.writeString(r4, 10, getFontFamily(), false);
        SafeParcelWriter.writeInt(r4, 11, getFontGenericFamily());
        SafeParcelWriter.writeInt(r4, 12, getFontStyle());
        SafeParcelWriter.writeString(r4, 13, this.zza, false);
        SafeParcelWriter.finishObjectHeader(r4, r8);
        return;
    L5:
        r7 = r6.toString();
        goto L6
    }

    @NonNull
    public final JSONObject zza() {
        JSONObject r3 = new JSONObject();
        r3.put("fontScale", this.zzb);     // Catch: JSONException -> L70
        int r4 = this.zzc;     // Catch: JSONException -> L70
        if (r4 == 0) goto L6;
        r3.put("foregroundColor", zzc(r4));     // Catch: JSONException -> L70
    L6:
        int r5 = this.zzd;     // Catch: JSONException -> L70
        if (r5 == 0) goto L9;
        r3.put("backgroundColor", zzc(r5));     // Catch: JSONException -> L70
    L9:
        int r6 = this.zze;     // Catch: JSONException -> L70
        if (r6 == 0) goto L22;
        if (r6 == 1) goto L21;
        if (r6 == 2) goto L20;
        if (r6 != 3) goto L16;
        r3.put("edgeType", "RAISED");     // Catch: JSONException -> L70
    L23:
        int r7 = this.zzf;     // Catch: JSONException -> L70
        if (r7 == 0) goto L26;
        r3.put("edgeColor", zzc(r7));     // Catch: JSONException -> L70
    L26:
        int r8 = this.zzg;     // Catch: JSONException -> L70
        if (r8 == 0) goto L34;
        if (r8 == 1) goto L33;
        if (r8 != 2) goto L35;
        r3.put("windowType", "ROUNDED_CORNERS");     // Catch: JSONException -> L70
    L35:
        int r9 = this.zzh;     // Catch: JSONException -> L70
        if (r9 == 0) goto L39;
        r3.put("windowColor", zzc(r9));     // Catch: JSONException -> L70
    L39:
        if (this.zzg != 2) goto L41;
        r3.put("windowRoundedCornerRadius", this.zzi);     // Catch: JSONException -> L70
    L41:
        String r10 = this.zzj;     // Catch: JSONException -> L70
        if (r10 == null) goto L46;
        r3.put("fontFamily", r10);     // Catch: JSONException -> L70
    L46:
        switch(this.zzk) {
            case 0: goto L54;
            case 1: goto L53;
            case 2: goto L52;
            case 3: goto L51;
            case 4: goto L50;
            case 5: goto L49;
            case 6: goto L48;
            default: goto L55;
        };
    L48:
        r3.put("fontGenericFamily", "SMALL_CAPITALS");     // Catch: JSONException -> L70
        goto L55
    L49:
        r3.put("fontGenericFamily", "CURSIVE");     // Catch: JSONException -> L70
        goto L55
    L50:
        r3.put("fontGenericFamily", "CASUAL");     // Catch: JSONException -> L70
        goto L55
    L51:
        r3.put("fontGenericFamily", "MONOSPACED_SERIF");     // Catch: JSONException -> L70
        goto L55
    L52:
        r3.put("fontGenericFamily", "SERIF");     // Catch: JSONException -> L70
        goto L55
    L53:
        r3.put("fontGenericFamily", "MONOSPACED_SANS_SERIF");     // Catch: JSONException -> L70
        goto L55
    L54:
        r3.put("fontGenericFamily", "SANS_SERIF");     // Catch: JSONException -> L70
    L55:
        int r11 = this.zzl;     // Catch: JSONException -> L70
        if (r11 == 0) goto L65;
        if (r11 == 1) goto L64;
        if (r11 == 2) goto L63;
        if (r11 != 3) goto L66;
        r3.put("fontStyle", "BOLD_ITALIC");     // Catch: JSONException -> L70
    L66:
        JSONObject r12 = this.zzm;     // Catch: JSONException -> L70
        if (r12 == null) goto L69;
        r3.put("customData", r12);     // Catch: JSONException -> L70
        goto L69
    L63:
        r3.put("fontStyle", "ITALIC");     // Catch: JSONException -> L70
        goto L66
    L64:
        r3.put("fontStyle", "BOLD");     // Catch: JSONException -> L70
        goto L66
    L65:
        r3.put("fontStyle", "NORMAL");     // Catch: JSONException -> L70
        goto L66
    L33:
        r3.put("windowType", "NORMAL");     // Catch: JSONException -> L70
        goto L35
    L34:
        r3.put("windowType", ListAdTypeShortCode.NONE);     // Catch: JSONException -> L70
        goto L35
    L16:
        if (r6 != 4) goto L23;
        r3.put("edgeType", "DEPRESSED");     // Catch: JSONException -> L70
        goto L23
    L20:
        r3.put("edgeType", "DROP_SHADOW");     // Catch: JSONException -> L70
        goto L23
    L21:
        r3.put("edgeType", "OUTLINE");     // Catch: JSONException -> L70
        goto L23
    L22:
        r3.put("edgeType", ListAdTypeShortCode.NONE);     // Catch: JSONException -> L70
    L69:
        return r3;
    }

    @SafeParcelable.Constructor
    TextTrackStyle(@SafeParcelable.Param(id = 2) float r3, @SafeParcelable.Param(id = 3) int r4, @SafeParcelable.Param(id = 4) int r5, @SafeParcelable.Param(id = 5) int r6, @SafeParcelable.Param(id = 6) int r7, @SafeParcelable.Param(id = 7) int r8, @SafeParcelable.Param(id = 8) int r9, @SafeParcelable.Param(id = 9) int r10, @Nullable @SafeParcelable.Param(id = 10) String r11, @SafeParcelable.Param(id = 11) int r12, @SafeParcelable.Param(id = 12) int r13, @Nullable @SafeParcelable.Param(id = 13) String r14) {
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzf = r7;
        this.zzg = r8;
        this.zzh = r9;
        this.zzi = r10;
        this.zzj = r11;
        this.zzk = r12;
        this.zzl = r13;
        this.zza = r14;
        if (r14 != null) goto L10;
        this.zzm = null;
        return;
    L10:
        this.zzm = new JSONObject(this.zza);     // Catch: JSONException -> L6
        return;
    L6:
        this.zzm = null;
        this.zza = null;
    }
}
