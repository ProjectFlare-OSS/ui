package ads_mobile_sdk;

import android.os.Bundle;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sv extends defpackage.ge0 {
    public fw a;
    public Object b;
    public yc2 c;
    public fw d;
    public Bundle e;
    public boolean f;
    public /* synthetic */ Object g;
    public final /* synthetic */ fw h;
    public int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv(fw fwVar, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.h = fwVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.g = obj;
        this.i |= Integer.MIN_VALUE;
        return fw.a(this.h, false, false, (defpackage.ee0) this);
    }
}
