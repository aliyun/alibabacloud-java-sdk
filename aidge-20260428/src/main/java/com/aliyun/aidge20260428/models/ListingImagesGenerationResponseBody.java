// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aidge20260428.models;

import com.aliyun.tea.*;

public class ListingImagesGenerationResponseBody extends TeaModel {
    /**
     * <p>The error code. This parameter is not returned when the call is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The asynchronous task submission result.</p>
     */
    @NameInMap("Data")
    public ListingImagesGenerationResponseBodyData data;

    /**
     * <p>The error message. This parameter is not returned when the call is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>E1AD60F1-BAC7-546B-9533-E7AD02B16E3F</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call is successful. A value of true indicates that all images are generated and delivered without errors. A value of false indicates that the call failed.</p>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ListingImagesGenerationResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListingImagesGenerationResponseBody self = new ListingImagesGenerationResponseBody();
        return TeaModel.build(map, self);
    }

    public ListingImagesGenerationResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListingImagesGenerationResponseBody setData(ListingImagesGenerationResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListingImagesGenerationResponseBodyData getData() {
        return this.data;
    }

    public ListingImagesGenerationResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListingImagesGenerationResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListingImagesGenerationResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListingImagesGenerationResponseBodyData extends TeaModel {
        /**
         * <p>The asynchronous task ID used to query the task result by calling QueryAsyncTaskResult.</p>
         * 
         * <strong>example:</strong>
         * <p>task_778fa8bd21804828a5d147050e30edac</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        public static ListingImagesGenerationResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListingImagesGenerationResponseBodyData self = new ListingImagesGenerationResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListingImagesGenerationResponseBodyData setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

    }

}
