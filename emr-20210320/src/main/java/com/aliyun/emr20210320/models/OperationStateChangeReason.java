// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class OperationStateChangeReason extends TeaModel {
    /**
     * <p>The operation status code. Valid values:</p>
     * <ul>
     * <li>UserRequest: user request</li>
     * <li>OutOfStock: out of stock for the requested ECS instance type</li>
     * <li>NotAuthorized: not authorized</li>
     * <li>QuotaExceeded: quota exceeded</li>
     * <li>OperationDenied: operation denied</li>
     * <li>AccountException: account exception</li>
     * <li>NodeFailure: ECS node failure</li>
     * <li>BootstrapFailure: bootstrap failure</li>
     * <li>ValidationFail: business logic validation failure</li>
     * <li>ServiceFailure: dependent service failure</li>
     * <li>InternalError: internal error</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>OutOfStock</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The operation status change message.</p>
     * 
     * <strong>example:</strong>
     * <p>The requested resource is sold out in the specified zone, try other types of resources or other regions and zones.</p>
     */
    @NameInMap("Message")
    public String message;

    public static OperationStateChangeReason build(java.util.Map<String, ?> map) throws Exception {
        OperationStateChangeReason self = new OperationStateChangeReason();
        return TeaModel.build(map, self);
    }

    public OperationStateChangeReason setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public OperationStateChangeReason setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

}
