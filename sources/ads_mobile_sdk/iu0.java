package ads_mobile_sdk;

import android.view.ViewTreeObserver;
import defpackage.cw4;
import defpackage.dw0;
import defpackage.lt4;
import defpackage.mk5;
import defpackage.nv4;
import defpackage.y44;
import defpackage.yi4;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class iu0 implements yi4, lt4 {
    public final defpackage.kf0 a;
    public final js1 b;
    public final nv4 c;

    public iu0(defpackage.kf0 kf0Var, js1 js1Var, cw4 cw4Var) {
        kf0Var.getClass();
        js1Var.getClass();
        cw4Var.getClass();
        this.a = kf0Var;
        this.b = js1Var;
        this.c = cw4Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) throws Throwable {
        mk5.T(this.a, null, new hu0(bs0Var, this, null), 3);
        ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.b.b.get();
        ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = (ViewTreeObserver.OnScrollChangedListener) this.b.c.get();
        if (onScrollChangedListener == null || viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            r33.a("Failed to detach scroll changed listener.", null, 6);
        } else {
            viewTreeObserver.removeOnScrollChangedListener(onScrollChangedListener);
        }
        js1 js1Var = this.b;
        WeakReference weakReference = new WeakReference(null);
        js1Var.getClass();
        js1Var.a = weakReference;
        js1 js1Var2 = this.b;
        WeakReference weakReference2 = new WeakReference(null);
        js1Var2.getClass();
        js1Var2.b = weakReference2;
        js1 js1Var3 = this.b;
        WeakReference weakReference3 = new WeakReference(null);
        js1Var3.getClass();
        js1Var3.c = weakReference3;
        Object objA = bs0Var.a(ee0Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_HIDE_VALIDATOR_OVERLAY;
    }

    @Override // defpackage.lt4
    public final Object a(defpackage.ee0 ee0Var) {
        Object objA;
        bs0 bs0Var = (bs0) this.b.d.get();
        y44 y44Var = y44.a;
        return (bs0Var != null && (objA = a(bs0Var, dw0.a, ee0Var)) == defpackage.lf0.a) ? objA : y44Var;
    }
}
