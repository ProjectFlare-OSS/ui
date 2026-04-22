package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import defpackage.du;
import defpackage.dz3;
import defpackage.m04;
import defpackage.v6;
import defpackage.ve;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageView extends ImageView {
    public final v6 a;
    public final ve b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m04.a(context);
        this.c = false;
        dz3.a(this, getContext());
        v6 v6Var = new v6(this);
        this.a = v6Var;
        v6Var.y(attributeSet, i);
        ve veVar = new ve(this);
        this.b = veVar;
        veVar.l(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        v6 v6Var = this.a;
        if (v6Var != null) {
            v6Var.a();
        }
        ve veVar = this.b;
        if (veVar != null) {
            veVar.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        v6 v6Var = this.a;
        if (v6Var != null) {
            return v6Var.u();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        v6 v6Var = this.a;
        if (v6Var != null) {
            return v6Var.v();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        du duVar;
        ve veVar = this.b;
        if (veVar == null || (duVar = (du) veVar.d) == null) {
            return null;
        }
        return (ColorStateList) duVar.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        du duVar;
        ve veVar = this.b;
        if (veVar == null || (duVar = (du) veVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) duVar.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.b.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        v6 v6Var = this.a;
        if (v6Var != null) {
            v6Var.A();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        v6 v6Var = this.a;
        if (v6Var != null) {
            v6Var.B(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        ve veVar = this.b;
        if (veVar != null) {
            veVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        ve veVar = this.b;
        if (veVar != null && drawable != null && !this.c) {
            veVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (veVar != null) {
            veVar.a();
            if (this.c) {
                return;
            }
            ImageView imageView = (ImageView) veVar.c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(veVar.b);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        ve veVar = this.b;
        if (veVar != null) {
            veVar.t(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        ve veVar = this.b;
        if (veVar != null) {
            veVar.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        v6 v6Var = this.a;
        if (v6Var != null) {
            v6Var.G(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        v6 v6Var = this.a;
        if (v6Var != null) {
            v6Var.H(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        ve veVar = this.b;
        if (veVar != null) {
            if (((du) veVar.d) == null) {
                veVar.d = new du();
            }
            du duVar = (du) veVar.d;
            duVar.c = colorStateList;
            duVar.b = true;
            veVar.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        ve veVar = this.b;
        if (veVar != null) {
            if (((du) veVar.d) == null) {
                veVar.d = new du();
            }
            du duVar = (du) veVar.d;
            duVar.d = mode;
            duVar.a = true;
            veVar.a();
        }
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppCompatImageView(Context context) {
        this(context, null);
    }
}
