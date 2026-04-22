package com.google.firebase;

import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.a11;
import defpackage.b80;
import defpackage.c80;
import defpackage.jd0;
import defpackage.jt1;
import defpackage.ke1;
import defpackage.kz2;
import defpackage.le1;
import defpackage.me1;
import defpackage.no;
import defpackage.t83;
import defpackage.up;
import defpackage.wm0;
import defpackage.xl0;
import defpackage.yn0;
import defpackage.zl0;
import defpackage.zz0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        String str;
        ArrayList arrayList = new ArrayList();
        b80 b80VarB = c80.b(wm0.class);
        b80VarB.a(new yn0(2, 0, no.class));
        int i = 3;
        b80VarB.f = new jd0(i);
        arrayList.add(b80VarB.b());
        kz2 kz2Var = new kz2(up.class, Executor.class);
        b80 b80Var = new b80(zl0.class, new Class[]{le1.class, me1.class});
        b80Var.a(yn0.b(Context.class));
        b80Var.a(yn0.b(a11.class));
        b80Var.a(new yn0(2, 0, ke1.class));
        b80Var.a(new yn0(1, 1, wm0.class));
        b80Var.a(new yn0(kz2Var, 1, 0));
        b80Var.f = new xl0(kz2Var, 0);
        arrayList.add(b80Var.b());
        arrayList.add(t83.i("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(t83.i("fire-core", "22.0.1"));
        arrayList.add(t83.i("device-name", a(Build.PRODUCT)));
        arrayList.add(t83.i("device-model", a(Build.DEVICE)));
        arrayList.add(t83.i("device-brand", a(Build.BRAND)));
        arrayList.add(t83.m("android-target-sdk", new zz0(1)));
        arrayList.add(t83.m("android-min-sdk", new zz0(2)));
        arrayList.add(t83.m("android-platform", new zz0(i)));
        arrayList.add(t83.m("android-installer", new zz0(4)));
        try {
            jt1.b.getClass();
            str = "2.2.20";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(t83.i("kotlin", str));
        }
        return arrayList;
    }
}
