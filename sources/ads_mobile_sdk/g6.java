package ads_mobile_sdk;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.as4;
import defpackage.bs3;
import defpackage.cw0;
import defpackage.ei4;
import defpackage.gm4;
import defpackage.hq4;
import defpackage.i04;
import defpackage.ji4;
import defpackage.mn4;
import defpackage.s82;
import defpackage.sy4;
import defpackage.tn4;
import defpackage.vp4;
import defpackage.y44;
import defpackage.zv4;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g6 extends lz0 {
    public final Context c;
    public final cm0 d;
    public final dr0 e;
    public final x f;
    public final kt g;
    public final String h;
    public final kk2 i;
    public c5 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6(Context context, cm0 cm0Var, dr0 dr0Var, x xVar, kt ktVar, String str, kk2 kk2Var) {
        super(iq0.CUI_NAME_SDKINIT_INIT_SPAM, 2);
        context.getClass();
        cm0Var.getClass();
        dr0Var.getClass();
        xVar.getClass();
        ktVar.getClass();
        str.getClass();
        kk2Var.getClass();
        this.c = context;
        this.d = cm0Var;
        this.e = dr0Var;
        this.f = xVar;
        this.g = ktVar;
        this.h = str;
        this.i = kk2Var;
    }

    public final String a(List list, View view) {
        String queryParameter;
        String strA;
        list.getClass();
        if ((list instanceof Collection) && list.isEmpty()) {
            return "";
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            dr0 dr0Var = this.e;
            dr0Var.getClass();
            uri.getClass();
            if (dr0Var.b(uri) && dr0Var.a(uri) && ((queryParameter = uri.getQueryParameter("ms")) == null || bs3.U(queryParameter))) {
                kk2 kk2Var = this.i;
                iq0 iq0Var = iq0.CUI_NAME_CLICK_SIGNALS;
                e33 e33Var = new e33(new qd2(), new e91(), new eg2(), new o6());
                p23 p23Var = c33.b().a;
                cw0 cw0Var = cw0.a;
                if (p23Var == null) {
                    o82 o82VarA = kk2.a(kk2Var, iq0Var, cw0Var, e33Var);
                    try {
                        strA = b().a.a(c(), a(list), view, this.f.b());
                        defpackage.t83.g(o82VarA, null);
                    } catch (Throwable th) {
                        try {
                            o82VarA.b(th);
                            if (th instanceof gm4) {
                                throw th;
                            }
                            o82VarA.a(th);
                            if (th instanceof i04) {
                                throw new xq0(th);
                            }
                            if (th instanceof CancellationException) {
                                throw new vo0(th);
                            }
                            if (th instanceof tp0) {
                                throw th;
                            }
                            throw new bp0(th);
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                defpackage.t83.g(o82VarA, th2);
                                throw th3;
                            }
                        }
                    }
                } else {
                    p23 p23VarA = c33.a(iq0Var, cw0Var, true);
                    try {
                        strA = b().a.a(c(), a(list), view, this.f.b());
                        defpackage.t83.g(p23VarA, null);
                    } catch (Throwable th4) {
                        try {
                            p23VarA.b(th4);
                            if (th4 instanceof gm4) {
                                throw th4;
                            }
                            p23VarA.a(th4);
                            if (th4 instanceof i04) {
                                throw new xq0(th4);
                            }
                            if (th4 instanceof CancellationException) {
                                throw new vo0(th4);
                            }
                            if (th4 instanceof tp0) {
                                throw th4;
                            }
                            throw new bp0(th4);
                        } catch (Throwable th5) {
                            try {
                                throw th5;
                            } catch (Throwable th6) {
                                defpackage.t83.g(p23VarA, th5);
                                throw th6;
                            }
                        }
                    }
                }
                strA.getClass();
                return strA;
            }
        }
        return "";
    }

    public final String b(List list, View view) {
        String strB;
        list.getClass();
        if ((list instanceof Collection) && list.isEmpty()) {
            return "";
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (this.e.b((Uri) it.next())) {
                kk2 kk2Var = this.i;
                iq0 iq0Var = iq0.CUI_NAME_VIEW_SIGNALS;
                e33 e33Var = new e33(new qd2(), new e91(), new eg2(), new o6());
                p23 p23Var = c33.b().a;
                cw0 cw0Var = cw0.a;
                if (p23Var == null) {
                    o82 o82VarA = kk2.a(kk2Var, iq0Var, cw0Var, e33Var);
                    try {
                        c5 c5VarB = b();
                        strB = c5VarB.a.b(c(), a(list), view, this.f.b());
                        defpackage.t83.g(o82VarA, null);
                    } catch (Throwable th) {
                        try {
                            o82VarA.b(th);
                            if (th instanceof gm4) {
                                throw th;
                            }
                            o82VarA.a(th);
                            if (th instanceof i04) {
                                throw new xq0(th);
                            }
                            if (th instanceof CancellationException) {
                                throw new vo0(th);
                            }
                            if (th instanceof tp0) {
                                throw th;
                            }
                            throw new bp0(th);
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                defpackage.t83.g(o82VarA, th2);
                                throw th3;
                            }
                        }
                    }
                } else {
                    p23 p23VarA = c33.a(iq0Var, cw0Var, true);
                    try {
                        c5 c5VarB2 = b();
                        strB = c5VarB2.a.b(c(), a(list), view, this.f.b());
                        defpackage.t83.g(p23VarA, null);
                    } catch (Throwable th4) {
                        try {
                            p23VarA.b(th4);
                            if (th4 instanceof gm4) {
                                throw th4;
                            }
                            p23VarA.a(th4);
                            if (th4 instanceof i04) {
                                throw new xq0(th4);
                            }
                            if (th4 instanceof CancellationException) {
                                throw new vo0(th4);
                            }
                            if (th4 instanceof tp0) {
                                throw th4;
                            }
                            throw new bp0(th4);
                        } catch (Throwable th5) {
                            try {
                                throw th5;
                            } catch (Throwable th6) {
                                defpackage.t83.g(p23VarA, th5);
                                throw th6;
                            }
                        }
                    }
                }
                strB.getClass();
                return strB;
            }
        }
        return "";
    }

    public final Context c() {
        Activity activityB = this.f.b();
        return activityB != null ? activityB : this.c;
    }

    @Override // ads_mobile_sdk.lz0
    public final Object e(defpackage.ee0 ee0Var) {
        c5 c5Var;
        Context context = this.c;
        jt jtVar = this.g.c;
        vp4 vp4Var = this.d.u;
        vp4Var.getClass();
        mn4 mn4VarM = j5.M();
        mn4VarM.getClass();
        i5 i5Var = i5.GMA;
        i5Var.getClass();
        mn4VarM.b();
        j5 j5Var = (j5) mn4VarM.b;
        j5Var.getClass();
        j5Var.hostType_ = i5Var.getNumber();
        j5Var.bitField0_ |= 64;
        Boolean bool = Boolean.TRUE;
        fl flVar = vl.b;
        boolean zBooleanValue = ((Boolean) vp4Var.a("gads:ad_spam_gass_call:enabled", bool, flVar)).booleanValue();
        mn4VarM.b();
        j5 j5Var2 = (j5) mn4VarM.b;
        j5Var2.bitField0_ |= UserMetadata.MAX_ROLLOUT_ASSIGNMENTS;
        j5Var2.enableGassClient_ = zBooleanValue;
        boolean zBooleanValue2 = ((Boolean) vp4Var.a("gads:as_af:enabled", bool, flVar)).booleanValue();
        mn4VarM.b();
        j5 j5Var3 = (j5) mn4VarM.b;
        j5Var3.bitField0_ |= 4;
        j5Var3.allowFallback_ = zBooleanValue2;
        Boolean bool2 = Boolean.FALSE;
        boolean zBooleanValue3 = ((Boolean) vp4Var.a("gads:as_afsp:enabled", bool2, flVar)).booleanValue();
        mn4VarM.b();
        j5 j5Var4 = (j5) mn4VarM.b;
        j5Var4.bitField0_ |= 8;
        j5Var4.allowFallbackToStaticProgram_ = zBooleanValue3;
        boolean zBooleanValue4 = ((Boolean) vp4Var.a("gads:as_fisp:enabled", bool2, flVar)).booleanValue();
        mn4VarM.b();
        j5 j5Var5 = (j5) mn4VarM.b;
        j5Var5.bitField0_ |= 16;
        j5Var5.forceInitializeWithStaticProgram_ = zBooleanValue4;
        y5 y5VarA = y5.a(((Number) vp4Var.a("gads:as_rav", 1, vl.f)).intValue());
        if (y5VarA == null) {
            y5VarA = y5.ADSHIELD_VERSION_1;
        }
        y5VarA.getClass();
        mn4VarM.b();
        j5 j5Var6 = (j5) mn4VarM.b;
        j5Var6.getClass();
        j5Var6.requestedAdshieldVersion_ = y5VarA.a;
        j5Var6.bitField0_ |= 1;
        tn4 tn4VarT = ie1.t();
        tn4VarT.getClass();
        tl tlVar = vl.o;
        String str = (String) vp4Var.a("gads:as_rcs", "https://pagead2.googlesyndication.com/pagead/ping?e=2&f=1", tlVar);
        str.getClass();
        tn4VarT.b();
        ie1 ie1Var = (ie1) tn4VarT.b;
        ie1Var.getClass();
        ie1Var.bitField0_ |= 1;
        ie1Var.remoteCaptureServiceUrl_ = str;
        float fFloatValue = ((Number) vp4Var.a("gads:as_lsr", Float.valueOf(0.01f), vl.e)).floatValue();
        tn4VarT.b();
        ie1 ie1Var2 = (ie1) tn4VarT.b;
        ie1Var2.bitField0_ |= 2;
        ie1Var2.logSampleRate_ = fFloatValue;
        ol olVar = vl.d;
        long jLongValue = ((Number) vp4Var.a("gads:as_lbs", 1000L, olVar)).longValue();
        tn4VarT.b();
        ie1 ie1Var3 = (ie1) tn4VarT.b;
        ie1Var3.bitField0_ |= 4;
        ie1Var3.logBufferSize_ = jLongValue;
        int i = defpackage.es0.d;
        defpackage.gs0 gs0Var = defpackage.gs0.MINUTES;
        long jLongValue2 = ((Number) vp4Var.a("gads:as_li_ms", Long.valueOf(defpackage.es0.e(as4.G(1, gs0Var))), olVar)).longValue();
        tn4VarT.b();
        ie1 ie1Var4 = (ie1) tn4VarT.b;
        ie1Var4.bitField0_ |= 8;
        ie1Var4.logIntervalMs_ = jLongValue2;
        ro0 ro0VarA = tn4VarT.a();
        ro0VarA.getClass();
        mn4VarM.b();
        j5 j5Var7 = (j5) mn4VarM.b;
        j5Var7.getClass();
        j5Var7.loggingOptions_ = (ie1) ro0VarA;
        j5Var7.bitField0_ |= 256;
        boolean zBooleanValue5 = ((Boolean) vp4Var.a("gads:as_vsb:enabled", bool2, flVar)).booleanValue();
        mn4VarM.b();
        j5 j5Var8 = (j5) mn4VarM.b;
        j5Var8.bitField0_ |= 512;
        j5Var8.enableViewstringBinding_ = zBooleanValue5;
        defpackage.gs0 gs0Var2 = defpackage.gs0.SECONDS;
        long jLongValue3 = ((Number) vp4Var.a("gads:as_st_ms", Long.valueOf(defpackage.es0.e(as4.G(1, gs0Var2))), olVar)).longValue();
        mn4VarM.b();
        j5 j5Var9 = (j5) mn4VarM.b;
        j5Var9.bitField0_ |= 2048;
        j5Var9.signalsTimeoutMs_ = jLongValue3;
        long jLongValue4 = ((Number) vp4Var.a("gads:as_asqs_ms", 100L, olVar)).longValue();
        mn4VarM.b();
        j5 j5Var10 = (j5) mn4VarM.b;
        j5Var10.bitField0_ |= UserMetadata.MAX_ATTRIBUTE_SIZE;
        j5Var10.appStartQuerySignalsTimeoutMs_ = jLongValue4;
        long jLongValue5 = ((Number) vp4Var.a("gads:as_asw_ms", Long.valueOf(defpackage.es0.e(as4.G(5, gs0Var2))), olVar)).longValue();
        mn4VarM.b();
        j5 j5Var11 = (j5) mn4VarM.b;
        j5Var11.bitField0_ |= 524288;
        j5Var11.appStartWindowMs_ = jLongValue5;
        boolean zBooleanValue6 = ((Boolean) vp4Var.a("gads:as_emassqs:enabled", bool, flVar)).booleanValue();
        mn4VarM.b();
        j5 j5Var12 = (j5) mn4VarM.b;
        j5Var12.bitField0_ |= 1048576;
        j5Var12.enableMinimalAppStartQuerySignals_ = zBooleanValue6;
        long jLongValue6 = ((Number) vp4Var.a("gads:as_gst_ms", 200L, olVar)).longValue();
        mn4VarM.b();
        j5 j5Var13 = (j5) mn4VarM.b;
        j5Var13.bitField0_ |= UserMetadata.MAX_INTERNAL_KEY_SIZE;
        j5Var13.gassSignalTimeoutMs_ = jLongValue6;
        long jLongValue7 = ((Number) vp4Var.a("gads:as_list_ms", 200L, olVar)).longValue();
        mn4VarM.b();
        j5 j5Var14 = (j5) mn4VarM.b;
        j5Var14.bitField0_ |= 16384;
        j5Var14.localIntSignalTimeoutMs_ = jLongValue7;
        long jLongValue8 = ((Number) vp4Var.a("gads:as_hrt_ms", Long.valueOf(defpackage.es0.e(as4.G(10, gs0Var))), olVar)).longValue();
        mn4VarM.b();
        j5 j5Var15 = (j5) mn4VarM.b;
        j5Var15.bitField0_ |= 32768;
        j5Var15.httpRequestTimeoutMs_ = jLongValue8;
        String str2 = (String) vp4Var.a("gads:as_pic", "", tlVar);
        str2.getClass();
        mn4VarM.b();
        j5 j5Var16 = (j5) mn4VarM.b;
        j5Var16.getClass();
        j5Var16.bitField0_ |= 65536;
        j5Var16.prodInstallerCert_ = str2;
        String str3 = (String) vp4Var.a("gads:as_dic", "", tlVar);
        str3.getClass();
        mn4VarM.b();
        j5 j5Var17 = (j5) mn4VarM.b;
        j5Var17.getClass();
        j5Var17.bitField0_ |= 131072;
        j5Var17.debugInstallerCert_ = str3;
        long jLongValue9 = ((Number) vp4Var.a("gads:as_mt_ms", Long.valueOf(defpackage.es0.e(as4.G(500, defpackage.gs0.MILLISECONDS))), olVar)).longValue();
        mn4VarM.b();
        j5 j5Var18 = (j5) mn4VarM.b;
        j5Var18.bitField0_ |= 262144;
        j5Var18.methodTimeoutMs_ = jLongValue9;
        boolean zBooleanValue7 = ((Boolean) vp4Var.a("gads:as_caau:enabled", bool, flVar)).booleanValue();
        mn4VarM.b();
        j5 j5Var19 = (j5) mn4VarM.b;
        j5Var19.bitField0_ |= 2097152;
        j5Var19.clearDgArgsAfterUse_ = zBooleanValue7;
        boolean zBooleanValue8 = ((Boolean) vp4Var.a("gads:as_ls:enabled", bool2, flVar)).booleanValue();
        mn4VarM.b();
        j5 j5Var20 = (j5) mn4VarM.b;
        j5Var20.bitField0_ |= 8388608;
        j5Var20.enableLazyScheduler_ = zBooleanValue8;
        hq4 hq4VarW = m92.w();
        hq4VarW.getClass();
        boolean zBooleanValue9 = ((Boolean) vp4Var.a("gads:as_ubi:enabled", bool2, flVar)).booleanValue();
        hq4VarW.b();
        m92 m92Var = (m92) hq4VarW.b;
        m92Var.bitField0_ |= 4;
        m92Var.updateBeforeInitialization_ = zBooleanValue9;
        long jLongValue10 = ((Number) vp4Var.a("gads:as_aspud_ms", 0L, olVar)).longValue();
        hq4VarW.b();
        m92 m92Var2 = (m92) hq4VarW.b;
        m92Var2.bitField0_ |= 64;
        m92Var2.appStartProgramUpdateDelayMs_ = jLongValue10;
        long jLongValue11 = ((Number) vp4Var.a("gads:as_pae_ms", Long.valueOf(defpackage.es0.e(as4.G(1, defpackage.gs0.HOURS))), olVar)).longValue();
        hq4VarW.b();
        m92 m92Var3 = (m92) hq4VarW.b;
        m92Var3.bitField0_ |= 16;
        m92Var3.programAlmostExpiredMs_ = jLongValue11;
        String str4 = (String) vp4Var.a("gads:as_pru", "https://pagead2.googlesyndication.com/mads/asp", tlVar);
        str4.getClass();
        hq4VarW.b();
        m92 m92Var4 = (m92) hq4VarW.b;
        m92Var4.getClass();
        m92Var4.bitField0_ |= 32;
        m92Var4.programRequestUrl_ = str4;
        boolean zBooleanValue10 = ((Boolean) vp4Var.a("gads:as_rpd:enabled", bool2, flVar)).booleanValue();
        hq4VarW.b();
        m92 m92Var5 = (m92) hq4VarW.b;
        m92Var5.bitField0_ |= UserMetadata.MAX_ROLLOUT_ASSIGNMENTS;
        m92Var5.enableRetryDownload_ = zBooleanValue10;
        long jLongValue12 = ((Number) vp4Var.a("gads:as_mrpda", 5L, olVar)).longValue();
        hq4VarW.b();
        m92 m92Var6 = (m92) hq4VarW.b;
        m92Var6.bitField0_ |= 256;
        m92Var6.maxRetryCount_ = jLongValue12;
        long jLongValue13 = ((Number) vp4Var.a("gads:as_rbi_ms", 60000L, olVar)).longValue();
        hq4VarW.b();
        m92 m92Var7 = (m92) hq4VarW.b;
        m92Var7.bitField0_ |= 512;
        m92Var7.retryBaseIntervalMs_ = jLongValue13;
        ro0 ro0VarA2 = hq4VarW.a();
        ro0VarA2.getClass();
        mn4VarM.b();
        j5 j5Var21 = (j5) mn4VarM.b;
        j5Var21.getClass();
        j5Var21.programUpdateOptions_ = (m92) ro0VarA2;
        j5Var21.bitField0_ |= 4096;
        ro0 ro0VarA3 = mn4VarM.a();
        ro0VarA3.getClass();
        mn4 mn4Var = (mn4) ((j5) ro0VarA3).n();
        String str5 = this.h;
        mn4Var.b();
        j5 j5Var22 = (j5) mn4Var.b;
        j5Var22.getClass();
        str5.getClass();
        j5Var22.bitField0_ |= 32;
        j5Var22.hostVersion_ = str5;
        j5 j5Var23 = (j5) mn4Var.a();
        synchronized (c5.b) {
            try {
                if (c5.c == null) {
                    context.getClass();
                    jtVar.getClass();
                    c5.c = new c5(new w50(new zv4(), new sy4(), new ji4(), jtVar, context, j5Var23));
                }
                c5Var = c5.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        c5Var.getClass();
        this.j = c5Var;
        b().a.a.a();
        return new op0(y44.a);
    }

    public final c5 b() {
        c5 c5Var = this.j;
        if (c5Var != null) {
            return c5Var;
        }
        defpackage.um1.w("adShieldClient");
        throw null;
    }

    public final void b(List list) {
        list.getClass();
        ow2 ow2Var = b().a.c.b;
        synchronized (ow2Var) {
            ow2Var.a.clear();
            ow2Var.a.addAll(list);
        }
    }

    public final String a(ViewGroup viewGroup) {
        c5 c5VarB = b();
        String strB = c5VarB.a.b(c(), null, viewGroup, this.f.b());
        strB.getClass();
        return strB;
    }

    public final String a(bs0 bs0Var, t32 t32Var) {
        AtomicLong atomicLongA;
        String strA = a(bs0Var);
        long j = (t32Var == null || (atomicLongA = t32Var.a()) == null) ? 0L : atomicLongA.get();
        if (j > 0) {
            return "{\"ms\": \"" + strA + "\", \"plcmtid\": " + j + "}";
        }
        return s82.q("{\"ms\": \"", strA, "\"}");
    }

    public final Uri a(Uri uri, View view) {
        uri.getClass();
        view.getClass();
        String strA = a(ei4.r(uri), view);
        if (bs3.U(strA)) {
            return uri;
        }
        Uri uriBuild = uri.buildUpon().appendQueryParameter("ms", strA).build();
        uriBuild.getClass();
        return uriBuild;
    }

    public final String a(View view, String str) {
        str.getClass();
        c5 c5VarB = b();
        String strA = c5VarB.a.a(c(), str, view, this.f.b());
        strA.getClass();
        return strA;
    }

    public final String a(List list) {
        Object next;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Uri uri = (Uri) next;
            if (this.e.b(uri) && uri.getQueryParameter("ai") != null) {
                break;
            }
        }
        Uri uri2 = (Uri) next;
        if (uri2 == null) {
            return null;
        }
        return uri2.getQueryParameter("ai");
    }
}
