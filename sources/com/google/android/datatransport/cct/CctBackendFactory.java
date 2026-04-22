package com.google.android.datatransport.cct;

import android.content.Context;
import defpackage.bg0;
import defpackage.bo;
import defpackage.o00;
import defpackage.s24;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class CctBackendFactory {
    public s24 create(bg0 bg0Var) {
        Context context = ((bo) bg0Var).a;
        bo boVar = (bo) bg0Var;
        return new o00(context, boVar.b, boVar.c);
    }
}
