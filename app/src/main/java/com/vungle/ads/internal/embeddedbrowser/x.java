package com.vungle.ads.internal.embeddedbrowser;

import kotlin.text.Regex;
import kotlin.text.RegexOption;

/* JADX INFO: loaded from: classes6.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Regex f80553a = null;

    static {
        f80553a = new Regex("^https?://(?:play\\.google\\.com|market\\.android\\.com|play\\.app\\.goo\\.gl)(?:[/:?#]|$)", RegexOption.f90950c);
    }

    public static final /* synthetic */ Regex a() {
        return f80553a;
    }
}
