package ads_mobile_sdk;

import defpackage.yc2;
import java.io.Closeable;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a9 extends defpackage.ge0 {
    public n9 a;
    public Object b;
    public Object c;
    public Closeable d;
    public Object e;
    public Serializable f;
    public Object g;
    public yc2 h;
    public /* synthetic */ Object i;
    public final /* synthetic */ n9 j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9(n9 n9Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.j = n9Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Integer.MIN_VALUE;
        return n9.a(this.j, (defpackage.xh2) null, this);
    }
}
