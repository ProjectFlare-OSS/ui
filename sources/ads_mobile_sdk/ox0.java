package ads_mobile_sdk;

import android.util.Base64;
import android.util.Log;
import defpackage.a44;
import defpackage.aw4;
import defpackage.bv4;
import defpackage.ei4;
import defpackage.em4;
import defpackage.ep4;
import defpackage.fo4;
import defpackage.fr4;
import defpackage.gq4;
import defpackage.gx1;
import defpackage.is3;
import defpackage.jr4;
import defpackage.n95;
import defpackage.qp3;
import defpackage.sp3;
import defpackage.sr4;
import defpackage.ty4;
import defpackage.zp4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ox0 {
    public static final ox0 a = new ox0();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v6, types: [ads_mobile_sdk.vg] */
    /* JADX WARN: Type inference failed for: r1v22, types: [fq1] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [fq1] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [fq1] */
    public static defpackage.gm2 a(defpackage.fq1 fq1Var, long j) {
        defpackage.gm2 gm2Var;
        Iterator it;
        defpackage.gm2 gm2Var2;
        defpackage.xp1 xp1VarA;
        fq1Var.getClass();
        defpackage.gm2 gm2Var3 = null;
        try {
            if (fp0.a("GoogleMobileAds", 2)) {
                sp3 sp3VarA = fp0.a();
                sp3VarA.getClass();
                Iterator itR = sp3VarA.c.r(sp3VarA, "AppSettings raw response: " + fq1Var);
                while (true) {
                    qp3 qp3Var = (qp3) itR;
                    if (!qp3Var.hasNext()) {
                        break;
                    }
                    String str = (String) qp3Var.next();
                    Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str);
                }
            }
            if (!xc1.a(fq1Var)) {
                return null;
            }
            String strA = xc1.a(fq1Var, "appSettingsJson");
            defpackage.fq1 fq1Var2 = (defpackage.fq1) new com.google.gson.a().d(strA, new a44(defpackage.fq1.class));
            if (xc1.a(fq1Var2, "status", 0) != 1) {
                defpackage.xp1 xp1VarA2 = fq1Var2.A("errorReason");
                String strS = xp1VarA2 != null ? xp1VarA2.s() : null;
                if (strS == null) {
                    strS = "status is not 1, was " + xc1.a(fq1Var2, "status", 0);
                }
                r33.a(strS, null, 6);
                return null;
            }
            long jE = xc1.e(fq1Var2, "cache_ttl_sec");
            defpackage.fq1 fq1VarD = fq1Var2.D("common_settings");
            defpackage.pp1 pp1VarB = fq1VarD != null ? fq1VarD.B("loeid") : null;
            ArrayList arrayList = new ArrayList();
            if (pp1VarB != null) {
                ArrayList arrayList2 = pp1VarB.a;
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = i + 1;
                    if (i < 0) {
                        ei4.A();
                        throw null;
                    }
                    defpackage.xp1 xp1Var = (defpackage.xp1) obj;
                    xp1Var.getClass();
                    arrayList.add(Long.valueOf(xp1Var.q()));
                    i = i3;
                }
            }
            defpackage.fq1 fq1VarD2 = fq1Var2.D("ad_unit_patterns");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (fq1VarD2 != null) {
                Iterator it2 = ((defpackage.hx1) fq1VarD2.a.entrySet()).iterator();
                while (((gx1) it2).hasNext()) {
                    defpackage.ix1 ix1VarC = ((gx1) it2).c();
                    String str2 = (String) ix1VarC.getKey();
                    defpackage.xp1 xp1Var2 = (defpackage.xp1) ix1VarC.getValue();
                    str2.getClass();
                    xp1Var2.getClass();
                    z6 z6VarA = a(xp1Var2.k());
                    defpackage.gm2 gm2Var4 = z6VarA != null ? new defpackage.gm2(str2, z6VarA) : null;
                    if (gm2Var4 != null) {
                        linkedHashMap.put(gm2Var4.a, gm2Var4.b);
                    }
                }
            }
            defpackage.pp1 pp1VarB2 = fq1Var2.B("ad_unit_id_settings");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (pp1VarB2 != null) {
                ArrayList arrayList3 = pp1VarB2.k().a;
                int size2 = arrayList3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    defpackage.xp1 xp1Var3 = (defpackage.xp1) obj2;
                    xp1Var3.getClass();
                    defpackage.gm2 gm2VarB = b(xp1Var3.o());
                    if (gm2VarB != null) {
                        gm2Var = gm2Var3;
                        try {
                            linkedHashMap2.put(gm2VarB.a, gm2VarB.b);
                            gm2Var3 = gm2Var;
                        } catch (Exception e) {
                            e = e;
                            r33.a(e);
                            return gm2Var;
                        }
                    }
                }
            }
            gm2Var = gm2Var3;
            defpackage.pp1 pp1VarB3 = fq1Var2.B("ad_unit_id_settings");
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            if (pp1VarB3 != null) {
                ArrayList arrayList4 = pp1VarB3.k().a;
                int size3 = arrayList4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = arrayList4.get(i5);
                    i5++;
                    defpackage.xp1 xp1Var4 = (defpackage.xp1) obj3;
                    xp1Var4.getClass();
                    defpackage.gm2 gm2VarA = a(xp1Var4.o());
                    if (gm2VarA != null) {
                        linkedHashMap3.put(gm2VarA.a, gm2VarA.b);
                    }
                }
            }
            defpackage.pp1 pp1VarB4 = fq1Var2.B("signal_adapters");
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            if (pp1VarB4 != null) {
                ArrayList arrayList5 = pp1VarB4.k().a;
                int size4 = arrayList5.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj4 = arrayList5.get(i6);
                    i6++;
                    defpackage.xp1 xp1Var5 = (defpackage.xp1) obj4;
                    xp1Var5.getClass();
                    defpackage.gm2 gm2VarG = g(xp1Var5.o());
                    if (gm2VarG != null) {
                        linkedHashMap4.put(gm2VarG.a, gm2VarG.b);
                    }
                }
            }
            defpackage.pp1 pp1VarB5 = fq1Var2.B("adapter_settings");
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            if (pp1VarB5 != null) {
                ArrayList arrayList6 = pp1VarB5.k().a;
                int size5 = arrayList6.size();
                int i7 = 0;
                while (i7 < size5) {
                    Object obj5 = arrayList6.get(i7);
                    i7++;
                    defpackage.xp1 xp1Var6 = (defpackage.xp1) obj5;
                    xp1Var6.getClass();
                    ArrayList arrayList7 = arrayList6;
                    defpackage.gm2 gm2VarA2 = a(xp1Var6.o(), "admob");
                    if (gm2VarA2 != null) {
                        linkedHashMap5.put(gm2VarA2.a, gm2VarA2.b);
                    }
                    arrayList6 = arrayList7;
                }
            }
            defpackage.pp1 pp1VarB6 = fq1Var2.B("adapter_settings");
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            if (pp1VarB6 != null) {
                ArrayList arrayList8 = pp1VarB6.k().a;
                int size6 = arrayList8.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList8.get(i8);
                    i8++;
                    defpackage.xp1 xp1Var7 = (defpackage.xp1) obj6;
                    xp1Var7.getClass();
                    ArrayList arrayList9 = arrayList8;
                    defpackage.gm2 gm2VarA3 = a(xp1Var7.o(), "ad_manager");
                    if (gm2VarA3 != null) {
                        linkedHashMap6.put(gm2VarA3.a, gm2VarA3.b);
                    }
                    arrayList8 = arrayList9;
                }
            }
            defpackage.xp1 xp1VarA3 = fq1Var2.A("initializer_settings");
            ?? O = xp1VarA3 != null ? xp1VarA3.o() : gm2Var;
            ?? O2 = (O == 0 || (xp1VarA = O.A("config")) == null) ? gm2Var : xp1VarA.o();
            if (O2 == 0) {
                O2 = new defpackage.fq1();
            }
            LinkedHashMap linkedHashMap7 = new LinkedHashMap();
            Iterator it3 = ((defpackage.hx1) O2.a.entrySet()).iterator();
            while (((gx1) it3).hasNext()) {
                defpackage.ix1 ix1VarC2 = ((gx1) it3).c();
                String str3 = (String) ix1VarC2.getKey();
                defpackage.xp1 xp1Var8 = (defpackage.xp1) ix1VarC2.getValue();
                str3.getClass();
                xp1Var8.getClass();
                k8 k8VarD = d(xp1Var8.o());
                if (k8VarD != null) {
                    it = it3;
                    gm2Var2 = new defpackage.gm2(str3, k8VarD);
                } else {
                    it = it3;
                    gm2Var2 = gm2Var;
                }
                if (gm2Var2 != null) {
                    linkedHashMap7.put(gm2Var2.a, gm2Var2.b);
                }
                it3 = it;
            }
            zp4 zp4VarA = mg.A();
            zp4VarA.getClass();
            ?? vgVar = new vg(zp4VarA);
            vgVar.j();
            vgVar.a(j);
            vgVar.b(jE);
            vgVar.a(strA);
            vgVar.a(vgVar.h(), arrayList);
            ?? string = fq1VarD != null ? fq1VarD.toString() : gm2Var;
            if (string == 0) {
                string = "";
            }
            vgVar.b(string);
            vgVar.d(vgVar.e(), linkedHashMap);
            vgVar.g(vgVar.i(), linkedHashMap4);
            vgVar.f(vgVar.g(), linkedHashMap5);
            vgVar.a(vgVar.b(), linkedHashMap6);
            vgVar.e(vgVar.f(), linkedHashMap7);
            vgVar.c(vgVar.d(), linkedHashMap2);
            vgVar.b(vgVar.c(), linkedHashMap3);
            return new defpackage.gm2(vgVar.a(), fq1Var2);
        } catch (Exception e2) {
            e = e2;
            gm2Var = null;
        }
    }

    public static defpackage.gm2 b(defpackage.fq1 fq1Var) {
        try {
            if (fp0.a("GoogleMobileAds", 2)) {
                sp3 sp3VarA = fp0.a();
                sp3VarA.getClass();
                Iterator itR = sp3VarA.c.r(sp3VarA, "AppSettings MediationConfig for request signals: " + fq1Var);
                while (true) {
                    qp3 qp3Var = (qp3) itR;
                    if (!qp3Var.hasNext()) {
                        break;
                    }
                    String str = (String) qp3Var.next();
                    Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str);
                }
            }
            String strA = xc1.a(fq1Var, "format", "");
            Locale locale = Locale.ROOT;
            String lowerCase = strA.toLowerCase(locale);
            lowerCase.getClass();
            String lowerCase2 = xc1.a(fq1Var, "ad_unit_id", "").toLowerCase(locale);
            lowerCase2.getClass();
            defpackage.xp1 xp1VarA = fq1Var.A("request_signals");
            if (lowerCase.length() != 0 && lowerCase2.length() != 0 && xp1VarA != null) {
                return new defpackage.gm2(lowerCase2 + "," + lowerCase, xp1VarA.toString());
            }
            return null;
        } catch (Exception e) {
            r33.a(e);
            return null;
        }
    }

    public static v6 c(defpackage.fq1 fq1Var) {
        aw4 aw4VarR = v6.r();
        aw4VarR.getClass();
        x6 x6Var = new x6(aw4VarR);
        if (fp0.a("GoogleMobileAds", 2)) {
            sp3 sp3VarA = fp0.a();
            sp3VarA.getClass();
            Iterator itR = sp3VarA.c.r(sp3VarA, "AdUnitPatterns: " + fq1Var);
            while (true) {
                qp3 qp3Var = (qp3) itR;
                if (!qp3Var.hasNext()) {
                    break;
                }
                String str = (String) qp3Var.next();
                Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str);
            }
        }
        rf0 rf0VarC = x6Var.c();
        defpackage.pp1 pp1VarB = fq1Var.B("including");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        if (pp1VarB != null) {
            ArrayList arrayList2 = pp1VarB.a;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                int i4 = i2 + 1;
                if (i2 < 0) {
                    ei4.A();
                    throw null;
                }
                defpackage.xp1 xp1Var = (defpackage.xp1) obj;
                xp1Var.getClass();
                String strS = xp1Var.s();
                if (strS != null) {
                    arrayList.add(strS);
                }
                i2 = i4;
            }
        }
        x6Var.b(rf0VarC, arrayList);
        rf0 rf0VarB = x6Var.b();
        defpackage.pp1 pp1VarB2 = fq1Var.B("excluding");
        ArrayList arrayList3 = new ArrayList();
        if (pp1VarB2 != null) {
            ArrayList arrayList4 = pp1VarB2.a;
            int size2 = arrayList4.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList4.get(i5);
                i5++;
                int i6 = i + 1;
                if (i < 0) {
                    ei4.A();
                    throw null;
                }
                defpackage.xp1 xp1Var2 = (defpackage.xp1) obj2;
                xp1Var2.getClass();
                String strS2 = xp1Var2.s();
                if (strS2 != null) {
                    arrayList3.add(strS2);
                }
                i = i6;
            }
        }
        x6Var.a(rf0VarB, arrayList3);
        String lowerCase = xc1.a(fq1Var, "effective_ad_unit_id", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        x6Var.a(lowerCase);
        return x6Var.a();
    }

    public static k8 d(defpackage.fq1 fq1Var) {
        try {
            ep4 ep4VarQ = k8.q();
            ep4VarQ.getClass();
            List listUnmodifiableList = Collections.unmodifiableList(((k8) ep4VarQ.b).initializationData_);
            listUnmodifiableList.getClass();
            new rf0(listUnmodifiableList);
            defpackage.xp1 xp1VarA = fq1Var.A("data");
            defpackage.pp1 pp1VarK = xp1VarA != null ? xp1VarA.k() : null;
            ArrayList arrayList = new ArrayList();
            if (pp1VarK != null) {
                ArrayList arrayList2 = pp1VarK.a;
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = i + 1;
                    if (i < 0) {
                        ei4.A();
                        throw null;
                    }
                    defpackage.xp1 xp1Var = (defpackage.xp1) obj;
                    xp1Var.getClass();
                    arrayList.add(e(xp1Var.o()));
                    i = i3;
                }
            }
            ep4VarQ.b();
            k8 k8Var = (k8) ep4VarQ.b;
            sr4 sr4Var = k8Var.initializationData_;
            if (!((j) sr4Var).a) {
                k8Var.initializationData_ = ei4.c(sr4Var);
            }
            em4.a(arrayList, k8Var.initializationData_);
            ro0 ro0VarA = ep4VarQ.a();
            ro0VarA.getClass();
            return (k8) ro0VarA;
        } catch (Exception e) {
            List list = n95.a(e, e).s;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getName();
            }
            list.add(message);
            return null;
        }
    }

    public static n8 e(defpackage.fq1 fq1Var) {
        gq4 gq4VarQ = n8.q();
        gq4VarQ.getClass();
        defpackage.xp1 xp1VarA = fq1Var.A("format");
        String strS = xp1VarA != null ? xp1VarA.s() : null;
        if (strS == null) {
            strS = "";
        }
        gq4VarQ.b();
        n8 n8Var = (n8) gq4VarQ.b;
        n8Var.getClass();
        n8Var.bitField0_ |= 1;
        n8Var.format_ = strS;
        defpackage.xp1 xp1VarA2 = fq1Var.A("data");
        if (xp1VarA2 != null) {
            defpackage.fq1 fq1VarO = xp1VarA2.o();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = ((defpackage.hx1) fq1VarO.a.entrySet()).iterator();
            while (((gx1) it).hasNext()) {
                defpackage.ix1 ix1VarC = ((gx1) it).c();
                String str = (String) ix1VarC.getKey();
                defpackage.xp1 xp1Var = (defpackage.xp1) ix1VarC.getValue();
                str.getClass();
                xp1Var.getClass();
                linkedHashMap.put(str, xp1Var.s());
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                Map mapUnmodifiableMap = Collections.unmodifiableMap(Collections.unmodifiableMap(((n8) gq4VarQ.b).extras_));
                mapUnmodifiableMap.getClass();
                new sf0(mapUnmodifiableMap);
                str3.getClass();
                str2.getClass();
                gq4VarQ.b();
                n8 n8Var2 = (n8) gq4VarQ.b;
                xe1 xe1Var = n8Var2.extras_;
                if (!xe1Var.a) {
                    n8Var2.extras_ = xe1Var.b();
                }
                n8Var2.extras_.put(str2, str3);
            }
        }
        ro0 ro0VarA = gq4VarQ.a();
        ro0VarA.getClass();
        return (n8) ro0VarA;
    }

    public static of1 f(defpackage.fq1 fq1Var) {
        try {
            fr4 fr4VarQ = of1.q();
            fr4VarQ.getClass();
            qf1 qf1Var = new qf1(fr4VarQ);
            if (fp0.a("GoogleMobileAds", 2)) {
                sp3 sp3VarA = fp0.a();
                sp3VarA.getClass();
                Iterator itR = sp3VarA.c.r(sp3VarA, "AppSettings MediationAdNetworkInfo: " + fq1Var);
                while (true) {
                    qp3 qp3Var = (qp3) itR;
                    if (!qp3Var.hasNext()) {
                        break;
                    }
                    String str = (String) qp3Var.next();
                    Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str);
                }
            }
            defpackage.fq1 fq1VarD = fq1Var.D("data");
            sf0 sf0VarC = qf1Var.c();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (fq1VarD != null) {
                Iterator it = ((defpackage.hx1) fq1VarD.a.entrySet()).iterator();
                while (((gx1) it).hasNext()) {
                    defpackage.ix1 ix1VarC = ((gx1) it).c();
                    String str2 = (String) ix1VarC.getKey();
                    defpackage.xp1 xp1Var = (defpackage.xp1) ix1VarC.getValue();
                    str2.getClass();
                    xp1Var.getClass();
                    linkedHashMap.put(str2, xp1Var.s());
                }
            }
            qf1Var.a(sf0VarC, linkedHashMap);
            rf0 rf0VarB = qf1Var.b();
            defpackage.pp1 pp1VarB = fq1Var.B("rtb_adapters");
            ArrayList arrayList = new ArrayList();
            int i = 0;
            if (pp1VarB != null) {
                ArrayList arrayList2 = pp1VarB.a;
                int size = arrayList2.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        ei4.A();
                        throw null;
                    }
                    defpackage.xp1 xp1Var2 = (defpackage.xp1) obj;
                    xp1Var2.getClass();
                    List list = h1.A0;
                    String strS = xp1Var2.s();
                    strS.getClass();
                    arrayList.add(defpackage.cf1.c(fq1VarD == null ? new defpackage.fq1() : fq1VarD, strS));
                    i2 = i4;
                }
            }
            qf1Var.a(rf0VarB, arrayList);
            rf0 rf0VarD = qf1Var.d();
            defpackage.pp1 pp1VarB2 = fq1Var.B("adapters");
            ArrayList arrayList3 = new ArrayList();
            if (pp1VarB2 != null) {
                ArrayList arrayList4 = pp1VarB2.a;
                int size2 = arrayList4.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList4.get(i5);
                    i5++;
                    int i6 = i + 1;
                    if (i < 0) {
                        ei4.A();
                        throw null;
                    }
                    defpackage.xp1 xp1Var3 = (defpackage.xp1) obj2;
                    xp1Var3.getClass();
                    List list2 = h1.A0;
                    String strS2 = xp1Var3.s();
                    strS2.getClass();
                    arrayList3.add(defpackage.cf1.c(fq1VarD == null ? new defpackage.fq1() : fq1VarD, strS2));
                    i = i6;
                }
            }
            qf1Var.b(rf0VarD, arrayList3);
            return qf1Var.a();
        } catch (Exception e) {
            r33.a(e);
            return null;
        }
    }

    public static defpackage.gm2 g(defpackage.fq1 fq1Var) {
        try {
            if (fp0.a("GoogleMobileAds", 2)) {
                sp3 sp3VarA = fp0.a();
                sp3VarA.getClass();
                Iterator itR = sp3VarA.c.r(sp3VarA, "Signal adapters: " + fq1Var);
                while (true) {
                    qp3 qp3Var = (qp3) itR;
                    if (!qp3Var.hasNext()) {
                        break;
                    }
                    String str = (String) qp3Var.next();
                    Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str);
                }
            }
            String strA = xc1.a(fq1Var, "adapter_class_name", "");
            if (strA.length() == 0) {
                return null;
            }
            jr4 jr4VarR = om.r();
            jr4VarR.getClass();
            qm qmVar = new qm(jr4VarR);
            qmVar.a(strA);
            qmVar.b(xc1.a(fq1Var, "collect_signals", false));
            qmVar.a(true);
            sf0 sf0VarB = qmVar.b();
            defpackage.xp1 xp1VarA = fq1Var.A("data");
            defpackage.fq1 fq1VarO = xp1VarA != null ? xp1VarA.o() : null;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (fq1VarO != null) {
                Iterator it = ((defpackage.hx1) fq1VarO.a.entrySet()).iterator();
                while (((gx1) it).hasNext()) {
                    defpackage.ix1 ix1VarC = ((gx1) it).c();
                    String str2 = (String) ix1VarC.getKey();
                    defpackage.xp1 xp1Var = (defpackage.xp1) ix1VarC.getValue();
                    str2.getClass();
                    xp1Var.getClass();
                    linkedHashMap.put(str2, xp1Var.s());
                }
            }
            qmVar.a(sf0VarB, linkedHashMap);
            return new defpackage.gm2(strA, qmVar.a());
        } catch (Exception e) {
            r33.a(e);
            return null;
        }
    }

    public static om a(defpackage.fq1 fq1Var, String str, String str2) {
        try {
            if (!is3.G(xc1.a(fq1Var, "platform", ""), str2, true)) {
                return null;
            }
            if (fp0.a("GoogleMobileAds", 2)) {
                sp3 sp3VarA = fp0.a();
                sp3VarA.getClass();
                Iterator itR = sp3VarA.c.r(sp3VarA, "Adapter settings from permission set: " + fq1Var);
                while (true) {
                    qp3 qp3Var = (qp3) itR;
                    if (!qp3Var.hasNext()) {
                        break;
                    }
                    String str3 = (String) qp3Var.next();
                    Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str3);
                }
            }
            jr4 jr4VarR = om.r();
            jr4VarR.getClass();
            qm qmVar = new qm(jr4VarR);
            qmVar.a(str);
            String lowerCase = xc1.a(fq1Var, "platform", "").toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            qmVar.b(lowerCase);
            qmVar.b(xc1.a(fq1Var, "collect_secure_signals", false));
            qmVar.a(xc1.a(fq1Var, "collect_secure_signals_on_full_app", false));
            sf0 sf0VarB = qmVar.b();
            defpackage.xp1 xp1VarA = fq1Var.A("data");
            defpackage.fq1 fq1VarO = xp1VarA != null ? xp1VarA.o() : null;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (fq1VarO != null) {
                Iterator it = ((defpackage.hx1) fq1VarO.a.entrySet()).iterator();
                while (((gx1) it).hasNext()) {
                    defpackage.ix1 ix1VarC = ((gx1) it).c();
                    String str4 = (String) ix1VarC.getKey();
                    defpackage.xp1 xp1Var = (defpackage.xp1) ix1VarC.getValue();
                    str4.getClass();
                    xp1Var.getClass();
                    linkedHashMap.put(str4, xp1Var.s());
                }
            }
            qmVar.a(sf0VarB, linkedHashMap);
            return qmVar.a();
        } catch (Exception e) {
            r33.a(e);
            return null;
        }
    }

    public static jw a(defpackage.fq1 fq1Var, defpackage.fq1 fq1Var2) {
        fq1Var.getClass();
        defpackage.jx1 jx1Var = fq1Var.a;
        fq1Var2.getClass();
        try {
            fo4 fo4VarV = jw.v();
            fo4VarV.getClass();
            String strH = new com.google.gson.a().h(fq1Var2);
            fo4VarV.b();
            jw jwVar = (jw) fo4VarV.b;
            jwVar.getClass();
            jwVar.bitField0_ |= 1;
            jwVar.consentStringJson_ = strH;
            String strS = fq1Var.A("consent_state").s();
            strS.getClass();
            fo4VarV.b();
            jw jwVar2 = (jw) fo4VarV.b;
            jwVar2.getClass();
            jwVar2.bitField0_ |= 2;
            jwVar2.consentStateJson_ = strS;
            defpackage.br brVar = defpackage.dr.e;
            String strS2 = fq1Var.A("allowlist").s();
            strS2.getClass();
            eu euVarA = eu.a(brVar.a(strS2));
            euVarA.getClass();
            fo4VarV.b();
            jw jwVar3 = (jw) fo4VarV.b;
            jwVar3.getClass();
            jwVar3.consentAllowlist_ = euVarA;
            jwVar3.bitField0_ |= 16;
            String strS3 = fq1Var.A("client_pat").s();
            strS3.getClass();
            u22 u22VarA = u22.a(Base64.decode(strS3, 0));
            u22VarA.getClass();
            fo4VarV.b();
            jw jwVar4 = (jw) fo4VarV.b;
            jwVar4.getClass();
            jwVar4.patternMatchingFlag_ = u22VarA;
            jwVar4.bitField0_ |= 4;
            String strS4 = fq1Var.A("client_pre").s();
            strS4.getClass();
            g52 g52VarA = g52.a(Base64.decode(strS4, 0));
            g52VarA.getClass();
            fo4VarV.b();
            jw jwVar5 = (jw) fo4VarV.b;
            jwVar5.getClass();
            jwVar5.preProcessingFlag_ = g52VarA;
            jwVar5.bitField0_ |= 8;
            Map mapUnmodifiableMap = Collections.unmodifiableMap(Collections.unmodifiableMap(((jw) fo4VarV.b).concatenatedSignalsMap_));
            mapUnmodifiableMap.getClass();
            new sf0(mapUnmodifiableMap);
            com.google.gson.a aVar = new com.google.gson.a();
            String strS5 = fq1Var.A("arr_params").s();
            strS5.getClass();
            defpackage.jx1 jx1Var2 = ((defpackage.fq1) aVar.d(strS5, new a44(defpackage.fq1.class))).a;
            jx1Var2.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap(defpackage.y32.L(jx1Var2.d));
            for (Object obj : (defpackage.hx1) jx1Var2.entrySet()) {
                linkedHashMap.put(((Map.Entry) obj).getKey(), ((defpackage.xp1) ((Map.Entry) obj).getValue()).p().s());
            }
            fo4VarV.b();
            jw jwVar6 = (jw) fo4VarV.b;
            xe1 xe1Var = jwVar6.concatenatedSignalsMap_;
            if (!xe1Var.a) {
                jwVar6.concatenatedSignalsMap_ = xe1Var.b();
            }
            jwVar6.concatenatedSignalsMap_.putAll(linkedHashMap);
            ro0 ro0VarA = fo4VarV.a();
            ro0VarA.getClass();
            return (jw) ro0VarA;
        } catch (Exception e) {
            List list = n95.a(e, e).s;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getName();
            }
            list.add(message);
            return null;
        }
    }

    public static defpackage.gm2 a(defpackage.fq1 fq1Var) {
        try {
            if (fp0.a("GoogleMobileAds", 2)) {
                sp3 sp3VarA = fp0.a();
                sp3VarA.getClass();
                Iterator itR = sp3VarA.c.r(sp3VarA, "AppSettings MediationConfig: " + fq1Var);
                while (true) {
                    qp3 qp3Var = (qp3) itR;
                    if (!qp3Var.hasNext()) {
                        break;
                    }
                    String str = (String) qp3Var.next();
                    Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str);
                }
            }
            String strA = xc1.a(fq1Var, "format");
            Locale locale = Locale.ROOT;
            String lowerCase = strA.toLowerCase(locale);
            lowerCase.getClass();
            String lowerCase2 = xc1.a(fq1Var, "ad_unit_id").toLowerCase(locale);
            lowerCase2.getClass();
            if (lowerCase.length() != 0 && lowerCase2.length() != 0) {
                defpackage.fq1 fq1VarD = fq1Var.D("mediation_config");
                defpackage.pp1 pp1VarB = fq1VarD != null ? fq1VarD.B("ad_networks") : null;
                ArrayList arrayList = new ArrayList();
                if (pp1VarB != null) {
                    ArrayList arrayList2 = pp1VarB.a;
                    int size = arrayList2.size();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        int i3 = i + 1;
                        if (i >= 0) {
                            defpackage.xp1 xp1Var = (defpackage.xp1) obj;
                            xp1Var.getClass();
                            of1 of1VarF = f(xp1Var.o());
                            if (of1VarF != null) {
                                arrayList.add(of1VarF);
                            }
                            i = i3;
                        } else {
                            ei4.A();
                            throw null;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    String str2 = lowerCase2 + "," + lowerCase;
                    bv4 bv4VarQ = tg1.q();
                    bv4VarQ.getClass();
                    vg1 vg1Var = new vg1(bv4VarQ);
                    vg1Var.a(vg1Var.b(), arrayList);
                    return new defpackage.gm2(str2, vg1Var.a());
                }
            }
            return null;
        } catch (Exception e) {
            r33.a(e);
            return null;
        }
    }

    public static defpackage.gm2 a(defpackage.fq1 fq1Var, String str) {
        try {
            if (fp0.a("GoogleMobileAds", 2)) {
                sp3 sp3VarA = fp0.a();
                sp3VarA.getClass();
                Iterator itR = sp3VarA.c.r(sp3VarA, "Adapter settings: " + fq1Var);
                while (true) {
                    qp3 qp3Var = (qp3) itR;
                    if (!qp3Var.hasNext()) {
                        break;
                    }
                    String str2 = (String) qp3Var.next();
                    Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str2);
                }
            }
            String strA = xc1.a(fq1Var, "adapter_class_name", "");
            if (strA.length() == 0) {
                return null;
            }
            defpackage.xp1 xp1VarA = fq1Var.A("permission_set");
            defpackage.pp1 pp1VarK = xp1VarA != null ? xp1VarA.k() : null;
            ArrayList arrayList = new ArrayList();
            if (pp1VarK != null) {
                ArrayList arrayList2 = pp1VarK.a;
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = i + 1;
                    if (i >= 0) {
                        defpackage.xp1 xp1Var = (defpackage.xp1) obj;
                        xp1Var.getClass();
                        om omVarA = a(xp1Var.o(), strA, str);
                        defpackage.gm2 gm2Var = omVarA != null ? new defpackage.gm2(strA, omVarA) : null;
                        if (gm2Var != null) {
                            arrayList.add(gm2Var);
                        }
                        i = i3;
                    } else {
                        ei4.A();
                        throw null;
                    }
                }
            }
            return (defpackage.gm2) defpackage.l50.Q(arrayList);
        } catch (Exception e) {
            r33.a(e);
            return null;
        }
    }

    public static z6 a(defpackage.pp1 pp1Var) {
        try {
            ty4 ty4VarQ = z6.q();
            ty4VarQ.getClass();
            b7 b7Var = new b7(ty4VarQ);
            if (fp0.a("GoogleMobileAds", 2)) {
                sp3 sp3VarA = fp0.a();
                sp3VarA.getClass();
                Iterator itR = sp3VarA.c.r(sp3VarA, "AdUnitPatterns: " + pp1Var);
                while (true) {
                    qp3 qp3Var = (qp3) itR;
                    if (!qp3Var.hasNext()) {
                        break;
                    }
                    String str = (String) qp3Var.next();
                    Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str);
                }
            }
            rf0 rf0VarB = b7Var.b();
            ArrayList arrayList = new ArrayList();
            if (pp1Var != null) {
                ArrayList arrayList2 = pp1Var.a;
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = i + 1;
                    if (i >= 0) {
                        defpackage.xp1 xp1Var = (defpackage.xp1) obj;
                        xp1Var.getClass();
                        arrayList.add(c(xp1Var.o()));
                        i = i3;
                    } else {
                        ei4.A();
                        throw null;
                    }
                }
            }
            b7Var.a(rf0VarB, arrayList);
            return b7Var.a();
        } catch (Exception e) {
            r33.a(e);
            return null;
        }
    }
}
