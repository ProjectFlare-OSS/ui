package ads_mobile_sdk;

import android.content.Context;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.bn4;
import defpackage.dk4;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tf0 extends ru2 {
    public final Context f;

    public tf0(dk4 dk4Var, bn4 bn4Var, Context context, n33 n33Var) {
        super("rVd8tSKE6JU216ItZvzwSuKkzIvL2iLMrGPuuxPkyCqs3QLcy0E7wqIoVMlYjCOb", "myIwiIxF9eH9eBSDTgNHJKzMG62pO56h5y9erXynuIU=", dk4Var, bn4Var, n33Var.a(zg0.EVENT_ID_DYNAMIC_DEVICE_SIGNALS_TASK));
        this.f = context;
    }

    @Override // ads_mobile_sdk.ru2
    public final void a(Method method, dk4 dk4Var) {
        Object[] objArr = (Object[]) method.invoke("", this.f);
        objArr.getClass();
        synchronized (dk4Var) {
            try {
                long jIntValue = ((Integer) objArr[0]).intValue();
                dk4Var.b();
                ib ibVar = (ib) dk4Var.b;
                ibVar.bitField1_ |= 2097152;
                ibVar.batteryTemperatureSignal_ = jIntValue;
                long jIntValue2 = ((Integer) objArr[1]).intValue();
                dk4Var.b();
                ib ibVar2 = (ib) dk4Var.b;
                ibVar2.bitField0_ |= 16;
                ibVar2.btsSignal_ = jIntValue2;
                long jIntValue3 = ((Integer) objArr[2]).intValue();
                dk4Var.b();
                ib ibVar3 = (ib) dk4Var.b;
                ibVar3.bitField0_ |= 32;
                ibVar3.btlSignal_ = jIntValue3;
                long jIntValue4 = ((Integer) objArr[3]).intValue();
                dk4Var.b();
                ib ibVar4 = (ib) dk4Var.b;
                ibVar4.bitField2_ |= 8388608;
                ibVar4.bootCountSignal_ = jIntValue4;
                Boolean bool = (Boolean) objArr[4];
                if (bool == null) {
                    ub ubVar = ub.ENUM_FAILURE;
                    dk4Var.b();
                    ib ibVar5 = (ib) dk4Var.b;
                    ibVar5.getClass();
                    ibVar5.adbEnabledSignal_ = ubVar.a;
                    ibVar5.bitField1_ |= 2048;
                } else {
                    ub ubVar2 = bool.booleanValue() ? ub.ENUM_TRUE : ub.ENUM_FALSE;
                    dk4Var.b();
                    ib ibVar6 = (ib) dk4Var.b;
                    ibVar6.getClass();
                    ibVar6.adbEnabledSignal_ = ubVar2.a;
                    ibVar6.bitField1_ |= 2048;
                }
                Boolean bool2 = (Boolean) objArr[5];
                if (bool2 == null) {
                    ub ubVar3 = ub.ENUM_FAILURE;
                    dk4Var.b();
                    ib ibVar7 = (ib) dk4Var.b;
                    ibVar7.getClass();
                    ibVar7.usbConnectedSignal_ = ubVar3.a;
                    ibVar7.bitField1_ |= UserMetadata.MAX_ATTRIBUTE_SIZE;
                } else {
                    ub ubVar4 = bool2.booleanValue() ? ub.ENUM_TRUE : ub.ENUM_FALSE;
                    dk4Var.b();
                    ib ibVar8 = (ib) dk4Var.b;
                    ibVar8.getClass();
                    ibVar8.usbConnectedSignal_ = ubVar4.a;
                    ibVar8.bitField1_ |= UserMetadata.MAX_ATTRIBUTE_SIZE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
