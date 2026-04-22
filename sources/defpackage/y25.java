package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelUuid;
import android.text.SpannableStringBuilder;
import android.view.inputmethod.EditorInfo;
import android.widget.EdgeEffect;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.model.stylecreator.gson.deserializer.LenientTypeAdapterFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class y25 {
    public static final String[] a = new String[0];
    public static final u11 b = new u11(22);
    public static final ii4 c;
    public static final wv4 d;
    public static ik3 e;

    static {
        int i = 10;
        c = new ii4(i);
        d = new wv4(i);
    }

    public static String A(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch";
    }

    public static String B(long j) {
        return k(j, 12884901888L) ? "Rgb" : k(j, 12884901889L) ? "Xyz" : k(j, 12884901890L) ? "Lab" : k(j, 17179869187L) ? "Cmyk" : "Unknown";
    }

    public static Object C(e91 e91Var, Object obj, ee0 ee0Var) {
        e91Var.getClass();
        ye0 context = ee0Var.getContext();
        Object xm1Var = context == zv0.a ? new xm1(ee0Var) : new ym1(ee0Var, context);
        z34.g(2, e91Var);
        return e91Var.invoke(obj, xm1Var);
    }

    public static /* synthetic */ boolean D(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, wr5 wr5Var, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(wr5Var, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(wr5Var) != obj && atomicReferenceFieldUpdater.get(wr5Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public static float a(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static float b(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int c(int i, List list) {
        return (list.hashCode() + i) * 31;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0025, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String d(ads_mobile_sdk.mg r3, java.lang.String r4, java.lang.String r5) {
        /*
            r4.getClass()
            r5.getClass()
            java.util.Map r3 = r3.r()
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r5 = r5.toLowerCase(r0)
            r5.getClass()
            java.lang.Object r3 = r3.get(r5)
            ads_mobile_sdk.z6 r3 = (ads_mobile_sdk.z6) r3
            if (r3 != 0) goto L1d
            goto Lc2
        L1d:
            java.util.List r3 = r3.o()
            java.util.Iterator r3 = r3.iterator()
        L25:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto Lc2
            java.lang.Object r5 = r3.next()
            ads_mobile_sdk.v6 r5 = (ads_mobile_sdk.v6) r5
            java.util.List r0 = r5.q()
            r0.getClass()
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L43
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L43
            goto L25
        L43:
            java.util.Iterator r0 = r0.iterator()
        L47:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            r1.getClass()
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)
            r1.getClass()
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r2 = r4.toLowerCase(r2)
            r2.getClass()
            java.util.regex.Matcher r1 = r1.matcher(r2)
            boolean r1 = r1.matches()
            if (r1 == 0) goto L47
            java.util.List r0 = r5.p()
            r0.getClass()
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L82
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L82
            goto Lb1
        L82:
            java.util.Iterator r0 = r0.iterator()
        L86:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lb1
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            r1.getClass()
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)
            r1.getClass()
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r2 = r4.toLowerCase(r2)
            r2.getClass()
            java.util.regex.Matcher r1 = r1.matcher(r2)
            boolean r1 = r1.matches()
            if (r1 == 0) goto L86
            goto L25
        Lb1:
            java.lang.String r3 = r5.o()
            r3.getClass()
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r3 = r3.toLowerCase(r4)
            r3.getClass()
            return r3
        Lc2:
            java.lang.String r3 = ""
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y25.d(ads_mobile_sdk.mg, java.lang.String, java.lang.String):java.lang.String");
    }

    public static final boolean e(of3 of3Var) {
        kf3 kf3VarK = of3Var.k();
        return !kf3VarK.a.c(sf3.i);
    }

    public static final boolean f(of3 of3Var, Resources resources) {
        boolean z;
        Object objG = of3Var.d.a.g(sf3.a);
        du1 du1Var = null;
        if (objG == null) {
            objG = null;
        }
        List list = (List) objG;
        boolean z2 = ((list != null ? (String) l50.Q(list) : null) == null && q(of3Var) == null && p(of3Var, resources) == null && !o(of3Var)) ? false : true;
        if (!mk5.O(of3Var)) {
            if (!of3Var.d.c) {
                if (!of3Var.e && of3Var.i((4 & 1) != 0 ? !of3Var.b : false, (4 & 2) == 0).isEmpty()) {
                    du1 du1VarQ = of3Var.c.q();
                    while (true) {
                        if (du1VarQ != null) {
                            kf3 kf3VarS = du1VarQ.s();
                            if (kf3VarS != null && kf3VarS.c) {
                                du1Var = du1VarQ;
                                break;
                            }
                            du1VarQ = du1VarQ.q();
                        } else {
                            break;
                        }
                    }
                    if (du1Var == null) {
                        z = true;
                    }
                    if (z || !z2) {
                    }
                }
                z = false;
                if (z) {
                }
            }
            return true;
        }
        return false;
    }

    public static final w92 g(gn0 gn0Var, int i) {
        w92 w92Var = ((w92) gn0Var).b.g;
        if (w92Var == null || (w92Var.e & i) == 0) {
            return null;
        }
        while (w92Var != null) {
            int i2 = w92Var.d;
            if ((i2 & 2) != 0) {
                return null;
            }
            if ((i2 & i) != 0) {
                return w92Var;
            }
            w92Var = w92Var.g;
        }
        return null;
    }

    public static final Object h(ey5 ey5Var, kl1 kl1Var) {
        if (!ey5Var.h()) {
            rz rzVar = new rz(1, t(kl1Var));
            rzVar.t();
            ey5Var.b.e(new bg5(fp0.b, new ft1(rzVar)));
            ey5Var.r();
            return rzVar.s();
        }
        Exception excF = ey5Var.f();
        if (excF != null) {
            throw excF;
        }
        if (!ey5Var.d) {
            return ey5Var.g();
        }
        throw new CancellationException("Task " + ey5Var + " was cancelled normally.");
    }

    public static boolean i(ParcelUuid[] parcelUuidArr, ParcelUuid[] parcelUuidArr2) {
        HashSet hashSet = new HashSet(ei4.s(Arrays.copyOf(parcelUuidArr, parcelUuidArr.length)));
        for (ParcelUuid parcelUuid : parcelUuidArr2) {
            if (hashSet.contains(parcelUuid)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ee0 j(ee0 ee0Var, ee0 ee0Var2, e91 e91Var) {
        e91Var.getClass();
        if (e91Var instanceof yq) {
            return ((yq) e91Var).create(ee0Var, ee0Var2);
        }
        ye0 context = ee0Var2.getContext();
        return context == zv0.a ? new vm1(ee0Var2, ee0Var, e91Var) : new wm1(ee0Var2, context, e91Var, ee0Var);
    }

    public static final boolean k(long j, long j2) {
        return j == j2;
    }

    public static int l(int i, float f, int i2) {
        if (i == i2 || f <= 0.0f) {
            return i;
        }
        if (f >= 1.0f) {
            return i2;
        }
        float f2 = ((i >> 24) & 255) / 255.0f;
        float f3 = ((i2 >> 24) & 255) / 255.0f;
        float fA = a(((i >> 16) & 255) / 255.0f);
        float fA2 = a(((i >> 8) & 255) / 255.0f);
        float fA3 = a((i & 255) / 255.0f);
        float fA4 = a(((i2 >> 16) & 255) / 255.0f);
        float fA5 = a(((i2 >> 8) & 255) / 255.0f);
        float fA6 = a((i2 & 255) / 255.0f);
        float fD = nm4.d(f3, f2, f, f2);
        float fD2 = nm4.d(fA4, fA, f, fA);
        float fD3 = nm4.d(fA5, fA2, f, fA2);
        float fD4 = nm4.d(fA6, fA3, f, fA3);
        float fB = b(fD2) * 255.0f;
        float fB2 = b(fD3) * 255.0f;
        return Math.round(b(fD4) * 255.0f) | (Math.round(fB) << 16) | (Math.round(fD * 255.0f) << 24) | (Math.round(fB2) << 8);
    }

    public static final long m(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / 2.0f;
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public static float n(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return bu0.b(edgeEffect);
        }
        return 0.0f;
    }

    public static final boolean o(of3 of3Var) {
        Object objG = of3Var.d.a.g(sf3.E);
        if (objG == null) {
            objG = null;
        }
        r04 r04Var = (r04) objG;
        lc2 lc2Var = of3Var.d.a;
        Object objG2 = lc2Var.g(sf3.v);
        if (objG2 == null) {
            objG2 = null;
        }
        boolean z = r04Var != null;
        Object objG3 = lc2Var.g(sf3.D);
        if (((Boolean) (objG3 != null ? objG3 : null)) != null) {
            return true;
        }
        return z;
    }

    public static final String p(of3 of3Var, Resources resources) {
        int iOrdinal;
        kf3 kf3Var = of3Var.d;
        kf3 kf3Var2 = of3Var.d;
        Object objG = kf3Var.a.g(sf3.b);
        String string = null;
        if (objG == null) {
            objG = null;
        }
        lc2 lc2Var = kf3Var2.a;
        Object objG2 = lc2Var.g(sf3.E);
        if (objG2 == null) {
            objG2 = null;
        }
        r04 r04Var = (r04) objG2;
        Object objG3 = lc2Var.g(sf3.v);
        if (objG3 == null) {
            objG3 = null;
        }
        if (r04Var != null && (iOrdinal = r04Var.ordinal()) != 0 && iOrdinal != 1) {
            if (iOrdinal != 2) {
                ki4.a();
                return null;
            }
            if (objG == null) {
                objG = resources.getString(R.string.indeterminate);
            }
        }
        Object objG4 = lc2Var.g(sf3.D);
        if (objG4 == null) {
            objG4 = null;
        }
        Boolean bool = (Boolean) objG4;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (objG == null) {
                objG = zBooleanValue ? resources.getString(R.string.selected) : resources.getString(R.string.not_selected);
            }
        }
        Object objG5 = lc2Var.g(sf3.c);
        if (objG5 == null) {
            objG5 = null;
        }
        cy2 cy2Var = (cy2) objG5;
        if (cy2Var != null) {
            if (cy2Var != cy2.b) {
                if (objG == null) {
                    objG = resources.getString(R.string.template_percent, 0);
                }
            } else if (objG == null) {
                objG = resources.getString(R.string.in_progress);
            }
        }
        vf3 vf3Var = sf3.B;
        if (lc2Var.c(vf3Var)) {
            lc2 lc2Var2 = new of3(of3Var.a, true, of3Var.c, kf3Var2).k().a;
            Object objG6 = lc2Var2.g(sf3.a);
            if (objG6 == null) {
                objG6 = null;
            }
            Collection collection = (Collection) objG6;
            if (collection == null || collection.isEmpty()) {
                Object objG7 = lc2Var2.g(sf3.y);
                if (objG7 == null) {
                    objG7 = null;
                }
                Collection collection2 = (Collection) objG7;
                if (collection2 == null || collection2.isEmpty()) {
                    Object objG8 = lc2Var2.g(vf3Var);
                    if (objG8 == null) {
                        objG8 = null;
                    }
                    CharSequence charSequence = (CharSequence) objG8;
                    if (charSequence == null || charSequence.length() == 0) {
                        string = resources.getString(R.string.state_empty);
                    }
                }
            }
            objG = string;
        }
        return (String) objG;
    }

    public static final ah q(of3 of3Var) {
        Object objG = of3Var.d.a.g(sf3.B);
        if (objG == null) {
            objG = null;
        }
        ah ahVar = (ah) objG;
        Object objG2 = of3Var.d.a.g(sf3.y);
        if (objG2 == null) {
            objG2 = null;
        }
        List list = (List) objG2;
        return ahVar == null ? list != null ? (ah) l50.Q(list) : null : ahVar;
    }

    public static jg r() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        hh1 hh1Var = new hh1(0);
        hh1Var.e(null, "https://api-vs.tombayley.dev");
        ih1 ih1VarB = hh1Var.b();
        if (!"".equals(ih1VarB.f.get(r5.size() - 1))) {
            zz0.p(ih1VarB, "baseUrl must end in /: ");
            return null;
        }
        bd1 bd1Var = new bd1();
        bd1Var.e.add(new LenientTypeAdapterFactory());
        arrayList.add(new cd1(bd1Var.a()));
        sh2 sh2Var = new sh2(new rh2());
        ye yeVar = vs2.a;
        ul5 ul5Var = vs2.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        List listK = ul5Var.k(yeVar);
        arrayList3.addAll(listK);
        List listL = ul5Var.l();
        ArrayList arrayList4 = new ArrayList(arrayList.size() + 1 + listL.size());
        arrayList4.add(new ux(i));
        arrayList4.addAll(arrayList);
        arrayList4.addAll(listL);
        List listUnmodifiableList = Collections.unmodifiableList(arrayList4);
        List listUnmodifiableList2 = Collections.unmodifiableList(arrayList3);
        listK.size();
        return new jg(sh2Var, ih1VarB, listUnmodifiableList, listUnmodifiableList2);
    }

    public static final v02 s(v02 v02Var) {
        du1 du1Var = v02Var.o.o;
        while (true) {
            du1 du1VarQ = du1Var.q();
            du1 du1Var2 = null;
            if ((du1VarQ != null ? du1VarQ.j : null) == null) {
                v02 v02VarX0 = ((yf2) du1Var.F.e).x0();
                v02VarX0.getClass();
                return v02VarX0;
            }
            du1 du1VarQ2 = du1Var.q();
            if (du1VarQ2 != null) {
                du1Var2 = du1VarQ2.j;
            }
            du1Var2.getClass();
            du1 du1VarQ3 = du1Var.q();
            du1VarQ3.getClass();
            du1Var = du1VarQ3.j;
            du1Var.getClass();
        }
    }

    public static ee0 t(ee0 ee0Var) {
        ee0<Object> ee0VarIntercepted;
        ee0Var.getClass();
        ge0 ge0Var = ee0Var instanceof ge0 ? (ge0) ee0Var : null;
        return (ge0Var == null || (ee0VarIntercepted = ge0Var.intercepted()) == null) ? ee0Var : ee0VarIntercepted;
    }

    public static boolean u(String str) {
        mh mhVar = ed4.a;
        Set<nh> setUnmodifiableSet = Collections.unmodifiableSet(nh.c);
        HashSet<nh> hashSet = new HashSet();
        for (nh nhVar : setUnmodifiableSet) {
            if (nhVar.a.equals(str)) {
                hashSet.add(nhVar);
            }
        }
        if (hashSet.isEmpty()) {
            ki4.g("Unknown feature ".concat(str));
            return false;
        }
        for (nh nhVar2 : hashSet) {
            if (nhVar2.a() || nhVar2.b()) {
                return true;
            }
        }
        return false;
    }

    public static boolean v(ParcelUuid[] parcelUuidArr, ParcelUuid parcelUuid) {
        if ((parcelUuidArr == null || parcelUuidArr.length == 0) && parcelUuid == null) {
            return true;
        }
        if (parcelUuidArr != null) {
            for (ParcelUuid parcelUuid2 : parcelUuidArr) {
                if (um1.d(parcelUuid2, parcelUuid)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void w() {
        try {
            if (e == null) {
                a11 a11VarB = a11.b();
                a11VarB.a();
                ik3 ik3Var = (ik3) ((xj0) ((s11) a11VarB.d.a(s11.class))).o.get();
                ik3Var.getClass();
                e = ik3Var;
            }
            ik3 ik3Var2 = e;
            if (ik3Var2 == null) {
                um1.w("sharedSessionRepository");
                throw null;
            }
            if (ik3Var2.i) {
                if (ik3Var2 != null) {
                    ik3Var2.b();
                } else {
                    um1.w("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }

    public static float x(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return bu0.c(edgeEffect, f, f2);
        }
        au0.a(edgeEffect, f, f2);
        return f;
    }

    public static void y(EditorInfo editorInfo, CharSequence charSequence, int i, int i2) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i2);
    }

    public static final Object z(td3 td3Var, boolean z, td3 td3Var2, e91 e91Var) throws Throwable {
        Object w70Var;
        Object objO;
        try {
            if (e91Var instanceof yq) {
                z34.g(2, e91Var);
                w70Var = e91Var.invoke(td3Var2, td3Var);
            } else {
                w70Var = C(e91Var, td3Var2, td3Var);
            }
        } catch (jp0 e2) {
            Throwable th = e2.a;
            td3Var.N(new w70(th, false));
            throw th;
        } catch (Throwable th2) {
            w70Var = new w70(th2, false);
        }
        lf0 lf0Var = lf0.a;
        if (w70Var == lf0Var || (objO = td3Var.O(w70Var)) == jw.c) {
            return lf0Var;
        }
        td3Var.d0();
        if (!(objO instanceof w70)) {
            return jw.C(objO);
        }
        if (!z) {
            Throwable th3 = ((w70) objO).a;
            if ((th3 instanceof i04) && ((i04) th3).a == td3Var) {
                if (w70Var instanceof w70) {
                    throw ((w70) w70Var).a;
                }
                return w70Var;
            }
        }
        throw ((w70) objO).a;
    }
}
