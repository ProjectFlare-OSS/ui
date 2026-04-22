package defpackage;

import android.content.Context;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nv1 implements gr {
    public boolean a;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;

    public nv1(Context context) {
        this.b = context;
        this.c = context.getString(R.string.notices_title);
        this.d = context.getString(R.string.notices_close);
        this.e = context.getString(R.string.notices_default_style);
        this.a = true;
    }

    @Override // defpackage.gr
    public void a(pb0 pb0Var) {
        ((qb1) this.f).n.post(new t91(12, this, pb0Var, false));
    }

    public ov1 b() {
        Context context = (Context) this.b;
        jg2 jg2Var = (jg2) this.f;
        if (jg2Var == null) {
            xw.p("Notices have to be provided, see setNotices");
            return null;
        }
        String str = (String) this.e;
        try {
            o14 o14Var = new o14(context);
            o14Var.d = jg2Var;
            o14Var.e = str;
            return new ov1(context, o14Var.n(), (String) this.c, (String) this.d, this.a);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    public void c(pb0 pb0Var) {
        xz4 xz4Var = (xz4) ((qb1) this.f).j.get((oh) this.c);
        if (xz4Var != null) {
            xz4Var.m(pb0Var);
        }
    }

    public nv1(Context context, ye2 ye2Var, ps3 ps3Var) {
        this.b = context;
        this.c = ye2Var;
        this.d = ps3Var;
        this.e = new r25(this, true);
        this.f = new r25(this, false);
    }

    public nv1(qb1 qb1Var, gh ghVar, oh ohVar) {
        this.f = qb1Var;
        this.d = null;
        this.e = null;
        this.a = false;
        this.b = ghVar;
        this.c = ohVar;
    }
}
