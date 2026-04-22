package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ix implements kc4 {
    public Object a = nx.p;
    public rz b;
    public final /* synthetic */ lx c;

    public ix(lx lxVar) {
        this.c = lxVar;
    }

    @Override // defpackage.kc4
    public final void a(cf3 cf3Var, int i) {
        rz rzVar = this.b;
        if (rzVar != null) {
            rzVar.a(cf3Var, i);
        }
    }

    public final Object b(ge0 ge0Var) {
        w10 w10VarO;
        Object obj = this.a;
        boolean z = true;
        if (obj == nx.p || obj == nx.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = lx.g;
            lx lxVar = this.c;
            w10 w10Var = (w10) atomicReferenceFieldUpdater.get(lxVar);
            while (true) {
                if (lxVar.v()) {
                    this.a = nx.l;
                    Throwable thP = lxVar.p();
                    if (thP != null) {
                        int i = hq3.a;
                        throw thP;
                    }
                    z = false;
                } else {
                    long andIncrement = lx.c.getAndIncrement(lxVar);
                    long j = nx.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (w10Var.c != j2) {
                        w10VarO = lxVar.o(j2, w10Var);
                        if (w10VarO == null) {
                            continue;
                        }
                    } else {
                        w10VarO = w10Var;
                    }
                    Object objD = lxVar.D(w10VarO, i2, andIncrement, null);
                    n9 n9Var = nx.m;
                    if (objD == n9Var) {
                        xw.p("unreachable");
                        return null;
                    }
                    n9 n9Var2 = nx.o;
                    if (objD == n9Var2) {
                        if (andIncrement < lxVar.s()) {
                            w10VarO.a();
                        }
                        w10Var = w10VarO;
                    } else {
                        if (objD == nx.n) {
                            lx lxVar2 = this.c;
                            rz rzVarR = jw.r(y25.t(ge0Var));
                            try {
                                this.b = rzVarR;
                                Object objD2 = lxVar2.D(w10VarO, i2, andIncrement, this);
                                if (objD2 == n9Var) {
                                    a(w10VarO, i2);
                                } else {
                                    if (objD2 == n9Var2) {
                                        if (andIncrement < lxVar2.s()) {
                                            w10VarO.a();
                                        }
                                        w10 w10Var2 = (w10) lx.g.get(lxVar2);
                                        while (true) {
                                            if (lxVar2.v()) {
                                                rz rzVar = this.b;
                                                rzVar.getClass();
                                                this.b = null;
                                                this.a = nx.l;
                                                Throwable thP2 = lxVar.p();
                                                if (thP2 == null) {
                                                    rzVar.resumeWith(Boolean.FALSE);
                                                } else {
                                                    rzVar.resumeWith(new i73(thP2));
                                                }
                                            } else {
                                                long andIncrement2 = lx.c.getAndIncrement(lxVar2);
                                                long j3 = nx.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (w10Var2.c != j4) {
                                                    w10 w10VarO2 = lxVar2.o(j4, w10Var2);
                                                    if (w10VarO2 != null) {
                                                        w10Var2 = w10VarO2;
                                                    }
                                                }
                                                Object objD3 = lxVar2.D(w10Var2, i3, andIncrement2, this);
                                                if (objD3 == nx.m) {
                                                    a(w10Var2, i3);
                                                    break;
                                                }
                                                if (objD3 == nx.o) {
                                                    if (andIncrement2 < lxVar2.s()) {
                                                        w10Var2.a();
                                                    }
                                                } else {
                                                    if (objD3 == nx.n) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    w10Var2.a();
                                                    this.a = objD3;
                                                    this.b = null;
                                                }
                                            }
                                        }
                                    } else {
                                        w10VarO.a();
                                        this.a = objD2;
                                        this.b = null;
                                    }
                                    rzVarR.k(Boolean.TRUE, null);
                                }
                                return rzVarR.s();
                            } catch (Throwable th) {
                                rzVarR.A();
                                throw th;
                            }
                        }
                        w10VarO.a();
                        this.a = objD;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }

    public final Object c() {
        Object obj = this.a;
        n9 n9Var = nx.p;
        if (obj == n9Var) {
            xw.p("`hasNext()` has not been invoked");
            return null;
        }
        this.a = n9Var;
        if (obj != nx.l) {
            return obj;
        }
        Throwable thQ = this.c.q();
        int i = hq3.a;
        throw thQ;
    }
}
