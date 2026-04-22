package ads_mobile_sdk;

import defpackage.lw4;
import defpackage.y44;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sn2 implements yi4 {
    public final lw4 a;

    public sn2(lw4 lw4Var) {
        lw4Var.getClass();
        this.a = lw4Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) {
        defpackage.fq1 fq1Var = new defpackage.fq1();
        for (Map.Entry entry : map.entrySet()) {
            fq1Var.w((String) entry.getKey(), (String) entry.getValue());
        }
        Object objA = this.a.a(fq1Var, "sendMessageToNativeJs", ee0Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_SEND_MESSAGE_TO_NATIVE_JS;
    }
}
