package com.google.crypto.tink.internal;

import defpackage.jq1;
import defpackage.xp1;
import java.io.IOException;
import java.io.StringReader;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final JsonParser$JsonElementTypeAdapter a = new JsonParser$JsonElementTypeAdapter(0);

    public static boolean a(String str) {
        int length = str.length();
        int i = 0;
        while (i != length) {
            char cCharAt = str.charAt(i);
            int i2 = i + 1;
            if (!Character.isSurrogate(cCharAt)) {
                i = i2;
            } else {
                if (Character.isLowSurrogate(cCharAt) || i2 == length || !Character.isLowSurrogate(str.charAt(i2))) {
                    return false;
                }
                i += 2;
            }
        }
        return true;
    }

    public static xp1 b(String str) throws IOException {
        try {
            jq1 jq1Var = new jq1(new StringReader(str));
            jq1Var.o = 2;
            return a.b(jq1Var);
        } catch (NumberFormatException e) {
            throw new IOException(e);
        }
    }
}
