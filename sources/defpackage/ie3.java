package defpackage;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ie3 extends c33 {
    public t90 a;
    public final ViewPager2 b;
    public final jb4 c;
    public final LinearLayoutManager d;
    public int e;
    public int f;
    public final he3 g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public ie3(ViewPager2 viewPager2) {
        this.b = viewPager2;
        jb4 jb4Var = viewPager2.j;
        this.c = jb4Var;
        this.d = (LinearLayoutManager) jb4Var.getLayoutManager();
        this.g = new he3();
        d();
    }

    @Override // defpackage.c33
    public final void a(int i) {
        t90 t90Var;
        t90 t90Var2;
        int i2 = this.e;
        if (!(i2 == 1 && this.f == 1) && i == 1) {
            this.e = 1;
            int i3 = this.i;
            if (i3 != -1) {
                this.h = i3;
                this.i = -1;
            } else if (this.h == -1) {
                this.h = this.d.a1();
            }
            c(1);
            return;
        }
        if ((i2 == 1 || i2 == 4) && i == 2) {
            if (this.k) {
                c(2);
                this.j = true;
                return;
            }
            return;
        }
        he3 he3Var = this.g;
        if ((i2 == 1 || i2 == 4) && i == 0) {
            e();
            if (!this.k) {
                int i4 = he3Var.a;
                if (i4 != -1 && (t90Var2 = this.a) != null) {
                    t90Var2.b(i4, 0.0f, 0);
                }
            } else if (he3Var.c == 0) {
                int i5 = this.h;
                int i6 = he3Var.a;
                if (i5 != i6 && (t90Var = this.a) != null) {
                    t90Var.c(i6);
                }
            }
            c(0);
            d();
        }
        if (this.e == 2 && i == 0 && this.l) {
            e();
            if (he3Var.c == 0) {
                int i7 = this.i;
                int i8 = he3Var.a;
                if (i7 != i8) {
                    if (i8 == -1) {
                        i8 = 0;
                    }
                    t90 t90Var3 = this.a;
                    if (t90Var3 != null) {
                        t90Var3.c(i8);
                    }
                }
                c(0);
                d();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    @Override // defpackage.c33
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(androidx.recyclerview.widget.RecyclerView r6, int r7, int r8) {
        /*
            r5 = this;
            r6 = 1
            r5.k = r6
            r5.e()
            boolean r0 = r5.j
            r1 = -1
            he3 r2 = r5.g
            r3 = 0
            if (r0 == 0) goto L42
            r5.j = r3
            if (r8 > 0) goto L2a
            if (r8 != 0) goto L32
            if (r7 >= 0) goto L18
            r7 = r6
            goto L19
        L18:
            r7 = r3
        L19:
            androidx.viewpager2.widget.ViewPager2 r8 = r5.b
            fb4 r8 = r8.g
            androidx.recyclerview.widget.RecyclerView r8 = r8.b
            int r8 = r8.getLayoutDirection()
            if (r8 != r6) goto L27
            r8 = r6
            goto L28
        L27:
            r8 = r3
        L28:
            if (r7 != r8) goto L32
        L2a:
            int r7 = r2.c
            if (r7 == 0) goto L32
            int r7 = r2.a
            int r7 = r7 + r6
            goto L34
        L32:
            int r7 = r2.a
        L34:
            r5.i = r7
            int r8 = r5.h
            if (r8 == r7) goto L52
            t90 r8 = r5.a
            if (r8 == 0) goto L52
            r8.c(r7)
            goto L52
        L42:
            int r7 = r5.e
            if (r7 != 0) goto L52
            int r7 = r2.a
            if (r7 != r1) goto L4b
            r7 = r3
        L4b:
            t90 r8 = r5.a
            if (r8 == 0) goto L52
            r8.c(r7)
        L52:
            int r7 = r2.a
            if (r7 != r1) goto L57
            r7 = r3
        L57:
            float r8 = r2.b
            int r0 = r2.c
            t90 r4 = r5.a
            if (r4 == 0) goto L62
            r4.b(r7, r8, r0)
        L62:
            int r7 = r2.a
            int r8 = r5.i
            if (r7 == r8) goto L6a
            if (r8 != r1) goto L78
        L6a:
            int r7 = r2.c
            if (r7 != 0) goto L78
            int r7 = r5.f
            if (r7 == r6) goto L78
            r5.c(r3)
            r5.d()
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie3.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    public final void c(int i) {
        if ((this.e == 3 && this.f == 0) || this.f == i) {
            return;
        }
        this.f = i;
        t90 t90Var = this.a;
        if (t90Var != null) {
            t90Var.a(i);
        }
    }

    public final void d() {
        this.e = 0;
        this.f = 0;
        he3 he3Var = this.g;
        he3Var.a = -1;
        he3Var.b = 0.0f;
        he3Var.c = 0;
        this.h = -1;
        this.i = -1;
        this.j = false;
        this.k = false;
        this.l = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e() {
        /*
            Method dump skipped, instruction units count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie3.e():void");
    }
}
