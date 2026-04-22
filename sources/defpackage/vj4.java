package defpackage;

import ads_mobile_sdk.bv2;
import ads_mobile_sdk.oz0;
import ads_mobile_sdk.p73;
import ads_mobile_sdk.q73;
import ads_mobile_sdk.rq2;
import ads_mobile_sdk.u82;
import ads_mobile_sdk.vq2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vj4 implements m91 {
    public final /* synthetic */ int a;

    public /* synthetic */ vj4(int i) {
        this.a = i;
    }

    @Override // defpackage.m91
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                return bv2.a((Throwable) obj);
            case 1:
                return p73.RESULT_UNKNOWN;
            case 2:
                return Boolean.FALSE;
            case 3:
                return oz0.a((List) obj);
            case 4:
                return q73.a((Throwable) obj);
            case 5:
                return p73.RESULT_UPDATED;
            case 6:
                return p73.RESULT_FAILURE_INVALID_RESPONSE;
            case 7:
                return p73.RESULT_NOOP_NO_NEW_PROGRAM;
            case 8:
                return rq2.a((Throwable) obj);
            case 9:
                return rq2.b((Boolean) obj);
            case 10:
                return u82.a((mv4) obj);
            default:
                return vq2.a((Throwable) obj);
        }
    }
}
