package defpackage;

import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi3Expanded;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class aj2 implements q81 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ aj2(int i, MainActivity mainActivity, String str) {
        this.c = str;
        this.d = mainActivity;
        this.b = i;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        u90 u90Var;
        y44 y44Var;
        u90 u90Var2;
        y44 y44Var2;
        int i;
        int i2 = this.a;
        y44 y44Var3 = y44.a;
        Object obj2 = this.d;
        int i3 = this.b;
        Object obj3 = this.c;
        switch (i2) {
            case 0:
                String str = (String) obj3;
                MainActivity mainActivity = (MainActivity) obj2;
                vo2 vo2Var = (vo2) obj;
                vo2Var.getClass();
                if (vo2Var instanceof PanelOneUi3Expanded) {
                    if (um1.d(str, mainActivity.getString(R.string.key_one_ui_3_panel_shortcut_left))) {
                        ((PanelOneUi3Expanded) vo2Var).setCustomShortcutLeft(i3);
                    } else if (um1.d(str, mainActivity.getString(R.string.key_one_ui_3_panel_shortcut_right))) {
                        ((PanelOneUi3Expanded) vo2Var).setCustomShortcutRight(i3);
                    }
                }
                break;
            default:
                x13 x13Var = (x13) obj3;
                dc2 dc2Var = (dc2) obj2;
                u90 u90Var3 = (u90) obj;
                if (x13Var.e == i3 && um1.d(dc2Var, x13Var.f) && (u90Var3 instanceof ca0)) {
                    long[] jArr = dc2Var.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i4 = 0;
                        while (true) {
                            long j = jArr[i4];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i5 = 8;
                                int i6 = 8 - ((~(i4 - length)) >>> 31);
                                int i7 = 0;
                                while (i7 < i6) {
                                    if ((255 & j) < 128) {
                                        int i8 = (i4 << 3) + i7;
                                        Object obj4 = dc2Var.b[i8];
                                        boolean z = dc2Var.c[i8] != i3;
                                        if (z) {
                                            i = i5;
                                            ca0 ca0Var = (ca0) u90Var3;
                                            u90Var2 = u90Var3;
                                            lc2 lc2Var = ca0Var.g;
                                            jg0.t(lc2Var, obj4, x13Var);
                                            y44Var2 = y44Var3;
                                            if (obj4 instanceof ho0) {
                                                ho0 ho0Var = (ho0) obj4;
                                                if (!lc2Var.c(ho0Var)) {
                                                    jg0.u(ca0Var.j, ho0Var);
                                                }
                                                lc2 lc2Var2 = x13Var.g;
                                                if (lc2Var2 != null) {
                                                    lc2Var2.j(obj4);
                                                }
                                            }
                                        } else {
                                            u90Var2 = u90Var3;
                                            y44Var2 = y44Var3;
                                            i = i5;
                                        }
                                        if (z) {
                                            dc2Var.e(i8);
                                        }
                                    } else {
                                        u90Var2 = u90Var3;
                                        y44Var2 = y44Var3;
                                        i = i5;
                                    }
                                    j >>= i;
                                    i7++;
                                    i5 = i;
                                    u90Var3 = u90Var2;
                                    y44Var3 = y44Var2;
                                }
                                u90Var = u90Var3;
                                y44Var = y44Var3;
                                if (i6 != i5) {
                                }
                            } else {
                                u90Var = u90Var3;
                                y44Var = y44Var3;
                            }
                            if (i4 != length) {
                                i4++;
                                u90Var3 = u90Var;
                                y44Var3 = y44Var;
                            }
                        }
                    }
                }
                break;
        }
        return y44Var3;
    }

    public /* synthetic */ aj2(x13 x13Var, int i, dc2 dc2Var) {
        this.c = x13Var;
        this.b = i;
        this.d = dc2Var;
    }
}
