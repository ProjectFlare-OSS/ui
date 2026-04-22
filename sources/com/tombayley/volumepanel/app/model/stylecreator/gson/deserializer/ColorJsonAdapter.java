package com.tombayley.volumepanel.app.model.stylecreator.gson.deserializer;

import android.graphics.Color;
import defpackage.iq1;
import defpackage.lq1;
import defpackage.wp1;
import defpackage.xp1;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ColorJsonAdapter implements wp1, lq1 {
    @Override // defpackage.wp1
    public final Object a(xp1 xp1Var) {
        String strS;
        return Integer.valueOf((xp1Var == null || (strS = xp1Var.s()) == null) ? 0 : Color.parseColor(strS));
    }

    @Override // defpackage.lq1
    public final xp1 b(Object obj) {
        Integer num = (Integer) obj;
        return new iq1(num != null ? String.format("#%08X", Arrays.copyOf(new Object[]{num}, 1)) : String.format("#%08X", Arrays.copyOf(new Object[]{0}, 1)));
    }
}
