package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j25 extends Fragment implements zv1 {
    public static final WeakHashMap b = new WeakHashMap();
    public final ve a = new ve();

    @Override // defpackage.zv1
    public final void a(String str, uv1 uv1Var) {
        this.a.A(str, uv1Var);
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.c).values().iterator();
        while (it.hasNext()) {
            ((uv1) it.next()).getClass();
        }
    }

    @Override // defpackage.zv1
    public final uv1 e(Class cls, String str) {
        return (uv1) cls.cast(((Map) this.a.c).get(str));
    }

    @Override // defpackage.zv1
    public final Activity f() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.c).values().iterator();
        while (it.hasNext()) {
            ((uv1) it.next()).c(i, i2, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.a.B(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ve veVar = this.a;
        veVar.b = 5;
        Iterator it = ((Map) veVar.c).values().iterator();
        while (it.hasNext()) {
            ((uv1) it.next()).getClass();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        ve veVar = this.a;
        veVar.b = 3;
        Iterator it = ((Map) veVar.c).values().iterator();
        while (it.hasNext()) {
            ((uv1) it.next()).e();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.a.C(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        ve veVar = this.a;
        veVar.b = 2;
        Iterator it = ((Map) veVar.c).values().iterator();
        while (it.hasNext()) {
            ((uv1) it.next()).g();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        ve veVar = this.a;
        veVar.b = 4;
        Iterator it = ((Map) veVar.c).values().iterator();
        while (it.hasNext()) {
            ((uv1) it.next()).h();
        }
    }
}
