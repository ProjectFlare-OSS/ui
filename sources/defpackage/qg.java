package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qg extends Drawable.ConstantState {
    public final /* synthetic */ int a = 0;
    public final Object b;

    public qg(zu zuVar) {
        this.b = zuVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public boolean canApplyTheme() {
        switch (this.a) {
            case 0:
                return ((Drawable.ConstantState) this.b).canApplyTheme();
            default:
                return super.canApplyTheme();
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        switch (this.a) {
            case 0:
                return ((Drawable.ConstantState) this.b).getChangingConfigurations();
            default:
                return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        switch (this.a) {
            case 0:
                rg rgVar = new rg(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.b).newDrawable(resources);
                rgVar.a = drawableNewDrawable;
                drawableNewDrawable.setCallback(rgVar.f);
                return rgVar;
            default:
                return super.newDrawable(resources);
        }
    }

    public qg(Drawable.ConstantState constantState) {
        this.b = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                rg rgVar = new rg(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) obj).newDrawable();
                rgVar.a = drawableNewDrawable;
                drawableNewDrawable.setCallback(rgVar.f);
                return rgVar;
            default:
                return (zu) obj;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        switch (this.a) {
            case 0:
                rg rgVar = new rg(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.b).newDrawable(resources, theme);
                rgVar.a = drawableNewDrawable;
                drawableNewDrawable.setCallback(rgVar.f);
                return rgVar;
            default:
                return super.newDrawable(resources, theme);
        }
    }
}
