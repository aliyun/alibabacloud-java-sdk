// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DeleteAlertStrategyRelationResponseBody extends TeaModel {
    /**
     * <p>The business return code. A value of <code>200</code> indicates success. Business logic failure may also occur under HTTP <code>200</code>. For example, when the region to which the account belongs does not match the requested region, the business code is the string <code>403</code>. The success example of this field and the failure example of <code>Message</code> correspond to two independent calls. For field examples concatenated by supporting tools, check them item by item. The success response is based on the return of the same successful call.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The name of the alert returned when the notification policy is successfully dissociated. The value is the same as the <code>AlertName</code> in the request.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs-demo-cpu-001</p>
     */
    @NameInMap("Data")
    public String data;

    /**
     * <p>The error message returned when the business logic fails. This field is usually omitted when the business logic succeeds. The example for this field applies only to business logic failure scenarios under HTTP <code>200</code>. When <code>Code</code> is the string <code>403</code> and <code>Message</code> contains <code>does not belong to this region</code>, it indicates that the region to which the account belongs does not match the requested region.</p>
     * 
     * <strong>example:</strong>
     * <p>user 1234*****<em><strong>5678 does not belong to this region 12</strong></em></p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The ID of the request. The field example shows a trace ID generated when the backend does not receive an upstream request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cms_1a234b56789c4d01a23456789abcdef0</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the business logic succeeded. A value of <code>true</code> indicates success, and a value of <code>false</code> indicates failure.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DeleteAlertStrategyRelationResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteAlertStrategyRelationResponseBody self = new DeleteAlertStrategyRelationResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteAlertStrategyRelationResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DeleteAlertStrategyRelationResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public DeleteAlertStrategyRelationResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DeleteAlertStrategyRelationResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DeleteAlertStrategyRelationResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
