package ads_mobile_sdk;

import android.os.Bundle;
import defpackage.cw0;
import defpackage.gm4;
import defpackage.i04;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n50 extends defpackage.ki0 {
    public final /* synthetic */ o50 a;

    public n50(o50 o50Var) {
        this.a = o50Var;
    }

    @Override // defpackage.ki0
    public final void onNavigationEvent(int i, Bundle bundle) {
        kk2 kk2Var = this.a.c;
        iq0 iq0Var = iq0.CUI_NAME_CUSTOM_TABS_NAVIGATION_EVENT;
        e33 e33Var = new e33(new qd2(), new e91(), new eg2(), new o6());
        p23 p23Var = c33.b().a;
        cw0 cw0Var = cw0.a;
        if (p23Var == null) {
            o82 o82VarA = kk2.a(kk2Var, iq0Var, cw0Var, e33Var);
            try {
                c33.a().e().A = Integer.valueOf(i);
                defpackage.t83.g(o82VarA, null);
            } catch (Throwable th) {
                try {
                    o82VarA.b(th);
                    if (th instanceof gm4) {
                        throw th;
                    }
                    o82VarA.a(th);
                    if (th instanceof i04) {
                        throw new xq0(th);
                    }
                    if (th instanceof CancellationException) {
                        throw new vo0(th);
                    }
                    if (!(th instanceof tp0)) {
                        throw new bp0(th);
                    }
                    throw th;
                } finally {
                }
            }
        } else {
            p23 p23VarA = c33.a(iq0Var, cw0Var, true);
            try {
                c33.a().e().A = Integer.valueOf(i);
                defpackage.t83.g(p23VarA, null);
            } catch (Throwable th2) {
                try {
                    p23VarA.b(th2);
                    if (th2 instanceof gm4) {
                        throw th2;
                    }
                    p23VarA.a(th2);
                    if (th2 instanceof i04) {
                        throw new xq0(th2);
                    }
                    if (th2 instanceof CancellationException) {
                        throw new vo0(th2);
                    }
                    if (!(th2 instanceof tp0)) {
                        throw new bp0(th2);
                    }
                    throw th2;
                } finally {
                }
            }
        }
    }
}
