// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetCrossCloudImportPipelineRunResponseBody extends TeaModel {
    /**
     * <p>The business response.</p>
     */
    @NameInMap("Data")
    public GetCrossCloudImportPipelineRunResponseBodyData data;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>req-cross-cloud</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the API request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetCrossCloudImportPipelineRunResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetCrossCloudImportPipelineRunResponseBody self = new GetCrossCloudImportPipelineRunResponseBody();
        return TeaModel.build(map, self);
    }

    public GetCrossCloudImportPipelineRunResponseBody setData(GetCrossCloudImportPipelineRunResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetCrossCloudImportPipelineRunResponseBodyData getData() {
        return this.data;
    }

    public GetCrossCloudImportPipelineRunResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetCrossCloudImportPipelineRunResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetCrossCloudImportPipelineRunResponseBodyData extends TeaModel {
        /**
         * <p>The error code returned when the operation fails.</p>
         * 
         * <strong>example:</strong>
         * <p>DeploymentFailed</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The reason returned when the operation fails.</p>
         * 
         * <strong>example:</strong>
         * <p>Deployment failed</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The ID of the import pipeline run in the destination workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>d4ac6c7f-bd3a-42a9-8ed1-c17efa3ef656</p>
         */
        @NameInMap("ImportPipelineRunId")
        public String importPipelineRunId;

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>req-cross-cloud</p>
         */
        @NameInMap("RequestId")
        public String requestId;

        /**
         * <p>The status of the deployment pipeline run in the destination workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>Success</p>
         */
        @NameInMap("Status")
        public String status;

        public static GetCrossCloudImportPipelineRunResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetCrossCloudImportPipelineRunResponseBodyData self = new GetCrossCloudImportPipelineRunResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetCrossCloudImportPipelineRunResponseBodyData setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public GetCrossCloudImportPipelineRunResponseBodyData setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public GetCrossCloudImportPipelineRunResponseBodyData setImportPipelineRunId(String importPipelineRunId) {
            this.importPipelineRunId = importPipelineRunId;
            return this;
        }
        public String getImportPipelineRunId() {
            return this.importPipelineRunId;
        }

        public GetCrossCloudImportPipelineRunResponseBodyData setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public GetCrossCloudImportPipelineRunResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
