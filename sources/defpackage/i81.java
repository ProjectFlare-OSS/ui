package defpackage;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i81 extends SQLiteOpenHelper {
    public static final /* synthetic */ int g = 0;
    public final Context a;
    public final b93 b;
    public final qn1 c;
    public boolean d;
    public final ox2 e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i81(Context context, String str, final b93 b93Var, final qn1 qn1Var) {
        String string;
        super(context, str, null, qn1Var.a, new DatabaseErrorHandler() { // from class: f81
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                int i = i81.g;
                sQLiteDatabase.getClass();
                b93 b93Var2 = b93Var;
                e81 e81Var = (e81) b93Var2.b;
                if (e81Var == null || !e81Var.a.equals(sQLiteDatabase)) {
                    e81Var = new e81(sQLiteDatabase);
                    b93Var2.b = e81Var;
                }
                SQLiteDatabase sQLiteDatabase2 = e81Var.a;
                qn1Var.getClass();
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + e81Var + ".path");
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        qn1.e(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> attachedDbs = null;
                try {
                    try {
                        attachedDbs = sQLiteDatabase2.getAttachedDbs();
                    } finally {
                        if (attachedDbs != null) {
                            Iterator<T> it = attachedDbs.iterator();
                            while (it.hasNext()) {
                                Object obj = ((Pair) it.next()).second;
                                obj.getClass();
                                qn1.e((String) obj);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                qn1.e(path2);
                            }
                        }
                    }
                } catch (SQLiteException unused) {
                }
                try {
                    e81Var.close();
                } catch (IOException unused2) {
                }
                if (attachedDbs != null) {
                    return;
                }
            }
        });
        context.getClass();
        qn1Var.getClass();
        this.a = context;
        this.b = b93Var;
        this.c = qn1Var;
        if (str == null) {
            string = UUID.randomUUID().toString();
            string.getClass();
        } else {
            string = str;
        }
        this.e = new ox2(string, context.getCacheDir(), false);
    }

    public final e81 b(boolean z) {
        ox2 ox2Var = this.e;
        try {
            ox2Var.a((this.f || getDatabaseName() == null) ? false : true);
            this.d = false;
            SQLiteDatabase sQLiteDatabaseD = d(z);
            if (!this.d) {
                e81 e81VarC = c(sQLiteDatabaseD);
                ox2Var.b();
                return e81VarC;
            }
            close();
            e81 e81VarB = b(z);
            ox2Var.b();
            return e81VarB;
        } catch (Throwable th) {
            ox2Var.b();
            throw th;
        }
    }

    public final e81 c(SQLiteDatabase sQLiteDatabase) {
        b93 b93Var = this.b;
        b93Var.getClass();
        e81 e81Var = (e81) b93Var.b;
        if (e81Var != null && e81Var.a.equals(sQLiteDatabase)) {
            return e81Var;
        }
        e81 e81Var2 = new e81(sQLiteDatabase);
        b93Var.b = e81Var2;
        return e81Var2;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        ox2 ox2Var = this.e;
        try {
            ox2Var.a(ox2Var.a);
            super.close();
            this.b.b = null;
            this.f = false;
        } finally {
            ox2Var.b();
        }
    }

    public final SQLiteDatabase d(boolean z) throws Throwable {
        SQLiteDatabase readableDatabase;
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z2 = this.f;
        if (databaseName != null && !z2 && (parentFile = this.a.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            if (z) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                writableDatabase.getClass();
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase2 = getReadableDatabase();
            readableDatabase2.getClass();
            return readableDatabase2;
        } catch (Throwable unused) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                if (z) {
                    readableDatabase = getWritableDatabase();
                    readableDatabase.getClass();
                } else {
                    readableDatabase = getReadableDatabase();
                    readableDatabase.getClass();
                }
                return readableDatabase;
            } catch (Throwable th) {
                th = th;
                if (th instanceof g81) {
                    g81 g81Var = (g81) th;
                    int iOrdinal = g81Var.a.ordinal();
                    th = g81Var.b;
                    if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                        throw th;
                    }
                    if (iOrdinal != 4) {
                        ki4.a();
                        return null;
                    }
                    if (!(th instanceof SQLiteException)) {
                        throw th;
                    }
                }
                throw th;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        boolean z = this.d;
        qn1 qn1Var = this.c;
        if (!z && qn1Var.a != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            qn1Var.o(c(sQLiteDatabase));
        } catch (Throwable th) {
            throw new g81(h81.a, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        try {
            this.c.p(c(sQLiteDatabase));
        } catch (Throwable th) {
            throw new g81(h81.b, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.d = true;
        try {
            this.c.q(c(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new g81(h81.d, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        if (!this.d) {
            try {
                this.c.s(c(sQLiteDatabase));
            } catch (Throwable th) {
                throw new g81(h81.e, th);
            }
        }
        this.f = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.d = true;
        try {
            this.c.v(c(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new g81(h81.c, th);
        }
    }
}
