package ads_mobile_sdk;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b53 extends defpackage.ge0 {
    public h53 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ h53 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b53(h53 h53Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.c = h53Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return h53.a(this.c, (View) null, (defpackage.ee0) this);
    }
}
