// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeGatewayLocationsResponseBody extends TeaModel {
    /**
     * <p>The status code. A status code of 200 indicates that the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The list of gateway locations.</p>
     * 
     * <strong>example:</strong>
     * <p>Cloud,On_Premise</p>
     */
    @NameInMap("Locations")
    public String locations;

    /**
     * <p>The description of the request result.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>C85521C5-AB12-52E0-8541-76E582C1DA2C</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li>true: The request succeeded.                                </li>
     * <li>false: The request failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeGatewayLocationsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeGatewayLocationsResponseBody self = new DescribeGatewayLocationsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeGatewayLocationsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeGatewayLocationsResponseBody setLocations(String locations) {
        this.locations = locations;
        return this;
    }
    public String getLocations() {
        return this.locations;
    }

    public DescribeGatewayLocationsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeGatewayLocationsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeGatewayLocationsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
