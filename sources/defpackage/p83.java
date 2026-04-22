package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p83 {
    public final u30 a;
    public final Context b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;
    public Executor f;
    public Executor g;
    public fv0 h;
    public boolean i;
    public final r83 j;
    public final long k;
    public final s42 l;
    public final LinkedHashSet m;
    public final LinkedHashSet n;
    public final ArrayList o;
    public boolean p;
    public boolean q;
    public final boolean r;

    public p83(Context context, Class cls, String str) {
        context.getClass();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.j = r83.a;
        this.k = -1L;
        this.l = new s42(17);
        this.m = new LinkedHashSet();
        this.n = new LinkedHashSet();
        this.o = new ArrayList();
        this.p = true;
        this.r = true;
        this.a = x33.a(cls);
        this.b = context;
        this.c = str;
    }

    public final void a(q92... q92VarArr) {
        for (q92 q92Var : q92VarArr) {
            Integer numValueOf = Integer.valueOf(q92Var.a);
            LinkedHashSet linkedHashSet = this.n;
            linkedHashSet.add(numValueOf);
            linkedHashSet.add(Integer.valueOf(q92Var.b));
        }
        q92[] q92VarArr2 = (q92[]) Arrays.copyOf(q92VarArr, q92VarArr.length);
        s42 s42Var = this.l;
        s42Var.getClass();
        for (q92 q92Var2 : q92VarArr2) {
            s42Var.b(q92Var2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:162:0x03da, code lost:
    
        defpackage.xw.l("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x03e1, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.s83 b() {
        /*
            Method dump skipped, instruction units count: 1516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p83.b():s83");
    }
}
