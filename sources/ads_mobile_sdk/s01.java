package ads_mobile_sdk;

import defpackage.vl4;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s01 extends defpackage.ge0 {
    public Object a;
    public Object b;
    public p23 c;
    public Closeable d;
    public tv0 e;
    public vl4 f;
    public boolean g;
    public /* synthetic */ Object h;
    public final /* synthetic */ t11 i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s01(t11 t11Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.i = t11Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Integer.MIN_VALUE;
        return this.i.a((defpackage.fq1) null, (String) null, this);
    }
}
