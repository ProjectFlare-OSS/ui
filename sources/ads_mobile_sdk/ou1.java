package ads_mobile_sdk;

import android.net.NetworkCapabilities;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.bn4;
import defpackage.dk4;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ou1 extends ru2 {
    public final Map f;

    public ou1(dk4 dk4Var, bn4 bn4Var, Map map, n33 n33Var) {
        super("an6MNVypYlYG1p5g31RgqbT1khK0rjJlbdL7E63wk5wt11PMB+NuJqO4Zcv95sHk", "czBKLyJH+AxuEJm3B81qkoC3iHdTlbe5UGxc3qJ/q8Y=", dk4Var, bn4Var, n33Var.a(zg0.EVENT_ID_NETWORK_SIGNALS_TASK));
        this.f = map;
    }

    @Override // ads_mobile_sdk.ru2
    public final void a(Method method, dk4 dk4Var) {
        Object[] objArr = (Object[]) method.invoke("", (NetworkCapabilities) this.f.get("ntc"), (Long) this.f.get("vs"), (Long) this.f.get("vf"));
        objArr.getClass();
        synchronized (dk4Var) {
            long jLongValue = ((Long) objArr[0]).longValue();
            dk4Var.b();
            ib ibVar = (ib) dk4Var.b;
            ibVar.bitField0_ |= UserMetadata.MAX_ATTRIBUTE_SIZE;
            ibVar.netSignal_ = jLongValue;
            long jLongValue2 = ((Long) objArr[1]).longValue();
            if (jLongValue2 >= 0) {
                dk4Var.b();
                ib ibVar2 = (ib) dk4Var.b;
                ibVar2.bitField2_ |= 2048;
                ibVar2.timeSinceVpnOnMs_ = jLongValue2;
            }
            long jLongValue3 = ((Long) objArr[2]).longValue();
            if (jLongValue3 >= 0) {
                dk4Var.b();
                ib ibVar3 = (ib) dk4Var.b;
                ibVar3.bitField2_ |= 4096;
                ibVar3.adeventToVpnOffMs_ = jLongValue3;
            }
        }
    }
}
