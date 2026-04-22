package ads_mobile_sdk;

import ads_mobile_sdk.b92;
import ads_mobile_sdk.vq2;
import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import defpackage.cr4;
import defpackage.cw4;
import defpackage.dm;
import defpackage.em4;
import defpackage.ep0;
import defpackage.f25;
import defpackage.gx4;
import defpackage.hx4;
import defpackage.hz4;
import defpackage.ix4;
import defpackage.j41;
import defpackage.no4;
import defpackage.nv4;
import defpackage.st4;
import defpackage.sw4;
import defpackage.tr4;
import defpackage.vj4;
import defpackage.vr4;
import defpackage.wx4;
import defpackage.yo4;
import defpackage.yt4;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.RandomAccess;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vq2 implements yt4 {
    public final f25 a;
    public final nv4 b;
    public final vr4 c;
    public final hz4 d;
    public final ExecutorService e;
    public final tw2 f;
    public final n33 g;
    public final Object h = new Object();
    public final String i;
    public final long j;
    public final long k;
    public final boolean l;
    public final boolean m;
    public uq2 n;

    public vq2(f25 f25Var, cw4 cw4Var, vr4 vr4Var, hz4 hz4Var, tw2 tw2Var, n33 n33Var, j5 j5Var, ExecutorService executorService) {
        this.a = f25Var;
        this.b = cw4Var;
        this.c = vr4Var;
        this.d = hz4Var;
        this.e = executorService;
        this.f = tw2Var;
        this.g = n33Var;
        this.i = j5Var.D();
        this.j = j5Var.F();
        this.k = j5Var.B();
        this.l = j5Var.p();
        this.m = j5Var.A();
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0095 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.util.Map r12) {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.vq2.a(java.util.Map):void");
    }

    public final void b(Map map, Context context, View view, Activity activity, String str) {
        tw2 tw2Var = this.f;
        tw2Var.getClass();
        HashMap map2 = new HashMap();
        Iterator it = tw2Var.a.iterator();
        while (it.hasNext()) {
            ((sw4) it.next()).a(map2, context, view);
        }
        map.putAll(map2);
        a(map);
        map.put("f", "v");
        map.put("ctx", context);
        map.put("view", view);
        map.put("act", activity);
        map.put("bds", str);
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String e(Context context, String str, View view, Activity activity) {
        HashMap map = new HashMap();
        this.g.a(zg0.EVENT_ID_ORCAS_ENGINE_COMPOSE_STATE, new ix4(this, map, context, view, activity, str, 1));
        String strA = a(map);
        map.clear();
        return strA;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final String f(Context context, String str, View view, Activity activity) {
        HashMap map = new HashMap();
        this.g.a(zg0.EVENT_ID_ORCAS_ENGINE_COMPOSE_STATE, new ix4(this, map, context, view, activity, str, 0));
        String strA = a(map);
        map.clear();
        return strA;
    }

    public final defpackage.my1 c() {
        return wx4.Q(((fy2) this.d).d(), new gx4(this, 1), ep0.a);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String c(Context context) {
        HashMap map = new HashMap();
        this.g.a(zg0.EVENT_ID_ORCAS_ENGINE_COMPOSE_STATE, new defpackage.ya0(this, map, context, 17));
        String strA = a(map);
        map.clear();
        return strA;
    }

    @Override // defpackage.yt4
    public final String b() {
        synchronized (this.h) {
            try {
                uq2 uq2Var = this.n;
                if (uq2Var != null) {
                    return uq2Var.d;
                }
                return "3.878096153.-1";
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.yt4
    public final defpackage.my1 b(Context context, String str, View view, Activity activity) {
        return wx4.K(new hx4(this, context, str, view, activity, 1), this.e);
    }

    public final defpackage.my1 b(Throwable th) {
        if (this.l) {
            return c();
        }
        th.getClass();
        defpackage.jj1 jj1Var = new defpackage.jj1();
        jj1Var.n(th);
        return jj1Var;
    }

    public final /* synthetic */ Void b(byte[] bArr) {
        a((no4) this.b.get(), bArr, false);
        return null;
    }

    public static /* synthetic */ b92 a(Throwable th) {
        return null;
    }

    @Override // defpackage.yt4
    public final void a(InputEvent inputEvent) {
        try {
            synchronized (this.h) {
                try {
                    uq2 uq2Var = this.n;
                    if (uq2Var != null) {
                        HashMap map = new HashMap();
                        map.put("evt", inputEvent);
                        uq2Var.b(map);
                    } else {
                        this.g.b(zg0.EVENT_ID_ORCAS_ENGINE_REPORT_TOUCH_EVENT_NULL_HOLDER);
                    }
                } finally {
                }
            }
        } catch (cr4 | st4 e) {
            n33 n33Var = this.g;
            zg0 zg0Var = zg0.EVENT_ID_UNSPECIFIED;
            ((fe1) n33Var.a).a(20103, -1L, e, null);
        }
    }

    public final String a(HashMap map) {
        n33 n33Var = this.g;
        try {
            new o23(zg0.EVENT_ID_ORCAS_ENGINE_COLLECT_SIGNAL_VM_INVOCATION, n33Var.b, n33Var.a).b();
            synchronized (this.h) {
                uq2 uq2Var = this.n;
                if (uq2Var == null) {
                    this.g.b(zg0.EVENT_ID_ORCAS_ENGINE_COLLECT_SIGNAL_NULL_HOLDER);
                    return "";
                }
                return uq2Var.a(map);
            }
        } finally {
        }
    }

    @Override // defpackage.yt4
    public final defpackage.my1 a(Context context) {
        return wx4.K(new defpackage.pa0(7, this, context), this.e);
    }

    @Override // defpackage.yt4
    public final defpackage.my1 a(Context context, String str, View view, Activity activity) {
        return wx4.K(new hx4(this, context, str, view, activity, 0), this.e);
    }

    @Override // defpackage.yt4
    public final defpackage.my1 a() {
        if (this.m) {
            return c();
        }
        final int i = 0;
        defpackage.s2 s2VarR = wx4.R(j41.s(((fy2) this.d).a()).r(Throwable.class, new vj4(11), this.e), new dm(this) { // from class: jx4
            public final /* synthetic */ vq2 b;

            {
                this.b = this;
            }

            @Override // defpackage.dm
            public final my1 apply(Object obj) {
                int i2 = i;
                vq2 vq2Var = this.b;
                switch (i2) {
                    case 0:
                        return vq2Var.a((b92) obj);
                    default:
                        return vq2Var.b((Throwable) obj);
                }
            }
        }, this.e);
        final int i2 = 1;
        defpackage.d0 d0Var = new defpackage.d0(s2VarR, Throwable.class, new dm(this) { // from class: jx4
            public final /* synthetic */ vq2 b;

            {
                this.b = this;
            }

            @Override // defpackage.dm
            public final my1 apply(Object obj) {
                int i22 = i2;
                vq2 vq2Var = this.b;
                switch (i22) {
                    case 0:
                        return vq2Var.a((b92) obj);
                    default:
                        return vq2Var.b((Throwable) obj);
                }
            }
        });
        s2VarR.a(d0Var, defpackage.ll0.K(ep0.a, d0Var));
        return d0Var;
    }

    public final void a(no4 no4Var, byte[] bArr, boolean z) {
        n33 n33Var = this.g;
        o23 o23Var = new o23(zg0.EVENT_ID_ORCAS_ENGINE_INIT_VM_LOAD, n33Var.b, n33Var.a);
        try {
            try {
                o23Var.b();
                synchronized (this.h) {
                    this.n = uq2.a(no4Var, bArr, z);
                }
                o23Var.a();
            } catch (cr4 e) {
                e = e;
                o23Var.a(e);
                throw new defpackage.x70("r: 2", e);
            } catch (st4 e2) {
                e = e2;
                o23Var.a(e);
                throw new defpackage.x70("r: 2", e);
            } catch (Throwable th) {
                o23Var.a(th);
                throw th;
            }
        } catch (Throwable th2) {
            o23Var.a();
            throw th2;
        }
    }

    public final void a(Map map, Context context, View view, Activity activity, String str) {
        tw2 tw2Var = this.f;
        tw2Var.getClass();
        HashMap map2 = new HashMap();
        Iterator it = tw2Var.a.iterator();
        while (it.hasNext()) {
            ((sw4) it.next()).b(map2);
        }
        map.putAll(map2);
        a(map);
        map.put("f", "c");
        map.put("ctx", context);
        map.put("view", view);
        map.put("act", activity);
        map.put("bds", str);
    }

    public final void a(Map map, Context context) {
        tw2 tw2Var = this.f;
        tw2Var.getClass();
        HashMap map2 = new HashMap();
        Iterator it = tw2Var.a.iterator();
        while (it.hasNext()) {
            ((sw4) it.next()).a(map2);
        }
        map.putAll(map2);
        a(map);
        map.put("f", "q");
        map.put("ctx", context);
    }

    public final /* synthetic */ Void a(byte[] bArr) {
        a((no4) this.b.get(), bArr, true);
        return null;
    }

    public final defpackage.my1 a(b92 b92Var) {
        if (b92Var != null) {
            f25 f25Var = this.a;
            yo4 yo4VarO = b92Var.o();
            fe1 fe1Var = (fe1) f25Var;
            synchronized (fe1Var.n) {
                tr4 tr4Var = fe1Var.q;
                tr4Var.b();
                o5 o5Var = (o5) tr4Var.b;
                RandomAccess randomAccess = o5Var.experimentIds_;
                if (!((j) randomAccess).a) {
                    g41 g41Var = (g41) randomAccess;
                    o5Var.experimentIds_ = g41Var.a(g41Var.c * 2);
                }
                em4.a(yo4VarO, o5Var.experimentIds_);
            }
        }
        if (this.c.b(b92Var)) {
            fy2 fy2Var = (fy2) this.d;
            return wx4.Q(fy2Var.e.a(zg0.EVENT_ID_ORCAS_STORAGE_GET_PROGRAM_BYTECODE, fy2Var.b.a()), new gx4(this, 0), ep0.a);
        }
        this.g.b(zg0.EVENT_ID_ORCAS_ENGINE_INIT_SKIP_INVALID_METADATA);
        throw new defpackage.x70(1);
    }
}
