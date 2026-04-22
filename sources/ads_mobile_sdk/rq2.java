package ads_mobile_sdk;

import ads_mobile_sdk.b92;
import ads_mobile_sdk.p82;
import ads_mobile_sdk.rq2;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import defpackage.ep0;
import defpackage.ey5;
import defpackage.j41;
import defpackage.kj4;
import defpackage.mu4;
import defpackage.ou4;
import defpackage.sw4;
import defpackage.vj4;
import defpackage.vr4;
import defpackage.wx4;
import defpackage.yt4;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rq2 implements yt4 {
    public final n93 a;
    public final kj4 b;
    public final vr4 c;
    public final n33 d;
    public final ExecutorService e;
    public final AtomicReference f = new AtomicReference("2.878096153.-1");

    public rq2(n93 n93Var, kj4 kj4Var, vr4 vr4Var, n33 n33Var, ExecutorService executorService) {
        this.a = n93Var;
        this.b = kj4Var;
        this.c = vr4Var;
        this.d = n33Var;
        this.e = executorService;
    }

    @Override // defpackage.yt4
    public final defpackage.my1 a() {
        j41 j41VarS = j41.s(this.b.a());
        vj4 vj4Var = new vj4(8);
        ep0 ep0Var = ep0.a;
        final int i = 0;
        defpackage.s2 s2VarR = wx4.R(wx4.Q(j41VarS.r(Throwable.class, vj4Var, ep0Var), new defpackage.m91(this) { // from class: nu4
            public final /* synthetic */ rq2 b;

            {
                this.b = this;
            }

            @Override // defpackage.m91
            public final Object apply(Object obj) {
                boolean zA;
                int i2 = i;
                rq2 rq2Var = this.b;
                switch (i2) {
                    case 0:
                        zA = rq2Var.a((b92) obj);
                        break;
                    default:
                        zA = rq2Var.a((p82) obj);
                        break;
                }
                return Boolean.valueOf(zA);
            }
        }, ep0Var), new ou4(0, this), ep0Var);
        final int i2 = 1;
        return wx4.Q(wx4.Q(s2VarR, new defpackage.m91(this) { // from class: nu4
            public final /* synthetic */ rq2 b;

            {
                this.b = this;
            }

            @Override // defpackage.m91
            public final Object apply(Object obj) {
                boolean zA;
                int i22 = i2;
                rq2 rq2Var = this.b;
                switch (i22) {
                    case 0:
                        zA = rq2Var.a((b92) obj);
                        break;
                    default:
                        zA = rq2Var.a((p82) obj);
                        break;
                }
                return Boolean.valueOf(zA);
            }
        }, ep0Var), new vj4(9), ep0Var);
    }

    public final void b(p82 p82Var) {
        n93 n93Var = this.a;
        n93Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            n93Var.a(n93Var.a(p82Var));
            ((fe1) ((x4) n93Var.c).a).a(3000, System.currentTimeMillis() - jCurrentTimeMillis, null, null);
            new ey5().m(Boolean.TRUE);
            this.f.set("2.878096153." + p82Var.a.r());
        } catch (l93 e) {
            n93Var.c.a(e.a, System.currentTimeMillis() - jCurrentTimeMillis, e);
            throw new defpackage.x70(2);
        } catch (Exception e2) {
            n93Var.c.a(4010, System.currentTimeMillis() - jCurrentTimeMillis, e2);
            throw new defpackage.x70(2);
        }
    }

    public final String c(Context context, String str, View view, Activity activity) {
        String strA;
        sd1 sd1VarA = this.a.a();
        if (sd1VarA == null) {
            this.d.b(zg0.EVENT_ID_DG_ENGINE_NULL_HANDLE);
            return "";
        }
        synchronized (sd1VarA) {
            try {
                ze0 ze0Var = (ze0) sd1VarA.b;
                tw2 tw2Var = ze0Var.b;
                tw2Var.getClass();
                HashMap map = new HashMap();
                Iterator it = tw2Var.a.iterator();
                while (it.hasNext()) {
                    ((sw4) it.next()).b(map);
                }
                ze0Var.a(map);
                map.put("f", "c");
                map.put("ctx", context);
                map.put("cs", str);
                map.put("aid", null);
                map.put("view", view);
                map.put("act", activity);
                byte[] bArrA = sd1VarA.a(map);
                if (sd1VarA.d) {
                    map.clear();
                }
                strA = sd1.a(bArrA);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (strA != null) {
            return strA;
        }
        this.d.b(zg0.EVENT_ID_DG_ENGINE_NULL_CLICK_SIGNALS);
        return "";
    }

    public final String d(Context context, String str, View view, Activity activity) {
        String strA;
        sd1 sd1VarA = this.a.a();
        if (sd1VarA == null) {
            this.d.b(zg0.EVENT_ID_DG_ENGINE_NULL_HANDLE);
            return "";
        }
        synchronized (sd1VarA) {
            try {
                ze0 ze0Var = (ze0) sd1VarA.b;
                tw2 tw2Var = ze0Var.b;
                Context context2 = ze0Var.a;
                tw2Var.getClass();
                HashMap map = new HashMap();
                Iterator it = tw2Var.a.iterator();
                while (it.hasNext()) {
                    ((sw4) it.next()).a(map, context2, null);
                }
                ze0Var.a(map);
                map.put("f", "v");
                map.put("ctx", context);
                map.put("aid", null);
                map.put("view", view);
                map.put("act", activity);
                byte[] bArrA = sd1VarA.a(map);
                if (sd1VarA.d) {
                    map.clear();
                }
                strA = sd1.a(bArrA);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (strA != null) {
            return strA;
        }
        this.d.b(zg0.EVENT_ID_DG_ENGINE_NULL_VIEW_SIGNALS);
        return "";
    }

    @Override // defpackage.yt4
    public final void a(InputEvent inputEvent) {
        sd1 sd1VarA = this.a.a();
        if (sd1VarA == null) {
            this.d.b(zg0.EVENT_ID_DG_ENGINE_NULL_HANDLE);
            return;
        }
        if (inputEvent instanceof MotionEvent) {
            try {
                sd1VarA.a((MotionEvent) inputEvent);
            } catch (l93 e) {
                n33 n33Var = this.d;
                zg0 zg0Var = zg0.EVENT_ID_UNSPECIFIED;
                ((fe1) n33Var.a).a(15004, -1L, e, null);
            }
        }
    }

    @Override // defpackage.yt4
    public final defpackage.my1 a(Context context) {
        return wx4.K(new defpackage.pa0(6, this, context), this.e);
    }

    @Override // defpackage.yt4
    public final defpackage.my1 a(Context context, String str, View view, Activity activity) {
        return wx4.K(new mu4(this, context, str, view, activity, 0), this.e);
    }

    public static /* synthetic */ b92 a(Throwable th) {
        return null;
    }

    public final boolean a(p82 p82Var) {
        if (p82Var != null) {
            File file = p82Var.b;
            if (Build.VERSION.SDK_INT >= 34) {
                file.setReadOnly();
            }
            this.d.a(zg0.EVENT_ID_DG_ENGINE_INIT_VM_LOAD, new defpackage.z73(6, this, p82Var));
            return true;
        }
        throw new defpackage.x70(3);
    }

    public final /* synthetic */ defpackage.my1 a(Boolean bool) {
        return this.b.b();
    }

    public final boolean a(b92 b92Var) {
        if (this.c.b(b92Var) && b92Var != null) {
            return true;
        }
        this.d.b(zg0.EVENT_ID_DG_ENGINE_INIT_SKIP_INVALID_METADATA);
        throw new defpackage.x70(1);
    }

    @Override // defpackage.yt4
    public final defpackage.my1 b(Context context, String str, View view, Activity activity) {
        return wx4.K(new mu4(this, context, str, view, activity, 1), this.e);
    }

    @Override // defpackage.yt4
    public final String b() {
        return (String) this.f.get();
    }

    public final String b(Context context) {
        String strA;
        sd1 sd1VarA = this.a.a();
        if (sd1VarA == null) {
            this.d.b(zg0.EVENT_ID_DG_ENGINE_NULL_HANDLE);
            return "";
        }
        synchronized (sd1VarA) {
            try {
                ze0 ze0Var = (ze0) sd1VarA.b;
                tw2 tw2Var = ze0Var.b;
                tw2Var.getClass();
                HashMap map = new HashMap();
                Iterator it = tw2Var.a.iterator();
                while (it.hasNext()) {
                    ((sw4) it.next()).a(map);
                }
                ze0Var.a(map);
                map.put("f", "q");
                map.put("ctx", context);
                map.put("aid", null);
                byte[] bArrA = sd1VarA.a(map);
                if (sd1VarA.d) {
                    map.clear();
                }
                strA = sd1.a(bArrA);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (strA != null) {
            return strA;
        }
        this.d.b(zg0.EVENT_ID_DG_ENGINE_NULL_QUERY_SIGNALS);
        return "";
    }

    public static /* synthetic */ Void b(Boolean bool) {
        return null;
    }
}
