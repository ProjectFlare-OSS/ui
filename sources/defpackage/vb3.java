package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vb3 extends yb3 implements Iterator {
    public wb3 a;
    public wb3 b;
    public final /* synthetic */ int c;

    public vb3(wb3 wb3Var, wb3 wb3Var2, int i) {
        this.c = i;
        this.a = wb3Var2;
        this.b = wb3Var;
    }

    @Override // defpackage.yb3
    public final void a(wb3 wb3Var) {
        wb3 wb3Var2;
        wb3 wb3VarB = null;
        if (this.a == wb3Var && wb3Var == this.b) {
            this.b = null;
            this.a = null;
        }
        wb3 wb3Var3 = this.a;
        if (wb3Var3 == wb3Var) {
            switch (this.c) {
                case 0:
                    wb3Var2 = wb3Var3.d;
                    break;
                default:
                    wb3Var2 = wb3Var3.c;
                    break;
            }
            this.a = wb3Var2;
        }
        wb3 wb3Var4 = this.b;
        if (wb3Var4 == wb3Var) {
            wb3 wb3Var5 = this.a;
            if (wb3Var4 != wb3Var5 && wb3Var5 != null) {
                wb3VarB = b(wb3Var4);
            }
            this.b = wb3VarB;
        }
    }

    public final wb3 b(wb3 wb3Var) {
        switch (this.c) {
            case 0:
                return wb3Var.c;
            default:
                return wb3Var.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        wb3 wb3Var = this.b;
        wb3 wb3Var2 = this.a;
        this.b = (wb3Var == wb3Var2 || wb3Var2 == null) ? null : b(wb3Var);
        return wb3Var;
    }
}
