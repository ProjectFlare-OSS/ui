package ads_mobile_sdk;

import android.net.Uri;
import android.webkit.JavascriptInterface;
import defpackage.cw0;
import defpackage.gm4;
import defpackage.i04;
import defpackage.mk5;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r61 {
    public final bs0 a;
    public final e33 b;
    public final t32 c;
    public final kk2 d;
    public final g6 e;
    public final cm0 f;

    public r61(bs0 bs0Var, e33 e33Var, t32 t32Var, kk2 kk2Var, g6 g6Var, cm0 cm0Var) {
        bs0Var.getClass();
        e33Var.getClass();
        kk2Var.getClass();
        g6Var.getClass();
        cm0Var.getClass();
        this.a = bs0Var;
        this.b = e33Var;
        this.c = t32Var;
        this.d = kk2Var;
        this.e = g6Var;
        this.f = cm0Var;
    }

    @JavascriptInterface
    public final String getClickSignals(String str) {
        str.getClass();
        if (str.length() == 0) {
            return "";
        }
        kk2 kk2Var = this.d;
        iq0 iq0Var = iq0.CUI_NAME_CLICK_SIGNALS;
        e33 e33Var = this.b;
        p23 p23Var = c33.b().a;
        cw0 cw0Var = cw0.a;
        if (p23Var == null) {
            o82 o82VarA = kk2.a(kk2Var, iq0Var, cw0Var, e33Var);
            try {
                String strA = this.e.a(this.a, str);
                defpackage.t83.g(o82VarA, null);
                return strA;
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
                    if (th instanceof tp0) {
                        throw th;
                    }
                    throw new bp0(th);
                } finally {
                }
            }
        } else {
            p23 p23VarA = c33.a(iq0Var, cw0Var, true);
            try {
                String strA2 = this.e.a(this.a, str);
                defpackage.t83.g(p23VarA, null);
                return strA2;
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
                    if (th2 instanceof tp0) {
                        throw th2;
                    }
                    throw new bp0(th2);
                } finally {
                }
            }
        }
    }

    @JavascriptInterface
    public final String getViewSignals() {
        kk2 kk2Var = this.d;
        iq0 iq0Var = iq0.CUI_NAME_VIEW_SIGNALS;
        e33 e33Var = this.b;
        p23 p23Var = c33.b().a;
        cw0 cw0Var = cw0.a;
        if (p23Var == null) {
            o82 o82VarA = kk2.a(kk2Var, iq0Var, cw0Var, e33Var);
            try {
                String strA = this.e.a(this.a);
                defpackage.t83.g(o82VarA, null);
                return strA;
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
                    if (th instanceof tp0) {
                        throw th;
                    }
                    throw new bp0(th);
                } finally {
                }
            }
        } else {
            p23 p23VarA = c33.a(iq0Var, cw0Var, true);
            try {
                String strA2 = this.e.a(this.a);
                defpackage.t83.g(p23VarA, null);
                return strA2;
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
                    if (th2 instanceof tp0) {
                        throw th2;
                    }
                    throw new bp0(th2);
                } finally {
                }
            }
        }
    }

    @JavascriptInterface
    public final String getViewSignalsJson() {
        kk2 kk2Var = this.d;
        iq0 iq0Var = iq0.CUI_NAME_VIEW_SIGNALS;
        e33 e33Var = this.b;
        p23 p23Var = c33.b().a;
        cw0 cw0Var = cw0.a;
        if (p23Var == null) {
            o82 o82VarA = kk2.a(kk2Var, iq0Var, cw0Var, e33Var);
            try {
                cm0 cm0Var = this.f;
                cm0Var.getClass();
                boolean zBooleanValue = ((Boolean) cm0Var.a("gads:add_placement_id_in_view_signals:enabled", Boolean.TRUE, vl.b)).booleanValue();
                g6 g6Var = this.e;
                if (zBooleanValue) {
                    String strA = g6Var.a(this.a, this.c);
                    defpackage.t83.g(o82VarA, null);
                    return strA;
                }
                String strA2 = g6Var.a(this.a);
                defpackage.t83.g(o82VarA, null);
                return strA2;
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
                    if (th instanceof tp0) {
                        throw th;
                    }
                    throw new bp0(th);
                } finally {
                }
            }
        } else {
            p23 p23VarA = c33.a(iq0Var, cw0Var, true);
            try {
                cm0 cm0Var2 = this.f;
                cm0Var2.getClass();
                boolean zBooleanValue2 = ((Boolean) cm0Var2.a("gads:add_placement_id_in_view_signals:enabled", Boolean.TRUE, vl.b)).booleanValue();
                g6 g6Var2 = this.e;
                if (zBooleanValue2) {
                    String strA3 = g6Var2.a(this.a, this.c);
                    defpackage.t83.g(p23VarA, null);
                    return strA3;
                }
                String strA4 = g6Var2.a(this.a);
                defpackage.t83.g(p23VarA, null);
                return strA4;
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
                    if (th2 instanceof tp0) {
                        throw th2;
                    }
                    throw new bp0(th2);
                } finally {
                }
            }
        }
    }

    @JavascriptInterface
    public final void notify(String str) throws Throwable {
        str.getClass();
        if (str.length() == 0) {
            return;
        }
        ks0 ks0VarB = this.a.b();
        Uri uri = Uri.parse(str);
        ks0VarB.getClass();
        uri.getClass();
        mk5.d0(defpackage.zv0.a, new ds0(ks0VarB, uri, null));
    }

    @JavascriptInterface
    public final void notifyResult(String str) throws Throwable {
        str.getClass();
        ks0 ks0VarB = this.a.b();
        ks0VarB.getClass();
        mk5.d0(defpackage.zv0.a, new es0(ks0VarB, str, null));
    }
}
