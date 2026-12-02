// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20261130.models;

import com.aliyun.tea.*;

public class TestFirstAPIRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpTenantId")
    public Long opTenantId;

    /**
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    public static TestFirstAPIRequest build(java.util.Map<String, ?> map) throws Exception {
        TestFirstAPIRequest self = new TestFirstAPIRequest();
        return TeaModel.build(map, self);
    }

    public TestFirstAPIRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public TestFirstAPIRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

}
