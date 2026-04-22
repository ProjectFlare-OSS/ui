package ads_mobile_sdk;

import defpackage.bn4;
import defpackage.dk4;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wg0 extends ru2 {
    public final j5 f;

    public wg0(dk4 dk4Var, bn4 bn4Var, j5 j5Var, n33 n33Var) {
        super("DT6puODPTurcN0FGgT+lzzb8wTuUbAn2gAUcZ3yLHYw9vbnPLjvdL0to60U6OKAT", "SdRAjNUZH570jix8MgyCpHD7Ujx44QWR2NH3PKlrmgQ=", dk4Var, bn4Var, n33Var.a(zg0.EVENT_ID_ENV_VERSION_SIGNALS_TASK));
        this.f = j5Var;
    }

    @Override // ads_mobile_sdk.ru2
    public final void a(Method method, dk4 dk4Var) {
        Object[] objArr = (Object[]) method.invoke("", this.f.D());
        objArr.getClass();
        synchronized (dk4Var) {
            String str = (String) objArr[0];
            dk4Var.b();
            ib ibVar = (ib) dk4Var.b;
            ibVar.getClass();
            str.getClass();
            ibVar.bitField0_ |= 2;
            ibVar.afmaVersion_ = str;
            String str2 = (String) objArr[1];
            dk4Var.b();
            ib ibVar2 = (ib) dk4Var.b;
            ibVar2.getClass();
            str2.getClass();
            ibVar2.bitField2_ |= 262144;
            ibVar2.adshieldVersion_ = str2;
        }
    }
}
