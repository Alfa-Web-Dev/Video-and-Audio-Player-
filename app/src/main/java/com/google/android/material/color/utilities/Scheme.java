package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.CheckReturnValue;

/* JADX INFO: loaded from: classes4.dex */
@CheckReturnValue
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class Scheme {
    private int background;
    private int error;
    private int errorContainer;
    private int inverseOnSurface;
    private int inversePrimary;
    private int inverseSurface;
    private int onBackground;
    private int onError;
    private int onErrorContainer;
    private int onPrimary;
    private int onPrimaryContainer;
    private int onSecondary;
    private int onSecondaryContainer;
    private int onSurface;
    private int onSurfaceVariant;
    private int onTertiary;
    private int onTertiaryContainer;
    private int outline;
    private int outlineVariant;
    private int primary;
    private int primaryContainer;
    private int scrim;
    private int secondary;
    private int secondaryContainer;
    private int shadow;
    private int surface;
    private int surfaceVariant;
    private int tertiary;
    private int tertiaryContainer;

    public Scheme() {
    }

    public static Scheme dark(int r3) {
        return darkFromCorePalette(CorePalette.of(r3));
    }

    public static Scheme darkContent(int r3) {
        return darkFromCorePalette(CorePalette.contentOf(r3));
    }

    private static Scheme darkFromCorePalette(CorePalette r7) {
        return new Scheme().withPrimary(r7.f34040a1.tone(80)).withOnPrimary(r7.f34040a1.tone(20)).withPrimaryContainer(r7.f34040a1.tone(30)).withOnPrimaryContainer(r7.f34040a1.tone(90)).withSecondary(r7.f34041a2.tone(80)).withOnSecondary(r7.f34041a2.tone(20)).withSecondaryContainer(r7.f34041a2.tone(30)).withOnSecondaryContainer(r7.f34041a2.tone(90)).withTertiary(r7.a3.tone(80)).withOnTertiary(r7.a3.tone(20)).withTertiaryContainer(r7.a3.tone(30)).withOnTertiaryContainer(r7.a3.tone(90)).withError(r7.error.tone(80)).withOnError(r7.error.tone(20)).withErrorContainer(r7.error.tone(30)).withOnErrorContainer(r7.error.tone(80)).withBackground(r7.f34042n1.tone(10)).withOnBackground(r7.f34042n1.tone(90)).withSurface(r7.f34042n1.tone(10)).withOnSurface(r7.f34042n1.tone(90)).withSurfaceVariant(r7.f34043n2.tone(30)).withOnSurfaceVariant(r7.f34043n2.tone(80)).withOutline(r7.f34043n2.tone(60)).withOutlineVariant(r7.f34043n2.tone(30)).withShadow(r7.f34042n1.tone(0)).withScrim(r7.f34042n1.tone(0)).withInverseSurface(r7.f34042n1.tone(90)).withInverseOnSurface(r7.f34042n1.tone(20)).withInversePrimary(r7.f34040a1.tone(40));
    }

    public static Scheme light(int r3) {
        return lightFromCorePalette(CorePalette.of(r3));
    }

    public static Scheme lightContent(int r3) {
        return lightFromCorePalette(CorePalette.contentOf(r3));
    }

    private static Scheme lightFromCorePalette(CorePalette r6) {
        return new Scheme().withPrimary(r6.f34040a1.tone(40)).withOnPrimary(r6.f34040a1.tone(100)).withPrimaryContainer(r6.f34040a1.tone(90)).withOnPrimaryContainer(r6.f34040a1.tone(10)).withSecondary(r6.f34041a2.tone(40)).withOnSecondary(r6.f34041a2.tone(100)).withSecondaryContainer(r6.f34041a2.tone(90)).withOnSecondaryContainer(r6.f34041a2.tone(10)).withTertiary(r6.a3.tone(40)).withOnTertiary(r6.a3.tone(100)).withTertiaryContainer(r6.a3.tone(90)).withOnTertiaryContainer(r6.a3.tone(10)).withError(r6.error.tone(40)).withOnError(r6.error.tone(100)).withErrorContainer(r6.error.tone(90)).withOnErrorContainer(r6.error.tone(10)).withBackground(r6.f34042n1.tone(99)).withOnBackground(r6.f34042n1.tone(10)).withSurface(r6.f34042n1.tone(99)).withOnSurface(r6.f34042n1.tone(10)).withSurfaceVariant(r6.f34043n2.tone(90)).withOnSurfaceVariant(r6.f34043n2.tone(30)).withOutline(r6.f34043n2.tone(50)).withOutlineVariant(r6.f34043n2.tone(80)).withShadow(r6.f34042n1.tone(0)).withScrim(r6.f34042n1.tone(0)).withInverseSurface(r6.f34042n1.tone(20)).withInverseOnSurface(r6.f34042n1.tone(95)).withInversePrimary(r6.f34040a1.tone(80));
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Scheme) == true) goto L9;
        return false;
    L9:
        if (super.equals(r5) == true) goto L11;
        return false;
    L11:
        Scheme r6 = (Scheme) r5;
        if (this.primary == r6.primary) goto L15;
        return false;
    L15:
        if (this.onPrimary == r6.onPrimary) goto L18;
        return false;
    L18:
        if (this.primaryContainer == r6.primaryContainer) goto L21;
        return false;
    L21:
        if (this.onPrimaryContainer == r6.onPrimaryContainer) goto L24;
        return false;
    L24:
        if (this.secondary == r6.secondary) goto L27;
        return false;
    L27:
        if (this.onSecondary == r6.onSecondary) goto L30;
        return false;
    L30:
        if (this.secondaryContainer == r6.secondaryContainer) goto L33;
        return false;
    L33:
        if (this.onSecondaryContainer == r6.onSecondaryContainer) goto L36;
        return false;
    L36:
        if (this.tertiary == r6.tertiary) goto L39;
        return false;
    L39:
        if (this.onTertiary == r6.onTertiary) goto L42;
        return false;
    L42:
        if (this.tertiaryContainer == r6.tertiaryContainer) goto L45;
        return false;
    L45:
        if (this.onTertiaryContainer == r6.onTertiaryContainer) goto L48;
        return false;
    L48:
        if (this.error == r6.error) goto L51;
        return false;
    L51:
        if (this.onError == r6.onError) goto L54;
        return false;
    L54:
        if (this.errorContainer == r6.errorContainer) goto L57;
        return false;
    L57:
        if (this.onErrorContainer == r6.onErrorContainer) goto L60;
        return false;
    L60:
        if (this.background == r6.background) goto L63;
        return false;
    L63:
        if (this.onBackground == r6.onBackground) goto L66;
        return false;
    L66:
        if (this.surface == r6.surface) goto L69;
        return false;
    L69:
        if (this.onSurface == r6.onSurface) goto L72;
        return false;
    L72:
        if (this.surfaceVariant == r6.surfaceVariant) goto L75;
        return false;
    L75:
        if (this.onSurfaceVariant == r6.onSurfaceVariant) goto L78;
        return false;
    L78:
        if (this.outline == r6.outline) goto L81;
        return false;
    L81:
        if (this.outlineVariant == r6.outlineVariant) goto L84;
        return false;
    L84:
        if (this.shadow == r6.shadow) goto L87;
        return false;
    L87:
        if (this.scrim == r6.scrim) goto L90;
        return false;
    L90:
        if (this.inverseSurface == r6.inverseSurface) goto L93;
        return false;
    L93:
        if (this.inverseOnSurface == r6.inverseOnSurface) goto L96;
        return false;
    L96:
        if (this.inversePrimary == r6.inversePrimary) goto L98;
        return false;
    L98:
        return true;
    }

    public int getBackground() {
        return this.background;
    }

    public int getError() {
        return this.error;
    }

    public int getErrorContainer() {
        return this.errorContainer;
    }

    public int getInverseOnSurface() {
        return this.inverseOnSurface;
    }

    public int getInversePrimary() {
        return this.inversePrimary;
    }

    public int getInverseSurface() {
        return this.inverseSurface;
    }

    public int getOnBackground() {
        return this.onBackground;
    }

    public int getOnError() {
        return this.onError;
    }

    public int getOnErrorContainer() {
        return this.onErrorContainer;
    }

    public int getOnPrimary() {
        return this.onPrimary;
    }

    public int getOnPrimaryContainer() {
        return this.onPrimaryContainer;
    }

    public int getOnSecondary() {
        return this.onSecondary;
    }

    public int getOnSecondaryContainer() {
        return this.onSecondaryContainer;
    }

    public int getOnSurface() {
        return this.onSurface;
    }

    public int getOnSurfaceVariant() {
        return this.onSurfaceVariant;
    }

    public int getOnTertiary() {
        return this.onTertiary;
    }

    public int getOnTertiaryContainer() {
        return this.onTertiaryContainer;
    }

    public int getOutline() {
        return this.outline;
    }

    public int getOutlineVariant() {
        return this.outlineVariant;
    }

    public int getPrimary() {
        return this.primary;
    }

    public int getPrimaryContainer() {
        return this.primaryContainer;
    }

    public int getScrim() {
        return this.scrim;
    }

    public int getSecondary() {
        return this.secondary;
    }

    public int getSecondaryContainer() {
        return this.secondaryContainer;
    }

    public int getShadow() {
        return this.shadow;
    }

    public int getSurface() {
        return this.surface;
    }

    public int getSurfaceVariant() {
        return this.surfaceVariant;
    }

    public int getTertiary() {
        return this.tertiary;
    }

    public int getTertiaryContainer() {
        return this.tertiaryContainer;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((super.hashCode() * 31) + this.primary) * 31) + this.onPrimary) * 31) + this.primaryContainer) * 31) + this.onPrimaryContainer) * 31) + this.secondary) * 31) + this.onSecondary) * 31) + this.secondaryContainer) * 31) + this.onSecondaryContainer) * 31) + this.tertiary) * 31) + this.onTertiary) * 31) + this.tertiaryContainer) * 31) + this.onTertiaryContainer) * 31) + this.error) * 31) + this.onError) * 31) + this.errorContainer) * 31) + this.onErrorContainer) * 31) + this.background) * 31) + this.onBackground) * 31) + this.surface) * 31) + this.onSurface) * 31) + this.surfaceVariant) * 31) + this.onSurfaceVariant) * 31) + this.outline) * 31) + this.outlineVariant) * 31) + this.shadow) * 31) + this.scrim) * 31) + this.inverseSurface) * 31) + this.inverseOnSurface) * 31) + this.inversePrimary;
    }

    public void setBackground(int r3) {
        this.background = r3;
    }

    public void setError(int r3) {
        this.error = r3;
    }

    public void setErrorContainer(int r3) {
        this.errorContainer = r3;
    }

    public void setInverseOnSurface(int r3) {
        this.inverseOnSurface = r3;
    }

    public void setInversePrimary(int r3) {
        this.inversePrimary = r3;
    }

    public void setInverseSurface(int r3) {
        this.inverseSurface = r3;
    }

    public void setOnBackground(int r3) {
        this.onBackground = r3;
    }

    public void setOnError(int r3) {
        this.onError = r3;
    }

    public void setOnErrorContainer(int r3) {
        this.onErrorContainer = r3;
    }

    public void setOnPrimary(int r3) {
        this.onPrimary = r3;
    }

    public void setOnPrimaryContainer(int r3) {
        this.onPrimaryContainer = r3;
    }

    public void setOnSecondary(int r3) {
        this.onSecondary = r3;
    }

    public void setOnSecondaryContainer(int r3) {
        this.onSecondaryContainer = r3;
    }

    public void setOnSurface(int r3) {
        this.onSurface = r3;
    }

    public void setOnSurfaceVariant(int r3) {
        this.onSurfaceVariant = r3;
    }

    public void setOnTertiary(int r3) {
        this.onTertiary = r3;
    }

    public void setOnTertiaryContainer(int r3) {
        this.onTertiaryContainer = r3;
    }

    public void setOutline(int r3) {
        this.outline = r3;
    }

    public void setOutlineVariant(int r3) {
        this.outlineVariant = r3;
    }

    public void setPrimary(int r3) {
        this.primary = r3;
    }

    public void setPrimaryContainer(int r3) {
        this.primaryContainer = r3;
    }

    public void setScrim(int r3) {
        this.scrim = r3;
    }

    public void setSecondary(int r3) {
        this.secondary = r3;
    }

    public void setSecondaryContainer(int r3) {
        this.secondaryContainer = r3;
    }

    public void setShadow(int r3) {
        this.shadow = r3;
    }

    public void setSurface(int r3) {
        this.surface = r3;
    }

    public void setSurfaceVariant(int r3) {
        this.surfaceVariant = r3;
    }

    public void setTertiary(int r3) {
        this.tertiary = r3;
    }

    public void setTertiaryContainer(int r3) {
        this.tertiaryContainer = r3;
    }

    public String toString() {
        return "Scheme{primary=" + this.primary + ", onPrimary=" + this.onPrimary + ", primaryContainer=" + this.primaryContainer + ", onPrimaryContainer=" + this.onPrimaryContainer + ", secondary=" + this.secondary + ", onSecondary=" + this.onSecondary + ", secondaryContainer=" + this.secondaryContainer + ", onSecondaryContainer=" + this.onSecondaryContainer + ", tertiary=" + this.tertiary + ", onTertiary=" + this.onTertiary + ", tertiaryContainer=" + this.tertiaryContainer + ", onTertiaryContainer=" + this.onTertiaryContainer + ", error=" + this.error + ", onError=" + this.onError + ", errorContainer=" + this.errorContainer + ", onErrorContainer=" + this.onErrorContainer + ", background=" + this.background + ", onBackground=" + this.onBackground + ", surface=" + this.surface + ", onSurface=" + this.onSurface + ", surfaceVariant=" + this.surfaceVariant + ", onSurfaceVariant=" + this.onSurfaceVariant + ", outline=" + this.outline + ", outlineVariant=" + this.outlineVariant + ", shadow=" + this.shadow + ", scrim=" + this.scrim + ", inverseSurface=" + this.inverseSurface + ", inverseOnSurface=" + this.inverseOnSurface + ", inversePrimary=" + this.inversePrimary + '}';
    }

    @CanIgnoreReturnValue
    public Scheme withBackground(int r3) {
        this.background = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withError(int r3) {
        this.error = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withErrorContainer(int r3) {
        this.errorContainer = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withInverseOnSurface(int r3) {
        this.inverseOnSurface = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withInversePrimary(int r3) {
        this.inversePrimary = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withInverseSurface(int r3) {
        this.inverseSurface = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withOnBackground(int r3) {
        this.onBackground = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withOnError(int r3) {
        this.onError = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withOnErrorContainer(int r3) {
        this.onErrorContainer = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withOnPrimary(int r3) {
        this.onPrimary = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withOnPrimaryContainer(int r3) {
        this.onPrimaryContainer = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withOnSecondary(int r3) {
        this.onSecondary = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withOnSecondaryContainer(int r3) {
        this.onSecondaryContainer = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withOnSurface(int r3) {
        this.onSurface = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withOnSurfaceVariant(int r3) {
        this.onSurfaceVariant = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withOnTertiary(int r3) {
        this.onTertiary = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withOnTertiaryContainer(int r3) {
        this.onTertiaryContainer = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withOutline(int r3) {
        this.outline = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withOutlineVariant(int r3) {
        this.outlineVariant = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withPrimary(int r3) {
        this.primary = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withPrimaryContainer(int r3) {
        this.primaryContainer = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withScrim(int r3) {
        this.scrim = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withSecondary(int r3) {
        this.secondary = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withSecondaryContainer(int r3) {
        this.secondaryContainer = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withShadow(int r3) {
        this.shadow = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withSurface(int r3) {
        this.surface = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withSurfaceVariant(int r3) {
        this.surfaceVariant = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withTertiary(int r3) {
        this.tertiary = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public Scheme withTertiaryContainer(int r3) {
        this.tertiaryContainer = r3;
        return this;
    }

    public Scheme(int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, int r13, int r14, int r15, int r16, int r17, int r18, int r19, int r110, int r111, int r20, int r21, int r22, int r23, int r24, int r25, int r26, int r27, int r28, int r29) {
        this.primary = r3;
        this.onPrimary = r4;
        this.primaryContainer = r5;
        this.onPrimaryContainer = r6;
        this.secondary = r7;
        this.onSecondary = r8;
        this.secondaryContainer = r9;
        this.onSecondaryContainer = r10;
        this.tertiary = r11;
        this.onTertiary = r12;
        this.tertiaryContainer = r13;
        this.onTertiaryContainer = r14;
        this.error = r15;
        this.onError = r16;
        this.errorContainer = r17;
        this.onErrorContainer = r18;
        this.background = r19;
        this.onBackground = r110;
        this.surface = r111;
        this.onSurface = r20;
        this.surfaceVariant = r21;
        this.onSurfaceVariant = r22;
        this.outline = r23;
        this.outlineVariant = r24;
        this.shadow = r25;
        this.scrim = r26;
        this.inverseSurface = r27;
        this.inverseOnSurface = r28;
        this.inversePrimary = r29;
    }
}
