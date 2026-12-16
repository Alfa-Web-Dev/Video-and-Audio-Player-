package com.simplemobiletools.commons.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.themelibrary.CustomRelativeLayout;
import com.simplemobiletools.commons.R;
import com.simplemobiletools.commons.views.MyCompatRadioButton;
import com.simplemobiletools.commons.views.MyEditText;
import com.simplemobiletools.commons.views.MyScrollView;
import com.simplemobiletools.commons.views.MyTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class DialogRenameBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MyScrollView f78628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MyScrollView f78629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MyTextView f78630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CustomRelativeLayout f78631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MyCompatRadioButton f78632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RadioGroup f78633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MyCompatRadioButton f78634g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MyEditText f78635h;

    private DialogRenameBinding(MyScrollView r3, MyScrollView r4, MyTextView r5, CustomRelativeLayout r6, MyCompatRadioButton r7, RadioGroup r8, MyCompatRadioButton r9, MyEditText r10) {
        this.f78628a = r3;
        this.f78629b = r4;
        this.f78630c = r5;
        this.f78631d = r6;
        this.f78632e = r7;
        this.f78633f = r8;
        this.f78634g = r9;
        this.f78635h = r10;
    }

    public static DialogRenameBinding a(View r9) {
        MyScrollView r3 = (MyScrollView) r9;
        int r4 = R.id.rename_item_path;
        MyTextView r5 = (MyTextView) ViewBindings.findChildViewById(r9, r4);
        if (r5 == null) goto L17;
        r4 = R.id.rename_simple_holder;
        CustomRelativeLayout r6 = (CustomRelativeLayout) ViewBindings.findChildViewById(r9, r4);
        if (r6 == null) goto L17;
        r4 = R.id.rename_simple_radio_append;
        MyCompatRadioButton r7 = (MyCompatRadioButton) ViewBindings.findChildViewById(r9, r4);
        if (r7 == null) goto L17;
        r4 = R.id.rename_simple_radio_group;
        RadioGroup r8 = (RadioGroup) ViewBindings.findChildViewById(r9, r4);
        if (r8 == null) goto L17;
        r4 = R.id.rename_simple_radio_prepend;
        MyCompatRadioButton r10 = (MyCompatRadioButton) ViewBindings.findChildViewById(r9, r4);
        if (r10 == null) goto L17;
        r4 = R.id.rename_simple_value;
        MyEditText r11 = (MyEditText) ViewBindings.findChildViewById(r9, r4);
        if (r11 == null) goto L17;
        return new DialogRenameBinding(r3, r3, r5, r6, r7, r8, r10, r11);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r4)));
    }

    public static DialogRenameBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static DialogRenameBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.dialog_rename, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public MyScrollView b() {
        return this.f78628a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
