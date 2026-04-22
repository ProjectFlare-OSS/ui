package defpackage;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class re4 {
    public static final ue4 b;
    public final ue4 a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 34 ? new ie4() : i >= 31 ? new he4() : i >= 30 ? new ge4() : i >= 29 ? new fe4() : new ee4()).b().a.a().a.b().a.c();
    }

    public re4(ue4 ue4Var) {
        this.a = ue4Var;
    }

    public ue4 a() {
        return this.a;
    }

    public ue4 b() {
        return this.a;
    }

    public ue4 c() {
        return this.a;
    }

    public void d(View view) {
    }

    public qp0 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof re4)) {
            return false;
        }
        re4 re4Var = (re4) obj;
        return o() == re4Var.o() && n() == re4Var.n() && Objects.equals(k(), re4Var.k()) && Objects.equals(i(), re4Var.i()) && Objects.equals(e(), re4Var.e());
    }

    public fl1 f(int i) {
        return fl1.e;
    }

    public fl1 g(int i) {
        if ((i & 8) == 0) {
            return fl1.e;
        }
        xw.l("Unable to query the maximum insets for IME");
        return null;
    }

    public fl1 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public fl1 i() {
        return fl1.e;
    }

    public fl1 j() {
        return k();
    }

    public fl1 k() {
        return fl1.e;
    }

    public fl1 l() {
        return k();
    }

    public ue4 m(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean n() {
        return false;
    }

    public boolean o() {
        return false;
    }

    public boolean p(int i) {
        return true;
    }

    public void q(fl1[] fl1VarArr) {
    }

    public void r(ue4 ue4Var) {
    }

    public void s(fl1 fl1Var) {
    }

    public void t(int i) {
    }
}
