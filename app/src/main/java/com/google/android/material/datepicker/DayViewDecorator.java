package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DayViewDecorator implements Parcelable {
    public DayViewDecorator() {
    }

    @Nullable
    public ColorStateList getBackgroundColor(@NonNull Context r3, int r4, int r5, int r6, boolean r7, boolean r8) {
        return null;
    }

    @Nullable
    public Drawable getCompoundDrawableBottom(@NonNull Context r3, int r4, int r5, int r6, boolean r7, boolean r8) {
        return null;
    }

    @Nullable
    public Drawable getCompoundDrawableLeft(@NonNull Context r3, int r4, int r5, int r6, boolean r7, boolean r8) {
        return null;
    }

    @Nullable
    public Drawable getCompoundDrawableRight(@NonNull Context r3, int r4, int r5, int r6, boolean r7, boolean r8) {
        return null;
    }

    @Nullable
    public Drawable getCompoundDrawableTop(@NonNull Context r3, int r4, int r5, int r6, boolean r7, boolean r8) {
        return null;
    }

    @Nullable
    public CharSequence getContentDescription(@NonNull Context r3, int r4, int r5, int r6, boolean r7, boolean r8, @Nullable CharSequence r9) {
        return r9;
    }

    @Nullable
    public ColorStateList getTextColor(@NonNull Context r3, int r4, int r5, int r6, boolean r7, boolean r8) {
        return null;
    }

    public void initialize(@NonNull Context r3) {
    }
}
