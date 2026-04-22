package ads_mobile_sdk;

import android.app.ActivityManager;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oc extends defpackage.ge0 {
    public pc a;
    public ActivityManager.MemoryInfo b;
    public ip c;
    public zp0 d;
    public zp0 e;
    public zp0 f;
    public /* synthetic */ Object g;
    public final /* synthetic */ pc h;
    public int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc(pc pcVar, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.h = pcVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.g = obj;
        this.i |= Integer.MIN_VALUE;
        return this.h.a(this);
    }
}
