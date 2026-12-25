// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class CreateForecastAgentResponseBody extends TeaModel {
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
     * <p>The error message returned when the request failed.</p>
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
     * <p>427688B8-ADFB-4C4E-9D45-EF5C1FD6****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The Dify-related information.</p>
     */
    @NameInMap("Root")
    public CreateForecastAgentResponseBodyRoot root;

    /**
     * <p>Indicates whether the request was successful. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The request was successful.</li>
     * <li><strong>false</strong>: The request failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static CreateForecastAgentResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateForecastAgentResponseBody self = new CreateForecastAgentResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateForecastAgentResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public CreateForecastAgentResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CreateForecastAgentResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateForecastAgentResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateForecastAgentResponseBody setRoot(CreateForecastAgentResponseBodyRoot root) {
        this.root = root;
        return this;
    }
    public CreateForecastAgentResponseBodyRoot getRoot() {
        return this.root;
    }

    public CreateForecastAgentResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CreateForecastAgentResponseBodyRoot extends TeaModel {
        /**
         * <p>The current step number of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>PRE_CHECK</p>
         */
        @NameInMap("CurrentStep")
        public String currentStep;

        /**
         * <p>The failure message. This field is returned when the creation fails.</p>
         * 
         * <strong>example:</strong>
         * <p>missing parameter: aliyunParentUid</p>
         */
        @NameInMap("FailureMessage")
        public String failureMessage;

        /**
         * <p>The image version.</p>
         * <blockquote>
         * <p>If you specify an instance ID (<code>InstanceId</code>) and the image of the instance is an Alibaba Cloud Marketplace image or a custom image created from an Alibaba Cloud Marketplace image, this parameter must be the same as the <code>ImageVersion</code> of the current instance image or left empty.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>3.5.3.925</p>
         */
        @NameInMap("ImageVersion")
        public String imageVersion;

        /**
         * <p>The unique identifier of the database backup client on the destination server for restoration.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeUniBackupDatabase~~">DescribeUniBackupDatabase</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <hr>
         */
        @NameInMap("InstanceUuid")
        public String instanceUuid;

        /**
         * <p>The service region of DMS used to invoke this operation. For valid values, see <a href="https://help.aliyun.com/document_detail/198107.html">RegionID parameter description</a>.</p>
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
         * <p>The status of the Dify instance. Valid values: DEPLOYED (running) and unconfigured.</p>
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
         * <p>t-0002kwya4y5ydqvuof6b</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        public static CreateForecastAgentResponseBodyRoot build(java.util.Map<String, ?> map) throws Exception {
            CreateForecastAgentResponseBodyRoot self = new CreateForecastAgentResponseBodyRoot();
            return TeaModel.build(map, self);
        }

        public CreateForecastAgentResponseBodyRoot setCurrentStep(String currentStep) {
            this.currentStep = currentStep;
            return this;
        }
        public String getCurrentStep() {
            return this.currentStep;
        }

        public CreateForecastAgentResponseBodyRoot setFailureMessage(String failureMessage) {
            this.failureMessage = failureMessage;
            return this;
        }
        public String getFailureMessage() {
            return this.failureMessage;
        }

        public CreateForecastAgentResponseBodyRoot setImageVersion(String imageVersion) {
            this.imageVersion = imageVersion;
            return this;
        }
        public String getImageVersion() {
            return this.imageVersion;
        }

        public CreateForecastAgentResponseBodyRoot setInstanceUuid(String instanceUuid) {
            this.instanceUuid = instanceUuid;
            return this;
        }
        public String getInstanceUuid() {
            return this.instanceUuid;
        }

        public CreateForecastAgentResponseBodyRoot setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public CreateForecastAgentResponseBodyRoot setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public CreateForecastAgentResponseBodyRoot setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

    }

}
