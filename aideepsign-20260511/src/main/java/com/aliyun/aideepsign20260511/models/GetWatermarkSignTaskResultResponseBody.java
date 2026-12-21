// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class GetWatermarkSignTaskResultResponseBody extends TeaModel {
    /**
     * <p>The <strong>business error code</strong>. <code>&quot;OK&quot;</code> is returned when the request succeeds.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The error code of the task. This parameter is returned when Status is FAILED.</p>
     * 
     * <strong>example:</strong>
     * <p>C2PA_CERTIFICATE_SERVICE_UNAVAILABLE</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message of the task. This parameter is returned under the same conditions as ErrorCode.</p>
     * 
     * <strong>example:</strong>
     * <p>the certificate service is temporarily unavailable</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The error message returned when the task fails.</p>
     * 
     * <strong>example:</strong>
     * <p>mediaFakeCheck error: code=4010 message=async poll timeout after 30 retries, uuid:D9390706E5EC263C09825D414601BDE7_33.63.90.51_1784254068.723000_937</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The destination object key returned when the signing result is written to the user&quot;s bucket. This parameter is returned only when the task succeeds.</p>
     * 
     * <strong>example:</strong>
     * <p>ai-deepsign-signed/example_signed.png</p>
     */
    @NameInMap("ObjectKey")
    public String objectKey;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-E5F6-7890-ABCD-EF1234567890</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The temporary download URL of the signed file. This parameter is returned when the task succeeds in internal bucket mode.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com/example_signed.png?Expires=1788000000&Signature=">https://example-bucket.oss-cn-hangzhou.aliyuncs.com/example_signed.png?Expires=1788000000&amp;Signature=</a>***</p>
     */
    @NameInMap("SignedFileUrl")
    public String signedFileUrl;

    /**
     * <p>The current processing stage. Valid values:</p>
     * <ul>
     * <li>WATERMARK: The invisible watermark embedding stage.</li>
     * <li>SIGNING: The C2PA signing stage.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>SIGNING</p>
     */
    @NameInMap("Stage")
    public String stage;

    /**
     * <p>The status of the task. Valid values:</p>
     * <ul>
     * <li>PROCESSING: The task is being processed.</li>
     * <li>SUCCEEDED: The task succeeded. This is a terminal state.</li>
     * <li>FAILED: The task failed. This is a terminal state.</li>
     * <li>CANCELED: The task is canceled. This is a terminal state.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>SUCCEEDED</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>Indicates whether the request succeeded.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The ID of the combined task.</p>
     * 
     * <strong>example:</strong>
     * <p>f47ac10b-58cc-4372-a567-0e02b2c3d479</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static GetWatermarkSignTaskResultResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetWatermarkSignTaskResultResponseBody self = new GetWatermarkSignTaskResultResponseBody();
        return TeaModel.build(map, self);
    }

    public GetWatermarkSignTaskResultResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetWatermarkSignTaskResultResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetWatermarkSignTaskResultResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public GetWatermarkSignTaskResultResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetWatermarkSignTaskResultResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetWatermarkSignTaskResultResponseBody setObjectKey(String objectKey) {
        this.objectKey = objectKey;
        return this;
    }
    public String getObjectKey() {
        return this.objectKey;
    }

    public GetWatermarkSignTaskResultResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetWatermarkSignTaskResultResponseBody setSignedFileUrl(String signedFileUrl) {
        this.signedFileUrl = signedFileUrl;
        return this;
    }
    public String getSignedFileUrl() {
        return this.signedFileUrl;
    }

    public GetWatermarkSignTaskResultResponseBody setStage(String stage) {
        this.stage = stage;
        return this;
    }
    public String getStage() {
        return this.stage;
    }

    public GetWatermarkSignTaskResultResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public GetWatermarkSignTaskResultResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public GetWatermarkSignTaskResultResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
