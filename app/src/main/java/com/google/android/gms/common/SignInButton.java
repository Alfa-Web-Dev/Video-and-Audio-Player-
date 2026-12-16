package com.google.android.gms.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zaac;
import com.google.android.gms.common.internal.zaad;
import com.google.android.gms.dynamic.RemoteCreator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public final class SignInButton extends FrameLayout implements View.OnClickListener {
    public static final int COLOR_AUTO = 2;
    public static final int COLOR_DARK = 0;
    public static final int COLOR_LIGHT = 1;
    public static final int SIZE_ICON_ONLY = 2;
    public static final int SIZE_STANDARD = 0;
    public static final int SIZE_WIDE = 1;
    private int zaa;
    private int zab;
    private View zac;

    @Nullable
    private View.OnClickListener zad;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ButtonSize {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ColorScheme {
    }

    public SignInButton(@NonNull Context r3) {
        this(r3, null);
    }

    private final void zaa(Context r5) {
        View r3 = this.zac;
        if (r3 == null) goto L10;
        removeView(r3);
    L10:
        this.zac = zaac.zaa(r5, this.zaa, this.zab);     // Catch: RemoteCreator.RemoteCreatorException -> L7
    L8:
        addView(this.zac);
        this.zac.setEnabled(isEnabled());
        this.zac.setOnClickListener(this);
        return;
    L7:
        Log.w("SignInButton", "Sign in button not found, using placeholder instead");
        int r4 = this.zaa;
        int r6 = this.zab;
        zaad r7 = new zaad(r5, null);
        r7.zaa(r5.getResources(), r4, r6);
        this.zac = r7;
        goto L8
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NonNull View r3) {
        View.OnClickListener r4 = this.zad;
        if (r4 != null) goto L5;
        return;
    L5:
        if (r3 != this.zac) goto L9;
        r4.onClick(this);
        return;
    }

    public void setColorScheme(int r3) {
        setStyle(this.zaa, r3);
    }

    @Override // android.view.View
    public void setEnabled(boolean r3) {
        super.setEnabled(r3);
        this.zac.setEnabled(r3);
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener r3) {
        this.zad = r3;
        View r4 = this.zac;
        if (r4 == null) goto L6;
        r4.setOnClickListener(this);
        return;
    }

    @Deprecated
    public void setScopes(@NonNull Scope[] r3) {
        setStyle(this.zaa, this.zab);
    }

    public void setSize(int r3) {
        setStyle(r3, this.zab);
    }

    public void setStyle(int r3, int r4) {
        this.zaa = r3;
        this.zab = r4;
        zaa(getContext());
    }

    public SignInButton(@NonNull Context r3, @Nullable AttributeSet r4) {
        this(r3, r4, 0);
    }

    @Deprecated
    public void setStyle(int r3, int r4, @NonNull Scope[] r5) {
        setStyle(r3, r4);
    }

    public SignInButton(@NonNull Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.zad = null;
        TypedArray r6 = r3.getTheme().obtainStyledAttributes(r4, com.google.android.gms.base.R.styleable.SignInButton, 0, 0);
        this.zaa = r6.getInt(com.google.android.gms.base.R.styleable.SignInButton_buttonSize, 0);     // Catch: Throwable -> L6
        this.zab = r6.getInt(com.google.android.gms.base.R.styleable.SignInButton_colorScheme, 2);     // Catch: Throwable -> L6
        r6.recycle();
        setStyle(this.zaa, this.zab);
        return;
    L6:
        th = move-exception;
        r6.recycle();
        throw th;
    }
}
