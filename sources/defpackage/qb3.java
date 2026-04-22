package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qb3 implements Closeable {
    public static final kw0 f = new kw0("proto");
    public final pd3 a;
    public final j40 b;
    public final j40 c;
    public final go d;
    public final zy2 e;

    public qb3(j40 j40Var, j40 j40Var2, go goVar, pd3 pd3Var, zy2 zy2Var) {
        this.a = pd3Var;
        this.b = j40Var;
        this.c = j40Var2;
        this.d = goVar;
        this.e = zy2Var;
    }

    public static Long c(SQLiteDatabase sQLiteDatabase, cp cpVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(cpVar.a, String.valueOf(fx2.a(cpVar.c))));
        byte[] bArr = cpVar.b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    public static String p(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((so) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object q(Cursor cursor, ob3 ob3Var) {
        try {
            return ob3Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase b() {
        pd3 pd3Var = this.a;
        Objects.requireNonNull(pd3Var);
        j40 j40Var = this.c;
        long jB = j40Var.b();
        while (true) {
            try {
                return pd3Var.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (j40Var.b() >= ((long) this.d.c) + jB) {
                    throw new yv3("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    public final Object d(ob3 ob3Var) {
        SQLiteDatabase sQLiteDatabaseB = b();
        sQLiteDatabaseB.beginTransaction();
        try {
            Object objApply = ob3Var.apply(sQLiteDatabaseB);
            sQLiteDatabaseB.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseB.endTransaction();
        }
    }

    public final ArrayList e(SQLiteDatabase sQLiteDatabase, cp cpVar, int i) {
        ArrayList arrayList = new ArrayList();
        Long lC = c(sQLiteDatabase, cpVar);
        if (lC == null) {
            return arrayList;
        }
        q(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{lC.toString()}, null, null, null, String.valueOf(i)), new j(this, arrayList, cpVar, 14));
        return arrayList;
    }

    public final void h(long j, a02 a02Var, String str) {
        d(new ua0(j, str, a02Var));
    }

    public final Object n(zv3 zv3Var) {
        SQLiteDatabase sQLiteDatabaseB = b();
        j40 j40Var = this.c;
        long jB = j40Var.b();
        while (true) {
            try {
                sQLiteDatabaseB.beginTransaction();
                try {
                    Object objC = zv3Var.c();
                    sQLiteDatabaseB.setTransactionSuccessful();
                    return objC;
                } finally {
                    sQLiteDatabaseB.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (j40Var.b() >= ((long) this.d.c) + jB) {
                    throw new yv3("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
