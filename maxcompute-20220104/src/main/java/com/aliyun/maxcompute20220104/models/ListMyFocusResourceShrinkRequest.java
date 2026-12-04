// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListMyFocusResourceShrinkRequest extends TeaModel {
    /**
     * <p>Filters the results by the specified resource types. If this parameter is omitted, all watched resources of the current caller are queried.</p>
     */
    @NameInMap("resTypes")
    public String resTypesShrink;

    public static ListMyFocusResourceShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListMyFocusResourceShrinkRequest self = new ListMyFocusResourceShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListMyFocusResourceShrinkRequest setResTypesShrink(String resTypesShrink) {
        this.resTypesShrink = resTypesShrink;
        return this;
    }
    public String getResTypesShrink() {
        return this.resTypesShrink;
    }

}
