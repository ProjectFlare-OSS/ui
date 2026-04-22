package com.google.gson.internal.sql;

import com.google.gson.b;
import defpackage.a44;
import defpackage.jq1;
import defpackage.mq1;
import defpackage.uq1;
import defpackage.x34;
import java.io.IOException;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
final class SqlTimeTypeAdapter extends b {
    public static final x34 b = new x34() { // from class: com.google.gson.internal.sql.SqlTimeTypeAdapter.1
        @Override // defpackage.x34
        public final b a(com.google.gson.a aVar, a44 a44Var) {
            if (a44Var.a == Time.class) {
                return new SqlTimeTypeAdapter(0);
            }
            return null;
        }
    };
    public final SimpleDateFormat a;

    private SqlTimeTypeAdapter() {
        this.a = new SimpleDateFormat("hh:mm:ss a");
    }

    @Override // com.google.gson.b
    public final Object b(jq1 jq1Var) throws IOException {
        Time time;
        if (jq1Var.f0() == 9) {
            jq1Var.b0();
            return null;
        }
        String strD0 = jq1Var.d0();
        synchronized (this) {
            TimeZone timeZone = this.a.getTimeZone();
            try {
                try {
                    time = new Time(this.a.parse(strD0).getTime());
                } catch (ParseException e) {
                    throw new mq1("Failed parsing '" + strD0 + "' as SQL Time; at path " + jq1Var.E(), e);
                }
            } finally {
                this.a.setTimeZone(timeZone);
            }
        }
        return time;
    }

    @Override // com.google.gson.b
    public final void c(uq1 uq1Var, Object obj) throws IOException {
        String str;
        Time time = (Time) obj;
        if (time == null) {
            uq1Var.u();
            return;
        }
        synchronized (this) {
            str = this.a.format((Date) time);
        }
        uq1Var.Z(str);
    }

    public /* synthetic */ SqlTimeTypeAdapter(int i) {
        this();
    }
}
