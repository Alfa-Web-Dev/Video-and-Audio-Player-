package com.simplemobiletools.commons.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.simplemobiletools.commons.R;
import com.simplemobiletools.commons.views.MyAppCompatCheckbox;
import com.simplemobiletools.commons.views.MyCompatRadioButton;
import com.simplemobiletools.commons.views.MyTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class DialogFileConflictBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f78606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MyAppCompatCheckbox f78607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f78608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RadioGroup f78609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MyCompatRadioButton f78610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MyCompatRadioButton f78611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MyCompatRadioButton f78612g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MyCompatRadioButton f78613h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MyTextView f78614i;

    private DialogFileConflictBinding(LinearLayout r3, MyAppCompatCheckbox r4, LinearLayout r5, RadioGroup r6, MyCompatRadioButton r7, MyCompatRadioButton r8, MyCompatRadioButton r9, MyCompatRadioButton r10, MyTextView r11) {
        this.f78606a = r3;
        this.f78607b = r4;
        this.f78608c = r5;
        this.f78609d = r6;
        this.f78610e = r7;
        this.f78611f = r8;
        this.f78612g = r9;
        this.f78613h = r10;
        this.f78614i = r11;
    }

    public static DialogFileConflictBinding a(View r12) {
        int r3 = R.id.conflict_dialog_apply_to_all;
        MyAppCompatCheckbox r4 = (MyAppCompatCheckbox) ViewBindings.findChildViewById(r12, r3);
        if (r4 == null) goto L19;
        LinearLayout r5 = (LinearLayout) r12;
        r3 = R.id.conflict_dialog_radio_group;
        RadioGroup r6 = (RadioGroup) ViewBindings.findChildViewById(r12, r3);
        if (r6 == null) goto L19;
        r3 = R.id.conflict_dialog_radio_keep_both;
        MyCompatRadioButton r7 = (MyCompatRadioButton) ViewBindings.findChildViewById(r12, r3);
        if (r7 == null) goto L19;
        r3 = R.id.conflict_dialog_radio_merge;
        MyCompatRadioButton r8 = (MyCompatRadioButton) ViewBindings.findChildViewById(r12, r3);
        if (r8 == null) goto L19;
        r3 = R.id.conflict_dialog_radio_overwrite;
        MyCompatRadioButton r9 = (MyCompatRadioButton) ViewBindings.findChildViewById(r12, r3);
        if (r9 == null) goto L19;
        r3 = R.id.conflict_dialog_radio_skip;
        MyCompatRadioButton r10 = (MyCompatRadioButton) ViewBindings.findChildViewById(r12, r3);
        if (r10 == null) goto L19;
        r3 = R.id.conflict_dialog_title;
        MyTextView r11 = (MyTextView) ViewBindings.findChildViewById(r12, r3);
        if (r11 == null) goto L19;
        return new DialogFileConflictBinding(r5, r4, r5, r6, r7, r8, r9, r10, r11);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r3)));
    }

    public static DialogFileConflictBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static DialogFileConflictBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.dialog_file_conflict, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f78606a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
