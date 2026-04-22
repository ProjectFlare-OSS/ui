package com.google.gson.internal.sql;

import com.google.gson.b;
import defpackage.a44;
import defpackage.jq1;
import defpackage.uq1;
import defpackage.x34;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
class SqlTimestampTypeAdapter extends b {
    public static final x34 b = new x34() { // from class: com.google.gson.internal.sql.SqlTimestampTypeAdapter.1
        @Override // defpackage.x34
        public final b a(com.google.gson.a aVar, a44 a44Var) {
            if (a44Var.a == Timestamp.class) {
                return new SqlTimestampTypeAdapter(aVar.e(new a44(Date.class)));
            }
            return null;
        }
    };
    public final b a;

    public SqlTimestampTypeAdapter(b bVar) {
        this.a = bVar;
    }

    @Override // com.google.gson.b
    public final Object b(jq1 jq1Var) {
        Date date = (Date) this.a.b(jq1Var);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // com.google.gson.b
    public final void c(uq1 uq1Var, Object obj) {
        this.a.c(uq1Var, (Timestamp) obj);
    }
}
