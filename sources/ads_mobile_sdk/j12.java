package ads_mobile_sdk;

import android.content.Context;
import android.os.Bundle;
import android.widget.ImageView;
import defpackage.a44;
import defpackage.a94;
import defpackage.bs3;
import defpackage.cw0;
import defpackage.ei4;
import defpackage.ev4;
import defpackage.gx1;
import defpackage.id2;
import defpackage.is3;
import defpackage.s82;
import defpackage.tu4;
import defpackage.xw;
import defpackage.yg3;
import defpackage.yi4;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j12 implements yi4 {
    public final g12 a;
    public final tu4 b;
    public final cm0 c;
    public final com.google.gson.a d;
    public final sn1 e;
    public final Context f;

    public j12(g12 g12Var, tu4 tu4Var, cm0 cm0Var, com.google.gson.a aVar, sn1 sn1Var, Context context) {
        g12Var.getClass();
        tu4Var.getClass();
        cm0Var.getClass();
        aVar.getClass();
        sn1Var.getClass();
        context.getClass();
        this.a = g12Var;
        this.b = tu4Var;
        this.c = cm0Var;
        this.d = aVar;
        this.e = sn1Var;
        this.f = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006d A[PHI: r0
      0x006d: PHI (r0v15 java.lang.Object) = (r0v13 java.lang.Object), (r0v19 java.lang.Object), (r0v21 java.lang.Object), (r0v22 java.lang.Object) binds: [B:68:0x01b4, B:57:0x0149, B:31:0x0075, B:28:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0235 A[PHI: r24
      0x0235: PHI (r24v2 java.lang.Object) = (r24v1 java.lang.Object), (r24v4 java.lang.Object) binds: [B:90:0x02cd, B:80:0x0231] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.yi4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.bs0 r29, java.util.Map r30, defpackage.ee0 r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 745
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.j12.a(ads_mobile_sdk.bs0, java.util.Map, ee0):java.lang.Object");
    }

    public final ev4 b(Map map) {
        List listA;
        defpackage.a6 a6VarA;
        id2 id2Var;
        a94 a94Var;
        boolean zEquals;
        boolean z;
        ImageView.ScaleType scaleType;
        ImageView.ScaleType scaleType2;
        boolean zEquals2;
        ImageView.ScaleType scaleTypeValueOf;
        Integer numL;
        a94 a94Var2;
        String str;
        String str2 = (String) map.get("adUnitId");
        if (str2 == null || bs3.U(str2)) {
            return new mp0("No OOCT ad unit ID specified.");
        }
        String str3 = (String) map.get("format");
        if (str3 != null) {
            rh2.b.getClass();
            LinkedHashMap linkedHashMap = rh2.c;
            String lowerCase = str3.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            rh2 rh2Var = (rh2) linkedHashMap.get(lowerCase);
            if (rh2Var != null) {
                if (rh2Var == rh2.d) {
                    return new mp0("No OOCT format specified.");
                }
                defpackage.k6 k6VarA = defpackage.k6.g;
                ImageView.ScaleType scaleType3 = ImageView.ScaleType.CENTER_INSIDE;
                String str4 = (String) map.get("serverSideVerificationUserId");
                defpackage.h6 h6Var = null;
                yg3 yg3Var = (str4 == null || (str = (String) map.get("serverSideVerificationRewardString")) == null) ? null : new yg3(str4, str);
                if (this.c.V()) {
                    Object obj = map.get("adUnitId");
                    obj.getClass();
                    defpackage.g6 g6Var = new defpackage.g6((String) obj);
                    String str5 = (String) map.get("keywords");
                    HashSet hashSet = g6Var.f;
                    if (str5 != null) {
                        for (String str6 : a(str5, "keywords")) {
                            str6.getClass();
                            hashSet.add(str6);
                        }
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("request_origin", "inspector_ooct");
                    String str7 = (String) map.get("networkExtras");
                    if (str7 != null) {
                        try {
                            com.google.gson.a aVar = this.d;
                            aVar.getClass();
                            bundle.putAll(xc1.a(str7));
                        } catch (defpackage.mq1 e) {
                            ((w23) this.b).a("Failed to parse OOCT network extras.", e);
                        }
                    }
                    g6Var.b(bundle);
                    String str8 = (String) map.get("customTargeting");
                    LinkedHashMap linkedHashMap2 = g6Var.d;
                    if (str8 != null) {
                        try {
                            com.google.gson.a aVar2 = this.d;
                            aVar2.getClass();
                            Iterator it = ((defpackage.hx1) ((defpackage.fq1) aVar2.d(str8, new a44(defpackage.fq1.class))).a.entrySet()).iterator();
                            while (((gx1) it).hasNext()) {
                                defpackage.ix1 ix1VarC = ((gx1) it).c();
                                String str9 = (String) ix1VarC.getKey();
                                defpackage.xp1 xp1Var = (defpackage.xp1) ix1VarC.getValue();
                                xp1Var.getClass();
                                if ((xp1Var instanceof defpackage.iq1) && (xp1Var.p().a instanceof String)) {
                                    str9.getClass();
                                    String strS = xp1Var.p().s();
                                    strS.getClass();
                                    linkedHashMap2.put(str9, strS);
                                }
                            }
                        } catch (defpackage.mq1 e2) {
                            ((w23) this.b).a("Failed to parse OOCT custom targeting.", e2);
                        }
                    }
                    String str10 = (String) map.get("contentUrl");
                    if (str10 != null) {
                        if (str10.length() <= 0) {
                            xw.l("Content URL must be non-empty.");
                            return null;
                        }
                        g6Var.c = str10;
                    }
                    String str11 = (String) map.get("neighboringContentUrlStrings");
                    if (str11 != null) {
                    }
                    String str12 = (String) map.get("publisherProvidedId");
                    if (str12 != null) {
                        g6Var.i = str12;
                    }
                    String str13 = (String) map.get("categoryExclusions");
                    LinkedHashSet linkedHashSet = g6Var.b;
                    if (str13 != null) {
                        for (String str14 : a(str13, "categoryExclusions")) {
                            str14.getClass();
                            linkedHashSet.add(str14);
                        }
                    }
                    String str15 = g6Var.a;
                    if (str15 == null) {
                        xw.l("Ad unit ID cannot be null.");
                        return null;
                    }
                    listA = null;
                    defpackage.h6 h6Var2 = new defpackage.h6(str15, linkedHashSet, g6Var.c, linkedHashMap2, g6Var.e, hashSet, g6Var.g, g6Var.h, g6Var.i);
                    k6VarA = a(map);
                    id2 id2VarB = this.e.b((String) map.get("mediaAspectRatio"));
                    a6VarA = this.e.a((String) map.get("preferredAdChoicesPosition"));
                    if (map.containsKey("clickToExpandRequested") || map.containsKey("customControlsRequested") || map.containsKey("startMuted")) {
                        String str16 = (String) map.get("startMuted");
                        boolean zEquals3 = str16 != null ? str16.equals("1") : true;
                        String str17 = (String) map.get("customControlsRequested");
                        boolean zEquals4 = str17 != null ? str17.equals("1") : false;
                        String str18 = (String) map.get("clickToExpandRequested");
                        a94Var2 = new a94(zEquals3, zEquals4, str18 != null ? str18.equals("1") : false);
                    } else {
                        a94Var2 = null;
                    }
                    String str19 = (String) map.get("disableImageLoading");
                    boolean zEquals5 = str19 != null ? str19.equals("1") : false;
                    String str20 = (String) map.get("customMuteThisAdRequested");
                    if (str20 != null) {
                        zEquals = str20.equals("1");
                        a94 a94Var3 = a94Var2;
                        z = zEquals5;
                        h6Var = h6Var2;
                        a94Var = a94Var3;
                        id2Var = id2VarB;
                    } else {
                        a94 a94Var4 = a94Var2;
                        z = zEquals5;
                        h6Var = h6Var2;
                        a94Var = a94Var4;
                        id2Var = id2VarB;
                        zEquals = false;
                    }
                } else {
                    listA = null;
                    id2 id2Var2 = id2.a;
                    a6VarA = defpackage.a6.TOP_RIGHT;
                    id2Var = id2Var2;
                    a94Var = null;
                    zEquals = false;
                    z = false;
                }
                String str21 = (String) map.get("bannerPosition");
                String str22 = "CENTER";
                defpackage.k6 k6Var = k6VarA;
                if (str21 != null) {
                    int iHashCode = str21.hashCode();
                    scaleType = scaleType3;
                    if (iHashCode == 83253 ? str21.equals("TOP") : iHashCode == 1965067819 ? str21.equals("BOTTOM") : !(iHashCode != 1984282709 || !str21.equals("CENTER"))) {
                        str22 = str21;
                    }
                } else {
                    scaleType = scaleType3;
                }
                String str23 = (String) map.get("immersiveMode");
                if (str23 != null) {
                    scaleType2 = scaleType;
                    zEquals2 = str23.equals("1");
                } else {
                    scaleType2 = scaleType;
                    zEquals2 = false;
                }
                String str24 = (String) map.get("customNativeTemplates");
                if (str24 != null) {
                    listA = a(str24, "customNativeTemplates");
                }
                String str25 = (String) map.get("imageScaleType");
                if (str25 != null) {
                    try {
                        scaleTypeValueOf = ImageView.ScaleType.valueOf(str25);
                    } catch (IllegalArgumentException e3) {
                        ((w23) this.b).a("Failed to parse OOCT image scale type: ".concat(str25), e3);
                        scaleTypeValueOf = scaleType2;
                    }
                } else {
                    scaleTypeValueOf = scaleType2;
                }
                String str26 = (String) map.get("bannerWidthConstraint");
                return new op0(new i12(str2, rh2Var, a6VarA, h6Var, k6Var, zEquals, listA, z, id2Var, yg3Var, a94Var, str22, zEquals2, scaleTypeValueOf, (str26 == null || (numL = is3.L(str26)) == null) ? 0 : numL.intValue()));
            }
        }
        return new mp0("No OOCT format specified.");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005d, code lost:
    
        if (r1.equals("INLINE_ADAPTIVE_PORTRAIT") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0061, code lost:
    
        r6 = r17;
        r5 = "INLINE_ADAPTIVE";
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
    
        if (r1.equals("LARGE_ANCHORED_ADAPTIVE_LANDSCAPE") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0075, code lost:
    
        if (r1.equals("ANCHORED_ADAPTIVE") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007d, code lost:
    
        if (r1.equals("LARGE_ANCHORED_ADAPTIVE_PORTRAIT") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0085, code lost:
    
        if (r1.equals("LARGE_ANCHORED_ADAPTIVE") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009a, code lost:
    
        if (r1.equals("FIXED") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a1, code lost:
    
        if (r1.equals("ANCHORED_ADAPTIVE_LANDSCAPE") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00aa, code lost:
    
        if (r1.equals("INLINE_ADAPTIVE_MAX_HEIGHT") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ad, code lost:
    
        if (r17 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00af, code lost:
    
        if (r16 != null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b6, code lost:
    
        if (r1.equals("FIXED") == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c5, code lost:
    
        return new defpackage.k6(r17.intValue(), r16.intValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c6, code lost:
    
        r0 = defpackage.k6.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d4, code lost:
    
        return defpackage.n52.s(r17.intValue(), r16.intValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d5, code lost:
    
        ((ads_mobile_sdk.w23) r19.b).a(defpackage.s82.q("Failed to create ", r1, " ad size."), new java.lang.NumberFormatException(defpackage.s82.r("Width (", r2, ") or height (", r5, ") is not a number.")));
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ed, code lost:
    
        return defpackage.k6.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f2, code lost:
    
        if (r1.equals("INLINE_ADAPTIVE_LANDSCAPE") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f9, code lost:
    
        if (r1.equals("ANCHORED_ADAPTIVE_PORTRAIT") == false) goto L64;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.k6 a(java.util.Map r20) {
        /*
            Method dump skipped, instruction units count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.j12.a(java.util.Map):k6");
    }

    public final List a(String str, String str2) {
        try {
            com.google.gson.a aVar = this.d;
            aVar.getClass();
            defpackage.pp1 pp1Var = (defpackage.pp1) aVar.d(str, new a44(defpackage.pp1.class));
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
                        String strS = xp1Var.s();
                        if (strS != null) {
                            arrayList.add(strS);
                        }
                        i = i3;
                    } else {
                        ei4.A();
                        throw null;
                    }
                }
            }
            return arrayList;
        } catch (defpackage.mq1 e) {
            ((w23) this.b).a(s82.q("Failed to parse OOCT string array: ", str2, "."), e);
            return cw0.a;
        }
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_OUT_OF_CONTEXT_TESTING;
    }
}
