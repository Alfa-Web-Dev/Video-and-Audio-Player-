package com.google.common.net;

import com.google.common.annotations.GwtCompatible;
import com.google.common.escape.Escaper;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class UrlEscapers {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Escaper f37808a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Escaper f37809b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Escaper f37810c = null;

    static {
        f37808a = new PercentEscaper("-_.*", true);
        f37809b = new PercentEscaper("-._~!$'()*,;&=@:+", false);
        f37810c = new PercentEscaper("-._~!$'()*,;&=@:+/?", false);
    }
}
