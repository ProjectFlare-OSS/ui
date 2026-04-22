package com.google.gson.internal.bind;

import defpackage.eq1;
import defpackage.fq1;
import defpackage.gx1;
import defpackage.hx1;
import defpackage.iq1;
import defpackage.ix1;
import defpackage.jq1;
import defpackage.ju1;
import defpackage.ki4;
import defpackage.nm4;
import defpackage.oq1;
import defpackage.pp1;
import defpackage.uq1;
import defpackage.xp1;
import defpackage.xw;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
class JsonElementTypeAdapter extends com.google.gson.b {
    public static final JsonElementTypeAdapter a = new JsonElementTypeAdapter();

    private JsonElementTypeAdapter() {
    }

    public static xp1 d(int i, jq1 jq1Var) throws IOException {
        int iQ = nm4.q(i);
        if (iQ == 5) {
            return new iq1(jq1Var.d0());
        }
        if (iQ == 6) {
            return new iq1(new ju1(jq1Var.d0()));
        }
        if (iQ == 7) {
            return new iq1(Boolean.valueOf(jq1Var.V()));
        }
        if (iQ == 8) {
            jq1Var.b0();
            return eq1.a;
        }
        xw.p("Unexpected token: ".concat(nm4.t(i)));
        return null;
    }

    @Override // com.google.gson.b
    public final Object b(jq1 jq1Var) throws IOException {
        xp1 pp1Var;
        xp1 pp1Var2;
        if (jq1Var instanceof oq1) {
            oq1 oq1Var = (oq1) jq1Var;
            int iF0 = oq1Var.f0();
            if (iF0 != 5 && iF0 != 2 && iF0 != 4 && iF0 != 10) {
                xp1 xp1Var = (xp1) oq1Var.t0();
                oq1Var.m0();
                return xp1Var;
            }
            throw new IllegalStateException("Unexpected " + nm4.t(iF0) + " when reading a JsonElement.");
        }
        int iF02 = jq1Var.f0();
        int iQ = nm4.q(iF02);
        if (iQ == 0) {
            jq1Var.b();
            pp1Var = new pp1();
        } else if (iQ != 2) {
            pp1Var = null;
        } else {
            jq1Var.c();
            pp1Var = new fq1();
        }
        if (pp1Var == null) {
            return d(iF02, jq1Var);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (jq1Var.K()) {
                String strZ = pp1Var instanceof fq1 ? jq1Var.Z() : null;
                int iF03 = jq1Var.f0();
                int iQ2 = nm4.q(iF03);
                if (iQ2 == 0) {
                    jq1Var.b();
                    pp1Var2 = new pp1();
                } else if (iQ2 != 2) {
                    pp1Var2 = null;
                } else {
                    jq1Var.c();
                    pp1Var2 = new fq1();
                }
                boolean z = pp1Var2 != null;
                if (pp1Var2 == null) {
                    pp1Var2 = d(iF03, jq1Var);
                }
                if (pp1Var instanceof pp1) {
                    ((pp1) pp1Var).t(pp1Var2);
                } else {
                    ((fq1) pp1Var).t(strZ, pp1Var2);
                }
                if (z) {
                    arrayDeque.addLast(pp1Var);
                    pp1Var = pp1Var2;
                }
            } else {
                if (pp1Var instanceof pp1) {
                    jq1Var.h();
                } else {
                    jq1Var.n();
                }
                if (arrayDeque.isEmpty()) {
                    return pp1Var;
                }
                pp1Var = (xp1) arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.gson.b
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final void c(xp1 xp1Var, uq1 uq1Var) throws IOException {
        if (xp1Var == null || (xp1Var instanceof eq1)) {
            uq1Var.u();
            return;
        }
        if (xp1Var instanceof iq1) {
            iq1 iq1VarP = xp1Var.p();
            Serializable serializable = iq1VarP.a;
            if (serializable instanceof Number) {
                uq1Var.Y(iq1VarP.r());
                return;
            } else if (serializable instanceof Boolean) {
                uq1Var.a0(iq1VarP.b());
                return;
            } else {
                uq1Var.Z(iq1VarP.s());
                return;
            }
        }
        if (xp1Var instanceof pp1) {
            uq1Var.c();
            ArrayList arrayList = xp1Var.k().a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                c((xp1) obj, uq1Var);
            }
            uq1Var.h();
            return;
        }
        if (!(xp1Var instanceof fq1)) {
            ki4.f(xp1Var.getClass(), "Couldn't write ");
            return;
        }
        uq1Var.d();
        Iterator it = ((hx1) xp1Var.o().a.entrySet()).iterator();
        while (((gx1) it).hasNext()) {
            ix1 ix1VarC = ((gx1) it).c();
            uq1Var.p((String) ix1VarC.getKey());
            c((xp1) ix1VarC.getValue(), uq1Var);
        }
        uq1Var.n();
    }
}
