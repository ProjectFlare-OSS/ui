package defpackage;

import android.view.View;
import android.view.translation.ViewTranslationCallback;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class od implements ViewTranslationCallback {
    public static final od a = new od();

    public final boolean onClearTranslation(View view) {
        o81 o81Var;
        view.getClass();
        de contentCaptureManager$ui = ((ed) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.f = be.a;
        ul1 ul1VarH = contentCaptureManager$ui.h();
        Object[] objArr = ul1VarH.c;
        long[] jArr = ul1VarH.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        lc2 lc2Var = ((qf3) objArr[(i << 3) + i3]).a.d.a;
                        Object objG = lc2Var.g(sf3.z);
                        if (objG == null) {
                            objG = null;
                        }
                        if (objG != null) {
                            Object objG2 = lc2Var.g(jf3.m);
                            a3 a3Var = (a3) (objG2 != null ? objG2 : null);
                            if (a3Var != null && (o81Var = (o81) a3Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onHideTranslation(View view) {
        q81 q81Var;
        view.getClass();
        de contentCaptureManager$ui = ((ed) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.f = be.a;
        ul1 ul1VarH = contentCaptureManager$ui.h();
        Object[] objArr = ul1VarH.c;
        long[] jArr = ul1VarH.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        lc2 lc2Var = ((qf3) objArr[(i << 3) + i3]).a.d.a;
                        Object objG = lc2Var.g(sf3.z);
                        if (objG == null) {
                            objG = null;
                        }
                        if (um1.d(objG, Boolean.TRUE)) {
                            Object objG2 = lc2Var.g(jf3.l);
                            a3 a3Var = (a3) (objG2 != null ? objG2 : null);
                            if (a3Var != null && (q81Var = (q81) a3Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onShowTranslation(View view) {
        q81 q81Var;
        view.getClass();
        de contentCaptureManager$ui = ((ed) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.f = be.b;
        ul1 ul1VarH = contentCaptureManager$ui.h();
        Object[] objArr = ul1VarH.c;
        long[] jArr = ul1VarH.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        lc2 lc2Var = ((qf3) objArr[(i << 3) + i3]).a.d.a;
                        Object objG = lc2Var.g(sf3.z);
                        if (objG == null) {
                            objG = null;
                        }
                        if (um1.d(objG, Boolean.FALSE)) {
                            Object objG2 = lc2Var.g(jf3.l);
                            a3 a3Var = (a3) (objG2 != null ? objG2 : null);
                            if (a3Var != null && (q81Var = (q81) a3Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }
}
