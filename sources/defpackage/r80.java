package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class r80 extends Dialog implements bw1, qc3 {
    public dw1 a;
    public final l92 b;
    public final aw3 c;
    public final aw3 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r80(Context context, int i) {
        super(context, i);
        context.getClass();
        this.b = new l92(new pc3(this, new b7(11, this)));
        final int i2 = 0;
        this.c = new aw3(new o81(this) { // from class: q80
            public final /* synthetic */ r80 b;

            {
                this.b = this;
            }

            @Override // defpackage.o81
            public final Object invoke() {
                int i3 = i2;
                r80 r80Var = this.b;
                switch (i3) {
                    case 0:
                        hp0 hp0Var = new hp0();
                        r80Var.b().b().c.e(hp0Var);
                        return hp0Var;
                    default:
                        return new ii2(new d5(14, r80Var));
                }
            }
        });
        final int i3 = 1;
        this.d = new aw3(new o81(this) { // from class: q80
            public final /* synthetic */ r80 b;

            {
                this.b = this;
            }

            @Override // defpackage.o81
            public final Object invoke() {
                int i32 = i3;
                r80 r80Var = this.b;
                switch (i32) {
                    case 0:
                        hp0 hp0Var = new hp0();
                        r80Var.b().b().c.e(hp0Var);
                        return hp0Var;
                    default:
                        return new ii2(new d5(14, r80Var));
                }
            }
        });
    }

    public static void a(r80 r80Var) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        c();
        super.addContentView(view, layoutParams);
    }

    public final ii2 b() {
        return (ii2) this.d.getValue();
    }

    public final void c() {
        Window window = getWindow();
        window.getClass();
        View decorView = window.getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        Window window2 = getWindow();
        window2.getClass();
        View decorView2 = window2.getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        window3.getClass();
        View decorView3 = window3.getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        Window window4 = getWindow();
        window4.getClass();
        View decorView4 = window4.getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    @Override // defpackage.bw1
    public final tv1 getLifecycle() {
        dw1 dw1Var = this.a;
        if (dw1Var != null) {
            return dw1Var;
        }
        dw1 dw1Var2 = new dw1(this);
        this.a = dw1Var2;
        return dw1Var2;
    }

    @Override // defpackage.qc3
    public final oc3 getSavedStateRegistry() {
        return (oc3) this.b.c;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        ((hp0) this.c.getValue()).a();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            ii2 ii2VarB = b();
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            ii2VarB.d(onBackInvokedDispatcher);
        }
        this.b.t(bundle);
        dw1 dw1Var = this.a;
        if (dw1Var == null) {
            dw1Var = new dw1(this);
            this.a = dw1Var;
        }
        dw1Var.e(rv1.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        bundleOnSaveInstanceState.getClass();
        this.b.u(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        dw1 dw1Var = this.a;
        if (dw1Var == null) {
            dw1Var = new dw1(this);
            this.a = dw1Var;
        }
        dw1Var.e(rv1.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        dw1 dw1Var = this.a;
        if (dw1Var == null) {
            dw1Var = new dw1(this);
            this.a = dw1Var;
        }
        dw1Var.e(rv1.ON_DESTROY);
        this.a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        view.getClass();
        c();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        c();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        c();
        super.setContentView(view, layoutParams);
    }
}
