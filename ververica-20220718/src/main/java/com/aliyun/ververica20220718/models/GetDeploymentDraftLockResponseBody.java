// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class GetDeploymentDraftLockResponseBody extends TeaModel {
    /**
     * <p>The data structure of the edit lock.</p>
     */
    @NameInMap("data")
    public Lock data;

    /**
     * <ul>
     * <li><p>If the value of the success parameter is false, an error code is returned.</p>
     * </li>
     * <li><p>If the value of the success parameter is true, null is returned.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <ul>
     * <li><p>If the value of the success parameter is false, an error message is returned.</p>
     * </li>
     * <li><p>If the value of the success parameter is true, null is returned.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("errorMessage")
    public String errorMessage;

    /**
     * <p>The business status code. If the value is not empty and is not 200, the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>CBC799F0-AS7S-1D30-8A4F-882ED4DD****</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static GetDeploymentDraftLockResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetDeploymentDraftLockResponseBody self = new GetDeploymentDraftLockResponseBody();
        return TeaModel.build(map, self);
    }

    public GetDeploymentDraftLockResponseBody setData(Lock data) {
        this.data = data;
        return this;
    }
    public Lock getData() {
        return this.data;
    }

    public GetDeploymentDraftLockResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetDeploymentDraftLockResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public GetDeploymentDraftLockResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetDeploymentDraftLockResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetDeploymentDraftLockResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
