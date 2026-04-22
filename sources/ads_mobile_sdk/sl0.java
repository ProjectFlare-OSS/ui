package ads_mobile_sdk;

import android.content.Context;
import android.util.DisplayMetrics;
import defpackage.cx4;
import defpackage.n52;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sl0 {
    public final Context a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final je0 g;
    public final cx4 h;
    public final kk2 i;
    public final ll0 j;
    public final ex1 k;

    public sl0(Context context, int i, String str, String str2, int i2, String str3, je0 je0Var, cx4 cx4Var, kk2 kk2Var, ll0 ll0Var, ex1 ex1Var) {
        context.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        je0Var.getClass();
        cx4Var.getClass();
        kk2Var.getClass();
        ll0Var.getClass();
        ex1Var.getClass();
        this.a = context;
        this.b = i;
        this.c = str;
        this.d = str2;
        this.e = i2;
        this.f = str3;
        this.g = je0Var;
        this.h = cx4Var;
        this.i = kk2Var;
        this.j = ll0Var;
        this.k = ex1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01bd A[Catch: all -> 0x01a4, TRY_LEAVE, TryCatch #2 {all -> 0x01a4, blocks: (B:84:0x018d, B:86:0x0194, B:88:0x019b, B:90:0x019f, B:92:0x01a3, B:95:0x01a7, B:96:0x01ac, B:97:0x01ad, B:98:0x01b4, B:99:0x01b5, B:100:0x01bc, B:101:0x01bd), top: B:163:0x018d }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01f0 A[Catch: all -> 0x0241, TRY_LEAVE, TryCatch #1 {all -> 0x0241, blocks: (B:15:0x004b, B:122:0x0224, B:128:0x0244, B:111:0x01ea, B:113:0x01f0, B:114:0x01f2, B:118:0x0202, B:129:0x024c, B:131:0x0250), top: B:162:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x024c A[Catch: all -> 0x0241, TryCatch #1 {all -> 0x0241, blocks: (B:15:0x004b, B:122:0x0224, B:128:0x0244, B:111:0x01ea, B:113:0x01f0, B:114:0x01f2, B:118:0x0202, B:129:0x024c, B:131:0x0250), top: B:162:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0268 A[Catch: all -> 0x0278, TryCatch #10 {all -> 0x0278, blocks: (B:138:0x0261, B:140:0x0268, B:142:0x026f, B:144:0x0273, B:146:0x0277, B:149:0x027b, B:150:0x0280, B:151:0x0281, B:152:0x0288, B:153:0x0289, B:154:0x0290, B:155:0x0291), top: B:175:0x0261 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0291 A[Catch: all -> 0x0278, TRY_LEAVE, TryCatch #10 {all -> 0x0278, blocks: (B:138:0x0261, B:140:0x0268, B:142:0x026f, B:144:0x0273, B:146:0x0277, B:149:0x027b, B:150:0x0280, B:151:0x0281, B:152:0x0288, B:153:0x0289, B:154:0x0290, B:155:0x0291), top: B:175:0x0261 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0115 A[Catch: all -> 0x016a, TRY_LEAVE, TryCatch #4 {all -> 0x016a, blocks: (B:43:0x010f, B:45:0x0115, B:46:0x0117, B:48:0x011b, B:53:0x0127, B:55:0x012e, B:57:0x0138, B:73:0x0176, B:75:0x017a), top: B:164:0x010f }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0176 A[Catch: all -> 0x016a, TRY_ENTER, TryCatch #4 {all -> 0x016a, blocks: (B:43:0x010f, B:45:0x0115, B:46:0x0117, B:48:0x011b, B:53:0x0127, B:55:0x012e, B:57:0x0138, B:73:0x0176, B:75:0x017a), top: B:164:0x010f }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0194 A[Catch: all -> 0x01a4, TryCatch #2 {all -> 0x01a4, blocks: (B:84:0x018d, B:86:0x0194, B:88:0x019b, B:90:0x019f, B:92:0x01a3, B:95:0x01a7, B:96:0x01ac, B:97:0x01ad, B:98:0x01b4, B:99:0x01b5, B:100:0x01bc, B:101:0x01bd), top: B:163:0x018d }] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v38, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r2v29, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v3, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v32, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.sl0 r17, ads_mobile_sdk.b71 r18, defpackage.fq1 r19, defpackage.ee0 r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.sl0.a(ads_mobile_sdk.sl0, ads_mobile_sdk.b71, fq1, ee0):java.lang.Object");
    }

    public final defpackage.fq1 a(defpackage.fq1 fq1Var) {
        fq1Var.getClass();
        defpackage.fq1 fq1Var2 = new defpackage.fq1();
        fq1Var2.w("pn", this.a.getPackageName());
        fq1Var2.u(Integer.valueOf(this.e), "vc");
        fq1Var2.w(zm.LANGUAGE_CODE.b(), Locale.getDefault().getLanguage());
        fq1Var2.w(zm.GEO_COUNTRY.b(), Locale.getDefault().getCountry());
        fq1Var2.w("app_id", this.f);
        fq1Var2.w("js", this.c);
        fq1Var2.v("mf", Boolean.FALSE);
        fq1Var2.w("mv", (String) this.g.i.getValue());
        fq1Var2.v("is_decagon", Boolean.TRUE);
        fq1Var2.w("sdk_version", this.d);
        fq1Var2.u(Integer.valueOf(this.b), "dynamite_version");
        fq1Var2.w("package_name", this.a.getPackageName());
        fq1Var2.w("omid_v", this.k.b());
        fq1Var2.t("shared_pref", fq1Var);
        DisplayMetrics displayMetrics = this.a.getResources().getDisplayMetrics();
        float f = displayMetrics.density;
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        fq1Var2.u(Integer.valueOf(n52.A(i / f)), zm.SCREEN_WIDTH.b());
        fq1Var2.u(Integer.valueOf(n52.A(i2 / f)), zm.SCREEN_HEIGHT.b());
        return fq1Var2;
    }
}
