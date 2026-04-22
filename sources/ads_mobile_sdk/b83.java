package ads_mobile_sdk;

import android.webkit.WebSettings;
import defpackage.cw0;
import defpackage.dv3;
import defpackage.gm4;
import defpackage.i04;
import defpackage.mk5;
import defpackage.q81;
import defpackage.wx4;
import defpackage.y44;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b83 extends dv3 implements q81 {
    public final /* synthetic */ d83 a;
    public final /* synthetic */ defpackage.kf0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b83(d83 d83Var, defpackage.kf0 kf0Var, defpackage.ee0 ee0Var) {
        super(1, ee0Var);
        this.a = d83Var;
        this.b = kf0Var;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        return new b83(this.a, this.b, (defpackage.ee0) obj).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        String defaultUserAgent;
        wx4.L(obj);
        try {
            d83 d83Var = this.a;
            kk2 kk2Var = d83Var.f;
            if (kk2Var == null) {
                defpackage.um1.w("rootTraceCreator");
                throw null;
            }
            iq0 iq0Var = iq0.CUI_NAME_WEBVIEW_USER_AGENT;
            cw0 cw0Var = cw0.a;
            e33 e33Var = new e33(new qd2(), new e91(), new eg2(), new o6());
            if (c33.b().a == null) {
                o82 o82VarA = kk2.a(kk2Var, iq0Var, cw0Var, e33Var);
                try {
                    defaultUserAgent = WebSettings.getDefaultUserAgent(d83Var.a);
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
                    defaultUserAgent = WebSettings.getDefaultUserAgent(d83Var.a);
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
                        if (th2 instanceof tp0) {
                            throw th2;
                        }
                        throw new bp0(th2);
                    } finally {
                    }
                }
            }
            ((defpackage.gp1) this.a.i).a0();
            defpackage.kf0 kf0Var = this.b;
            a83 a83Var = new a83(this.a, defaultUserAgent, null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(a83Var, null), 2);
            return defaultUserAgent;
        } catch (Throwable th3) {
            ((defpackage.gp1) this.a.i).a0();
            throw th3;
        }
    }
}
