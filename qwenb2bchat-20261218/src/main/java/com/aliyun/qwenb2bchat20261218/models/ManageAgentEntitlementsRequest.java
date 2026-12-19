// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261218.models;

import com.aliyun.tea.*;

public class ManageAgentEntitlementsRequest extends TeaModel {
    /**
     * <p>权益操作。QUERY 查询，UPGRADE 升级，DOWNGRADE 降级。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>QUERY</p>
     */
    @NameInMap("action")
    public String action;

    /**
     * <p>目标版本。升级和降级时必填。</p>
     * 
     * <strong>example:</strong>
     * <p>PROFESSIONAL</p>
     */
    @NameInMap("edition")
    public String edition;

    /**
     * <p>幂等标识。升降级时必填。同一操作重试沿用原值，格式为 1 至 64 位字母、数字或 ._-。</p>
     * 
     * <strong>example:</strong>
     * <p>entitlement-change-001</p>
     */
    @NameInMap("operationId")
    public String operationId;

    public static ManageAgentEntitlementsRequest build(java.util.Map<String, ?> map) throws Exception {
        ManageAgentEntitlementsRequest self = new ManageAgentEntitlementsRequest();
        return TeaModel.build(map, self);
    }

    public ManageAgentEntitlementsRequest setAction(String action) {
        this.action = action;
        return this;
    }
    public String getAction() {
        return this.action;
    }

    public ManageAgentEntitlementsRequest setEdition(String edition) {
        this.edition = edition;
        return this;
    }
    public String getEdition() {
        return this.edition;
    }

    public ManageAgentEntitlementsRequest setOperationId(String operationId) {
        this.operationId = operationId;
        return this;
    }
    public String getOperationId() {
        return this.operationId;
    }

}
