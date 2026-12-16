package cz.msebera.android.httpclient;

/* JADX INFO: loaded from: classes6.dex */
public interface Header extends NameValuePair {
    HeaderElement[] getElements() throws ParseException;
}
