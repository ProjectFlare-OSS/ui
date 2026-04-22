package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kv {
    public final /* synthetic */ int a;
    public int b;
    public boolean c;
    public Object d;
    public Object e;

    public kv(int i) {
        this.a = i;
        switch (i) {
            case 4:
                ju3 ju3VarA = rj2.a();
                nm0 nm0Var = pp0.a;
                this.d = wx4.e(z34.J(ju3VarA, am0.c.X(1, null)));
                this.b = -1;
                break;
        }
    }

    public void a(int i) {
        switch (this.a) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.e;
                WeakReference weakReference = bottomSheetBehavior.X;
                if (weakReference != null && weakReference.get() != null) {
                    this.b = i;
                    if (!this.c) {
                        ((View) bottomSheetBehavior.X.get()).postOnAnimation((cd) this.d);
                        this.c = true;
                    }
                    break;
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.e;
                WeakReference weakReference2 = sideSheetBehavior.p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.b = i;
                    if (!this.c) {
                        ((View) sideSheetBehavior.p.get()).postOnAnimation((f62) this.d);
                        this.c = true;
                    }
                    break;
                }
                break;
        }
    }

    public kv(kv kvVar, fz0[] fz0VarArr, boolean z, int i) {
        this.a = 5;
        this.e = kvVar;
        this.d = fz0VarArr;
        boolean z2 = false;
        if (fz0VarArr != null && z) {
            z2 = true;
        }
        this.c = z2;
        this.b = i;
    }

    public kv(SideSheetBehavior sideSheetBehavior) {
        this.a = 2;
        this.e = sideSheetBehavior;
        this.d = new f62(22, this);
    }

    public kv(BottomSheetBehavior bottomSheetBehavior) {
        this.a = 0;
        this.e = bottomSheetBehavior;
        this.d = new cd(3, this);
    }

    public kv(Context context, zc zcVar) {
        this.a = 1;
        this.d = zcVar;
        this.b = 0;
        this.e = new GestureDetector(context, new hk1(this));
    }
}
