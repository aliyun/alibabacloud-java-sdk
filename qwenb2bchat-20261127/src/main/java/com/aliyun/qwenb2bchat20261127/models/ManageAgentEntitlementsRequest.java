// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261127.models;

import com.aliyun.tea.*;

public class ManageAgentEntitlementsRequest extends TeaModel {
    /**
     * <p>The entitlement operation. Valid values: <code>QUERY</code> (query), <code>UPGRADE</code> (upgrade), and <code>DOWNGRADE</code> (downgrade).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>QUERY</p>
     */
    @NameInMap("action")
    public String action;

    /**
     * <p>The target edition. Required for upgrades and downgrades.</p>
     * 
     * <strong>example:</strong>
     * <p>PROFESSIONAL</p>
     */
    @NameInMap("edition")
    public String edition;

    /**
     * <p>The idempotency key. Required for upgrades and downgrades. Retries for the same operation must reuse the original value. The value must be 1 to 64 characters in length and can contain letters, digits, periods (.), underscores (_), and hyphens (-).</p>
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
