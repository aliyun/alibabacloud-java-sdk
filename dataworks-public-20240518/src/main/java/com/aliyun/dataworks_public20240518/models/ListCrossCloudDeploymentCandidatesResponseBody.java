// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListCrossCloudDeploymentCandidatesResponseBody extends TeaModel {
    /**
     * <p>The response data.</p>
     */
    @NameInMap("Data")
    public ListCrossCloudDeploymentCandidatesResponseBodyData data;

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

    public static ListCrossCloudDeploymentCandidatesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListCrossCloudDeploymentCandidatesResponseBody self = new ListCrossCloudDeploymentCandidatesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListCrossCloudDeploymentCandidatesResponseBody setData(ListCrossCloudDeploymentCandidatesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListCrossCloudDeploymentCandidatesResponseBodyData getData() {
        return this.data;
    }

    public ListCrossCloudDeploymentCandidatesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListCrossCloudDeploymentCandidatesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListCrossCloudDeploymentCandidatesResponseBodyDataDeploymentCandidates extends TeaModel {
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
         * <p>The source publish baseline version at the time of the query.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        @NameInMap("ObjectVersion")
        public String objectVersion;

        public static ListCrossCloudDeploymentCandidatesResponseBodyDataDeploymentCandidates build(java.util.Map<String, ?> map) throws Exception {
            ListCrossCloudDeploymentCandidatesResponseBodyDataDeploymentCandidates self = new ListCrossCloudDeploymentCandidatesResponseBodyDataDeploymentCandidates();
            return TeaModel.build(map, self);
        }

        public ListCrossCloudDeploymentCandidatesResponseBodyDataDeploymentCandidates setObjectId(String objectId) {
            this.objectId = objectId;
            return this;
        }
        public String getObjectId() {
            return this.objectId;
        }

        public ListCrossCloudDeploymentCandidatesResponseBodyDataDeploymentCandidates setObjectName(String objectName) {
            this.objectName = objectName;
            return this;
        }
        public String getObjectName() {
            return this.objectName;
        }

        public ListCrossCloudDeploymentCandidatesResponseBodyDataDeploymentCandidates setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public ListCrossCloudDeploymentCandidatesResponseBodyDataDeploymentCandidates setObjectVersion(String objectVersion) {
            this.objectVersion = objectVersion;
            return this;
        }
        public String getObjectVersion() {
            return this.objectVersion;
        }

    }

    public static class ListCrossCloudDeploymentCandidatesResponseBodyData extends TeaModel {
        /**
         * <p>The cross-cloud deployment candidates.</p>
         */
        @NameInMap("DeploymentCandidates")
        public java.util.List<ListCrossCloudDeploymentCandidatesResponseBodyDataDeploymentCandidates> deploymentCandidates;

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
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>req-cross-cloud</p>
         */
        @NameInMap("RequestId")
        public String requestId;

        /**
         * <p>The total number of matching records.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListCrossCloudDeploymentCandidatesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListCrossCloudDeploymentCandidatesResponseBodyData self = new ListCrossCloudDeploymentCandidatesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListCrossCloudDeploymentCandidatesResponseBodyData setDeploymentCandidates(java.util.List<ListCrossCloudDeploymentCandidatesResponseBodyDataDeploymentCandidates> deploymentCandidates) {
            this.deploymentCandidates = deploymentCandidates;
            return this;
        }
        public java.util.List<ListCrossCloudDeploymentCandidatesResponseBodyDataDeploymentCandidates> getDeploymentCandidates() {
            return this.deploymentCandidates;
        }

        public ListCrossCloudDeploymentCandidatesResponseBodyData setPageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Integer getPageNumber() {
            return this.pageNumber;
        }

        public ListCrossCloudDeploymentCandidatesResponseBodyData setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListCrossCloudDeploymentCandidatesResponseBodyData setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public ListCrossCloudDeploymentCandidatesResponseBodyData setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
