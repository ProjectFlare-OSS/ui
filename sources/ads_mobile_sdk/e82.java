package ads_mobile_sdk;

import ads_mobile_sdk.e82;
import ads_mobile_sdk.p73;
import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import defpackage.dm;
import defpackage.ep0;
import defpackage.fz4;
import defpackage.go4;
import defpackage.j41;
import defpackage.vj4;
import defpackage.wx4;
import defpackage.xk4;
import defpackage.yc4;
import defpackage.yt4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e82 implements fz4 {
    public final xk4 a;
    public final xk4 b;
    public final xk4 c;
    public final boolean d;
    public final long e;

    public e82(xk4 xk4Var, xk4 xk4Var2, xk4 xk4Var3, boolean z, long j) {
        this.a = xk4Var;
        this.b = xk4Var2;
        this.c = xk4Var3;
        this.d = z;
        this.e = j;
    }

    @Override // defpackage.fz4
    public final defpackage.my1 a() {
        boolean z = this.d;
        ep0 ep0Var = ep0.a;
        if (z) {
            final int i = 1;
            final int i2 = 0;
            return wx4.R(wx4.R(j41.s(((q73) this.a.get()).a()).r(Throwable.class, new vj4(i), ep0Var), new dm(this) { // from class: kl4
                public final /* synthetic */ e82 b;

                {
                    this.b = this;
                }

                @Override // defpackage.dm
                public final my1 apply(Object obj) {
                    int i3 = i2;
                    e82 e82Var = this.b;
                    switch (i3) {
                        case 0:
                            return e82Var.a((p73) obj);
                        case 1:
                            return e82Var.a((Boolean) obj);
                        default:
                            return e82Var.b((Boolean) obj);
                    }
                }
            }, ep0Var), new dm(this) { // from class: kl4
                public final /* synthetic */ e82 b;

                {
                    this.b = this;
                }

                @Override // defpackage.dm
                public final my1 apply(Object obj) {
                    int i3 = i;
                    e82 e82Var = this.b;
                    switch (i3) {
                        case 0:
                            return e82Var.a((p73) obj);
                        case 1:
                            return e82Var.a((Boolean) obj);
                        default:
                            return e82Var.b((Boolean) obj);
                    }
                }
            }, ep0Var);
        }
        final int i3 = 2;
        defpackage.s2 s2VarR = wx4.R(j41.s(((go4) this.c.get()).c()).r(Throwable.class, new vj4(i3), ep0Var), new dm(this) { // from class: kl4
            public final /* synthetic */ e82 b;

            {
                this.b = this;
            }

            @Override // defpackage.dm
            public final my1 apply(Object obj) {
                int i32 = i3;
                e82 e82Var = this.b;
                switch (i32) {
                    case 0:
                        return e82Var.a((p73) obj);
                    case 1:
                        return e82Var.a((Boolean) obj);
                    default:
                        return e82Var.b((Boolean) obj);
                }
            }
        }, ep0Var);
        s2VarR.a(new yc4(12, this), ep0Var);
        return s2VarR;
    }

    @Override // defpackage.fz4
    public final defpackage.my1 b(Context context, String str, View view, Activity activity) {
        return ((yt4) this.b.get()).b(context, str, view, activity);
    }

    public final /* synthetic */ void c() {
        ((q73) this.a.get()).a(this.e);
    }

    @Override // defpackage.fz4
    public final String b() {
        return ((yt4) this.b.get()).b();
    }

    public final /* synthetic */ defpackage.my1 b(Boolean bool) {
        return ((yt4) this.b.get()).a();
    }

    @Override // defpackage.fz4
    public final defpackage.my1 a(Context context) {
        return ((yt4) this.b.get()).a(context);
    }

    @Override // defpackage.fz4
    public final defpackage.my1 a(Context context, String str, View view, Activity activity) {
        return ((yt4) this.b.get()).a(context, str, view, activity);
    }

    @Override // defpackage.fz4
    public final void a(InputEvent inputEvent) {
        ((yt4) this.b.get()).a(inputEvent);
    }

    public final /* synthetic */ defpackage.my1 a(p73 p73Var) {
        return ((go4) this.c.get()).c();
    }

    public final /* synthetic */ defpackage.my1 a(Boolean bool) {
        return ((yt4) this.b.get()).a();
    }
}
