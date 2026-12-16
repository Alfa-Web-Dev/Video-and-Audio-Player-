package com.simplemobiletools.filemanager.pro.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.simplemobiletools.commons.views.MyAppCompatCheckbox;
import com.simplemobiletools.commons.views.MyCompatRadioButton;
import com.simplemobiletools.filemanager.pro.R;

/* JADX INFO: loaded from: classes6.dex */
public final class DialogChangeSortingBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScrollView f78954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f78955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MyAppCompatCheckbox f78956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MyCompatRadioButton f78957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MyCompatRadioButton f78958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MyCompatRadioButton f78959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MyCompatRadioButton f78960g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MyCompatRadioButton f78961h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RadioGroup f78962i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MyCompatRadioButton f78963j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RadioGroup f78964k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ScrollView f78965l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MyAppCompatCheckbox f78966m;

    private DialogChangeSortingBinding(ScrollView r3, LinearLayout r4, MyAppCompatCheckbox r5, MyCompatRadioButton r6, MyCompatRadioButton r7, MyCompatRadioButton r8, MyCompatRadioButton r9, MyCompatRadioButton r10, RadioGroup r11, MyCompatRadioButton r12, RadioGroup r13, ScrollView r14, MyAppCompatCheckbox r15) {
        this.f78954a = r3;
        this.f78955b = r4;
        this.f78956c = r5;
        this.f78957d = r6;
        this.f78958e = r7;
        this.f78959f = r8;
        this.f78960g = r9;
        this.f78961h = r10;
        this.f78962i = r11;
        this.f78963j = r12;
        this.f78964k = r13;
        this.f78965l = r14;
        this.f78966m = r15;
    }

    public static DialogChangeSortingBinding a(View r17) {
        int r3 = R.id.sorting_dialog_holder;
        LinearLayout r5 = (LinearLayout) ViewBindings.findChildViewById(r17, r3);
        if (r5 == null) goto L27;
        r3 = R.id.sorting_dialog_numeric_sorting;
        MyAppCompatCheckbox r6 = (MyAppCompatCheckbox) ViewBindings.findChildViewById(r17, r3);
        if (r6 == null) goto L27;
        r3 = R.id.sorting_dialog_radio_ascending;
        MyCompatRadioButton r7 = (MyCompatRadioButton) ViewBindings.findChildViewById(r17, r3);
        if (r7 == null) goto L27;
        r3 = R.id.sorting_dialog_radio_descending;
        MyCompatRadioButton r8 = (MyCompatRadioButton) ViewBindings.findChildViewById(r17, r3);
        if (r8 == null) goto L27;
        r3 = R.id.sorting_dialog_radio_extension;
        MyCompatRadioButton r9 = (MyCompatRadioButton) ViewBindings.findChildViewById(r17, r3);
        if (r9 == null) goto L27;
        r3 = R.id.sorting_dialog_radio_last_modified;
        MyCompatRadioButton r10 = (MyCompatRadioButton) ViewBindings.findChildViewById(r17, r3);
        if (r10 == null) goto L27;
        r3 = R.id.sorting_dialog_radio_name;
        MyCompatRadioButton r11 = (MyCompatRadioButton) ViewBindings.findChildViewById(r17, r3);
        if (r11 == null) goto L27;
        r3 = R.id.sorting_dialog_radio_order;
        RadioGroup r12 = (RadioGroup) ViewBindings.findChildViewById(r17, r3);
        if (r12 == null) goto L27;
        r3 = R.id.sorting_dialog_radio_size;
        MyCompatRadioButton r13 = (MyCompatRadioButton) ViewBindings.findChildViewById(r17, r3);
        if (r13 == null) goto L27;
        r3 = R.id.sorting_dialog_radio_sorting;
        RadioGroup r14 = (RadioGroup) ViewBindings.findChildViewById(r17, r3);
        if (r14 == null) goto L27;
        ScrollView r4 = (ScrollView) r17;
        r3 = R.id.sorting_dialog_use_for_this_folder;
        MyAppCompatCheckbox r16 = (MyAppCompatCheckbox) ViewBindings.findChildViewById(r17, r3);
        if (r16 == null) goto L27;
        return new DialogChangeSortingBinding(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r4, r16);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r3)));
    }

    public static DialogChangeSortingBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static DialogChangeSortingBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.dialog_change_sorting, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public ScrollView b() {
        return this.f78954a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
