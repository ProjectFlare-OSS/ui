package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xb3 extends yb3 implements Iterator {
    public wb3 a;
    public boolean b = true;
    public final /* synthetic */ zb3 c;

    public xb3(zb3 zb3Var) {
        this.c = zb3Var;
    }

    @Override // defpackage.yb3
    public final void a(wb3 wb3Var) {
        wb3 wb3Var2 = this.a;
        if (wb3Var == wb3Var2) {
            wb3 wb3Var3 = wb3Var2.d;
            this.a = wb3Var3;
            this.b = wb3Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        wb3 wb3Var = this.a;
        return (wb3Var == null || wb3Var.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            this.a = this.c.a;
        } else {
            wb3 wb3Var = this.a;
            this.a = wb3Var != null ? wb3Var.c : null;
        }
        return this.a;
    }
}
