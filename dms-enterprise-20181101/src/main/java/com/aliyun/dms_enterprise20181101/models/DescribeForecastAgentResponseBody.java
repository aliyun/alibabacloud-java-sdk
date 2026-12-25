// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class DescribeForecastAgentResponseBody extends TeaModel {
    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The error message returned if the request failed.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>EE214ECD-4330-503A-82F0-FFB039757DC8</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The Dify-related information.</p>
     */
    @NameInMap("Root")
    public DescribeForecastAgentResponseBodyRoot root;

    /**
     * <p>Indicates whether the request was successful. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: The request was successful.</p>
     * </li>
     * <li><p><strong>false</strong>: The request failed.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeForecastAgentResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeForecastAgentResponseBody self = new DescribeForecastAgentResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeForecastAgentResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public DescribeForecastAgentResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public DescribeForecastAgentResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeForecastAgentResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeForecastAgentResponseBody setRoot(DescribeForecastAgentResponseBodyRoot root) {
        this.root = root;
        return this;
    }
    public DescribeForecastAgentResponseBodyRoot getRoot() {
        return this.root;
    }

    public DescribeForecastAgentResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DescribeForecastAgentResponseBodyRoot extends TeaModel {
        /**
         * <p>The current step of the task (PRE_CHECK, TRANSFER_PRECHECK, PREPARE, STRUCT_TRANSFER, STRUCT_MIGRATION, INDEX_MIGRATION, INDEX_TRANSFER, STRUCT_SYNC, FULL_MIGRATION, FULL_TRANSFER, APP_SWITCH, TRANSFER_APP_SWITCH, REVERSE_INCR_SYNC, REVERSE_INCR_TRANSFER, FULL_VALIDATION, FULL_VERIFIER, INCR_LOG_PULL, TRANSFER_INCR_LOG_PULL, INCR_SYNC, INCR_TRANSFER, INCR_VERIFIER, SYNC_PREPARE, TRANSFER_PREPARE, SYNC_INCR_LOG_PULL, CONNECTOR_FULL_SYNC, CONNECTOR_INCR_SYNC).</p>
         * 
         * <strong>example:</strong>
         * <p>PRE_CHECK</p>
         */
        @NameInMap("CurrentStep")
        public String currentStep;

        /**
         * <p>The failure message. This field is returned if the creation fails.</p>
         * 
         * <strong>example:</strong>
         * <p>missing parameter: aliyunParentUid</p>
         */
        @NameInMap("FailureMessage")
        public String failureMessage;

        /**
         * <p>The image version.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        @NameInMap("ImageVersion")
        public String imageVersion;

        /**
         * <p>The unique identifier of the database backup client on the server.</p>
         * 
         * <strong>example:</strong>
         * <p>1f12594c-c0bf-65d0-bc6a-8d79caeaddb4</p>
         */
        @NameInMap("InstanceUuid")
        public String instanceUuid;

        /**
         * <p>The region ID of the DMS service used to invoke this operation. For more information, see <a href="https://help.aliyun.com/document_detail/198107.html">RegionID parameter description</a>.</p>
         * <blockquote>
         * <p>Select the region closest to your application.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>cn-chengdu</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The status of the Dify instance, such as DEPLOYED (running) or unconfigured.</p>
         * 
         * <strong>example:</strong>
         * <p>DEPLOYED</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>238079357365760</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        public static DescribeForecastAgentResponseBodyRoot build(java.util.Map<String, ?> map) throws Exception {
            DescribeForecastAgentResponseBodyRoot self = new DescribeForecastAgentResponseBodyRoot();
            return TeaModel.build(map, self);
        }

        public DescribeForecastAgentResponseBodyRoot setCurrentStep(String currentStep) {
            this.currentStep = currentStep;
            return this;
        }
        public String getCurrentStep() {
            return this.currentStep;
        }

        public DescribeForecastAgentResponseBodyRoot setFailureMessage(String failureMessage) {
            this.failureMessage = failureMessage;
            return this;
        }
        public String getFailureMessage() {
            return this.failureMessage;
        }

        public DescribeForecastAgentResponseBodyRoot setImageVersion(String imageVersion) {
            this.imageVersion = imageVersion;
            return this;
        }
        public String getImageVersion() {
            return this.imageVersion;
        }

        public DescribeForecastAgentResponseBodyRoot setInstanceUuid(String instanceUuid) {
            this.instanceUuid = instanceUuid;
            return this;
        }
        public String getInstanceUuid() {
            return this.instanceUuid;
        }

        public DescribeForecastAgentResponseBodyRoot setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public DescribeForecastAgentResponseBodyRoot setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeForecastAgentResponseBodyRoot setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

    }

}
