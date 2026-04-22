package defpackage;

import android.util.Log;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rp implements k71 {
    public final ArrayList a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public String i;
    public int j;
    public CharSequence k;
    public int l;
    public CharSequence m;
    public ArrayList n;
    public ArrayList o;
    public boolean p;
    public final m71 q;
    public boolean r;
    public int s;

    public rp(m71 m71Var) {
        m71Var.E();
        y61 y61Var = m71Var.t;
        if (y61Var != null) {
            y61Var.g.getClassLoader();
        }
        this.a = new ArrayList();
        this.h = true;
        this.p = false;
        this.s = -1;
        this.q = m71Var;
    }

    @Override // defpackage.k71
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (m71.H(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        m71 m71Var = this.q;
        if (m71Var.d == null) {
            m71Var.d = new ArrayList();
        }
        m71Var.d.add(this);
        return true;
    }

    public final void b(z71 z71Var) {
        this.a.add(z71Var);
        z71Var.d = this.b;
        z71Var.e = this.c;
        z71Var.f = this.d;
        z71Var.g = this.e;
    }

    public final void c(int i) {
        if (this.g) {
            if (m71.H(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                z71 z71Var = (z71) arrayList.get(i2);
                w61 w61Var = z71Var.b;
                if (w61Var != null) {
                    w61Var.q += i;
                    if (m71.H(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + z71Var.b + " to " + z71Var.b.q);
                    }
                }
            }
        }
    }

    public final int d(boolean z) {
        if (this.r) {
            xw.p("commit already called");
            return 0;
        }
        if (m71.H(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new e02());
            g("  ", printWriter, true);
            printWriter.close();
        }
        this.r = true;
        boolean z2 = this.g;
        m71 m71Var = this.q;
        if (z2) {
            this.s = m71Var.i.getAndIncrement();
        } else {
            this.s = -1;
        }
        m71Var.w(this, z);
        return this.s;
    }

    public final void e() {
        if (this.g) {
            xw.p("This transaction is already being added to the back stack");
        } else {
            this.h = false;
        }
    }

    public final void f(int i, w61 w61Var, String str, int i2) {
        String str2 = w61Var.L;
        if (str2 != null) {
            y71.c(w61Var, str2);
        }
        Class<?> cls = w61Var.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = w61Var.x;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(w61Var);
                sb.append(": was ");
                xw.p(pk4.q(sb, w61Var.x, " now ", str));
                return;
            }
            w61Var.x = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + w61Var + " with tag " + str + " to container view with no id");
            }
            int i3 = w61Var.v;
            if (i3 != 0 && i3 != i) {
                StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                sb2.append(w61Var);
                int i4 = w61Var.v;
                sb2.append(": was ");
                sb2.append(i4);
                sb2.append(" now ");
                sb2.append(i);
                throw new IllegalStateException(sb2.toString());
            }
            w61Var.v = i;
            w61Var.w = i;
        }
        b(new z71(i2, w61Var));
        w61Var.r = this.q;
    }

    public final void g(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.i);
            printWriter.print(" mIndex=");
            printWriter.print(this.s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.r);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.b != 0 || this.c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.j != 0 || this.k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.k);
            }
            if (this.l != 0 || this.m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.m);
            }
        }
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            z71 z71Var = (z71) arrayList.get(i);
            switch (z71Var.a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + z71Var.a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(z71Var.b);
            if (z) {
                if (z71Var.d != 0 || z71Var.e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(z71Var.d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(z71Var.e));
                }
                if (z71Var.f != 0 || z71Var.g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(z71Var.f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(z71Var.g));
                }
            }
        }
    }

    public final void h(w61 w61Var) {
        m71 m71Var = w61Var.r;
        if (m71Var == null || m71Var == this.q) {
            b(new z71(4, w61Var));
        } else {
            y2.e(w61Var, "Cannot hide Fragment attached to a different FragmentManager. Fragment ");
        }
    }

    public final void i(w61 w61Var) {
        m71 m71Var = w61Var.r;
        if (m71Var == null || m71Var == this.q) {
            b(new z71(3, w61Var));
        } else {
            y2.e(w61Var, "Cannot remove Fragment attached to a different FragmentManager. Fragment ");
        }
    }

    public final void j(w61 w61Var, sv1 sv1Var) {
        m71 m71Var = w61Var.r;
        m71 m71Var2 = this.q;
        if (m71Var != m71Var2) {
            zz0.p(m71Var2, "Cannot setMaxLifecycle for Fragment not attached to FragmentManager ");
            return;
        }
        if (sv1Var == sv1.b && w61Var.a > -1) {
            m23.r(sv1Var, " after the Fragment has been created", "Cannot set maximum Lifecycle to ");
            return;
        }
        if (sv1Var == sv1.a) {
            m23.r(sv1Var, ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.", "Cannot set maximum Lifecycle to ");
            return;
        }
        z71 z71Var = new z71();
        z71Var.a = 10;
        z71Var.b = w61Var;
        z71Var.c = false;
        z71Var.h = w61Var.M;
        z71Var.i = sv1Var;
        b(z71Var);
    }

    public final void k(w61 w61Var) {
        m71 m71Var = w61Var.r;
        if (m71Var == null || m71Var == this.q) {
            b(new z71(8, w61Var));
        } else {
            y2.e(w61Var, "Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment ");
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.s >= 0) {
            sb.append(" #");
            sb.append(this.s);
        }
        if (this.i != null) {
            sb.append(" ");
            sb.append(this.i);
        }
        sb.append("}");
        return sb.toString();
    }
}
