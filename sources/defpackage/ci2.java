package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ci2 implements OnBackAnimationCallback {
    public final /* synthetic */ bi2 a;

    public ci2(bi2 bi2Var) {
        this.a = bi2Var;
    }

    public final void onBackCancelled() {
        bi2 bi2Var = this.a;
        o14 o14Var = bi2Var.a;
        if (o14Var == null) {
            xw.p("This input is not added to any dispatcher.");
            return;
        }
        if (!bi2Var.b) {
            o14Var.q(bi2Var, null);
        }
        ee2 ee2Var = (ee2) o14Var.c;
        ee2Var.getClass();
        if (bi2Var.equals(ee2Var.h) && -1 == ee2Var.g) {
            di2 di2VarC = ee2Var.f;
            if (di2VarC == null) {
                di2VarC = ee2Var.c(-1);
            }
            ee2Var.f = null;
            ee2Var.g = 0;
            ee2Var.h = null;
            if (di2VarC != null) {
                di2VarC.f.handleOnBackCancelled();
            }
            zq3 zq3Var = ee2Var.a;
            fe2 fe2Var = fe2.k;
            zq3Var.getClass();
            zq3Var.j(null, fe2Var);
        }
        bi2Var.b = false;
    }

    public final void onBackInvoked() {
        this.a.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        ae2 ae2VarA = ei4.a(backEvent);
        bi2 bi2Var = this.a;
        o14 o14Var = bi2Var.a;
        if (o14Var == null) {
            xw.p("This input is not added to any dispatcher.");
            return;
        }
        if (bi2Var.b) {
            ee2 ee2Var = (ee2) o14Var.c;
            ee2Var.getClass();
            if (bi2Var.equals(ee2Var.h) && -1 == ee2Var.g) {
                di2 di2VarC = ee2Var.f;
                if (di2VarC == null) {
                    di2VarC = ee2Var.c(-1);
                }
                if (di2VarC != null) {
                    di2VarC.f.handleOnBackProgressed(new qp(ae2VarA));
                }
                zq3 zq3Var = ee2Var.a;
                ge2 ge2Var = new ge2(ae2VarA);
                zq3Var.getClass();
                zq3Var.j(null, ge2Var);
            }
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        ae2 ae2VarA = ei4.a(backEvent);
        bi2 bi2Var = this.a;
        o14 o14Var = bi2Var.a;
        if (o14Var == null) {
            xw.p("This input is not added to any dispatcher.");
        } else {
            if (bi2Var.b) {
                return;
            }
            o14Var.q(bi2Var, ae2VarA);
            bi2Var.b = true;
        }
    }
}
