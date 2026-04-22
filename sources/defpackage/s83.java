package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s83 {
    public ce0 a;
    public Executor b;
    public di c;
    public co0 d;
    public kn1 e;
    public boolean g;
    public final ly2 f = new ly2(new vc(0, this, s83.class, "onClosed", "onClosed()V", 0, 3));
    public final ThreadLocal h = new ThreadLocal();
    public final LinkedHashMap i = new LinkedHashMap();
    public boolean j = true;

    public final void a() {
        if (this.g) {
            return;
        }
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            xw.p("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public final void b() {
        if (!m() || n()) {
            return;
        }
        ye0 ye0Var = (ye0) this.h.get();
        if ((ye0Var != null ? (q14) ye0Var.get(q14.b) : null) == null) {
            return;
        }
        xw.p("Cannot access database on a different coroutine context inherited from a suspending transaction.");
    }

    public final void c() {
        a();
        a();
        e81 e81VarY = j().y();
        if (!e81VarY.I()) {
            a74.B(new sq(i(), (ee0) null, 4));
        }
        if (e81VarY.a.isWriteAheadLoggingEnabled()) {
            e81VarY.c();
        } else {
            e81VarY.b();
        }
    }

    public List d(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(y32.L(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            u30 u30Var = (u30) entry.getKey();
            u30Var.getClass();
            Class clsA = u30Var.a();
            clsA.getClass();
            linkedHashMap2.put(clsA, entry.getValue());
        }
        return cw0.a;
    }

    public abstract kn1 e();

    public zu0 f() {
        throw new hg2(0);
    }

    public wu3 g(il0 il0Var) {
        il0Var.getClass();
        throw new hg2(0);
    }

    public final void h() {
        j().y().e();
        if (n()) {
            return;
        }
        kn1 kn1VarI = i();
        kn1VarI.b.i(kn1VarI.e, kn1VarI.f);
    }

    public final kn1 i() {
        kn1 kn1Var = this.e;
        if (kn1Var != null) {
            return kn1Var;
        }
        um1.w("internalTracker");
        throw null;
    }

    public final wu3 j() {
        co0 co0Var = this.d;
        if (co0Var == null) {
            um1.w("connectionManager");
            throw null;
        }
        wu3 wu3Var = (wu3) co0Var.g;
        if (wu3Var != null) {
            return wu3Var;
        }
        xw.p("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
        return null;
    }

    public Set k() {
        return l50.h0(new ArrayList(m50.E(gw0.a, 10)));
    }

    public LinkedHashMap l() {
        int iL = y32.L(m50.E(gw0.a, 10));
        if (iL < 16) {
            iL = 16;
        }
        return new LinkedHashMap(iL);
    }

    public final boolean m() {
        co0 co0Var = this.d;
        if (co0Var != null) {
            return ((wu3) co0Var.g) != null;
        }
        um1.w("connectionManager");
        throw null;
    }

    public final boolean n() {
        return p() && j().y().I();
    }

    public final void o(lb3 lb3Var) throws Exception {
        lb3Var.getClass();
        kn1 kn1VarI = i();
        n34 n34Var = kn1VarI.b;
        n34Var.getClass();
        rb3 rb3VarR = lb3Var.R("PRAGMA query_only");
        try {
            rb3VarR.N();
            boolean zT = rb3VarR.t();
            rj2.k(rb3VarR, null);
            if (!zT) {
                sg0.v(lb3Var, "PRAGMA temp_store = MEMORY");
                sg0.v(lb3Var, "PRAGMA recursive_triggers = 1");
                sg0.v(lb3Var, "DROP TABLE IF EXISTS room_table_modification_log");
                if (n34Var.a) {
                    sg0.v(lb3Var, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                } else {
                    sg0.v(lb3Var, is3.I("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", ""));
                }
                bh2 bh2Var = (bh2) n34Var.g;
                ReentrantLock reentrantLock = bh2Var.a;
                reentrantLock.lock();
                try {
                    bh2Var.d = true;
                } finally {
                    reentrantLock.unlock();
                }
            }
            synchronized (kn1VarI.g) {
            }
        } finally {
        }
    }

    public final boolean p() {
        co0 co0Var = this.d;
        if (co0Var == null) {
            um1.w("connectionManager");
            throw null;
        }
        e81 e81Var = (e81) co0Var.h;
        if (e81Var != null) {
            return e81Var.isOpen();
        }
        return false;
    }

    public final void q() {
        j().y().q();
    }
}
