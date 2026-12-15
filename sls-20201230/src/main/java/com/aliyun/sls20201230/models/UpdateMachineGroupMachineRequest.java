// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class UpdateMachineGroupMachineRequest extends TeaModel {
    /**
     * <p>The action to perform. Valid values:</p>
     * 
     * <strong>example:</strong>
     * <p>add</p>
     */
    @NameInMap("action")
    public String action;

    /**
     * <p>The request struct. The list of machines to add or remove.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public java.util.List<String> body;

    public static UpdateMachineGroupMachineRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateMachineGroupMachineRequest self = new UpdateMachineGroupMachineRequest();
        return TeaModel.build(map, self);
    }

    public UpdateMachineGroupMachineRequest setAction(String action) {
        this.action = action;
        return this;
    }
    public String getAction() {
        return this.action;
    }

    public UpdateMachineGroupMachineRequest setBody(java.util.List<String> body) {
        this.body = body;
        return this;
    }
    public java.util.List<String> getBody() {
        return this.body;
    }

}
