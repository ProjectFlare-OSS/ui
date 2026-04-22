package ads_mobile_sdk;

import defpackage.as4;
import defpackage.pk4;
import defpackage.sp3;
import java.io.Closeable;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p23 implements Closeable {
    public e33 a;
    public final p23 b;
    public final long c;
    public final AtomicBoolean d;
    public final AtomicLong e;
    public final AtomicLong f;

    public p23(iq0 iq0Var, e33 e33Var, UUID uuid, p23 p23Var, long j, boolean z) {
        iq0Var.getClass();
        e33Var.getClass();
        uuid.getClass();
        this.a = e33Var;
        this.b = p23Var;
        this.c = j;
        this.d = new AtomicBoolean(false);
        this.e = new AtomicLong();
        this.f = new AtomicLong();
        sp3 sp3Var = fp0.a;
        fp0.b("Trace " + iq0Var.name() + " started.", null);
    }

    public abstract p23 a(iq0 iq0Var, List list, boolean z);

    public void a() {
        if (this.d.getAndSet(true)) {
            q23.a("This trace " + e().c.name() + " has already finished, can't finish again");
            return;
        }
        h32 h32VarE = e();
        int i = defpackage.es0.d;
        long j = this.e.get();
        defpackage.gs0 gs0Var = defpackage.gs0.MILLISECONDS;
        h32VarE.b(as4.H(j, gs0Var));
        e().a(as4.H(this.f.get(), gs0Var));
        p23 p23Var = this.b;
        if (p23Var != null) {
            p23Var.f.addAndGet(defpackage.es0.e(defpackage.es0.h(e().b(), e().a())));
        }
        h();
        h32 h32VarE2 = e();
        e33 e33Var = this.a;
        h32VarE2.getClass();
        e33Var.getClass();
        String str = h32VarE2.m ? "successfully" : "unsuccessfully";
        sp3 sp3Var = fp0.a;
        String strName = h32VarE2.c.name();
        long jE = defpackage.es0.e(h32VarE2.c());
        StringBuilder sbT = pk4.t("Trace ", strName, " completed ", str, " in ");
        sbT.append(jE);
        sbT.append("ms.");
        fp0.b(sbT.toString(), null);
    }

    public final void b(Throwable th) {
        th.getClass();
        if (!this.d.get()) {
            e().m = false;
            e().n = th;
            return;
        }
        q23.a("This trace " + e().c.name() + " has already finished, can't set exception");
    }

    public final int c() {
        return e().a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        c33.a(this);
    }

    public final p23 d() {
        return this.b;
    }

    public abstract h32 e();

    public final long f() {
        return this.c;
    }

    public final e33 g() {
        return this.a;
    }

    public abstract void h();

    public final AtomicBoolean b() {
        return this.d;
    }

    public final void a(Throwable th) {
        th.getClass();
        if (this.d.get()) {
            q23.a("This trace " + e().c.name() + " has already finished, can't set causing exception");
            return;
        }
        e().m = false;
        e().o = th;
    }

    public final void a(e33 e33Var) {
        e33Var.getClass();
        this.a = e33Var;
    }
}
