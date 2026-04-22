package com.google.gson.internal.bind;

import defpackage.ql0;
import defpackage.x34;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final ql0 b = new ql0(Date.class);
    public final Class a;

    public a(Class cls) {
        this.a = cls;
    }

    public final x34 a(int i, int i2) {
        DefaultDateTypeAdapter defaultDateTypeAdapter = new DefaultDateTypeAdapter(this, i, i2);
        x34 x34Var = b.a;
        return new TypeAdapters$29(this.a, defaultDateTypeAdapter);
    }

    public abstract Date b(Date date);
}
