package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.material.tabs.TabLayout;
import com.tombayley.volumepanel.R;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.ECPoint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s15 implements wy0 {
    public static s15 e;
    public static volatile s15 f;
    public static final Object g = new Object();
    public static final Object h = new Object();
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;

    public s15(Context context, int i) {
        String strD;
        this.a = i;
        switch (i) {
            case 1:
                this.d = context.getApplicationContext();
                this.c = new HashSet();
                this.b = new HashMap();
                break;
            case 10:
                em emVar = new em(0, this);
                this.b = new fm(context);
                this.c = new Handler(Looper.myLooper(), emVar);
                this.d = hm.c;
                break;
            default:
                qr3 qr3VarA = qr3.a(context);
                this.b = qr3VarA;
                this.c = qr3VarA.b();
                String strD2 = qr3VarA.d("defaultGoogleSignInAccount");
                GoogleSignInOptions googleSignInOptionsA = null;
                if (!TextUtils.isEmpty(strD2) && (strD = qr3VarA.d(qr3.f("googleSignInOptions", strD2))) != null) {
                    try {
                        googleSignInOptionsA = GoogleSignInOptions.a(strD);
                        break;
                    } catch (JSONException unused) {
                    }
                }
                this.d = googleSignInOptionsA;
                break;
        }
    }

    public static synchronized s15 I(Context context) {
        s15 s15Var;
        Context applicationContext = context.getApplicationContext();
        synchronized (s15.class) {
            s15Var = e;
            if (s15Var == null) {
                s15Var = new s15(applicationContext, 0);
                e = s15Var;
            }
        }
        return s15Var;
        return s15Var;
    }

    public static s15 b(View view) {
        int i = R.id.tab_layout;
        TabLayout tabLayout = (TabLayout) jg0.l(view, R.id.tab_layout);
        if (tabLayout != null) {
            i = R.id.tabs_divider;
            if (jg0.l(view, R.id.tabs_divider) != null) {
                i = R.id.view_pager;
                ViewPager2 viewPager2 = (ViewPager2) jg0.l(view, R.id.view_pager);
                if (viewPager2 != null) {
                    return new s15((ConstraintLayout) view, tabLayout, viewPager2, 27);
                }
            }
        }
        ki4.q("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        return null;
    }

    public static s15 c(View view) {
        RecyclerView recyclerView = (RecyclerView) jg0.l(view, R.id.recyclerview);
        if (recyclerView != null) {
            SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) view;
            return new s15(swipeRefreshLayout, recyclerView, swipeRefreshLayout, 28);
        }
        ki4.q("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.recyclerview)));
        return null;
    }

    public static boolean l(Editable editable, KeyEvent keyEvent, boolean z) {
        l44[] l44VarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (l44VarArr = (l44[]) editable.getSpans(selectionStart, selectionEnd, l44.class)) != null && l44VarArr.length > 0) {
                for (l44 l44Var : l44VarArr) {
                    int spanStart = editable.getSpanStart(l44Var);
                    int spanEnd = editable.getSpanEnd(l44Var);
                    if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void o(kt0 kt0Var, s15 s15Var) {
        long[] jArr = (long[]) s15Var.b;
        s15 s15Var2 = kt0Var.a;
        long[] jArr2 = (long[]) s15Var2.b;
        long[] jArr3 = kt0Var.b;
        mk5.W(jArr, jArr2, jArr3);
        long[] jArr4 = (long[]) s15Var.c;
        long[] jArr5 = (long[]) s15Var2.c;
        long[] jArr6 = (long[]) s15Var2.d;
        mk5.W(jArr4, jArr5, jArr6);
        mk5.W((long[]) s15Var.d, jArr6, jArr3);
    }

    public static s15 q(Context context) {
        if (f == null) {
            synchronized (g) {
                try {
                    if (f == null) {
                        f = new s15(context, 1);
                    }
                } finally {
                }
            }
        }
        return f;
    }

    public void A(un0 un0Var) {
        ((zz) this.d).b.a = un0Var;
    }

    public void B(int i) {
        if (i != 16 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i * 8)));
        }
        this.b = Integer.valueOf(i);
    }

    public void C(ut1 ut1Var) {
        ((zz) this.d).b.b = ut1Var;
    }

    public void D(long j) {
        ((zz) this.d).b.d = j;
    }

    public void E(int i) {
        if (i < 10 || 16 < i) {
            throw new GeneralSecurityException(pk4.k(i, "Invalid tag size for AesCmacParameters: "));
        }
        this.c = Integer.valueOf(i);
    }

    public void F(bd0 bd0Var, int i, int i2, int i3) {
        bd0Var.getClass();
        int i4 = bd0Var.a0;
        int i5 = bd0Var.b0;
        bd0Var.a0 = 0;
        bd0Var.b0 = 0;
        bd0Var.K(i2);
        bd0Var.H(i3);
        if (i4 < 0) {
            bd0Var.a0 = 0;
        } else {
            bd0Var.a0 = i4;
        }
        if (i5 < 0) {
            bd0Var.b0 = 0;
        } else {
            bd0Var.b0 = i5;
        }
        bd0 bd0Var2 = (bd0) this.d;
        bd0Var2.s0 = i;
        bd0Var2.Q();
    }

    public byte[] G() {
        long[] jArr = new long[10];
        long[] jArr2 = new long[10];
        long[] jArr3 = new long[10];
        long[] jArr4 = (long[]) this.d;
        long[] jArr5 = new long[10];
        long[] jArr6 = new long[10];
        long[] jArr7 = new long[10];
        long[] jArr8 = new long[10];
        long[] jArr9 = new long[10];
        long[] jArr10 = new long[10];
        long[] jArr11 = new long[10];
        long[] jArr12 = new long[10];
        long[] jArr13 = new long[10];
        long[] jArr14 = new long[10];
        mk5.i0(jArr5, jArr4);
        mk5.i0(jArr14, jArr5);
        mk5.i0(jArr13, jArr14);
        mk5.W(jArr6, jArr13, jArr4);
        mk5.W(jArr7, jArr6, jArr5);
        mk5.i0(jArr13, jArr7);
        mk5.W(jArr8, jArr13, jArr6);
        mk5.i0(jArr13, jArr8);
        mk5.i0(jArr14, jArr13);
        mk5.i0(jArr13, jArr14);
        mk5.i0(jArr14, jArr13);
        mk5.i0(jArr13, jArr14);
        mk5.W(jArr9, jArr13, jArr8);
        mk5.i0(jArr13, jArr9);
        mk5.i0(jArr14, jArr13);
        for (int i = 2; i < 10; i += 2) {
            mk5.i0(jArr13, jArr14);
            mk5.i0(jArr14, jArr13);
        }
        mk5.W(jArr10, jArr14, jArr9);
        mk5.i0(jArr13, jArr10);
        mk5.i0(jArr14, jArr13);
        for (int i2 = 2; i2 < 20; i2 += 2) {
            mk5.i0(jArr13, jArr14);
            mk5.i0(jArr14, jArr13);
        }
        mk5.W(jArr13, jArr14, jArr10);
        mk5.i0(jArr14, jArr13);
        mk5.i0(jArr13, jArr14);
        for (int i3 = 2; i3 < 10; i3 += 2) {
            mk5.i0(jArr14, jArr13);
            mk5.i0(jArr13, jArr14);
        }
        mk5.W(jArr11, jArr13, jArr9);
        mk5.i0(jArr13, jArr11);
        mk5.i0(jArr14, jArr13);
        for (int i4 = 2; i4 < 50; i4 += 2) {
            mk5.i0(jArr13, jArr14);
            mk5.i0(jArr14, jArr13);
        }
        mk5.W(jArr12, jArr14, jArr11);
        mk5.i0(jArr14, jArr12);
        mk5.i0(jArr13, jArr14);
        for (int i5 = 2; i5 < 100; i5 += 2) {
            mk5.i0(jArr14, jArr13);
            mk5.i0(jArr13, jArr14);
        }
        mk5.W(jArr14, jArr13, jArr12);
        mk5.i0(jArr13, jArr14);
        mk5.i0(jArr14, jArr13);
        for (int i6 = 2; i6 < 50; i6 += 2) {
            mk5.i0(jArr13, jArr14);
            mk5.i0(jArr14, jArr13);
        }
        mk5.W(jArr13, jArr14, jArr11);
        mk5.i0(jArr14, jArr13);
        mk5.i0(jArr13, jArr14);
        mk5.i0(jArr14, jArr13);
        mk5.i0(jArr13, jArr14);
        mk5.i0(jArr14, jArr13);
        mk5.W(jArr, jArr14, jArr7);
        mk5.W(jArr2, (long[]) this.b, jArr);
        mk5.W(jArr3, (long[]) this.c, jArr);
        byte[] bArrV = mk5.v(jArr3);
        bArrV[31] = (byte) (bArrV[31] ^ ((mk5.v(jArr2)[0] & 1) << 7));
        return bArrV;
    }

    public void H(bd0 bd0Var) {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        int size = bd0Var.p0.size();
        for (int i = 0; i < size; i++) {
            ad0 ad0Var = (ad0) bd0Var.p0.get(i);
            int[] iArr = ad0Var.o0;
            if (iArr[0] == 3 || iArr[1] == 3) {
                arrayList.add(ad0Var);
            }
        }
        bd0Var.r0.a = true;
    }

    public synchronized void J() {
        qr3 qr3Var = (qr3) this.b;
        ReentrantLock reentrantLock = qr3Var.a;
        reentrantLock.lock();
        try {
            qr3Var.b.edit().clear().apply();
            reentrantLock.unlock();
            this.c = null;
            this.d = null;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public void a(du1 du1Var, gn1 gn1Var) {
        wa1 wa1Var = (wa1) this.b;
        wa1 wa1Var2 = (wa1) this.c;
        wa1 wa1Var3 = (wa1) this.d;
        int iOrdinal = gn1Var.ordinal();
        if (iOrdinal == 0) {
            wa1Var.b(du1Var);
            wa1Var3.b(du1Var);
            return;
        }
        if (iOrdinal == 1) {
            wa1Var2.b(du1Var);
            wa1Var3.b(du1Var);
            return;
        }
        if (iOrdinal == 2) {
            if (du1Var.j != null) {
                wa1Var3.b(du1Var);
                return;
            } else {
                wa1Var.b(du1Var);
                return;
            }
        }
        if (iOrdinal != 3) {
            ki4.a();
        } else if (du1Var.j != null) {
            wa1Var3.b(du1Var);
        } else {
            wa1Var2.b(du1Var);
        }
    }

    public b8 d() throws GeneralSecurityException {
        gj2 gj2Var;
        my myVarA;
        h8 h8Var = (h8) this.b;
        if (h8Var == null || (gj2Var = (gj2) this.c) == null) {
            ki4.s("Cannot build without parameters and/or key material");
            return null;
        }
        if (h8Var.a != ((my) gj2Var.a).a.length) {
            ki4.s("Key size mismatch");
            return null;
        }
        if (h8Var.a() && ((Integer) this.d) == null) {
            ki4.s("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((h8) this.b).a() && ((Integer) this.d) != null) {
            ki4.s("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        g8 g8Var = ((h8) this.b).c;
        if (g8Var == g8.f) {
            myVarA = pl2.a;
        } else if (g8Var == g8.e || g8Var == g8.d) {
            myVarA = pl2.a(((Integer) this.d).intValue());
        } else {
            if (g8Var != g8.c) {
                m23.q(((h8) this.b).c, "Unknown AesCmacParametersParameters.Variant: ");
                return null;
            }
            myVarA = pl2.b(((Integer) this.d).intValue());
        }
        return new b8((h8) this.b, (gj2) this.c, myVarA, (Integer) this.d);
    }

    public h8 e() {
        Integer num = (Integer) this.b;
        if (num == null) {
            ki4.s("key size not set");
            return null;
        }
        if (((Integer) this.c) == null) {
            ki4.s("tag size not set");
            return null;
        }
        if (((g8) this.d) != null) {
            return new h8(num.intValue(), ((Integer) this.c).intValue(), (g8) this.d);
        }
        ki4.s("variant not set");
        return null;
    }

    public j9 f() throws GeneralSecurityException {
        gj2 gj2Var;
        my myVarB;
        o9 o9Var = (o9) this.b;
        if (o9Var == null || (gj2Var = (gj2) this.c) == null) {
            ki4.s("Cannot build without parameters and/or key material");
            return null;
        }
        if (o9Var.a != ((my) gj2Var.a).a.length) {
            ki4.s("Key size mismatch");
            return null;
        }
        if (o9Var.a() && ((Integer) this.d) == null) {
            ki4.s("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((o9) this.b).a() && ((Integer) this.d) != null) {
            ki4.s("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        n9 n9Var = ((o9) this.b).d;
        if (n9Var == n9.e) {
            myVarB = pl2.a;
        } else if (n9Var == n9.d) {
            myVarB = pl2.a(((Integer) this.d).intValue());
        } else {
            if (n9Var != n9.c) {
                m23.q(((o9) this.b).d, "Unknown AesEaxParameters.Variant: ");
                return null;
            }
            myVarB = pl2.b(((Integer) this.d).intValue());
        }
        return new j9((o9) this.b, (gj2) this.c, myVarB, (Integer) this.d);
    }

    public v9 g() throws GeneralSecurityException {
        gj2 gj2Var;
        my myVarB;
        z9 z9Var = (z9) this.b;
        if (z9Var == null || (gj2Var = (gj2) this.c) == null) {
            ki4.s("Cannot build without parameters and/or key material");
            return null;
        }
        if (z9Var.a != ((my) gj2Var.a).a.length) {
            ki4.s("Key size mismatch");
            return null;
        }
        if (z9Var.a() && ((Integer) this.d) == null) {
            ki4.s("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((z9) this.b).a() && ((Integer) this.d) != null) {
            ki4.s("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        g8 g8Var = ((z9) this.b).d;
        if (g8Var == g8.i) {
            myVarB = pl2.a;
        } else if (g8Var == g8.h) {
            myVarB = pl2.a(((Integer) this.d).intValue());
        } else {
            if (g8Var != g8.g) {
                m23.q(((z9) this.b).d, "Unknown AesGcmParameters.Variant: ");
                return null;
            }
            myVarB = pl2.b(((Integer) this.d).intValue());
        }
        return new v9((z9) this.b, (gj2) this.c, myVarB, (Integer) this.d);
    }

    @Override // defpackage.zy2
    public Object get() {
        Context context = (Context) ((u3) this.b).a;
        ye0 ye0Var = (ye0) ((zy2) this.c).get();
        hh3 hh3Var = (hh3) ((yy2) this.d).get();
        context.getClass();
        ye0Var.getClass();
        hh3Var.getClass();
        return ke1.z(hh3Var, new vm2(9, new h(12, hh3Var)), wx4.e(ye0Var), new r11(context, 1));
    }

    public fa h() throws GeneralSecurityException {
        gj2 gj2Var;
        my myVarB;
        ja jaVar = (ja) this.b;
        if (jaVar == null || (gj2Var = (gj2) this.c) == null) {
            ki4.s("Cannot build without parameters and/or key material");
            return null;
        }
        if (jaVar.a != ((my) gj2Var.a).a.length) {
            ki4.s("Key size mismatch");
            return null;
        }
        if (jaVar.a() && ((Integer) this.d) == null) {
            ki4.s("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((ja) this.b).a() && ((Integer) this.d) != null) {
            ki4.s("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        u8 u8Var = ((ja) this.b).b;
        if (u8Var == u8.j) {
            myVarB = pl2.a;
        } else if (u8Var == u8.i) {
            myVarB = pl2.a(((Integer) this.d).intValue());
        } else {
            if (u8Var != u8.h) {
                m23.q(((ja) this.b).b, "Unknown AesGcmSivParameters.Variant: ");
                return null;
            }
            myVarB = pl2.b(((Integer) this.d).intValue());
        }
        return new fa((ja) this.b, (gj2) this.c, myVarB, (Integer) this.d);
    }

    public cp i() {
        String strConcat = ((String) this.b) == null ? " backendName" : "";
        if (((dx2) this.d) == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new cp((String) this.b, (byte[]) this.c, (dx2) this.d);
        }
        xw.p("Missing required properties:".concat(strConcat));
        return null;
    }

    public ct0 j() {
        my myVarA;
        us0 us0Var = (us0) this.b;
        if (us0Var == null) {
            ki4.s("Cannot build without parameters");
            return null;
        }
        ECPoint eCPoint = (ECPoint) this.c;
        if (eCPoint == null) {
            ki4.s("Cannot build without public point");
            return null;
        }
        wu0.b(eCPoint, us0Var.b.b.getCurve());
        if (((us0) this.b).a() && ((Integer) this.d) == null) {
            ki4.s("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((us0) this.b).a() && ((Integer) this.d) != null) {
            ki4.s("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        v8 v8Var = ((us0) this.b).d;
        if (v8Var == v8.l) {
            myVarA = pl2.a;
        } else if (v8Var == v8.k || v8Var == v8.j) {
            myVarA = pl2.a(((Integer) this.d).intValue());
        } else {
            if (v8Var != v8.i) {
                m23.q(((us0) this.b).d, "Unknown EcdsaParameters.Variant: ");
                return null;
            }
            myVarA = pl2.b(((Integer) this.d).intValue());
        }
        return new ct0((us0) this.b, (ECPoint) this.c, myVarA, (Integer) this.d);
    }

    public kf1 k() throws GeneralSecurityException {
        gj2 gj2Var;
        my myVarA;
        qf1 qf1Var = (qf1) this.b;
        if (qf1Var == null || (gj2Var = (gj2) this.c) == null) {
            ki4.s("Cannot build without parameters and/or key material");
            return null;
        }
        if (qf1Var.a != ((my) gj2Var.a).a.length) {
            ki4.s("Key size mismatch");
            return null;
        }
        if (qf1Var.a() && ((Integer) this.d) == null) {
            ki4.s("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((qf1) this.b).a() && ((Integer) this.d) != null) {
            ki4.s("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        pf1 pf1Var = ((qf1) this.b).c;
        if (pf1Var == pf1.e) {
            myVarA = pl2.a;
        } else if (pf1Var == pf1.d || pf1Var == pf1.c) {
            myVarA = pl2.a(((Integer) this.d).intValue());
        } else {
            if (pf1Var != pf1.b) {
                m23.q(((qf1) this.b).c, "Unknown HmacParameters.Variant: ");
                return null;
            }
            myVarA = pl2.b(((Integer) this.d).intValue());
        }
        return new kf1((qf1) this.b, (gj2) this.c, myVarA, (Integer) this.d);
    }

    public void m(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (lk1.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    n((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new x70(e2);
            }
        }
    }

    public Object n(Class cls, HashSet hashSet) {
        Object objB;
        HashMap map = (HashMap) this.b;
        if (dk0.D()) {
            try {
                dk0.i(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (map.containsKey(cls)) {
            objB = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                lk1 lk1Var = (lk1) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listA = lk1Var.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!map.containsKey(cls2)) {
                            n(cls2, hashSet);
                        }
                    }
                }
                objB = lk1Var.b((Context) this.d);
                hashSet.remove(cls);
                map.put(cls, objB);
            } catch (Throwable th) {
                throw new x70(th);
            }
        }
        return objB;
    }

    public xz p() {
        return ((zz) this.d).b.c;
    }

    public long r() {
        return ((zz) this.d).b.d;
    }

    public boolean s(CharSequence charSequence, int i, int i2, k44 k44Var) {
        if ((k44Var.c & 3) == 0) {
            vl0 vl0Var = (vl0) this.d;
            m92 m92VarB = k44Var.b();
            int iA = m92VarB.a(8);
            if (iA != 0) {
                ((ByteBuffer) m92VarB.d).getShort(iA + m92VarB.a);
            }
            vl0Var.getClass();
            ThreadLocal threadLocal = vl0.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = vl0Var.a;
            String string = sb.toString();
            int i3 = fm2.a;
            boolean zHasGlyph = textPaint.hasGlyph(string);
            int i4 = k44Var.c & 4;
            k44Var.c = zHasGlyph ? i4 | 2 : i4 | 1;
        }
        return (k44Var.c & 3) == 2;
    }

    public ak1 t() {
        if (((ak1) this.b) == null) {
            this.b = new ak1();
        }
        return (ak1) this.b;
    }

    public void u(int i, im imVar) {
        fm fmVar = (fm) this.b;
        hm hmVar = (hm) this.d;
        gm gmVar = (gm) hmVar.b.a();
        if (gmVar == null) {
            gmVar = new gm();
        }
        gmVar.a = fmVar;
        gmVar.b = (Handler) this.c;
        gmVar.c = i;
        gmVar.e = imVar;
        try {
            hmVar.a.put(gmVar);
        } catch (InterruptedException e2) {
            ki4.m("Failed to enqueue async inflate request", e2);
        }
    }

    public boolean v() {
        return !(((yo3) ((wa1) this.b).b).isEmpty() && ((yo3) ((wa1) this.d).b).isEmpty() && ((yo3) ((wa1) this.c).b).isEmpty());
    }

    public boolean w(int i, oc0 oc0Var, ad0 ad0Var) {
        ps psVar = (ps) this.c;
        int[] iArr = ad0Var.o0;
        int[] iArr2 = ad0Var.t;
        psVar.a = iArr[0];
        psVar.b = iArr[1];
        psVar.c = ad0Var.o();
        psVar.d = ad0Var.i();
        psVar.i = false;
        psVar.j = i;
        boolean z = psVar.a == 3;
        boolean z2 = psVar.b == 3;
        boolean z3 = z && ad0Var.V > 0.0f;
        boolean z4 = z2 && ad0Var.V > 0.0f;
        if (z3 && iArr2[0] == 4) {
            psVar.a = 1;
        }
        if (z4 && iArr2[1] == 4) {
            psVar.b = 1;
        }
        oc0Var.b(ad0Var, psVar);
        ad0Var.K(psVar.e);
        ad0Var.H(psVar.f);
        ad0Var.E = psVar.h;
        int i2 = psVar.g;
        ad0Var.Z = i2;
        ad0Var.E = i2 > 0;
        psVar.j = 0;
        return psVar.i;
    }

    public Object x(CharSequence charSequence, int i, int i2, int i3, boolean z, nv0 nv0Var) {
        int i4;
        char c;
        ov0 ov0Var = new ov0((o92) ((o14) this.c).d);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        int i5 = 0;
        boolean zE = true;
        int iCharCount = i;
        loop0: while (true) {
            i4 = iCharCount;
            while (iCharCount < i2 && i5 < i3 && zE) {
                SparseArray sparseArray = ov0Var.c.a;
                o92 o92Var = sparseArray == null ? null : (o92) sparseArray.get(iCodePointAt);
                if (ov0Var.a == 2) {
                    if (o92Var != null) {
                        ov0Var.c = o92Var;
                        ov0Var.f++;
                    } else {
                        if (iCodePointAt == 65038) {
                            ov0Var.a();
                        } else if (iCodePointAt != 65039) {
                            o92 o92Var2 = ov0Var.c;
                            if (o92Var2.b != null) {
                                if (ov0Var.f != 1) {
                                    ov0Var.d = o92Var2;
                                    ov0Var.a();
                                } else if (ov0Var.b()) {
                                    ov0Var.d = ov0Var.c;
                                    ov0Var.a();
                                } else {
                                    ov0Var.a();
                                }
                                c = 3;
                            } else {
                                ov0Var.a();
                            }
                        }
                        c = 1;
                    }
                    c = 2;
                } else if (o92Var == null) {
                    ov0Var.a();
                    c = 1;
                } else {
                    ov0Var.a = 2;
                    ov0Var.c = o92Var;
                    ov0Var.f = 1;
                    c = 2;
                }
                ov0Var.e = iCodePointAt;
                if (c == 1) {
                    iCharCount = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                    if (iCharCount < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                } else if (c == 2) {
                    int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                    if (iCharCount2 < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                    }
                    iCharCount = iCharCount2;
                } else if (c == 3) {
                    if (z || !s(charSequence, i4, iCharCount, ov0Var.d.b)) {
                        zE = nv0Var.e(charSequence, i4, iCharCount, ov0Var.d.b);
                        i5++;
                    }
                }
            }
            break loop0;
        }
        if (ov0Var.a == 2 && ov0Var.c.b != null && ((ov0Var.f > 1 || ov0Var.b()) && i5 < i3 && zE && (z || !s(charSequence, i4, iCharCount, ov0Var.c.b)))) {
            nv0Var.e(charSequence, i4, iCharCount, ov0Var.c.b);
        }
        return nv0Var.d();
    }

    public void y(String str) {
        if (str != null) {
            this.b = str;
        } else {
            ki4.q("Null backendName");
        }
    }

    public void z(xz xzVar) {
        ((zz) this.d).b.c = xzVar;
    }

    public /* synthetic */ s15(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ s15(int i, boolean z) {
        this.a = i;
    }

    public s15(Drawable.Callback callback, String str, Map map) {
        this.a = 2;
        if (!TextUtils.isEmpty(str) && str.charAt(str.length() - 1) != '/') {
            this.c = str.concat("/");
        } else {
            this.c = str;
        }
        this.d = map;
        if (!(callback instanceof View)) {
            this.b = null;
        } else {
            this.b = ((View) callback).getContext().getApplicationContext();
        }
    }

    public s15(zz zzVar) {
        this.a = 14;
        this.d = zzVar;
        this.b = new ye2(10, this);
    }

    public s15(bd0 bd0Var) {
        this.a = 12;
        this.b = new ArrayList();
        this.c = new ps();
        this.d = bd0Var;
    }

    public s15(s15 s15Var) {
        this.a = 24;
        this.b = Arrays.copyOf((long[]) s15Var.b, 10);
        this.c = Arrays.copyOf((long[]) s15Var.c, 10);
        this.d = Arrays.copyOf((long[]) s15Var.d, 10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s15(kt0 kt0Var) {
        this(24);
        this.a = 24;
        o(kt0Var, this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s15(int i) {
        this(new long[10], new long[10], new long[10], 24);
        this.a = i;
        switch (i) {
            case 24:
                break;
            default:
                this.b = new wa1(15);
                this.c = new wa1(15);
                this.d = new wa1(15);
                break;
        }
    }

    public s15(o14 o14Var, xm5 xm5Var, vl0 vl0Var, Set set) {
        this.a = 25;
        this.b = xm5Var;
        this.c = o14Var;
        this.d = vl0Var;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            x(str, 0, str.length(), 1, true, new n9(str, 6));
        }
    }
}
