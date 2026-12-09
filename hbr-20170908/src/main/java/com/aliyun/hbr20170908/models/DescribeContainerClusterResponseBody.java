// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class DescribeContainerClusterResponseBody extends TeaModel {
    /**
     * <p>The list of clusters.</p>
     */
    @NameInMap("Clusters")
    public java.util.List<DescribeContainerClusterResponseBodyClusters> clusters;

    /**
     * <p>The return code. A value of 200 indicates success.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The return message. If the request is successful, &quot;successful&quot; is returned. If an error occurs, the corresponding error message is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. Valid values: 1 to 99. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>CC94B755-C3C2-5B9D-BD77-E0FE819A4DB2</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li>true: The request is successful.</li>
     * <li>false: The request fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>8</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static DescribeContainerClusterResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeContainerClusterResponseBody self = new DescribeContainerClusterResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeContainerClusterResponseBody setClusters(java.util.List<DescribeContainerClusterResponseBodyClusters> clusters) {
        this.clusters = clusters;
        return this;
    }
    public java.util.List<DescribeContainerClusterResponseBodyClusters> getClusters() {
        return this.clusters;
    }

    public DescribeContainerClusterResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeContainerClusterResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeContainerClusterResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeContainerClusterResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeContainerClusterResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeContainerClusterResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DescribeContainerClusterResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeContainerClusterResponseBodyClusters extends TeaModel {
        /**
         * <p>The client status. Valid values:</p>
         * <ul>
         * <li><strong>MISS</strong>: Disconnected.</li>
         * <li><strong>UNKNOWN</strong>: Unknown.</li>
         * <li><strong>READY</strong>: Ready.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("AgentStatus")
        public String agentStatus;

        /**
         * <p>The cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cl-0006gwppd0jtttpmb0ri</p>
         */
        @NameInMap("ClusterId")
        public String clusterId;

        /**
         * <p>The cluster type. Only ACK is supported, which indicates a container cluster in Container Service for Kubernetes.</p>
         * 
         * <strong>example:</strong>
         * <p>ACK</p>
         */
        @NameInMap("ClusterType")
        public String clusterType;

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>description ack pv backup</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The cluster identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>c5bbd0931a30947f4ab85efd19380a72d</p>
         */
        @NameInMap("Identifier")
        public String identifier;

        /**
         * <p>The cluster name.</p>
         * 
         * <strong>example:</strong>
         * <p>ack_pv_backup_location</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The network type. Valid values:</p>
         * <ul>
         * <li><strong>CLASSIC</strong>: Classic network.</li>
         * <li><strong>VPC</strong>: VPC.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>VPC</p>
         */
        @NameInMap("NetworkType")
        public String networkType;

        /**
         * <p>The cluster token, which is used to register the Hybrid Backup Recovery (HBR) client in the cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJhY2Nvd******A/VnZpgXQC5A==</p>
         */
        @NameInMap("Token")
        public String token;

        public static DescribeContainerClusterResponseBodyClusters build(java.util.Map<String, ?> map) throws Exception {
            DescribeContainerClusterResponseBodyClusters self = new DescribeContainerClusterResponseBodyClusters();
            return TeaModel.build(map, self);
        }

        public DescribeContainerClusterResponseBodyClusters setAgentStatus(String agentStatus) {
            this.agentStatus = agentStatus;
            return this;
        }
        public String getAgentStatus() {
            return this.agentStatus;
        }

        public DescribeContainerClusterResponseBodyClusters setClusterId(String clusterId) {
            this.clusterId = clusterId;
            return this;
        }
        public String getClusterId() {
            return this.clusterId;
        }

        public DescribeContainerClusterResponseBodyClusters setClusterType(String clusterType) {
            this.clusterType = clusterType;
            return this;
        }
        public String getClusterType() {
            return this.clusterType;
        }

        public DescribeContainerClusterResponseBodyClusters setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DescribeContainerClusterResponseBodyClusters setIdentifier(String identifier) {
            this.identifier = identifier;
            return this;
        }
        public String getIdentifier() {
            return this.identifier;
        }

        public DescribeContainerClusterResponseBodyClusters setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeContainerClusterResponseBodyClusters setNetworkType(String networkType) {
            this.networkType = networkType;
            return this;
        }
        public String getNetworkType() {
            return this.networkType;
        }

        public DescribeContainerClusterResponseBodyClusters setToken(String token) {
            this.token = token;
            return this;
        }
        public String getToken() {
            return this.token;
        }

    }

}
