// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteUserClawRequest extends TeaModel {
    /**
     * <p>The unique ID of the SasClaw instance to be deleted. The ID is a 32-character hexadecimal string without hyphens, formatted as a UUID. This parameter is required. If it is empty, a PARAM_ERROR error is returned. If the instance does not exist or does not belong to the current account, a NOT_FOUND error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>b7e2f9a4c1d84e6f9a0b3c5d7e8f1a2b</p>
     */
    @NameInMap("ClawId")
    public String clawId;

    public static DeleteUserClawRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteUserClawRequest self = new DeleteUserClawRequest();
        return TeaModel.build(map, self);
    }

    public DeleteUserClawRequest setClawId(String clawId) {
        this.clawId = clawId;
        return this;
    }
    public String getClawId() {
        return this.clawId;
    }

}
