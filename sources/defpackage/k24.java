package defpackage;

import android.R;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.SparseArray;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k24 implements xy0, zx5, j95 {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public k24(int i) {
        this.a = i;
        Object obj = null;
        switch (i) {
            case 8:
                break;
            case 9:
                ps3 ps3Var = new ps3(20);
                this.b = ps3Var;
                k24 k24Var = new k24((k24) null, ps3Var);
                this.d = k24Var;
                this.c = k24Var.m();
                p63 p63Var = new p63();
                this.e = p63Var;
                k24Var.o("require", new dy5(p63Var));
                p63Var.a.put("internal.platform", wa5.a);
                k24Var.o("runtime.counter", new m35(Double.valueOf(0.0d)));
                break;
            default:
                this.b = new xl(0);
                this.d = new SparseArray();
                this.e = new p02(obj);
                this.c = new xl(0);
                break;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:72:0x0209. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02f6 A[PHI: r20
      0x02f6: PHI (r20v7 java.lang.String) = 
      (r20v1 java.lang.String)
      (r20v2 java.lang.String)
      (r20v3 java.lang.String)
      (r20v4 java.lang.String)
      (r20v5 java.lang.String)
      (r20v8 java.lang.String)
     binds: [B:245:?, B:244:?, B:243:?, B:88:0x0250, B:242:?, B:73:0x020c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0252  */
    @Override // defpackage.j95
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(org.json.JSONObject r20, java.lang.String r21) {
        /*
            Method dump skipped, instruction units count: 1116
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k24.a(org.json.JSONObject, java.lang.String):boolean");
    }

    public ta4 b(u30 u30Var, String str) {
        ta4 ta4Var;
        ta4 ta4VarA;
        synchronized (((u11) this.e)) {
            try {
                ya4 ya4Var = (ya4) this.b;
                ya4Var.getClass();
                ta4Var = (ta4) ya4Var.a.get(str);
                if (u30Var.d(ta4Var)) {
                    wa4 wa4Var = (wa4) this.c;
                    if (wa4Var instanceof rc3) {
                        rc3 rc3Var = (rc3) wa4Var;
                        ta4Var.getClass();
                        tv1 tv1Var = rc3Var.d;
                        if (tv1Var != null) {
                            oc3 oc3Var = rc3Var.e;
                            oc3Var.getClass();
                            rj2.f(ta4Var, oc3Var, tv1Var);
                        }
                    }
                    ta4Var.getClass();
                } else {
                    pb2 pb2Var = new pb2((dg0) this.d);
                    pb2Var.a.put(dk0.d, str);
                    wa4 wa4Var2 = (wa4) this.c;
                    wa4Var2.getClass();
                    try {
                        try {
                            ta4VarA = wa4Var2.c(u30Var, pb2Var);
                        } catch (AbstractMethodError unused) {
                            Class cls = u30Var.a;
                            cls.getClass();
                            ta4VarA = wa4Var2.b(cls, pb2Var);
                        }
                    } catch (AbstractMethodError unused2) {
                        Class cls2 = u30Var.a;
                        cls2.getClass();
                        ta4VarA = wa4Var2.a(cls2);
                    }
                    ta4Var = ta4VarA;
                    ya4 ya4Var2 = (ya4) this.b;
                    ya4Var2.getClass();
                    ta4Var.getClass();
                    ta4 ta4Var2 = (ta4) ya4Var2.a.put(str, ta4Var);
                    if (ta4Var2 != null) {
                        ta4Var2.a();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ta4Var;
    }

    public void c() {
        int iA;
        io2 io2Var = (io2) this.c;
        s42 s42Var = (s42) this.b;
        ViewPager2 viewPager2 = (ViewPager2) this.e;
        int i = R.id.accessibilityActionPageLeft;
        s94.k(viewPager2, R.id.accessibilityActionPageLeft);
        s94.i(viewPager2, 0);
        s94.k(viewPager2, R.id.accessibilityActionPageRight);
        s94.i(viewPager2, 0);
        s94.k(viewPager2, R.id.accessibilityActionPageUp);
        s94.i(viewPager2, 0);
        s94.k(viewPager2, R.id.accessibilityActionPageDown);
        s94.i(viewPager2, 0);
        if (viewPager2.getAdapter() == null || (iA = viewPager2.getAdapter().a()) == 0 || !viewPager2.r) {
            return;
        }
        if (viewPager2.getOrientation() != 0) {
            if (viewPager2.d < iA - 1) {
                s94.l(viewPager2, new p3(R.id.accessibilityActionPageDown, (String) null), s42Var);
            }
            if (viewPager2.d > 0) {
                s94.l(viewPager2, new p3(R.id.accessibilityActionPageUp, (String) null), io2Var);
                return;
            }
            return;
        }
        boolean z = viewPager2.g.b.getLayoutDirection() == 1;
        int i2 = z ? 16908360 : 16908361;
        if (z) {
            i = 16908361;
        }
        if (viewPager2.d < iA - 1) {
            s94.l(viewPager2, new p3(i2, (String) null), s42Var);
        }
        if (viewPager2.d > 0) {
            s94.l(viewPager2, new p3(i, (String) null), io2Var);
        }
    }

    public k24 d() {
        return new k24((va5) ((yx5) this.b).g(), ((h45) this.c).g(), (j45) ((yx5) this.d).g(), (h85) ((yx5) this.e).g(), 13);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00fe A[Catch: NumberFormatException | JSONException -> 0x010b, NumberFormatException | JSONException -> 0x010b, TRY_LEAVE, TryCatch #0 {NumberFormatException | JSONException -> 0x010b, blocks: (B:10:0x0031, B:24:0x0065, B:24:0x0065, B:26:0x0072, B:26:0x0072, B:28:0x0084, B:28:0x0084, B:29:0x008d, B:29:0x008d, B:51:0x00fe, B:51:0x00fe, B:33:0x009a, B:33:0x009a, B:35:0x00a7, B:35:0x00a7, B:37:0x00b9, B:37:0x00b9, B:38:0x00c2, B:38:0x00c2, B:42:0x00ce, B:42:0x00ce, B:46:0x00de, B:46:0x00de, B:50:0x00f2, B:50:0x00f2), top: B:63:0x0031, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.os.Bundle e() {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k24.e():android.os.Bundle");
    }

    @Override // defpackage.j95
    public Executor f() {
        return (Executor) this.e;
    }

    @Override // defpackage.ay5
    public /* bridge */ /* synthetic */ Object g() {
        switch (this.a) {
            case 6:
                return d();
            default:
                j45 j45Var = (j45) ((yx5) this.b).g();
                l35 l35VarQ = ((xa0) this.c).g();
                return new wj5(j45Var, l35VarQ, (h85) ((yx5) this.e).g());
        }
    }

    @Override // defpackage.zy2
    public Object get() {
        return new k24((Executor) ((zy2) this.b).get(), (qb3) ((zy2) this.c).get(), (bk1) ((jo2) this.d).get(), (qb3) ((zy2) this.e).get(), 4);
    }

    public c45 h(k24 k24Var, fk5... fk5VarArr) {
        c45 c45VarX = c45.po;
        for (fk5 fk5Var : fk5VarArr) {
            c45VarX = wx4.X(fk5Var);
            q74.r0((k24) this.d);
            if ((c45VarX instanceof f45) || (c45VarX instanceof a45)) {
                c45VarX = ((ps3) this.b).u(k24Var, c45VarX);
            }
        }
        return c45VarX;
    }

    public c45 i(c45 c45Var) {
        return ((ps3) this.c).u(this, c45Var);
    }

    public yt j(f33 f33Var) throws td5 {
        int i;
        String str;
        j45 j45Var = (j45) this.d;
        h85 h85Var = (h85) this.e;
        int i2 = f33Var.b;
        j45Var.b.edit().putBoolean("is_pub_misconfigured", i2 == 8).commit();
        int i3 = i2 - 1;
        if (i2 == 0) {
            throw null;
        }
        int i4 = 3;
        switch (i3) {
            case 1:
            case 2:
            case 3:
                i = 3;
                break;
            case 4:
                i = 2;
                break;
            case 5:
                i = 1;
                break;
            case 6:
                throw new td5(1, "Invalid response from server: ".concat(String.valueOf((String) f33Var.f)));
            case 7:
                throw new td5(3, "Publisher misconfiguration: ".concat(String.valueOf((String) f33Var.f)));
            default:
                throw new td5(1, "Invalid response from server.");
        }
        int i5 = f33Var.c;
        int i6 = i5 - 1;
        if (i5 == 0) {
            throw null;
        }
        if (i6 != 1) {
            if (i6 != 2) {
                throw new td5(1, "Invalid response from server.");
            }
            i4 = 2;
        }
        String str2 = (String) f33Var.d;
        d65 d65Var = str2 == null ? null : new d65((String) f33Var.e, str2);
        h85Var.a.set((String) f33Var.h);
        j45Var.b.edit().putStringSet("stored_info", new HashSet(f33Var.a)).commit();
        for (s75 s75Var : (List) f33Var.g) {
            int i7 = s75Var.b;
            int i8 = i7 - 1;
            if (i7 == 0) {
                throw null;
            }
            if (i8 == 0) {
                str = null;
            } else if (i8 == 1) {
                str = "write";
            } else {
                if (i8 != 2) {
                    throw new RuntimeException(null, null);
                }
                str = "clear";
            }
            if (str != null) {
                va5 va5Var = (va5) this.b;
                String str3 = s75Var.a;
                j95[] j95VarArr = {(k24) this.c};
                va5Var.getClass();
                va5Var.a.execute(new rc0(str, str3, j95VarArr, 12));
            }
        }
        yt ytVar = new yt();
        ytVar.a = i;
        ytVar.b = i4;
        ytVar.c = d65Var;
        return ytVar;
    }

    public c45 k(a35 a35Var) {
        c45 c45VarU = c45.po;
        Iterator itS = a35Var.s();
        while (itS.hasNext()) {
            c45VarU = ((ps3) this.c).u(this, a35Var.u(((Integer) itS.next()).intValue()));
            if (c45VarU instanceof i35) {
                break;
            }
        }
        return c45VarU;
    }

    public void l(Bundle bundle) {
        ug5 ug5Var = (ug5) this.e;
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        SharedPreferences sharedPreferencesT = ug5Var.t();
        ji5 ji5Var = (ji5) ug5Var.b;
        SharedPreferences.Editor editorEdit = sharedPreferencesT.edit();
        int size = bundle2.size();
        String str = (String) this.b;
        if (size == 0) {
            editorEdit.remove(str);
        } else {
            JSONArray jSONArray = new JSONArray();
            for (String str2 : bundle2.keySet()) {
                Object obj = bundle2.get(str2);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", str2);
                        ov5.a();
                        if (ji5Var.d.z(null, nd5.Q0)) {
                            if (obj instanceof String) {
                                jSONObject.put("v", obj.toString());
                                jSONObject.put("t", "s");
                            } else if (obj instanceof Long) {
                                jSONObject.put("v", obj.toString());
                                jSONObject.put("t", "l");
                            } else if (obj instanceof int[]) {
                                jSONObject.put("v", Arrays.toString((int[]) obj));
                                jSONObject.put("t", "ia");
                            } else if (obj instanceof long[]) {
                                jSONObject.put("v", Arrays.toString((long[]) obj));
                                jSONObject.put("t", "la");
                            } else if (obj instanceof Double) {
                                jSONObject.put("v", obj.toString());
                                jSONObject.put("t", "d");
                            } else {
                                if5 if5Var = ji5Var.f;
                                ji5.l(if5Var);
                                if5Var.g.c(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                            }
                            jSONArray.put(jSONObject);
                        } else {
                            jSONObject.put("v", obj.toString());
                            if (obj instanceof String) {
                                jSONObject.put("t", "s");
                            } else if (obj instanceof Long) {
                                jSONObject.put("t", "l");
                            } else if (obj instanceof Double) {
                                jSONObject.put("t", "d");
                            } else {
                                if5 if5Var2 = ji5Var.f;
                                ji5.l(if5Var2);
                                if5Var2.g.c(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                            }
                            jSONArray.put(jSONObject);
                        }
                    } catch (JSONException e) {
                        if5 if5Var3 = ji5Var.f;
                        ji5.l(if5Var3);
                        if5Var3.g.c(e, "Cannot serialize bundle value to SharedPreferences");
                    }
                }
            }
            editorEdit.putString(str, jSONArray.toString());
        }
        editorEdit.apply();
        this.d = bundle2;
    }

    public k24 m() {
        return new k24(this, (ps3) this.c);
    }

    public boolean n(String str) {
        if (((HashMap) this.d).containsKey(str)) {
            return true;
        }
        k24 k24Var = (k24) this.b;
        if (k24Var != null) {
            return k24Var.n(str);
        }
        return false;
    }

    public void o(String str, c45 c45Var) {
        k24 k24Var;
        HashMap map = (HashMap) this.d;
        if (!map.containsKey(str) && (k24Var = (k24) this.b) != null && k24Var.n(str)) {
            k24Var.o(str, c45Var);
        } else {
            if (((HashMap) this.e).containsKey(str)) {
                return;
            }
            if (c45Var == null) {
                map.remove(str);
            } else {
                map.put(str, c45Var);
            }
        }
    }

    public void p(String str, c45 c45Var) {
        if (((HashMap) this.e).containsKey(str)) {
            return;
        }
        HashMap map = (HashMap) this.d;
        if (c45Var == null) {
            map.remove(str);
        } else {
            map.put(str, c45Var);
        }
    }

    public c45 q(String str) {
        HashMap map = (HashMap) this.d;
        if (map.containsKey(str)) {
            return (c45) map.get(str);
        }
        k24 k24Var = (k24) this.b;
        if (k24Var != null) {
            return k24Var.q(str);
        }
        throw new IllegalArgumentException(str + " is not defined");
    }

    public k24(k24 k24Var, ps3 ps3Var) {
        this.a = 10;
        this.d = new HashMap();
        this.e = new HashMap();
        this.b = k24Var;
        this.c = ps3Var;
    }

    public k24(ug5 ug5Var, String str) {
        this.a = 11;
        this.e = ug5Var;
        n95.g(str);
        this.b = str;
        this.c = new Bundle();
    }

    public /* synthetic */ k24(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public k24(ya4 ya4Var, wa4 wa4Var, dg0 dg0Var) {
        this.a = 1;
        ya4Var.getClass();
        wa4Var.getClass();
        dg0Var.getClass();
        this.b = ya4Var;
        this.c = wa4Var;
        this.d = dg0Var;
        this.e = new u11(28);
    }

    public k24(ViewPager2 viewPager2) {
        this.a = 2;
        this.e = viewPager2;
        this.b = new s42(29, this);
        this.c = new io2(20, this);
    }
}
