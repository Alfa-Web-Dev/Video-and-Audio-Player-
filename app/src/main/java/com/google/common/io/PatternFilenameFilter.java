package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public final class PatternFilenameFilter implements FilenameFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Pattern f37658a;

    public PatternFilenameFilter(Pattern r3) {
        this.f37658a = (Pattern) Preconditions.t(r3);
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File r3, String r4) {
        return this.f37658a.matcher(r4).matches();
    }
}
