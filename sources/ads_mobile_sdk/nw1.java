package ads_mobile_sdk;

import android.view.View;
import defpackage.xq4;
import defpackage.y44;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nw1 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ ya1 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ om0 c;
    public final /* synthetic */ String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw1(ya1 ya1Var, View view, om0 om0Var, String str) {
        super(0);
        this.a = ya1Var;
        this.b = view;
        this.c = om0Var;
        this.d = str;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        ya1 ya1Var = this.a;
        View view = this.b;
        om0 om0Var = this.c;
        String str = this.d;
        Iterator it = ya1Var.e.values().iterator();
        while (it.hasNext()) {
            r4 r4Var = (r4) ((xq4) it.next());
            if (!r4Var.f) {
                r4Var.b.a(view, om0Var, str);
            }
        }
        ya1Var.f.a(view, om0Var, str);
        return y44.a;
    }
}
