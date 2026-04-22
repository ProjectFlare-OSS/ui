package ads_mobile_sdk;

import android.content.Context;
import android.os.SystemClock;
import defpackage.mr4;
import defpackage.n95;
import defpackage.ow;
import defpackage.sj4;
import defpackage.zi4;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h4 implements zi4 {
    public final mr4 a;
    public final defpackage.rr b;
    public final Optional c;
    public final eh2 d;
    public final Context e;
    public final rh2 f;
    public final boolean g;
    public final cm0 h;
    public final long i;
    public final boolean j;

    public h4(mr4 mr4Var, defpackage.rr rrVar, Optional optional, eh2 eh2Var, Context context, rh2 rh2Var, boolean z, cm0 cm0Var, long j, boolean z2) {
        mr4Var.getClass();
        rrVar.getClass();
        optional.getClass();
        eh2Var.getClass();
        context.getClass();
        rh2Var.getClass();
        cm0Var.getClass();
        this.a = mr4Var;
        this.b = rrVar;
        this.c = optional;
        this.d = eh2Var;
        this.e = context;
        this.f = rh2Var;
        this.g = z;
        this.h = cm0Var;
        this.i = j;
        this.j = z2;
    }

    @Override // defpackage.zi4
    public final oq0 a() {
        return oq0.AD_REQUEST;
    }

    @Override // defpackage.zi4
    public final Object c(defpackage.ee0 ee0Var) {
        defpackage.d63 d63VarA = this.d.a();
        sj4 sj4Var = dr0.f;
        boolean zA = (n95.b() && this.b.e.getBoolean("_emulatorLiveAds", false)) ? false : d63VarA.a(this.e);
        this.a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        defpackage.rr rrVar = this.b;
        d63VarA.getClass();
        defpackage.z53 z53Var = d63VarA.a;
        rh2 rh2Var = this.f;
        int i = d63VarA.c.a;
        defpackage.mq mqVar = (defpackage.mq) ow.w(this.c);
        return new op0(new g4(rrVar, jElapsedRealtime, defpackage.b63.TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED, defpackage.c63.TAG_FOR_UNDER_AGE_OF_CONSENT_UNSPECIFIED, z53Var, zA, rh2Var, i, mqVar != null ? mqVar.d() : false, this.g, this.h, jElapsedRealtime - this.i, this.j));
    }
}
