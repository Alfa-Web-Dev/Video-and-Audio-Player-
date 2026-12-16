package com.rocks.photosgallery.facebookalbums.dummy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DummyContent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f72518a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f72519b = null;

    public static class DummyItem {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f72520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f72521b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f72522c;

        public DummyItem(String r3, String r4, String r5) {
            this.f72520a = r3;
            this.f72521b = r4;
            this.f72522c = r5;
        }

        public String toString() {
            return this.f72521b;
        }
    }

    static {
        f72518a = new ArrayList();
        f72519b = new HashMap();
        int r3 = 1;
    L4:
        if (r3 > 25) goto L6;
        a(b(r3));
        r3 = r3 + 1;
        goto L4
    }

    private static void a(DummyItem r3) {
        f72518a.add(r3);
        f72519b.put(r3.f72520a, r3);
    }

    private static DummyItem b(int r4) {
        return new DummyItem(String.valueOf(r4), "Item " + r4, c(r4));
    }

    private static String c(int r3) {
        StringBuilder r4 = new StringBuilder();
        r4.append("Details about Item: ");
        r4.append(r3);
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L6;
        r4.append("\nMore details information here.");
        r5 = r5 + 1;
        goto L3
    L6:
        return r4.toString();
    }
}
