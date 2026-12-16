package org.jaudiotagger.logging;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.security.AccessController;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;
import sun.security.action.GetPropertyAction;

/* JADX INFO: loaded from: classes7.dex */
public final class LogFormatter extends Formatter {
    public static final String ACTION_PERFORMED = "actionPerformed";
    public static final String IDENT = "$Id$";
    private final Date date;
    private boolean isObsfucated;
    private final String lineSeparator;
    private final SimpleDateFormat sfDateOut;

    public LogFormatter() {
        this.isObsfucated = false;
        this.lineSeparator = (String) AccessController.doPrivileged(new GetPropertyAction("line.separator"));
        this.sfDateOut = new SimpleDateFormat("dd/MM/yyyy HH.mm.ss:");
        this.date = new Date();
    }

    @Override // java.util.logging.Formatter
    public final String format(LogRecord r5) {
        StringBuffer r3 = new StringBuffer();
        this.date.setTime(r5.getMillis());
        r3.append(this.sfDateOut.format(this.date));
        if (r5.getSourceClassName() == null) goto L5;
        String r4 = r5.getSourceClassName() + ":" + r5.getSourceMethodName();
    L6:
        if (r4 == null) goto L8;
        r3.append(r4);
        r3.append(":");
    L8:
        String r6 = formatMessage(r5);
        r3.append(r5.getLevel().getLocalizedName());
        r3.append(": ");
        r3.append(r6);
        r3.append(this.lineSeparator);
        if (r5.getThrown() == null) goto L12;
        StringWriter r7 = new StringWriter();     // Catch: Exception -> L13
        PrintWriter r8 = new PrintWriter(r7);     // Catch: Exception -> L13
        r5.getThrown().printStackTrace(r8);     // Catch: Exception -> L13
        r8.close();     // Catch: Exception -> L13
        r3.append(r7.toString());     // Catch: Exception -> L13
    L12:
        return r3.toString();
    L5:
        r4 = r5.getLoggerName() + ":";
        goto L6
    }
}
