package defpackage;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pf implements we0 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public pf(pf pfVar) {
        this.a = 2;
        this.b = pfVar;
        xt xtVar = new xt();
        xtVar.c = new Object();
        xtVar.a = new ArrayList();
        xtVar.d = new ArrayList();
        xtVar.b = true;
        this.c = xtVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.q81 r9, defpackage.ge0 r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pf.a(q81, ge0):java.lang.Object");
    }

    @Override // defpackage.ye0
    public final Object fold(Object obj, e91 e91Var) {
        switch (this.a) {
        }
        return e91Var.invoke(obj, this);
    }

    @Override // defpackage.ye0
    public final we0 get(xe0 xe0Var) {
        switch (this.a) {
        }
        return z34.w(this, xe0Var);
    }

    @Override // defpackage.we0
    public xe0 getKey() {
        return tx.z;
    }

    @Override // defpackage.ye0
    public final ye0 minusKey(xe0 xe0Var) {
        switch (this.a) {
        }
        return z34.E(this, xe0Var);
    }

    @Override // defpackage.ye0
    public final ye0 plus(ye0 ye0Var) {
        switch (this.a) {
        }
        return z34.J(this, ye0Var);
    }

    public pf(Choreographer choreographer, nf nfVar) {
        this.a = 0;
        this.b = choreographer;
        this.c = nfVar;
    }

    public pf(y13 y13Var) {
        this.a = 1;
        this.b = y13Var;
        this.c = new jg(1);
    }
}
