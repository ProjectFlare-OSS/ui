package defpackage;

import ads_mobile_sdk.b80;
import ads_mobile_sdk.bj2;
import ads_mobile_sdk.ma0;
import ads_mobile_sdk.rd2;
import ads_mobile_sdk.rh2;
import ads_mobile_sdk.t71;
import ads_mobile_sdk.wi2;
import ads_mobile_sdk.zo0;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import com.tombayley.volumepanel.VolumeApp;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class co0 {
    public boolean a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public co0(String str, StyleCreatorActivity styleCreatorActivity, a83 a83Var) {
        a83Var.getClass();
        this.c = str;
        this.d = styleCreatorActivity;
        this.e = a83Var;
        this.g = new Handler();
    }

    public static final void a(co0 co0Var, lb3 lb3Var) throws Exception {
        Object i73Var;
        zu0 zu0Var = (zu0) co0Var.d;
        f(lb3Var);
        il0 il0Var = (il0) co0Var.c;
        r83 r83Var = il0Var.g;
        r83 r83Var2 = r83.c;
        if (r83Var == r83Var2) {
            sg0.v(lb3Var, "PRAGMA journal_mode = WAL");
        } else {
            sg0.v(lb3Var, "PRAGMA journal_mode = TRUNCATE");
        }
        if (il0Var.g == r83Var2) {
            sg0.v(lb3Var, "PRAGMA synchronous = NORMAL");
        } else {
            sg0.v(lb3Var, "PRAGMA synchronous = FULL");
        }
        rb3 rb3VarR = lb3Var.R("PRAGMA user_version");
        try {
            rb3VarR.N();
            int i = (int) rb3VarR.getLong(0);
            rj2.k(rb3VarR, null);
            int i2 = zu0Var.a;
            if (i != i2) {
                sg0.v(lb3Var, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    if (i == 0) {
                        co0Var.k(lb3Var);
                    } else {
                        co0Var.l(lb3Var, i, i2);
                    }
                    sg0.v(lb3Var, "PRAGMA user_version = " + i2);
                    i73Var = y44.a;
                } catch (Throwable th) {
                    i73Var = new i73(th);
                }
                if (!(i73Var instanceof i73)) {
                    sg0.v(lb3Var, "END TRANSACTION");
                }
                Throwable thA = j73.a(i73Var);
                if (thA != null) {
                    sg0.v(lb3Var, "ROLLBACK TRANSACTION");
                    throw thA;
                }
            }
            co0Var.m(lb3Var);
        } finally {
        }
    }

    public static void f(lb3 lb3Var) throws Exception {
        rb3 rb3VarR = lb3Var.R("PRAGMA busy_timeout");
        try {
            rb3VarR.N();
            long j = rb3VarR.getLong(0);
            rj2.k(rb3VarR, null);
            if (j < 3000) {
                sg0.v(lb3Var, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                rj2.k(rb3VarR, th);
                throw th2;
            }
        }
    }

    public void b(do0 do0Var, int i, ArrayList arrayList, ib3 ib3Var) {
        od4 od4Var = do0Var.d;
        ib3 ib3Var2 = od4Var.c;
        do0 do0Var2 = od4Var.i;
        do0 do0Var3 = od4Var.h;
        if (ib3Var2 == null) {
            bd0 bd0Var = (bd0) this.c;
            if (od4Var == bd0Var.d || od4Var == bd0Var.e) {
                return;
            }
            if (ib3Var == null) {
                ib3Var = new ib3();
                ib3Var.a = null;
                ib3Var.b = new ArrayList();
                ib3Var.a = od4Var;
                arrayList.add(ib3Var);
            }
            od4Var.c = ib3Var;
            ib3Var.b.add(od4Var);
            ArrayList arrayList2 = do0Var3.k;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                zn0 zn0Var = (zn0) obj;
                if (zn0Var instanceof do0) {
                    b((do0) zn0Var, i, arrayList, ib3Var);
                }
            }
            ArrayList arrayList3 = do0Var2.k;
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                zn0 zn0Var2 = (zn0) obj2;
                if (zn0Var2 instanceof do0) {
                    b((do0) zn0Var2, i, arrayList, ib3Var);
                }
            }
            if (i == 1 && (od4Var instanceof x84)) {
                ArrayList arrayList4 = ((x84) od4Var).k.k;
                int size3 = arrayList4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = arrayList4.get(i5);
                    i5++;
                    zn0 zn0Var3 = (zn0) obj3;
                    if (zn0Var3 instanceof do0) {
                        b((do0) zn0Var3, i, arrayList, ib3Var);
                    }
                }
            }
            ArrayList arrayList5 = do0Var3.l;
            int size4 = arrayList5.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList5.get(i6);
                i6++;
                b((do0) obj4, i, arrayList, ib3Var);
            }
            ArrayList arrayList6 = do0Var2.l;
            int size5 = arrayList6.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList6.get(i7);
                i7++;
                b((do0) obj5, i, arrayList, ib3Var);
            }
            if (i == 1 && (od4Var instanceof x84)) {
                ArrayList arrayList7 = ((x84) od4Var).k.l;
                int size6 = arrayList7.size();
                while (i2 < size6) {
                    Object obj6 = arrayList7.get(i2);
                    i2++;
                    b((do0) obj6, i, arrayList, ib3Var);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x00c9, code lost:
    
        if (r6 == 2) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(defpackage.bd0 r25) {
        /*
            Method dump skipped, instruction units count: 860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.co0.c(bd0):void");
    }

    public void d() {
        bd0 bd0Var = (bd0) this.c;
        ArrayList arrayList = (ArrayList) this.f;
        ArrayList arrayList2 = (ArrayList) this.e;
        arrayList2.clear();
        bd0 bd0Var2 = (bd0) this.d;
        bd0Var2.d.f();
        bd0Var2.e.f();
        arrayList2.add(bd0Var2.d);
        arrayList2.add(bd0Var2.e);
        ArrayList arrayList3 = bd0Var2.p0;
        int size = arrayList3.size();
        HashSet hashSet = null;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            ad0 ad0Var = (ad0) obj;
            if (ad0Var instanceof hd1) {
                id1 id1Var = new id1(ad0Var);
                ad0Var.d.f();
                ad0Var.e.f();
                id1Var.f = ((hd1) ad0Var).t0;
                arrayList2.add(id1Var);
            } else {
                if (ad0Var.v()) {
                    if (ad0Var.b == null) {
                        ad0Var.b = new b10(ad0Var, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(ad0Var.b);
                } else {
                    arrayList2.add(ad0Var.d);
                }
                if (ad0Var.w()) {
                    if (ad0Var.c == null) {
                        ad0Var.c = new b10(ad0Var, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(ad0Var.c);
                } else {
                    arrayList2.add(ad0Var.e);
                }
                if (ad0Var instanceof qq) {
                    arrayList2.add(new ve1(ad0Var));
                }
            }
        }
        if (hashSet != null) {
            arrayList2.addAll(hashSet);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            ((od4) obj2).f();
        }
        int size3 = arrayList2.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            od4 od4Var = (od4) obj3;
            if (od4Var.b != bd0Var2) {
                od4Var.d();
            }
        }
        arrayList.clear();
        g(bd0Var.d, 0, arrayList);
        g(bd0Var.e, 1, arrayList);
        this.a = false;
    }

    public int e(bd0 bd0Var, int i) {
        ArrayList arrayList;
        int i2;
        long jMax;
        float f;
        bd0 bd0Var2 = bd0Var;
        ArrayList arrayList2 = (ArrayList) this.f;
        int size = arrayList2.size();
        long j = 0;
        int i3 = 0;
        long jMax2 = 0;
        while (i3 < size) {
            od4 od4Var = ((ib3) arrayList2.get(i3)).a;
            if (!(od4Var instanceof b10) ? !(i != 0 ? (od4Var instanceof x84) : (od4Var instanceof yf1)) : ((b10) od4Var).f != i) {
                do0 do0Var = (i == 0 ? bd0Var2.d : bd0Var2.e).h;
                do0 do0Var2 = (i == 0 ? bd0Var2.d : bd0Var2.e).i;
                do0 do0Var3 = od4Var.h;
                do0 do0Var4 = od4Var.i;
                boolean zContains = do0Var3.l.contains(do0Var);
                boolean zContains2 = do0Var4.l.contains(do0Var2);
                long j2 = od4Var.j();
                if (zContains && zContains2) {
                    long jB = ib3.b(do0Var3, j);
                    arrayList = arrayList2;
                    long jA = ib3.a(do0Var4, j);
                    long j3 = jB - j2;
                    int i4 = do0Var4.f;
                    i2 = i3;
                    if (j3 >= (-i4)) {
                        j3 += (long) i4;
                    }
                    long j4 = do0Var3.f;
                    long j5 = ((-jA) - j2) - j4;
                    if (j5 >= j4) {
                        j5 -= j4;
                    }
                    ad0 ad0Var = od4Var.b;
                    if (i == 0) {
                        f = ad0Var.c0;
                    } else if (i == 1) {
                        f = ad0Var.d0;
                    } else {
                        ad0Var.getClass();
                        f = -1.0f;
                    }
                    float f2 = f > 0.0f ? (long) ((j3 / (1.0f - f)) + (j5 / f)) : 0L;
                    jMax = (((long) do0Var3.f) + ((((long) ((f2 * f) + 0.5f)) + j2) + ((long) nm4.d(1.0f, f, f2, 0.5f)))) - ((long) do0Var4.f);
                } else {
                    arrayList = arrayList2;
                    i2 = i3;
                    jMax = zContains ? Math.max(ib3.b(do0Var3, do0Var3.f), ((long) do0Var3.f) + j2) : zContains2 ? Math.max(-ib3.a(do0Var4, do0Var4.f), ((long) (-do0Var4.f)) + j2) : (od4Var.j() + ((long) do0Var3.f)) - ((long) do0Var4.f);
                }
            } else {
                arrayList = arrayList2;
                jMax = j;
                i2 = i3;
            }
            jMax2 = Math.max(jMax2, jMax);
            i3 = i2 + 1;
            arrayList2 = arrayList;
            bd0Var2 = bd0Var;
            j = 0;
        }
        return (int) jMax2;
    }

    public void g(od4 od4Var, int i, ArrayList arrayList) {
        do0 do0Var = od4Var.h;
        do0 do0Var2 = od4Var.i;
        ArrayList arrayList2 = do0Var.k;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            zn0 zn0Var = (zn0) obj;
            if (zn0Var instanceof do0) {
                b((do0) zn0Var, i, arrayList, null);
            } else if (zn0Var instanceof od4) {
                b(((od4) zn0Var).h, i, arrayList, null);
            }
        }
        ArrayList arrayList3 = do0Var2.k;
        int size2 = arrayList3.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList3.get(i4);
            i4++;
            zn0 zn0Var2 = (zn0) obj2;
            if (zn0Var2 instanceof do0) {
                b((do0) zn0Var2, i, arrayList, null);
            } else if (zn0Var2 instanceof od4) {
                b(((od4) zn0Var2).i, i, arrayList, null);
            }
        }
        if (i == 1) {
            ArrayList arrayList4 = ((x84) od4Var).k.k;
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj3 = arrayList4.get(i2);
                i2++;
                zn0 zn0Var3 = (zn0) obj3;
                if (zn0Var3 instanceof do0) {
                    b((do0) zn0Var3, i, arrayList, null);
                }
            }
        }
    }

    public void h() {
        q70 q70Var = VolumeApp.b;
        q70 q70Var2 = VolumeApp.b;
        if (q70Var2 == null || !q70Var2.K() || this.a) {
            return;
        }
        SharedPreferences sharedPreferences = ((StyleCreatorActivity) this.d).getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences.getClass();
        if (sharedPreferences.getBoolean("is_premium_cached", false)) {
            ((Handler) this.g).removeCallbacksAndMessages(null);
            this.b = false;
            this.h = null;
            return;
        }
        this.a = true;
        h6 h6Var = new h6((String) this.c, new LinkedHashSet(), null, new LinkedHashMap(), new Bundle(), new HashSet(), new HashSet(), new LinkedHashMap(), null);
        gj2 gj2Var = new gj2(this);
        bj2.d.getClass();
        vi4.a.getClass();
        ku1 ku1Var = zo0.c;
        t71 t71Var = (t71) ((b80) ((vi4) ku1Var.getValue())).r2.get();
        b80 b80Var = ((b80) ((vi4) ku1Var.getValue())).c;
        rh2 rh2Var = rh2.j;
        Boolean bool = Boolean.FALSE;
        t71Var.a((q81) new wi2((rd2) new ma0(b80Var, h6Var, h6Var, rh2Var, bool, bool).i.get(), gj2Var, null));
    }

    public void i(int i, int i2, int i3, int i4, ad0 ad0Var) {
        ps psVar = (ps) this.h;
        psVar.a = i;
        psVar.b = i3;
        psVar.c = i2;
        psVar.d = i4;
        ((oc0) this.g).b(ad0Var, psVar);
        ad0Var.K(psVar.e);
        ad0Var.H(psVar.f);
        ad0Var.E = psVar.h;
        int i5 = psVar.g;
        ad0Var.Z = i5;
        ad0Var.E = i5 > 0;
    }

    public void j() {
        ls lsVar;
        co0 co0Var = this;
        ArrayList arrayList = ((bd0) co0Var.c).p0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            ad0 ad0Var = (ad0) arrayList.get(i);
            if (!ad0Var.a) {
                int[] iArr = ad0Var.o0;
                int i3 = iArr[0];
                int i4 = iArr[1];
                int i5 = ad0Var.r;
                int i6 = ad0Var.s;
                boolean z = i3 == 2 || (i3 == 3 && i5 == 1);
                boolean z2 = i4 == 2 || (i4 == 3 && i6 == 1);
                dp0 dp0Var = ad0Var.d.e;
                boolean z3 = dp0Var.j;
                dp0 dp0Var2 = ad0Var.e.e;
                boolean z4 = dp0Var2.j;
                boolean z5 = z;
                if (z3 && z4) {
                    co0Var.i(1, dp0Var.g, 1, dp0Var2.g, ad0Var);
                    ad0Var.a = true;
                } else if (z3 && z2) {
                    i(1, dp0Var.g, 2, dp0Var2.g, ad0Var);
                    x84 x84Var = ad0Var.e;
                    if (i4 == 3) {
                        x84Var.e.m = ad0Var.i();
                    } else {
                        x84Var.e.d(ad0Var.i());
                        ad0Var.a = true;
                    }
                } else if (z4 && z5) {
                    i(2, dp0Var.g, 1, dp0Var2.g, ad0Var);
                    yf1 yf1Var = ad0Var.d;
                    if (i3 == 3) {
                        yf1Var.e.m = ad0Var.o();
                    } else {
                        yf1Var.e.d(ad0Var.o());
                        ad0Var.a = true;
                    }
                }
                if (ad0Var.a && (lsVar = ad0Var.e.l) != null) {
                    lsVar.d(ad0Var.Z);
                }
                co0Var = this;
            }
            i = i2;
        }
    }

    public void k(lb3 lb3Var) throws Exception {
        zu0 zu0Var = (zu0) this.d;
        lb3Var.getClass();
        rb3 rb3VarR = lb3Var.R("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (rb3VarR.N()) {
                if (rb3VarR.getLong(0) == 0) {
                    z = true;
                }
            }
            rj2.k(rb3VarR, null);
            zu0Var.a(lb3Var);
            if (!z) {
                v83 v83VarW = zu0Var.w(lb3Var);
                if (!v83VarW.a) {
                    m23.m(v83VarW.b, "Pre-packaged database has an invalid schema: ");
                    return;
                }
            }
            sg0.v(lb3Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            sg0.v(lb3Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((String) zu0Var.b) + "')");
            zu0Var.s(lb3Var);
            Iterator it = ((List) this.e).iterator();
            while (it.hasNext()) {
                ((q83) it.next()).getClass();
                if (lb3Var instanceof uu3) {
                    ((uu3) lb3Var).a.getClass();
                }
            }
        } finally {
        }
    }

    public void l(lb3 lb3Var, int i, int i2) throws Exception {
        zu0 zu0Var = (zu0) this.d;
        lb3Var.getClass();
        il0 il0Var = (il0) this.c;
        List<q92> listM = jg0.m(il0Var.d, i, i2);
        if (listM != null) {
            zu0Var.v(lb3Var);
            for (q92 q92Var : listM) {
                q92Var.getClass();
                if (!(lb3Var instanceof uu3)) {
                    throw new hg2("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
                }
                q92Var.a(((uu3) lb3Var).a);
            }
            v83 v83VarW = zu0Var.w(lb3Var);
            if (!v83VarW.a) {
                m23.m(v83VarW.b, "Migration didn't properly handle: ");
                return;
            }
            zu0Var.u(lb3Var);
            sg0.v(lb3Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            sg0.v(lb3Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((String) zu0Var.b) + "')");
            return;
        }
        if (jg0.r(il0Var, i, i2)) {
            throw new IllegalStateException(("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
        }
        if (il0Var.s) {
            rb3 rb3VarR = lb3Var.R("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                mx1 mx1VarI = ei4.i();
                while (rb3VarR.N()) {
                    String strC = rb3VarR.C(0);
                    if (!is3.K(strC, "sqlite_", false) && !strC.equals("android_metadata")) {
                        mx1VarI.add(new gm2(strC, Boolean.valueOf(um1.d(rb3VarR.C(1), "view"))));
                    }
                }
                mx1 mx1VarF = ei4.f(mx1VarI);
                rj2.k(rb3VarR, null);
                ListIterator listIterator = mx1VarF.listIterator(0);
                while (true) {
                    ff1 ff1Var = (ff1) listIterator;
                    if (!ff1Var.hasNext()) {
                        break;
                    }
                    gm2 gm2Var = (gm2) ff1Var.next();
                    String str = (String) gm2Var.a;
                    if (((Boolean) gm2Var.b).booleanValue()) {
                        sg0.v(lb3Var, "DROP VIEW IF EXISTS `" + str + '`');
                    } else {
                        sg0.v(lb3Var, "DROP TABLE IF EXISTS `" + str + '`');
                    }
                }
            } finally {
            }
        } else {
            zu0Var.c(lb3Var);
        }
        Iterator it = ((List) this.e).iterator();
        while (it.hasNext()) {
            ((q83) it.next()).getClass();
            if (lb3Var instanceof uu3) {
                ((uu3) lb3Var).a.getClass();
            }
        }
        zu0Var.a(lb3Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m(defpackage.lb3 r11) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.co0.m(lb3):void");
    }
}
