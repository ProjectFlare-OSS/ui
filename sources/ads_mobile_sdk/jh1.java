package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.PackageManager;
import defpackage.wk4;
import defpackage.xw4;
import defpackage.z34;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jh1 {
    public final Context a;
    public final n33 b;
    public final a c;
    public final String d;

    public jh1(Context context, n33 n33Var, a aVar, j5 j5Var) {
        this.a = context;
        this.b = n33Var;
        this.c = aVar;
        this.d = j5Var.D();
    }

    public final String a(long j) {
        boolean z;
        xw4 xw4VarO = wb.o();
        String str = this.d;
        xw4VarO.b();
        wb wbVar = (wb) xw4VarO.b;
        wbVar.getClass();
        str.getClass();
        wbVar.bitField0_ |= 2;
        wbVar.afmaVersion_ = str;
        xw4VarO.b();
        wb wbVar2 = (wb) xw4VarO.b;
        wbVar2.getClass();
        wbVar2.bitField0_ |= 1;
        wbVar2.adshieldVersion_ = "0.878096153";
        String packageName = this.a.getPackageName();
        xw4VarO.b();
        wb wbVar3 = (wb) xw4VarO.b;
        wbVar3.getClass();
        packageName.getClass();
        wbVar3.bitField0_ |= 8;
        wbVar3.appIdSignal_ = packageName;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        xw4VarO.b();
        wb wbVar4 = (wb) xw4VarO.b;
        wbVar4.bitField0_ |= 4;
        wbVar4.evtTime_ = jCurrentTimeMillis;
        long jCurrentTimeMillis2 = (System.currentTimeMillis() - j) / 1000;
        xw4VarO.b();
        wb wbVar5 = (wb) xw4VarO.b;
        wbVar5.bitField0_ |= 32;
        wbVar5.uptSignal_ = jCurrentTimeMillis2;
        try {
            long j2 = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 0).versionCode;
            xw4VarO.b();
            wb wbVar6 = (wb) xw4VarO.b;
            wbVar6.bitField0_ |= 16;
            wbVar6.vcdSignal_ = j2;
        } catch (PackageManager.NameNotFoundException unused) {
            xw4VarO.b();
            wb wbVar7 = (wb) xw4VarO.b;
            wbVar7.bitField0_ |= 16;
            wbVar7.vcdSignal_ = -1L;
        }
        a aVar = this.c;
        synchronized (aVar) {
            z = aVar.d;
        }
        if (!z) {
            this.c.a();
        }
        wk4 wk4VarA = this.c.a((String) null, ((wb) xw4VarO.a()).a());
        wk4VarA.b();
        ec ecVar = (ec) wk4VarA.b;
        ecVar.getClass();
        ecVar.protoName_ = 4;
        ecVar.bitField0_ |= 2;
        sb sbVar = sb.BITSLICER;
        wk4VarA.b();
        ec ecVar2 = (ec) wk4VarA.b;
        ecVar2.getClass();
        ecVar2.encryptionMethod_ = sbVar.a;
        ecVar2.bitField0_ |= 4;
        return z34.c(true).c(((ec) wk4VarA.a()).a());
    }
}
