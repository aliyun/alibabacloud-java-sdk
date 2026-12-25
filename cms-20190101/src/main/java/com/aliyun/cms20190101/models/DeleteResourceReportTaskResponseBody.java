// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DeleteResourceReportTaskResponseBody extends TeaModel {
    /**
     * <p>The status code in the response body. The value is <code>200</code> if the deletion is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public Integer code;

    /**
     * <p>The error message returned when the deletion fails. If the task is running, the error message is <code>Status.Running</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>Status.Running</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The ID of the API request.</p>
     * 
     * <strong>example:</strong>
     * <p>63A4D7F2-BC91-4E28-9D37-A18F5B20C6E4</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the deletion was successful. A value of <code>true</code> indicates that the deletion was successful, and a value of <code>false</code> indicates that the deletion failed.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DeleteResourceReportTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteResourceReportTaskResponseBody self = new DeleteResourceReportTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteResourceReportTaskResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public DeleteResourceReportTaskResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DeleteResourceReportTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DeleteResourceReportTaskResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
