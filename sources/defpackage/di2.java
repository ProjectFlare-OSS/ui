package defpackage;

import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class di2 {
    public final ce2 a;
    public final cw0 b;
    public final cw0 c;
    public boolean d;
    public o14 e;
    public final ei2 f;
    public boolean g;

    public di2(ei2 ei2Var, ce2 ce2Var) {
        boolean zIsEnabled = ei2Var.isEnabled();
        this.a = ce2Var;
        cw0 cw0Var = cw0.a;
        this.b = cw0Var;
        this.c = cw0Var;
        this.d = zIsEnabled;
        this.f = ei2Var;
        this.g = true;
    }

    public final void a() {
        o14 o14Var = this.e;
        if (o14Var == null || !((LinkedHashSet) o14Var.d).remove(this)) {
            return;
        }
        ee2 ee2Var = (ee2) o14Var.c;
        ee2Var.getClass();
        if (this == ee2Var.f) {
            if (ee2Var.g == -1) {
                this.f.handleOnBackCancelled();
            }
            ee2Var.f = null;
            ee2Var.g = 0;
            ee2Var.h = null;
        }
        ee2Var.d.remove(this);
        ee2Var.e.remove(this);
        this.e = null;
        ee2Var.b();
    }

    public final void b(boolean z) {
        ee2 ee2Var;
        this.g = z;
        boolean z2 = z && this.f.isEnabled();
        if (this.d == z2) {
            return;
        }
        this.d = z2;
        o14 o14Var = this.e;
        if (o14Var == null || (ee2Var = (ee2) o14Var.c) == null) {
            return;
        }
        ee2Var.b();
    }
}
