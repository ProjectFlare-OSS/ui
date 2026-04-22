package defpackage;

import ads_mobile_sdk.ib;
import ads_mobile_sdk.ru2;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x15 extends ru2 {
    @Override // ads_mobile_sdk.ru2
    public final void a(Method method, dk4 dk4Var) {
        synchronized (dk4Var) {
            dk4Var.b();
            ib ibVar = (ib) dk4Var.b;
            ibVar.getClass();
            ibVar.bitField0_ |= 1;
            ibVar.osVersion_ = "E";
            dk4Var.b();
            ib ibVar2 = (ib) dk4Var.b;
            ibVar2.bitField1_ |= 32;
            ibVar2.cpuSignal_ = 0L;
            dk4Var.b();
            ib ibVar3 = (ib) dk4Var.b;
            ibVar3.getClass();
            ibVar3.bitField2_ |= UserMetadata.MAX_ATTRIBUTE_SIZE;
            ibVar3.deviceModelSignal_ = "D";
        }
        Object[] objArr = (Object[]) method.invoke("", null);
        objArr.getClass();
        synchronized (dk4Var) {
            String str = (String) objArr[0];
            dk4Var.b();
            ib ibVar4 = (ib) dk4Var.b;
            ibVar4.getClass();
            str.getClass();
            ibVar4.bitField0_ |= 1;
            ibVar4.osVersion_ = str;
            long jLongValue = ((Long) objArr[1]).longValue();
            dk4Var.b();
            ib ibVar5 = (ib) dk4Var.b;
            ibVar5.bitField1_ |= 32;
            ibVar5.cpuSignal_ = jLongValue;
            String str2 = (String) objArr[2];
            dk4Var.b();
            ib ibVar6 = (ib) dk4Var.b;
            ibVar6.getClass();
            str2.getClass();
            ibVar6.bitField2_ |= UserMetadata.MAX_ATTRIBUTE_SIZE;
            ibVar6.deviceModelSignal_ = str2;
        }
    }
}
