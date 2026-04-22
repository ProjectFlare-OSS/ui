package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ew3 extends x40 {
    public final HashMap c;
    public final /* synthetic */ fw3 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ew3(fw3 fw3Var) {
        super(0);
        this.d = fw3Var;
        this.c = new HashMap();
    }

    @Override // defpackage.x40
    public final void d(de4 de4Var) {
        ArrayList arrayList = this.d.b;
        if ((de4Var.a.d() & 519) != 0) {
            this.c.remove(de4Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                iy2 iy2Var = (iy2) arrayList.get(size);
                int i = iy2Var.e;
                boolean z = i > 0;
                int i2 = i - 1;
                iy2Var.e = i2;
                if (z && i2 == 0) {
                    iy2Var.c();
                }
            }
        }
    }

    @Override // defpackage.x40
    public final void e(de4 de4Var) {
        ArrayList arrayList = this.d.b;
        if ((de4Var.a.d() & 519) != 0) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((iy2) arrayList.get(size)).e++;
            }
        }
    }

    @Override // defpackage.x40
    public final ue4 f(ue4 ue4Var, List list) {
        ArrayList arrayList = this.d.b;
        RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
        int i = 0;
        for (int size = list.size() - 1; size >= 0; size--) {
            de4 de4Var = (de4) list.get(size);
            Integer num = (Integer) this.c.get(de4Var);
            if (num != null) {
                int iIntValue = num.intValue();
                float fA = de4Var.a.a();
                if ((iIntValue & 1) != 0) {
                    rectF.left = fA;
                }
                if ((iIntValue & 2) != 0) {
                    rectF.top = fA;
                }
                if ((iIntValue & 4) != 0) {
                    rectF.right = fA;
                }
                if ((iIntValue & 8) != 0) {
                    rectF.bottom = fA;
                }
                i |= iIntValue;
            }
        }
        fl1 fl1VarB = fl1.b(ue4Var.a.f(519), ue4Var.a.f(64));
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            iy2 iy2Var = (iy2) arrayList.get(size2);
            fl1 fl1Var = iy2Var.d;
            ArrayList arrayList2 = iy2Var.a;
            for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
                s60 s60Var = (s60) arrayList2.get(size3);
                int i2 = s60Var.a;
                if ((i2 & i) != 0) {
                    hy2 hy2Var = s60Var.b;
                    if (!hy2Var.d) {
                        hy2Var.d = true;
                        l92 l92Var = hy2Var.i;
                        if (l92Var != null) {
                            ((View) l92Var.c).setVisibility(0);
                        }
                    }
                    if (i2 == 1) {
                        int i3 = fl1Var.a;
                        if (i3 > 0) {
                            s60Var.b(fl1VarB.a / i3);
                        }
                        s60Var.a(rectF.left);
                    } else if (i2 == 2) {
                        int i4 = fl1Var.b;
                        if (i4 > 0) {
                            s60Var.b(fl1VarB.b / i4);
                        }
                        s60Var.a(rectF.top);
                    } else if (i2 == 4) {
                        int i5 = fl1Var.c;
                        if (i5 > 0) {
                            s60Var.b(fl1VarB.c / i5);
                        }
                        s60Var.a(rectF.right);
                    } else if (i2 == 8) {
                        int i6 = fl1Var.d;
                        if (i6 > 0) {
                            s60Var.b(fl1VarB.d / i6);
                        }
                        s60Var.a(rectF.bottom);
                    }
                }
            }
        }
        return ue4Var;
    }

    @Override // defpackage.x40
    public final ps3 g(de4 de4Var, ps3 ps3Var) {
        if ((de4Var.a.d() & 519) != 0) {
            fl1 fl1Var = (fl1) ps3Var.c;
            fl1 fl1Var2 = (fl1) ps3Var.b;
            int i = fl1Var.a != fl1Var2.a ? 1 : 0;
            if (fl1Var.b != fl1Var2.b) {
                i |= 2;
            }
            if (fl1Var.c != fl1Var2.c) {
                i |= 4;
            }
            if (fl1Var.d != fl1Var2.d) {
                i |= 8;
            }
            this.c.put(de4Var, Integer.valueOf(i));
        }
        return ps3Var;
    }
}
