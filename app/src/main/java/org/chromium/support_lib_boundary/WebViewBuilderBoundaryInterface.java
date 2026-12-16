package org.chromium.support_lib_boundary;

import android.content.Context;
import android.webkit.WebView;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import org.jspecify.annotations.NullMarked;

/* JADX INFO: loaded from: classes7.dex */
@NullMarked
public interface WebViewBuilderBoundaryInterface {

    @Retention(RetentionPolicy.SOURCE)
    public @interface Baseline {
        public static final int DEFAULT = 0;
    }

    public static class Config implements Consumer<BiConsumer<Integer, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        List f98696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Map f98697b;
        public int baseline;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        List f98698c;
        public String profileName;
        public boolean restrictJavascriptInterface;

        public Config() {
            this.baseline = 0;
            this.f98696a = new ArrayList();
            this.f98697b = new LinkedHashMap();
            this.f98698c = new ArrayList();
        }

        @Override // java.util.function.Consumer
        public /* bridge */ /* synthetic */ void accept(BiConsumer<Integer, Object> r3) {
            accept2(r3);
        }

        public void addJavascriptInterface(Object r3, String r4, List<String> r5) {
            if (this.f98697b.containsKey(r4) == true) goto L7;
            this.f98696a.add(r3);
            this.f98697b.put(r4, Boolean.TRUE);
            this.f98698c.add(r5);
            return;
        L7:
            throw new IllegalArgumentException("A duplicate JavaScript interface was provided for \"" + r4 + "\"");
        }

        /* JADX INFO: renamed from: accept, reason: avoid collision after fix types in other method */
        public void accept2(BiConsumer<Integer, Object> r5) {
            r5.accept(0, Integer.valueOf(this.baseline));
            r5.accept(2, Boolean.valueOf(this.restrictJavascriptInterface));
            r5.accept(1, new Object[]{this.f98696a, new ArrayList(this.f98697b.keySet()), this.f98698c});
            if (this.profileName == null) goto L6;
            r5.accept(3, this.profileName);
            return;
        }
    }

    @Target({ElementType.TYPE_USE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ConfigField {
        public static final int BASELINE = 0;
        public static final int JAVASCRIPT_INTERFACE = 1;
        public static final int PROFILE_NAME = 3;
        public static final int RESTRICT_JAVASCRIPT_INTERFACE = 2;
    }

    void applyTo(WebView r3, Consumer<BiConsumer<Integer, Object>> r4);

    WebView build(Context r3, Consumer<BiConsumer<Integer, Object>> r4);
}
