package defpackage;

import android.os.Trace;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v41 extends w92 implements st1, dh2, z92, gn0 {
    public final e91 p;
    public boolean q;
    public boolean r;
    public final int s;

    public v41(int i, x41 x41Var, int i2) {
        this.p = (i2 & 4) != 0 ? null : x41Var;
        this.s = i;
    }

    @Override // defpackage.dh2
    public final void B() {
        e0();
    }

    @Override // defpackage.w92
    public final boolean P() {
        return false;
    }

    @Override // defpackage.w92
    public final void T() {
        int iOrdinal = d0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                jg0.y(this).getFocusOwner();
                nl1.r(this);
                return;
            } else if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return;
                }
                ki4.a();
                return;
            }
        }
        xa0 xa0Var = (xa0) jg0.y(this).getFocusOwner();
        xa0Var.c(8, true, false);
        ((m41) xa0Var.d).a();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    @Override // defpackage.w92
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U() {
        /*
            r4 = this;
            t41 r0 = r4.d0()
            int r0 = r0.ordinal()
            r1 = 1
            if (r0 == 0) goto L19
            r2 = 0
            if (r0 == r1) goto L1a
            r3 = 2
            if (r0 == r3) goto L19
            r3 = 3
            if (r0 != r3) goto L15
            goto L1a
        L15:
            defpackage.ki4.a()
            goto L1a
        L19:
            r2 = r1
        L1a:
            if (r2 == 0) goto L2b
            ed r4 = defpackage.jg0.y(r4)
            o41 r4 = r4.getFocusOwner()
            r0 = 8
            xa0 r4 = (defpackage.xa0) r4
            r4.c(r0, r1, r1)
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v41.U():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0224 A[ADDED_TO_REGION, LOOP:9: B:156:0x0224->B:163:0x0236, LOOP_START, PHI: r12
      0x0224: PHI (r12v3 int) = (r12v2 int), (r12v4 int) binds: [B:155:0x0222, B:163:0x0236] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0244  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Z() {
        /*
            Method dump skipped, instruction units count: 594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v41.Z():boolean");
    }

    public final void a0(t41 t41Var, t41 t41Var2) {
        eo eoVar;
        e91 e91Var;
        xa0 xa0Var = (xa0) jg0.y(this).getFocusOwner();
        v41 v41VarL = xa0Var.l();
        if (!t41Var.equals(t41Var2) && (e91Var = this.p) != null) {
            e91Var.invoke(t41Var, t41Var2);
        }
        w92 w92Var = this.b;
        if (!w92Var.o) {
            mk1.b("visitAncestors called on an unattached node");
        }
        du1 du1VarX = jg0.x(this);
        w92 w92Var2 = w92Var;
        while (du1VarX != null) {
            if ((((w92) du1VarX.F.g).e & 5120) != 0) {
                while (w92Var2 != null) {
                    int i = w92Var2.d;
                    if ((i & 5120) != 0) {
                        if (w92Var2 != w92Var && (i & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                            return;
                        }
                        if ((i & 4096) != 0) {
                            w92 w92VarG = w92Var2;
                            wc2 wc2Var = null;
                            while (w92VarG != null) {
                                if (w92VarG instanceof fq) {
                                    fq fqVar = (fq) w92VarG;
                                    if (v41VarL == xa0Var.l()) {
                                        fqVar.a0();
                                        throw null;
                                    }
                                } else if ((w92VarG.d & 4096) != 0 && (w92VarG instanceof hn0)) {
                                    int i2 = 0;
                                    for (w92 w92Var3 = null; w92Var3 != null; w92Var3 = w92Var3.g) {
                                        if ((w92Var3.d & 4096) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                w92VarG = w92Var3;
                                            } else {
                                                if (wc2Var == null) {
                                                    wc2Var = new wc2(new w92[16]);
                                                }
                                                if (w92VarG != null) {
                                                    wc2Var.b(w92VarG);
                                                    w92VarG = null;
                                                }
                                                wc2Var.b(w92Var3);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                w92VarG = jg0.g(wc2Var);
                            }
                        } else {
                            continue;
                        }
                    }
                    w92Var2 = w92Var2.f;
                }
            }
            du1VarX = du1VarX.q();
            w92Var2 = (du1VarX == null || (eoVar = du1VarX.F) == null) ? null : (dx3) eoVar.f;
        }
    }

    @Override // defpackage.st1
    public final void b(tt1 tt1Var) {
    }

    public final r41 b0() {
        boolean z;
        eo eoVar;
        r41 r41Var = new r41();
        r41Var.a = true;
        s41 s41Var = s41.b;
        r41Var.b = s41Var;
        r41Var.c = s41Var;
        r41Var.d = s41Var;
        r41Var.e = s41Var;
        r41Var.f = s41Var;
        r41Var.g = s41Var;
        r41Var.h = s41Var;
        r41Var.i = s41Var;
        r41Var.j = yc.p;
        r41Var.k = yc.q;
        r41Var.l = ju0.j;
        int i = this.s;
        if (i == 1) {
            z = true;
        } else if (i == 0) {
            z = !(((yk1) ((al1) ((zk1) ow.k(this, ga0.m))).a.getValue()).a == 1);
        } else {
            if (i != 2) {
                xw.p("Unknown Focusability");
                return null;
            }
            z = false;
        }
        r41Var.a = z;
        w92 w92Var = this.b;
        if (!w92Var.o) {
            mk1.b("visitAncestors called on an unattached node");
        }
        du1 du1VarX = jg0.x(this);
        w92 w92Var2 = w92Var;
        loop0: while (du1VarX != null) {
            if ((((w92) du1VarX.F.g).e & 3072) != 0) {
                while (w92Var2 != null) {
                    int i2 = w92Var2.d;
                    if ((i2 & 3072) != 0) {
                        if (w92Var2 != w92Var && (i2 & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                            break loop0;
                        }
                        if ((i2 & 2048) != 0) {
                            wc2 wc2Var = null;
                            w92 w92VarG = w92Var2;
                            while (w92VarG != null) {
                                if (w92VarG instanceof fq) {
                                    v92 v92Var = ((fq) w92VarG).p;
                                    mk1.b("applyFocusProperties called on wrong node");
                                    v92Var.getClass();
                                    ki4.p();
                                    return null;
                                }
                                if ((w92VarG.d & 2048) != 0 && (w92VarG instanceof hn0)) {
                                    int i3 = 0;
                                    for (w92 w92Var3 = null; w92Var3 != null; w92Var3 = w92Var3.g) {
                                        if ((w92Var3.d & 2048) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                w92VarG = w92Var3;
                                            } else {
                                                if (wc2Var == null) {
                                                    wc2Var = new wc2(new w92[16]);
                                                }
                                                if (w92VarG != null) {
                                                    wc2Var.b(w92VarG);
                                                    w92VarG = null;
                                                }
                                                wc2Var.b(w92Var3);
                                            }
                                        }
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                w92VarG = jg0.g(wc2Var);
                            }
                        } else {
                            continue;
                        }
                    }
                    w92Var2 = w92Var2.f;
                }
            }
            du1VarX = du1VarX.q();
            w92Var2 = (du1VarX == null || (eoVar = du1VarX.F) == null) ? null : (dx3) eoVar.f;
        }
        return r41Var;
    }

    public final void c0() {
        eo eoVar;
        Object obj;
        w92 w92Var = this.b;
        if (!w92Var.o) {
            mk1.b("visitAncestors called on an unattached node");
        }
        w92 w92Var2 = w92Var.f;
        du1 du1VarX = jg0.x(this);
        while (du1VarX != null) {
            if ((((w92) du1VarX.F.g).e & 8388640) != 0) {
                while (w92Var2 != null) {
                    int i = w92Var2.d;
                    if ((i & 8388640) != 0) {
                        if ((8388608 & i) != 0) {
                            if (w92Var2 instanceof hn0) {
                                for (w92 w92Var3 = null; w92Var3 != null; w92Var3 = w92Var3.g) {
                                }
                                return;
                            }
                            return;
                        }
                        if ((i & 32) != 0) {
                            if (w92Var2 instanceof z92) {
                                obj = w92Var2;
                            } else if (w92Var2 instanceof hn0) {
                                obj = null;
                                for (w92 w92Var4 = null; w92Var4 != null; w92Var4 = w92Var4.g) {
                                    if (w92Var4 instanceof z92) {
                                        obj = w92Var4;
                                    }
                                }
                            } else {
                                obj = null;
                            }
                            z92 z92Var = (z92) obj;
                            if (z92Var != null) {
                                z92Var.s();
                            }
                        }
                    }
                    w92Var2 = w92Var2.f;
                }
            }
            du1VarX = du1VarX.q();
            w92Var2 = (du1VarX == null || (eoVar = du1VarX.F) == null) ? null : (dx3) eoVar.f;
        }
    }

    public final t41 d0() {
        v41 v41VarL;
        eo eoVar;
        boolean z = this.o;
        t41 t41Var = t41.c;
        if (!z || (v41VarL = ((xa0) jg0.y(this).getFocusOwner()).l()) == null) {
            return t41Var;
        }
        if (this == v41VarL) {
            return t41.a;
        }
        if (v41VarL.o) {
            if (!v41VarL.b.o) {
                mk1.b("visitAncestors called on an unattached node");
            }
            w92 w92Var = v41VarL.b.f;
            du1 du1VarX = jg0.x(v41VarL);
            while (du1VarX != null) {
                if ((((w92) du1VarX.F.g).e & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                    while (w92Var != null) {
                        if ((w92Var.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                            w92 w92VarG = w92Var;
                            wc2 wc2Var = null;
                            while (w92VarG != null) {
                                if (w92VarG instanceof v41) {
                                    if (this == ((v41) w92VarG)) {
                                        return t41.b;
                                    }
                                } else if ((w92VarG.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0 && (w92VarG instanceof hn0)) {
                                    int i = 0;
                                    for (w92 w92Var2 = null; w92Var2 != null; w92Var2 = w92Var2.g) {
                                        if ((w92Var2.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                                            i++;
                                            if (i == 1) {
                                                w92VarG = w92Var2;
                                            } else {
                                                if (wc2Var == null) {
                                                    wc2Var = new wc2(new w92[16]);
                                                }
                                                if (w92VarG != null) {
                                                    wc2Var.b(w92VarG);
                                                    w92VarG = null;
                                                }
                                                wc2Var.b(w92Var2);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                w92VarG = jg0.g(wc2Var);
                            }
                        }
                        w92Var = w92Var.f;
                    }
                }
                du1VarX = du1VarX.q();
                w92Var = (du1VarX == null || (eoVar = du1VarX.F) == null) ? null : (dx3) eoVar.f;
            }
        }
        return t41Var;
    }

    public final void e0() {
        int iOrdinal = d0().ordinal();
        int i = 2;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return;
                }
                ki4.a();
                return;
            }
        }
        v33 v33Var = new v33();
        vk5.z(this, new wc(i, v33Var, this));
        Object obj = v33Var.a;
        if (obj == null) {
            um1.w("focusProperties");
            throw null;
        }
        if (((r41) obj).a) {
            return;
        }
        ((xa0) jg0.y(this).getFocusOwner()).c(8, true, true);
    }

    public final boolean f0(int i) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            return b0().a ? Z() : rj2.n(this, i, new yc(i));
        } finally {
            Trace.endSection();
        }
    }
}
