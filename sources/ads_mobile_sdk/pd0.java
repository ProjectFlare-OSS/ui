package ads_mobile_sdk;

import android.os.Bundle;
import defpackage.cw0;
import defpackage.gm4;
import defpackage.i04;
import defpackage.kd2;
import defpackage.lt4;
import defpackage.m81;
import defpackage.mk5;
import defpackage.nq4;
import defpackage.qm1;
import defpackage.qw4;
import defpackage.sj4;
import defpackage.wx4;
import defpackage.xi2;
import defpackage.y44;
import defpackage.y73;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pd0 implements lt4, nq4, qw4 {
    public final defpackage.kf0 a;
    public final e33 b;
    public final kk2 c;
    public defpackage.d6 d;
    public defpackage.zh2 e;
    public defpackage.wh2 f;
    public qm1 h;
    public defpackage.a83 i;
    public kd2 k;
    public xi2 m;
    public final ArrayBlockingQueue p;
    public final AtomicBoolean q;

    public pd0(defpackage.kf0 kf0Var, cm0 cm0Var, e33 e33Var, kk2 kk2Var) {
        kf0Var.getClass();
        cm0Var.getClass();
        e33Var.getClass();
        kk2Var.getClass();
        this.a = kf0Var;
        this.b = e33Var;
        this.c = kk2Var;
        this.p = new ArrayBlockingQueue(cm0Var.k());
        this.q = new AtomicBoolean(true);
    }

    @Override // defpackage.lt4
    public final y44 a(String str, String str2, defpackage.ee0 ee0Var) {
        boolean z = this.q.get();
        y44 y44Var = y44.a;
        if (!z) {
            sj4 sj4Var = dr0.f;
            mk5.T(wx4.e(defpackage.cg2.b.plus(ee0Var.getContext()).minusKey(l33.b).minusKey(defpackage.tx.q).minusKey(defpackage.tx.y)), null, new ld0(null, this, str, str2), 3);
            return y44Var;
        }
        if (this.p.offer(new defpackage.gm2(str, str2))) {
            return y44Var;
        }
        fp0.b("The queue for app events is full, dropping the new event.", null);
        kk2 kk2Var = this.c;
        iq0 iq0Var = iq0.CUI_NAME_UNKNOWN;
        e33 e33Var = this.b;
        p23 p23VarC = c33.c();
        cw0 cw0Var = cw0.a;
        if (p23VarC == null) {
            o82 o82VarA = kk2.a(kk2Var, iq0Var, cw0Var, e33Var);
            try {
                r33.a("App events queue overflow. name: " + str + ", data: " + str2, null, 6);
                defpackage.t83.g(o82VarA, null);
                return y44Var;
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
                    if (th instanceof tp0) {
                        throw th;
                    }
                    throw new bp0(th);
                } finally {
                }
            }
        } else {
            p23 p23VarA = c33.a(iq0Var, cw0Var, true);
            try {
                r33.a("App events queue overflow. name: " + str + ", data: " + str2, null, 6);
                defpackage.t83.g(p23VarA, null);
                return y44Var;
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
                    if (th2 instanceof tp0) {
                        throw th2;
                    }
                    throw new bp0(th2);
                } finally {
                }
            }
        }
    }

    public final defpackage.ni2 b() {
        synchronized (this) {
        }
        return null;
    }

    @Override // defpackage.lt4
    public final y44 e(defpackage.ee0 ee0Var) {
        sj4 sj4Var = dr0.f;
        mk5.T(wx4.e(defpackage.cg2.b.plus(ee0Var.getContext()).minusKey(l33.b).minusKey(defpackage.tx.q).minusKey(defpackage.tx.y)), null, new kd0(this, null), 3);
        return y44.a;
    }

    @Override // defpackage.lt4
    public final y44 g(defpackage.ee0 ee0Var) {
        sj4 sj4Var = dr0.f;
        mk5.T(wx4.e(defpackage.cg2.b.plus(ee0Var.getContext()).minusKey(l33.b).minusKey(defpackage.tx.q).minusKey(defpackage.tx.y)), null, new dd0(this, null), 3);
        return y44.a;
    }

    @Override // defpackage.lt4
    public final Object n(defpackage.ee0 ee0Var) {
        sj4 sj4Var = dr0.f;
        mk5.T(wx4.e(defpackage.cg2.b.plus(ee0Var.getContext()).minusKey(l33.b).minusKey(defpackage.tx.q).minusKey(defpackage.tx.y)), null, new cd0(this, null), 3);
        return y44.a;
    }

    @Override // defpackage.lt4
    public final y44 o(defpackage.ee0 ee0Var) {
        sj4 sj4Var = dr0.f;
        mk5.T(wx4.e(defpackage.cg2.b.plus(ee0Var.getContext()).minusKey(l33.b).minusKey(defpackage.tx.q).minusKey(defpackage.tx.y)), null, new jd0(this, null), 3);
        return y44.a;
    }

    @Override // defpackage.lt4
    public final Object q(defpackage.ee0 ee0Var) {
        sj4 sj4Var = dr0.f;
        mk5.T(wx4.e(defpackage.cg2.b.plus(ee0Var.getContext()).minusKey(l33.b).minusKey(defpackage.tx.q).minusKey(defpackage.tx.y)), null, new fd0(this, null), 3);
        return y44.a;
    }

    public final defpackage.d6 a() {
        defpackage.d6 d6Var;
        synchronized (this) {
            d6Var = this.d;
        }
        return d6Var;
    }

    public final void a(defpackage.d6 d6Var) {
        synchronized (this) {
            this.d = d6Var;
        }
    }

    public final void a(defpackage.jq jqVar) {
        synchronized (this) {
            a((defpackage.d6) jqVar);
            a((defpackage.zh2) jqVar);
        }
    }

    public final void a(defpackage.wh2 wh2Var) {
        synchronized (this) {
            this.f = wh2Var;
        }
    }

    public final void a(defpackage.zh2 zh2Var) {
        synchronized (this) {
            this.e = zh2Var;
        }
        defpackage.kf0 kf0Var = this.a;
        md0 md0Var = new md0(this, null);
        defpackage.zv0 zv0Var = defpackage.zv0.a;
        kf0Var.getClass();
        mk5.T(kf0Var, zv0Var, new q33(md0Var, null), 2);
    }

    @Override // defpackage.lt4
    public final y44 a(String str, defpackage.ee0 ee0Var) {
        sj4 sj4Var = dr0.f;
        mk5.T(wx4.e(defpackage.cg2.b.plus(ee0Var.getContext()).minusKey(l33.b).minusKey(defpackage.tx.q).minusKey(defpackage.tx.y)), null, new nd0(null, this, str), 3);
        return y44.a;
    }

    @Override // defpackage.lt4
    public final Object a(m81 m81Var, defpackage.ee0 ee0Var) {
        sj4 sj4Var = dr0.f;
        mk5.T(wx4.e(defpackage.cg2.b.plus(ee0Var.getContext()).minusKey(l33.b).minusKey(defpackage.tx.q).minusKey(defpackage.tx.y)), null, new ed0(null, this, m81Var), 3);
        return y44.a;
    }

    @Override // defpackage.lt4
    public final y44 a(defpackage.q6 q6Var, defpackage.ee0 ee0Var) {
        sj4 sj4Var = dr0.f;
        mk5.T(wx4.e(defpackage.cg2.b.plus(ee0Var.getContext()).minusKey(l33.b).minusKey(defpackage.tx.q).minusKey(defpackage.tx.y)), null, new id0(null, this, q6Var), 3);
        return y44.a;
    }

    @Override // defpackage.nq4
    public final y44 a(y73 y73Var, defpackage.ee0 ee0Var) {
        sj4 sj4Var = dr0.f;
        mk5.T(wx4.e(defpackage.cg2.b.plus(ee0Var.getContext()).minusKey(l33.b).minusKey(defpackage.tx.q).minusKey(defpackage.tx.y)), null, new od0(null, this, y73Var), 3);
        return y44.a;
    }

    @Override // defpackage.qw4
    public final Object a(Bundle bundle, defpackage.ee0 ee0Var) {
        Object objU = wx4.u(new hd0(this, null), ee0Var);
        return objU == defpackage.lf0.a ? objU : y44.a;
    }
}
