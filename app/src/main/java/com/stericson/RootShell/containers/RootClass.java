package com.stericson.RootShell.containers;

import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: classes6.dex */
public class RootClass {

    /* JADX INFO: renamed from: com.stericson.RootShell.containers.RootClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f79609a = null;

        static {
            int[] r3 = new int[READ_STATE.values().length];
            f79609a = r3;
            r3[READ_STATE.f79611a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            f79609a[READ_STATE.f79612b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public static class AnnotationsFinder {

        /* JADX INFO: renamed from: com.stericson.RootShell.containers.RootClass$AnnotationsFinder$1, reason: invalid class name */
        class AnonymousClass1 implements FileFilter {
            @Override // java.io.FileFilter
            public boolean accept(File r3) {
                return true;
            }
        }

        /* JADX INFO: renamed from: com.stericson.RootShell.containers.RootClass$AnnotationsFinder$2, reason: invalid class name */
        class AnonymousClass2 implements FilenameFilter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f79610a;

            @Override // java.io.FilenameFilter
            public boolean accept(File r3, String r4) {
                return r4.startsWith(this.f79610a);
            }
        }

        /* JADX INFO: renamed from: com.stericson.RootShell.containers.RootClass$AnnotationsFinder$3, reason: invalid class name */
        class AnonymousClass3 implements FileFilter {
            @Override // java.io.FileFilter
            public boolean accept(File r3) {
                return r3.isDirectory();
            }
        }
    }

    public @interface Candidate {
    }

    static final enum READ_STATE extends Enum<READ_STATE> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final READ_STATE f79611a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final READ_STATE f79612b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ READ_STATE[] f79613c = null;

        static {
            READ_STATE r3 = new READ_STATE("STARTING", 0);
            f79611a = r3;
            READ_STATE r4 = new READ_STATE("FOUND_ANNOTATION", 1);
            f79612b = r4;
            f79613c = new READ_STATE[]{r3, r4};
        }

        private READ_STATE(String r3, int r4) {
            super(r3, r4);
        }

        public static READ_STATE valueOf(String r3) {
            return (READ_STATE) Enum.valueOf(READ_STATE.class, r3);
        }

        public static READ_STATE[] values() {
            return (READ_STATE[]) f79613c.clone();
        }
    }

    public class RootArgs {
    }

    static {
    }
}
