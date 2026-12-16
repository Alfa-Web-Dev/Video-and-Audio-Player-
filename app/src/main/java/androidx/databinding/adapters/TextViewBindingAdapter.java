package androidx.databinding.adapters;

import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.method.DialerKeyListener;
import android.text.method.DigitsKeyListener;
import android.text.method.KeyListener;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TextKeyListener;
import android.util.Log;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;
import androidx.databinding.InverseBindingAdapter;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.library.baseAdapters.R;

/* JADX INFO: loaded from: classes.dex */
@BindingMethods({@BindingMethod(attribute = "android:autoLink", method = "setAutoLinkMask", type = TextView.class), @BindingMethod(attribute = "android:drawablePadding", method = "setCompoundDrawablePadding", type = TextView.class), @BindingMethod(attribute = "android:editorExtras", method = "setInputExtras", type = TextView.class), @BindingMethod(attribute = "android:inputType", method = "setRawInputType", type = TextView.class), @BindingMethod(attribute = "android:scrollHorizontally", method = "setHorizontallyScrolling", type = TextView.class), @BindingMethod(attribute = "android:textAllCaps", method = "setAllCaps", type = TextView.class), @BindingMethod(attribute = "android:textColorHighlight", method = "setHighlightColor", type = TextView.class), @BindingMethod(attribute = "android:textColorHint", method = "setHintTextColor", type = TextView.class), @BindingMethod(attribute = "android:textColorLink", method = "setLinkTextColor", type = TextView.class), @BindingMethod(attribute = "android:onEditorAction", method = "setOnEditorActionListener", type = TextView.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class TextViewBindingAdapter {
    public static final int DECIMAL = 5;
    public static final int INTEGER = 1;
    public static final int SIGNED = 3;
    private static final String TAG = "TextViewBindingAdapters";

    public interface AfterTextChanged {
        void afterTextChanged(Editable r3);
    }

    public interface BeforeTextChanged {
        void beforeTextChanged(CharSequence r3, int r4, int r5, int r6);
    }

    public interface OnTextChanged {
        void onTextChanged(CharSequence r3, int r4, int r5, int r6);
    }

    public TextViewBindingAdapter() {
    }

    @InverseBindingAdapter(attribute = "android:text", event = "android:textAttrChanged")
    public static String getTextString(TextView r3) {
        return r3.getText().toString();
    }

    private static boolean haveContentsChanged(CharSequence r6, CharSequence r7) {
        if (r6 != null) goto L5;
        boolean r3 = true;
    L6:
        if (r7 != null) goto L8;
        boolean r4 = true;
    L9:
        if (r3 == r4) goto L11;
        return true;
    L11:
        if (r6 != null) goto L13;
        return false;
    L13:
        int r5 = r6.length();
        if (r5 == r7.length()) goto L16;
        return true;
    L16:
        int r8 = 0;
    L17:
        if (r8 >= r5) goto L22;
        if (r6.charAt(r8) != r7.charAt(r8)) goto L20;
        r8 = r8 + 1;
        goto L17
    L20:
        return true;
    L22:
        return false;
    L8:
        r4 = false;
        goto L9
    L5:
        r3 = false;
        goto L6
    }

    @BindingAdapter({"android:autoText"})
    public static void setAutoText(TextView r3, boolean r4) {
        KeyListener r5 = r3.getKeyListener();
        TextKeyListener.Capitalize r6 = TextKeyListener.Capitalize.NONE;
        if (r5 == null) goto L5;
        int r7 = r5.getInputType();
    L7:
        if ((r7 & 4096) == 0) goto L10;
        r6 = TextKeyListener.Capitalize.CHARACTERS;
    L15:
        r3.setKeyListener(TextKeyListener.getInstance(r4, r6));
        return;
    L10:
        if ((r7 & 8192) == 0) goto L13;
        r6 = TextKeyListener.Capitalize.WORDS;
        goto L15
    L13:
        if ((r7 & 16384) == 0) goto L15;
        r6 = TextKeyListener.Capitalize.SENTENCES;
        goto L15
    L5:
        r7 = 0;
        goto L7
    }

    @BindingAdapter({"android:bufferType"})
    public static void setBufferType(TextView r3, TextView.BufferType r4) {
        r3.setText(r3.getText(), r4);
    }

    @BindingAdapter({"android:capitalize"})
    public static void setCapitalize(TextView r3, TextKeyListener.Capitalize r4) {
        if ((r3.getKeyListener().getInputType() & 32768) == 0) goto L5;
        boolean r5 = true;
    L6:
        r3.setKeyListener(TextKeyListener.getInstance(r5, r4));
        return;
    L5:
        r5 = false;
        goto L6
    }

    @BindingAdapter({"android:digits"})
    public static void setDigits(TextView r3, CharSequence r4) {
        if (r4 == null) goto L6;
        r3.setKeyListener(DigitsKeyListener.getInstance(r4.toString()));
        return;
    L6:
        if ((r3.getKeyListener() instanceof DigitsKeyListener) == false) goto L9;
        r3.setKeyListener(null);
        return;
    }

    @BindingAdapter({"android:drawableBottom"})
    public static void setDrawableBottom(TextView r4, Drawable r5) {
        setIntrinsicBounds(r5);
        Drawable[] r3 = r4.getCompoundDrawables();
        r4.setCompoundDrawables(r3[0], r3[1], r3[2], r5);
    }

    @BindingAdapter({"android:drawableEnd"})
    public static void setDrawableEnd(TextView r4, Drawable r5) {
        setIntrinsicBounds(r5);
        Drawable[] r3 = r4.getCompoundDrawablesRelative();
        r4.setCompoundDrawablesRelative(r3[0], r3[1], r5, r3[3]);
    }

    @BindingAdapter({"android:drawableLeft"})
    public static void setDrawableLeft(TextView r4, Drawable r5) {
        setIntrinsicBounds(r5);
        Drawable[] r3 = r4.getCompoundDrawables();
        r4.setCompoundDrawables(r5, r3[1], r3[2], r3[3]);
    }

    @BindingAdapter({"android:drawableRight"})
    public static void setDrawableRight(TextView r4, Drawable r5) {
        setIntrinsicBounds(r5);
        Drawable[] r3 = r4.getCompoundDrawables();
        r4.setCompoundDrawables(r3[0], r3[1], r5, r3[3]);
    }

    @BindingAdapter({"android:drawableStart"})
    public static void setDrawableStart(TextView r4, Drawable r5) {
        setIntrinsicBounds(r5);
        Drawable[] r3 = r4.getCompoundDrawablesRelative();
        r4.setCompoundDrawablesRelative(r5, r3[1], r3[2], r3[3]);
    }

    @BindingAdapter({"android:drawableTop"})
    public static void setDrawableTop(TextView r4, Drawable r5) {
        setIntrinsicBounds(r5);
        Drawable[] r3 = r4.getCompoundDrawables();
        r4.setCompoundDrawables(r3[0], r5, r3[2], r3[3]);
    }

    @BindingAdapter({"android:imeActionLabel"})
    public static void setImeActionLabel(TextView r3, CharSequence r4) {
        r3.setImeActionLabel(r4, r3.getImeActionId());
    }

    @BindingAdapter({"android:inputMethod"})
    public static void setInputMethod(TextView r3, CharSequence r4) {
        r3.setKeyListener((KeyListener) Class.forName(r4.toString()).newInstance());     // Catch: IllegalAccessException -> L5 InstantiationException -> L7 ClassNotFoundException -> L9
        return;
    L9:
        e = move-exception;
        Log.e(TAG, "Could not create input method: " + r4, e);
        return;
    L5:
        e = move-exception;
        Log.e(TAG, "Could not create input method: " + r4, e);
        return;
    L7:
        e = move-exception;
        Log.e(TAG, "Could not create input method: " + r4, e);
    }

    private static void setIntrinsicBounds(Drawable r3) {
        if (r3 == null) goto L5;
        r3.setBounds(0, 0, r3.getIntrinsicWidth(), r3.getIntrinsicHeight());
        return;
    }

    @BindingAdapter({"android:lineSpacingExtra"})
    public static void setLineSpacingExtra(TextView r3, float r4) {
        r3.setLineSpacing(r4, r3.getLineSpacingMultiplier());
    }

    @BindingAdapter({"android:lineSpacingMultiplier"})
    public static void setLineSpacingMultiplier(TextView r3, float r4) {
        r3.setLineSpacing(r3.getLineSpacingExtra(), r4);
    }

    @BindingAdapter({"android:maxLength"})
    public static void setMaxLength(TextView r5, int r6) {
        InputFilter[] r3 = r5.getFilters();
        if (r3 != null) goto L5;
        r3 = new InputFilter[]{new InputFilter.LengthFilter(r6)};
    L15:
        r5.setFilters(r3);
        return;
    L5:
        int r4 = 0;
    L7:
        if (r4 >= r3.length) goto L14;
        InputFilter r7 = r3[r4];
        if ((r7 instanceof InputFilter.LengthFilter) == true) goto L11;
        r4 = r4 + 1;
        goto L7
    L11:
        if (((InputFilter.LengthFilter) r7).getMax() == r6) goto L15;
        r3[r4] = new InputFilter.LengthFilter(r6);
        goto L15
    L14:
        int r8 = r3.length;
        InputFilter[] r9 = new InputFilter[r8 + 1];
        System.arraycopy(r3, 0, r9, 0, r3.length);
        r9[r8] = new InputFilter.LengthFilter(r6);
        r3 = r9;
        goto L15
    }

    @BindingAdapter({"android:numeric"})
    public static void setNumeric(TextView r3, int r4) {
        boolean r5 = false;
        if ((r4 & 3) == 0) goto L5;
        boolean r6 = true;
    L7:
        if ((r4 & 5) == 0) goto L9;
        r5 = true;
    L9:
        r3.setKeyListener(DigitsKeyListener.getInstance(r6, r5));
        return;
    L5:
        r6 = false;
        goto L7
    }

    @BindingAdapter({"android:password"})
    public static void setPassword(TextView r3, boolean r4) {
        if (r4 == false) goto L6;
        r3.setTransformationMethod(PasswordTransformationMethod.getInstance());
        return;
    L6:
        if ((r3.getTransformationMethod() instanceof PasswordTransformationMethod) == false) goto L9;
        r3.setTransformationMethod(null);
        return;
    }

    @BindingAdapter({"android:phoneNumber"})
    public static void setPhoneNumber(TextView r3, boolean r4) {
        if (r4 == false) goto L6;
        r3.setKeyListener(DialerKeyListener.getInstance());
        return;
    L6:
        if ((r3.getKeyListener() instanceof DialerKeyListener) == false) goto L9;
        r3.setKeyListener(null);
        return;
    }

    @BindingAdapter({"android:shadowColor"})
    public static void setShadowColor(TextView r3, int r4) {
        float r5 = r3.getShadowDx();
        float r6 = r3.getShadowDy();
        r3.setShadowLayer(r3.getShadowRadius(), r5, r6, r4);
    }

    @BindingAdapter({"android:shadowDx"})
    public static void setShadowDx(TextView r3, float r4) {
        int r5 = r3.getShadowColor();
        float r6 = r3.getShadowDy();
        r3.setShadowLayer(r3.getShadowRadius(), r4, r6, r5);
    }

    @BindingAdapter({"android:shadowDy"})
    public static void setShadowDy(TextView r3, float r4) {
        int r5 = r3.getShadowColor();
        float r6 = r3.getShadowDx();
        r3.setShadowLayer(r3.getShadowRadius(), r6, r4, r5);
    }

    @BindingAdapter({"android:shadowRadius"})
    public static void setShadowRadius(TextView r3, float r4) {
        int r5 = r3.getShadowColor();
        r3.setShadowLayer(r4, r3.getShadowDx(), r3.getShadowDy(), r5);
    }

    @BindingAdapter({"android:text"})
    public static void setText(TextView r3, CharSequence r4) {
        CharSequence r5 = r3.getText();
        if (r4 == r5) goto L18;
        if (r4 != null) goto L9;
        if (r5.length() != 0) goto L9;
        return;
    L9:
        if ((r4 instanceof Spanned) == false) goto L14;
        if (r4.equals(r5) == true) goto L20;
    L16:
        r3.setText(r4);
        return;
    L20:
        return;
    L14:
        if (haveContentsChanged(r4, r5) == true) goto L16;
        return;
    }

    @BindingAdapter({"android:textSize"})
    public static void setTextSize(TextView r3, float r4) {
        r3.setTextSize(0, r4);
    }

    @BindingAdapter(requireAll = false, value = {"android:beforeTextChanged", "android:onTextChanged", "android:afterTextChanged", "android:textAttrChanged"})
    public static void setTextWatcher(TextView r3, final BeforeTextChanged r4, final OnTextChanged r5, final AfterTextChanged r6, final InverseBindingListener r7) {
        if (r4 != null) goto L7;
        if (r6 != null) goto L7;
        if (r5 != null) goto L7;
        if (r7 != null) goto L7;
        TextWatcher r8 = null;
    L8:
        TextWatcher r9 = (TextWatcher) ListenerUtil.trackListener(r3, r8, R.id.textWatcher);
        if (r9 == null) goto L11;
        r3.removeTextChangedListener(r9);
    L11:
        if (r8 == null) goto L14;
        r3.addTextChangedListener(r8);
        return;
    L14:
        return;
    L7:
        r8 = new AnonymousClass1(r4, r5, r7, r6);
        goto L8
    }

    @BindingAdapter({"android:imeActionId"})
    public static void setImeActionLabel(TextView r3, int r4) {
        r3.setImeActionLabel(r3.getImeActionLabel(), r4);
    }
}
