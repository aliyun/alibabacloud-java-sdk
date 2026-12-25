// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class UpdateOnlineDDLParamsResponseBody extends TeaModel {
    /**
     * <p>The error code, which is returned when the call fails. You can use this code together with ErrorMessage to locate the issue.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidParameterValid</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message, which is returned when the call fails and describes the cause of the failure.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>The request ID, which is used to locate and troubleshoot the call.</p>
     * 
     * <strong>example:</strong>
     * <p>34E01EDD-6A16-4CF0-9541-C644D1BE01AA</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. A value of true indicates that the modification request was successfully processed. A value of false indicates that the request failed.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static UpdateOnlineDDLParamsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateOnlineDDLParamsResponseBody self = new UpdateOnlineDDLParamsResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateOnlineDDLParamsResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public UpdateOnlineDDLParamsResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public UpdateOnlineDDLParamsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateOnlineDDLParamsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
