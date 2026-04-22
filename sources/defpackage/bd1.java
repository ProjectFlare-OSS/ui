package defpackage;

import com.google.gson.a;
import com.google.gson.internal.Excluder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bd1 {
    public final Excluder a = Excluder.c;
    public final int b = 1;
    public final int c = 1;
    public final HashMap d = new HashMap();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final int g;
    public final int h;
    public final boolean i;
    public final l61 j;
    public final boolean k;
    public final int l;
    public final int m;
    public final ArrayDeque n;

    public bd1() {
        l61 l61Var = a.h;
        this.g = 2;
        this.h = 2;
        this.i = true;
        this.j = a.h;
        this.k = true;
        this.l = a.j;
        this.m = a.k;
        this.n = new ArrayDeque();
    }

    public final a a() {
        x34 x34VarA;
        x34 x34VarA2;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size + 3);
        arrayList3.addAll(arrayList);
        Collections.reverse(arrayList3);
        ArrayList arrayList4 = new ArrayList(arrayList2);
        Collections.reverse(arrayList4);
        arrayList3.addAll(arrayList4);
        boolean z = com.google.gson.internal.sql.a.a;
        int i = this.g;
        int i2 = this.h;
        if (i != 2 || i2 != 2) {
            x34 x34VarA3 = com.google.gson.internal.bind.a.b.a(i, i2);
            if (z) {
                x34VarA = com.google.gson.internal.sql.a.c.a(i, i2);
                x34VarA2 = com.google.gson.internal.sql.a.b.a(i, i2);
            } else {
                x34VarA = null;
                x34VarA2 = null;
            }
            arrayList3.add(x34VarA3);
            if (z) {
                arrayList3.add(x34VarA);
                arrayList3.add(x34VarA2);
            }
        }
        HashMap map = new HashMap(this.d);
        new ArrayList(arrayList);
        new ArrayList(arrayList2);
        return new a(this.a, this.c, map, this.i, this.j, this.k, this.b, arrayList3, this.l, this.m, new ArrayList(this.n));
    }
}
