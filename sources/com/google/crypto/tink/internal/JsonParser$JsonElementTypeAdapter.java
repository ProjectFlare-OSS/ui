package com.google.crypto.tink.internal;

import com.google.gson.b;
import defpackage.eq1;
import defpackage.fq1;
import defpackage.hq1;
import defpackage.iq1;
import defpackage.jq1;
import defpackage.nm4;
import defpackage.pp1;
import defpackage.s82;
import defpackage.uq1;
import defpackage.xp1;
import defpackage.xw;
import defpackage.zz0;
import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class JsonParser$JsonElementTypeAdapter extends b {
    private JsonParser$JsonElementTypeAdapter() {
    }

    public static xp1 e(int i, jq1 jq1Var) throws IOException {
        int iQ = nm4.q(i);
        if (iQ == 5) {
            String strD0 = jq1Var.d0();
            if (a.a(strD0)) {
                return new iq1(strD0);
            }
            zz0.j("illegal characters in string");
            return null;
        }
        if (iQ == 6) {
            return new iq1(new hq1(jq1Var.d0()));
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
    public final void c(uq1 uq1Var, Object obj) {
        throw new UnsupportedOperationException("write is not supported");
    }

    @Override // com.google.gson.b
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final xp1 b(jq1 jq1Var) throws IOException {
        xp1 pp1Var;
        String strZ;
        xp1 pp1Var2;
        int iF0 = jq1Var.f0();
        int iQ = nm4.q(iF0);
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
            return e(iF0, jq1Var);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (jq1Var.K()) {
                if (pp1Var instanceof fq1) {
                    strZ = jq1Var.Z();
                    if (!a.a(strZ)) {
                        zz0.j("illegal characters in string");
                        return null;
                    }
                } else {
                    strZ = null;
                }
                int iF02 = jq1Var.f0();
                int iQ2 = nm4.q(iF02);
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
                    pp1Var2 = e(iF02, jq1Var);
                }
                if (pp1Var instanceof pp1) {
                    ((pp1) pp1Var).t(pp1Var2);
                } else {
                    fq1 fq1Var = (fq1) pp1Var;
                    if (fq1Var.a.containsKey(strZ)) {
                        zz0.j(s82.p("duplicate key: ", strZ));
                        return null;
                    }
                    fq1Var.t(strZ, pp1Var2);
                }
                if (z) {
                    arrayDeque.addLast(pp1Var);
                    if (arrayDeque.size() > 100) {
                        zz0.j("too many recursions");
                        return null;
                    }
                    pp1Var = pp1Var2;
                } else {
                    continue;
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

    public /* synthetic */ JsonParser$JsonElementTypeAdapter(int i) {
        this();
    }
}
