// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetCrossCloudExportPipelineRunResponseBody extends TeaModel {
    /**
     * <p>The business response.</p>
     */
    @NameInMap("Data")
    public GetCrossCloudExportPipelineRunResponseBodyData data;

    /**
     * <p>The request ID.</p>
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

    public static GetCrossCloudExportPipelineRunResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetCrossCloudExportPipelineRunResponseBody self = new GetCrossCloudExportPipelineRunResponseBody();
        return TeaModel.build(map, self);
    }

    public GetCrossCloudExportPipelineRunResponseBody setData(GetCrossCloudExportPipelineRunResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetCrossCloudExportPipelineRunResponseBodyData getData() {
        return this.data;
    }

    public GetCrossCloudExportPipelineRunResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetCrossCloudExportPipelineRunResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetCrossCloudExportPipelineRunResponseBodyData extends TeaModel {
        /**
         * <p>The HTTPS download URL for the deployment package. The URL is valid for 1 hour and grants read access only to this package. After expiration, query the same export run ID again.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com/package.zip">https://example-bucket.oss-cn-hangzhou.aliyuncs.com/package.zip</a></p>
         */
        @NameInMap("DownloadUrl")
        public String downloadUrl;

        /**
         * <p>The error code returned when the task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>DeploymentFailed</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The error message returned when the task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>Deployment failed</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The ID of the export run in the source workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>91bcd889-589a-4b97-94d0-5ec2c204b47c</p>
         */
        @NameInMap("ExportPipelineRunId")
        public String exportPipelineRunId;

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>req-cross-cloud</p>
         */
        @NameInMap("RequestId")
        public String requestId;

        /**
         * <p>The status of the export task.</p>
         * 
         * <strong>example:</strong>
         * <p>Success</p>
         */
        @NameInMap("Status")
        public String status;

        public static GetCrossCloudExportPipelineRunResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetCrossCloudExportPipelineRunResponseBodyData self = new GetCrossCloudExportPipelineRunResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetCrossCloudExportPipelineRunResponseBodyData setDownloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
            return this;
        }
        public String getDownloadUrl() {
            return this.downloadUrl;
        }

        public GetCrossCloudExportPipelineRunResponseBodyData setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public GetCrossCloudExportPipelineRunResponseBodyData setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public GetCrossCloudExportPipelineRunResponseBodyData setExportPipelineRunId(String exportPipelineRunId) {
            this.exportPipelineRunId = exportPipelineRunId;
            return this;
        }
        public String getExportPipelineRunId() {
            return this.exportPipelineRunId;
        }

        public GetCrossCloudExportPipelineRunResponseBodyData setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public GetCrossCloudExportPipelineRunResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
