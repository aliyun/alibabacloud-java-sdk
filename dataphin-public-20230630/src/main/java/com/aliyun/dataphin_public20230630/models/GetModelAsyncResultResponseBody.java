// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetModelAsyncResultResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, check this code together with Message to troubleshoot parameter, permission, or business validation errors.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The overall and itemized results of the operation. A successful request does not mean the original operation succeeded. Check Status first.</p>
     */
    @NameInMap("Data")
    public GetModelAsyncResultResponseBodyData data;

    /**
     * <p>The HTTP status code of the current request. The success of the business operation depends on Success and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result description of the request. If the request fails, check this message together with Code and RequestId to locate the issue.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The tracking ID of the current request. Provide this value when troubleshooting API errors. Do not use it as a model ID or an asynchronous query credential.</p>
     * 
     * <strong>example:</strong>
     * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the current request is successful. If the value is false, check Code and Message. If the value is true, you must still check Data.Status to determine the result of the original operation.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetModelAsyncResultResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetModelAsyncResultResponseBody self = new GetModelAsyncResultResponseBody();
        return TeaModel.build(map, self);
    }

    public GetModelAsyncResultResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetModelAsyncResultResponseBody setData(GetModelAsyncResultResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetModelAsyncResultResponseBodyData getData() {
        return this.data;
    }

    public GetModelAsyncResultResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetModelAsyncResultResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetModelAsyncResultResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetModelAsyncResultResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetModelAsyncResultResponseBodyDataApprovalInfo extends TeaModel {
        /**
         * <p>The ID of the current approval application, used to locate the approval ticket. Do not use it as SubmissionId.</p>
         * 
         * <strong>example:</strong>
         * <p>10002</p>
         */
        @NameInMap("ApplyId")
        public Long applyId;

        /**
         * <p>The approval status. Valid values:</p>
         * <ul>
         * <li>WAITING_APPROVAL: Pending approval.</li>
         * <li>APPROVED: Approved.</li>
         * <li>REJECTED: Rejected.</li>
         * <li>REVOKED: Revoked.</li>
         * <li>FAILED: Approval failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>APPROVED</p>
         */
        @NameInMap("ApprovalStatus")
        public String approvalStatus;

        /**
         * <p>The approval type. A value of OBJECT_CODE_REVIEW indicates object code review.</p>
         * 
         * <strong>example:</strong>
         * <p>OBJECT_CODE_REVIEW</p>
         */
        @NameInMap("ApprovalType")
        public String approvalType;

        /**
         * <p>The ID of the approval flow, used to locate the review process. To query the current operation, pass the original SubmissionId.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("FlowId")
        public Long flowId;

        public static GetModelAsyncResultResponseBodyDataApprovalInfo build(java.util.Map<String, ?> map) throws Exception {
            GetModelAsyncResultResponseBodyDataApprovalInfo self = new GetModelAsyncResultResponseBodyDataApprovalInfo();
            return TeaModel.build(map, self);
        }

        public GetModelAsyncResultResponseBodyDataApprovalInfo setApplyId(Long applyId) {
            this.applyId = applyId;
            return this;
        }
        public Long getApplyId() {
            return this.applyId;
        }

        public GetModelAsyncResultResponseBodyDataApprovalInfo setApprovalStatus(String approvalStatus) {
            this.approvalStatus = approvalStatus;
            return this;
        }
        public String getApprovalStatus() {
            return this.approvalStatus;
        }

        public GetModelAsyncResultResponseBodyDataApprovalInfo setApprovalType(String approvalType) {
            this.approvalType = approvalType;
            return this;
        }
        public String getApprovalType() {
            return this.approvalType;
        }

        public GetModelAsyncResultResponseBodyDataApprovalInfo setFlowId(Long flowId) {
            this.flowId = flowId;
            return this;
        }
        public Long getFlowId() {
            return this.flowId;
        }

    }

    public static class GetModelAsyncResultResponseBodyDataItems extends TeaModel {
        /**
         * <p>The error code for the item. If the value is NONE_DEPENDENCY, NODE_NOT_FOUND, or LACK_DEPENDENCY, check the upstream nodes and dependency configurations. For other errors, troubleshoot based on ErrorMessage.</p>
         * 
         * <strong>example:</strong>
         * <p>NONE_DEPENDENCY</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The details of the failure, interruption, or warning for the object. After fixing the issue, retry only for the objects that need processing.</p>
         * 
         * <strong>example:</strong>
         * <p>Configure at least one valid upstream dependency node for the current cycle</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The original object ID of the current operation. When operating on metrics or business filters, this is the corresponding metric or filter ID. For batch operations, use this field to match the input.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The ID string of the published object. This may be empty during submission, and multiple metrics may share the same published object. For offline or deletion operations, this corresponds to the model ID. Use ModelId to match the original input.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("ObjectId")
        public String objectId;

        /**
         * <p>The object type. Valid values: DIM_LOGICAL_TABLE (dimension table), FCT_LOGICAL_TABLE (fact table), SUMMARY_LOGICAL_TABLE (aggregate table), ATOM_INDEX (atomic metric), BIZ_CONDITION (business filter), and DERIVED_INDEX (derived metric). Submitting an existing calculated metric may return CALC_DERIVED_INDEX. Submitting an existing expert mode metric may return DOMAIN_SUMMARY_TABLE or UNIT_SUMMARY_TABLE. Automatically calculated metrics created in batches are processed as DERIVED_INDEX.</p>
         * 
         * <strong>example:</strong>
         * <p>DIM_LOGICAL_TABLE</p>
         */
        @NameInMap("ObjectType")
        public String objectType;

        /**
         * <p>For offline, deletion, enumeration or virtual dimension submission, and derived metric submission, only RUNNING, SUCCESS, and FAILED are returned. Other submissions may also return WARNING or INTERRUPTED. Table submissions that involve approval may also return WAITING_APPROVAL, REJECTED, and REVOKED.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("Status")
        public String status;

        public static GetModelAsyncResultResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            GetModelAsyncResultResponseBodyDataItems self = new GetModelAsyncResultResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public GetModelAsyncResultResponseBodyDataItems setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public GetModelAsyncResultResponseBodyDataItems setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public GetModelAsyncResultResponseBodyDataItems setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetModelAsyncResultResponseBodyDataItems setObjectId(String objectId) {
            this.objectId = objectId;
            return this;
        }
        public String getObjectId() {
            return this.objectId;
        }

        public GetModelAsyncResultResponseBodyDataItems setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public GetModelAsyncResultResponseBodyDataItems setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class GetModelAsyncResultResponseBodyData extends TeaModel {
        /**
         * <p>Returned when a common dimension or fact table submission involves code review. Submissions of metrics and business filters, as well as offline and deletion operations, do not require approval. After approval is granted, you must still query the final status of the operation.</p>
         */
        @NameInMap("ApprovalInfo")
        public GetModelAsyncResultResponseBodyDataApprovalInfo approvalInfo;

        /**
         * <p>The number of failed objects, including those with FAILED, REJECTED, and REVOKED statuses. If the operation is not complete, the sum of successful and failed objects may be less than the total count.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("FailedCount")
        public Integer failedCount;

        /**
         * <p>The details returned by operation object. For batch operations, match the input IDs by ModelId and check the status and errors item by item.</p>
         */
        @NameInMap("Items")
        public java.util.List<GetModelAsyncResultResponseBodyDataItems> items;

        /**
         * <p>Returned only for submission operations. A value of true indicates that the submission must still be published to the production environment after it succeeds. A value of false indicates that no separate publishing is required. Omitted for offline and deletion operations.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("PublishRequired")
        public Boolean publishRequired;

        /**
         * <p>For a single object, this is consistent with the Status of the item in Items. Valid values: RUNNING, SUCCESS, and FAILED. Depending on the submission scenario, WARNING and INTERRUPTED may also be returned. For table submissions that involve approval, WAITING_APPROVAL, REJECTED, and REVOKED may also be returned. For multiple objects, only RUNNING (processing), SUCCESS (all successful), FAILED (all failed), or PARTIAL_SUCCESS (partially successful) is returned. Check the details by ModelId.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The number of successful objects, including those with SUCCESS and WARNING statuses. Check the warning messages.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("SuccessCount")
        public Integer successCount;

        /**
         * <p>The number of objects involved in the current operation, including objects that have not finished processing.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static GetModelAsyncResultResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetModelAsyncResultResponseBodyData self = new GetModelAsyncResultResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetModelAsyncResultResponseBodyData setApprovalInfo(GetModelAsyncResultResponseBodyDataApprovalInfo approvalInfo) {
            this.approvalInfo = approvalInfo;
            return this;
        }
        public GetModelAsyncResultResponseBodyDataApprovalInfo getApprovalInfo() {
            return this.approvalInfo;
        }

        public GetModelAsyncResultResponseBodyData setFailedCount(Integer failedCount) {
            this.failedCount = failedCount;
            return this;
        }
        public Integer getFailedCount() {
            return this.failedCount;
        }

        public GetModelAsyncResultResponseBodyData setItems(java.util.List<GetModelAsyncResultResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<GetModelAsyncResultResponseBodyDataItems> getItems() {
            return this.items;
        }

        public GetModelAsyncResultResponseBodyData setPublishRequired(Boolean publishRequired) {
            this.publishRequired = publishRequired;
            return this;
        }
        public Boolean getPublishRequired() {
            return this.publishRequired;
        }

        public GetModelAsyncResultResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetModelAsyncResultResponseBodyData setSuccessCount(Integer successCount) {
            this.successCount = successCount;
            return this;
        }
        public Integer getSuccessCount() {
            return this.successCount;
        }

        public GetModelAsyncResultResponseBodyData setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
