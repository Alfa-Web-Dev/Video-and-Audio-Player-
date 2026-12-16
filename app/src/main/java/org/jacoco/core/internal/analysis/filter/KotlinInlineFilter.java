package org.jacoco.core.internal.analysis.filter;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public final class KotlinInlineFilter implements IFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f98921a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f98922b = null;

    static {
        f98921a = Pattern.compile("([0-9]++)(#[0-9]++)?+(,[0-9]++)?+:([0-9]++)(,[0-9]++)?+");
        f98922b = Pattern.compile("\\+ ([0-9]++) (.++)");
    }
}
