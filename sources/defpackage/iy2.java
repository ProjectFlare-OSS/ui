package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class iy2 {
    public final ArrayList a = new ArrayList();
    public final fw3 b;
    public fl1 c;
    public fl1 d;
    public int e;
    public boolean f;

    public iy2(fw3 fw3Var, ArrayList arrayList) {
        fl1 fl1Var = fl1.e;
        this.c = fl1Var;
        this.d = fl1Var;
        a(arrayList, false);
        a(arrayList, true);
        ArrayList arrayList2 = fw3Var.b;
        if (!arrayList2.contains(this)) {
            arrayList2.add(this);
            fl1 fl1Var2 = fw3Var.c;
            fl1 fl1Var3 = fw3Var.d;
            this.c = fl1Var2;
            this.d = fl1Var3;
            c();
            b(fw3Var.e);
        }
        this.b = fw3Var;
    }

    public final void a(List list, boolean z) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            s60 s60Var = (s60) list.get(i);
            s60Var.getClass();
            if (true == z) {
                iy2 iy2Var = s60Var.e;
                if (iy2Var != null) {
                    throw new IllegalStateException(s60Var + " is already controlled by " + iy2Var);
                }
                s60Var.e = this;
                this.a.add(s60Var);
            }
        }
    }

    public final void b(int i) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            s60 s60Var = (s60) arrayList.get(size);
            if (!s60Var.g) {
                ColorDrawable colorDrawable = s60Var.f;
                if (s60Var.h != i) {
                    s60Var.h = i;
                    colorDrawable.setColor(i);
                    hy2 hy2Var = s60Var.b;
                    hy2Var.e = colorDrawable;
                    l92 l92Var = hy2Var.i;
                    if (l92Var != null) {
                        ((View) l92Var.c).setBackground(colorDrawable);
                    }
                }
            }
        }
    }

    public final void c() {
        int i;
        fl1 fl1VarC;
        ArrayList arrayList = this.a;
        fl1 fl1Var = fl1.e;
        fl1 fl1VarA = fl1Var;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            s60 s60Var = (s60) arrayList.get(size);
            fl1 fl1Var2 = this.c;
            fl1 fl1Var3 = this.d;
            s60Var.c = fl1Var2;
            hy2 hy2Var = s60Var.b;
            s60Var.d = fl1Var3;
            if (!hy2Var.c.equals(fl1VarA)) {
                hy2Var.c = fl1VarA;
                l92 l92Var = hy2Var.i;
                if (l92Var != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) l92Var.b;
                    layoutParams.leftMargin = fl1VarA.a;
                    layoutParams.topMargin = fl1VarA.b;
                    layoutParams.rightMargin = fl1VarA.c;
                    layoutParams.bottomMargin = fl1VarA.d;
                    ((View) l92Var.c).setLayoutParams(layoutParams);
                }
            }
            int i2 = s60Var.a;
            if (i2 == 1) {
                i = s60Var.c.a;
                int i3 = s60Var.d.a;
                if (hy2Var.a != i3) {
                    hy2Var.a = i3;
                    l92 l92Var2 = hy2Var.i;
                    if (l92Var2 != null) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) l92Var2.b;
                        layoutParams2.width = i3;
                        ((View) l92Var2.c).setLayoutParams(layoutParams2);
                    }
                }
                fl1VarC = fl1.c(i, 0, 0, 0);
            } else if (i2 == 2) {
                i = s60Var.c.b;
                int i4 = s60Var.d.b;
                if (hy2Var.b != i4) {
                    hy2Var.b = i4;
                    l92 l92Var3 = hy2Var.i;
                    if (l92Var3 != null) {
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) l92Var3.b;
                        layoutParams3.height = i4;
                        ((View) l92Var3.c).setLayoutParams(layoutParams3);
                    }
                }
                fl1VarC = fl1.c(0, i, 0, 0);
            } else if (i2 == 4) {
                i = s60Var.c.c;
                int i5 = s60Var.d.c;
                if (hy2Var.a != i5) {
                    hy2Var.a = i5;
                    l92 l92Var4 = hy2Var.i;
                    if (l92Var4 != null) {
                        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) l92Var4.b;
                        layoutParams4.width = i5;
                        ((View) l92Var4.c).setLayoutParams(layoutParams4);
                    }
                }
                fl1VarC = fl1.c(0, 0, i, 0);
            } else if (i2 != 8) {
                fl1VarC = fl1Var;
                i = 0;
            } else {
                i = s60Var.c.d;
                int i6 = s60Var.d.d;
                if (hy2Var.b != i6) {
                    hy2Var.b = i6;
                    l92 l92Var5 = hy2Var.i;
                    if (l92Var5 != null) {
                        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) l92Var5.b;
                        layoutParams5.height = i6;
                        ((View) l92Var5.c).setLayoutParams(layoutParams5);
                    }
                }
                fl1VarC = fl1.c(0, 0, 0, i);
            }
            boolean z = i > 0;
            if (hy2Var.d != z) {
                hy2Var.d = z;
                l92 l92Var6 = hy2Var.i;
                if (l92Var6 != null) {
                    ((View) l92Var6.c).setVisibility(z ? 0 : 4);
                }
            }
            float f = 0.0f;
            s60Var.a(i > 0 ? 1.0f : 0.0f);
            if (i > 0) {
                f = 1.0f;
            }
            s60Var.b(f);
            fl1VarA = fl1.a(fl1VarA, fl1VarC);
        }
    }
}
