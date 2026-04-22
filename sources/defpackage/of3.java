package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class of3 {
    public final w92 a;
    public final boolean b;
    public final du1 c;
    public final kf3 d;
    public boolean e;
    public of3 f;
    public final int g;

    public of3(w92 w92Var, boolean z, du1 du1Var, kf3 kf3Var) {
        this.a = w92Var;
        this.b = z;
        this.c = du1Var;
        this.d = kf3Var;
        this.g = du1Var.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [w92] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [w92] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [wc2] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [wc2] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    public final f23 a(yf2 yf2Var) {
        ?? G;
        of3 of3VarL = l();
        if (of3VarL == null) {
            return f23.e;
        }
        w92 w92Var = (w92) of3VarL.c.F.g;
        if ((w92Var.e & 8) != 0) {
            loop0: while (w92Var != null) {
                if ((w92Var.d & 8) != 0) {
                    G = w92Var;
                    ?? wc2Var = 0;
                    while (G != 0) {
                        if (G instanceof mf3) {
                            if (((mf3) G).a()) {
                                break loop0;
                            }
                        } else if ((G.d & 8) != 0 && (G instanceof hn0)) {
                            int i = 0;
                            w92 w92Var2 = null;
                            G = G;
                            wc2Var = wc2Var;
                            while (w92Var2 != null) {
                                if ((w92Var2.d & 8) != 0) {
                                    i++;
                                    wc2Var = wc2Var;
                                    if (i == 1) {
                                        G = w92Var2;
                                    } else {
                                        if (wc2Var == 0) {
                                            wc2Var = new wc2(new w92[16]);
                                        }
                                        if (G != 0) {
                                            wc2Var.b(G);
                                            G = 0;
                                        }
                                        wc2Var.b(w92Var2);
                                    }
                                }
                                w92Var2 = w92Var2.g;
                                G = G;
                                wc2Var = wc2Var;
                            }
                            if (i == 1) {
                            }
                        }
                        G = jg0.g(wc2Var);
                    }
                }
                if ((w92Var.e & 8) == 0) {
                    break;
                }
                w92Var = w92Var.g;
            }
            G = 0;
        } else {
            G = 0;
        }
        mf3 mf3Var = (mf3) G;
        yf2 yf2VarV = mf3Var != null ? jg0.v(mf3Var, 8) : null;
        return yf2VarV == null ? of3VarL.a(yf2Var) : yf2VarV.H(yf2Var, true);
    }

    public final of3 b(i83 i83Var, q81 q81Var) {
        kf3 kf3Var = new kf3();
        kf3Var.c = false;
        kf3Var.d = false;
        q81Var.invoke(kf3Var);
        of3 of3Var = new of3(new nf3(q81Var), false, new du1(this.g + (i83Var != null ? 1000000000 : 2000000000), true), kf3Var);
        of3Var.e = true;
        of3Var.f = this;
        return of3Var;
    }

    public final void c(du1 du1Var, ArrayList arrayList) {
        wc2 wc2VarT = du1Var.t();
        Object[] objArr = wc2VarT.a;
        int i = wc2VarT.c;
        for (int i2 = 0; i2 < i; i2++) {
            du1 du1Var2 = (du1) objArr[i2];
            if (du1Var2.C() && !du1Var2.N) {
                if (du1Var2.F.f(8)) {
                    arrayList.add(yi1.a(du1Var2, this.b));
                } else {
                    c(du1Var2, arrayList);
                }
            }
        }
    }

    public final yf2 d() {
        if (!this.e) {
            mf3 mf3VarF = f();
            return mf3VarF != null ? jg0.v(mf3VarF, 8) : (rk1) this.c.F.d;
        }
        of3 of3VarL = l();
        if (of3VarL != null) {
            return of3VarL.d();
        }
        return null;
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2) {
        p(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            of3 of3Var = (of3) arrayList.get(size2);
            if (of3Var.n()) {
                arrayList2.add(of3Var);
            } else if (!of3Var.d.d) {
                of3Var.e(arrayList, arrayList2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [w92] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [w92] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [w92] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [w92] */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v3, types: [wc2] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [wc2] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [wc2] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [wc2] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    public final mf3 f() {
        ?? G;
        boolean z = this.d.c;
        ?? r4 = 0;
        r4 = 0;
        r4 = 0;
        r4 = 0;
        du1 du1Var = this.c;
        if (z) {
            w92 w92Var = (w92) du1Var.F.g;
            if ((w92Var.e & 8) != 0) {
                G = 0;
                while (w92Var != null) {
                    if ((w92Var.d & 8) != 0) {
                        ?? G2 = w92Var;
                        ?? wc2Var = 0;
                        while (G2 != 0) {
                            if (G2 instanceof mf3) {
                                mf3 mf3Var = (mf3) G2;
                                if (mf3Var.a()) {
                                    if (mf3Var.O()) {
                                        return mf3Var;
                                    }
                                    if (G == 0) {
                                        G = mf3Var;
                                    }
                                }
                            } else if ((G2.d & 8) != 0 && (G2 instanceof hn0)) {
                                int i = 0;
                                w92 w92Var2 = null;
                                G2 = G2;
                                wc2Var = wc2Var;
                                while (w92Var2 != null) {
                                    if ((w92Var2.d & 8) != 0) {
                                        i++;
                                        wc2Var = wc2Var;
                                        if (i == 1) {
                                            G2 = w92Var2;
                                        } else {
                                            if (wc2Var == 0) {
                                                wc2Var = new wc2(new w92[16]);
                                            }
                                            if (G2 != 0) {
                                                wc2Var.b(G2);
                                                G2 = 0;
                                            }
                                            wc2Var.b(w92Var2);
                                        }
                                    }
                                    w92Var2 = w92Var2.g;
                                    G2 = G2;
                                    wc2Var = wc2Var;
                                }
                                if (i == 1) {
                                }
                            }
                            G2 = jg0.g(wc2Var);
                        }
                    }
                    if ((w92Var.e & 8) == 0) {
                        break;
                    }
                    w92Var = w92Var.g;
                    G = G;
                }
                r4 = G;
            }
        } else {
            w92 w92Var3 = (w92) du1Var.F.g;
            if ((w92Var3.e & 8) != 0) {
                loop3: while (w92Var3 != null) {
                    if ((w92Var3.d & 8) != 0) {
                        G = w92Var3;
                        ?? wc2Var2 = 0;
                        while (G != 0) {
                            if (G instanceof mf3) {
                                if (((mf3) G).a()) {
                                    r4 = G;
                                }
                            } else if ((G.d & 8) != 0 && (G instanceof hn0)) {
                                int i2 = 0;
                                w92 w92Var4 = null;
                                G = G;
                                wc2Var2 = wc2Var2;
                                while (w92Var4 != null) {
                                    if ((w92Var4.d & 8) != 0) {
                                        i2++;
                                        wc2Var2 = wc2Var2;
                                        if (i2 == 1) {
                                            G = w92Var4;
                                        } else {
                                            if (wc2Var2 == 0) {
                                                wc2Var2 = new wc2(new w92[16]);
                                            }
                                            if (G != 0) {
                                                wc2Var2.b(G);
                                                G = 0;
                                            }
                                            wc2Var2.b(w92Var4);
                                        }
                                    }
                                    w92Var4 = w92Var4.g;
                                    G = G;
                                    wc2Var2 = wc2Var2;
                                }
                                if (i2 == 1) {
                                }
                            }
                            G = jg0.g(wc2Var2);
                        }
                    }
                    if ((w92Var3.e & 8) == 0) {
                        break;
                    }
                    w92Var3 = w92Var3.g;
                }
            }
        }
        return (mf3) r4;
    }

    public final f23 g() {
        yf2 yf2VarD = d();
        if (yf2VarD != null) {
            if (!yf2VarD.z0().o) {
                yf2VarD = null;
            }
            if (yf2VarD != null) {
                return ll0.t(yf2VarD).H(yf2VarD, true);
            }
        }
        return f23.e;
    }

    public final f23 h() {
        yf2 yf2VarD = d();
        if (yf2VarD != null) {
            if (!yf2VarD.z0().o) {
                yf2VarD = null;
            }
            if (yf2VarD != null) {
                return ll0.j(yf2VarD, true);
            }
        }
        return f23.e;
    }

    public final List i(boolean z, boolean z2) {
        if (!z && this.d.d) {
            return cw0.a;
        }
        ArrayList arrayList = new ArrayList();
        if (!n()) {
            return p(arrayList, z2);
        }
        ArrayList arrayList2 = new ArrayList();
        e(arrayList, arrayList2);
        return arrayList2;
    }

    public final kf3 k() {
        boolean zN = n();
        kf3 kf3Var = this.d;
        if (!zN) {
            return kf3Var;
        }
        kf3 kf3VarB = kf3Var.b();
        o(new ArrayList(), kf3VarB);
        return kf3VarB;
    }

    public final of3 l() {
        du1 du1VarQ;
        of3 of3Var = this.f;
        if (of3Var != null) {
            return of3Var;
        }
        du1 du1Var = this.c;
        boolean z = this.b;
        if (z) {
            du1VarQ = du1Var.q();
            while (du1VarQ != null) {
                kf3 kf3VarS = du1VarQ.s();
                if (kf3VarS != null && kf3VarS.c) {
                    break;
                }
                du1VarQ = du1VarQ.q();
            }
            du1VarQ = null;
        } else {
            du1VarQ = null;
        }
        if (du1VarQ == null) {
            du1 du1VarQ2 = du1Var.q();
            while (true) {
                if (du1VarQ2 == null) {
                    du1VarQ = null;
                    break;
                }
                if (du1VarQ2.F.f(8)) {
                    du1VarQ = du1VarQ2;
                    break;
                }
                du1VarQ2 = du1VarQ2.q();
            }
        }
        if (du1VarQ == null) {
            return null;
        }
        return yi1.a(du1VarQ, z);
    }

    public final kf3 m() {
        return this.d;
    }

    public final boolean n() {
        return this.b && this.d.c;
    }

    public final void o(ArrayList arrayList, kf3 kf3Var) {
        if (this.d.d) {
            return;
        }
        p(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            of3 of3Var = (of3) arrayList.get(size2);
            if (!of3Var.n()) {
                kf3Var.d(of3Var.d);
                of3Var.o(arrayList, kf3Var);
            }
        }
    }

    public final List p(ArrayList arrayList, boolean z) {
        if (this.e) {
            return cw0.a;
        }
        c(this.c, arrayList);
        if (z) {
            kf3 kf3Var = this.d;
            lc2 lc2Var = kf3Var.a;
            Object objG = lc2Var.g(sf3.v);
            if (objG == null) {
                objG = null;
            }
            i83 i83Var = (i83) objG;
            if (i83Var != null && kf3Var.c && !arrayList.isEmpty()) {
                arrayList.add(b(i83Var, new yc(i83Var)));
            }
            vf3 vf3Var = sf3.a;
            if (lc2Var.c(vf3Var) && !arrayList.isEmpty() && kf3Var.c) {
                Object objG2 = lc2Var.g(vf3Var);
                if (objG2 == null) {
                    objG2 = null;
                }
                List list = (List) objG2;
                String str = list != null ? (String) l50.Q(list) : null;
                if (str != null) {
                    arrayList.add(0, b(null, new eb(18, str)));
                }
            }
        }
        return arrayList;
    }
}
