// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeGatewayLoggingResponseBody extends TeaModel {
    /**
     * <p>The status code. The status code 200 indicates that the request was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The logging status of the gateway. Valid values:</p>
     * <ul>
     * <li>None: Logging is not configured for the gateway.</li>
     * <li>Enabled: Logging is enabled.</li>
     * <li>Disabled: Logging is disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Enabled</p>
     */
    @NameInMap("GatewayLoggingStatus")
    public String gatewayLoggingStatus;

    /**
     * <p>The returned message.</p>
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
     * <p>17D08346-BD08-4107-BFBC-01A6AAD5F5FB</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The Logstore name.</p>
     * 
     * <strong>example:</strong>
     * <p>alex***</p>
     */
    @NameInMap("SlsLogstore")
    public String slsLogstore;

    /**
     * <p>The project name.</p>
     * 
     * <strong>example:</strong>
     * <p>123***</p>
     */
    @NameInMap("SlsProject")
    public String slsProject;

    /**
     * <p>Indicates whether the request was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeGatewayLoggingResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeGatewayLoggingResponseBody self = new DescribeGatewayLoggingResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeGatewayLoggingResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeGatewayLoggingResponseBody setGatewayLoggingStatus(String gatewayLoggingStatus) {
        this.gatewayLoggingStatus = gatewayLoggingStatus;
        return this;
    }
    public String getGatewayLoggingStatus() {
        return this.gatewayLoggingStatus;
    }

    public DescribeGatewayLoggingResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeGatewayLoggingResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeGatewayLoggingResponseBody setSlsLogstore(String slsLogstore) {
        this.slsLogstore = slsLogstore;
        return this;
    }
    public String getSlsLogstore() {
        return this.slsLogstore;
    }

    public DescribeGatewayLoggingResponseBody setSlsProject(String slsProject) {
        this.slsProject = slsProject;
        return this;
    }
    public String getSlsProject() {
        return this.slsProject;
    }

    public DescribeGatewayLoggingResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
