package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ys5 extends os5 {
    public boolean d;

    public ys5(ut5 ut5Var) {
        super(ut5Var);
        this.c.r++;
    }

    public final void q() {
        if (this.d) {
            return;
        }
        xw.p("Not initialized");
    }

    public final void r() {
        if (this.d) {
            xw.p("Can't initialize twice");
            return;
        }
        s();
        this.c.s++;
        this.d = true;
    }

    public abstract void s();
}
