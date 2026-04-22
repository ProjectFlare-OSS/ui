package ads_mobile_sdk;

import org.chromium.net.CronetEngine;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vz extends defpackage.ge0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public int e;
    public int f;
    public /* synthetic */ Object g;
    public final /* synthetic */ xz h;
    public int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz(xz xzVar, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.h = xzVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.g = obj;
        this.i |= Integer.MIN_VALUE;
        return this.h.a((uv0) null, (CronetEngine) null, this);
    }
}
