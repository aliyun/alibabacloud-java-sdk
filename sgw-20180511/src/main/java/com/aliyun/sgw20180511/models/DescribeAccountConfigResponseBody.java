// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeAccountConfigResponseBody extends TeaModel {
    /**
     * <p>The status code. A value of 200 indicates success, and other status codes indicate errors.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p><strong>[Deprecated]</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IsSupportClientSideEncryption")
    public Boolean isSupportClientSideEncryption;

    /**
     * <p><strong>[Deprecated]</strong>.</p>
     */
    @NameInMap("IsSupportElasticGatewayBeta")
    public Boolean isSupportElasticGatewayBeta;

    /**
     * <p>Indicates whether the account supports gateway log monitoring. Valid values:</p>
     * <ul>
     * <li>true: Supported.</li>
     * <li>false: Not supported.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IsSupportGatewayLogging")
    public Boolean isSupportGatewayLogging;

    /**
     * <p><strong>[Deprecated]</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IsSupportServerSideEncryption")
    public Boolean isSupportServerSideEncryption;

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
     * <p>ADBBF2E5-3B01-54D3-B2CA-F09EBD48****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The request result. Valid values:</p>
     * <ul>
     * <li>true: The request succeeded.</li>
     * <li>false: The request failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeAccountConfigResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeAccountConfigResponseBody self = new DescribeAccountConfigResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeAccountConfigResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeAccountConfigResponseBody setIsSupportClientSideEncryption(Boolean isSupportClientSideEncryption) {
        this.isSupportClientSideEncryption = isSupportClientSideEncryption;
        return this;
    }
    public Boolean getIsSupportClientSideEncryption() {
        return this.isSupportClientSideEncryption;
    }

    public DescribeAccountConfigResponseBody setIsSupportElasticGatewayBeta(Boolean isSupportElasticGatewayBeta) {
        this.isSupportElasticGatewayBeta = isSupportElasticGatewayBeta;
        return this;
    }
    public Boolean getIsSupportElasticGatewayBeta() {
        return this.isSupportElasticGatewayBeta;
    }

    public DescribeAccountConfigResponseBody setIsSupportGatewayLogging(Boolean isSupportGatewayLogging) {
        this.isSupportGatewayLogging = isSupportGatewayLogging;
        return this;
    }
    public Boolean getIsSupportGatewayLogging() {
        return this.isSupportGatewayLogging;
    }

    public DescribeAccountConfigResponseBody setIsSupportServerSideEncryption(Boolean isSupportServerSideEncryption) {
        this.isSupportServerSideEncryption = isSupportServerSideEncryption;
        return this;
    }
    public Boolean getIsSupportServerSideEncryption() {
        return this.isSupportServerSideEncryption;
    }

    public DescribeAccountConfigResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeAccountConfigResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeAccountConfigResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
