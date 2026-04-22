package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dz {
    public Object a;
    public fz b;
    public o63 c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        fz fzVar = this.b;
        if (fzVar == null || !fzVar.b.k(obj)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void b(Throwable th) {
        this.d = true;
        fz fzVar = this.b;
        if (fzVar == null || !fzVar.b.l(th)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        o63 o63Var;
        fz fzVar = this.b;
        if (fzVar != null) {
            ez ezVar = fzVar.b;
            if (!ezVar.isDone()) {
                ezVar.l(new s0("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, 3));
            }
        }
        if (this.d || (o63Var = this.c) == null) {
            return;
        }
        o63Var.k(null);
    }
}
