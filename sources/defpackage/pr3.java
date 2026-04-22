package defpackage;

import androidx.work.impl.WorkDatabase;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pr3 implements Runnable {
    public static final String d = g02.g("StopWorkRunnable");
    public final ig4 a;
    public final String b;
    public final boolean c;

    public pr3(ig4 ig4Var, String str, boolean z) {
        this.a = ig4Var;
        this.b = str;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zContainsKey;
        boolean zJ;
        ig4 ig4Var = this.a;
        WorkDatabase workDatabase = ig4Var.c;
        qx2 qx2Var = ig4Var.f;
        l35 l35VarW = workDatabase.w();
        workDatabase.c();
        try {
            String str = this.b;
            synchronized (qx2Var.k) {
                zContainsKey = qx2Var.f.containsKey(str);
            }
            if (this.c) {
                zJ = this.a.f.i(this.b);
            } else {
                if (!zContainsKey && l35VarW.i(this.b) == 2) {
                    l35VarW.s(1, this.b);
                }
                zJ = this.a.f.j(this.b);
            }
            g02.e().b(d, "StopWorkRunnable for " + this.b + "; Processor.stopWork = " + zJ, new Throwable[0]);
            workDatabase.q();
            workDatabase.h();
        } catch (Throwable th) {
            workDatabase.h();
            throw th;
        }
    }
}
