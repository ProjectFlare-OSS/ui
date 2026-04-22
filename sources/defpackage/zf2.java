package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zf2 {
    public static final dc2 a;

    static {
        dc2 dc2Var = wg2.a;
        a = new dc2();
    }

    public static final void a(w92 w92Var, int i, int i2) {
        if (!(w92Var instanceof hn0)) {
            b(w92Var, i & w92Var.d, i2);
            return;
        }
        b(w92Var, 0 & i, i2);
        int i3 = (~0) & i;
        for (w92 w92Var2 = null; w92Var2 != null; w92Var2 = w92Var2.g) {
            a(w92Var2, i3, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(w92 w92Var, int i, int i2) {
        if (i2 != 0 || w92Var.P()) {
            if ((i & 2) != 0 && (w92Var instanceof vt1)) {
                nl1.A((vt1) w92Var);
                if (i2 == 2) {
                    jg0.v(w92Var, 2).M0();
                }
            }
            if ((i & UserMetadata.MAX_ROLLOUT_ASSIGNMENTS) != 0 && i2 != 2) {
                jg0.x(w92Var).z();
            }
            if ((4194304 & i) != 0 && i2 != 2) {
                jg0.x(w92Var).M(false);
            }
            if ((i & 256) != 0 && (w92Var instanceof fq)) {
                if (i2 == 1) {
                    du1 du1VarX = jg0.x(w92Var);
                    du1VarX.S(du1VarX.M + 1);
                } else if (i2 == 2) {
                    jg0.x(w92Var).S(r0.M - 1);
                }
                if (i2 != 2) {
                    du1 du1VarX2 = jg0.x(w92Var);
                    if (du1VarX2.M != 0 && !du1VarX2.m() && !du1VarX2.n() && !du1VarX2.L) {
                        ed edVarM = rx.M(du1VarX2);
                        l92 l92Var = edVarM.R.e;
                        l92Var.getClass();
                        if (du1VarX2.M > 0) {
                            ((wc2) l92Var.b).b(du1VarX2);
                            du1VarX2.L = true;
                        }
                        edVarM.D(null);
                    }
                }
            }
            if ((i & 4) != 0 && (w92Var instanceof zq0)) {
                t83.v((zq0) w92Var);
            }
            if ((i & 8) != 0 && (w92Var instanceof mf3)) {
                jg0.x(w92Var).s = true;
            }
            if ((i & 64) != 0 && (w92Var instanceof fq)) {
                gu1 gu1Var = jg0.x((fq) w92Var).G;
                gu1Var.p.p = true;
                z02 z02Var = gu1Var.q;
                if (z02Var != null) {
                    z02Var.w = true;
                }
            }
            if ((i & 2048) != 0 && (w92Var instanceof fq)) {
                v92 v92Var = ((fq) w92Var).p;
                mk1.b("applyFocusProperties called on wrong node");
                v92Var.getClass();
                ki4.p();
                return;
            }
            if ((i & 4096) == 0 || !(w92Var instanceof fq)) {
                return;
            }
            fq fqVar = (fq) w92Var;
            m41 m41Var = (m41) ((xa0) jg0.y(fqVar).getFocusOwner()).d;
            if (m41Var.d.a(fqVar)) {
                m41Var.a();
            }
        }
    }

    public static final void c(w92 w92Var) {
        if (!w92Var.o) {
            mk1.b("autoInvalidateUpdatedNode called on unattached node");
        }
        a(w92Var, -1, 0);
    }

    public static final int d(w92 w92Var) {
        if (w92Var instanceof hn0) {
            int iD = 0;
            for (w92 w92Var2 = null; w92Var2 != null; w92Var2 = w92Var2.g) {
                iD |= d(w92Var2);
            }
            return iD;
        }
        int i = w92Var.d;
        if (i != 0) {
            return i;
        }
        Class<?> cls = w92Var.getClass();
        dc2 dc2Var = a;
        int iC = dc2Var.c(cls);
        if (iC >= 0) {
            return dc2Var.c[iC];
        }
        int i2 = w92Var instanceof vt1 ? 3 : 1;
        if (w92Var instanceof zq0) {
            i2 |= 4;
        }
        if (w92Var instanceof mf3) {
            i2 |= 8;
        }
        if (w92Var instanceof rt2) {
            i2 |= 16;
        }
        if (w92Var instanceof z92) {
            i2 |= 32;
        }
        if (w92Var instanceof fq) {
            i2 |= 64;
        }
        if (w92Var instanceof st1) {
            i2 |= 4194432;
        }
        if (w92Var instanceof fq) {
            i2 |= 256;
        }
        if (w92Var instanceof v41) {
            i2 |= UserMetadata.MAX_ATTRIBUTE_SIZE;
        }
        boolean z = w92Var instanceof fq;
        if (z) {
            i2 |= 2048;
        }
        if (z) {
            i2 |= 4096;
        }
        if (w92Var instanceof tc) {
            i2 |= UserMetadata.MAX_INTERNAL_KEY_SIZE;
        }
        boolean z2 = w92Var instanceof tc;
        if (z2) {
            i2 |= 16384;
        }
        if (w92Var instanceof v41) {
            i2 |= 32768;
        }
        if (w92Var instanceof a34) {
            i2 |= 262144;
        }
        if (z2) {
            i2 |= 524288;
        }
        int i3 = w92Var instanceof gk1 ? 2097152 | i2 : i2;
        dc2Var.f(i3, cls);
        return i3;
    }

    public static final boolean e(int i) {
        return ((i & UserMetadata.MAX_ROLLOUT_ASSIGNMENTS) != 0) | ((i & 4194304) != 0);
    }
}
