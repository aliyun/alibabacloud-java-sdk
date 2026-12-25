// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class GetForecastAgentInstanceResponseBody extends TeaModel {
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
     * <p>0C1CB646-1DE4-4AD0-B4A4-7D47DD52E931</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The Dify-related information.</p>
     */
    @NameInMap("Root")
    public GetForecastAgentInstanceResponseBodyRoot root;

    /**
     * <p>Indicates whether the request was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetForecastAgentInstanceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetForecastAgentInstanceResponseBody self = new GetForecastAgentInstanceResponseBody();
        return TeaModel.build(map, self);
    }

    public GetForecastAgentInstanceResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetForecastAgentInstanceResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetForecastAgentInstanceResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetForecastAgentInstanceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetForecastAgentInstanceResponseBody setRoot(GetForecastAgentInstanceResponseBodyRoot root) {
        this.root = root;
        return this;
    }
    public GetForecastAgentInstanceResponseBodyRoot getRoot() {
        return this.root;
    }

    public GetForecastAgentInstanceResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetForecastAgentInstanceResponseBodyRootInstances extends TeaModel {
        /**
         * <p>The current step number of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>PRE_CHECK</p>
         */
        @NameInMap("CurrentStep")
        public String currentStep;

        /**
         * <p>The failure message. This field is returned if the creation failed.</p>
         * 
         * <strong>example:</strong>
         * <p>forecast agent provision failed, id</p>
         */
        @NameInMap("FailureMessage")
        public String failureMessage;

        /**
         * <p>The image version.</p>
         * 
         * <strong>example:</strong>
         * <p>xuanwoali69a-80C320G-20250606-slave0527</p>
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
         * <p>The DMS service region. For valid values, see <a href="https://help.aliyun.com/document_detail/198107.html">RegionID parameter description</a>.</p>
         * <blockquote>
         * <p>Select the region closest to your application.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The filter condition for task running status groups.</p>
         * 
         * <strong>example:</strong>
         * <p>ON_LINE</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>201806739596800</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        public static GetForecastAgentInstanceResponseBodyRootInstances build(java.util.Map<String, ?> map) throws Exception {
            GetForecastAgentInstanceResponseBodyRootInstances self = new GetForecastAgentInstanceResponseBodyRootInstances();
            return TeaModel.build(map, self);
        }

        public GetForecastAgentInstanceResponseBodyRootInstances setCurrentStep(String currentStep) {
            this.currentStep = currentStep;
            return this;
        }
        public String getCurrentStep() {
            return this.currentStep;
        }

        public GetForecastAgentInstanceResponseBodyRootInstances setFailureMessage(String failureMessage) {
            this.failureMessage = failureMessage;
            return this;
        }
        public String getFailureMessage() {
            return this.failureMessage;
        }

        public GetForecastAgentInstanceResponseBodyRootInstances setImageVersion(String imageVersion) {
            this.imageVersion = imageVersion;
            return this;
        }
        public String getImageVersion() {
            return this.imageVersion;
        }

        public GetForecastAgentInstanceResponseBodyRootInstances setInstanceUuid(String instanceUuid) {
            this.instanceUuid = instanceUuid;
            return this;
        }
        public String getInstanceUuid() {
            return this.instanceUuid;
        }

        public GetForecastAgentInstanceResponseBodyRootInstances setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetForecastAgentInstanceResponseBodyRootInstances setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetForecastAgentInstanceResponseBodyRootInstances setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

    }

    public static class GetForecastAgentInstanceResponseBodyRoot extends TeaModel {
        /**
         * <p>Indicates whether the budget name already exists.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        @NameInMap("Exists")
        public Boolean exists;

        /**
         * <p>The instance alias.</p>
         */
        @NameInMap("Instances")
        public java.util.List<GetForecastAgentInstanceResponseBodyRootInstances> instances;

        public static GetForecastAgentInstanceResponseBodyRoot build(java.util.Map<String, ?> map) throws Exception {
            GetForecastAgentInstanceResponseBodyRoot self = new GetForecastAgentInstanceResponseBodyRoot();
            return TeaModel.build(map, self);
        }

        public GetForecastAgentInstanceResponseBodyRoot setExists(Boolean exists) {
            this.exists = exists;
            return this;
        }
        public Boolean getExists() {
            return this.exists;
        }

        public GetForecastAgentInstanceResponseBodyRoot setInstances(java.util.List<GetForecastAgentInstanceResponseBodyRootInstances> instances) {
            this.instances = instances;
            return this;
        }
        public java.util.List<GetForecastAgentInstanceResponseBodyRootInstances> getInstances() {
            return this.instances;
        }

    }

}
