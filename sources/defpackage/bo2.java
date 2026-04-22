package defpackage;

import android.media.session.MediaController;
import android.util.Log;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.app.ui.TransparentActivity;
import com.tombayley.volumepanel.service.MyAccessibilityService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bo2 implements b44 {
    public int a;
    public boolean b = true;
    public int c;
    public final /* synthetic */ eo2 d;

    public bo2(eo2 eo2Var) {
        this.d = eo2Var;
    }

    public final void a(int i, o44 o44Var) {
        eo2 eo2Var = this.d;
        MyAccessibilityService myAccessibilityService = eo2Var.b;
        o44Var.getClass();
        if (this.b) {
            myAccessibilityService.getClass();
            myAccessibilityService.d = o44Var;
            int iCeil = (int) Math.ceil((i / 100.0f) * this.a);
            int iOrdinal = o44Var.ordinal();
            int i2 = 4;
            if (iOrdinal == 4) {
                try {
                    eo2Var.e.c(iCeil);
                } catch (IllegalArgumentException e) {
                    Log.e("VolumeStyles", "", e);
                    FirebaseCrashlytics.getInstance().recordException(e);
                } catch (SecurityException unused) {
                    eo2Var.e(null);
                    int i3 = TransparentActivity.A;
                    nl1.O(eo2Var.a);
                }
            } else if (iOrdinal != 6) {
                int iOrdinal2 = o44Var.ordinal();
                if (iOrdinal2 == 0) {
                    i2 = 3;
                    nm0 nm0Var = pp0.a;
                    mk5.T(cb1.a, am0.c, new ao2(eo2Var, i2, iCeil, null), 2);
                } else {
                    if (iOrdinal2 == 1) {
                        i2 = 2;
                    } else if (iOrdinal2 == 2) {
                        i2 = 5;
                    } else if (iOrdinal2 != 3) {
                        if (iOrdinal2 == 5) {
                            i2 = 1;
                        } else if (iOrdinal2 == 7) {
                            i2 = 0;
                        } else if (iOrdinal2 != 8) {
                            FirebaseCrashlytics.getInstance().recordException(nm4.h("This should never happen", "VolumeStyles", ""));
                            i2 = 3;
                        } else {
                            i2 = 6;
                        }
                    }
                    nm0 nm0Var2 = pp0.a;
                    mk5.T(cb1.a, am0.c, new ao2(eo2Var, i2, iCeil, null), 2);
                }
            } else {
                m00 m00Var = eo2Var.g;
                MediaController mediaController = (MediaController) m00Var.g;
                if (mediaController != null) {
                    mediaController.setVolumeTo(iCeil, 0);
                }
                m00Var.c();
            }
            if (this.c != iCeil) {
                myAccessibilityService.d();
            }
            this.c = iCeil;
        }
    }

    public final void b(o44 o44Var) {
        int iO;
        o44Var.getClass();
        int i = 1;
        this.b = true;
        eo2 eo2Var = this.d;
        eo2Var.v.removeCallbacks(eo2Var.w);
        int i2 = 0;
        eo2Var.u = false;
        if (!as4.C(o44Var, eo2Var.a)) {
            this.b = false;
        }
        int iOrdinal = o44Var.ordinal();
        if (iOrdinal == 4) {
            zp zpVar = eo2Var.j;
            zpVar.d.post(new la(zpVar, i2, i, null));
            iO = eo2Var.e.c;
        } else if (iOrdinal != 6) {
            iO = eo2Var.f.c(as4.y(o44Var));
        } else {
            iO = eo2Var.g.o();
        }
        this.a = iO;
    }

    public final void c(o44 o44Var) {
        o44Var.getClass();
        o44 o44Var2 = o44.e;
        eo2 eo2Var = this.d;
        if (o44Var == o44Var2) {
            zp zpVar = eo2Var.j;
            zpVar.d.post(new xp(zpVar, 1));
        }
        eo2Var.h();
    }
}
