package ads_mobile_sdk;

import android.content.Context;
import defpackage.bn4;
import defpackage.dk4;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i82 extends ru2 {
    public final Context f;

    public i82(dk4 dk4Var, bn4 bn4Var, Context context, n33 n33Var) {
        super("EP48ZAbKAeI4iorMlKqGShvxTJCT20W5YY9H0a5MCDW305aV46ANp6W9WxDG4tOJ", "Nx/2mm8Oluh8Uzuhvc83Qfr8Hsq5Co5ggdMpQKZoR0Q=", dk4Var, bn4Var, n33Var.a(zg0.EVENT_ID_PROCESS_INFO_SIGNALS_TASK));
        this.f = context;
    }

    @Override // ads_mobile_sdk.ru2
    public final void a(Method method, dk4 dk4Var) {
        Object[] objArr = (Object[]) method.invoke("", this.f);
        objArr.getClass();
        synchronized (dk4Var) {
            long jLongValue = ((Long) objArr[0]).longValue();
            dk4Var.b();
            ib ibVar = (ib) dk4Var.b;
            ibVar.bitField0_ |= 4;
            ibVar.atvSignal_ = jLongValue;
            long jLongValue2 = ((Long) objArr[1]).longValue();
            dk4Var.b();
            ib ibVar2 = (ib) dk4Var.b;
            ibVar2.bitField1_ |= 4194304;
            ibVar2.processImportanceSignal_ = jLongValue2;
        }
    }
}
