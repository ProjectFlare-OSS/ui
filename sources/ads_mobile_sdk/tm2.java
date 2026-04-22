package ads_mobile_sdk;

import android.content.Context;
import defpackage.bn4;
import defpackage.dk4;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tm2 extends ru2 {
    public final rw2 f;
    public final Context g;
    public final Map h;

    public tm2(dk4 dk4Var, bn4 bn4Var, rw2 rw2Var, Context context, Map map, n33 n33Var) {
        super("FBwCBrVGe4vzkZ+0XGqe400RGXX/vJre45DqxOkjWF3aV46xN1/A2Kb974xW4Zhi", "auE5m1YrrZbIDta3l8gR87TqzyOC73Ufo1UrbMPjj84=", dk4Var, bn4Var, n33Var.a(zg0.EVENT_ID_SCREEN_SIGNALS_TASK));
        this.f = rw2Var;
        this.g = context;
        this.h = map;
    }

    @Override // ads_mobile_sdk.ru2
    public final void a(Method method, dk4 dk4Var) {
        Integer numValueOf = Integer.valueOf(this.f.ordinal());
        Context context = this.g;
        Object obj = this.h.get("up");
        Boolean bool = Boolean.TRUE;
        if (obj == null) {
            obj = bool;
        }
        Object[] objArr = (Object[]) method.invoke("", numValueOf, context, obj);
        objArr.getClass();
        synchronized (dk4Var) {
            try {
                if (this.f == rw2.QUERY) {
                    Object obj2 = objArr[0];
                    if (obj2 == null) {
                        obj2 = obj;
                    }
                    long jLongValue = ((Long) obj2).longValue();
                    dk4Var.b();
                    ib ibVar = (ib) dk4Var.b;
                    ibVar.bitField0_ |= 33554432;
                    ibVar.uwSignal_ = jLongValue;
                    Object obj3 = objArr[1];
                    long jLongValue2 = ((Long) (obj3 != null ? obj3 : -1L)).longValue();
                    dk4Var.b();
                    ib ibVar2 = (ib) dk4Var.b;
                    ibVar2.bitField0_ |= 67108864;
                    ibVar2.uhSignal_ = jLongValue2;
                }
                long jLongValue3 = ((Long) objArr[2]).longValue();
                dk4Var.b();
                ib ibVar3 = (ib) dk4Var.b;
                ibVar3.bitField0_ |= 2048;
                ibVar3.ornSignal_ = jLongValue3;
                long jLongValue4 = ((Long) objArr[3]).longValue();
                dk4Var.b();
                ib ibVar4 = (ib) dk4Var.b;
                ibVar4.bitField1_ |= 8388608;
                ibVar4.screenStateSignal_ = jLongValue4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
