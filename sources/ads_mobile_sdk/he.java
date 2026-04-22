package ads_mobile_sdk;

import android.content.Context;
import android.os.Build;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.bn4;
import defpackage.dk4;
import defpackage.ws2;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class he extends ru2 {
    public final Map f;
    public final Context g;
    public final rw2 h;
    public final long i;
    public final long j;

    public he(dk4 dk4Var, bn4 bn4Var, Map map, Context context, rw2 rw2Var, j5 j5Var, n33 n33Var) {
        super("mYkNLLU3JTQsOBTT2kHw3uSje2Ypp8ItrPjWzHjYr/fhBhNMPpFB3uvGd7w6luj5", "BJIs6uN/L/dCtWHuYoz4xvsbnGM7CDF7Cj5nxjPPqOk=", dk4Var, bn4Var, n33Var.a(zg0.EVENT_ID_APP_INFO_SIGNALS_TASK));
        this.g = context;
        this.f = map;
        this.h = rw2Var;
        this.i = j5Var.B();
        this.j = j5Var.F();
    }

    @Override // ads_mobile_sdk.ru2
    public final void a(Method method, dk4 dk4Var) {
        ib ibVar;
        Object[] objArr = (Object[]) method.invoke("", this.g, Integer.valueOf(this.h.ordinal()));
        objArr.getClass();
        String strP = "E";
        try {
            defpackage.my1 my1Var = (defpackage.my1) this.f.get("gs");
            if (my1Var != null && ((Build.VERSION.SDK_INT < 31 || my1Var.isDone()) && (ibVar = (ib) my1Var.get(this.i, TimeUnit.MILLISECONDS)) != null && ibVar.p().length() > 1)) {
                strP = ibVar.p();
            }
        } catch (ClassCastException | InterruptedException | ExecutionException | TimeoutException unused) {
        }
        if (strP.equals("E")) {
            try {
                defpackage.my1 my1Var2 = (defpackage.my1) this.f.get("ai");
                if (my1Var2 != null) {
                    String str = (String) my1Var2.get(this.j, TimeUnit.MILLISECONDS);
                    if (!ws2.a(str)) {
                        strP = str;
                    }
                }
            } catch (ClassCastException | InterruptedException | ExecutionException | TimeoutException unused2) {
            }
        }
        Boolean bool = (Boolean) objArr[5];
        synchronized (dk4Var) {
            try {
                long jLongValue = ((Long) objArr[0]).longValue();
                dk4Var.b();
                ib ibVar2 = (ib) dk4Var.b;
                ibVar2.bitField0_ |= 536870912;
                ibVar2.vcdSignal_ = jLongValue;
                String str2 = (String) objArr[1];
                dk4Var.b();
                ib ibVar3 = (ib) dk4Var.b;
                ibVar3.getClass();
                str2.getClass();
                ibVar3.bitField0_ |= 268435456;
                ibVar3.vnmSignal_ = str2;
                String str3 = (String) objArr[2];
                dk4Var.b();
                ib ibVar4 = (ib) dk4Var.b;
                ibVar4.getClass();
                str3.getClass();
                ibVar4.bitField1_ |= UserMetadata.MAX_ROLLOUT_ASSIGNMENTS;
                ibVar4.appIdSignal_ = str3;
                String str4 = (String) objArr[3];
                dk4Var.b();
                ib ibVar5 = (ib) dk4Var.b;
                ibVar5.getClass();
                str4.getClass();
                ibVar5.bitField1_ |= 256;
                ibVar5.installerSignal_ = str4;
                String strC = defpackage.dr.f.f().c((byte[]) objArr[4]);
                dk4Var.b();
                ib ibVar6 = (ib) dk4Var.b;
                ibVar6.getClass();
                ibVar6.bitField0_ |= 16777216;
                ibVar6.cerSignal_ = strC;
                dk4Var.b();
                ib ibVar7 = (ib) dk4Var.b;
                ibVar7.getClass();
                strP.getClass();
                ibVar7.bitField0_ |= 4194304;
                ibVar7.intSignal_ = strP;
                if (bool != null) {
                    ub ubVar = bool.booleanValue() ? ub.ENUM_TRUE : ub.ENUM_FALSE;
                    dk4Var.b();
                    ib ibVar8 = (ib) dk4Var.b;
                    ibVar8.getClass();
                    ibVar8.launcherActivityEnabled_ = ubVar.a;
                    ibVar8.bitField2_ |= 32;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
