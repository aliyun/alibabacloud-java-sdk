// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListCrossCloudImportPipelineRunItemsResponseBody extends TeaModel {
    /**
     * <p>The response data.</p>
     */
    @NameInMap("Data")
    public ListCrossCloudImportPipelineRunItemsResponseBodyData data;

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

    public static ListCrossCloudImportPipelineRunItemsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListCrossCloudImportPipelineRunItemsResponseBody self = new ListCrossCloudImportPipelineRunItemsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListCrossCloudImportPipelineRunItemsResponseBody setData(ListCrossCloudImportPipelineRunItemsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListCrossCloudImportPipelineRunItemsResponseBodyData getData() {
        return this.data;
    }

    public ListCrossCloudImportPipelineRunItemsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListCrossCloudImportPipelineRunItemsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListCrossCloudImportPipelineRunItemsResponseBodyDataPipelineRunItems extends TeaModel {
        /**
         * <p>The type of the change.</p>
         * 
         * <strong>example:</strong>
         * <p>UPDATE</p>
         */
        @NameInMap("ChangeType")
        public String changeType;

        /**
         * <p>The error code returned when the operation fails.</p>
         * 
         * <strong>example:</strong>
         * <p>DeploymentFailed</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The error message returned when the operation fails.</p>
         * 
         * <strong>example:</strong>
         * <p>Deployment failed</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The ID of the object in the destination workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>8600000000000000001</p>
         */
        @NameInMap("ObjectId")
        public String objectId;

        /**
         * <p>The name of the object.</p>
         * 
         * <strong>example:</strong>
         * <p>Premium statistics</p>
         */
        @NameInMap("ObjectName")
        public String objectName;

        /**
         * <p>The registered name of the node type.</p>
         * 
         * <strong>example:</strong>
         * <p>ODPS_SQL</p>
         */
        @NameInMap("ObjectType")
        public String objectType;

        /**
         * <p>The release status of the object in the destination workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>Success</p>
         */
        @NameInMap("Status")
        public String status;

        public static ListCrossCloudImportPipelineRunItemsResponseBodyDataPipelineRunItems build(java.util.Map<String, ?> map) throws Exception {
            ListCrossCloudImportPipelineRunItemsResponseBodyDataPipelineRunItems self = new ListCrossCloudImportPipelineRunItemsResponseBodyDataPipelineRunItems();
            return TeaModel.build(map, self);
        }

        public ListCrossCloudImportPipelineRunItemsResponseBodyDataPipelineRunItems setChangeType(String changeType) {
            this.changeType = changeType;
            return this;
        }
        public String getChangeType() {
            return this.changeType;
        }

        public ListCrossCloudImportPipelineRunItemsResponseBodyDataPipelineRunItems setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public ListCrossCloudImportPipelineRunItemsResponseBodyDataPipelineRunItems setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public ListCrossCloudImportPipelineRunItemsResponseBodyDataPipelineRunItems setObjectId(String objectId) {
            this.objectId = objectId;
            return this;
        }
        public String getObjectId() {
            return this.objectId;
        }

        public ListCrossCloudImportPipelineRunItemsResponseBodyDataPipelineRunItems setObjectName(String objectName) {
            this.objectName = objectName;
            return this;
        }
        public String getObjectName() {
            return this.objectName;
        }

        public ListCrossCloudImportPipelineRunItemsResponseBodyDataPipelineRunItems setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public ListCrossCloudImportPipelineRunItemsResponseBodyDataPipelineRunItems setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class ListCrossCloudImportPipelineRunItemsResponseBodyData extends TeaModel {
        /**
         * <p>The page number. Pages start from 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNumber")
        public Integer pageNumber;

        /**
         * <p>The number of entries per page. Valid values: 1 to 100. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The release items generated at the destination.</p>
         */
        @NameInMap("PipelineRunItems")
        public java.util.List<ListCrossCloudImportPipelineRunItemsResponseBodyDataPipelineRunItems> pipelineRunItems;

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>req-cross-cloud</p>
         */
        @NameInMap("RequestId")
        public String requestId;

        /**
         * <p>The total number of records that meet the conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListCrossCloudImportPipelineRunItemsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListCrossCloudImportPipelineRunItemsResponseBodyData self = new ListCrossCloudImportPipelineRunItemsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListCrossCloudImportPipelineRunItemsResponseBodyData setPageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Integer getPageNumber() {
            return this.pageNumber;
        }

        public ListCrossCloudImportPipelineRunItemsResponseBodyData setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListCrossCloudImportPipelineRunItemsResponseBodyData setPipelineRunItems(java.util.List<ListCrossCloudImportPipelineRunItemsResponseBodyDataPipelineRunItems> pipelineRunItems) {
            this.pipelineRunItems = pipelineRunItems;
            return this;
        }
        public java.util.List<ListCrossCloudImportPipelineRunItemsResponseBodyDataPipelineRunItems> getPipelineRunItems() {
            return this.pipelineRunItems;
        }

        public ListCrossCloudImportPipelineRunItemsResponseBodyData setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public ListCrossCloudImportPipelineRunItemsResponseBodyData setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
