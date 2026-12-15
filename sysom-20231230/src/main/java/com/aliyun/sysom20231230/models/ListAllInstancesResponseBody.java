// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class ListAllInstancesResponseBody extends TeaModel {
    /**
     * <p>The status code.</p>
     * 
     * <strong>example:</strong>
     * <p>Success</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The returned data.</p>
     */
    @NameInMap("data")
    public java.util.List<ListAllInstancesResponseBodyData> data;

    /**
     * <p>The maximum number of entries to return.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The error message.</p>
     * <ul>
     * <li>If <code>code == Success</code>, this field is empty.</li>
     * <li>Otherwise, this field contains the error message of the request.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>instance not exists</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The pagination token.</p>
     * <blockquote>
     * <p>If this parameter is not empty, more data is available.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>c2f78a783f49457caba6bace6f6f79e4</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>2D693121-C925-5154-8DF6-C09A8B369822</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of query results.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("total")
    public Long total;

    public static ListAllInstancesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAllInstancesResponseBody self = new ListAllInstancesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAllInstancesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListAllInstancesResponseBody setData(java.util.List<ListAllInstancesResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListAllInstancesResponseBodyData> getData() {
        return this.data;
    }

    public ListAllInstancesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAllInstancesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListAllInstancesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAllInstancesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAllInstancesResponseBody setTotal(Long total) {
        this.total = total;
        return this;
    }
    public Long getTotal() {
        return this.total;
    }

    public static class ListAllInstancesResponseBodyDataAttributes extends TeaModel {
        /**
         * <p>The information key.</p>
         * 
         * <strong>example:</strong>
         * <p>sysom</p>
         */
        @NameInMap("infoKey")
        public String infoKey;

        /**
         * <p>The information type.</p>
         * 
         * <strong>example:</strong>
         * <p>instance_tag</p>
         */
        @NameInMap("infoType")
        public String infoType;

        /**
         * <p>The information value.</p>
         * 
         * <strong>example:</strong>
         * <p>diagnosis</p>
         */
        @NameInMap("infoValue")
        public String infoValue;

        public static ListAllInstancesResponseBodyDataAttributes build(java.util.Map<String, ?> map) throws Exception {
            ListAllInstancesResponseBodyDataAttributes self = new ListAllInstancesResponseBodyDataAttributes();
            return TeaModel.build(map, self);
        }

        public ListAllInstancesResponseBodyDataAttributes setInfoKey(String infoKey) {
            this.infoKey = infoKey;
            return this;
        }
        public String getInfoKey() {
            return this.infoKey;
        }

        public ListAllInstancesResponseBodyDataAttributes setInfoType(String infoType) {
            this.infoType = infoType;
            return this;
        }
        public String getInfoType() {
            return this.infoType;
        }

        public ListAllInstancesResponseBodyDataAttributes setInfoValue(String infoValue) {
            this.infoValue = infoValue;
            return this;
        }
        public String getInfoValue() {
            return this.infoValue;
        }

    }

    public static class ListAllInstancesResponseBodyData extends TeaModel {
        /**
         * <p>The agent configuration ID.</p>
         * 
         * <strong>example:</strong>
         * <p>test_id</p>
         */
        @NameInMap("agentConfigId")
        public String agentConfigId;

        /**
         * <p>The agent configuration name.</p>
         * 
         * <strong>example:</strong>
         * <p>test_name</p>
         */
        @NameInMap("agentConfigName")
        public String agentConfigName;

        /**
         * <p>The extended information.</p>
         */
        @NameInMap("attributes")
        public java.util.List<ListAllInstancesResponseBodyDataAttributes> attributes;

        /**
         * <p>The cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>3b24a621-acb3-11ef-8c90-00163e1029af</p>
         */
        @NameInMap("clusterId")
        public String clusterId;

        /**
         * <p>The cluster name.</p>
         * 
         * <strong>example:</strong>
         * <p>zjk_vpc_domain_1</p>
         */
        @NameInMap("clusterName")
        public String clusterName;

        /**
         * <p>The image ID.</p>
         * 
         * <strong>example:</strong>
         * <p>aliyun_3_x64_20G_alibase_20250117.vhd</p>
         */
        @NameInMap("imageId")
        public String imageId;

        /**
         * <p>The installation level.</p>
         * 
         * <strong>example:</strong>
         * <p>Cluster</p>
         */
        @NameInMap("installLevel")
        public String installLevel;

        /**
         * <p>The installation type.</p>
         * 
         * <strong>example:</strong>
         * <p>console</p>
         */
        @NameInMap("installType")
        public String installType;

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp17uabeke9v7n30abm2</p>
         */
        @NameInMap("instanceId")
        public String instanceId;

        /**
         * <p>The instance name.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("instanceName")
        public String instanceName;

        /**
         * <p>The instance type.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs</p>
         */
        @NameInMap("instanceType")
        public String instanceType;

        /**
         * <p>The kernel version.</p>
         * 
         * <strong>example:</strong>
         * <p>5.10.134-18.al8.x86_64</p>
         */
        @NameInMap("kernelVersion")
        public String kernelVersion;

        /**
         * <p>The management level.</p>
         * 
         * <strong>example:</strong>
         * <p>cluster</p>
         */
        @NameInMap("manageLevel")
        public String manageLevel;

        /**
         * <p>The management type.</p>
         * 
         * <strong>example:</strong>
         * <p>managed</p>
         */
        @NameInMap("manageType")
        public String manageType;

        /**
         * <p>The operating system architecture.</p>
         * 
         * <strong>example:</strong>
         * <p>x86_64</p>
         */
        @NameInMap("osArch")
        public String osArch;

        /**
         * <p>The operating system health score.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("osHealthScore")
        public Integer osHealthScore;

        /**
         * <p>The operating system name.</p>
         * 
         * <strong>example:</strong>
         * <p>alios</p>
         */
        @NameInMap("osName")
        public String osName;

        /**
         * <p>The private IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>172.21.172.7</p>
         */
        @NameInMap("privateIp")
        public String privateIp;

        /**
         * <p>The public IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>47.98.215.58</p>
         */
        @NameInMap("publicIp")
        public String publicIp;

        /**
         * <p>The resource group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>3b24a621-acb3-11ef-8c90-00163e1029af</p>
         */
        @NameInMap("resourceGroupId")
        public String resourceGroupId;

        /**
         * <p>The resource group name.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample resource group</p>
         */
        @NameInMap("resourceGroupName")
        public String resourceGroupName;

        /**
         * <p>The running status of the instance. Valid values:</p>
         * <ul>
         * <li><strong>Running</strong>: The instance is running.</li>
         * <li><strong>Offline</strong>: The instance is offline.</li>
         * </ul>
         * <blockquote>
         * <p>An instance in the Offline state indicates that the heartbeat from the node to the SysOM server is lost. It does not mean that the corresponding ECS instance is not running.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("status")
        public String status;

        public static ListAllInstancesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAllInstancesResponseBodyData self = new ListAllInstancesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAllInstancesResponseBodyData setAgentConfigId(String agentConfigId) {
            this.agentConfigId = agentConfigId;
            return this;
        }
        public String getAgentConfigId() {
            return this.agentConfigId;
        }

        public ListAllInstancesResponseBodyData setAgentConfigName(String agentConfigName) {
            this.agentConfigName = agentConfigName;
            return this;
        }
        public String getAgentConfigName() {
            return this.agentConfigName;
        }

        public ListAllInstancesResponseBodyData setAttributes(java.util.List<ListAllInstancesResponseBodyDataAttributes> attributes) {
            this.attributes = attributes;
            return this;
        }
        public java.util.List<ListAllInstancesResponseBodyDataAttributes> getAttributes() {
            return this.attributes;
        }

        public ListAllInstancesResponseBodyData setClusterId(String clusterId) {
            this.clusterId = clusterId;
            return this;
        }
        public String getClusterId() {
            return this.clusterId;
        }

        public ListAllInstancesResponseBodyData setClusterName(String clusterName) {
            this.clusterName = clusterName;
            return this;
        }
        public String getClusterName() {
            return this.clusterName;
        }

        public ListAllInstancesResponseBodyData setImageId(String imageId) {
            this.imageId = imageId;
            return this;
        }
        public String getImageId() {
            return this.imageId;
        }

        public ListAllInstancesResponseBodyData setInstallLevel(String installLevel) {
            this.installLevel = installLevel;
            return this;
        }
        public String getInstallLevel() {
            return this.installLevel;
        }

        public ListAllInstancesResponseBodyData setInstallType(String installType) {
            this.installType = installType;
            return this;
        }
        public String getInstallType() {
            return this.installType;
        }

        public ListAllInstancesResponseBodyData setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListAllInstancesResponseBodyData setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public ListAllInstancesResponseBodyData setInstanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }
        public String getInstanceType() {
            return this.instanceType;
        }

        public ListAllInstancesResponseBodyData setKernelVersion(String kernelVersion) {
            this.kernelVersion = kernelVersion;
            return this;
        }
        public String getKernelVersion() {
            return this.kernelVersion;
        }

        public ListAllInstancesResponseBodyData setManageLevel(String manageLevel) {
            this.manageLevel = manageLevel;
            return this;
        }
        public String getManageLevel() {
            return this.manageLevel;
        }

        public ListAllInstancesResponseBodyData setManageType(String manageType) {
            this.manageType = manageType;
            return this;
        }
        public String getManageType() {
            return this.manageType;
        }

        public ListAllInstancesResponseBodyData setOsArch(String osArch) {
            this.osArch = osArch;
            return this;
        }
        public String getOsArch() {
            return this.osArch;
        }

        public ListAllInstancesResponseBodyData setOsHealthScore(Integer osHealthScore) {
            this.osHealthScore = osHealthScore;
            return this;
        }
        public Integer getOsHealthScore() {
            return this.osHealthScore;
        }

        public ListAllInstancesResponseBodyData setOsName(String osName) {
            this.osName = osName;
            return this;
        }
        public String getOsName() {
            return this.osName;
        }

        public ListAllInstancesResponseBodyData setPrivateIp(String privateIp) {
            this.privateIp = privateIp;
            return this;
        }
        public String getPrivateIp() {
            return this.privateIp;
        }

        public ListAllInstancesResponseBodyData setPublicIp(String publicIp) {
            this.publicIp = publicIp;
            return this;
        }
        public String getPublicIp() {
            return this.publicIp;
        }

        public ListAllInstancesResponseBodyData setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public ListAllInstancesResponseBodyData setResourceGroupName(String resourceGroupName) {
            this.resourceGroupName = resourceGroupName;
            return this;
        }
        public String getResourceGroupName() {
            return this.resourceGroupName;
        }

        public ListAllInstancesResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
