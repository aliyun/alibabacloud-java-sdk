// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class ClusterStateChangeReason extends TeaModel {
    /**
     * <p>The status code. Valid values:</p>
     * <ul>
     * <li>UserRequest: User request.</li>
     * <li>OutOfStock: The requested ECS instance type is out of stock.</li>
     * <li>NotAuthorized: Unauthorized.</li>
     * <li>QuotaExceeded: Quota exceeded.</li>
     * <li>OperationDenied: Operation denied.</li>
     * <li>AccountException: Account exception.</li>
     * <li>NodeFailure: ECS node failure.</li>
     * <li>BootstrapFailure: Bootstrap failure.</li>
     * <li>ValidationFail: Business logic validation failure.</li>
     * <li>ServiceFailure: Dependent service failure.</li>
     * <li>InternalError: Internal error.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>OutOfStock</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The status change message.</p>
     * 
     * <strong>example:</strong>
     * <p>The requested resource is sold out in the specified zone, try other types of resources or other regions and zones.</p>
     */
    @NameInMap("Message")
    public String message;

    public static ClusterStateChangeReason build(java.util.Map<String, ?> map) throws Exception {
        ClusterStateChangeReason self = new ClusterStateChangeReason();
        return TeaModel.build(map, self);
    }

    public ClusterStateChangeReason setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ClusterStateChangeReason setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

}
