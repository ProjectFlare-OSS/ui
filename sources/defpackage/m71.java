package defpackage;

import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m71 {
    public u5 A;
    public u5 B;
    public ArrayDeque C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public ArrayList I;
    public ArrayList J;
    public ArrayList K;
    public q71 L;
    public final cd M;
    public boolean b;
    public ArrayList d;
    public ArrayList e;
    public ii2 g;
    public final xg0 l;
    public final CopyOnWriteArrayList m;
    public final e71 n;
    public final e71 o;
    public final e71 p;
    public final e71 q;
    public final g71 r;
    public int s;
    public y61 t;
    public z34 u;
    public w61 v;
    public w61 w;
    public final h71 x;
    public final u11 y;
    public u5 z;
    public final ArrayList a = new ArrayList();
    public final o14 c = new o14(17);
    public final c71 f = new c71(this);
    public final f71 h = new f71(this);
    public final AtomicInteger i = new AtomicInteger();
    public final Map j = Collections.synchronizedMap(new HashMap());
    public final Map k = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v12, types: [e71] */
    /* JADX WARN: Type inference failed for: r0v13, types: [e71] */
    /* JADX WARN: Type inference failed for: r0v14, types: [e71] */
    /* JADX WARN: Type inference failed for: r0v15, types: [e71] */
    public m71() {
        Collections.synchronizedMap(new HashMap());
        this.l = new xg0(this);
        this.m = new CopyOnWriteArrayList();
        final int i = 0;
        this.n = new ld0(this) { // from class: e71
            public final /* synthetic */ m71 b;

            {
                this.b = this;
            }

            @Override // defpackage.ld0
            public final void accept(Object obj) {
                int i2 = i;
                m71 m71Var = this.b;
                switch (i2) {
                    case 0:
                        if (m71Var.J()) {
                            m71Var.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (m71Var.J() && num.intValue() == 80) {
                            m71Var.l(false);
                            break;
                        }
                        break;
                    case 2:
                        kb2 kb2Var = (kb2) obj;
                        if (m71Var.J()) {
                            boolean z = kb2Var.a;
                            m71Var.m(false);
                        }
                        break;
                    default:
                        ps2 ps2Var = (ps2) obj;
                        if (m71Var.J()) {
                            boolean z2 = ps2Var.a;
                            m71Var.r(false);
                        }
                        break;
                }
            }
        };
        final int i2 = 1;
        this.o = new ld0(this) { // from class: e71
            public final /* synthetic */ m71 b;

            {
                this.b = this;
            }

            @Override // defpackage.ld0
            public final void accept(Object obj) {
                int i22 = i2;
                m71 m71Var = this.b;
                switch (i22) {
                    case 0:
                        if (m71Var.J()) {
                            m71Var.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (m71Var.J() && num.intValue() == 80) {
                            m71Var.l(false);
                            break;
                        }
                        break;
                    case 2:
                        kb2 kb2Var = (kb2) obj;
                        if (m71Var.J()) {
                            boolean z = kb2Var.a;
                            m71Var.m(false);
                        }
                        break;
                    default:
                        ps2 ps2Var = (ps2) obj;
                        if (m71Var.J()) {
                            boolean z2 = ps2Var.a;
                            m71Var.r(false);
                        }
                        break;
                }
            }
        };
        final int i3 = 2;
        this.p = new ld0(this) { // from class: e71
            public final /* synthetic */ m71 b;

            {
                this.b = this;
            }

            @Override // defpackage.ld0
            public final void accept(Object obj) {
                int i22 = i3;
                m71 m71Var = this.b;
                switch (i22) {
                    case 0:
                        if (m71Var.J()) {
                            m71Var.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (m71Var.J() && num.intValue() == 80) {
                            m71Var.l(false);
                            break;
                        }
                        break;
                    case 2:
                        kb2 kb2Var = (kb2) obj;
                        if (m71Var.J()) {
                            boolean z = kb2Var.a;
                            m71Var.m(false);
                        }
                        break;
                    default:
                        ps2 ps2Var = (ps2) obj;
                        if (m71Var.J()) {
                            boolean z2 = ps2Var.a;
                            m71Var.r(false);
                        }
                        break;
                }
            }
        };
        final int i4 = 3;
        this.q = new ld0(this) { // from class: e71
            public final /* synthetic */ m71 b;

            {
                this.b = this;
            }

            @Override // defpackage.ld0
            public final void accept(Object obj) {
                int i22 = i4;
                m71 m71Var = this.b;
                switch (i22) {
                    case 0:
                        if (m71Var.J()) {
                            m71Var.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (m71Var.J() && num.intValue() == 80) {
                            m71Var.l(false);
                            break;
                        }
                        break;
                    case 2:
                        kb2 kb2Var = (kb2) obj;
                        if (m71Var.J()) {
                            boolean z = kb2Var.a;
                            m71Var.m(false);
                        }
                        break;
                    default:
                        ps2 ps2Var = (ps2) obj;
                        if (m71Var.J()) {
                            boolean z2 = ps2Var.a;
                            m71Var.r(false);
                        }
                        break;
                }
            }
        };
        this.r = new g71(this);
        this.s = -1;
        this.x = new h71(this);
        this.y = new u11(1);
        this.C = new ArrayDeque();
        this.M = new cd(12, this);
    }

    public static boolean H(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean I(w61 w61Var) {
        w61Var.getClass();
        ArrayList arrayListY = w61Var.t.c.y();
        int size = arrayListY.size();
        boolean zI = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayListY.get(i);
            i++;
            w61 w61Var2 = (w61) obj;
            if (w61Var2 != null) {
                zI = I(w61Var2);
            }
            if (zI) {
                return true;
            }
        }
        return false;
    }

    public static boolean K(w61 w61Var) {
        if (w61Var == null) {
            return true;
        }
        if (w61Var.B) {
            return w61Var.r == null || K(w61Var.u);
        }
        return false;
    }

    public static boolean L(w61 w61Var) {
        if (w61Var == null) {
            return true;
        }
        m71 m71Var = w61Var.r;
        return w61Var == m71Var.w && L(m71Var.v);
    }

    public static void b0(w61 w61Var) {
        if (H(2)) {
            Log.v("FragmentManager", "show: " + w61Var);
        }
        if (w61Var.y) {
            w61Var.y = false;
            w61Var.I = !w61Var.I;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0232 A[PHI: r14
      0x0232: PHI (r14v19 int) = (r14v18 int), (r14v20 int) binds: [B:103:0x0222, B:108:0x022e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A(java.util.ArrayList r24, java.util.ArrayList r25, int r26, int r27) {
        /*
            Method dump skipped, instruction units count: 1256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m71.A(java.util.ArrayList, java.util.ArrayList, int, int):void");
    }

    public final w61 B(int i) {
        o14 o14Var = this.c;
        ArrayList arrayList = (ArrayList) o14Var.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            w61 w61Var = (w61) arrayList.get(size);
            if (w61Var != null && w61Var.v == i) {
                return w61Var;
            }
        }
        for (w71 w71Var : ((HashMap) o14Var.c).values()) {
            if (w71Var != null) {
                w61 w61Var2 = w71Var.c;
                if (w61Var2.v == i) {
                    return w61Var2;
                }
            }
        }
        return null;
    }

    public final w61 C(String str) {
        o14 o14Var = this.c;
        ArrayList arrayList = (ArrayList) o14Var.b;
        if (str != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                w61 w61Var = (w61) arrayList.get(size);
                if (w61Var != null && str.equals(w61Var.x)) {
                    return w61Var;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (w71 w71Var : ((HashMap) o14Var.c).values()) {
            if (w71Var != null) {
                w61 w61Var2 = w71Var.c;
                if (str.equals(w61Var2.x)) {
                    return w61Var2;
                }
            }
        }
        return null;
    }

    public final ViewGroup D(w61 w61Var) {
        ViewGroup viewGroup = w61Var.D;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (w61Var.w <= 0 || !this.u.H()) {
            return null;
        }
        View viewG = this.u.G(w61Var.w);
        if (viewG instanceof ViewGroup) {
            return (ViewGroup) viewG;
        }
        return null;
    }

    public final h71 E() {
        w61 w61Var = this.v;
        return w61Var != null ? w61Var.r.E() : this.x;
    }

    public final u11 F() {
        w61 w61Var = this.v;
        return w61Var != null ? w61Var.r.F() : this.y;
    }

    public final void G(w61 w61Var) {
        if (H(2)) {
            Log.v("FragmentManager", "hide: " + w61Var);
        }
        if (w61Var.y) {
            return;
        }
        w61Var.y = true;
        w61Var.I = true ^ w61Var.I;
        a0(w61Var);
    }

    public final boolean J() {
        w61 w61Var = this.v;
        if (w61Var == null) {
            return true;
        }
        return w61Var.z() && this.v.t().J();
    }

    public final boolean M() {
        return this.E || this.F;
    }

    public final void N(int i, boolean z) {
        y61 y61Var;
        if (this.t == null && i != -1) {
            xw.p("No activity");
            return;
        }
        if (z || i != this.s) {
            this.s = i;
            o14 o14Var = this.c;
            HashMap map = (HashMap) o14Var.c;
            ArrayList arrayList = (ArrayList) o14Var.b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                w71 w71Var = (w71) map.get(((w61) obj).e);
                if (w71Var != null) {
                    w71Var.k();
                }
            }
            for (w71 w71Var2 : map.values()) {
                if (w71Var2 != null) {
                    w71Var2.k();
                    w61 w61Var = w71Var2.c;
                    if (w61Var.l && !w61Var.B()) {
                        o14Var.E(w71Var2);
                    }
                }
            }
            c0();
            if (this.D && (y61Var = this.t) != null && this.s == 7) {
                y61Var.j.invalidateOptionsMenu();
                this.D = false;
            }
        }
    }

    public final void O() {
        if (this.t == null) {
            return;
        }
        this.E = false;
        this.F = false;
        this.L.g = false;
        for (w61 w61Var : this.c.z()) {
            if (w61Var != null) {
                w61Var.t.O();
            }
        }
    }

    public final boolean P() {
        return Q(-1, 0);
    }

    public final boolean Q(int i, int i2) {
        y(false);
        x(true);
        w61 w61Var = this.w;
        if (w61Var != null && i < 0 && w61Var.p().P()) {
            return true;
        }
        boolean zR = R(this.I, this.J, i, i2);
        if (zR) {
            this.b = true;
            try {
                T(this.I, this.J);
            } finally {
                d();
            }
        }
        e0();
        u();
        ((HashMap) this.c.c).values().removeAll(Collections.singleton(null));
        return zR;
    }

    public final boolean R(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z = (i2 & 1) != 0;
        ArrayList arrayList3 = this.d;
        int size = -1;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            if (i < 0) {
                size = z ? 0 : this.d.size() - 1;
            } else {
                int size2 = this.d.size() - 1;
                while (size2 >= 0) {
                    rp rpVar = (rp) this.d.get(size2);
                    if (i >= 0 && i == rpVar.s) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    size = size2;
                } else if (z) {
                    size = size2;
                    while (size > 0) {
                        rp rpVar2 = (rp) this.d.get(size - 1);
                        if (i < 0 || i != rpVar2.s) {
                            break;
                        }
                        size--;
                    }
                } else if (size2 != this.d.size() - 1) {
                    size = size2 + 1;
                }
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.d.size() - 1; size3 >= size; size3--) {
            arrayList.add((rp) this.d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void S(w61 w61Var) {
        if (H(2)) {
            Log.v("FragmentManager", "remove: " + w61Var + " nesting=" + w61Var.q);
        }
        boolean zB = w61Var.B();
        if (w61Var.z && zB) {
            return;
        }
        o14 o14Var = this.c;
        synchronized (((ArrayList) o14Var.b)) {
            ((ArrayList) o14Var.b).remove(w61Var);
        }
        w61Var.k = false;
        if (I(w61Var)) {
            this.D = true;
        }
        w61Var.l = true;
        a0(w61Var);
    }

    public final void T(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            xw.p("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((rp) arrayList.get(i)).p) {
                if (i2 != i) {
                    A(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((rp) arrayList.get(i2)).p) {
                        i2++;
                    }
                }
                A(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            A(arrayList, arrayList2, i2, size);
        }
    }

    public final void U(Parcelable parcelable) {
        xg0 xg0Var;
        int i;
        boolean z;
        int i2;
        w71 w71Var;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.t.g.getClassLoader());
                this.k.put(str.substring(7), bundle2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.t.g.getClassLoader());
                arrayList.add((t71) bundle.getParcelable("state"));
            }
        }
        o14 o14Var = this.c;
        HashMap map = (HashMap) o14Var.d;
        HashMap map2 = (HashMap) o14Var.c;
        map.clear();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            t71 t71Var = (t71) obj;
            map.put(t71Var.b, t71Var);
        }
        o71 o71Var = (o71) bundle3.getParcelable("state");
        if (o71Var == null) {
            return;
        }
        map2.clear();
        ArrayList arrayList2 = o71Var.a;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (true) {
            xg0Var = this.l;
            i = 2;
            if (i4 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i4);
            i4++;
            t71 t71Var2 = (t71) ((HashMap) o14Var.d).remove((String) obj2);
            if (t71Var2 != null) {
                w61 w61Var = (w61) this.L.b.get(t71Var2.b);
                if (w61Var != null) {
                    if (H(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + w61Var);
                    }
                    w71Var = new w71(xg0Var, o14Var, w61Var, t71Var2);
                } else {
                    w71Var = new w71(this.l, this.c, this.t.g.getClassLoader(), E(), t71Var2);
                }
                w61 w61Var2 = w71Var.c;
                w61Var2.r = this;
                if (H(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + w61Var2.e + "): " + w61Var2);
                }
                w71Var.m(this.t.g.getClassLoader());
                o14Var.D(w71Var);
                w71Var.e = this.s;
            }
        }
        q71 q71Var = this.L;
        q71Var.getClass();
        ArrayList arrayList3 = new ArrayList(q71Var.b.values());
        int size3 = arrayList3.size();
        int i5 = 0;
        while (true) {
            z = true;
            if (i5 >= size3) {
                break;
            }
            Object obj3 = arrayList3.get(i5);
            i5++;
            w61 w61Var3 = (w61) obj3;
            if (map2.get(w61Var3.e) == null) {
                if (H(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + w61Var3 + " that was not found in the set of active Fragments " + o71Var.a);
                }
                this.L.e(w61Var3);
                w61Var3.r = this;
                w71 w71Var2 = new w71(xg0Var, o14Var, w61Var3);
                w71Var2.e = 1;
                w71Var2.k();
                w61Var3.l = true;
                w71Var2.k();
            }
        }
        ArrayList arrayList4 = o71Var.b;
        ((ArrayList) o14Var.b).clear();
        if (arrayList4 != null) {
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                String str3 = (String) obj4;
                w61 w61VarS = o14Var.s(str3);
                if (w61VarS == null) {
                    xw.p(s82.q("No instantiated fragment for (", str3, ")"));
                    return;
                }
                if (H(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + w61VarS);
                }
                o14Var.c(w61VarS);
            }
        }
        if (o71Var.c != null) {
            this.d = new ArrayList(o71Var.c.length);
            int i7 = 0;
            while (true) {
                sp[] spVarArr = o71Var.c;
                if (i7 >= spVarArr.length) {
                    break;
                }
                sp spVar = spVarArr[i7];
                ArrayList arrayList5 = spVar.b;
                rp rpVar = new rp(this);
                int[] iArr = spVar.a;
                int i8 = 0;
                int i9 = 0;
                while (i8 < iArr.length) {
                    z71 z71Var = new z71();
                    int i10 = i8 + 1;
                    int i11 = i;
                    z71Var.a = iArr[i8];
                    if (H(i11)) {
                        Log.v("FragmentManager", "Instantiate " + rpVar + " op #" + i9 + " base fragment #" + iArr[i10]);
                    }
                    z71Var.h = sv1.values()[spVar.c[i9]];
                    z71Var.i = sv1.values()[spVar.d[i9]];
                    int i12 = i8 + 2;
                    z71Var.c = iArr[i10] != 0 ? z : false;
                    int i13 = iArr[i12];
                    z71Var.d = i13;
                    int i14 = iArr[i8 + 3];
                    z71Var.e = i14;
                    int i15 = i8 + 5;
                    int i16 = iArr[i8 + 4];
                    z71Var.f = i16;
                    i8 += 6;
                    int[] iArr2 = iArr;
                    int i17 = iArr2[i15];
                    z71Var.g = i17;
                    rpVar.b = i13;
                    rpVar.c = i14;
                    rpVar.d = i16;
                    rpVar.e = i17;
                    rpVar.b(z71Var);
                    i9++;
                    i = i11;
                    iArr = iArr2;
                    z = true;
                }
                int i18 = i;
                rpVar.f = spVar.e;
                rpVar.i = spVar.f;
                rpVar.g = true;
                rpVar.j = spVar.h;
                rpVar.k = spVar.i;
                rpVar.l = spVar.j;
                rpVar.m = spVar.k;
                rpVar.n = spVar.l;
                rpVar.o = spVar.m;
                rpVar.p = spVar.n;
                rpVar.s = spVar.g;
                for (int i19 = 0; i19 < arrayList5.size(); i19++) {
                    String str4 = (String) arrayList5.get(i19);
                    if (str4 != null) {
                        ((z71) rpVar.a.get(i19)).b = o14Var.s(str4);
                    }
                }
                rpVar.c(1);
                if (H(i18)) {
                    StringBuilder sbR = pk4.r(i7, "restoreAllState: back stack #", " (index ");
                    sbR.append(rpVar.s);
                    sbR.append("): ");
                    sbR.append(rpVar);
                    Log.v("FragmentManager", sbR.toString());
                    PrintWriter printWriter = new PrintWriter(new e02());
                    rpVar.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(rpVar);
                i7++;
                i = i18;
                z = true;
            }
            i2 = 0;
        } else {
            i2 = 0;
            this.d = null;
        }
        this.i.set(o71Var.d);
        String str5 = o71Var.e;
        if (str5 != null) {
            w61 w61VarS2 = o14Var.s(str5);
            this.w = w61VarS2;
            q(w61VarS2);
        }
        ArrayList arrayList6 = o71Var.f;
        if (arrayList6 != null) {
            while (i2 < arrayList6.size()) {
                this.j.put((String) arrayList6.get(i2), (tp) o71Var.g.get(i2));
                i2++;
            }
        }
        this.C = new ArrayDeque(o71Var.h);
    }

    public final Bundle V() {
        int i;
        ArrayList arrayList;
        sp[] spVarArr;
        int size;
        Bundle bundle = new Bundle();
        Iterator it = e().iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            tm0 tm0Var = (tm0) it.next();
            if (tm0Var.e) {
                if (H(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                tm0Var.e = false;
                tm0Var.c();
            }
        }
        Iterator it2 = e().iterator();
        while (it2.hasNext()) {
            ((tm0) it2.next()).e();
        }
        y(true);
        this.E = true;
        this.L.g = true;
        o14 o14Var = this.c;
        o14Var.getClass();
        HashMap map = (HashMap) o14Var.c;
        ArrayList arrayList2 = new ArrayList(map.size());
        for (w71 w71Var : map.values()) {
            if (w71Var != null) {
                w61 w61Var = w71Var.c;
                t71 t71Var = new t71(w61Var);
                if (w61Var.a <= -1 || t71Var.m != null) {
                    t71Var.m = w61Var.b;
                } else {
                    Bundle bundleO = w71Var.o();
                    t71Var.m = bundleO;
                    if (w61Var.h != null) {
                        if (bundleO == null) {
                            t71Var.m = new Bundle();
                        }
                        t71Var.m.putString("android:target_state", w61Var.h);
                        int i2 = w61Var.i;
                        if (i2 != 0) {
                            t71Var.m.putInt("android:target_req_state", i2);
                        }
                    }
                }
                arrayList2.add(w61Var.e);
                if (H(2)) {
                    Log.v("FragmentManager", "Saved state of " + w61Var + ": " + w61Var.b);
                }
            }
        }
        o14 o14Var2 = this.c;
        o14Var2.getClass();
        ArrayList arrayList3 = new ArrayList(((HashMap) o14Var2.d).values());
        if (!arrayList3.isEmpty()) {
            o14 o14Var3 = this.c;
            synchronized (((ArrayList) o14Var3.b)) {
                try {
                    if (((ArrayList) o14Var3.b).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) o14Var3.b).size());
                        ArrayList arrayList4 = (ArrayList) o14Var3.b;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj = arrayList4.get(i3);
                            i3++;
                            w61 w61Var2 = (w61) obj;
                            arrayList.add(w61Var2.e);
                            if (H(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + w61Var2.e + "): " + w61Var2);
                            }
                        }
                    }
                } finally {
                }
            }
            ArrayList arrayList5 = this.d;
            if (arrayList5 == null || (size = arrayList5.size()) <= 0) {
                spVarArr = null;
            } else {
                spVarArr = new sp[size];
                for (int i4 = 0; i4 < size; i4++) {
                    spVarArr[i4] = new sp((rp) this.d.get(i4));
                    if (H(2)) {
                        StringBuilder sbR = pk4.r(i4, "saveAllState: adding back stack #", ": ");
                        sbR.append(this.d.get(i4));
                        Log.v("FragmentManager", sbR.toString());
                    }
                }
            }
            o71 o71Var = new o71();
            o71Var.e = null;
            ArrayList arrayList6 = new ArrayList();
            o71Var.f = arrayList6;
            ArrayList arrayList7 = new ArrayList();
            o71Var.g = arrayList7;
            o71Var.a = arrayList2;
            o71Var.b = arrayList;
            o71Var.c = spVarArr;
            o71Var.d = this.i.get();
            w61 w61Var3 = this.w;
            if (w61Var3 != null) {
                o71Var.e = w61Var3.e;
            }
            arrayList6.addAll(this.j.keySet());
            arrayList7.addAll(this.j.values());
            o71Var.h = new ArrayList(this.C);
            bundle.putParcelable("state", o71Var);
            for (String str : this.k.keySet()) {
                bundle.putBundle(s82.p("result_", str), (Bundle) this.k.get(str));
            }
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj2 = arrayList3.get(i);
                i++;
                t71 t71Var2 = (t71) obj2;
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("state", t71Var2);
                bundle.putBundle("fragment_" + t71Var2.b, bundle2);
            }
        } else if (H(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public final void W() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.t.h.removeCallbacks(this.M);
                    this.t.h.post(this.M);
                    e0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void X(w61 w61Var, boolean z) {
        ViewGroup viewGroupD = D(w61Var);
        if (viewGroupD == null || !(viewGroupD instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupD).setDrawDisappearingViewsLast(!z);
    }

    public final void Y(w61 w61Var, sv1 sv1Var) {
        if (w61Var == this.c.s(w61Var.e) && (w61Var.s == null || w61Var.r == this)) {
            w61Var.M = sv1Var;
        } else {
            tk3.m("Fragment ", w61Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void Z(w61 w61Var) {
        if (w61Var != null) {
            if (w61Var != this.c.s(w61Var.e) || (w61Var.s != null && w61Var.r != this)) {
                tk3.m("Fragment ", w61Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        w61 w61Var2 = this.w;
        this.w = w61Var;
        q(w61Var2);
        q(this.w);
    }

    public final w71 a(w61 w61Var) {
        String str = w61Var.L;
        if (str != null) {
            y71.c(w61Var, str);
        }
        if (H(2)) {
            Log.v("FragmentManager", "add: " + w61Var);
        }
        w71 w71VarF = f(w61Var);
        w61Var.r = this;
        o14 o14Var = this.c;
        o14Var.D(w71VarF);
        if (!w61Var.z) {
            o14Var.c(w61Var);
            w61Var.l = false;
            if (w61Var.E == null) {
                w61Var.I = false;
            }
            if (I(w61Var)) {
                this.D = true;
            }
        }
        return w71VarF;
    }

    public final void a0(w61 w61Var) {
        ViewGroup viewGroupD = D(w61Var);
        if (viewGroupD != null) {
            u61 u61Var = w61Var.H;
            if ((u61Var == null ? 0 : u61Var.e) + (u61Var == null ? 0 : u61Var.d) + (u61Var == null ? 0 : u61Var.c) + (u61Var == null ? 0 : u61Var.b) > 0) {
                if (viewGroupD.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupD.setTag(R.id.visible_removing_fragment_view_tag, w61Var);
                }
                w61 w61Var2 = (w61) viewGroupD.getTag(R.id.visible_removing_fragment_view_tag);
                u61 u61Var2 = w61Var.H;
                boolean z = u61Var2 != null ? u61Var2.a : false;
                if (w61Var2.H == null) {
                    return;
                }
                w61Var2.n().a = z;
            }
        }
    }

    public final void b(y61 y61Var, z34 z34Var, w61 w61Var) {
        if (this.t != null) {
            xw.p("Already attached");
            return;
        }
        this.t = y61Var;
        this.u = z34Var;
        this.v = w61Var;
        CopyOnWriteArrayList copyOnWriteArrayList = this.m;
        if (w61Var != null) {
            copyOnWriteArrayList.add(new i71(w61Var));
        } else if (y61Var != null) {
            copyOnWriteArrayList.add(y61Var);
        }
        if (this.v != null) {
            e0();
        }
        if (y61Var != null) {
            ii2 ii2VarJ = y61Var.j.j();
            this.g = ii2VarJ;
            ii2VarJ.a(w61Var != null ? w61Var : y61Var, this.h);
        }
        int i = 0;
        if (w61Var != null) {
            q71 q71Var = w61Var.r.L;
            HashMap map = q71Var.c;
            q71 q71Var2 = (q71) map.get(w61Var.e);
            if (q71Var2 == null) {
                q71Var2 = new q71(q71Var.e);
                map.put(w61Var.e, q71Var2);
            }
            this.L = q71Var2;
        } else if (y61Var != null) {
            ya4 viewModelStore = y61Var.j.getViewModelStore();
            cg0 cg0Var = cg0.b;
            cg0Var.getClass();
            k24 k24Var = new k24(viewModelStore, q71.h, cg0Var);
            u30 u30VarA = x33.a(q71.class);
            String strB = u30VarA.b();
            if (strB == null) {
                xw.l("Local and anonymous classes can not be ViewModels");
                return;
            }
            this.L = (q71) k24Var.b(u30VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
        } else {
            this.L = new q71(false);
        }
        this.L.g = M();
        this.c.e = this.L;
        y61 y61Var2 = this.t;
        if (y61Var2 != null && w61Var == null) {
            oc3 savedStateRegistry = y61Var2.getSavedStateRegistry();
            savedStateRegistry.c("android:support:fragments", new h80(3, this));
            Bundle bundleA = savedStateRegistry.a("android:support:fragments");
            if (bundleA != null) {
                U(bundleA);
            }
        }
        y61 y61Var3 = this.t;
        if (y61Var3 != null) {
            l80 l80Var = y61Var3.j.i;
            String strConcat = "FragmentManager:".concat(w61Var != null ? pk4.p(new StringBuilder(), w61Var.e, ":") : "");
            int i2 = 22;
            this.z = l80Var.c(strConcat.concat("StartActivityForResult"), new p5(2), new b93(i2, this));
            this.A = l80Var.c(strConcat.concat("StartIntentSenderForResult"), new p5(4), new wa1(21, this));
            this.B = l80Var.c(strConcat.concat("RequestPermissions"), new p5(i), new ye2(i2, this));
        }
        y61 y61Var4 = this.t;
        if (y61Var4 != null) {
            z61 z61Var = y61Var4.j;
            e71 e71Var = this.n;
            e71Var.getClass();
            z61Var.j.add(e71Var);
        }
        y61 y61Var5 = this.t;
        if (y61Var5 != null) {
            z61 z61Var2 = y61Var5.j;
            e71 e71Var2 = this.o;
            e71Var2.getClass();
            z61Var2.k.add(e71Var2);
        }
        y61 y61Var6 = this.t;
        if (y61Var6 != null) {
            z61 z61Var3 = y61Var6.j;
            e71 e71Var3 = this.p;
            e71Var3.getClass();
            z61Var3.m.add(e71Var3);
        }
        y61 y61Var7 = this.t;
        if (y61Var7 != null) {
            z61 z61Var4 = y61Var7.j;
            e71 e71Var4 = this.q;
            e71Var4.getClass();
            z61Var4.n.add(e71Var4);
        }
        y61 y61Var8 = this.t;
        if (y61Var8 == null || w61Var != null) {
            return;
        }
        z61 z61Var5 = y61Var8.j;
        g71 g71Var = this.r;
        g71Var.getClass();
        bk1 bk1Var = z61Var5.c;
        ((CopyOnWriteArrayList) bk1Var.c).add(g71Var);
        ((Runnable) bk1Var.b).run();
    }

    public final void c(w61 w61Var) {
        if (H(2)) {
            Log.v("FragmentManager", "attach: " + w61Var);
        }
        if (w61Var.z) {
            w61Var.z = false;
            if (w61Var.k) {
                return;
            }
            this.c.c(w61Var);
            if (H(2)) {
                Log.v("FragmentManager", "add from attach: " + w61Var);
            }
            if (I(w61Var)) {
                this.D = true;
            }
        }
    }

    public final void c0() {
        ArrayList arrayListX = this.c.x();
        int size = arrayListX.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListX.get(i);
            i++;
            w71 w71Var = (w71) obj;
            w61 w61Var = w71Var.c;
            if (w61Var.F) {
                if (this.b) {
                    this.H = true;
                } else {
                    w61Var.F = false;
                    w71Var.k();
                }
            }
        }
    }

    public final void d() {
        this.b = false;
        this.J.clear();
        this.I.clear();
    }

    public final void d0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new e02());
        y61 y61Var = this.t;
        if (y61Var == null) {
            try {
                v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            y61Var.j.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        ArrayList arrayListX = this.c.x();
        int size = arrayListX.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListX.get(i);
            i++;
            ViewGroup viewGroup = ((w71) obj).c.D;
            if (viewGroup != null) {
                hashSet.add(tm0.f(viewGroup, F()));
            }
        }
        return hashSet;
    }

    public final void e0() {
        synchronized (this.a) {
            try {
                if (!this.a.isEmpty()) {
                    this.h.setEnabled(true);
                    return;
                }
                f71 f71Var = this.h;
                ArrayList arrayList = this.d;
                f71Var.setEnabled((arrayList != null ? arrayList.size() : 0) > 0 && L(this.v));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final w71 f(w61 w61Var) {
        String str = w61Var.e;
        o14 o14Var = this.c;
        w71 w71Var = (w71) ((HashMap) o14Var.c).get(str);
        if (w71Var != null) {
            return w71Var;
        }
        w71 w71Var2 = new w71(this.l, o14Var, w61Var);
        w71Var2.m(this.t.g.getClassLoader());
        w71Var2.e = this.s;
        return w71Var2;
    }

    public final void g(w61 w61Var) {
        if (H(2)) {
            Log.v("FragmentManager", "detach: " + w61Var);
        }
        if (w61Var.z) {
            return;
        }
        w61Var.z = true;
        if (w61Var.k) {
            if (H(2)) {
                Log.v("FragmentManager", "remove from detach: " + w61Var);
            }
            o14 o14Var = this.c;
            synchronized (((ArrayList) o14Var.b)) {
                ((ArrayList) o14Var.b).remove(w61Var);
            }
            w61Var.k = false;
            if (I(w61Var)) {
                this.D = true;
            }
            a0(w61Var);
        }
    }

    public final void h(boolean z) {
        if (z && this.t != null) {
            d0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (w61 w61Var : this.c.z()) {
            if (w61Var != null) {
                w61Var.C = true;
                if (z) {
                    w61Var.t.h(true);
                }
            }
        }
    }

    public final boolean i() {
        if (this.s >= 1) {
            for (w61 w61Var : this.c.z()) {
                if (w61Var != null) {
                    if (!w61Var.y ? w61Var.t.i() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean j() {
        if (this.s < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (w61 w61Var : this.c.z()) {
            if (w61Var != null && K(w61Var)) {
                if (!w61Var.y ? w61Var.t.j() : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(w61Var);
                    z = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                w61 w61Var2 = (w61) this.e.get(i);
                if (arrayList == null || !arrayList.contains(w61Var2)) {
                    w61Var2.getClass();
                }
            }
        }
        this.e = arrayList;
        return z;
    }

    public final void k() {
        boolean zIsChangingConfigurations = true;
        this.G = true;
        y(true);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((tm0) it.next()).e();
        }
        y61 y61Var = this.t;
        o14 o14Var = this.c;
        if (y61Var != null) {
            zIsChangingConfigurations = ((q71) o14Var.e).f;
        } else {
            z61 z61Var = y61Var.g;
            if (z61Var != null) {
                zIsChangingConfigurations = true ^ z61Var.isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it2 = this.j.values().iterator();
            while (it2.hasNext()) {
                ArrayList arrayList = ((tp) it2.next()).a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    String str = (String) obj;
                    q71 q71Var = (q71) o14Var.e;
                    q71Var.getClass();
                    if (H(3)) {
                        Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
                    }
                    q71Var.d(str);
                }
            }
        }
        t(-1);
        y61 y61Var2 = this.t;
        if (y61Var2 != null) {
            z61 z61Var2 = y61Var2.j;
            e71 e71Var = this.o;
            e71Var.getClass();
            z61Var2.k.remove(e71Var);
        }
        y61 y61Var3 = this.t;
        if (y61Var3 != null) {
            z61 z61Var3 = y61Var3.j;
            e71 e71Var2 = this.n;
            e71Var2.getClass();
            z61Var3.j.remove(e71Var2);
        }
        y61 y61Var4 = this.t;
        if (y61Var4 != null) {
            z61 z61Var4 = y61Var4.j;
            e71 e71Var3 = this.p;
            e71Var3.getClass();
            z61Var4.m.remove(e71Var3);
        }
        y61 y61Var5 = this.t;
        if (y61Var5 != null) {
            z61 z61Var5 = y61Var5.j;
            e71 e71Var4 = this.q;
            e71Var4.getClass();
            z61Var5.n.remove(e71Var4);
        }
        y61 y61Var6 = this.t;
        if (y61Var6 != null && this.v == null) {
            z61 z61Var6 = y61Var6.j;
            g71 g71Var = this.r;
            g71Var.getClass();
            bk1 bk1Var = z61Var6.c;
            ((CopyOnWriteArrayList) bk1Var.c).remove(g71Var);
            if (((HashMap) bk1Var.d).remove(g71Var) == null) {
                ((Runnable) bk1Var.b).run();
            } else {
                ki4.p();
            }
        }
        this.t = null;
        this.u = null;
        this.v = null;
        if (this.g != null) {
            this.h.remove();
            this.g = null;
        }
        u5 u5Var = this.z;
        if (u5Var != null) {
            u5Var.i.e(u5Var.j);
            u5 u5Var2 = this.A;
            u5Var2.i.e(u5Var2.j);
            u5 u5Var3 = this.B;
            u5Var3.i.e(u5Var3.j);
        }
    }

    public final void l(boolean z) {
        if (z && this.t != null) {
            d0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (w61 w61Var : this.c.z()) {
            if (w61Var != null) {
                w61Var.C = true;
                if (z) {
                    w61Var.t.l(true);
                }
            }
        }
    }

    public final void m(boolean z) {
        if (z && this.t != null) {
            d0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (w61 w61Var : this.c.z()) {
            if (w61Var != null && z) {
                w61Var.t.m(true);
            }
        }
    }

    public final void n() {
        ArrayList arrayListY = this.c.y();
        int size = arrayListY.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListY.get(i);
            i++;
            w61 w61Var = (w61) obj;
            if (w61Var != null) {
                w61Var.L(w61Var.A());
                w61Var.t.n();
            }
        }
    }

    public final boolean o() {
        if (this.s >= 1) {
            for (w61 w61Var : this.c.z()) {
                if (w61Var != null) {
                    if (!w61Var.y ? w61Var.t.o() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void p() {
        if (this.s < 1) {
            return;
        }
        for (w61 w61Var : this.c.z()) {
            if (w61Var != null && !w61Var.y) {
                w61Var.t.p();
            }
        }
    }

    public final void q(w61 w61Var) {
        if (w61Var != null) {
            if (w61Var != this.c.s(w61Var.e)) {
                return;
            }
            w61Var.r.getClass();
            boolean zL = L(w61Var);
            Boolean bool = w61Var.j;
            if (bool == null || bool.booleanValue() != zL) {
                w61Var.j = Boolean.valueOf(zL);
                n71 n71Var = w61Var.t;
                n71Var.e0();
                n71Var.q(n71Var.w);
            }
        }
    }

    public final void r(boolean z) {
        if (z && this.t != null) {
            d0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (w61 w61Var : this.c.z()) {
            if (w61Var != null && z) {
                w61Var.t.r(true);
            }
        }
    }

    public final boolean s() {
        if (this.s < 1) {
            return false;
        }
        boolean z = false;
        for (w61 w61Var : this.c.z()) {
            if (w61Var != null && K(w61Var)) {
                if (!w61Var.y ? w61Var.t.s() : false) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final void t(int i) {
        try {
            this.b = true;
            for (w71 w71Var : ((HashMap) this.c.c).values()) {
                if (w71Var != null) {
                    w71Var.e = i;
                }
            }
            N(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((tm0) it.next()).e();
            }
            this.b = false;
            y(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        w61 w61Var = this.v;
        if (w61Var != null) {
            sb.append(w61Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.v)));
            sb.append("}");
        } else {
            y61 y61Var = this.t;
            if (y61Var != null) {
                sb.append(y61Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.t)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u() {
        if (this.H) {
            this.H = false;
            c0();
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        o14 o14Var = this.c;
        ArrayList arrayList = (ArrayList) o14Var.b;
        String str3 = str + "    ";
        HashMap map = (HashMap) o14Var.c;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (w71 w71Var : map.values()) {
                printWriter.print(str);
                if (w71Var != null) {
                    w61 w61Var = w71Var.c;
                    printWriter.println(w61Var);
                    w61Var.m(str3, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size3; i++) {
                w61 w61Var2 = (w61) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(w61Var2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                w61 w61Var3 = (w61) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(w61Var3.toString());
            }
        }
        ArrayList arrayList3 = this.d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                rp rpVar = (rp) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(rpVar.toString());
                rpVar.g(str2, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.a) {
            try {
                int size4 = this.a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (k71) this.a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.t);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.u);
        if (this.v != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.v);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.s);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.E);
        printWriter.print(" mStopped=");
        printWriter.print(this.F);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.G);
        if (this.D) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.D);
        }
    }

    public final void w(k71 k71Var, boolean z) {
        if (!z) {
            if (this.t == null) {
                if (this.G) {
                    xw.p("FragmentManager has been destroyed");
                    return;
                } else {
                    xw.p("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (M()) {
                xw.p("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.a) {
            try {
                if (this.t == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.a.add(k71Var);
                    W();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x(boolean z) {
        if (this.b) {
            xw.p("FragmentManager is already executing transactions");
            return;
        }
        if (this.t == null) {
            if (this.G) {
                xw.p("FragmentManager has been destroyed");
                return;
            } else {
                xw.p("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.t.h.getLooper()) {
            xw.p("Must be called from main thread of fragment host");
            return;
        }
        if (!z && M()) {
            xw.p("Can not perform this action after onSaveInstanceState");
        } else if (this.I == null) {
            this.I = new ArrayList();
            this.J = new ArrayList();
        }
    }

    public final boolean y(boolean z) {
        boolean zA;
        ArrayList arrayList;
        x(z);
        boolean z2 = false;
        while (true) {
            ArrayList arrayList2 = this.I;
            ArrayList arrayList3 = this.J;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.a.size();
                        int i = 0;
                        zA = false;
                        while (true) {
                            arrayList = this.a;
                            if (i >= size) {
                                break;
                            }
                            zA |= ((k71) arrayList.get(i)).a(arrayList2, arrayList3);
                            i++;
                        }
                        arrayList.clear();
                        this.t.h.removeCallbacks(this.M);
                    } finally {
                    }
                }
            }
            if (!zA) {
                e0();
                u();
                ((HashMap) this.c.c).values().removeAll(Collections.singleton(null));
                return z2;
            }
            z2 = true;
            this.b = true;
            try {
                T(this.I, this.J);
            } finally {
                d();
            }
        }
    }

    public final void z(rp rpVar, boolean z) {
        if (z && (this.t == null || this.G)) {
            return;
        }
        x(z);
        rpVar.a(this.I, this.J);
        this.b = true;
        try {
            T(this.I, this.J);
            d();
            e0();
            u();
            ((HashMap) this.c.c).values().removeAll(Collections.singleton(null));
        } catch (Throwable th) {
            d();
            throw th;
        }
    }
}
