package com.google.common.reflect;

import com.google.common.base.Splitter;
import java.io.File;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
public final class ClassPath {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f37907a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Splitter f37908b = null;

    public static final class ClassInfo extends ResourceInfo {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f37909c;

        @Override // com.google.common.reflect.ClassPath.ResourceInfo
        public String toString() {
            return this.f37909c;
        }
    }

    static final class LocationInfo {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final File f37910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ClassLoader f37911b;

        public boolean equals(Object r4) {
            if ((r4 instanceof LocationInfo) == false) goto L10;
            LocationInfo r5 = (LocationInfo) r4;
            if (this.f37910a.equals(r5.f37910a) == false) goto L10;
            if (this.f37911b.equals(r5.f37911b) == false) goto L10;
            return true;
        L10:
            return false;
        }

        public int hashCode() {
            return this.f37910a.hashCode();
        }

        public String toString() {
            return this.f37910a.toString();
        }
    }

    public static class ResourceInfo {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f37912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ClassLoader f37913b;

        public boolean equals(Object r4) {
            if ((r4 instanceof ResourceInfo) == false) goto L10;
            ResourceInfo r5 = (ResourceInfo) r4;
            if (this.f37912a.equals(r5.f37912a) == false) goto L10;
            if (this.f37913b != r5.f37913b) goto L10;
            return true;
        L10:
            return false;
        }

        public int hashCode() {
            return this.f37912a.hashCode();
        }

        public String toString() {
            return this.f37912a;
        }
    }

    static {
        f37907a = Logger.getLogger(ClassPath.class.getName());
        f37908b = Splitter.i(" ").f();
    }
}
