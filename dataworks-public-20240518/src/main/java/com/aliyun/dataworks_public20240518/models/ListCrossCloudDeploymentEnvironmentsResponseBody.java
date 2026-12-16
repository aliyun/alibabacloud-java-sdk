// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListCrossCloudDeploymentEnvironmentsResponseBody extends TeaModel {
    /**
     * <p>The response data.</p>
     */
    @NameInMap("Data")
    public ListCrossCloudDeploymentEnvironmentsResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>req-cross-cloud</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the API request was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ListCrossCloudDeploymentEnvironmentsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListCrossCloudDeploymentEnvironmentsResponseBody self = new ListCrossCloudDeploymentEnvironmentsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListCrossCloudDeploymentEnvironmentsResponseBody setData(ListCrossCloudDeploymentEnvironmentsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListCrossCloudDeploymentEnvironmentsResponseBodyData getData() {
        return this.data;
    }

    public ListCrossCloudDeploymentEnvironmentsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListCrossCloudDeploymentEnvironmentsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListCrossCloudDeploymentEnvironmentsResponseBodyDataDeploymentEnvironments extends TeaModel {
        /**
         * <p>The ID of the cross-cloud deployment environment.</p>
         * 
         * <strong>example:</strong>
         * <p>101</p>
         */
        @NameInMap("DeploymentEnvironmentId")
        public Long deploymentEnvironmentId;

        /**
         * <p>The name of the deployment environment.</p>
         * 
         * <strong>example:</strong>
         * <p>SIT to UAT</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The status of the environment. Only enabled environments are returned.</p>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        @NameInMap("Status")
        public String status;

        public static ListCrossCloudDeploymentEnvironmentsResponseBodyDataDeploymentEnvironments build(java.util.Map<String, ?> map) throws Exception {
            ListCrossCloudDeploymentEnvironmentsResponseBodyDataDeploymentEnvironments self = new ListCrossCloudDeploymentEnvironmentsResponseBodyDataDeploymentEnvironments();
            return TeaModel.build(map, self);
        }

        public ListCrossCloudDeploymentEnvironmentsResponseBodyDataDeploymentEnvironments setDeploymentEnvironmentId(Long deploymentEnvironmentId) {
            this.deploymentEnvironmentId = deploymentEnvironmentId;
            return this;
        }
        public Long getDeploymentEnvironmentId() {
            return this.deploymentEnvironmentId;
        }

        public ListCrossCloudDeploymentEnvironmentsResponseBodyDataDeploymentEnvironments setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListCrossCloudDeploymentEnvironmentsResponseBodyDataDeploymentEnvironments setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class ListCrossCloudDeploymentEnvironmentsResponseBodyData extends TeaModel {
        /**
         * <p>The cross-cloud deployment environments.</p>
         */
        @NameInMap("DeploymentEnvironments")
        public java.util.List<ListCrossCloudDeploymentEnvironmentsResponseBodyDataDeploymentEnvironments> deploymentEnvironments;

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
         * <p>The total number of records that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListCrossCloudDeploymentEnvironmentsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListCrossCloudDeploymentEnvironmentsResponseBodyData self = new ListCrossCloudDeploymentEnvironmentsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListCrossCloudDeploymentEnvironmentsResponseBodyData setDeploymentEnvironments(java.util.List<ListCrossCloudDeploymentEnvironmentsResponseBodyDataDeploymentEnvironments> deploymentEnvironments) {
            this.deploymentEnvironments = deploymentEnvironments;
            return this;
        }
        public java.util.List<ListCrossCloudDeploymentEnvironmentsResponseBodyDataDeploymentEnvironments> getDeploymentEnvironments() {
            return this.deploymentEnvironments;
        }

        public ListCrossCloudDeploymentEnvironmentsResponseBodyData setPageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Integer getPageNumber() {
            return this.pageNumber;
        }

        public ListCrossCloudDeploymentEnvironmentsResponseBodyData setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListCrossCloudDeploymentEnvironmentsResponseBodyData setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public ListCrossCloudDeploymentEnvironmentsResponseBodyData setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
