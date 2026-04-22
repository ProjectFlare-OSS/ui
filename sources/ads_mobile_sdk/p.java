package ads_mobile_sdk;

import android.app.Activity;
import android.view.View;
import defpackage.bn4;
import defpackage.dk4;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p extends ru2 {
    public final Activity f;
    public final View g;

    public p(dk4 dk4Var, bn4 bn4Var, View view, Activity activity, n33 n33Var) {
        super("S3t48osTiPXCAgrl8tK84/1Q3drso8VS/Xchq/iyPeJkFBDd8H0ICWcJLH/yEcl+", "hde+VKm68JNIZHSE341dwTlHISX/F/xG7jl8EGC1AHk=", dk4Var, bn4Var, n33Var.a(zg0.EVENT_ID_ACTIVITY_SIGNALS_TASK));
        this.g = view;
        this.f = activity;
    }

    @Override // ads_mobile_sdk.ru2
    public final void a(Method method, dk4 dk4Var) {
        Object[] objArr = (Object[]) method.invoke("", this.g, this.f);
        objArr.getClass();
        synchronized (dk4Var) {
            long jLongValue = ((Long) objArr[0]).longValue();
            dk4Var.b();
            ib ibVar = (ib) dk4Var.b;
            ibVar.bitField1_ |= 67108864;
            ibVar.activityIntentSignal_ = jLongValue;
            long jLongValue2 = ((Long) objArr[1]).longValue();
            dk4Var.b();
            ib ibVar2 = (ib) dk4Var.b;
            ibVar2.bitField1_ |= 134217728;
            ibVar2.activityStackSizeSignal_ = jLongValue2;
            String str = (String) objArr[2];
            dk4Var.b();
            ib ibVar3 = (ib) dk4Var.b;
            ibVar3.getClass();
            str.getClass();
            ibVar3.bitField1_ |= 268435456;
            ibVar3.activityNameSignal_ = str;
        }
    }
}
