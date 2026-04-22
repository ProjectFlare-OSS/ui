package androidx.compose.ui.tooling;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.compose.ui.tooling.PreviewActivity;
import defpackage.bs3;
import defpackage.e91;
import defpackage.it1;
import defpackage.n80;
import defpackage.o80;
import defpackage.xw;
import defpackage.z80;
import java.lang.reflect.Constructor;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PreviewActivity extends n80 {
    public static final /* synthetic */ int v = 0;
    public final String u = "PreviewActivity";

    @Override // defpackage.n80, defpackage.m80, android.app.Activity
    public final void onCreate(Bundle bundle) {
        final String stringExtra;
        Class<?> cls;
        super.onCreate(bundle);
        int i = getApplicationInfo().flags & 2;
        String str = this.u;
        if (i == 0) {
            Log.d(str, "Application is not debuggable. Compose Preview not allowed.");
            finish();
            return;
        }
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("composable")) == null) {
            return;
        }
        Log.d(str, "PreviewActivity has composable ".concat(stringExtra));
        int i2 = 0;
        int iX = bs3.X(stringExtra, '.', 0, 6);
        final String strSubstring = iX == -1 ? stringExtra : stringExtra.substring(0, iX);
        int iX2 = bs3.X(stringExtra, '.', 0, 6);
        if (iX2 != -1) {
            stringExtra = stringExtra.substring(iX2 + 1, stringExtra.length());
        }
        String stringExtra2 = getIntent().getStringExtra("parameterProviderClassName");
        if (stringExtra2 == null) {
            Log.d(str, "Previewing '" + stringExtra + "' without a parameter provider.");
            o80.a(this, new z80(-840626948, true, new e91() { // from class: mw2
                @Override // defpackage.e91
                public final Object invoke(Object obj, Object obj2) throws Exception {
                    q90 q90Var = (q90) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    int i3 = PreviewActivity.v;
                    if (q90Var.G(iIntValue & 1, (iIntValue & 3) != 2)) {
                        sg0.H(strSubstring, stringExtra, q90Var, new Object[0]);
                    } else {
                        q90Var.J();
                    }
                    return y44.a;
                }
            }));
            return;
        }
        Log.d(str, "Previewing '" + stringExtra + "' with parameter provider: '" + stringExtra2 + '\'');
        try {
            cls = Class.forName(stringExtra2);
        } catch (ClassNotFoundException e) {
            Log.e("PreviewLogger", "Unable to find PreviewProvider '" + stringExtra2 + '\'', e);
            cls = null;
        }
        getIntent().getIntExtra("parameterProviderIndex", -1);
        if (cls == null) {
            final Object[] objArr = new Object[0];
            o80.a(this, new z80(-1901447514, true, new e91() { // from class: nw2
                @Override // defpackage.e91
                public final Object invoke(Object obj, Object obj2) throws Exception {
                    q90 q90Var = (q90) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    int i3 = PreviewActivity.v;
                    if (q90Var.G(iIntValue & 1, (iIntValue & 3) != 2)) {
                        sg0.H(strSubstring, stringExtra, q90Var, Arrays.copyOf(objArr, 0));
                    } else {
                        q90Var.J();
                    }
                    return y44.a;
                }
            }));
            return;
        }
        try {
            Constructor<?>[] constructors = cls.getConstructors();
            int length = constructors.length;
            Constructor<?> constructor = null;
            boolean z = false;
            while (true) {
                if (i2 < length) {
                    Constructor<?> constructor2 = constructors[i2];
                    if (constructor2.getParameterTypes().length == 0) {
                        if (z) {
                            break;
                        }
                        z = true;
                        constructor = constructor2;
                    }
                    i2++;
                } else if (!z) {
                }
            }
            constructor = null;
            if (constructor == null) {
                throw new IllegalArgumentException("PreviewParameterProvider constructor can not have parameters");
            }
            constructor.setAccessible(true);
            constructor.newInstance(null).getClass();
            throw new ClassCastException();
        } catch (it1 unused) {
            xw.p("Deploying Compose Previews with PreviewParameterProvider arguments requires adding a dependency to the kotlin-reflect library.\nConsider adding 'debugImplementation \"org.jetbrains.kotlin:kotlin-reflect:$kotlin_version\"' to the module's build.gradle.");
        }
    }
}
