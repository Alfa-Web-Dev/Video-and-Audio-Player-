package es.dmoral.toasty;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.CheckResult;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"InflateParams"})
public class Toasty {
    public static final int LENGTH_LONG = 1;
    public static final int LENGTH_SHORT = 0;
    private static final Typeface LOADED_TOAST_TYPEFACE = null;
    private static boolean allowQueue;
    private static Typeface currentTypeface;
    private static Toast lastToast;
    private static int textSize;
    private static boolean tintIcon;

    public static class Config {
        private boolean allowQueue;
        private int textSize;
        private boolean tintIcon;
        private Typeface typeface;

        private Config() {
            this.typeface = Toasty.access$000();
            this.textSize = Toasty.access$100();
            this.tintIcon = Toasty.access$200();
            this.allowQueue = true;
        }

        @CheckResult
        public static Config getInstance() {
            return new Config();
        }

        public static void reset() {
            Toasty.access$002(Toasty.access$300());
            Toasty.access$102(16);
            Toasty.access$202(true);
            Toasty.access$402(true);
        }

        @CheckResult
        public Config allowQueue(boolean r3) {
            this.allowQueue = r3;
            return this;
        }

        public void apply() {
            Toasty.access$002(this.typeface);
            Toasty.access$102(this.textSize);
            Toasty.access$202(this.tintIcon);
            Toasty.access$402(this.allowQueue);
        }

        @CheckResult
        public Config setTextSize(int r3) {
            this.textSize = r3;
            return this;
        }

        @CheckResult
        public Config setToastTypeface(@NonNull Typeface r3) {
            this.typeface = r3;
            return this;
        }

        @CheckResult
        public Config tintIcon(boolean r3) {
            this.tintIcon = r3;
            return this;
        }
    }

    static {
        Typeface r3 = Typeface.create("sans-serif-condensed", 0);
        LOADED_TOAST_TYPEFACE = r3;
        currentTypeface = r3;
        textSize = 16;
        tintIcon = true;
        allowQueue = true;
        lastToast = null;
    }

    private Toasty() {
    }

    static /* synthetic */ Typeface access$000() {
        return currentTypeface;
    }

    static /* synthetic */ Typeface access$002(Typeface r3) {
        currentTypeface = r3;
        return r3;
    }

    static /* synthetic */ int access$100() {
        return textSize;
    }

    static /* synthetic */ int access$102(int r3) {
        textSize = r3;
        return r3;
    }

    static /* synthetic */ boolean access$200() {
        return tintIcon;
    }

    static /* synthetic */ boolean access$202(boolean r3) {
        tintIcon = r3;
        return r3;
    }

    static /* synthetic */ Typeface access$300() {
        return LOADED_TOAST_TYPEFACE;
    }

    static /* synthetic */ boolean access$402(boolean r3) {
        allowQueue = r3;
        return r3;
    }

    @CheckResult
    public static Toast custom(@NonNull Context r8, @StringRes int r9, Drawable r10, int r11, boolean r12) {
        return custom(r8, r8.getString(r9), r10, -1, ToastyUtils.getColor(r8, R.color.defaultTextColor), r11, r12, false);
    }

    @CheckResult
    public static Toast error(@NonNull Context r3, @StringRes int r4) {
        return error(r3, r3.getString(r4), 0, true);
    }

    @CheckResult
    public static Toast info(@NonNull Context r3, @StringRes int r4) {
        return info(r3, r3.getString(r4), 0, true);
    }

    @CheckResult
    public static Toast normal(@NonNull Context r3, @StringRes int r4) {
        return normal(r3, r3.getString(r4), 0, null, false);
    }

    @CheckResult
    public static Toast success(@NonNull Context r3, @StringRes int r4) {
        return success(r3, r3.getString(r4), 0, true);
    }

    @CheckResult
    public static Toast warning(@NonNull Context r3, @StringRes int r4) {
        return warning(r3, r3.getString(r4), 0, true);
    }

    @CheckResult
    public static Toast custom(@NonNull Context r9, @NonNull CharSequence r10, Drawable r11, int r12, boolean r13) {
        return custom(r9, r10, r11, -1, ToastyUtils.getColor(r9, R.color.defaultTextColor), r12, r13, false);
    }

    @CheckResult
    public static Toast error(@NonNull Context r3, @NonNull CharSequence r4) {
        return error(r3, r4, 0, true);
    }

    @CheckResult
    public static Toast info(@NonNull Context r3, @NonNull CharSequence r4) {
        return info(r3, r4, 0, true);
    }

    @CheckResult
    public static Toast normal(@NonNull Context r3, @NonNull CharSequence r4) {
        return normal(r3, r4, 0, null, false);
    }

    @CheckResult
    public static Toast success(@NonNull Context r3, @NonNull CharSequence r4) {
        return success(r3, r4, 0, true);
    }

