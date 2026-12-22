// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class NodeGroupStateChangeReason extends TeaModel {
    /**
     * <p>The status code. Valid values:</p>
     * <ul>
     * <li>UserRequest: The change is triggered by a user request.</li>
     * <li>OutOfStock: The requested ECS instance type is out of stock.</li>
     * <li>NotAuthorized: You are not authorized.</li>
     * <li>QuotaExceeded: The quota is exceeded.</li>
     * <li>OperationDenied: The operation is denied.</li>
     * <li>AccountException: An account exception occurred.</li>
     * <li>NodeFailure: An ECS node failure occurred.</li>
     * <li>BootstrapFailure: The bootstrap failed.</li>
     * <li>ValidationFail: Business logic validation failed.</li>
     * <li>ServiceFailure: A dependent service failed.</li>
     * <li>InternalError: An internal error occurred.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>UserRequest</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The detailed description of the status change.</p>
     * 
     * <strong>example:</strong>
     * <p>The instance type is required.</p>
     */
    @NameInMap("Message")
    public String message;

    public static NodeGroupStateChangeReason build(java.util.Map<String, ?> map) throws Exception {
        NodeGroupStateChangeReason self = new NodeGroupStateChangeReason();
        return TeaModel.build(map, self);
    }

    public NodeGroupStateChangeReason setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public NodeGroupStateChangeReason setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

}
