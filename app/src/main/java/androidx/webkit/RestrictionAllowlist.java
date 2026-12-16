package androidx.webkit;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.chromium.support_lib_boundary.WebViewBuilderBoundaryInterface;

/* JADX INFO: loaded from: classes2.dex */
@WebViewBuilder.Experimental
public final class RestrictionAllowlist {
    private final List<ConfigTask> mConfigTasks;

    public static final class Builder {
        private final List<ConfigTask> mConfigTasks;
        private final List<String> mOriginPatterns;

        public Builder(Set<String> r3) {
            this.mConfigTasks = new ArrayList();
            this.mOriginPatterns = new ArrayList(r3);
        }

        public static /* synthetic */ void a(Builder r3, Object r4, String r5, WebViewBuilderBoundaryInterface.Config r6) {
            r6.addJavascriptInterface(r4, r5, r3.mOriginPatterns);
        }

        public Builder addJavaScriptInterface(final Object r3, final String r4) {
            this.mConfigTasks.add(new f(this, r3, r4));
            return this;
        }

        public RestrictionAllowlist build() {
            return new RestrictionAllowlist(this.mConfigTasks, null);
        }
    }

    private interface ConfigTask {
        void configure(WebViewBuilderBoundaryInterface.Config r3);
    }

    /* synthetic */ RestrictionAllowlist(List r3, g r4) {
        this(r3);
    }

    void configure(WebViewBuilderBoundaryInterface.Config r3) {
        Iterator<ConfigTask> r4 = this.mConfigTasks.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r4.next().configure(r3);
        goto L4
    }

    private RestrictionAllowlist(List<ConfigTask> r3) {
        this.mConfigTasks = r3;
    }
}
