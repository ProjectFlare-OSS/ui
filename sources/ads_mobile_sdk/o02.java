package ads_mobile_sdk;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import defpackage.bs3;
import defpackage.cw4;
import defpackage.nv4;
import defpackage.xw;
import defpackage.yi0;
import defpackage.yi4;
import java.net.URISyntaxException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o02 implements yi4 {
    public final Context a;
    public final cm0 b;
    public final dr0 c;
    public final g6 d;
    public final e2 e;
    public final x f;
    public final nv4 g;
    public final nv4 h;
    public final lj1 i;
    public final hi j;
    public final rh2 k;
    public final o50 l;
    public final ui0 m;
    public final h1 n;
    public final zl2 o;
    public final aw1 p;
    public final k42 q;

    public o02(Context context, cm0 cm0Var, dr0 dr0Var, g6 g6Var, e2 e2Var, x xVar, cw4 cw4Var, cw4 cw4Var2, lj1 lj1Var, hi hiVar, rh2 rh2Var, o50 o50Var, ui0 ui0Var, h1 h1Var, zl2 zl2Var, aw1 aw1Var, k42 k42Var) {
        context.getClass();
        cm0Var.getClass();
        dr0Var.getClass();
        g6Var.getClass();
        e2Var.getClass();
        xVar.getClass();
        cw4Var.getClass();
        cw4Var2.getClass();
        lj1Var.getClass();
        hiVar.getClass();
        rh2Var.getClass();
        o50Var.getClass();
        ui0Var.getClass();
        h1Var.getClass();
        zl2Var.getClass();
        aw1Var.getClass();
        k42Var.getClass();
        this.a = context;
        this.b = cm0Var;
        this.c = dr0Var;
        this.d = g6Var;
        this.e = e2Var;
        this.f = xVar;
        this.g = cw4Var;
        this.h = cw4Var2;
        this.i = lj1Var;
        this.j = hiVar;
        this.k = rh2Var;
        this.l = o50Var;
        this.m = ui0Var;
        this.n = h1Var;
        this.o = zl2Var;
        this.p = aw1Var;
        this.q = k42Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x03c5, code lost:
    
        if (r8.a(r7, r10) != r11) goto L161;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0449 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v27, types: [int] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v31, types: [int] */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r13v10, types: [ads_mobile_sdk.o02, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [int] */
    /* JADX WARN: Type inference failed for: r19v0, types: [ads_mobile_sdk.o02, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r1v52, types: [int] */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r1v57 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r1v60 */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v35, types: [int] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r3v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v34, types: [ads_mobile_sdk.o02] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v24, types: [ads_mobile_sdk.o02, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    @Override // defpackage.yi4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.bs0 r20, java.util.Map r21, defpackage.ee0 r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1142
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.o02.a(ads_mobile_sdk.bs0, java.util.Map, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(ads_mobile_sdk.bs0 r10, java.util.Map r11, defpackage.ee0 r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.o02.b(ads_mobile_sdk.bs0, java.util.Map, ee0):java.lang.Object");
    }

    public static int b(Map map) {
        String str = (String) map.get("o");
        if (str == null) {
            return -1;
        }
        int iHashCode = str.hashCode();
        return iHashCode != 99 ? iHashCode != 108 ? (iHashCode == 112 && str.equals("p")) ? 7 : -1 : str.equals("l") ? 6 : -1 : !str.equals("c") ? -1 : 14;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_NAME_OPEN;
    }

    public final Intent a(String str, Map map, bs0 bs0Var) {
        String str2 = (String) map.get("m");
        String str3 = (String) map.get("p");
        String str4 = (String) map.get("c");
        String str5 = (String) map.get("f");
        Intent intent = new Intent();
        Uri uriA = this.d.a(Uri.parse(str), bs0Var);
        if (str2 != null && !bs3.U(str2)) {
            intent.setDataAndType(uriA, str2);
        } else {
            intent.setData(uriA);
        }
        intent.setAction("android.intent.action.VIEW");
        if (str3 != null && !bs3.U(str3)) {
            intent.setPackage(str3);
        }
        if (str4 != null && !bs3.U(str4)) {
            String[] strArr = (String[]) new defpackage.e43("/").b(2, str4).toArray(new String[0]);
            if (strArr.length < 2) {
                r33.a("Could not parse component name from open GMSG: ".concat(str4), null, 6);
                return null;
            }
            intent.setClassName(strArr[0], strArr[1]);
        }
        if (str5 != null && !bs3.U(str5)) {
            try {
                intent.addFlags(Integer.parseInt(str5));
                return intent;
            } catch (NumberFormatException e) {
                r33.a("Could not parse intent flags (" + str5 + "): " + e);
            }
        }
        return intent;
    }

    public final Intent a(Map map) {
        String str = (String) map.get("p");
        if (str == null) {
            r33.a("Package name missing from open app action: " + map, null, 6);
            return null;
        }
        return this.a.getPackageManager().getLaunchIntentForPackage(str);
    }

    public final Intent a(Map map, bs0 bs0Var) {
        Intent uri;
        String str = (String) map.get("intent_url");
        if (str == null || bs3.U(str)) {
            uri = null;
        } else {
            try {
                uri = Intent.parseUri(str, 0);
                try {
                    Uri data = uri.getData();
                    if (data != null) {
                        uri.setDataAndType(this.d.a(data, bs0Var), uri.getType());
                    }
                } catch (URISyntaxException e) {
                    e = e;
                    r33.a("Error parsing the intent url (" + str + "): " + e);
                }
            } catch (URISyntaxException e2) {
                e = e2;
                uri = null;
            }
        }
        if (uri != null) {
            return uri;
        }
        String str2 = (String) map.get("u");
        if (str2 != null && !bs3.U(str2)) {
            return a(str2, map, bs0Var);
        }
        r33.a("Blank URL and invalid intent URL for an open GMSG: " + map, null, 6);
        return uri;
    }

    public final ResolveInfo a(Intent intent, List list) {
        Object next;
        ResolveInfo resolveInfoResolveActivity = this.a.getPackageManager().resolveActivity(intent, 65536);
        if (resolveInfoResolveActivity == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (defpackage.um1.d(((ResolveInfo) next).activityInfo.name, resolveInfoResolveActivity.activityInfo.name)) {
                break;
            }
        }
        if (next != null) {
            return resolveInfoResolveActivity;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0230 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0231 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [android.app.Activity, android.net.Uri, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v14, types: [ads_mobile_sdk.bs0, ads_mobile_sdk.o02, java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [ads_mobile_sdk.bs0, ads_mobile_sdk.o02, java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.util.Map r23, boolean r24, boolean r25, ads_mobile_sdk.bs0 r26, defpackage.ee0 r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.o02.a(java.util.Map, boolean, boolean, ads_mobile_sdk.bs0, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean a(ads_mobile_sdk.bs0 r5, java.lang.String r6, defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.o02.a(ads_mobile_sdk.bs0, java.lang.String, ee0):java.lang.Boolean");
    }

    public final void a(yi0 yi0Var, Activity activity, Uri uri, String str, Map map) {
        ActivityOptions activityOptionsA;
        Intent intent = new Intent("android.intent.action.VIEW");
        if (yi0Var != null) {
            intent.setPackage(yi0Var.d.getPackageName());
            defpackage.ri0 ri0Var = yi0Var.c;
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", ri0Var);
            intent.putExtras(bundle);
        }
        cm0 cm0Var = this.b;
        cm0Var.getClass();
        if (((Boolean) cm0Var.a("gads:cct_v2_partial_custom_tab_config:enabled", Boolean.TRUE, vl.b)).booleanValue()) {
            String str2 = (String) map.get("cct_init_h");
            String str3 = (String) map.get("cct_bp");
            if (str2 != null && !bs3.U(str2) && Integer.parseInt(str2) > 0) {
                int i = Integer.parseInt(str2);
                if (i > 0) {
                    intent.putExtra("androidx.browser.customtabs.extra.INITIAL_ACTIVITY_HEIGHT_PX", i);
                    intent.putExtra("androidx.browser.customtabs.extra.ACTIVITY_HEIGHT_RESIZE_BEHAVIOR", 0);
                } else {
                    xw.l("Invalid value for the initialHeightPx argument");
                    return;
                }
            }
            if (str3 != null && !bs3.U(str3) && Integer.parseInt(str3) >= 0 && Integer.parseInt(str3) <= 2) {
                int i2 = Integer.parseInt(str3);
                if (i2 >= 0 && i2 <= 2) {
                    intent.putExtra("androidx.browser.customtabs.extra.CLOSE_BUTTON_POSITION", i2);
                } else {
                    xw.l("Invalid value for the position argument");
                    return;
                }
            }
        }
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle2 = new Bundle();
            bundle2.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle2);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
        intent.putExtras(new Bundle());
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
        String strA = defpackage.ui0.a();
        if (!TextUtils.isEmpty(strA)) {
            Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (!bundleExtra.containsKey("Accept-Language")) {
                bundleExtra.putString("Accept-Language", strA);
                intent.putExtra("com.android.browser.headers", bundleExtra);
            }
        }
        if (Build.VERSION.SDK_INT >= 34) {
            activityOptionsA = defpackage.ti0.a();
            defpackage.vi0.a(activityOptionsA, false);
        } else {
            activityOptionsA = null;
        }
        Bundle bundle3 = activityOptionsA != null ? activityOptionsA.toBundle() : null;
        intent.setPackage(str);
        intent.setData(uri);
        activity.startActivity(intent, bundle3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.util.Map r8, boolean r9, boolean r10, boolean r11, ads_mobile_sdk.bs0 r12, defpackage.ee0 r13) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r13 instanceof ads_mobile_sdk.m02
            if (r0 == 0) goto L13
            r0 = r13
            ads_mobile_sdk.m02 r0 = (ads_mobile_sdk.m02) r0
            int r1 = r0.g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.g = r1
            goto L18
        L13:
            ads_mobile_sdk.m02 r0 = new ads_mobile_sdk.m02
            r0.<init>(r7, r13)
        L18:
            java.lang.Object r13 = r0.e
            int r1 = r0.g
            y44 r2 = defpackage.y44.a
            r3 = 0
            r4 = 2
            r5 = 1
            lf0 r6 = defpackage.lf0.a
            if (r1 == 0) goto L3f
            if (r1 == r5) goto L33
            if (r1 != r4) goto L2d
            defpackage.wx4.L(r13)
            goto L7e
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r3
        L33:
            boolean r10 = r0.d
            boolean r9 = r0.c
            ads_mobile_sdk.bs0 r12 = r0.b
            java.util.Map r8 = r0.a
            defpackage.wx4.L(r13)
            goto L59
        L3f:
            defpackage.wx4.L(r13)
            if (r9 == 0) goto L59
            if (r11 == 0) goto L59
            ads_mobile_sdk.e2 r7 = r7.e
            r0.a = r8
            r0.b = r12
            r0.c = r9
            r0.d = r10
            r0.g = r5
            java.lang.Object r7 = r7.n(r0)
            if (r7 != r6) goto L59
            goto L7d
        L59:
            if (r10 == 0) goto L7e
            fq1 r7 = new fq1
            r7.<init>()
            java.lang.String r10 = "event_id"
            java.lang.Object r8 = r8.get(r10)
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            r7.v(r8, r9)
            r0.a = r3
            r0.b = r3
            r0.g = r4
            java.lang.String r8 = "openIntentAsync"
            java.lang.Object r7 = r12.a(r7, r8, r0)
            if (r7 != r6) goto L7e
        L7d:
            return r6
        L7e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.o02.a(java.util.Map, boolean, boolean, boolean, ads_mobile_sdk.bs0, ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d6, code lost:
    
        if (ads_mobile_sdk.zl2.a(r0, r12, r13) == r14) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00fe, code lost:
    
        if (r9.a(r5, r1, r4, r8, r2, r10, r11, r12, r13) == r14) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0100, code lost:
    
        return r14;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.util.Map r17, boolean r18, ads_mobile_sdk.bs0 r19, defpackage.ee0 r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.o02.a(java.util.Map, boolean, ads_mobile_sdk.bs0, ee0):java.lang.Object");
    }
}
