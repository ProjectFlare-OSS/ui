package ads_mobile_sdk;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import com.google.android.libraries.ads.mobile.sdk.internal.util.AndroidBundleTypeAdapterFactory;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.a44;
import defpackage.bs3;
import defpackage.cw0;
import defpackage.ev4;
import defpackage.is3;
import defpackage.kk4;
import defpackage.kr4;
import defpackage.oq4;
import defpackage.pj4;
import defpackage.pl3;
import defpackage.pq4;
import defpackage.s82;
import defpackage.sj4;
import defpackage.sp3;
import defpackage.sr4;
import defpackage.tu4;
import defpackage.y44;
import defpackage.y6;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ch2 {
    public final cm0 a;
    public final oh b;
    public final tu4 c;
    public final vm d;
    public final Optional e;
    public final kk4 f;
    public final oq4 g;
    public final int h;
    public final Context i;
    public String j;
    public boolean k;
    public boolean l;
    public final LinkedHashSet m;
    public final LinkedHashSet n;
    public final LinkedHashMap o;
    public Map p;
    public final LinkedHashMap q;
    public final com.google.gson.a r;
    public pl3 s;
    public defpackage.fq1 t;
    public final defpackage.fq1 u;
    public final LinkedHashMap v;

    public ch2(cm0 cm0Var, oh ohVar, tu4 tu4Var, vm vmVar, Optional optional, kk4 kk4Var, oq4 oq4Var, int i, Context context) {
        cm0Var.getClass();
        ohVar.getClass();
        tu4Var.getClass();
        vmVar.getClass();
        optional.getClass();
        kk4Var.getClass();
        oq4Var.getClass();
        context.getClass();
        this.a = cm0Var;
        this.b = ohVar;
        this.c = tu4Var;
        this.d = vmVar;
        this.e = optional;
        this.f = kk4Var;
        this.g = oq4Var;
        this.h = i;
        this.i = context;
        this.j = "https://googleads.g.doubleclick.net/mads/gma";
        this.m = new LinkedHashSet();
        this.n = new LinkedHashSet();
        this.o = new LinkedHashMap();
        this.q = new LinkedHashMap();
        defpackage.bd1 bd1Var = new defpackage.bd1();
        bd1Var.e.add(new AndroidBundleTypeAdapterFactory());
        this.r = bd1Var.a();
        this.u = new defpackage.fq1();
        this.v = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ee0 r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 924
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ch2.a(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ads_mobile_sdk.zg2
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.zg2 r0 = (ads_mobile_sdk.zg2) r0
            int r1 = r0.g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.g = r1
            goto L18
        L13:
            ads_mobile_sdk.zg2 r0 = new ads_mobile_sdk.zg2
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.e
            int r1 = r0.g
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2d
            java.lang.String r5 = r0.d
            fq1 r1 = r0.c
            fq1 r2 = r0.b
            fq1 r0 = r0.a
            defpackage.wx4.L(r6)
            goto L5e
        L2d:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            r5 = 0
            return r5
        L34:
            defpackage.wx4.L(r6)
            fq1 r1 = r5.u
            fq1 r6 = new fq1
            r6.<init>()
            ads_mobile_sdk.oh r5 = r5.b
            r0.a = r6
            r0.b = r6
            r0.c = r1
            java.lang.String r3 = "sdk_core"
            r0.d = r3
            r0.g = r2
            ads_mobile_sdk.ll0 r5 = r5.a
            r5.getClass()
            java.lang.Object r5 = ads_mobile_sdk.ll0.b(r5, r0)
            lf0 r0 = defpackage.lf0.a
            if (r5 != r0) goto L5a
            return r0
        L5a:
            r0 = r6
            r2 = r0
            r6 = r5
            r5 = r3
        L5e:
            java.util.Map r6 = (java.util.Map) r6
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L68:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L84
            java.lang.Object r3 = r6.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r3 = r3.getValue()
            java.lang.String r3 = (java.lang.String) r3
            r2.w(r4, r3)
            goto L68
        L84:
            r1.t(r5, r0)
            y44 r5 = defpackage.y44.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ch2.b(ee0):java.lang.Object");
    }

    public final void c() {
        this.u.w("a_url", this.h + ".android." + this.i.getPackageName() + "." + this.a.p());
    }

    public final void d() {
        yp2 yp2Var = (yp2) this.v.get(zm.NON_PERSONALIZED_AD.b());
        boolean zO = yp2Var != null ? yp2Var.o() : false;
        yp2 yp2Var2 = (yp2) this.v.get(zm.TAG_FOR_UNDER_AGE_OF_CONSENT.b());
        boolean zO2 = yp2Var2 != null ? yp2Var2.o() : false;
        pl3 pl3Var = this.s;
        if (pl3Var == null) {
            defpackage.um1.w("signals");
            throw null;
        }
        boolean z = pl3Var.l0.getInt("IABTCF_CmpSdkID", 0) == 300;
        int i = zO2 ? 2 : 0;
        if (zO) {
            i |= 8;
        }
        if (z) {
            i |= UserMetadata.MAX_ROLLOUT_ASSIGNMENTS;
        }
        this.u.w(zm.GDPR_USER_CONSENT_INFO.b(), "0.0.0.0.0.0.0." + i);
    }

    public final void e() {
        int iIntValue;
        String strS;
        pl3 pl3Var = this.s;
        if (pl3Var == null) {
            defpackage.um1.w("signals");
            throw null;
        }
        Integer num = pl3Var.R1;
        if (num == null || (iIntValue = num.intValue()) <= 1) {
            return;
        }
        pl3 pl3Var2 = this.s;
        if (pl3Var2 == null) {
            defpackage.um1.w("signals");
            throw null;
        }
        Boolean bool = pl3Var2.B1;
        int iMin = (bool == null || !bool.booleanValue()) ? Math.min(iIntValue, 5) : Math.min(iIntValue, 20);
        pl3 pl3Var3 = this.s;
        if (pl3Var3 == null) {
            defpackage.um1.w("signals");
            throw null;
        }
        String str = pl3Var3.o;
        if (str == null) {
            str = "";
        }
        if (str.length() == 0) {
            return;
        }
        yp2 yp2Var = (yp2) this.v.get("sra_regex");
        if (yp2Var != null && (strS = yp2Var.s()) != null) {
            sj4 sj4Var = dr0.f;
            String strD = sj4.d(strS, str);
            if (strD != null) {
                str = strD;
            }
        }
        String[] strArr = new String[iMin];
        for (int i = 0; i < iMin; i++) {
            strArr[i] = "slotname=".concat(str);
        }
        this.u.w(zm.SRA_URLS.b(), defpackage.bm.j0(strArr, ",", 62));
    }

    public final void f() {
        defpackage.fq1 fq1VarD;
        defpackage.fq1 fq1VarD2;
        try {
            pl3 pl3Var = this.s;
            if (pl3Var == null) {
                defpackage.um1.w("signals");
                throw null;
            }
            Bundle bundle = pl3Var.k1;
            if (bundle == null) {
                bundle = new Bundle();
            }
            com.google.gson.a aVar = this.r;
            pl3 pl3Var2 = this.s;
            if (pl3Var2 == null) {
                defpackage.um1.w("signals");
                throw null;
            }
            String str = pl3Var2.r0;
            if (str == null) {
                str = "{}";
            }
            aVar.getClass();
            defpackage.fq1 fq1Var = (defpackage.fq1) aVar.d(str, new a44(defpackage.fq1.class));
            if (fq1Var == null) {
                fq1VarD = null;
            } else {
                try {
                    fq1VarD = fq1Var.D("global_extras");
                } catch (Exception unused) {
                    fq1VarD = null;
                }
            }
            if (fq1VarD != null) {
                defpackage.jx1 jx1Var = fq1VarD.a;
                jx1Var.getClass();
                for (Map.Entry entry : jx1Var.entrySet()) {
                    bundle.putString((String) entry.getKey(), ((defpackage.xp1) entry.getValue()).toString());
                }
            }
            pl3 pl3Var3 = this.s;
            if (pl3Var3 == null) {
                defpackage.um1.w("signals");
                throw null;
            }
            String str2 = pl3Var3.o;
            if (str2 == null) {
                str2 = "";
            }
            if (fq1Var == null) {
                fq1VarD2 = null;
            } else {
                try {
                    fq1VarD2 = fq1Var.D(str2);
                } catch (Exception unused2) {
                    fq1VarD2 = null;
                }
            }
            if (fq1VarD2 != null) {
                defpackage.jx1 jx1Var2 = fq1VarD2.a;
                jx1Var2.getClass();
                for (Map.Entry entry2 : jx1Var2.entrySet()) {
                    bundle.putString((String) entry2.getKey(), ((defpackage.xp1) entry2.getValue()).toString());
                }
            }
            pl3 pl3Var4 = this.s;
            if (pl3Var4 == null) {
                defpackage.um1.w("signals");
                throw null;
            }
            pl3Var4.k1 = bundle;
        } catch (Throwable unused3) {
        }
    }

    public final void g() {
        Integer num;
        pj4 pj4VarP = rn.p();
        pj4VarP.getClass();
        u03 u03Var = new u03(pj4VarP);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        pl3 pl3Var = this.s;
        if (pl3Var == null) {
            defpackage.um1.w("signals");
            throw null;
        }
        List<tk2> list = pl3Var.D0;
        if (list == null) {
            list = cw0.a;
        }
        for (tk2 tk2Var : list) {
            rf0 rf0VarB = u03Var.b();
            pq4 pq4VarO = qn.o();
            pq4VarO.getClass();
            w03 w03Var = new w03(pq4VarO);
            String str = tk2Var.a;
            if (str == null) {
                str = "";
            }
            w03Var.a(str);
            linkedHashSet.add(w03Var.b());
            w03Var.b(defpackage.nl1.b(tk2Var.c));
            w03Var.a(defpackage.nl1.b(tk2Var.b));
            w03Var.a(1);
            String str2 = tk2Var.d;
            if (str2 != null && !bs3.U(str2)) {
                String str3 = tk2Var.d;
                w03Var.b(str3 != null ? str3 : "");
            }
            Long l = tk2Var.g;
            w03Var.a(l != null ? l.longValue() : 0L);
            if (tk2Var.e != null || ((num = tk2Var.f) != null && num.intValue() != 0)) {
                kr4 kr4VarO = nn.o();
                kr4VarO.getClass();
                y03 y03Var = new y03(kr4VarO);
                Integer num2 = tk2Var.f;
                dn dnVar = dn.ADAPTER_CREATION_FAILURE;
                int number = dnVar.getNumber();
                if (num2 == null || num2.intValue() != number) {
                    dnVar = dn.SIGNAL_COLLECTION_FAILURE;
                    int number2 = dnVar.getNumber();
                    if (num2 == null || num2.intValue() != number2) {
                        dnVar = dn.SIGNAL_COLLECTION_TIMEOUT;
                        int number3 = dnVar.getNumber();
                        if (num2 == null || num2.intValue() != number3) {
                            dnVar = dn.UNKNOWN_ERROR;
                        }
                    }
                }
                y03Var.a(dnVar);
                String str4 = tk2Var.e;
                if (str4 == null) {
                    str4 = "An undefined error occurred. Error code = " + tk2Var.f;
                }
                y03Var.a(str4);
                w03Var.a(y03Var.a());
            }
            u03Var.a(rf0VarB, w03Var.a());
        }
        pl3 pl3Var2 = this.s;
        if (pl3Var2 == null) {
            defpackage.um1.w("signals");
            throw null;
        }
        for (Map.Entry<String, y6> entry : pl3Var2.P.entrySet()) {
            String key = entry.getKey();
            y6 value = entry.getValue();
            if (!linkedHashSet.contains(key)) {
                linkedHashSet.add(key);
                rf0 rf0VarB2 = u03Var.b();
                pq4 pq4VarO2 = qn.o();
                pq4VarO2.getClass();
                w03 w03Var2 = new w03(pq4VarO2);
                w03Var2.a(key);
                w03Var2.a(0);
                w03Var2.b(defpackage.nl1.b(value.b));
                w03Var2.a(defpackage.nl1.b(value.a));
                u03Var.a(rf0VarB2, w03Var2.a());
            }
        }
        pl3 pl3Var3 = this.s;
        if (pl3Var3 == null) {
            defpackage.um1.w("signals");
            throw null;
        }
        Bundle bundle = pl3Var3.k1;
        if (bundle == null) {
            bundle = new Bundle();
        }
        String string = bundle.getString("a3p_cs");
        pl3 pl3Var4 = this.s;
        if (pl3Var4 == null) {
            defpackage.um1.w("signals");
            throw null;
        }
        String str5 = pl3Var4.w0;
        if (string != null && string.length() != 0 && str5.length() != 0) {
            rf0 rf0VarB3 = u03Var.b();
            pq4 pq4VarO3 = qn.o();
            pq4VarO3.getClass();
            w03 w03Var3 = new w03(pq4VarO3);
            pl3 pl3Var5 = this.s;
            if (pl3Var5 == null) {
                defpackage.um1.w("signals");
                throw null;
            }
            w03Var3.a(pl3Var5.w0);
            w03Var3.b(string);
            w03Var3.a(1);
            u03Var.a(rf0VarB3, w03Var3.a());
        }
        rn rnVarA = u03Var.a();
        if (rnVarA.o().size() > 0) {
            byte[] bArrEncode = Base64.encode(rnVarA.a(), 10);
            bArrEncode.getClass();
            a("a3p", is3.I(new String(bArrEncode, defpackage.e20.a), "=", "."), "third_party_params");
        }
    }

    public final Uri b() {
        Uri.Builder builderBuildUpon = Uri.parse(this.j).buildUpon();
        for (Map.Entry entry : this.o.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (this.n.isEmpty() || this.n.contains(str)) {
                builderBuildUpon.getClass();
                defpackage.nl1.f(builderBuildUpon, str, str2);
            }
        }
        return builderBuildUpon.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ev4 b(ads_mobile_sdk.s22 r3) {
        /*
            r2 = this;
            boolean r0 = r3.F()
            if (r0 == 0) goto L3c
            ads_mobile_sdk.ke1 r0 = r3.z()
            r0.getClass()
            boolean r0 = r2.a(r0)
            if (r0 == 0) goto L14
            goto L3c
        L14:
            sr4 r3 = r3.u()
            java.util.Iterator r3 = r3.iterator()
        L1c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L74
            java.lang.Object r0 = r3.next()
            ads_mobile_sdk.s22 r0 = (ads_mobile_sdk.s22) r0
            r0.getClass()
            ev4 r0 = r2.b(r0)
            boolean r1 = r0 instanceof ads_mobile_sdk.ip0
            if (r1 == 0) goto L36
            ads_mobile_sdk.ip0 r0 = (ads_mobile_sdk.ip0) r0
            return r0
        L36:
            r0.getClass()
            ads_mobile_sdk.op0 r0 = (ads_mobile_sdk.op0) r0
            goto L1c
        L3c:
            ev4 r0 = r2.a(r3)
            boolean r1 = r0 instanceof ads_mobile_sdk.ip0
            if (r1 == 0) goto L47
            ads_mobile_sdk.ip0 r0 = (ads_mobile_sdk.ip0) r0
            return r0
        L47:
            r0.getClass()
            ads_mobile_sdk.op0 r0 = (ads_mobile_sdk.op0) r0
            sr4 r3 = r3.q()
            java.util.Iterator r3 = r3.iterator()
        L54:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L74
            java.lang.Object r0 = r3.next()
            ads_mobile_sdk.s22 r0 = (ads_mobile_sdk.s22) r0
            r0.getClass()
            ev4 r0 = r2.b(r0)
            boolean r1 = r0 instanceof ads_mobile_sdk.ip0
            if (r1 == 0) goto L6e
            ads_mobile_sdk.ip0 r0 = (ads_mobile_sdk.ip0) r0
            return r0
        L6e:
            r0.getClass()
            ads_mobile_sdk.op0 r0 = (ads_mobile_sdk.op0) r0
            goto L54
        L74:
            ads_mobile_sdk.op0 r2 = new ads_mobile_sdk.op0
            y44 r3 = defpackage.y44.a
            r2.<init>(r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ch2.b(ads_mobile_sdk.s22):ev4");
    }

    public final Uri a() {
        Uri.Builder builder = new Uri.Builder();
        for (String str : this.m) {
            String str2 = (String) this.o.get(str);
            if (str2 != null) {
                defpackage.nl1.f(builder, str, str2);
            }
        }
        String query = builder.build().getQuery();
        if (query == null) {
            query = "";
        }
        ev4 ev4VarA = this.d.a(query);
        op0 op0Var = ev4VarA instanceof op0 ? (op0) ev4VarA : null;
        String str3 = op0Var != null ? (String) op0Var.a() : null;
        Uri.Builder builderBuildUpon = Uri.parse(this.j).buildUpon();
        for (Map.Entry entry : this.o.entrySet()) {
            String str4 = (String) entry.getKey();
            String str5 = (String) entry.getValue();
            if (this.n.isEmpty() || this.n.contains(str4)) {
                if (!this.m.contains(str4)) {
                    builderBuildUpon.getClass();
                    defpackage.nl1.f(builderBuildUpon, str4, str5);
                } else if (this.m.contains(str4) && un.a() == vn.INTEGRATION_TEST) {
                    builderBuildUpon.getClass();
                    defpackage.nl1.f(builderBuildUpon, str4 + "l", String.valueOf(str5.length()));
                }
            }
        }
        if (str3 != null && str3.length() > 0) {
            builderBuildUpon.getClass();
            defpackage.nl1.f(builderBuildUpon, this.a.n(), str3);
        }
        Uri uriBuild = builderBuildUpon.build();
        uriBuild.getClass();
        return uriBuild;
    }

    public final Object a(pl3 pl3Var, g52 g52Var, u22 u22Var, Map map, defpackage.ge0 ge0Var) {
        return a(this, pl3Var, g52Var, u22Var, map, ge0Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|2|(2:4|(1:6)(1:7))(0)|8|(1:190)|(6:(1:(1:(1:(1:(1:(7:15|16|150|151|(1:153)|154|155)(2:20|21))(7:22|23|139|151|(0)|154|155))(7:25|26|122|151|(0)|154|155))(7:28|29|79|151|(0)|154|155))(4:31|188|32|33))(10:36|182|37|(1:39)|40|(4:43|(2:45|(2:47|205)(2:50|206))(2:51|(2:53|207)(2:54|(2:56|208)(2:57|(2:59|209)(2:60|204))))|61|41)|203|62|(1:65)|148)|192|67|68|(2:69|(2:71|(5:196|73|74|75|(1:78))(1:85))(1:195))|148)|187|66|(2:(0)|(1:194))) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01fc, code lost:
    
        r0.j = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01fe, code lost:
    
        r1 = defpackage.um1.d(r1.I1, java.lang.Boolean.TRUE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0206, code lost:
    
        if (r1 == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0208, code lost:
    
        r4 = r0.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x020d, code lost:
    
        r4 = r0.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0211, code lost:
    
        if (r1 != false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0213, code lost:
    
        r8 = r4.toString().length();
        r10 = r0.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x021d, code lost:
    
        r10.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0234, code lost:
    
        if (r8 < ((java.lang.Number) r10.a("gads:url_size_to_post", 15000, ads_mobile_sdk.vl.f)).intValue()) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0236, code lost:
    
        r8 = r4.getEncodedQuery();
        r4 = r4.buildUpon().clearQuery().build();
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0247, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0248, code lost:
    
        if (r1 == false) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x024a, code lost:
    
        r1 = r4.getQuery();
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x024e, code lost:
    
        if (r1 != null) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0254, code lost:
    
        r1 = new ads_mobile_sdk.mp0("Csrb scar query result is empty", ads_mobile_sdk.h61.INTERNAL_ERROR);
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0259, code lost:
    
        r3.a = r9;
        r3.b = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x025d, code lost:
    
        r3.c = null;
        r3.d = null;
        r3.e = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0263, code lost:
    
        r3.h = 3;
        r0 = r0.a(r1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0269, code lost:
    
        if (r0 != r15) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x026d, code lost:
    
        r1 = r2;
        r3 = r9;
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0277, code lost:
    
        r1 = r0.d.a(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x027f, code lost:
    
        if ((r1 instanceof ads_mobile_sdk.op0) == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0285, code lost:
    
        r1 = (java.lang.String) ((ads_mobile_sdk.op0) r1).b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x028b, code lost:
    
        if ((r1 instanceof ads_mobile_sdk.ip0) == false) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x028d, code lost:
    
        r3.a = r9;
        r3.b = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0291, code lost:
    
        r3.c = null;
        r3.d = null;
        r3.e = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0297, code lost:
    
        r3.h = 4;
        r0 = r0.a(r1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x029d, code lost:
    
        if (r0 != r15) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02a0, code lost:
    
        r1 = r2;
        r3 = r9;
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02ab, code lost:
    
        throw new defpackage.x70();
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02ac, code lost:
    
        r1 = r4.toString();
        r1.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02b8, code lost:
    
        r4 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02b9, code lost:
    
        r1 = new ads_mobile_sdk.op0(new ads_mobile_sdk.tn(r6, null, r8, r0.l, r1, r0.b().getQuery(), null));
        r3.a = r4;
        r3.b = r2;
        r3.c = null;
        r3.d = null;
        r3.e = null;
        r3.h = 5;
        r0 = r0.a(r1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02dc, code lost:
    
        if (r0 != r15) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02df, code lost:
    
        r1 = r2;
        r3 = r4;
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02f5, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01a5, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01b1, code lost:
    
        r0.g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ba, code lost:
    
        r4 = r0.q.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01c2, code lost:
    
        if (r4.hasNext() == false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01c4, code lost:
    
        r8 = (java.util.Map.Entry) r4.next();
        r10 = (java.lang.String) r8.getKey();
        r8 = (java.lang.StringBuilder) r8.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01dc, code lost:
    
        if (r0.n.isEmpty() != false) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01e4, code lost:
    
        if (r0.n.contains(r10) == false) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01e6, code lost:
    
        r0.o.put(r10, r8.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01f0, code lost:
    
        r4 = r1.k1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01f2, code lost:
    
        if (r4 == null) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01f4, code lost:
    
        r4 = r4.getString("_testRequestUri");
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01fa, code lost:
    
        if (r4 == null) goto L101;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02e8 A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #5 {all -> 0x0047, blocks: (B:16:0x0042, B:150:0x02e2, B:151:0x02e4, B:153:0x02e8, B:23:0x005a, B:139:0x02a3, B:26:0x0069, B:122:0x0270, B:29:0x0078, B:79:0x01a1), top: B:190:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0301 A[Catch: all -> 0x0311, TryCatch #1 {all -> 0x0311, blocks: (B:160:0x02fa, B:162:0x0301, B:164:0x0308, B:166:0x030c, B:168:0x0310, B:171:0x0314, B:172:0x0319, B:173:0x031a, B:174:0x0321, B:175:0x0322, B:176:0x0329, B:177:0x032a), top: B:184:0x02fa }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x032a A[Catch: all -> 0x0311, TRY_LEAVE, TryCatch #1 {all -> 0x0311, blocks: (B:160:0x02fa, B:162:0x0301, B:164:0x0308, B:166:0x030c, B:168:0x0310, B:171:0x0314, B:172:0x0319, B:173:0x031a, B:174:0x0321, B:175:0x0322, B:176:0x0329, B:177:0x032a), top: B:184:0x02fa }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r0v0, types: [ads_mobile_sdk.ch2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v9, types: [ads_mobile_sdk.ch2] */
    /* JADX WARN: Type inference failed for: r10v19, types: [com.google.gson.a] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, pl3] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, pl3] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2, types: [ads_mobile_sdk.wg2, ee0] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.google.gson.a] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.ch2 r18, defpackage.pl3 r19, ads_mobile_sdk.g52 r20, ads_mobile_sdk.u22 r21, java.util.Map r22, defpackage.ee0 r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 817
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ch2.a(ads_mobile_sdk.ch2, pl3, ads_mobile_sdk.g52, ads_mobile_sdk.u22, java.util.Map, ee0):java.lang.Object");
    }

    public final void a(g52 g52Var) {
        for (e52 e52Var : g52Var.q()) {
            if (e52Var.q()) {
                ke1 ke1VarP = e52Var.p();
                ke1VarP.getClass();
                if (a(ke1VarP)) {
                }
            }
            Map mapO = e52Var.o();
            mapO.getClass();
            for (Map.Entry entry : mapO.entrySet()) {
                String str = (String) entry.getKey();
                yp2 yp2Var = (yp2) entry.getValue();
                LinkedHashMap linkedHashMap = this.v;
                str.getClass();
                yp2Var.getClass();
                linkedHashMap.put(str, yp2Var);
            }
        }
    }

    public final String a(String str, String str2) {
        Iterable iterable;
        pl3 pl3Var = this.s;
        if (pl3Var == null) {
            defpackage.um1.w("signals");
            throw null;
        }
        Bundle bundle = pl3Var.k1;
        if (bundle == null || (stringArrayList = bundle.getIntegerArrayList(str)) == null) {
            pl3 pl3Var2 = this.s;
            if (pl3Var2 == null) {
                defpackage.um1.w("signals");
                throw null;
            }
            Bundle bundle2 = pl3Var2.k1;
            if (bundle2 != null) {
                Iterable stringArrayList = bundle2.getStringArrayList(str);
                iterable = stringArrayList;
            } else {
                iterable = null;
            }
        } else {
            iterable = stringArrayList;
        }
        if (iterable != null) {
            String strY = s82.y(str2, "=", defpackage.l50.T(iterable, "|", null, null, 0, null, 62));
            String strO0 = this.a.o0();
            strO0.getClass();
            Pattern patternCompile = Pattern.compile(strO0);
            patternCompile.getClass();
            if (patternCompile.matcher(strY).matches()) {
                return strY;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(ads_mobile_sdk.s22 r8, ads_mobile_sdk.nx0 r9) {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ch2.a(ads_mobile_sdk.s22, ads_mobile_sdk.nx0):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
    
        if (r11 == r5) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ev4 r10, defpackage.ee0 r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ch2.a(ev4, ee0):java.lang.Object");
    }

    public final boolean a(ke1 ke1Var) {
        if (ke1Var.o().size() > 0) {
            sr4<ke1> sr4VarO = ke1Var.o();
            sr4VarO.getClass();
            if ((sr4VarO instanceof Collection) && sr4VarO.isEmpty()) {
                return true;
            }
            for (ke1 ke1Var2 : sr4VarO) {
                ke1Var2.getClass();
                if (!a(ke1Var2)) {
                    return false;
                }
            }
            return true;
        }
        if (ke1Var.s().size() > 0) {
            sr4<ke1> sr4VarS = ke1Var.s();
            sr4VarS.getClass();
            if ((sr4VarS instanceof Collection) && sr4VarS.isEmpty()) {
                return false;
            }
            for (ke1 ke1Var3 : sr4VarS) {
                ke1Var3.getClass();
                if (a(ke1Var3)) {
                    return true;
                }
            }
            return false;
        }
        if (ke1Var.u()) {
            ke1 ke1VarR = ke1Var.r();
            ke1VarR.getClass();
            return !a(ke1VarR);
        }
        if (!ke1Var.t()) {
            return true;
        }
        defpackage.fq1 fq1Var = this.t;
        if (fq1Var != null) {
            cf1 cf1VarQ = ke1Var.q();
            cf1VarQ.getClass();
            return defpackage.nl1.h(fq1Var, cf1VarQ);
        }
        defpackage.um1.w("signalJson");
        throw null;
    }

    public final ev4 a(s22 s22Var) {
        h61 h61Var;
        Map mapX = s22Var.x();
        mapX.getClass();
        for (Map.Entry entry : mapX.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            String strA = s22Var.A();
            strA.getClass();
            a(str, str2, strA);
        }
        for (nx0 nx0Var : s22Var.y()) {
            nx0Var.getClass();
            a(s22Var, nx0Var);
        }
        for (String str3 : s22Var.s()) {
            LinkedHashSet linkedHashSet = this.m;
            str3.getClass();
            linkedHashSet.add(str3);
        }
        for (String str4 : s22Var.t()) {
            sp3 sp3Var = fp0.a;
            str4.getClass();
            fp0.b(str4, null);
        }
        for (String str5 : s22Var.p()) {
            LinkedHashSet linkedHashSet2 = this.n;
            str5.getClass();
            linkedHashSet2.add(str5);
        }
        if (s22Var.B()) {
            this.l = s22Var.o();
        }
        if (s22Var.E()) {
            if (s22Var.D()) {
                switch (s22Var.v()) {
                    case 0:
                        h61Var = h61.INTERNAL_ERROR;
                        break;
                    case 1:
                        h61Var = h61.INVALID_REQUEST;
                        break;
                    case 2:
                        h61Var = h61.NETWORK_ERROR;
                        break;
                    case 3:
                        h61Var = h61.NO_FILL;
                        break;
                    case 4:
                        h61Var = h61.TIMEOUT;
                        break;
                    case 5:
                        h61Var = h61.CANCELLED;
                        break;
                    case 6:
                    case 7:
                    case 9:
                    default:
                        h61Var = h61.INTERNAL_ERROR;
                        break;
                    case 8:
                        h61Var = h61.APP_ID_MISSING;
                        break;
                    case 10:
                        h61Var = h61.REQUEST_ID_MISMATCH;
                        break;
                    case 11:
                        h61Var = h61.INVALID_AD_RESPONSE;
                        break;
                    case 12:
                        h61Var = h61.AD_RESPONSE_ALREADY_USED;
                        break;
                }
            } else {
                h61Var = h61.INTERNAL_ERROR;
            }
            String strW = s22Var.w();
            strW.getClass();
            return new mp0(strW, h61Var);
        }
        if (s22Var.C()) {
            if (this.k) {
                String strQ = s82.q("Rule ", s22Var.A(), " attempted to modify the base URL after it has been set.");
                ((w23) this.c).a(strQ, new Exception(strQ));
            } else {
                String strR = s22Var.r();
                strR.getClass();
                this.j = strR;
                this.k = true;
            }
        }
        return new op0(y44.a);
    }

    public final void a(String str, String str2, String str3) {
        if (bs3.U(str)) {
            String strQ = s82.q("Rule ", str3, " attempted to set a blank URL parameter.");
            ((w23) this.c).a(strQ, new Exception(strQ));
            return;
        }
        if (this.o.containsKey(str)) {
            String strR = s82.r("URL parameter ", str, " was attempted to be overwritten by rule ", str3, ".");
            ((w23) this.c).a(strR, new Exception(strR));
            return;
        }
        Map map = this.p;
        if (map == null) {
            defpackage.um1.w("concatenatedSignalsRules");
            throw null;
        }
        if (map.containsKey(str)) {
            Map map2 = this.p;
            if (map2 != null) {
                Object obj = map2.get(str);
                obj.getClass();
                String str4 = (String) obj;
                StringBuilder sb = (StringBuilder) this.q.get(str);
                if (sb == null) {
                    sb = new StringBuilder();
                }
                if (sb.length() > 0) {
                    sb.append(str4);
                }
                sb.append(str2);
                this.q.put(str, sb);
                return;
            }
            defpackage.um1.w("concatenatedSignalsRules");
            throw null;
        }
        this.o.put(str, str2);
    }
}
