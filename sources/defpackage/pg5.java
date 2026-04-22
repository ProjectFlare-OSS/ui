package defpackage;

import android.content.SharedPreferences;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pg5 {
    public long a;
    public Object b;
    public Serializable c;
    public Serializable d;
    public final /* synthetic */ lk5 e;

    public /* synthetic */ pg5(ug5 ug5Var, long j) {
        this.e = ug5Var;
        n95.g("health_monitor");
        n95.e(j > 0);
        this.b = "health_monitor:start";
        this.c = "health_monitor:count";
        this.d = "health_monitor:value";
        this.a = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(long r11, defpackage.oh5 r13) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg5.a(long, oh5):boolean");
    }

    public void b() {
        ug5 ug5Var = (ug5) this.e;
        ug5Var.p();
        ((ji5) ug5Var.b).k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = ug5Var.t().edit();
        editorEdit.remove((String) this.c);
        editorEdit.remove((String) this.d);
        editorEdit.putLong((String) this.b, jCurrentTimeMillis);
        editorEdit.apply();
    }

    public /* synthetic */ pg5(ut5 ut5Var) {
        this.e = ut5Var;
    }
}
