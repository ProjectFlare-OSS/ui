package ads_mobile_sdk;

import defpackage.vl4;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gb0 extends defpackage.ge0 {
    public Object a;
    public Closeable b;
    public Object c;
    public Object d;
    public vl4 e;
    public int f;
    public /* synthetic */ Object g;
    public final /* synthetic */ cc0 h;
    public int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb0(cc0 cc0Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.h = cc0Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.g = obj;
        this.i |= Integer.MIN_VALUE;
        return this.h.a(this);
    }
}