    @CheckResult
    public static Toast warning(@NonNull Context r3, @NonNull CharSequence r4) {
        return warning(r3, r4, 0, true);
    }

    @CheckResult
    public static Toast custom(@NonNull Context r8, @StringRes int r9, @DrawableRes int r10, @ColorRes int r11, int r12, boolean r13, boolean r14) {
        return custom(r8, r8.getString(r9), ToastyUtils.getDrawable(r8, r10), ToastyUtils.getColor(r8, r11), ToastyUtils.getColor(r8, R.color.defaultTextColor), r12, r13, r14);
    }

    @CheckResult
    public static Toast error(@NonNull Context r3, @StringRes int r4, int r5) {
        return error(r3, r3.getString(r4), r5, true);
    }

    @CheckResult
    public static Toast info(@NonNull Context r3, @StringRes int r4, int r5) {
        return info(r3, r3.getString(r4), r5, true);
    }

    @CheckResult
    public static Toast normal(@NonNull Context r3, @StringRes int r4, Drawable r5) {
        return normal(r3, r3.getString(r4), 0, r5, true);
    }

    @CheckResult
    public static Toast success(@NonNull Context r3, @StringRes int r4, int r5) {
        return success(r3, r3.getString(r4), r5, true);
    }

    @CheckResult
    public static Toast warning(@NonNull Context r3, @StringRes int r4, int r5) {
        return warning(r3, r3.getString(r4), r5, true);
    }

    @CheckResult
    public static Toast error(@NonNull Context r3, @NonNull CharSequence r4, int r5) {
        return error(r3, r4, r5, true);
    }

    @CheckResult
    public static Toast info(@NonNull Context r3, @NonNull CharSequence r4, int r5) {
        return info(r3, r4, r5, true);
    }

    @CheckResult
    public static Toast normal(@NonNull Context r3, @NonNull CharSequence r4, Drawable r5) {
        return normal(r3, r4, 0, r5, true);
    }

    @CheckResult
    public static Toast success(@NonNull Context r3, @NonNull CharSequence r4, int r5) {
        return success(r3, r4, r5, true);
    }

    @CheckResult
    public static Toast warning(@NonNull Context r3, @NonNull CharSequence r4, int r5) {
        return warning(r3, r4, r5, true);
    }

    @CheckResult
    public static Toast error(@NonNull Context r8, @StringRes int r9, int r10, boolean r11) {
        return custom(r8, r8.getString(r9), ToastyUtils.getDrawable(r8, R.drawable.ic_clear_white_24dp), ToastyUtils.getColor(r8, R.color.errorColor), ToastyUtils.getColor(r8, R.color.defaultTextColor), r10, r11, true);
    }

    @CheckResult
    public static Toast info(@NonNull Context r8, @StringRes int r9, int r10, boolean r11) {
        return custom(r8, r8.getString(r9), ToastyUtils.getDrawable(r8, R.drawable.ic_info_outline_white_24dp), ToastyUtils.getColor(r8, R.color.infoColor), ToastyUtils.getColor(r8, R.color.defaultTextColor), r10, r11, true);
    }

    @CheckResult
    public static Toast normal(@NonNull Context r3, @StringRes int r4, int r5) {
        return normal(r3, r3.getString(r4), r5, null, false);
    }

    @CheckResult
    public static Toast success(@NonNull Context r8, @StringRes int r9, int r10, boolean r11) {
        return custom(r8, r8.getString(r9), ToastyUtils.getDrawable(r8, R.drawable.ic_check_white_24dp), ToastyUtils.getColor(r8, R.color.successColor), ToastyUtils.getColor(r8, R.color.defaultTextColor), r10, r11, true);
    }

    @CheckResult
    public static Toast warning(@NonNull Context r8, @StringRes int r9, int r10, boolean r11) {
        return custom(r8, r8.getString(r9), ToastyUtils.getDrawable(r8, R.drawable.ic_error_outline_white_24dp), ToastyUtils.getColor(r8, R.color.warningColor), ToastyUtils.getColor(r8, R.color.defaultTextColor), r10, r11, true);
    }

    @CheckResult
    public static Toast custom(@NonNull Context r8, @NonNull CharSequence r9, @DrawableRes int r10, @ColorRes int r11, int r12, boolean r13, boolean r14) {
        return custom(r8, r9, ToastyUtils.getDrawable(r8, r10), ToastyUtils.getColor(r8, r11), ToastyUtils.getColor(r8, R.color.defaultTextColor), r12, r13, r14);
    }

    @CheckResult
    public static Toast normal(@NonNull Context r3, @NonNull CharSequence r4, int r5) {
        return normal(r3, r4, r5, null, false);
    }

    @CheckResult
    public static Toast normal(@NonNull Context r3, @StringRes int r4, int r5, Drawable r6) {
        return normal(r3, r3.getString(r4), r5, r6, true);
    }

