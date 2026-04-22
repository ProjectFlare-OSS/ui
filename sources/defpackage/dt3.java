package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dt3 extends c33 {
    public int a = -1;
    public final /* synthetic */ ft3 b;

    public dt3(ft3 ft3Var) {
        this.b = ft3Var;
    }

    @Override // defpackage.c33
    public final void b(final RecyclerView recyclerView, int i, final int i2) {
        final ft3 ft3Var = this.b;
        LinearLayoutManager linearLayoutManager = ft3Var.X;
        if (linearLayoutManager == null) {
            um1.w("layoutManager");
            throw null;
        }
        final int iG = linearLayoutManager.G();
        LinearLayoutManager linearLayoutManager2 = ft3Var.X;
        if (linearLayoutManager2 == null) {
            um1.w("layoutManager");
            throw null;
        }
        final int iQ = linearLayoutManager2.Q();
        LinearLayoutManager linearLayoutManager3 = ft3Var.X;
        if (linearLayoutManager3 == null) {
            um1.w("layoutManager");
            throw null;
        }
        final int iA1 = linearLayoutManager3.a1();
        if (this.a == iA1) {
            return;
        }
        this.a = iA1;
        recyclerView.post(new Runnable() { // from class: ct3
            @Override // java.lang.Runnable
            public final void run() {
                bt3 bt3Var;
                int iIndexOf;
                bt3 bt3Var2;
                int iIndexOf2;
                int i3;
                boolean z = i2 >= 0;
                ft3 ft3Var2 = ft3Var;
                LinkedList linkedList = ft3Var2.b0;
                jt3 jt3Var = ft3Var2.a0;
                LinearLayoutManager linearLayoutManager4 = ft3Var2.X;
                if (linearLayoutManager4 == null) {
                    um1.w("layoutManager");
                    throw null;
                }
                int iG2 = linearLayoutManager4.G();
                LinearLayoutManager linearLayoutManager5 = ft3Var2.X;
                if (linearLayoutManager5 == null) {
                    um1.w("layoutManager");
                    throw null;
                }
                int iQ2 = linearLayoutManager5.Q();
                LinearLayoutManager linearLayoutManager6 = ft3Var2.X;
                if (linearLayoutManager6 == null) {
                    um1.w("layoutManager");
                    throw null;
                }
                int iA12 = linearLayoutManager6.a1();
                int i4 = iA12 - ((iA12 - 3) % 8);
                int i5 = i4 + 8;
                int i6 = ((i5 - i4) / 2) + i4;
                bt3 bt3Var3 = (bt3) l50.P(linkedList);
                bt3 bt3Var4 = (bt3) l50.V(linkedList);
                LinkedList linkedList2 = jt3Var.d;
                ay1 ay1Var = bt3Var3 != null ? bt3Var3.b : null;
                linkedList2.getClass();
                int iIndexOf3 = linkedList2.indexOf(ay1Var);
                LinkedList linkedList3 = jt3Var.d;
                ay1 ay1Var2 = bt3Var4 != null ? bt3Var4.b : null;
                linkedList3.getClass();
                int iIndexOf4 = linkedList3.indexOf(ay1Var2);
                boolean z2 = (z || iIndexOf3 != -1) && !(z && iIndexOf4 == -1) && (linkedList.size() == 1 || (!z ? iIndexOf3 <= iA12 : iIndexOf4 >= iA12 + iG2));
                if (iIndexOf3 != -1) {
                    i4 = iIndexOf3 - 8;
                }
                if (iIndexOf4 != -1) {
                    i5 = iIndexOf4 + 8;
                }
                bt3 bt3Var5 = (bt3) ft3Var2.c0.poll();
                if (z) {
                    boolean z3 = i5 == iIndexOf3 || i5 == iIndexOf4;
                    if (i5 < iQ2 && i5 >= 3 && !z3 && ft3Var2.Z) {
                        if (bt3Var5 == null) {
                            bt3Var = (bt3) l50.P(linkedList);
                            if (bt3Var != null) {
                            }
                        } else {
                            linkedList.add(bt3Var5);
                            bt3Var = bt3Var5;
                        }
                        pd2 pd2Var = bt3Var.a;
                        ay1 ay1Var3 = bt3Var.b;
                        ay1 ay1Var4 = new ay1(6, null, null, null, pd2Var, 14);
                        if (ay1Var3 == null) {
                            if (bt3Var5 == null) {
                                linkedList.add(linkedList.poll());
                            }
                            bt3Var.b = ay1Var4;
                            jt3Var.d.add(i5, ay1Var4);
                            jt3Var.f(i5);
                            String str = pd2Var.c;
                        } else if (z2 && ft3Var2.Z && (iIndexOf = jt3Var.d.indexOf(ay1Var3)) != i5 && iA12 != i6 && iIndexOf < iA12 && (iIndexOf < iA12 || iIndexOf > iA12 + iG2)) {
                            if (bt3Var5 == null) {
                                linkedList.add(linkedList.poll());
                            }
                            jt3Var.d.remove(ay1Var3);
                            bt3Var.b = ay1Var4;
                            jt3Var.d.add(i5, ay1Var4);
                            String str2 = pd2Var.c;
                            jt3Var.g(iIndexOf, i5);
                        }
                    }
                } else {
                    boolean z4 = i4 == iIndexOf3 || i4 == iIndexOf4;
                    if (i4 >= 3 && i4 < iQ2 && !z4) {
                        if (bt3Var5 == null) {
                            bt3Var2 = (bt3) l50.V(linkedList);
                            if (bt3Var2 != null) {
                            }
                        } else {
                            linkedList.add(0, bt3Var5);
                            bt3Var2 = bt3Var5;
                        }
                        pd2 pd2Var2 = bt3Var2.a;
                        ay1 ay1Var5 = bt3Var2.b;
                        ay1 ay1Var6 = new ay1(6, null, null, null, pd2Var2, 14);
                        if (ay1Var5 == null) {
                            if (bt3Var5 == null) {
                                linkedList.remove(bt3Var2);
                                linkedList.add(0, bt3Var2);
                            }
                            if (ft3Var2.Z) {
                                bt3Var2.b = ay1Var6;
                                jt3Var.d.add(i4, ay1Var6);
                                jt3Var.f(i4);
                                String str3 = pd2Var2.c;
                            }
                        } else if (z2 && ft3Var2.Z && (iIndexOf2 = jt3Var.d.indexOf(ay1Var5)) != i4 && iA12 != i6 && iIndexOf2 > (i3 = iG2 + iA12) && (iIndexOf2 < iA12 || iIndexOf2 > i3)) {
                            if (bt3Var5 == null) {
                                linkedList.remove(bt3Var2);
                                linkedList.add(0, bt3Var2);
                            }
                            jt3Var.d.remove(ay1Var5);
                            bt3Var2.b = ay1Var6;
                            jt3Var.d.add(i4, ay1Var6);
                            String str4 = pd2Var2.c;
                            jt3Var.g(iIndexOf2, i4);
                        }
                    }
                }
                if (ft3Var2.c0().q || ft3Var2.c0().r) {
                    return;
                }
                int i7 = iG;
                int i8 = iA1;
                if (i7 + i8 < iQ - 5 || i8 < 0) {
                    return;
                }
                LinkedList linkedList4 = jt3Var.d;
                linkedList4.add(linkedList4.size(), new ay1(3, null, null, null, null, 30));
                jt3Var.f(jt3Var.d.size() - 1);
                ws3 ws3VarC0 = ft3Var2.c0();
                Context context = recyclerView.getContext();
                context.getClass();
                ws3VarC0.s++;
                ws3VarC0.j(context);
            }
        });
    }
}
