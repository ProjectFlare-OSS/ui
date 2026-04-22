package defpackage;

import ads_mobile_sdk.b92;
import ads_mobile_sdk.bv2;
import ads_mobile_sdk.ev2;
import ads_mobile_sdk.je;
import ads_mobile_sdk.lx2;
import ads_mobile_sdk.q73;
import ads_mobile_sdk.zh0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xj4 implements m91 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xj4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.m91
    public final Object apply(Object obj) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return bv2.a((fz4) obj2, (Void) obj);
            case 1:
                return ((ev2) obj2).a((fz4) obj);
            case 2:
                return ((je) obj2).a((String) obj);
            case 3:
                return ((lx2) obj2).a((b92) obj);
            case 4:
                return Boolean.valueOf(((vr4) obj2).a((b92) obj));
            default:
                return ((q73) obj2).a((zh0) obj);
        }
    }
}
