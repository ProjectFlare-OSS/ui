package ads_mobile_sdk;

import defpackage.mr4;
import defpackage.tu4;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kk2 {
    public final x a;
    public final tu4 b;
    public final mr4 c;

    public kk2(x xVar, tu4 tu4Var, mr4 mr4Var) {
        xVar.getClass();
        tu4Var.getClass();
        mr4Var.getClass();
        this.a = xVar;
        this.b = tu4Var;
        this.c = mr4Var;
    }

    public static o82 a(kk2 kk2Var, iq0 iq0Var, List list, e33 e33Var) {
        kk2Var.getClass();
        iq0Var.getClass();
        list.getClass();
        e33Var.getClass();
        mr4 mr4Var = kk2Var.c;
        tu4 tu4Var = kk2Var.b;
        mr4Var.getClass();
        tu4Var.getClass();
        n82 n82Var = new n82();
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        o82 o82Var = new o82(iq0Var, list, uuidRandomUUID, e33Var, n82Var, mr4Var, tu4Var, 0, null, true, 1280);
        n82Var.a.set(o82Var);
        c33.a(c33.b(), null);
        c33.a(c33.b(), o82Var);
        o82Var.k.x = kk2Var.a.c() ? mq0.PROCESS_STATE_BACKGROUND : mq0.PROCESS_STATE_FOREGROUND;
        return o82Var;
    }
}
