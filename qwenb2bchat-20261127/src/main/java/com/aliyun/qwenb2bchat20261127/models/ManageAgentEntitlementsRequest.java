// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261127.models;

import com.aliyun.tea.*;

public class ManageAgentEntitlementsRequest extends TeaModel {
    /**
     * <p>The entitlement operation. Valid values: <code>QUERY</code> for querying, <code>UPGRADE</code> for upgrading, and <code>DOWNGRADE</code> for downgrading.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>QUERY</p>
     */
    @NameInMap("action")
    public String action;

    /**
     * <p>The target edition. This parameter is required for upgrades and downgrades.</p>
     * 
     * <strong>example:</strong>
     * <p>PROFESSIONAL</p>
     */
    @NameInMap("edition")
    public String edition;

    /**
     * <p>The idempotency token. This parameter is required for upgrades and downgrades. Use the same value for retries of the same operation. The value must be 1 to 64 characters in length and can contain letters, digits, and the following special characters: <code>.</code>, <code>_</code>, and <code>-</code>.</p>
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
