package androidx.constraintlayout.core.state;

/* JADX INFO: loaded from: classes.dex */
public interface RegistryCallback {
    String currentLayoutInformation();

    String currentMotionScene();

    long getLastModified();

    void onDimensions(int r3, int r4);

    void onNewMotionScene(String r3);

    void onProgress(float r3);

    void setDrawDebug(int r3);

    void setLayoutInformationMode(int r3);
}
