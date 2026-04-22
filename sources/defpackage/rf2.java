package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rf2 extends bg2 {
    public final w92 c;
    public final y75 d;
    public final p02 e;
    public yf2 f;
    public ve g;
    public boolean h;
    public boolean i;
    public boolean j;

    public rf2(w92 w92Var) {
        this.c = w92Var;
        y75 y75Var = new y75(7);
        y75Var.c = new long[2];
        this.d = y75Var;
        this.e = new p02(2);
        this.i = true;
        this.j = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02ea  */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [w92] */
    /* JADX WARN: Type inference failed for: r5v1, types: [w92] */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45, types: [w92] */
    /* JADX WARN: Type inference failed for: r5v46, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21, types: [wc2] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24, types: [wc2] */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    @Override // defpackage.bg2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(defpackage.p02 r53, defpackage.tt1 r54, defpackage.xg0 r55, boolean r56) {
        /*
            Method dump skipped, instruction units count: 751
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf2.a(p02, tt1, xg0, boolean):boolean");
    }

    @Override // defpackage.bg2
    public final void b(xg0 xg0Var) {
        super.b(xg0Var);
        ve veVar = this.g;
        if (veVar == null) {
            return;
        }
        this.h = this.i;
        List list = (List) veVar.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ot2 ot2Var = (ot2) list.get(i);
            boolean z = ot2Var.d;
            long j = ot2Var.a;
            boolean zJ = xg0Var.j(j);
            boolean z2 = this.i;
            if ((!z && !zJ) || (!z && !z2)) {
                this.d.j(j);
            }
        }
        this.i = false;
        this.j = veVar.b == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [wc2] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [wc2] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r8v1, types: [w92] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [w92] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [w92] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void c() {
        wc2 wc2Var = this.a;
        Object[] objArr = wc2Var.a;
        int i = wc2Var.c;
        for (int i2 = 0; i2 < i; i2++) {
            ((rf2) objArr[i2]).c();
        }
        ?? G = this.c;
        ?? wc2Var2 = 0;
        while (G != 0) {
            if (G instanceof rt2) {
                ((rt2) G).n();
            } else if ((G.d & 16) != 0 && (G instanceof hn0)) {
                w92 w92Var = null;
                int i3 = 0;
                wc2Var2 = wc2Var2;
                G = G;
                while (w92Var != null) {
                    if ((w92Var.d & 16) != 0) {
                        i3++;
                        wc2Var2 = wc2Var2;
                        if (i3 == 1) {
                            G = w92Var;
                        } else {
                            if (wc2Var2 == 0) {
                                wc2Var2 = new wc2(new w92[16]);
                            }
                            if (G != 0) {
                                wc2Var2.b(G);
                                G = 0;
                            }
                            wc2Var2.b(w92Var);
                        }
                    }
                    w92Var = w92Var.g;
                    wc2Var2 = wc2Var2;
                    G = G;
                }
                if (i3 == 1) {
                }
            }
            G = jg0.g(wc2Var2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [w92] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [w92] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [wc2] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [wc2] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean d(xg0 xg0Var) {
        p02 p02Var = this.e;
        boolean z = false;
        z = false;
        if (!p02Var.f()) {
            w92 w92Var = this.c;
            if (w92Var.o) {
                ve veVar = this.g;
                veVar.getClass();
                yf2 yf2Var = this.f;
                yf2Var.getClass();
                long j = yf2Var.d;
                ?? G = w92Var;
                ?? wc2Var = 0;
                while (G != 0) {
                    if (G instanceof rt2) {
                        ((rt2) G).k(veVar, lt2.c, j);
                    } else if ((G.d & 16) != 0 && (G instanceof hn0)) {
                        w92 w92Var2 = null;
                        int i = 0;
                        G = G;
                        wc2Var = wc2Var;
                        while (w92Var2 != null) {
                            if ((w92Var2.d & 16) != 0) {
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
                if (w92Var.o) {
                    wc2 wc2Var2 = this.a;
                    Object[] objArr = wc2Var2.a;
                    int i2 = wc2Var2.c;
                    for (int i3 = 0; i3 < i2; i3++) {
                        ((rf2) objArr[i3]).d(xg0Var);
                    }
                }
                z = true;
            }
        }
        b(xg0Var);
        p02Var.a();
        this.f = null;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [w92] */
    /* JADX WARN: Type inference failed for: r0v3, types: [w92] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [w92] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [wc2] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [wc2] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [w92] */
    /* JADX WARN: Type inference failed for: r6v10, types: [w92] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [wc2] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [wc2] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final boolean e(xg0 xg0Var, boolean z) {
        if (!this.e.f()) {
            ?? G = this.c;
            if (G.o) {
                ve veVar = this.g;
                veVar.getClass();
                yf2 yf2Var = this.f;
                yf2Var.getClass();
                long j = yf2Var.d;
                ?? G2 = G;
                ?? wc2Var = 0;
                while (G2 != 0) {
                    if (G2 instanceof rt2) {
                        ((rt2) G2).k(veVar, lt2.a, j);
                    } else if ((G2.d & 16) != 0 && (G2 instanceof hn0)) {
                        int i = 0;
                        w92 w92Var = null;
                        G2 = G2;
                        wc2Var = wc2Var;
                        while (w92Var != null) {
                            if ((w92Var.d & 16) != 0) {
                                i++;
                                wc2Var = wc2Var;
                                if (i == 1) {
                                    G2 = w92Var;
                                } else {
                                    if (wc2Var == 0) {
                                        wc2Var = new wc2(new w92[16]);
                                    }
                                    if (G2 != 0) {
                                        wc2Var.b(G2);
                                        G2 = 0;
                                    }
                                    wc2Var.b(w92Var);
                                }
                            }
                            w92Var = w92Var.g;
                            G2 = G2;
                            wc2Var = wc2Var;
                        }
                        if (i == 1) {
                        }
                    }
                    G2 = jg0.g(wc2Var);
                }
                if (G.o) {
                    wc2 wc2Var2 = this.a;
                    Object[] objArr = wc2Var2.a;
                    int i2 = wc2Var2.c;
                    for (int i3 = 0; i3 < i2; i3++) {
                        rf2 rf2Var = (rf2) objArr[i3];
                        this.f.getClass();
                        rf2Var.e(xg0Var, z);
                    }
                }
                if (G.o) {
                    ?? wc2Var3 = 0;
                    while (G != 0) {
                        if (G instanceof rt2) {
                            ((rt2) G).k(veVar, lt2.b, j);
                        } else if ((G.d & 16) != 0 && (G instanceof hn0)) {
                            int i4 = 0;
                            w92 w92Var2 = null;
                            G = G;
                            wc2Var3 = wc2Var3;
                            while (w92Var2 != null) {
                                if ((w92Var2.d & 16) != 0) {
                                    i4++;
                                    wc2Var3 = wc2Var3;
                                    if (i4 == 1) {
                                        G = w92Var2;
                                    } else {
                                        if (wc2Var3 == 0) {
                                            wc2Var3 = new wc2(new w92[16]);
                                        }
                                        if (G != 0) {
                                            wc2Var3.b(G);
                                            G = 0;
                                        }
                                        wc2Var3.b(w92Var2);
                                    }
                                }
                                w92Var2 = w92Var2.g;
                                G = G;
                                wc2Var3 = wc2Var3;
                            }
                            if (i4 == 1) {
                            }
                        }
                        G = jg0.g(wc2Var3);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(long j, ec2 ec2Var) {
        y75 y75Var = this.d;
        if (y75Var.c(j) && ec2Var.g(this) < 0) {
            y75Var.j(j);
            this.e.i(j);
        }
        wc2 wc2Var = this.a;
        Object[] objArr = wc2Var.a;
        int i = wc2Var.c;
        for (int i2 = 0; i2 < i; i2++) {
            ((rf2) objArr[i2]).f(j, ec2Var);
        }
    }

    public final String toString() {
        return "Node(modifierNode=" + this.c + ", children=" + this.a + ", pointerIds=" + this.d + ')';
    }
}
