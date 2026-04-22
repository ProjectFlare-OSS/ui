package defpackage;

import ads_mobile_sdk.si2;
import ads_mobile_sdk.uv0;
import ads_mobile_sdk.xc1;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import com.google.android.gms.common.api.Status;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.VolumeApp;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jg0 {
    public static int d;
    public static final n9 a = new n9("RESUME_TOKEN", 7);
    public static final Object b = new Object();
    public static final Object c = new Object();
    public static final ii4 e = new ii4(25);

    public static void A(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            a14.a(view, charSequence);
            return;
        }
        c14 c14Var = c14.k;
        if (c14Var != null && c14Var.a == view) {
            c14.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new c14(view, charSequence);
            return;
        }
        c14 c14Var2 = c14.l;
        if (c14Var2 != null && c14Var2.a == view) {
            c14Var2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    public static void B(Context context, File file) {
        nz0 nz0VarC = oz0.c(context, "com.tombayley.volumepanel.provider");
        try {
            String canonicalPath = file.getCanonicalPath();
            Map.Entry entry = null;
            for (Map.Entry entry2 : nz0VarC.b.entrySet()) {
                String path = ((File) entry2.getValue()).getPath();
                if (oz0.a(canonicalPath).startsWith(oz0.a(path).concat("/")) && (entry == null || path.length() > ((File) entry.getValue()).getPath().length())) {
                    entry = entry2;
                }
            }
            if (entry == null) {
                xw.l(s82.p("Failed to find configured root that contains ", canonicalPath));
                return;
            }
            String path2 = ((File) entry.getValue()).getPath();
            Uri uriBuild = new Uri.Builder().scheme("content").authority(nz0VarC.a).encodedPath(Uri.encode((String) entry.getKey()) + '/' + Uri.encode(path2.endsWith("/") ? canonicalPath.substring(path2.length()) : canonicalPath.substring(path2.length() + 1), "/")).build();
            context.startActivity(Intent.createChooser(new Intent("android.intent.action.SEND").setFlags(1).setDataAndType(uriBuild, context.getContentResolver().getType(uriBuild)).putExtra("android.intent.extra.STREAM", uriBuild), context.getString(R.string.share)));
        } catch (IOException unused) {
            zz0.p(file, "Failed to resolve canonical path for ");
        }
    }

    public static final String C(byte b2) {
        return b2 == 1 ? "quotation mark '\"'" : b2 == 2 ? "string escape sequence '\\'" : b2 == 4 ? "comma ','" : b2 == 5 ? "colon ':'" : b2 == 6 ? "start of the object '{'" : b2 == 7 ? "end of the object '}'" : b2 == 8 ? "start of the array '['" : b2 == 9 ? "end of the array ']'" : b2 == 10 ? "end of the input" : b2 == 127 ? "invalid token" : "valid token";
    }

    public static final zr2 D(zh[] zhVarArr, zr2 zr2Var, zr2 zr2Var2) {
        yr2 yr2Var = new yr2(zr2.d);
        for (zh zhVar : zhVarArr) {
            xy2 xy2Var = (xy2) zhVar.f;
            if (zhVar.e || !zr2Var.containsKey(xy2Var)) {
                yr2Var.put(xy2Var, xy2Var.b(zhVar, (y74) zr2Var2.get(xy2Var)));
            }
        }
        return yr2Var.a();
    }

    public static void E(ly2 ly2Var) {
        float f;
        float f2;
        CardView cardView = (CardView) ly2Var.c;
        if (!cardView.getUseCompatPadding()) {
            ly2Var.y(0, 0, 0, 0);
            return;
        }
        f93 f93Var = (f93) ly2Var.b;
        float f3 = f93Var.e;
        float f4 = f93Var.a;
        if (cardView.getPreventCornerOverlap()) {
            f = (float) (((1.0d - g93.a) * ((double) f4)) + ((double) f3));
        } else {
            int i = g93.b;
            f = f3;
        }
        int iCeil = (int) Math.ceil(f);
        if (cardView.getPreventCornerOverlap()) {
            f2 = (float) (((1.0d - g93.a) * ((double) f4)) + ((double) (f3 * 1.5f)));
        } else {
            f2 = f3 * 1.5f;
        }
        int iCeil2 = (int) Math.ceil(f2);
        ly2Var.y(iCeil, iCeil2, iCeil, iCeil2);
    }

    public static final long a(int i) {
        long j = ((long) i) << 32;
        int i2 = hr1.o;
        return j;
    }

    public static final fq1 b(uv0 uv0Var) {
        fq1 fq1Var = new fq1();
        fq1 fq1Var2 = new fq1();
        fq1Var2.w("uri", uv0Var.a.toString());
        fq1Var2.w("verb", uv0Var.b);
        fq1Var.t("firstline", fq1Var2);
        Map map = uv0Var.c;
        if (map != null && !map.isEmpty()) {
            pp1 pp1Var = new pp1();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                fq1 fq1Var3 = new fq1();
                fq1Var3.w("name", str);
                fq1Var3.w("value", str2);
                pp1Var.t(fq1Var3);
            }
            fq1Var.t("headers", pp1Var);
        }
        byte[] bArr = uv0Var.d;
        if (bArr != null) {
            byte[] bytes = bArr.toString().getBytes(e20.a);
            bytes.getClass();
            fq1Var.w("body", Base64.encodeToString(bytes, 0));
        }
        return fq1Var;
    }

    public static final si2 c(xp1 xp1Var) {
        if (!(xp1Var instanceof pp1)) {
            return null;
        }
        ArrayList arrayList = xp1Var.k().a;
        if (arrayList.isEmpty()) {
            return null;
        }
        xp1 xp1Var2 = (xp1) arrayList.get(0);
        xp1Var2.getClass();
        if (!(xp1Var2 instanceof fq1)) {
            return null;
        }
        fq1 fq1VarO = xp1Var2.o();
        return new si2(xc1.a(fq1VarO, "rb_type", ""), xc1.a(fq1VarO, "rb_amount", 1));
    }

    public static Object d(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    public static final void e(wc2 wc2Var, w92 w92Var) {
        wc2 wc2VarU = x(w92Var).u();
        int i = wc2VarU.c - 1;
        Object[] objArr = wc2VarU.a;
        if (i < objArr.length) {
            while (i >= 0) {
                wc2Var.b((w92) ((du1) objArr[i]).F.g);
                i--;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(defpackage.rz3 r4, defpackage.f91 r5, java.lang.Throwable r6, defpackage.ge0 r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof defpackage.l31
            if (r0 == 0) goto L13
            r0 = r7
            l31 r0 = (defpackage.l31) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            l31 r0 = new l31
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.u
            int r1 = r0.v
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L29
            java.lang.Throwable r6 = r0.t
            defpackage.wx4.L(r7)     // Catch: java.lang.Throwable -> L27
            goto L40
        L27:
            r4 = move-exception
            goto L43
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            r4 = 0
            return r4
        L30:
            defpackage.wx4.L(r7)
            r0.t = r6     // Catch: java.lang.Throwable -> L27
            r0.v = r2     // Catch: java.lang.Throwable -> L27
            java.lang.Object r4 = r5.invoke(r4, r6, r0)     // Catch: java.lang.Throwable -> L27
            lf0 r5 = defpackage.lf0.a
            if (r4 != r5) goto L40
            return r5
        L40:
            y44 r4 = defpackage.y44.a
            return r4
        L43:
            if (r6 == 0) goto L4a
            if (r6 == r4) goto L4a
            defpackage.sg0.f(r4, r6)
        L4a:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg0.f(rz3, f91, java.lang.Throwable, ge0):java.lang.Object");
    }

    public static final w92 g(wc2 wc2Var) {
        int i;
        if (wc2Var == null || (i = wc2Var.c) == 0) {
            return null;
        }
        return (w92) wc2Var.l(i - 1);
    }

    public static final void h(lc2 lc2Var, Object obj, Object obj2) {
        int iF = lc2Var.f(obj);
        boolean z = iF < 0;
        Object obj3 = z ? null : lc2Var.c[iF];
        if (obj3 != null) {
            if (obj3 instanceof mc2) {
                ((mc2) obj3).a(obj2);
            } else if (obj3 != obj2) {
                mc2 mc2Var = new mc2();
                mc2Var.a(obj3);
                mc2Var.a(obj2);
                obj2 = mc2Var;
            }
            obj2 = obj3;
        }
        if (!z) {
            lc2Var.c[iF] = obj2;
            return;
        }
        int i = ~iF;
        lc2Var.b[i] = obj;
        lc2Var.c[i] = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final vt1 i(w92 w92Var) {
        if ((w92Var.d & 2) != 0) {
            if (w92Var instanceof vt1) {
                return (vt1) w92Var;
            }
            boolean z = w92Var instanceof hn0;
            Object obj = w92Var;
            if (z) {
                loop0: while (true) {
                    w92 w92Var2 = 0;
                    while (w92Var2 != 0) {
                        if (w92Var2 instanceof vt1) {
                            return (vt1) w92Var2;
                        }
                        if (!(w92Var2 instanceof hn0) || (w92Var2.d & 2) == 0) {
                            w92Var2 = w92Var2.g;
                        }
                    }
                    obj = w92Var2;
                }
            }
        }
        return null;
    }

    public static final byte j(char c2) {
        if (c2 < '~') {
            return y10.b[c2];
        }
        return (byte) 0;
    }

    public static lc2 k() {
        long[] jArr = fd3.a;
        return new lc2();
    }

    public static View l(View view, int i) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewFindViewById = viewGroup.getChildAt(i2).findViewById(i);
            if (viewFindViewById != null) {
                return viewFindViewById;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0090 A[EDGE_INSN: B:45:0x0090->B:41:0x0090 BREAK  A[LOOP:0: B:11:0x0014->B:49:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List m(defpackage.s42 r9, int r10, int r11) {
        /*
            r9.getClass()
            if (r10 != r11) goto L8
            cw0 r9 = defpackage.cw0.a
            return r9
        L8:
            r0 = 0
            r1 = 1
            if (r11 <= r10) goto Le
            r2 = r1
            goto Lf
        Le:
            r2 = r0
        Lf:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L14:
            if (r2 == 0) goto L19
            if (r10 >= r11) goto L91
            goto L1b
        L19:
            if (r10 <= r11) goto L91
        L1b:
            java.lang.Object r4 = r9.b
            java.util.LinkedHashMap r4 = (java.util.LinkedHashMap) r4
            r5 = 0
            if (r2 == 0) goto L3a
            java.lang.Integer r6 = java.lang.Integer.valueOf(r10)
            java.lang.Object r4 = r4.get(r6)
            java.util.TreeMap r4 = (java.util.TreeMap) r4
            if (r4 != 0) goto L30
        L2e:
            r7 = r5
            goto L50
        L30:
            java.util.NavigableSet r6 = r4.descendingKeySet()
            gm2 r7 = new gm2
            r7.<init>(r4, r6)
            goto L50
        L3a:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r10)
            java.lang.Object r4 = r4.get(r6)
            java.util.TreeMap r4 = (java.util.TreeMap) r4
            if (r4 != 0) goto L47
            goto L2e
        L47:
            java.util.Set r6 = r4.keySet()
            gm2 r7 = new gm2
            r7.<init>(r4, r6)
        L50:
            if (r7 != 0) goto L53
            goto L90
        L53:
            java.lang.Object r4 = r7.a
            java.util.Map r4 = (java.util.Map) r4
            java.lang.Object r6 = r7.b
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L5f:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L8d
            java.lang.Object r7 = r6.next()
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            if (r2 == 0) goto L78
            int r8 = r10 + 1
            if (r8 > r7) goto L5f
            if (r7 > r11) goto L5f
            goto L7c
        L78:
            if (r11 > r7) goto L5f
            if (r7 >= r10) goto L5f
        L7c:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r7)
            java.lang.Object r10 = r4.get(r10)
            r10.getClass()
            r3.add(r10)
            r4 = r1
            r10 = r7
            goto L8e
        L8d:
            r4 = r0
        L8e:
            if (r4 != 0) goto L14
        L90:
            return r5
        L91:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg0.m(s42, int, int):java.util.List");
    }

    public static wy2 n(String str) throws IOException {
        if (str.equals("http/1.0")) {
            return wy2.b;
        }
        if (str.equals("http/1.1")) {
            return wy2.c;
        }
        if (str.equals("h2_prior_knowledge")) {
            return wy2.f;
        }
        if (str.equals("h2")) {
            return wy2.e;
        }
        if (str.equals("spdy/3.1")) {
            return wy2.d;
        }
        if (str.equals("quic")) {
            return wy2.g;
        }
        zz0.j("Unexpected protocol: ".concat(str));
        return null;
    }

    public static boolean p(tq tqVar) {
        ey5 ey5VarZ;
        String str;
        SharedPreferences sharedPreferences = tqVar.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences.getClass();
        if (sharedPreferences.getLong("last_in_app_review_show_time", 0L) > 0) {
            return false;
        }
        Context applicationContext = tqVar.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = tqVar;
        }
        ps3 ps3Var = new ps3(new di5(applicationContext));
        di5 di5Var = (di5) ps3Var.b;
        String str2 = di5Var.b;
        n9 n9Var = di5.c;
        n9Var.a("requestInAppReview (%s)", str2);
        ux5 ux5Var = di5Var.a;
        if (ux5Var == null) {
            Object[] objArr = new Object[0];
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", n9.c(n9Var.b, "Play Store app is either not installed or not the official version", objArr));
            }
            Locale locale = Locale.getDefault();
            HashMap map = i25.a;
            if (map.containsKey(-1)) {
                str = ((String) map.get(-1)) + " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#" + ((String) i25.b.get(-1)) + ")";
            } else {
                str = "";
            }
            ey5VarZ = wx4.z(new n63(new Status(-1, String.format(locale, "Review Error(%d): %s", -1, str), null, null)));
        } else {
            hx3 hx3Var = new hx3();
            ux5Var.a().post(new fp5(ux5Var, hx3Var, hx3Var, new dc5(di5Var, hx3Var, hx3Var)));
            ey5VarZ = hx3Var.a;
        }
        ey5VarZ.k(new j(sharedPreferences, tqVar, ps3Var, 3));
        return true;
    }

    public static boolean q(tq tqVar) {
        q70 q70Var = VolumeApp.b;
        Application application = tqVar.getApplication();
        application.getClass();
        if (((k11) ei4.n(application).d.d).a("show_in_app_review_after_purchase")) {
            return p(tqVar);
        }
        return false;
    }

    public static final boolean r(il0 il0Var, int i, int i2) {
        il0Var.getClass();
        if (i > i2 && il0Var.l) {
            return false;
        }
        Set set = il0Var.m;
        return il0Var.k && (set == null || !set.contains(Integer.valueOf(i)));
    }

    public static final Object s(zr2 zr2Var, xy2 xy2Var) {
        xy2Var.getClass();
        Object obj = zr2Var.get(xy2Var);
        if (obj == null) {
            obj = xy2Var.a;
        }
        return ((y74) obj).a(zr2Var);
    }

    public static final boolean t(lc2 lc2Var, Object obj, Object obj2) {
        Object objG = lc2Var.g(obj);
        if (objG == null) {
            return false;
        }
        if (!(objG instanceof mc2)) {
            if (!objG.equals(obj2)) {
                return false;
            }
            lc2Var.j(obj);
            return true;
        }
        mc2 mc2Var = (mc2) objG;
        boolean zK = mc2Var.k(obj2);
        if (zK && mc2Var.g()) {
            lc2Var.j(obj);
        }
        return zK;
    }

    public static final void u(lc2 lc2Var, Object obj) {
        boolean zG;
        long[] jArr = lc2Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj2 = lc2Var.b[i4];
                        Object obj3 = lc2Var.c[i4];
                        if (obj3 instanceof mc2) {
                            mc2 mc2Var = (mc2) obj3;
                            mc2Var.k(obj);
                            zG = mc2Var.g();
                        } else {
                            zG = obj3 == obj;
                        }
                        if (zG) {
                            lc2Var.k(i4);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public static final yf2 v(gn0 gn0Var, int i) {
        yf2 yf2Var = ((w92) gn0Var).b.i;
        yf2Var.getClass();
        if (yf2Var.z0() != gn0Var || !zf2.e(i)) {
            return yf2Var;
        }
        yf2 yf2Var2 = yf2Var.p;
        yf2Var2.getClass();
        return yf2Var2;
    }

    public static final yf2 w(gn0 gn0Var) {
        if (!((w92) gn0Var).b.o) {
            mk1.b("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        yf2 yf2VarV = v(gn0Var, 2);
        if (!yf2VarV.z0().o) {
            mk1.b("LayoutCoordinates is not attached.");
        }
        return yf2VarV;
    }

    public static final du1 x(gn0 gn0Var) {
        yf2 yf2Var = ((w92) gn0Var).b.i;
        if (yf2Var != null) {
            return yf2Var.o;
        }
        throw nm4.g("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    public static final ed y(gn0 gn0Var) {
        ed edVar = x(gn0Var).p;
        if (edVar != null) {
            return edVar;
        }
        throw nm4.g("This node does not have an owner.");
    }

    public static void z(ly2 ly2Var, float f) {
        f93 f93Var = (f93) ly2Var.b;
        CardView cardView = (CardView) ly2Var.c;
        boolean useCompatPadding = cardView.getUseCompatPadding();
        boolean preventCornerOverlap = cardView.getPreventCornerOverlap();
        if (f != f93Var.e || f93Var.f != useCompatPadding || f93Var.g != preventCornerOverlap) {
            f93Var.e = f;
            f93Var.f = useCompatPadding;
            f93Var.g = preventCornerOverlap;
            f93Var.b(null);
            f93Var.invalidateSelf();
        }
        E(ly2Var);
    }

    public abstract r75 F(v95 v95Var);

    public abstract w75 G(v95 v95Var);

    public abstract void H(w75 w75Var, w75 w75Var2);

    public abstract void I(w75 w75Var, Thread thread);

    public abstract boolean J(v95 v95Var, r75 r75Var, r75 r75Var2);

    public abstract boolean K(x75 x75Var, Object obj, Object obj2);

    public abstract boolean L(x75 x75Var, w75 w75Var, w75 w75Var2);

    public abstract f23 o();
}
