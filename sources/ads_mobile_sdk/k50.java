package ads_mobile_sdk;

import android.net.Uri;
import android.os.Bundle;
import defpackage.a44;
import defpackage.as4;
import defpackage.mk5;
import defpackage.mr4;
import defpackage.n95;
import defpackage.yi0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k50 extends defpackage.ki0 {
    public final defpackage.kf0 a;
    public final mr4 b;
    public final cm0 c;
    public final iq2 d;
    public final Object e;
    public boolean f;
    public defpackage.ep1 g;
    public long h;
    public long i;
    public String j;
    public yi0 k;
    public defpackage.ki0 l;
    public final defpackage.pp1 m;
    public final List n;

    public k50(defpackage.kf0 kf0Var, mr4 mr4Var, cm0 cm0Var, iq2 iq2Var) {
        defpackage.pp1 pp1Var;
        kf0Var.getClass();
        mr4Var.getClass();
        cm0Var.getClass();
        iq2Var.getClass();
        this.a = kf0Var;
        this.b = mr4Var;
        this.c = cm0Var;
        this.d = iq2Var;
        this.e = new Object();
        int i = defpackage.es0.d;
        this.h = 0L;
        this.i = 0L;
        try {
            pp1Var = (defpackage.pp1) new com.google.gson.a().d(cm0Var.W(), new a44(defpackage.pp1.class));
        } catch (Exception e) {
            r33.a(e);
            pp1Var = null;
        }
        this.m = pp1Var == null ? new defpackage.pp1() : pp1Var;
        this.n = this.c.s();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.k50 r6, java.lang.String r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.k50.a(ads_mobile_sdk.k50, java.lang.String, ee0):java.lang.Object");
    }

    @Override // defpackage.ki0
    public final void extraCallback(String str, Bundle bundle) {
        defpackage.ki0 ki0Var;
        str.getClass();
        synchronized (this.e) {
            ki0Var = this.l;
        }
        if (ki0Var != null) {
            ki0Var.extraCallback(str, bundle);
        }
    }

    @Override // defpackage.ki0
    public final Bundle extraCallbackWithResult(String str, Bundle bundle) {
        defpackage.ki0 ki0Var;
        str.getClass();
        synchronized (this.e) {
            ki0Var = this.l;
        }
        if (ki0Var != null) {
            return ki0Var.extraCallbackWithResult(str, bundle);
        }
        return null;
    }

    @Override // defpackage.ki0
    public final void onActivityResized(int i, int i2, Bundle bundle) {
        defpackage.ki0 ki0Var;
        bundle.getClass();
        synchronized (this.e) {
            ki0Var = this.l;
        }
        if (ki0Var != null) {
            ki0Var.onActivityResized(i, i2, bundle);
        }
    }

    @Override // defpackage.ki0
    public final void onMessageChannelReady(Bundle bundle) {
        synchronized (this.e) {
            this.f = false;
            defpackage.ki0 ki0Var = this.l;
            if (ki0Var != null) {
                ki0Var.onMessageChannelReady(bundle);
            }
        }
    }

    @Override // defpackage.ki0
    public final void onNavigationEvent(int i, Bundle bundle) {
        long j;
        synchronized (this.e) {
            try {
                this.f = false;
                defpackage.ki0 ki0Var = this.l;
                if (ki0Var != null) {
                    ki0Var.onNavigationEvent(i, bundle);
                }
                int i2 = defpackage.es0.d;
                this.b.getClass();
                this.h = as4.H(System.currentTimeMillis(), defpackage.gs0.MILLISECONDS);
                if (this.n.contains(String.valueOf(i))) {
                    long j2 = this.h;
                    cm0 cm0Var = this.c;
                    cm0Var.getClass();
                    if (((Boolean) cm0Var.a("gads:pact_polling_forever:enabled", Boolean.FALSE, vl.b)).booleanValue()) {
                        j = defpackage.es0.b;
                    } else {
                        cm0 cm0Var2 = this.c;
                        cm0Var2.getClass();
                        j = ((defpackage.es0) cm0Var2.a("gads:pact_polling_duration_ms", new defpackage.es0(as4.G(60, defpackage.gs0.SECONDS)), vl.j)).a;
                    }
                    this.i = defpackage.es0.h(j2, j);
                    defpackage.ep1 ep1Var = this.g;
                    if (ep1Var == null || ep1Var.K()) {
                        defpackage.kf0 kf0Var = this.a;
                        h50 h50Var = new h50(this, null);
                        defpackage.zv0 zv0Var = defpackage.zv0.a;
                        kf0Var.getClass();
                        this.g = mk5.T(kf0Var, zv0Var, new q33(h50Var, null), 2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ki0
    public final void onPostMessage(String str, Bundle bundle) {
        defpackage.fq1 fq1Var;
        defpackage.ki0 ki0Var;
        str.getClass();
        try {
            fq1Var = (defpackage.fq1) new com.google.gson.a().d(str, new a44(defpackage.fq1.class));
        } catch (Exception e) {
            List list = n95.a(e, e).s;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getName();
            }
            list.add(message);
            fq1Var = null;
        }
        if (fq1Var != null && xc1.a(fq1Var, "gpa", -1) == 0) {
            synchronized (this.e) {
                this.f = true;
            }
            a(xc1.a(fq1Var, "paw_id", ""));
        }
        synchronized (this.e) {
            ki0Var = this.l;
        }
        if (ki0Var != null) {
            ki0Var.onPostMessage(str, bundle);
        }
    }

    @Override // defpackage.ki0
    public final void onRelationshipValidationResult(int i, Uri uri, boolean z, Bundle bundle) {
        defpackage.ki0 ki0Var;
        uri.getClass();
        synchronized (this.e) {
            ki0Var = this.l;
        }
        if (ki0Var != null) {
            ki0Var.onRelationshipValidationResult(i, uri, z, bundle);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.k50 r11, defpackage.ee0 r12) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.k50.a(ads_mobile_sdk.k50, ee0):java.lang.Object");
    }

    public final void a(String str) {
        synchronized (this.e) {
            defpackage.fq1 fq1Var = new defpackage.fq1();
            fq1Var.t("eids", this.m);
            fq1Var.v("gsppack", Boolean.TRUE);
            fq1Var.w("fpt", String.valueOf(defpackage.es0.e(this.h)));
            yi0 yi0Var = this.k;
            if (yi0Var != null) {
                yi0Var.a(fq1Var.toString());
                defpackage.kf0 kf0Var = this.a;
                j50 j50Var = new j50(this, str, null);
                defpackage.zv0 zv0Var = defpackage.zv0.a;
                kf0Var.getClass();
                mk5.T(kf0Var, zv0Var, new q33(j50Var, null), 2);
            } else {
                defpackage.um1.w("session");
                throw null;
            }
        }
    }
}
