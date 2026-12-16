package androidx.core.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.Editable;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.ReplaceWith;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.core.text.PrecomputedTextCompat;
import androidx.core.util.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class TextViewCompat {
    public static final int AUTO_SIZE_TEXT_TYPE_NONE = 0;
    public static final int AUTO_SIZE_TEXT_TYPE_UNIFORM = 1;

    @RequiresApi(23)
    static class Api23Impl {
        private Api23Impl() {
        }

        static int getBreakStrategy(TextView r3) {
            return r3.getBreakStrategy();
        }

        static ColorStateList getCompoundDrawableTintList(TextView r3) {
            return r3.getCompoundDrawableTintList();
        }

        static PorterDuff.Mode getCompoundDrawableTintMode(TextView r3) {
            return r3.getCompoundDrawableTintMode();
        }

        static int getHyphenationFrequency(TextView r3) {
            return r3.getHyphenationFrequency();
        }

        static void setBreakStrategy(TextView r3, int r4) {
            r3.setBreakStrategy(r4);
        }

        static void setCompoundDrawableTintList(TextView r3, ColorStateList r4) {
            r3.setCompoundDrawableTintList(r4);
        }

        static void setCompoundDrawableTintMode(TextView r3, PorterDuff.Mode r4) {
            r3.setCompoundDrawableTintMode(r4);
        }

        static void setHyphenationFrequency(TextView r3, int r4) {
            r3.setHyphenationFrequency(r4);
        }
    }

    @RequiresApi(24)
    static class Api24Impl {
        private Api24Impl() {
        }

        static DecimalFormatSymbols getInstance(Locale r3) {
            return DecimalFormatSymbols.getInstance(r3);
        }
    }

    @RequiresApi(26)
    static class Api26Impl {
        private Api26Impl() {
        }

        static int getAutoSizeMaxTextSize(TextView r3) {
            return r3.getAutoSizeMaxTextSize();
        }

        static int getAutoSizeMinTextSize(TextView r3) {
            return r3.getAutoSizeMinTextSize();
        }

        static int getAutoSizeStepGranularity(TextView r3) {
            return r3.getAutoSizeStepGranularity();
        }

        static int[] getAutoSizeTextAvailableSizes(TextView r3) {
            return r3.getAutoSizeTextAvailableSizes();
        }

        static int getAutoSizeTextType(TextView r3) {
            return r3.getAutoSizeTextType();
        }

        static void setAutoSizeTextTypeUniformWithConfiguration(TextView r3, int r4, int r5, int r6, int r7) {
            r3.setAutoSizeTextTypeUniformWithConfiguration(r4, r5, r6, r7);
        }

        static void setAutoSizeTextTypeUniformWithPresetSizes(TextView r3, int[] r4, int r5) {
            r3.setAutoSizeTextTypeUniformWithPresetSizes(r4, r5);
        }

        static void setAutoSizeTextTypeWithDefaults(TextView r3, int r4) {
            r3.setAutoSizeTextTypeWithDefaults(r4);
        }
    }

    @RequiresApi(28)
    static class Api28Impl {
        private Api28Impl() {
        }

        static CharSequence castToCharSequence(PrecomputedText r3) {
            return r3;
        }

        static String[] getDigitStrings(DecimalFormatSymbols r3) {
            return r3.getDigitStrings();
        }

        static PrecomputedText.Params getTextMetricsParams(TextView r3) {
            return r3.getTextMetricsParams();
        }

        static void setFirstBaselineToTopHeight(TextView r3, int r4) {
            r3.setFirstBaselineToTopHeight(r4);
        }
    }

    @RequiresApi(34)
    static class Api34Impl {
        private Api34Impl() {
        }

        public static void setLineHeight(@NonNull TextView r3, int r4, @FloatRange(from = 0.0d) float r5) {
            r3.setLineHeight(r4, r5);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface AutoSizeTextType {
    }

    @RequiresApi(26)
    private static class OreoCallback implements ActionMode.Callback {
        private static final int MENU_ITEM_ORDER_PROCESS_TEXT_INTENT_ACTIONS_START = 100;
        private final ActionMode.Callback mCallback;
        private boolean mCanUseMenuBuilderReferences;
        private boolean mInitializedMenuBuilderReferences;
        private Class<?> mMenuBuilderClass;
        private Method mMenuBuilderRemoveItemAtMethod;
        private final TextView mTextView;

        OreoCallback(ActionMode.Callback r3, TextView r4) {
            this.mCallback = r3;
            this.mTextView = r4;
            this.mInitializedMenuBuilderReferences = false;
        }

        private Intent createProcessTextIntent() {
            return new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
        }

        private Intent createProcessTextIntentForResolveInfo(ResolveInfo r3, TextView r4) {
            Intent r5 = createProcessTextIntent().putExtra("android.intent.extra.PROCESS_TEXT_READONLY", !isEditable(r4));
            ActivityInfo r6 = r3.activityInfo;
            return r5.setClassName(r6.packageName, r6.name);
        }

        private List<ResolveInfo> getSupportedActivities(Context r4, PackageManager r5) {
            ArrayList r3 = new ArrayList();
            if ((r4 instanceof Activity) == false) goto L11;
            Iterator<ResolveInfo> r6 = r5.queryIntentActivities(createProcessTextIntent(), 0).iterator();
        L7:
            if (r6.hasNext() == false) goto L11;
            ResolveInfo r7 = r6.next();
            if (isSupportedActivity(r7, r4) == false) goto L7;
            r3.add(r7);
        L11:
            return r3;
        }

        private boolean isEditable(TextView r3) {
            if ((r3 instanceof Editable) == true) goto L5;
            return false;
        L5:
            if (r3.onCheckIsTextEditor() == true) goto L7;
            return false;
        L7:
            if (r3.isEnabled() == false) goto L13;
            return true;
        L13:
            return false;
        }

        private boolean isSupportedActivity(ResolveInfo r4, Context r5) {
            if (r5.getPackageName().equals(r4.activityInfo.packageName) == false) goto L5;
            return true;
        L5:
            ActivityInfo r6 = r4.activityInfo;
            if (r6.exported == true) goto L8;
            return false;
        L8:
            String r7 = r6.permission;
            if (r7 != null) goto L11;
        L14:
            return true;
        L11:
            if (r5.checkSelfPermission(r7) == 0) goto L14;
            return false;
        }

        private void recomputeProcessTextMenuItems(Menu r9) {
            Context r3 = this.mTextView.getContext();
            PackageManager r4 = r3.getPackageManager();
            boolean r5 = this.mInitializedMenuBuilderReferences;
            Class r6 = Integer.TYPE;
            if (r5 == true) goto L28;
            this.mInitializedMenuBuilderReferences = true;
            Class<?> r7 = Class.forName("com.android.internal.view.menu.MenuBuilder");     // Catch: Throwable -> L7
            this.mMenuBuilderClass = r7;     // Catch: Throwable -> L7
            this.mMenuBuilderRemoveItemAtMethod = r7.getDeclaredMethod("removeItemAt", new Class[]{r6});     // Catch: Throwable -> L7
            this.mCanUseMenuBuilderReferences = true;     // Catch: Throwable -> L7
        L7:
            this.mMenuBuilderClass = null;
            this.mMenuBuilderRemoveItemAtMethod = null;
            this.mCanUseMenuBuilderReferences = false;
        L28:
            if (this.mCanUseMenuBuilderReferences == true) goto L11;
        L13:
            Method r8 = r9.getClass().getDeclaredMethod("removeItemAt", new Class[]{r6});     // Catch: Throwable -> L27
        L14:
            int r10 = r9.size() - 1;     // Catch: Throwable -> L27
        L15:
            if (r10 < 0) goto L22;
            MenuItem r11 = r9.getItem(r10);     // Catch: Throwable -> L27
            if (r11.getIntent() == null) goto L21;
            if ("android.intent.action.PROCESS_TEXT".equals(r11.getIntent().getAction()) == false) goto L21;
            r8.invoke(r9, new Object[]{Integer.valueOf(r10)});     // Catch: Throwable -> L27
        L21:
            r10 = r10 - 1;
            goto L15
        L22:
            List<ResolveInfo> r12 = getSupportedActivities(r3, r4);
            int r13 = 0;
        L24:
            if (r13 >= r12.size()) goto L37;
            ResolveInfo r14 = r12.get(r13);
            r9.add(0, 0, r13 + 100, r14.loadLabel(r4)).setIntent(createProcessTextIntentForResolveInfo(r14, this.mTextView)).setShowAsAction(1);
            r13 = r13 + 1;
            goto L24
        L37:
            return;
        L11:
            if (this.mMenuBuilderClass.isInstance(r9) == false) goto L13;
            r8 = this.mMenuBuilderRemoveItemAtMethod;     // Catch: Throwable -> L27
        }

        @NonNull
        ActionMode.Callback getWrappedCallback() {
            return this.mCallback;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode r3, MenuItem r4) {
            return this.mCallback.onActionItemClicked(r3, r4);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode r3, Menu r4) {
            return this.mCallback.onCreateActionMode(r3, r4);
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode r3) {
            this.mCallback.onDestroyActionMode(r3);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode r3, Menu r4) {
            recomputeProcessTextMenuItems(r4);
            return this.mCallback.onPrepareActionMode(r3, r4);
        }
    }

    private TextViewCompat() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int getAutoSizeMaxTextSize(@NonNull TextView r3) {
        if (Build.VERSION.SDK_INT < 27) goto L7;
        return Api26Impl.getAutoSizeMaxTextSize(r3);
    L7:
        if ((r3 instanceof AutoSizeableTextView) == true) goto L9;
        return -1;
    L9:
        return ((AutoSizeableTextView) r3).getAutoSizeMaxTextSize();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int getAutoSizeMinTextSize(@NonNull TextView r3) {
        if (Build.VERSION.SDK_INT < 27) goto L7;
        return Api26Impl.getAutoSizeMinTextSize(r3);
    L7:
        if ((r3 instanceof AutoSizeableTextView) == true) goto L9;
        return -1;
    L9:
        return ((AutoSizeableTextView) r3).getAutoSizeMinTextSize();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int getAutoSizeStepGranularity(@NonNull TextView r3) {
        if (Build.VERSION.SDK_INT < 27) goto L7;
        return Api26Impl.getAutoSizeStepGranularity(r3);
    L7:
        if ((r3 instanceof AutoSizeableTextView) == true) goto L9;
        return -1;
    L9:
        return ((AutoSizeableTextView) r3).getAutoSizeStepGranularity();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public static int[] getAutoSizeTextAvailableSizes(@NonNull TextView r3) {
        if (Build.VERSION.SDK_INT < 27) goto L7;
        return Api26Impl.getAutoSizeTextAvailableSizes(r3);
    L7:
        if ((r3 instanceof AutoSizeableTextView) == false) goto L11;
        return ((AutoSizeableTextView) r3).getAutoSizeTextAvailableSizes();
    L11:
        return new int[0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int getAutoSizeTextType(@NonNull TextView r3) {
        if (Build.VERSION.SDK_INT < 27) goto L7;
        return Api26Impl.getAutoSizeTextType(r3);
    L7:
        if ((r3 instanceof AutoSizeableTextView) == true) goto L9;
        return 0;
    L9:
        return ((AutoSizeableTextView) r3).getAutoSizeTextType();
    }

    @Nullable
    public static ColorStateList getCompoundDrawableTintList(@NonNull TextView r3) {
        Preconditions.checkNotNull(r3);
        return Api23Impl.getCompoundDrawableTintList(r3);
    }

    @Nullable
    public static PorterDuff.Mode getCompoundDrawableTintMode(@NonNull TextView r3) {
        Preconditions.checkNotNull(r3);
        return Api23Impl.getCompoundDrawableTintMode(r3);
    }

    @NonNull
    @ReplaceWith(expression = "textView.getCompoundDrawablesRelative()")
    @Deprecated
    public static Drawable[] getCompoundDrawablesRelative(@NonNull TextView r3) {
        return r3.getCompoundDrawablesRelative();
    }

    public static int getFirstBaselineToTopHeight(@NonNull TextView r3) {
        return r3.getPaddingTop() - r3.getPaint().getFontMetricsInt().top;
    }

    public static int getLastBaselineToBottomHeight(@NonNull TextView r3) {
        return r3.getPaddingBottom() + r3.getPaint().getFontMetricsInt().bottom;
    }

    @ReplaceWith(expression = "textView.getMaxLines()")
    @Deprecated
    public static int getMaxLines(@NonNull TextView r3) {
        return r3.getMaxLines();
    }

    @ReplaceWith(expression = "textView.getMinLines()")
    @Deprecated
    public static int getMinLines(@NonNull TextView r3) {
        return r3.getMinLines();
    }

    private static int getTextDirection(@NonNull TextDirectionHeuristic r4) {
        TextDirectionHeuristic r3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        if (r4 != r3) goto L5;
        return 1;
    L5:
        TextDirectionHeuristic r5 = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        if (r4 != r5) goto L9;
        return 1;
    L9:
        if (r4 != TextDirectionHeuristics.ANYRTL_LTR) goto L13;
        return 2;
    L13:
        if (r4 != TextDirectionHeuristics.LTR) goto L17;
        return 3;
    L17:
        if (r4 != TextDirectionHeuristics.RTL) goto L21;
        return 4;
    L21:
        if (r4 != TextDirectionHeuristics.LOCALE) goto L24;
        return 5;
    L24:
        if (r4 != r5) goto L27;
        return 6;
    L27:
        if (r4 != r3) goto L30;
        return 7;
    L30:
        return 1;
    }

    private static TextDirectionHeuristic getTextDirectionHeuristic(@NonNull TextView r4) {
        if ((r4.getTransformationMethod() instanceof PasswordTransformationMethod) == true) goto L5;
        boolean r3 = true;
        if (Build.VERSION.SDK_INT < 28) goto L20;
        if ((r4.getInputType() & 15) != 3) goto L20;
        byte r5 = Character.getDirectionality(Api28Impl.getDigitStrings(Api24Impl.getInstance(r4.getTextLocale()))[0].codePointAt(0));
        if (r5 == 1) goto L18;
        if (r5 == 2) goto L18;
        return TextDirectionHeuristics.LTR;
    L18:
        return TextDirectionHeuristics.RTL;
    L20:
        if (r4.getLayoutDirection() == 1) goto L24;
        r3 = false;
    L24:
        switch(r4.getTextDirection()) {
            case 2: goto L41;
            case 3: goto L39;
            case 4: goto L37;
            case 5: goto L35;
            case 6: goto L33;
            case 7: goto L31;
            default: goto L25;
        };
    L25:
        if (r3 == false) goto L29;
        return TextDirectionHeuristics.FIRSTSTRONG_RTL;
    L29:
        return TextDirectionHeuristics.FIRSTSTRONG_LTR;
    L31:
        return TextDirectionHeuristics.FIRSTSTRONG_RTL;
    L33:
        return TextDirectionHeuristics.FIRSTSTRONG_LTR;
    L35:
        return TextDirectionHeuristics.LOCALE;
    L37:
        return TextDirectionHeuristics.RTL;
    L39:
        return TextDirectionHeuristics.LTR;
    L41:
        return TextDirectionHeuristics.ANYRTL_LTR;
    L5:
        return TextDirectionHeuristics.LTR;
    }

    @NonNull
    public static PrecomputedTextCompat.Params getTextMetricsParams(@NonNull TextView r3) {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        PrecomputedTextCompat.Params.Builder r4 = new PrecomputedTextCompat.Params.Builder(new TextPaint(r3.getPaint()));
        r4.setBreakStrategy(Api23Impl.getBreakStrategy(r3));
        r4.setHyphenationFrequency(Api23Impl.getHyphenationFrequency(r3));
        r4.setTextDirection(getTextDirectionHeuristic(r3));
        return r4.build();
    L5:
        return new PrecomputedTextCompat.Params(Api28Impl.getTextMetricsParams(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void setAutoSizeTextTypeUniformWithConfiguration(@NonNull TextView r3, int r4, int r5, int r6, int r7) throws IllegalArgumentException {
        if (Build.VERSION.SDK_INT < 27) goto L7;
        Api26Impl.setAutoSizeTextTypeUniformWithConfiguration(r3, r4, r5, r6, r7);
        return;
    L7:
        if ((r3 instanceof AutoSizeableTextView) == false) goto L10;
        ((AutoSizeableTextView) r3).setAutoSizeTextTypeUniformWithConfiguration(r4, r5, r6, r7);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void setAutoSizeTextTypeUniformWithPresetSizes(@NonNull TextView r3, @NonNull int[] r4, int r5) throws IllegalArgumentException {
        if (Build.VERSION.SDK_INT < 27) goto L7;
        Api26Impl.setAutoSizeTextTypeUniformWithPresetSizes(r3, r4, r5);
        return;
    L7:
        if ((r3 instanceof AutoSizeableTextView) == false) goto L10;
        ((AutoSizeableTextView) r3).setAutoSizeTextTypeUniformWithPresetSizes(r4, r5);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void setAutoSizeTextTypeWithDefaults(@NonNull TextView r3, int r4) {
        if (Build.VERSION.SDK_INT < 27) goto L7;
        Api26Impl.setAutoSizeTextTypeWithDefaults(r3, r4);
        return;
    L7:
        if ((r3 instanceof AutoSizeableTextView) == false) goto L10;
        ((AutoSizeableTextView) r3).setAutoSizeTextTypeWithDefaults(r4);
        return;
    }

    public static void setCompoundDrawableTintList(@NonNull TextView r3, @Nullable ColorStateList r4) {
        Preconditions.checkNotNull(r3);
        Api23Impl.setCompoundDrawableTintList(r3, r4);
    }

    public static void setCompoundDrawableTintMode(@NonNull TextView r3, @Nullable PorterDuff.Mode r4) {
        Preconditions.checkNotNull(r3);
        Api23Impl.setCompoundDrawableTintMode(r3, r4);
    }

    @ReplaceWith(expression = "textView.setCompoundDrawablesRelative(start, top, end, bottom)")
    @Deprecated
    public static void setCompoundDrawablesRelative(@NonNull TextView r3, @Nullable Drawable r4, @Nullable Drawable r5, @Nullable Drawable r6, @Nullable Drawable r7) {
        r3.setCompoundDrawablesRelative(r4, r5, r6, r7);
    }

    @ReplaceWith(expression = "textView.setCompoundDrawablesRelativeWithIntrinsicBounds(start, top, end, bottom)")
    @Deprecated
    public static void setCompoundDrawablesRelativeWithIntrinsicBounds(@NonNull TextView r3, @Nullable Drawable r4, @Nullable Drawable r5, @Nullable Drawable r6, @Nullable Drawable r7) {
        r3.setCompoundDrawablesRelativeWithIntrinsicBounds(r4, r5, r6, r7);
    }

    @ReplaceWith(expression = "textView.setCustomSelectionActionModeCallback(callback)")
    @Deprecated
    public static void setCustomSelectionActionModeCallback(@NonNull TextView r3, @NonNull ActionMode.Callback r4) {
        r3.setCustomSelectionActionModeCallback(wrapCustomSelectionActionModeCallback(r3, r4));
    }

    public static void setFirstBaselineToTopHeight(@NonNull TextView r3, @IntRange(from = 0) @Px int r4) {
        Preconditions.checkArgumentNonnegative(r4);
        if (Build.VERSION.SDK_INT < 28) goto L6;
        Api28Impl.setFirstBaselineToTopHeight(r3, r4);
        return;
    L6:
        Paint.FontMetricsInt r5 = r3.getPaint().getFontMetricsInt();
        if (r3.getIncludeFontPadding() == false) goto L9;
        int r6 = r5.top;
    L11:
        if (r4 <= Math.abs(r6)) goto L14;
        int r7 = r4 + r6;
        r3.setPadding(r3.getPaddingLeft(), r7, r3.getPaddingRight(), r3.getPaddingBottom());
        return;
    L14:
        return;
    L9:
        r6 = r5.ascent;
        goto L11
    }

    public static void setLastBaselineToBottomHeight(@NonNull TextView r3, @IntRange(from = 0) @Px int r4) {
        Preconditions.checkArgumentNonnegative(r4);
        Paint.FontMetricsInt r5 = r3.getPaint().getFontMetricsInt();
        if (r3.getIncludeFontPadding() == false) goto L5;
        int r6 = r5.bottom;
    L7:
        if (r4 <= Math.abs(r6)) goto L10;
        int r7 = r4 - r6;
        r3.setPadding(r3.getPaddingLeft(), r3.getPaddingTop(), r3.getPaddingRight(), r7);
        return;
    L10:
        return;
    L5:
        r6 = r5.descent;
        goto L7
    }

    public static void setLineHeight(@NonNull TextView r3, @IntRange(from = 0) @Px int r4) {
        Preconditions.checkArgumentNonnegative(r4);
        int r5 = r3.getPaint().getFontMetricsInt(null);
        if (r4 == r5) goto L6;
        r3.setLineSpacing(r4 - r5, 1.0f);
        return;
    }

    public static void setPrecomputedText(@NonNull TextView r3, @NonNull PrecomputedTextCompat r4) {
        if (Build.VERSION.SDK_INT < 29) goto L7;
        r3.setText(Api28Impl.castToCharSequence(r4.getPrecomputedText()));
        return;
    L7:
        if (getTextMetricsParams(r3).equalsWithoutTextDirection(r4.getParams()) == false) goto L11;
        r3.setText(r4);
        return;
    L11:
        throw new IllegalArgumentException("Given text can not be applied to TextView.");
    }

    public static void setTextAppearance(@NonNull TextView r3, @StyleRes int r4) {
        r3.setTextAppearance(r4);
    }

    public static void setTextMetricsParams(@NonNull TextView r3, @NonNull PrecomputedTextCompat.Params r4) {
        r3.setTextDirection(getTextDirection(r4.getTextDirection()));
        r3.getPaint().set(r4.getTextPaint());
        Api23Impl.setBreakStrategy(r3, r4.getBreakStrategy());
        Api23Impl.setHyphenationFrequency(r3, r4.getHyphenationFrequency());
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static ActionMode.Callback unwrapCustomSelectionActionModeCallback(@Nullable ActionMode.Callback r3) {
        if ((r3 instanceof OreoCallback) == true) goto L5;
        return r3;
    L5:
        if (Build.VERSION.SDK_INT >= 26) goto L7;
        return r3;
    L7:
        return ((OreoCallback) r3).getWrappedCallback();
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static ActionMode.Callback wrapCustomSelectionActionModeCallback(@NonNull TextView r3, @Nullable ActionMode.Callback r4) {
        int r5 = Build.VERSION.SDK_INT;
        if (r5 >= 26) goto L5;
    L12:
        return r4;
    L5:
        if (r5 > 27) goto L12;
        if ((r4 instanceof OreoCallback) == true) goto L12;
        if (r4 == null) goto L12;
        return new OreoCallback(r4, r3);
    }

    @ReplaceWith(expression = "textView.setCompoundDrawablesRelativeWithIntrinsicBounds(start, top, end, bottom)")
    @Deprecated
    public static void setCompoundDrawablesRelativeWithIntrinsicBounds(@NonNull TextView r3, @DrawableRes int r4, @DrawableRes int r5, @DrawableRes int r6, @DrawableRes int r7) {
        r3.setCompoundDrawablesRelativeWithIntrinsicBounds(r4, r5, r6, r7);
    }

    public static void setLineHeight(@NonNull TextView r3, int r4, @FloatRange(from = 0.0d) float r5) {
        if (Build.VERSION.SDK_INT < 34) goto L6;
        Api34Impl.setLineHeight(r3, r4, r5);
        return;
    L6:
        setLineHeight(r3, Math.round(TypedValue.applyDimension(r4, r5, r3.getResources().getDisplayMetrics())));
    }
}
