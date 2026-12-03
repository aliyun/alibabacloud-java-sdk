// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class DeleteCustomResourceRequest extends TeaModel {
    /**
     * <p>The ID of the custom resource task to delete.</p>
     * 
     * <strong>example:</strong>
     * <p>cr-***</p>
     */
    @NameInMap("CustomResourceId")
    public String customResourceId;

    /**
     * <p>The business type to which the custom resource belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>enterprise</p>
     */
    @NameInMap("MainBizType")
    public String mainBizType;

    public static DeleteCustomResourceRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteCustomResourceRequest self = new DeleteCustomResourceRequest();
        return TeaModel.build(map, self);
    }

    public DeleteCustomResourceRequest setCustomResourceId(String customResourceId) {
        this.customResourceId = customResourceId;
        return this;
    }
    public String getCustomResourceId() {
        return this.customResourceId;
    }

    public DeleteCustomResourceRequest setMainBizType(String mainBizType) {
        this.mainBizType = mainBizType;
        return this;
    }
    public String getMainBizType() {
        return this.mainBizType;
    }

}
