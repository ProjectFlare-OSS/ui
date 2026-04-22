package defpackage;

import ads_mobile_sdk.rq2;
import ads_mobile_sdk.u82;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ou4 implements dm {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ou4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.dm
    public final my1 apply(Object obj) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return ((rq2) obj2).a((Boolean) obj);
            default:
                return ((u82) obj2).a((Integer) obj);
        }
    }
}
