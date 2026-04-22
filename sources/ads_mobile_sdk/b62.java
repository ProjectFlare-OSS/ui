package ads_mobile_sdk;

import defpackage.q81;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b62 extends defpackage.ge0 {
    public Object a;
    public Object b;
    public q81 c;
    public b62 d;
    public Iterator e;
    public Iterator f;
    public long g;
    public /* synthetic */ Object h;
    public final /* synthetic */ p72 i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b62(p72 p72Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.i = p72Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Integer.MIN_VALUE;
        return this.i.d(0L, this);
    }
}
