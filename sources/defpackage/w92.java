package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w92 implements gn0 {
    public ce0 c;
    public int d;
    public w92 f;
    public w92 g;
    public eh2 h;
    public yf2 i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public wc n;
    public boolean o;
    public final w92 b = this;
    public int e = -1;

    public boolean P() {
        return !(this instanceof aq);
    }

    public void Q() {
        if (this.o) {
            mk1.b("node attached multiple times");
        }
        if (this.i == null) {
            mk1.b("attach invoked on a node without a coordinator");
        }
        this.o = true;
        this.l = true;
    }

    public void R() {
        if (!this.o) {
            mk1.b("Cannot detach a node that is not attached");
        }
        if (this.l) {
            mk1.b("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.m) {
            mk1.b("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.o = false;
        ce0 ce0Var = this.c;
        if (ce0Var != null) {
            wx4.r(ce0Var, new m20("The Modifier.Node was detached", 2));
            this.c = null;
        }
    }

    public void S() {
    }

    public void T() {
    }

    public void U() {
    }

    public void V() {
        if (!this.o) {
            mk1.b("reset() called on an unattached node");
        }
        U();
    }

    public void W() {
        if (!this.o) {
            mk1.b("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.l) {
            mk1.b("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.l = false;
        S();
        this.m = true;
    }

    public void X() {
        if (!this.o) {
            mk1.b("node detached multiple times");
        }
        if (this.i == null) {
            mk1.b("detach invoked on a node without a coordinator");
        }
        if (!this.m) {
            mk1.b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.m = false;
        wc wcVar = this.n;
        if (wcVar != null) {
            wcVar.invoke();
        }
        T();
    }

    public void Y(yf2 yf2Var) {
        this.i = yf2Var;
    }
}
