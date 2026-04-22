package defpackage;

import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cb4 extends r23 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cb4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.r23
    public final void a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) obj;
                viewPager2.e = true;
                viewPager2.l.l = true;
                break;
            default:
                ((k24) obj).c();
                break;
        }
    }

    @Override // defpackage.r23
    public final void b() {
        a();
    }

    @Override // defpackage.r23
    public final void c(int i, int i2, Object obj) {
        a();
    }

    @Override // defpackage.r23
    public final void d(int i, int i2) {
        a();
    }

    @Override // defpackage.r23
    public final void e(int i, int i2) {
        a();
    }

    @Override // defpackage.r23
    public final void f(int i, int i2) {
        a();
    }
}
