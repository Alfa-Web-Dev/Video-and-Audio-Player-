package cz.msebera.android.httpclient.params;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public interface HttpParams {
    HttpParams copy();

    boolean getBooleanParameter(String r3, boolean r4);

    double getDoubleParameter(String r3, double r4);

    int getIntParameter(String r3, int r4);

    long getLongParameter(String r3, long r4);

    Object getParameter(String r3);

    boolean isParameterFalse(String r3);

    boolean isParameterTrue(String r3);

    boolean removeParameter(String r3);

    HttpParams setBooleanParameter(String r3, boolean r4);

    HttpParams setDoubleParameter(String r3, double r4);

    HttpParams setIntParameter(String r3, int r4);

    HttpParams setLongParameter(String r3, long r4);

    HttpParams setParameter(String r3, Object r4);
}
