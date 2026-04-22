package com.tombayley.volumepanel.app.model.stylecreator.gson.deserializer;

import android.graphics.Color;
import defpackage.ei4;
import defpackage.lq1;
import defpackage.pp1;
import defpackage.wp1;
import defpackage.xp1;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ColorArrayJsonAdapter implements wp1, lq1 {
    @Override // defpackage.wp1
    public final Object a(xp1 xp1Var) {
        String strS;
        xp1Var.getClass();
        ArrayList arrayList = xp1Var.k().a;
        int[] iArr = new int[arrayList.size()];
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            xp1 xp1Var2 = (xp1) obj;
            iArr[i] = (xp1Var2 == null || (strS = xp1Var2.s()) == null) ? 0 : Color.parseColor(strS);
            i = i3;
        }
        return iArr;
    }

    @Override // defpackage.lq1
    public final xp1 b(Object obj) {
        int[] iArr = (int[]) obj;
        pp1 pp1Var = new pp1();
        if (iArr != null && iArr.length != 0) {
            for (int i : iArr) {
                pp1Var.u(String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1)));
            }
        }
        return pp1Var;
    }
}
