package ads_mobile_sdk;

import ads_mobile_sdk.cc0;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import defpackage.bs3;
import defpackage.e6;
import defpackage.ek4;
import defpackage.gk4;
import defpackage.mk5;
import defpackage.ow;
import defpackage.sp3;
import defpackage.tu4;
import defpackage.vl4;
import defpackage.y44;
import defpackage.ye0;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cc0 {
    public static final Uri q = Uri.parse("https://support.google.com/dfp_premium/answer/7160685#push");
    public final ye0 a;
    public final defpackage.kf0 b;
    public final kk2 c;
    public final tu4 d;
    public final x e;
    public final cm0 f;
    public final dr0 g;
    public final oh h;
    public final vl4 i;
    public final t11 j;
    public final AtomicBoolean k;
    public String l;
    public String m;
    public defpackage.fq1 n;
    public e33 o;
    public String p;

    public cc0(ye0 ye0Var, defpackage.kf0 kf0Var, kk2 kk2Var, tu4 tu4Var, x xVar, cm0 cm0Var, dr0 dr0Var, oh ohVar, vl4 vl4Var, t11 t11Var, String str) {
        ye0Var.getClass();
        kf0Var.getClass();
        kk2Var.getClass();
        tu4Var.getClass();
        xVar.getClass();
        cm0Var.getClass();
        dr0Var.getClass();
        ohVar.getClass();
        vl4Var.getClass();
        t11Var.getClass();
        str.getClass();
        this.a = ye0Var;
        this.b = kf0Var;
        this.c = kk2Var;
        this.d = tu4Var;
        this.e = xVar;
        this.f = cm0Var;
        this.g = dr0Var;
        this.h = ohVar;
        this.i = vl4Var;
        this.j = t11Var;
        this.k = new AtomicBoolean(false);
        this.o = ow.b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:157:0x0321, code lost:
    
        if (r0 == r12) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x033b, code lost:
    
        if (r0.c(r8) == r12) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01f4, code lost:
    
        if (r0 == r12) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x020e, code lost:
    
        if (r0.c(r8) == r12) goto L202;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x021e A[Catch: all -> 0x022e, TryCatch #6 {all -> 0x022e, blocks: (B:103:0x0217, B:105:0x021e, B:107:0x0225, B:109:0x0229, B:111:0x022d, B:114:0x0231, B:115:0x0236, B:116:0x0237, B:117:0x023e, B:118:0x023f, B:119:0x0246, B:120:0x0247), top: B:201:0x0217 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0247 A[Catch: all -> 0x022e, TRY_LEAVE, TryCatch #6 {all -> 0x022e, blocks: (B:103:0x0217, B:105:0x021e, B:107:0x0225, B:109:0x0229, B:111:0x022d, B:114:0x0231, B:115:0x0236, B:116:0x0237, B:117:0x023e, B:118:0x023f, B:119:0x0246, B:120:0x0247), top: B:201:0x0217 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x032b A[Catch: all -> 0x02ff, TRY_ENTER, TRY_LEAVE, TryCatch #14 {all -> 0x02ff, blocks: (B:137:0x028c, B:140:0x02a5, B:142:0x02a9, B:163:0x032b), top: B:214:0x028c }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x034a A[Catch: all -> 0x035a, TryCatch #11 {all -> 0x035a, blocks: (B:169:0x0343, B:171:0x034a, B:173:0x0351, B:175:0x0355, B:177:0x0359, B:180:0x035d, B:181:0x0362, B:182:0x0363, B:183:0x036a, B:184:0x036b, B:185:0x0372, B:186:0x0373), top: B:208:0x0343 }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0373 A[Catch: all -> 0x035a, TRY_LEAVE, TryCatch #11 {all -> 0x035a, blocks: (B:169:0x0343, B:171:0x034a, B:173:0x0351, B:175:0x0355, B:177:0x0359, B:180:0x035d, B:181:0x0362, B:182:0x0363, B:183:0x036a, B:184:0x036b, B:185:0x0372, B:186:0x0373), top: B:208:0x0343 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ff A[Catch: all -> 0x01d3, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x01d3, blocks: (B:71:0x0160, B:74:0x0179, B:76:0x017d, B:97:0x01ff), top: B:203:0x0160 }] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v39, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v23, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v26, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v30, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v39, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v40, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v41, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v7, types: [ads_mobile_sdk.p23, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v8, types: [ads_mobile_sdk.o82, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v3, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v42, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v15, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.cc0 r17, defpackage.ee0 r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 916
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.cc0.a(ads_mobile_sdk.cc0, ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x01c8, code lost:
    
        if (r12.a(r4, r0, r6) == r10) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0114, code lost:
    
        if (r1.a(r4, r13, r6) == r10) goto L114;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x018e A[Catch: all -> 0x01ad, TryCatch #9 {all -> 0x01ad, blocks: (B:100:0x0188, B:102:0x018e, B:110:0x01b0, B:112:0x01b4), top: B:157:0x0188 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01b0 A[Catch: all -> 0x01ad, TryCatch #9 {all -> 0x01ad, blocks: (B:100:0x0188, B:102:0x018e, B:110:0x01b0, B:112:0x01b4), top: B:157:0x0188 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01df A[Catch: all -> 0x01ef, TryCatch #11 {all -> 0x01ef, blocks: (B:120:0x01d8, B:122:0x01df, B:124:0x01e6, B:126:0x01ea, B:128:0x01ee, B:131:0x01f2, B:132:0x01f7, B:133:0x01f8, B:134:0x01ff, B:135:0x0200, B:136:0x0207, B:137:0x0208), top: B:161:0x01d8 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0208 A[Catch: all -> 0x01ef, TRY_LEAVE, TryCatch #11 {all -> 0x01ef, blocks: (B:120:0x01d8, B:122:0x01df, B:124:0x01e6, B:126:0x01ea, B:128:0x01ee, B:131:0x01f2, B:132:0x01f7, B:133:0x01f8, B:134:0x01ff, B:135:0x0200, B:136:0x0207, B:137:0x0208), top: B:161:0x01d8 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d9 A[Catch: all -> 0x00f8, TryCatch #4 {all -> 0x00f8, blocks: (B:47:0x00d3, B:49:0x00d9, B:57:0x00fb, B:59:0x00ff), top: B:148:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fb A[Catch: all -> 0x00f8, TryCatch #4 {all -> 0x00f8, blocks: (B:47:0x00d3, B:49:0x00d9, B:57:0x00fb, B:59:0x00ff), top: B:148:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0128 A[Catch: all -> 0x0138, TryCatch #5 {all -> 0x0138, blocks: (B:66:0x0121, B:68:0x0128, B:70:0x012f, B:72:0x0133, B:74:0x0137, B:77:0x013b, B:78:0x0140, B:79:0x0141, B:80:0x0148, B:81:0x0149, B:82:0x0150, B:83:0x0151), top: B:149:0x0121 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0151 A[Catch: all -> 0x0138, TRY_LEAVE, TryCatch #5 {all -> 0x0138, blocks: (B:66:0x0121, B:68:0x0128, B:70:0x012f, B:72:0x0133, B:74:0x0137, B:77:0x013b, B:78:0x0140, B:79:0x0141, B:80:0x0148, B:81:0x0149, B:82:0x0150, B:83:0x0151), top: B:149:0x0121 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(ads_mobile_sdk.cc0 r12, defpackage.ee0 r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.cc0.b(ads_mobile_sdk.cc0, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.kb0
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.kb0 r0 = (ads_mobile_sdk.kb0) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.kb0 r0 = new ads_mobile_sdk.kb0
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.d
            int r1 = r0.f
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            ads_mobile_sdk.cc0 r7 = r0.c
            ads_mobile_sdk.dr0 r1 = r0.b
            ads_mobile_sdk.cc0 r0 = r0.a
            defpackage.wx4.L(r8)
            goto L5e
        L2c:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r3
        L32:
            defpackage.wx4.L(r8)
            ads_mobile_sdk.dr0 r1 = r7.g
            ads_mobile_sdk.cm0 r8 = r7.f
            r8.getClass()
            ads_mobile_sdk.tl r4 = ads_mobile_sdk.vl.o
            java.lang.String r5 = "gads:drx_debug:debug_device_linking_url"
            java.lang.String r6 = "https://www.google.com/dfp/linkDevice"
            java.lang.Object r8 = r8.a(r5, r6, r4)
            java.lang.String r8 = (java.lang.String) r8
            r0.a = r7
            r0.b = r1
            r0.c = r7
            r0.f = r2
            java.lang.String r2 = r7.l
            ads_mobile_sdk.t11 r4 = r7.j
            java.lang.Object r8 = r4.a(r8, r2, r3, r0)
            lf0 r0 = defpackage.lf0.a
            if (r8 != r0) goto L5d
            return r0
        L5d:
            r0 = r7
        L5e:
            android.net.Uri r8 = (android.net.Uri) r8
            r7.getClass()
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r4 = "android.intent.action.VIEW"
            r2.<init>(r4, r8)
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
            java.lang.String r4 = "android.support.customtabs.extra.SESSION"
            r8.putBinder(r4, r3)
            java.lang.String r7 = r7.p
            if (r7 == 0) goto L8c
            java.lang.String r3 = "com.android.browser.application_id"
            r8.putString(r3, r7)
            r2.putExtras(r8)
            r1.a(r2)
            java.util.concurrent.atomic.AtomicBoolean r7 = r0.k
            r8 = 0
            r7.set(r8)
            y44 r7 = defpackage.y44.a
            return r7
        L8c:
            java.lang.String r7 = "packageName"
            defpackage.um1.w(r7)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.cc0.c(ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e5, code lost:
    
        if (defpackage.mk5.p0(r5, r6, r2) == r12) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01b0, code lost:
    
        if (defpackage.mk5.p0(r5, r6, r2) == r12) goto L84;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0207 A[Catch: all -> 0x01ee, TRY_LEAVE, TryCatch #10 {all -> 0x01ee, blocks: (B:93:0x01d7, B:95:0x01de, B:97:0x01e5, B:99:0x01e9, B:101:0x01ed, B:104:0x01f1, B:105:0x01f6, B:106:0x01f7, B:107:0x01fe, B:108:0x01ff, B:109:0x0206, B:110:0x0207), top: B:133:0x01d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0115 A[Catch: all -> 0x0125, TryCatch #5 {all -> 0x0125, blocks: (B:48:0x010e, B:50:0x0115, B:52:0x011c, B:54:0x0120, B:56:0x0124, B:59:0x0128, B:60:0x012d, B:61:0x012e, B:62:0x0135, B:63:0x0136, B:64:0x013d, B:65:0x013e), top: B:124:0x010e }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013e A[Catch: all -> 0x0125, TRY_LEAVE, TryCatch #5 {all -> 0x0125, blocks: (B:48:0x010e, B:50:0x0115, B:52:0x011c, B:54:0x0120, B:56:0x0124, B:59:0x0128, B:60:0x012d, B:61:0x012e, B:62:0x0135, B:63:0x0136, B:64:0x013d, B:65:0x013e), top: B:124:0x010e }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01de A[Catch: all -> 0x01ee, TryCatch #10 {all -> 0x01ee, blocks: (B:93:0x01d7, B:95:0x01de, B:97:0x01e5, B:99:0x01e9, B:101:0x01ed, B:104:0x01f1, B:105:0x01f6, B:106:0x01f7, B:107:0x01fe, B:108:0x01ff, B:109:0x0206, B:110:0x0207), top: B:133:0x01d7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.ee0 r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.cc0.d(ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0274, code lost:
    
        if (defpackage.mk5.p0(r0, r4, r2) != r10) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x035d, code lost:
    
        if (r3.c(r2) == r10) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0432, code lost:
    
        if (defpackage.mk5.p0(r0, r5, r2) != r10) goto L186;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02b3 A[Catch: all -> 0x02c3, TryCatch #3 {all -> 0x02c3, blocks: (B:118:0x02ac, B:120:0x02b3, B:122:0x02ba, B:124:0x02be, B:126:0x02c2, B:129:0x02c6, B:130:0x02cb, B:131:0x02cc, B:132:0x02d3, B:133:0x02d4, B:134:0x02db, B:135:0x02dc), top: B:228:0x02ac }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02dc A[Catch: all -> 0x02c3, TRY_LEAVE, TryCatch #3 {all -> 0x02c3, blocks: (B:118:0x02ac, B:120:0x02b3, B:122:0x02ba, B:124:0x02be, B:126:0x02c2, B:129:0x02c6, B:130:0x02cb, B:131:0x02cc, B:132:0x02d3, B:133:0x02d4, B:134:0x02db, B:135:0x02dc), top: B:228:0x02ac }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0324 A[Catch: all -> 0x006e, TryCatch #7 {all -> 0x006e, blocks: (B:18:0x0064, B:24:0x0078, B:27:0x008a, B:158:0x0344, B:160:0x034c, B:167:0x036c, B:30:0x009c, B:152:0x031c, B:154:0x0324), top: B:235:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x034c A[Catch: all -> 0x006e, TRY_LEAVE, TryCatch #7 {all -> 0x006e, blocks: (B:18:0x0064, B:24:0x0078, B:27:0x008a, B:158:0x0344, B:160:0x034c, B:167:0x036c, B:30:0x009c, B:152:0x031c, B:154:0x0324), top: B:235:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x046e A[Catch: all -> 0x047e, TryCatch #17 {all -> 0x047e, blocks: (B:201:0x0467, B:203:0x046e, B:205:0x0475, B:207:0x0479, B:209:0x047d, B:212:0x0481, B:213:0x0486, B:214:0x0487, B:215:0x048e, B:216:0x048f, B:217:0x0496, B:218:0x0497), top: B:250:0x0467 }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0497 A[Catch: all -> 0x047e, TRY_LEAVE, TryCatch #17 {all -> 0x047e, blocks: (B:201:0x0467, B:203:0x046e, B:205:0x0475, B:207:0x0479, B:209:0x047d, B:212:0x0481, B:213:0x0486, B:214:0x0487, B:215:0x048e, B:216:0x048f, B:217:0x0496, B:218:0x0497), top: B:250:0x0467 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0168 A[Catch: all -> 0x01aa, TRY_LEAVE, TryCatch #5 {all -> 0x01aa, blocks: (B:67:0x0160, B:69:0x0168), top: B:231:0x0160 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x018f A[Catch: all -> 0x00f7, TRY_LEAVE, TryCatch #10 {all -> 0x00f7, blocks: (B:46:0x00f2, B:73:0x0187, B:75:0x018f, B:85:0x01b4, B:51:0x0108), top: B:235:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0212  */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v24, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.ee0 r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.cc0.e(ee0):java.lang.Object");
    }

    public static final void c(cc0 cc0Var, DialogInterface dialogInterface, int i) {
        cc0Var.getClass();
        cc0Var.k.set(false);
    }

    public static final void c(cc0 cc0Var, DialogInterface dialogInterface) {
        cc0Var.getClass();
        cc0Var.k.set(false);
    }

    public static final void d(cc0 cc0Var, DialogInterface dialogInterface) {
        cc0Var.getClass();
        cc0Var.k.set(false);
    }

    public static final void d(cc0 cc0Var, DialogInterface dialogInterface, int i) {
        cc0Var.getClass();
        dr0 dr0Var = cc0Var.g;
        Intent intent = new Intent("android.intent.action.VIEW", q);
        Bundle bundle = new Bundle();
        bundle.putBinder("android.support.customtabs.extra.SESSION", null);
        String str = cc0Var.p;
        if (str != null) {
            bundle.putString("com.android.browser.application_id", str);
            intent.putExtras(bundle);
            dr0Var.a(intent);
            return;
        }
        defpackage.um1.w("packageName");
        throw null;
    }

    public final Object b(defpackage.ee0 ee0Var) throws Throwable {
        t11 t11Var = this.j;
        p01 p01Var = p01.DEBUG_MENU;
        defpackage.vh2 vh2Var = new defpackage.vh2() { // from class: ik4
            @Override // defpackage.vh2
            public final void a(e6 e6Var) {
                cc0.a(this.a, e6Var);
            }
        };
        t11Var.getClass();
        Object objA = t11.a(t11Var, p01Var, vh2Var, ee0Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }

    public static final void b(cc0 cc0Var, DialogInterface dialogInterface) {
        cc0Var.getClass();
        defpackage.kf0 kf0Var = cc0Var.b;
        pb0 pb0Var = new pb0(cc0Var, null);
        kf0Var.getClass();
        mk5.T(kf0Var, defpackage.zv0.a, new q33(pb0Var, null), 2);
    }

    public static final void b(cc0 cc0Var, DialogInterface dialogInterface, int i) {
        cc0Var.getClass();
        defpackage.kf0 kf0Var = cc0Var.b;
        qb0 qb0Var = new qb0(cc0Var, null);
        kf0Var.getClass();
        mk5.T(kf0Var, defpackage.zv0.a, new q33(qb0Var, null), 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0221 A[Catch: all -> 0x0208, TRY_LEAVE, TryCatch #6 {all -> 0x0208, blocks: (B:94:0x01f1, B:96:0x01f8, B:98:0x01ff, B:100:0x0203, B:102:0x0207, B:105:0x020b, B:106:0x0210, B:107:0x0211, B:108:0x0218, B:109:0x0219, B:110:0x0220, B:111:0x0221), top: B:126:0x01f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0132 A[Catch: all -> 0x01c6, TryCatch #4 {all -> 0x01c6, blocks: (B:74:0x01bd, B:82:0x01d6, B:83:0x01de, B:28:0x0075, B:46:0x012c, B:48:0x0132, B:50:0x0137), top: B:123:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0137 A[Catch: all -> 0x01c6, TRY_LEAVE, TryCatch #4 {all -> 0x01c6, blocks: (B:74:0x01bd, B:82:0x01d6, B:83:0x01de, B:28:0x0075, B:46:0x012c, B:48:0x0132, B:50:0x0137), top: B:123:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01f8 A[Catch: all -> 0x0208, TryCatch #6 {all -> 0x0208, blocks: (B:94:0x01f1, B:96:0x01f8, B:98:0x01ff, B:100:0x0203, B:102:0x0207, B:105:0x020b, B:106:0x0210, B:107:0x0211, B:108:0x0218, B:109:0x0219, B:110:0x0220, B:111:0x0221), top: B:126:0x01f1 }] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r1v29, types: [ads_mobile_sdk.t11] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v20, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v14, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r5v18, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v6 */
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
    public final java.lang.Object a(defpackage.ee0 r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.cc0.a(ee0):java.lang.Object");
    }

    public final String a(String str) {
        if (str.length() != 0) {
            Pattern patternCompile = Pattern.compile("\\+");
            patternCompile.getClass();
            String strReplaceAll = patternCompile.matcher(str).replaceAll("%20");
            strReplaceAll.getClass();
            Uri uriBuild = new Uri.Builder().encodedQuery(strReplaceAll).build();
            dr0 dr0Var = this.g;
            uriBuild.getClass();
            String string = bs3.i0(defpackage.l50.T(dr0Var.d(uriBuild).entrySet(), "\n\n", null, null, 0, hb0.a, 30)).toString();
            if (!bs3.U(string)) {
                return string;
            }
        }
        return "No debug information";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(android.app.Activity r11, java.lang.String r12, ads_mobile_sdk.bc0 r13) throws java.lang.Throwable {
        /*
            r10 = this;
            int r0 = r12.hashCode()
            lf0 r1 = defpackage.lf0.a
            y44 r2 = defpackage.y44.a
            switch(r0) {
                case 48: goto L3f;
                case 49: goto L2b;
                case 50: goto Lf;
                default: goto Lb;
            }
        Lb:
            r3 = r10
            r6 = r11
            r8 = r13
            goto L4a
        Lf:
            java.lang.String r0 = "2"
            boolean r0 = r12.equals(r0)
            if (r0 == 0) goto Lb
            r4 = 0
            r9 = 1
            java.lang.String r5 = "There was no creative pushed from DFP to the device."
            r7 = 1
            r3 = r10
            r6 = r11
            r8 = r13
            java.lang.Object r10 = a(r3, r4, r5, r6, r7, r8, r9)
            if (r10 != r1) goto L26
            goto L27
        L26:
            r10 = r2
        L27:
            if (r10 != r1) goto L2a
            return r10
        L2a:
            return r2
        L2b:
            r3 = r10
            r6 = r11
            r8 = r13
            java.lang.String r10 = "1"
            boolean r10 = r12.equals(r10)
            if (r10 != 0) goto L37
            goto L4a
        L37:
            java.lang.Object r10 = r3.c(r8)
            if (r10 != r1) goto L3e
            return r10
        L3e:
            return r2
        L3f:
            r3 = r10
            r6 = r11
            r8 = r13
            java.lang.String r10 = "0"
            boolean r10 = r12.equals(r10)
            if (r10 != 0) goto L75
        L4a:
            int r10 = r12.length()
            r11 = 50
            int r10 = java.lang.Math.min(r11, r10)
            r11 = 0
            java.lang.String r10 = r12.substring(r11, r10)
            java.lang.String r11 = "Invalid creative preview status: "
            java.lang.String r10 = r11.concat(r10)
            r11 = 0
            r12 = 6
            ads_mobile_sdk.r33.a(r10, r11, r12)
            r7 = 0
            r9 = 10
            r4 = 1
            r5 = 0
            java.lang.Object r10 = a(r3, r4, r5, r6, r7, r8, r9)
            if (r10 != r1) goto L70
            goto L71
        L70:
            r10 = r2
        L71:
            if (r10 != r1) goto L74
            return r10
        L74:
            return r2
        L75:
            r4 = 0
            r9 = 1
            java.lang.String r5 = "The device is successfully linked for creative preview."
            r7 = 0
            java.lang.Object r10 = a(r3, r4, r5, r6, r7, r8, r9)
            if (r10 != r1) goto L81
            goto L82
        L81:
            r10 = r2
        L82:
            if (r10 != r1) goto L85
            return r10
        L85:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.cc0.a(android.app.Activity, java.lang.String, ads_mobile_sdk.bc0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b6, code lost:
    
        if (r1.a(r0, r3) == r15) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x014a, code lost:
    
        if (r1.a(r0, r3) == r15) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01a2 A[Catch: all -> 0x0189, TRY_LEAVE, TryCatch #5 {all -> 0x0189, blocks: (B:92:0x0172, B:94:0x0179, B:96:0x0180, B:98:0x0184, B:100:0x0188, B:103:0x018c, B:104:0x0191, B:105:0x0192, B:106:0x0199, B:107:0x019a, B:108:0x01a1, B:109:0x01a2), top: B:122:0x0172 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e7 A[Catch: all -> 0x00f7, TryCatch #4 {all -> 0x00f7, blocks: (B:49:0x00e0, B:51:0x00e7, B:53:0x00ee, B:55:0x00f2, B:57:0x00f6, B:60:0x00fa, B:61:0x00ff, B:62:0x0100, B:63:0x0107, B:64:0x0108, B:65:0x010f, B:66:0x0110), top: B:121:0x00e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0110 A[Catch: all -> 0x00f7, TRY_LEAVE, TryCatch #4 {all -> 0x00f7, blocks: (B:49:0x00e0, B:51:0x00e7, B:53:0x00ee, B:55:0x00f2, B:57:0x00f6, B:60:0x00fa, B:61:0x00ff, B:62:0x0100, B:63:0x0107, B:64:0x0108, B:65:0x010f, B:66:0x0110), top: B:121:0x00e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0179 A[Catch: all -> 0x0189, TryCatch #5 {all -> 0x0189, blocks: (B:92:0x0172, B:94:0x0179, B:96:0x0180, B:98:0x0184, B:100:0x0188, B:103:0x018c, B:104:0x0191, B:105:0x0192, B:106:0x0199, B:107:0x019a, B:108:0x01a1, B:109:0x01a2), top: B:122:0x0172 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.cc0 r16, java.lang.String r17, java.lang.String r18, defpackage.fq1 r19, ads_mobile_sdk.e33 r20, defpackage.ee0 r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.cc0.a(ads_mobile_sdk.cc0, java.lang.String, java.lang.String, fq1, ads_mobile_sdk.e33, ee0):java.lang.Object");
    }

    public static final void a(cc0 cc0Var, e6 e6Var) {
        cc0Var.getClass();
        if (e6Var != null) {
            defpackage.kf0 kf0Var = cc0Var.b;
            jb0 jb0Var = new jb0(cc0Var, e6Var, null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(jb0Var, null), 2);
        }
    }

    public static final void a(cc0 cc0Var, DialogInterface dialogInterface) {
        cc0Var.getClass();
        cc0Var.k.set(false);
    }

    public static final void a(cc0 cc0Var, DialogInterface dialogInterface, int i) {
        cc0Var.getClass();
        cc0Var.k.set(false);
    }

    public static final void a(cc0 cc0Var, String str, DialogInterface dialogInterface, int i) {
        cc0Var.getClass();
        str.getClass();
        cc0Var.g.a(Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", str), "Share via"));
        cc0Var.k.set(false);
    }

    public static final void a(AtomicInteger atomicInteger, DialogInterface dialogInterface, int i) {
        atomicInteger.getClass();
        atomicInteger.set(i);
    }

    public static final void a(cc0 cc0Var, AtomicInteger atomicInteger, int i, int i2, int i3, DialogInterface dialogInterface, int i4) {
        cc0Var.getClass();
        atomicInteger.getClass();
        defpackage.kf0 kf0Var = cc0Var.b;
        rb0 rb0Var = new rb0(atomicInteger, i, i2, cc0Var, i3, null);
        kf0Var.getClass();
        mk5.T(kf0Var, defpackage.zv0.a, new q33(rb0Var, null), 2);
    }

    public final Object a(Activity activity, defpackage.ee0 ee0Var) throws Throwable {
        String str;
        String str2;
        if (activity == null) {
            activity = this.e.b();
        }
        y44 y44Var = y44.a;
        if (activity == null) {
            r33.a("No Activity context available for displaying the debug menu.", null, 6);
            this.k.set(false);
            return y44Var;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("Ad information");
        final int size = arrayList.size() - 1;
        Object obj = this.h.f.get();
        obj.getClass();
        if (bs3.U((CharSequence) obj)) {
            str = "Creative preview";
        } else {
            str = "Creative preview (enabled)";
        }
        arrayList.add(str);
        final int size2 = arrayList.size() - 1;
        if (this.h.g.get()) {
            str2 = "Troubleshooting (enabled)";
        } else {
            str2 = "Troubleshooting";
        }
        arrayList.add(str2);
        final int size3 = arrayList.size() - 1;
        arrayList.add("Open ad inspector");
        final int size4 = arrayList.size() - 1;
        arrayList.add("Ad inspector settings");
        final int size5 = arrayList.size() - 1;
        Object objP0 = mk5.p0(this.a, new sb0(new AlertDialog.Builder(activity, R.style.Theme.Material.Dialog.Alert).setTitle("Select a debug mode").setNegativeButton("Close", new ek4(this, 0)).setOnDismissListener(new gk4(this, 0)).setItems((CharSequence[]) arrayList.toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: hk4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                cc0.a(size, this, size5, size4, size2, size3, dialogInterface, i);
            }
        }), null), ee0Var);
        return objP0 == defpackage.lf0.a ? objP0 : y44Var;
    }

    public static final void a(int i, cc0 cc0Var, int i2, int i3, int i4, int i5, DialogInterface dialogInterface, int i6) {
        cc0Var.getClass();
        if (i6 == i) {
            r33.a(cc0Var.b, new tb0(cc0Var, null));
            return;
        }
        if (i6 == i2) {
            r33.a(cc0Var.b, new ub0(cc0Var, null));
            return;
        }
        if (i6 == i3) {
            r33.a(cc0Var.b, new vb0(cc0Var, null));
            return;
        }
        if (i6 == i4) {
            r33.a(cc0Var.b, new wb0(cc0Var, null));
            return;
        }
        if (i6 == i5) {
            r33.a(cc0Var.b, new xb0(cc0Var, null));
            return;
        }
        sp3 sp3Var = fp0.a;
        fp0.c("Unsupported debug menu option: " + i6, null);
        cc0Var.k.set(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(boolean r7, java.lang.String r8, android.app.Activity r9, boolean r10, defpackage.ee0 r11) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r11 instanceof ads_mobile_sdk.yb0
            if (r0 == 0) goto L13
            r0 = r11
            ads_mobile_sdk.yb0 r0 = (ads_mobile_sdk.yb0) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.yb0 r0 = new ads_mobile_sdk.yb0
            r0.<init>(r6, r11)
        L18:
            java.lang.Object r11 = r0.b
            int r1 = r0.d
            y44 r2 = defpackage.y44.a
            r3 = 1
            r4 = 0
            r5 = 0
            if (r1 == 0) goto L33
            if (r1 != r3) goto L2d
            ads_mobile_sdk.cc0 r6 = r0.a
            defpackage.wx4.L(r11)     // Catch: java.lang.Throwable -> L2b
            return r2
        L2b:
            r7 = move-exception
            goto L94
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r5
        L33:
            defpackage.wx4.L(r11)
            if (r9 != 0) goto L3e
            ads_mobile_sdk.x r9 = r6.e     // Catch: java.lang.Throwable -> L2b
            android.app.Activity r9 = r9.b()     // Catch: java.lang.Throwable -> L2b
        L3e:
            if (r9 != 0) goto L4c
            java.lang.String r7 = "No Activity context available for showing status dialog."
            r8 = 6
            ads_mobile_sdk.r33.a(r7, r5, r8)     // Catch: java.lang.Throwable -> L2b
            java.util.concurrent.atomic.AtomicBoolean r7 = r6.k     // Catch: java.lang.Throwable -> L2b
            r7.set(r4)     // Catch: java.lang.Throwable -> L2b
            return r2
        L4c:
            android.app.AlertDialog$Builder r11 = new android.app.AlertDialog$Builder     // Catch: java.lang.Throwable -> L2b
            r1 = 16974374(0x1030226, float:2.4062441E-38)
            r11.<init>(r9, r1)     // Catch: java.lang.Throwable -> L2b
            if (r7 == 0) goto L59
            java.lang.String r7 = "Error"
            goto L5b
        L59:
            java.lang.String r7 = "Info"
        L5b:
            r11.setTitle(r7)     // Catch: java.lang.Throwable -> L2b
            r11.setMessage(r8)     // Catch: java.lang.Throwable -> L2b
            gk4 r7 = new gk4     // Catch: java.lang.Throwable -> L2b
            r7.<init>(r6, r3)     // Catch: java.lang.Throwable -> L2b
            r11.setOnDismissListener(r7)     // Catch: java.lang.Throwable -> L2b
            java.lang.String r7 = "Dismiss"
            if (r10 == 0) goto L7c
            r11.setNegativeButton(r7, r5)     // Catch: java.lang.Throwable -> L2b
            java.lang.String r7 = "Learn More"
            ek4 r8 = new ek4     // Catch: java.lang.Throwable -> L2b
            r9 = 2
            r8.<init>(r6, r9)     // Catch: java.lang.Throwable -> L2b
            r11.setPositiveButton(r7, r8)     // Catch: java.lang.Throwable -> L2b
            goto L7f
        L7c:
            r11.setNeutralButton(r7, r5)     // Catch: java.lang.Throwable -> L2b
        L7f:
            ye0 r7 = r6.a     // Catch: java.lang.Throwable -> L2b
            ads_mobile_sdk.zb0 r8 = new ads_mobile_sdk.zb0     // Catch: java.lang.Throwable -> L2b
            r8.<init>(r11, r5)     // Catch: java.lang.Throwable -> L2b
            r0.a = r6     // Catch: java.lang.Throwable -> L2b
            r0.d = r3     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r6 = defpackage.mk5.p0(r7, r8, r0)     // Catch: java.lang.Throwable -> L2b
            lf0 r7 = defpackage.lf0.a
            if (r6 != r7) goto L93
            return r7
        L93:
            return r2
        L94:
            ads_mobile_sdk.p23 r8 = ads_mobile_sdk.c33.a()
            ads_mobile_sdk.h32 r9 = r8.e()
            r9.m = r4
            r8.a(r7)
            java.util.concurrent.atomic.AtomicBoolean r8 = r6.k
            r8.set(r4)
            tu4 r6 = r6.d
            ads_mobile_sdk.w23 r6 = (ads_mobile_sdk.w23) r6
            java.lang.String r8 = "Failed to show status dialog"
            r6.a(r8, r7)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.cc0.a(boolean, java.lang.String, android.app.Activity, boolean, ee0):java.lang.Object");
    }

    public static /* synthetic */ Object a(cc0 cc0Var, boolean z, String str, Activity activity, boolean z2, defpackage.ee0 ee0Var, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            str = "In-app preview failed to load because of a system error. Please try again later.";
        }
        if ((i & 4) != 0) {
            activity = null;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        return cc0Var.a(z, str, activity, z2, ee0Var);
    }
}
