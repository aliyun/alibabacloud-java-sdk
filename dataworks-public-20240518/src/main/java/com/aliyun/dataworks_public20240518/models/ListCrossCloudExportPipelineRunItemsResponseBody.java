// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListCrossCloudExportPipelineRunItemsResponseBody extends TeaModel {
    /**
     * <p>The response data.</p>
     */
    @NameInMap("Data")
    public ListCrossCloudExportPipelineRunItemsResponseBodyData data;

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

    public static ListCrossCloudExportPipelineRunItemsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListCrossCloudExportPipelineRunItemsResponseBody self = new ListCrossCloudExportPipelineRunItemsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListCrossCloudExportPipelineRunItemsResponseBody setData(ListCrossCloudExportPipelineRunItemsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListCrossCloudExportPipelineRunItemsResponseBodyData getData() {
        return this.data;
    }

    public ListCrossCloudExportPipelineRunItemsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListCrossCloudExportPipelineRunItemsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListCrossCloudExportPipelineRunItemsResponseBodyDataPipelineRunItems extends TeaModel {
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
         * <p>The ID of the object in the source workspace.</p>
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
         * <p>Premium Statistics</p>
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
         * <p>The source publish version read for the current packaging. This parameter can be empty for offline items.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        @NameInMap("ObjectVersion")
        public String objectVersion;

        /**
         * <p>The packaging status of the object.</p>
         * 
         * <strong>example:</strong>
         * <p>Success</p>
         */
        @NameInMap("Status")
        public String status;

        public static ListCrossCloudExportPipelineRunItemsResponseBodyDataPipelineRunItems build(java.util.Map<String, ?> map) throws Exception {
            ListCrossCloudExportPipelineRunItemsResponseBodyDataPipelineRunItems self = new ListCrossCloudExportPipelineRunItemsResponseBodyDataPipelineRunItems();
            return TeaModel.build(map, self);
        }

        public ListCrossCloudExportPipelineRunItemsResponseBodyDataPipelineRunItems setChangeType(String changeType) {
            this.changeType = changeType;
            return this;
        }
        public String getChangeType() {
            return this.changeType;
        }

        public ListCrossCloudExportPipelineRunItemsResponseBodyDataPipelineRunItems setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public ListCrossCloudExportPipelineRunItemsResponseBodyDataPipelineRunItems setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public ListCrossCloudExportPipelineRunItemsResponseBodyDataPipelineRunItems setObjectId(String objectId) {
            this.objectId = objectId;
            return this;
        }
        public String getObjectId() {
            return this.objectId;
        }

        public ListCrossCloudExportPipelineRunItemsResponseBodyDataPipelineRunItems setObjectName(String objectName) {
            this.objectName = objectName;
            return this;
        }
        public String getObjectName() {
            return this.objectName;
        }

        public ListCrossCloudExportPipelineRunItemsResponseBodyDataPipelineRunItems setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public ListCrossCloudExportPipelineRunItemsResponseBodyDataPipelineRunItems setObjectVersion(String objectVersion) {
            this.objectVersion = objectVersion;
            return this;
        }
        public String getObjectVersion() {
            return this.objectVersion;
        }

        public ListCrossCloudExportPipelineRunItemsResponseBodyDataPipelineRunItems setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class ListCrossCloudExportPipelineRunItemsResponseBodyData extends TeaModel {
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
         * <p>The deployment items that are actually packaged from the source.</p>
         */
        @NameInMap("PipelineRunItems")
        public java.util.List<ListCrossCloudExportPipelineRunItemsResponseBodyDataPipelineRunItems> pipelineRunItems;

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

        public static ListCrossCloudExportPipelineRunItemsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListCrossCloudExportPipelineRunItemsResponseBodyData self = new ListCrossCloudExportPipelineRunItemsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListCrossCloudExportPipelineRunItemsResponseBodyData setPageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Integer getPageNumber() {
            return this.pageNumber;
        }

        public ListCrossCloudExportPipelineRunItemsResponseBodyData setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListCrossCloudExportPipelineRunItemsResponseBodyData setPipelineRunItems(java.util.List<ListCrossCloudExportPipelineRunItemsResponseBodyDataPipelineRunItems> pipelineRunItems) {
            this.pipelineRunItems = pipelineRunItems;
            return this;
        }
        public java.util.List<ListCrossCloudExportPipelineRunItemsResponseBodyDataPipelineRunItems> getPipelineRunItems() {
            return this.pipelineRunItems;
        }

        public ListCrossCloudExportPipelineRunItemsResponseBodyData setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public ListCrossCloudExportPipelineRunItemsResponseBodyData setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
