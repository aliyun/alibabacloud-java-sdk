// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.iacservice20210806.models;

import com.aliyun.tea.*;

public class GetStackTriggerResultResponseBody extends TeaModel {
    /**
     * <p>The unique identifier of the request, which is used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>B39B62C5-3A20-5AA3-8A1C-DBCFD50C9142</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The execution results of the specified stack in the current trigger operation.</p>
     */
    @NameInMap("stackResult")
    public GetStackTriggerResultResponseBodyStackResult stackResult;

    /**
     * <p>The ID of the trigger operation. This ID is used together with the stack ID to query the execution results.</p>
     * 
     * <strong>example:</strong>
     * <p>event-as151av2iadc5f6c2k0****</p>
     */
    @NameInMap("triggerId")
    public String triggerId;

    public static GetStackTriggerResultResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetStackTriggerResultResponseBody self = new GetStackTriggerResultResponseBody();
        return TeaModel.build(map, self);
    }

    public GetStackTriggerResultResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetStackTriggerResultResponseBody setStackResult(GetStackTriggerResultResponseBodyStackResult stackResult) {
        this.stackResult = stackResult;
        return this;
    }
    public GetStackTriggerResultResponseBodyStackResult getStackResult() {
        return this.stackResult;
    }

    public GetStackTriggerResultResponseBody setTriggerId(String triggerId) {
        this.triggerId = triggerId;
        return this;
    }
    public String getTriggerId() {
        return this.triggerId;
    }

    public static class GetStackTriggerResultResponseBodyStackResultDeployments extends TeaModel {
        /**
         * <p>The name of the deployment.</p>
         * 
         * <strong>example:</strong>
         * <p>production</p>
         */
        @NameInMap("deploymentName")
        public String deploymentName;

        /**
         * <p>The execution results or failure cause returned by the job.</p>
         * 
         * <strong>example:</strong>
         * <p>Plan: 1 to add, 0 to change, 0 to destroy.</p>
         */
        @NameInMap("jobResult")
        public String jobResult;

        /**
         * <p>The job status corresponding to the deployment. For example, <code>Planning</code> indicates that a plan is being generated, <code>Planned</code> indicates that the plan has been generated, and <code>Applied</code> indicates that the changes have been applied.</p>
         * 
         * <strong>example:</strong>
         * <p>Planned</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The URL used to view the execution details of the deployment.</p>
         */
        @NameInMap("url")
        public String url;

        public static GetStackTriggerResultResponseBodyStackResultDeployments build(java.util.Map<String, ?> map) throws Exception {
            GetStackTriggerResultResponseBodyStackResultDeployments self = new GetStackTriggerResultResponseBodyStackResultDeployments();
            return TeaModel.build(map, self);
        }

        public GetStackTriggerResultResponseBodyStackResultDeployments setDeploymentName(String deploymentName) {
            this.deploymentName = deploymentName;
            return this;
        }
        public String getDeploymentName() {
            return this.deploymentName;
        }

        public GetStackTriggerResultResponseBodyStackResultDeployments setJobResult(String jobResult) {
            this.jobResult = jobResult;
            return this;
        }
        public String getJobResult() {
            return this.jobResult;
        }

        public GetStackTriggerResultResponseBodyStackResultDeployments setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetStackTriggerResultResponseBodyStackResultDeployments setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class GetStackTriggerResultResponseBodyStackResult extends TeaModel {
        /**
         * <p>The list of deployment details for the current stack. This list may be empty if the deployment records have not been generated.</p>
         */
        @NameInMap("deployments")
        public java.util.List<GetStackTriggerResultResponseBodyStackResultDeployments> deployments;

        /**
         * <p>The error code returned when the execution of the current stack fails. For example, <code>StackDeployment.NotFound</code> may be returned if no deployment records are found.</p>
         * 
         * <strong>example:</strong>
         * <p>StackDeployment.NotFound</p>
         */
        @NameInMap("errorCode")
        public String errorCode;

        /**
         * <p>The description of the execution results for the current stack. If the execution fails, you can troubleshoot the cause by checking the error code and deployment details.</p>
         * 
         * <strong>example:</strong>
         * <p>Stack execution failed</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>The ID of the stack. You must use the stack ID specified during the trigger operation to query the results.</p>
         * 
         * <strong>example:</strong>
         * <p>stack-as151av2iacootes2k0****</p>
         */
        @NameInMap("stackId")
        public String stackId;

        /**
         * <p>The name of the stack.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-stack</p>
         */
        @NameInMap("stackName")
        public String stackName;

        /**
         * <p>The execution status of the current stack. For example, <code>Waiting</code> indicates that the execution is pending, <code>Deploying</code> indicates that the execution is in progress, <code>Deployed</code> indicates that the current operation is complete, and <code>Errored</code> indicates that the execution failed. <code>Deployed</code> may also be returned when a plan is complete. Check the deployment details to determine whether the resource changes have been executed.</p>
         * 
         * <strong>example:</strong>
         * <p>Deployed</p>
         */
        @NameInMap("stackStatus")
        public String stackStatus;

        /**
         * <p>The overall status of the trigger event. For example, <code>Running</code> indicates that the event continues to execute, <code>Success</code> indicates success, <code>Errored</code> indicates that the event failed, and <code>Canceled</code> indicates that the event was canceled. This field may not be returned for a historical record.</p>
         * 
         * <strong>example:</strong>
         * <p>Success</p>
         */
        @NameInMap("triggeredStatus")
        public String triggeredStatus;

        public static GetStackTriggerResultResponseBodyStackResult build(java.util.Map<String, ?> map) throws Exception {
            GetStackTriggerResultResponseBodyStackResult self = new GetStackTriggerResultResponseBodyStackResult();
            return TeaModel.build(map, self);
        }

        public GetStackTriggerResultResponseBodyStackResult setDeployments(java.util.List<GetStackTriggerResultResponseBodyStackResultDeployments> deployments) {
            this.deployments = deployments;
            return this;
        }
        public java.util.List<GetStackTriggerResultResponseBodyStackResultDeployments> getDeployments() {
            return this.deployments;
        }

        public GetStackTriggerResultResponseBodyStackResult setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public GetStackTriggerResultResponseBodyStackResult setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public GetStackTriggerResultResponseBodyStackResult setStackId(String stackId) {
            this.stackId = stackId;
            return this;
        }
        public String getStackId() {
            return this.stackId;
        }

        public GetStackTriggerResultResponseBodyStackResult setStackName(String stackName) {
            this.stackName = stackName;
            return this;
        }
        public String getStackName() {
            return this.stackName;
        }

        public GetStackTriggerResultResponseBodyStackResult setStackStatus(String stackStatus) {
            this.stackStatus = stackStatus;
            return this;
        }
        public String getStackStatus() {
            return this.stackStatus;
        }

        public GetStackTriggerResultResponseBodyStackResult setTriggeredStatus(String triggeredStatus) {
            this.triggeredStatus = triggeredStatus;
            return this;
        }
        public String getTriggeredStatus() {
            return this.triggeredStatus;
        }

    }

}
