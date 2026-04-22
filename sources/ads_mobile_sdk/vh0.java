package ads_mobile_sdk;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import defpackage.bn4;
import defpackage.cw4;
import defpackage.dk4;
import defpackage.fz4;
import defpackage.nv4;
import defpackage.nw4;
import defpackage.sw4;
import defpackage.wx4;
import defpackage.xk4;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vh0 implements fz4 {
    public final ExecutorService a;
    public final xk4 b;
    public final xk4 c;
    public final tw2 d;
    public final xk4 e;
    public final nv4 f;
    public final j5 g;

    public vh0(ExecutorService executorService, xk4 xk4Var, xk4 xk4Var2, tw2 tw2Var, xk4 xk4Var3, cw4 cw4Var, j5 j5Var) {
        this.a = executorService;
        this.b = xk4Var;
        this.c = xk4Var2;
        this.d = tw2Var;
        this.e = xk4Var3;
        this.f = cw4Var;
        this.g = j5Var;
    }

    @Override // defpackage.fz4
    public final defpackage.my1 a(Context context, String str, View view, Activity activity) {
        e60 e60Var = (e60) this.f.get();
        e60Var.getClass();
        context.getClass();
        e60Var.c = context;
        e60Var.d = view;
        e60Var.e = activity;
        if (!this.g.y()) {
            str = "";
        }
        e60Var.f = str;
        tw2 tw2Var = this.d;
        tw2Var.getClass();
        HashMap map = new HashMap();
        Iterator it = tw2Var.a.iterator();
        while (it.hasNext()) {
            ((sw4) it.next()).a(map, context, view);
        }
        e60Var.g = map;
        dk4 dk4VarT = ib.t();
        dk4VarT.getClass();
        e60Var.h = dk4VarT;
        e60Var.i = rw2.VIEW;
        return ((us2) e60Var.a().A.get()).b();
    }

    @Override // defpackage.fz4
    public final defpackage.my1 b(Context context, String str, View view, Activity activity) {
        tw2 tw2Var = this.d;
        tw2Var.getClass();
        HashMap map = new HashMap();
        Iterator it = tw2Var.a.iterator();
        while (it.hasNext()) {
            ((sw4) it.next()).b(map);
        }
        ((ph1) this.e.get()).a(map);
        e60 e60Var = (e60) this.f.get();
        e60Var.getClass();
        context.getClass();
        e60Var.c = context;
        e60Var.d = view;
        e60Var.e = activity;
        e60Var.f = str;
        e60Var.g = map;
        e60Var.i = rw2.CLICK;
        dk4 dk4VarT = ib.t();
        dk4VarT.getClass();
        e60Var.h = dk4VarT;
        return ((us2) e60Var.a().A.get()).b();
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0048: INVOKE (r2 I:ads_mobile_sdk.o23) VIRTUAL call: ads_mobile_sdk.o23.a():void A[Catch: all -> 0x0046, MD:():void (m), TRY_ENTER] (LINE:73), block:B:22:0x0048 */
    public final Void c() {
        o23 o23VarA;
        ((a) this.c.get()).a();
        hh1 hh1Var = (hh1) ((bn4) this.b.get());
        synchronized (hh1Var) {
            try {
                n33 n33Var = hh1Var.e;
                o23 o23Var = new o23(zg0.EVENT_ID_FALLBACK_INIT_METHOD_PROVIDER, n33Var.b, n33Var.a);
                try {
                    o23Var.b();
                    hh1Var.a();
                    hh1Var.c();
                    hh1Var.d();
                    hh1Var.j = true;
                } catch (nw4 e) {
                    o23Var.a(e);
                } catch (Throwable th) {
                    o23Var.a(th);
                    throw th;
                }
                o23Var.a();
            } catch (Throwable th2) {
                o23VarA.a();
                throw th2;
            }
        }
        return null;
    }

    @Override // defpackage.fz4
    public final defpackage.my1 a(Context context) {
        e60 e60Var = (e60) this.f.get();
        e60Var.getClass();
        context.getClass();
        e60Var.c = context;
        tw2 tw2Var = this.d;
        tw2Var.getClass();
        HashMap map = new HashMap();
        Iterator it = tw2Var.a.iterator();
        while (it.hasNext()) {
            ((sw4) it.next()).a(map);
        }
        e60Var.g = map;
        dk4 dk4VarT = ib.t();
        dk4VarT.getClass();
        e60Var.h = dk4VarT;
        e60Var.i = rw2.QUERY;
        return ((us2) e60Var.a().A.get()).b();
    }

    @Override // defpackage.fz4
    public final String b() {
        return "1.878096153";
    }

    @Override // defpackage.fz4
    public final void a(InputEvent inputEvent) {
        if (inputEvent instanceof MotionEvent) {
            ((ph1) this.e.get()).a((MotionEvent) inputEvent);
        }
    }

    @Override // defpackage.fz4
    public final defpackage.my1 a() {
        return wx4.K(new defpackage.oa0(14, this), this.a);
    }
}
