package ads_mobile_sdk;

import defpackage.cw0;
import defpackage.ei4;
import defpackage.fs4;
import defpackage.gm4;
import defpackage.i04;
import defpackage.jq4;
import defpackage.mk5;
import defpackage.mr4;
import defpackage.sr4;
import defpackage.wq4;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k42 implements fs4 {
    public final h1 a;
    public final mr4 b;
    public final qs c;
    public final defpackage.kf0 d;
    public final kk2 e;
    public final Object f;
    public final wq4 g;
    public boolean h;
    public boolean i;
    public defpackage.ep1 j;

    public k42(h1 h1Var, mr4 mr4Var, qs qsVar, defpackage.kf0 kf0Var, kk2 kk2Var) {
        h1Var.getClass();
        mr4Var.getClass();
        qsVar.getClass();
        kf0Var.getClass();
        kk2Var.getClass();
        this.a = h1Var;
        this.b = mr4Var;
        this.c = qsVar;
        this.d = kf0Var;
        this.e = kk2Var;
        this.f = new Object();
        wq4 wq4VarO = n42.o();
        wq4VarO.getClass();
        this.g = wq4VarO;
    }

    public static final void a(k42 k42Var) {
        synchronized (k42Var.f) {
            if (k42Var.i) {
                return;
            }
            kk2 kk2Var = k42Var.e;
            iq0 iq0Var = iq0.CUI_NAME_POST_CLICK_LIFECYCLE_MONITORING;
            cw0 cw0Var = cw0.a;
            e33 e33Var = new e33(new qd2(), new e91(), new eg2(), new o6());
            if (c33.b().a == null) {
                o82 o82VarA = kk2.a(kk2Var, iq0Var, cw0Var, e33Var);
                try {
                    k42Var.i = true;
                    c33.a().e().H = (n42) k42Var.g.a();
                    c33.a().a.b.b = k42Var.c.h;
                    defpackage.t83.g(o82VarA, null);
                } catch (Throwable th) {
                    try {
                        o82VarA.b(th);
                        if (th instanceof gm4) {
                            throw th;
                        }
                        o82VarA.a(th);
                        if (th instanceof i04) {
                            throw new xq0(th);
                        }
                        if (th instanceof CancellationException) {
                            throw new vo0(th);
                        }
                        if (!(th instanceof tp0)) {
                            throw new bp0(th);
                        }
                        throw th;
                    } finally {
                    }
                }
            } else {
                p23 p23VarA = c33.a(iq0Var, cw0Var, true);
                try {
                    k42Var.i = true;
                    c33.a().e().H = (n42) k42Var.g.a();
                    c33.a().a.b.b = k42Var.c.h;
                    defpackage.t83.g(p23VarA, null);
                } catch (Throwable th2) {
                    try {
                        p23VarA.b(th2);
                        if (th2 instanceof gm4) {
                            throw th2;
                        }
                        p23VarA.a(th2);
                        if (th2 instanceof i04) {
                            throw new xq0(th2);
                        }
                        if (th2 instanceof CancellationException) {
                            throw new vo0(th2);
                        }
                        if (!(th2 instanceof tp0)) {
                            throw new bp0(th2);
                        }
                        throw th2;
                    } finally {
                    }
                }
            }
        }
    }

    @Override // defpackage.fs4
    public final void b() {
        a(mc.ON_START);
    }

    @Override // defpackage.fs4
    public final void c() {
        a(mc.ON_USER_LEAVE_HINT);
    }

    @Override // defpackage.fs4
    public final void d() {
        a(mc.ON_RESTART);
    }

    @Override // defpackage.fs4
    public final void e() {
        a(mc.ON_CREATE);
    }

    public final void f() {
        synchronized (this.f) {
            if (defpackage.es0.c(this.a.y0, 0L) > 0 && !this.h && !this.i) {
                wq4 wq4Var = this.g;
                this.b.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                wq4Var.b();
                ((n42) wq4Var.b).clickTimestampMs_ = jCurrentTimeMillis;
                this.h = true;
                defpackage.kf0 kf0Var = this.d;
                j42 j42Var = new j42(this, null);
                defpackage.zv0 zv0Var = defpackage.zv0.a;
                kf0Var.getClass();
                this.j = mk5.T(kf0Var, zv0Var, new q33(j42Var, null), 2);
            }
        }
    }

    @Override // defpackage.fs4
    public final void onDestroy() {
        a(mc.ON_DESTROY);
    }

    @Override // defpackage.fs4
    public final void onPause() {
        a(mc.ON_PAUSE);
    }

    @Override // defpackage.fs4
    public final void onResume() {
        a(mc.ON_RESUME);
    }

    public final void a(mc mcVar) {
        synchronized (this.f) {
            try {
                if (!this.i && this.h) {
                    wq4 wq4Var = this.g;
                    jq4 jq4VarO = nc.o();
                    jq4VarO.getClass();
                    mcVar.getClass();
                    jq4VarO.b();
                    nc ncVar = (nc) jq4VarO.b;
                    ncVar.getClass();
                    ncVar.eventType_ = mcVar.getNumber();
                    this.b.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    jq4VarO.b();
                    ((nc) jq4VarO.b).timestampMs_ = jCurrentTimeMillis;
                    ro0 ro0VarA = jq4VarO.a();
                    ro0VarA.getClass();
                    nc ncVar2 = (nc) ro0VarA;
                    wq4Var.b();
                    n42 n42Var = (n42) wq4Var.b;
                    n42Var.getClass();
                    sr4 sr4Var = n42Var.androidLifecycleEvents_;
                    if (!((j) sr4Var).a) {
                        n42Var.androidLifecycleEvents_ = ei4.c(sr4Var);
                    }
                    n42Var.androidLifecycleEvents_.add(ncVar2);
                    if (mcVar == mc.ON_DESTROY) {
                        defpackage.ep1 ep1Var = this.j;
                        if (ep1Var != null) {
                            ep1Var.c(null);
                        }
                        defpackage.kf0 kf0Var = this.d;
                        i42 i42Var = new i42(this, null);
                        defpackage.zv0 zv0Var = defpackage.zv0.a;
                        kf0Var.getClass();
                        mk5.T(kf0Var, zv0Var, new q33(i42Var, null), 2);
                    }
                }
            } finally {
            }
        }
    }

    @Override // defpackage.fs4
    public final void a() {
        a(mc.ON_STOP);
    }
}
