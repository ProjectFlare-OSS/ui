package com.google.android.libraries.ads.mobile.sdk.internal.offline;

import ads_mobile_sdk.b80;
import ads_mobile_sdk.cw1;
import ads_mobile_sdk.eb0;
import ads_mobile_sdk.kt;
import ads_mobile_sdk.sv1;
import ads_mobile_sdk.tv1;
import ads_mobile_sdk.vv1;
import ads_mobile_sdk.xv1;
import ads_mobile_sdk.xz;
import ads_mobile_sdk.zo0;
import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import defpackage.ak0;
import defpackage.as4;
import defpackage.ce0;
import defpackage.es0;
import defpackage.gs0;
import defpackage.mk5;
import defpackage.ny1;
import defpackage.py1;
import defpackage.qy1;
import defpackage.vi4;
import defpackage.wx4;
import defpackage.yx0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class OfflinePingSender extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfflinePingSender(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    @Override // androidx.work.Worker
    public final qy1 g() {
        ak0 ak0Var = this.b.b;
        try {
            vi4.a.getClass();
            vv1 vv1Var = (vv1) ((b80) ((vi4) zo0.c.getValue())).v2.get();
            vv1Var.getClass();
            mk5.T(vv1Var.a, null, new sv1(vv1Var, new tv1(vv1Var, null), null), 3);
        } catch (Exception unused) {
            Object obj = ak0Var.a.get("OFFLINE_DATABASE_VERSION");
            int iIntValue = obj instanceof Integer ? ((Integer) obj).intValue() : 1;
            Object obj2 = ak0Var.a.get("HTTP_CLIENT_TIMEOUT");
            long jLongValue = obj2 instanceof Long ? ((Long) obj2).longValue() : 20L;
            Object obj3 = ak0Var.a.get("USER_AGENT");
            String str = obj3 instanceof String ? (String) obj3 : null;
            if (str == null) {
                return new ny1();
            }
            kt ktVar = new kt();
            ce0 ce0VarE = wx4.e(new yx0(ktVar.c));
            cw1 cw1Var = new cw1(str);
            int i = es0.d;
            as4.H(jLongValue, gs0.MILLISECONDS);
            Context context = this.a;
            vv1 vv1Var2 = (vv1) new eb0(context, Integer.valueOf(iIntValue), Long.valueOf(jLongValue), cw1Var, new xv1(new xz(null, ktVar, cw1Var, context, null, null)), ce0VarE).g.get();
            vv1Var2.getClass();
            mk5.T(vv1Var2.a, null, new sv1(vv1Var2, new tv1(vv1Var2, null), null), 3);
        }
        return new py1(ak0.c);
    }
}
