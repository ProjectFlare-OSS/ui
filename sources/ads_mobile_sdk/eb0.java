package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.ow;
import defpackage.uy4;
import defpackage.vl4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eb0 {
    public e41 a;
    public e41 b;
    public e41 c;
    public cw4 d;
    public e41 e;
    public cw4 f;
    public cw4 g;

    public eb0(Context context, Integer num, Long l, uy4 uy4Var, vl4 vl4Var, defpackage.kf0 kf0Var) {
        a(context, num, l, uy4Var, vl4Var, kf0Var);
    }

    public final void a(Context context, Integer num, Long l, uy4 uy4Var, vl4 vl4Var, defpackage.kf0 kf0Var) {
        this.a = e41.a(context);
        this.b = e41.a(kf0Var);
        this.c = e41.a(num);
        this.d = new jf0(ow.g);
        this.e = e41.a(l);
        this.f = new jf0(new gw1(this.a, this.c, this.e, e41.a(uy4Var)));
        this.g = new jf0(new wv1(this.a, this.b, this.c, this.d, this.f, new jf0(new v73(this.b, e41.a(vl4Var)))));
    }
}
