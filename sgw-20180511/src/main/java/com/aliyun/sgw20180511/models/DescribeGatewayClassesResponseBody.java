// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeGatewayClassesResponseBody extends TeaModel {
    /**
     * <p>The gateway editions. The gateway specifications are separated by commas (,). Valid values:</p>
     * <ul>
     * <li>Basic: the Basic edition</li>
     * <li>Standard: the Standard edition</li>
     * <li>Enhanced: the Enhanced edition</li>
     * <li>Advanced: the Performance Optimized edition</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Basic,Standard,Enhanced,Advanced</p>
     */
    @NameInMap("Classes")
    public String classes;

    /**
     * <p>The status code. The status code 200 indicates that the request was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The description of the request result.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>EC3D33E5-0F6B-4D1B-9B35-59A71EB3FA50</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeGatewayClassesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeGatewayClassesResponseBody self = new DescribeGatewayClassesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeGatewayClassesResponseBody setClasses(String classes) {
        this.classes = classes;
        return this;
    }
    public String getClasses() {
        return this.classes;
    }

    public DescribeGatewayClassesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeGatewayClassesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeGatewayClassesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeGatewayClassesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
