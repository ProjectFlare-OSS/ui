package ads_mobile_sdk;

import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wu extends defpackage.ge0 {
    public fw a;
    public yc2 b;
    public com.google.gson.a c;
    public com.google.gson.a d;
    public /* synthetic */ Object e;
    public final /* synthetic */ fw f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu(fw fwVar, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.f = fwVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return fw.d(this.f, this);
    }
}
