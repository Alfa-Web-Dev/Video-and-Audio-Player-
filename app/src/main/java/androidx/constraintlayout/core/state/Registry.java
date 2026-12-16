package androidx.constraintlayout.core.state;

import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class Registry {
    private static final Registry sRegistry = null;
    private HashMap<String, RegistryCallback> mCallbacks;

    static {
        sRegistry = new Registry();
    }

    public Registry() {
        this.mCallbacks = new HashMap();
    }

    public static Registry getInstance() {
        return sRegistry;
    }

    public String currentContent(String r3) {
        RegistryCallback r4 = this.mCallbacks.get(r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        return r4.currentMotionScene();
    }

    public String currentLayoutInformation(String r3) {
        RegistryCallback r4 = this.mCallbacks.get(r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        return r4.currentLayoutInformation();
    }

    public long getLastModified(String r3) {
        RegistryCallback r4 = this.mCallbacks.get(r3);
        if (r4 != null) goto L5;
        return Long.MAX_VALUE;
    L5:
        return r4.getLastModified();
    }

    public Set<String> getLayoutList() {
        return this.mCallbacks.keySet();
    }

    public void register(String r3, RegistryCallback r4) {
        this.mCallbacks.put(r3, r4);
    }

    public void setDrawDebug(String r3, int r4) {
        RegistryCallback r5 = this.mCallbacks.get(r3);
        if (r5 == null) goto L6;
        r5.setDrawDebug(r4);
        return;
    }

    public void setLayoutInformationMode(String r3, int r4) {
        RegistryCallback r5 = this.mCallbacks.get(r3);
        if (r5 == null) goto L6;
        r5.setLayoutInformationMode(r4);
        return;
    }

    public void unregister(String r3, RegistryCallback r4) {
        this.mCallbacks.remove(r3);
    }

    public void updateContent(String r3, String r4) {
        RegistryCallback r5 = this.mCallbacks.get(r3);
        if (r5 == null) goto L6;
        r5.onNewMotionScene(r4);
        return;
    }

    public void updateDimensions(String r3, int r4, int r5) {
        RegistryCallback r6 = this.mCallbacks.get(r3);
        if (r6 == null) goto L6;
        r6.onDimensions(r4, r5);
        return;
    }

    public void updateProgress(String r3, float r4) {
        RegistryCallback r5 = this.mCallbacks.get(r3);
        if (r5 == null) goto L6;
        r5.onProgress(r4);
        return;
    }
}
