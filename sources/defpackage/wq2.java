package defpackage;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wq2 extends sw0 {
    public final int e;
    public EditText f;
    public final vv g;

    public wq2(rw0 rw0Var, int i) {
        super(rw0Var);
        this.e = R.drawable.design_password_eye;
        this.g = new vv(24, this);
        if (i != 0) {
            this.e = i;
        }
    }

    @Override // defpackage.sw0
    public final void b() {
        p();
    }

    @Override // defpackage.sw0
    public final int c() {
        return R.string.password_toggle_content_description;
    }

    @Override // defpackage.sw0
    public final int d() {
        return this.e;
    }

    @Override // defpackage.sw0
    public final View.OnClickListener f() {
        return this.g;
    }

    @Override // defpackage.sw0
    public final boolean j() {
        return true;
    }

    @Override // defpackage.sw0
    public final boolean k() {
        EditText editText = this.f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // defpackage.sw0
    public final void l(EditText editText) {
        this.f = editText;
        p();
    }

    @Override // defpackage.sw0
    public final void q() {
        EditText editText = this.f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // defpackage.sw0
    public final void r() {
        EditText editText = this.f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
