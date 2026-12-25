// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aidge20260428.models;

import com.aliyun.tea.*;

public class ImageTranslationGenerativeAsyncResponseBody extends TeaModel {
    /**
     * <p>The response code. A value of success indicates that the call is successful. For other values, see Error codes.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The submission result of the generative image translation asynchronous task.</p>
     */
    @NameInMap("Data")
    public ImageTranslationGenerativeAsyncResponseBodyData data;

    /**
     * <p>The returned message. If the call is successful, Success is returned. If an error occurs, the specific error message is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>Success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID, which uniquely identifies the API request.</p>
     * 
     * <strong>example:</strong>
     * <p>E1AD60F1-BAC7-546B-9533-E7B16E3F</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values: true and false.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ImageTranslationGenerativeAsyncResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ImageTranslationGenerativeAsyncResponseBody self = new ImageTranslationGenerativeAsyncResponseBody();
        return TeaModel.build(map, self);
    }

    public ImageTranslationGenerativeAsyncResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ImageTranslationGenerativeAsyncResponseBody setData(ImageTranslationGenerativeAsyncResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ImageTranslationGenerativeAsyncResponseBodyData getData() {
        return this.data;
    }

    public ImageTranslationGenerativeAsyncResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ImageTranslationGenerativeAsyncResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ImageTranslationGenerativeAsyncResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ImageTranslationGenerativeAsyncResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the asynchronous task, which is used to query the task result by calling the QueryAsyncTaskResult operation.</p>
         * 
         * <strong>example:</strong>
         * <p>TID_550e8400-e29b-41d4-a716-446655440000</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        public static ImageTranslationGenerativeAsyncResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ImageTranslationGenerativeAsyncResponseBodyData self = new ImageTranslationGenerativeAsyncResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ImageTranslationGenerativeAsyncResponseBodyData setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

    }

}
