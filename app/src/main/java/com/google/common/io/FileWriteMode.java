package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public final enum FileWriteMode extends Enum<FileWriteMode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FileWriteMode f37634a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ FileWriteMode[] f37635b = null;

    static {
        f37634a = new FileWriteMode("APPEND", 0);
        f37635b = d();
    }

    private FileWriteMode(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ FileWriteMode[] d() {
        return new FileWriteMode[]{f37634a};
    }

    public static FileWriteMode valueOf(String r3) {
        return (FileWriteMode) Enum.valueOf(FileWriteMode.class, r3);
    }

    public static FileWriteMode[] values() {
        return (FileWriteMode[]) f37635b.clone();
    }
}
