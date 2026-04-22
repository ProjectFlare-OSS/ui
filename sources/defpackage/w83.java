package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w83 extends qn1 {
    public il0 d;
    public final List e;
    public final gj2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w83(il0 il0Var, gj2 gj2Var) {
        super(12);
        il0Var.getClass();
        this.e = il0Var.e;
        this.d = il0Var;
        this.f = gj2Var;
    }

    @Override // defpackage.qn1
    public final void o(e81 e81Var) {
    }

    @Override // defpackage.qn1
    public final void p(e81 e81Var) throws IOException {
        Cursor cursorP = e81Var.p(new v8("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'", 6));
        try {
            boolean z = false;
            if (cursorP.moveToFirst()) {
                if (cursorP.getInt(0) == 0) {
                    z = true;
                }
            }
            cursorP.close();
            gj2.r(e81Var);
            if (!z) {
                v83 v83VarT = gj2.t(e81Var);
                if (!v83VarT.a) {
                    m23.q(v83VarT.b, "Pre-packaged database has an invalid schema: ");
                    return;
                }
            }
            SQLiteDatabase sQLiteDatabase = e81Var.a;
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c103703e120ae8cc73c9248622f3cd1e')");
            List list = this.e;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((q83) it.next()).getClass();
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                t83.g(cursorP, th);
                throw th2;
            }
        }
    }

    @Override // defpackage.qn1
    public final void q(e81 e81Var, int i, int i2) throws Exception {
        v(e81Var, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    @Override // defpackage.qn1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s(defpackage.e81 r7) throws java.lang.Exception {
        /*
            r6 = this;
            android.database.sqlite.SQLiteDatabase r0 = r7.a
            v8 r1 = new v8
            java.lang.String r2 = "SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'"
            r3 = 6
            r1.<init>(r2, r3)
            android.database.Cursor r1 = r7.p(r1)
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L1d
            r4 = 0
            if (r2 == 0) goto L20
            int r2 = r1.getInt(r4)     // Catch: java.lang.Throwable -> L1d
            if (r2 == 0) goto L20
            r2 = 1
            goto L21
        L1d:
            r6 = move-exception
            goto Lae
        L20:
            r2 = r4
        L21:
            r1.close()
            r1 = 0
            if (r2 == 0) goto L64
            v8 r2 = new v8
            java.lang.String r5 = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"
            r2.<init>(r5, r3)
            android.database.Cursor r2 = r7.p(r2)
            boolean r3 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L3d
            if (r3 == 0) goto L3f
            java.lang.String r3 = r2.getString(r4)     // Catch: java.lang.Throwable -> L3d
            goto L40
        L3d:
            r6 = move-exception
            goto L5e
        L3f:
            r3 = r1
        L40:
            r2.close()
            java.lang.String r2 = "c103703e120ae8cc73c9248622f3cd1e"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L76
            java.lang.String r2 = "49f946663a8deb7054212b8adda248c6"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L54
            goto L76
        L54:
            java.lang.String r6 = "Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: c103703e120ae8cc73c9248622f3cd1e, found: "
            java.lang.String r6 = defpackage.s82.p(r6, r3)
            defpackage.xw.p(r6)
            return
        L5e:
            throw r6     // Catch: java.lang.Throwable -> L5f
        L5f:
            r7 = move-exception
            defpackage.t83.g(r2, r6)
            throw r7
        L64:
            v83 r2 = defpackage.gj2.t(r7)
            boolean r3 = r2.a
            if (r3 == 0) goto La6
            java.lang.String r2 = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"
            r0.execSQL(r2)
            java.lang.String r2 = "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c103703e120ae8cc73c9248622f3cd1e')"
            r0.execSQL(r2)
        L76:
            gj2 r2 = r6.f
            java.lang.Object r2 = r2.a
            androidx.work.impl.WorkDatabase_Impl r2 = (androidx.work.impl.WorkDatabase_Impl) r2
            java.lang.String r3 = "PRAGMA foreign_keys = ON"
            r0.execSQL(r3)
            uu3 r0 = new uu3
            r0.<init>(r7)
            r2.o(r0)
            java.util.List r0 = r6.e
            if (r0 == 0) goto La3
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L93:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto La3
            java.lang.Object r2 = r0.next()
            q83 r2 = (defpackage.q83) r2
            r2.a(r7)
            goto L93
        La3:
            r6.d = r1
            return
        La6:
            java.lang.String r6 = "Pre-packaged database has an invalid schema: "
            java.lang.String r7 = r2.b
            defpackage.m23.q(r7, r6)
            return
        Lae:
            throw r6     // Catch: java.lang.Throwable -> Laf
        Laf:
            r7 = move-exception
            defpackage.t83.g(r1, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w83.s(e81):void");
    }

    @Override // defpackage.qn1
    public final void v(e81 e81Var, int i, int i2) throws Exception {
        SQLiteDatabase sQLiteDatabase = e81Var.a;
        il0 il0Var = this.d;
        if (il0Var != null) {
            s42 s42Var = il0Var.d;
            s42Var.getClass();
            List<q92> listM = jg0.m(s42Var, i, i2);
            if (listM != null) {
                w22.l(new uu3(e81Var));
                for (q92 q92Var : listM) {
                    q92Var.getClass();
                    q92Var.a(e81Var);
                }
                v83 v83VarT = gj2.t(e81Var);
                if (!v83VarT.a) {
                    m23.q(v83VarT.b, "Migration didn't properly handle: ");
                    return;
                } else {
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                    sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c103703e120ae8cc73c9248622f3cd1e')");
                    return;
                }
            }
        }
        il0 il0Var2 = this.d;
        if (il0Var2 == null || jg0.r(il0Var2, i, i2)) {
            throw new IllegalStateException("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        if (il0Var2.s) {
            Cursor cursorP = e81Var.p(new v8("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'", 6));
            try {
                mx1 mx1VarI = ei4.i();
                while (cursorP.moveToNext()) {
                    String string = cursorP.getString(0);
                    string.getClass();
                    if (!is3.K(string, "sqlite_", false) && !string.equals("android_metadata")) {
                        mx1VarI.add(new gm2(string, Boolean.valueOf(um1.d(cursorP.getString(1), "view"))));
                    }
                }
                mx1 mx1VarF = ei4.f(mx1VarI);
                cursorP.close();
                ListIterator listIterator = mx1VarF.listIterator(0);
                while (true) {
                    ff1 ff1Var = (ff1) listIterator;
                    if (!ff1Var.hasNext()) {
                        break;
                    }
                    gm2 gm2Var = (gm2) ff1Var.next();
                    String str = (String) gm2Var.a;
                    if (((Boolean) gm2Var.b).booleanValue()) {
                        sQLiteDatabase.execSQL("DROP VIEW IF EXISTS " + str);
                    } else {
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
                    }
                }
            } finally {
            }
        } else {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `Dependency`");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkSpec`");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkTag`");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `SystemIdInfo`");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkName`");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkProgress`");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `Preference`");
        }
        List list = this.e;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((q83) it.next()).getClass();
            }
        }
        gj2.r(e81Var);
    }
}
