package defpackage;

import android.os.Handler;
import android.widget.FrameLayout;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class km0 implements yv1 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public km0(aw1 aw1Var) {
        this.a = 4;
        this.b = aw1Var;
        x30 x30Var = x30.c;
        Class<?> cls = aw1Var.getClass();
        v30 v30Var = (v30) x30Var.a.get(cls);
        this.c = v30Var == null ? x30Var.a(cls, null) : v30Var;
    }

    @Override // defpackage.yv1
    public final void d(bw1 bw1Var, rv1 rv1Var) {
        int i = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                im0 im0Var = (im0) obj;
                switch (jm0.a[rv1Var.ordinal()]) {
                    case 1:
                        im0Var.getClass();
                        break;
                    case 2:
                        im0Var.c(bw1Var);
                        break;
                    case 3:
                        im0Var.e(bw1Var);
                        break;
                    case 4:
                        im0Var.getClass();
                        break;
                    case 5:
                        im0Var.b(bw1Var);
                        break;
                    case 6:
                        im0Var.getClass();
                        break;
                    case 7:
                        xw.l("ON_ANY must not been send by anybody");
                        break;
                    default:
                        ki4.a();
                        break;
                }
                yv1 yv1Var = (yv1) obj2;
                if (yv1Var != null) {
                    yv1Var.d(bw1Var, rv1Var);
                }
                break;
            case 1:
                a81 a81Var = (a81) obj;
                v71 v71Var = (v71) obj2;
                if (!v71Var.e.M()) {
                    bw1Var.getLifecycle().b(this);
                    if (((FrameLayout) a81Var.a).isAttachedToWindow()) {
                        v71Var.w(a81Var);
                    }
                    break;
                }
                break;
            case 2:
                if (rv1Var == rv1.ON_DESTROY) {
                    ((Handler) obj).removeCallbacks((cd) obj2);
                    bw1Var.getLifecycle().b(this);
                }
                break;
            case 3:
                if (rv1Var == rv1.ON_START) {
                    ((tv1) obj).b(this);
                    ((oc3) obj2).d();
                }
                break;
            default:
                HashMap map = ((v30) obj2).a;
                v30.a((List) map.get(rv1Var), bw1Var, rv1Var, obj);
                v30.a((List) map.get(rv1.ON_ANY), bw1Var, rv1Var, obj);
                break;
        }
    }

    public km0(im0 im0Var, yv1 yv1Var) {
        this.a = 0;
        im0Var.getClass();
        this.b = im0Var;
        this.c = yv1Var;
    }

    public /* synthetic */ km0(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public km0(v71 v71Var, a81 a81Var) {
        this.a = 1;
        this.c = v71Var;
        this.b = a81Var;
    }
}
