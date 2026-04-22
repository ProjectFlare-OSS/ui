package com.google.gson.internal.sql;

import com.google.gson.b;
import defpackage.a44;
import defpackage.jq1;
import defpackage.mq1;
import defpackage.uq1;
import defpackage.x34;
import java.io.IOException;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
final class SqlDateTypeAdapter extends b {
    public static final x34 b = new x34() { // from class: com.google.gson.internal.sql.SqlDateTypeAdapter.1
        @Override // defpackage.x34
        public final b a(com.google.gson.a aVar, a44 a44Var) {
            if (a44Var.a == Date.class) {
                return new SqlDateTypeAdapter(0);
            }
            return null;
        }
    };
    public final SimpleDateFormat a;

    private SqlDateTypeAdapter() {
        this.a = new SimpleDateFormat("MMM d, yyyy");
    }

    @Override // com.google.gson.b
    public final Object b(jq1 jq1Var) throws IOException {
        Date date;
        if (jq1Var.f0() == 9) {
            jq1Var.b0();
            return null;
        }
        String strD0 = jq1Var.d0();
        synchronized (this) {
            TimeZone timeZone = this.a.getTimeZone();
            try {
                try {
                    date = new Date(this.a.parse(strD0).getTime());
                } catch (ParseException e) {
                    throw new mq1("Failed parsing '" + strD0 + "' as SQL Date; at path " + jq1Var.E(), e);
                }
            } finally {
                this.a.setTimeZone(timeZone);
            }
        }
        return date;
    }

    @Override // com.google.gson.b
    public final void c(uq1 uq1Var, Object obj) throws IOException {
        String str;
        Date date = (Date) obj;
        if (date == null) {
            uq1Var.u();
            return;
        }
        synchronized (this) {
            str = this.a.format((java.util.Date) date);
        }
        uq1Var.Z(str);
    }

    public /* synthetic */ SqlDateTypeAdapter(int i) {
        this();
    }
}
