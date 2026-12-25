// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeGatewayTypesResponseBody extends TeaModel {
    /**
     * <p>The status code. A status code of 200 indicates that the request is successful.</p>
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
     * <p>787ECFD0-5F30-44C0-BB8F-56A964F66D01</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The available types of the gateway. The gateway types are separated by commas. Possible values:</p>
     * <ul>
     * <li>File: file gateway.</li>
     * <li>Iscsi: iSCSI gateway.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>File,Iscsi</p>
     */
    @NameInMap("Types")
    public String types;

    public static DescribeGatewayTypesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeGatewayTypesResponseBody self = new DescribeGatewayTypesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeGatewayTypesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeGatewayTypesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeGatewayTypesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeGatewayTypesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DescribeGatewayTypesResponseBody setTypes(String types) {
        this.types = types;
        return this;
    }
    public String getTypes() {
        return this.types;
    }

}
