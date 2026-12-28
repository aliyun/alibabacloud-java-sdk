// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DescribeAlertStrategyRelationAttributeResponseBody extends TeaModel {
    /**
     * <p>The business result code. The string <code>200</code> is returned when the request is processed successfully. The success example for this field and the failure example with the business code <code>400</code> for <code>Message</code> correspond to two separate requests when you invoke the API. For success messages, refer to the response returned when you successfully invoke the API. The mixed example assembled by the supporting tool is provided only to demonstrate the values of each field.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The association record between the alert rule and the notification policy, which includes the alert rule name and the notification policy UUID.</p>
     */
    @NameInMap("Data")
    public AlertStrategyRelation data;

    /**
     * <p>The error message returned when the request fails. This field is usually omitted when the business processing succeeds. The field example applies to a parameter validation failure scenario where the HTTP status code is 200 and the business code is the string <code>400</code>. The business field snippet in this failure response is <code>{&quot;Code&quot;:&quot;400&quot;,&quot;Message&quot;:&quot;invalid request paramter&quot;}</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>invalid request paramter</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>12A3B456-C789-4D01-A2EF-3A45BC6DE789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is processed successfully. A value of true indicates success, and a value of false indicates failure.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeAlertStrategyRelationAttributeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeAlertStrategyRelationAttributeResponseBody self = new DescribeAlertStrategyRelationAttributeResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeAlertStrategyRelationAttributeResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeAlertStrategyRelationAttributeResponseBody setData(AlertStrategyRelation data) {
        this.data = data;
        return this;
    }
    public AlertStrategyRelation getData() {
        return this.data;
    }

    public DescribeAlertStrategyRelationAttributeResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeAlertStrategyRelationAttributeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeAlertStrategyRelationAttributeResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
