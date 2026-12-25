// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeGatewayFileStatusResponseBody extends TeaModel {
    /**
     * <p>The status code. A status code of 200 indicates that the request was successful.</p>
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
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>1EDBC004-6B1C-4511-ACF5-0B4875BA****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The status of the file in the file share of the file gateway. The following values are returned:</p>
     * <ul>
     * <li>Not found: The file path does not exist.</li>
     * <li>Clean: The file is synchronized.</li>
     * <li>Waiting to upload: The file is waiting to be uploaded.</li>
     * <li>Uploading: The file is being uploaded.</li>
     * <li>Waiting to download: The file is waiting to be downloaded.</li>
     * <li>Downloading: The file is being downloaded.</li>
     * <li>Unknown status: The file status is unknown. We recommend that you retry the request.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Clean</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The result of the request. The following values are returned:</p>
     * <ul>
     * <li>true: The request was successful.</li>
     * <li>false: The request failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeGatewayFileStatusResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeGatewayFileStatusResponseBody self = new DescribeGatewayFileStatusResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeGatewayFileStatusResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeGatewayFileStatusResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeGatewayFileStatusResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeGatewayFileStatusResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DescribeGatewayFileStatusResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
