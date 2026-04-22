package defpackage;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w91 implements Runnable {
    public static final ThreadLocal e = new ThreadLocal();
    public static final w41 f = new w41(13);
    public long b;
    public long c;
    public final ArrayList a = new ArrayList();
    public final ArrayList d = new ArrayList();

    public static o33 c(RecyclerView recyclerView, int i, long j) {
        int iT = recyclerView.f.t();
        for (int i2 = 0; i2 < iT; i2++) {
            o33 o33VarN = RecyclerView.N(recyclerView.f.s(i2));
            if (o33VarN.c == i && !o33VarN.h()) {
                return null;
            }
        }
        f33 f33Var = recyclerView.c;
        if (j == Long.MAX_VALUE) {
            try {
                if (m14.a()) {
                    Trace.beginSection("RV Prefetch forced - needed next frame");
                }
            } catch (Throwable th) {
                recyclerView.W(false);
                Trace.endSection();
                throw th;
            }
        }
        recyclerView.V();
        o33 o33VarL = f33Var.l(i, j);
        if (o33VarL != null) {
            if (!o33VarL.g() || o33VarL.h()) {
                f33Var.a(o33VarL, false);
            } else {
                f33Var.i(o33VarL.a);
            }
        }
        recyclerView.W(false);
        Trace.endSection();
        return o33VarL;
    }

    public final void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.t) {
            if (RecyclerView.D0 && !this.a.contains(recyclerView)) {
                xw.p("attempting to post unregistered view!");
                return;
            } else if (this.b == 0) {
                this.b = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        y40 y40Var = recyclerView.h0;
        y40Var.b = i;
        y40Var.c = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    /* JADX WARN: Type inference failed for: r11v6 */
    public final void b(long j) {
        v91 v91Var;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        v91 v91Var2;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            y40 y40Var = recyclerView3.h0;
            if (windowVisibility == 0) {
                y40Var.b(recyclerView3, false);
                i += y40Var.d;
            }
        }
        ArrayList arrayList2 = this.d;
        arrayList2.ensureCapacity(i);
        int i3 = 0;
        int i4 = 0;
        while (i3 < size) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList.get(i3);
            if (recyclerView4.getWindowVisibility() == 0) {
                y40 y40Var2 = recyclerView4.h0;
                int iAbs = Math.abs(y40Var2.c) + Math.abs(y40Var2.b);
                for (?? r11 = z; r11 < y40Var2.d * 2; r11 += 2) {
                    if (i4 >= arrayList2.size()) {
                        v91Var2 = new v91();
                        arrayList2.add(v91Var2);
                    } else {
                        v91Var2 = (v91) arrayList2.get(i4);
                    }
                    int[] iArr = (int[]) y40Var2.e;
                    int i5 = iArr[r11 + 1];
                    if (i5 <= iAbs) {
                        z = true;
                    }
                    v91Var2.a = z;
                    v91Var2.b = iAbs;
                    v91Var2.c = i5;
                    v91Var2.d = recyclerView4;
                    v91Var2.e = iArr[r11];
                    i4++;
                    z = false;
                }
            }
            i3++;
            z = false;
        }
        Collections.sort(arrayList2, f);
        for (int i6 = 0; i6 < arrayList2.size() && (recyclerView = (v91Var = (v91) arrayList2.get(i6)).d) != null; i6++) {
            o33 o33VarC = c(recyclerView, v91Var.e, v91Var.a ? Long.MAX_VALUE : j);
            if (o33VarC != null && o33VarC.b != null && o33VarC.g() && !o33VarC.h() && (recyclerView2 = (RecyclerView) o33VarC.b.get()) != null) {
                if (recyclerView2.E && recyclerView2.f.t() != 0) {
                    f33 f33Var = recyclerView2.c;
                    v23 v23Var = recyclerView2.N;
                    if (v23Var != null) {
                        v23Var.e();
                    }
                    a aVar = recyclerView2.n;
                    if (aVar != null) {
                        aVar.x0(f33Var);
                        recyclerView2.n.y0(f33Var);
                    }
                    ((ArrayList) f33Var.d).clear();
                    f33Var.g();
                }
                y40 y40Var3 = recyclerView2.h0;
                y40Var3.b(recyclerView2, true);
                if (y40Var3.d != 0) {
                    try {
                        Trace.beginSection(j == Long.MAX_VALUE ? "RV Nested Prefetch" : "RV Nested Prefetch forced - needed next frame");
                        k33 k33Var = recyclerView2.i0;
                        p23 p23Var = recyclerView2.m;
                        k33Var.d = 1;
                        k33Var.e = p23Var.a();
                        k33Var.g = false;
                        k33Var.h = false;
                        k33Var.i = false;
                        for (int i7 = 0; i7 < y40Var3.d * 2; i7 += 2) {
                            c(recyclerView2, ((int[]) y40Var3.e)[i7], j);
                        }
                    } finally {
                        Trace.endSection();
                    }
                }
            }
            v91Var.a = false;
            v91Var.b = 0;
            v91Var.c = 0;
            v91Var.d = null;
            v91Var.e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.a;
        try {
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long jMax = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.c);
                }
            }
        } finally {
            this.b = 0L;
            Trace.endSection();
        }
    }
}