    @CheckResult
    public static Toast error(@NonNull Context r9, @NonNull CharSequence r10, int r11, boolean r12) {
        return custom(r9, r10, ToastyUtils.getDrawable(r9, R.drawable.ic_clear_white_24dp), ToastyUtils.getColor(r9, R.color.errorColor), ToastyUtils.getColor(r9, R.color.defaultTextColor), r11, r12, true);
    }

    @CheckResult
    public static Toast info(@NonNull Context r9, @NonNull CharSequence r10, int r11, boolean r12) {
        return custom(r9, r10, ToastyUtils.getDrawable(r9, R.drawable.ic_info_outline_white_24dp), ToastyUtils.getColor(r9, R.color.infoColor), ToastyUtils.getColor(r9, R.color.defaultTextColor), r11, r12, true);
    }

    @CheckResult
    public static Toast normal(@NonNull Context r3, @NonNull CharSequence r4, int r5, Drawable r6) {
        return normal(r3, r4, r5, r6, true);
    }

    @CheckResult
    public static Toast success(@NonNull Context r9, @NonNull CharSequence r10, int r11, boolean r12) {
        return custom(r9, r10, ToastyUtils.getDrawable(r9, R.drawable.ic_check_white_24dp), ToastyUtils.getColor(r9, R.color.successColor), ToastyUtils.getColor(r9, R.color.defaultTextColor), r11, r12, true);
    }

    @CheckResult
    public static Toast warning(@NonNull Context r9, @NonNull CharSequence r10, int r11, boolean r12) {
        return custom(r9, r10, ToastyUtils.getDrawable(r9, R.drawable.ic_error_outline_white_24dp), ToastyUtils.getColor(r9, R.color.warningColor), ToastyUtils.getColor(r9, R.color.defaultTextColor), r11, r12, true);
    }

    @CheckResult
    public static Toast custom(@NonNull Context r8, @StringRes int r9, Drawable r10, @ColorRes int r11, int r12, boolean r13, boolean r14) {
        return custom(r8, r8.getString(r9), r10, ToastyUtils.getColor(r8, r11), ToastyUtils.getColor(r8, R.color.defaultTextColor), r12, r13, r14);
    }

    @CheckResult
    public static Toast normal(@NonNull Context r8, @StringRes int r9, int r10, Drawable r11, boolean r12) {
        return custom(r8, r8.getString(r9), r11, ToastyUtils.getColor(r8, R.color.normalColor), ToastyUtils.getColor(r8, R.color.defaultTextColor), r10, r12, true);
    }

    @CheckResult
    public static Toast custom(@NonNull Context r3, @StringRes int r4, Drawable r5, @ColorRes int r6, @ColorRes int r7, int r8, boolean r9, boolean r10) {
        return custom(r3, r3.getString(r4), r5, ToastyUtils.getColor(r3, r6), ToastyUtils.getColor(r3, r7), r8, r9, r10);
    }

    @CheckResult
    public static Toast normal(@NonNull Context r9, @NonNull CharSequence r10, int r11, Drawable r12, boolean r13) {
        return custom(r9, r10, r12, ToastyUtils.getColor(r9, R.color.normalColor), ToastyUtils.getColor(r9, R.color.defaultTextColor), r11, r13, true);
    }

    @CheckResult
    @SuppressLint({"ShowToast"})
    public static Toast custom(@NonNull Context r3, @NonNull CharSequence r4, Drawable r5, @ColorInt int r6, @ColorInt int r7, int r8, boolean r9, boolean r10) {
        Toast r11 = Toast.makeText(r3, "", r8);
        View r12 = ((LayoutInflater) r3.getSystemService("layout_inflater")).inflate(R.layout.toast_layout, null);
        ImageView r13 = (ImageView) r12.findViewById(R.id.toast_icon);
        TextView r14 = (TextView) r12.findViewById(R.id.toast_text);
        if (r10 == false) goto L5;
        Drawable r15 = ToastyUtils.tint9PatchDrawableFrame(r3, r6);
    L6:
        ToastyUtils.setBackground(r12, r15);
        if (r9 == false) goto L15;
        if (r5 == null) goto L14;
        if (tintIcon == false) goto L12;
        r5 = ToastyUtils.tintIcon(r5, r7);
    L12:
        ToastyUtils.setBackground(r13, r5);
    L16:
        r14.setText(r4);
        r14.setTextColor(r7);
        r14.setTypeface(currentTypeface);
        r14.setTextSize(2, textSize);
        r11.setView(r12);
        if (allowQueue == true) goto L22;
        Toast r16 = lastToast;
        if (r16 == null) goto L21;
        r16.cancel();
    L21:
        lastToast = r11;
    L22:
        return r11;
    L14:
        throw new IllegalArgumentException("Avoid passing 'icon' as null if 'withIcon' is set to true");
    L15:
        r13.setVisibility(8);
        goto L16
    L5:
        r15 = ToastyUtils.getDrawable(r3, R.drawable.toast_frame);
        goto L6
    }
}
