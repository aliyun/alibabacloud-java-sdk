// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CacheCluster extends TeaModel {
    /**
     * <p>The cluster ID.</p>
     * 
     * <strong>example:</strong>
     * <p>dc-wqewqr*****</p>
     */
    @NameInMap("clusterId")
    public String clusterId;

    /**
     * <p>The cluster name.</p>
     * 
     * <strong>example:</strong>
     * <p>cluster_name</p>
     */
    @NameInMap("clusterName")
    public String clusterName;

    /**
     * <p>The creation time.</p>
     * 
     * <strong>example:</strong>
     * <p>1744970111419</p>
     */
    @NameInMap("createdAt")
    public Long createdAt;

    /**
     * <p>The name of the creator.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::[accountId]:root</p>
     */
    @NameInMap("createdBy")
    public String createdBy;

    /**
     * <p>The deployed instance version.</p>
     * 
     * <strong>example:</strong>
     * <p>1.0.0</p>
     */
    @NameInMap("deployInstanceVersion")
    public String deployInstanceVersion;

    /**
     * <p>The deployed options version.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("deployOptionsVersion")
    public Long deployOptionsVersion;

    /**
     * <p>The instance version.</p>
     * 
     * <strong>example:</strong>
     * <p>1.0.0</p>
     */
    @NameInMap("instanceVersion")
    public String instanceVersion;

    /**
     * <p>The cache cluster configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;worker.replicas&quot;:&quot;2&quot;}</p>
     */
    @NameInMap("options")
    public java.util.Map<String, String> options;

    /**
     * <p>The options version.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("optionsVersion")
    public Long optionsVersion;

    /**
     * <p>The cache cluster status. Valid values:</p>
     * <ul>
     * <li>NEW: The cluster is created but not started.</li>
     * <li>STARTING: The cluster is starting.</li>
     * <li>START_FAILED: The cluster failed to start.</li>
     * <li>RUNNING: The cluster is running.</li>
     * <li>PENDING_RESTART: The cluster is pending a restart.</li>
     * <li>PENDING_TERMINATE: The cluster is pending termination.</li>
     * <li>TERMINATING: The cluster is being terminated.</li>
     * <li>TERMINATE_FAILED: The cluster failed to terminate.</li>
     * <li>TERMINATED: The cluster is terminated.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>RUNNING</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The update time.</p>
     * 
     * <strong>example:</strong>
     * <p>1764555848748</p>
     */
    @NameInMap("updatedAt")
    public Long updatedAt;

    /**
     * <p>The name of the updater.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::[accountId]:root</p>
     */
    @NameInMap("updatedBy")
    public String updatedBy;

    /**
     * <p>The list of vSwitches.</p>
     */
    @NameInMap("vSwitches")
    public java.util.List<CacheClusterVSwitches> vSwitches;

    /**
     * <p>VPC ID</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-2ze****</p>
     */
    @NameInMap("vpcId")
    public String vpcId;

    public static CacheCluster build(java.util.Map<String, ?> map) throws Exception {
        CacheCluster self = new CacheCluster();
        return TeaModel.build(map, self);
    }

    public CacheCluster setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public CacheCluster setClusterName(String clusterName) {
        this.clusterName = clusterName;
        return this;
    }
    public String getClusterName() {
        return this.clusterName;
    }

    public CacheCluster setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public Long getCreatedAt() {
        return this.createdAt;
    }

    public CacheCluster setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }
    public String getCreatedBy() {
        return this.createdBy;
    }

    public CacheCluster setDeployInstanceVersion(String deployInstanceVersion) {
        this.deployInstanceVersion = deployInstanceVersion;
        return this;
    }
    public String getDeployInstanceVersion() {
        return this.deployInstanceVersion;
    }

    public CacheCluster setDeployOptionsVersion(Long deployOptionsVersion) {
        this.deployOptionsVersion = deployOptionsVersion;
        return this;
    }
    public Long getDeployOptionsVersion() {
        return this.deployOptionsVersion;
    }

    public CacheCluster setInstanceVersion(String instanceVersion) {
        this.instanceVersion = instanceVersion;
        return this;
    }
    public String getInstanceVersion() {
        return this.instanceVersion;
    }

    public CacheCluster setOptions(java.util.Map<String, String> options) {
        this.options = options;
        return this;
    }
    public java.util.Map<String, String> getOptions() {
        return this.options;
    }

    public CacheCluster setOptionsVersion(Long optionsVersion) {
        this.optionsVersion = optionsVersion;
        return this;
    }
    public Long getOptionsVersion() {
        return this.optionsVersion;
    }

    public CacheCluster setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public CacheCluster setUpdatedAt(Long updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public Long getUpdatedAt() {
        return this.updatedAt;
    }

    public CacheCluster setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
        return this;
    }
    public String getUpdatedBy() {
        return this.updatedBy;
    }

    public CacheCluster setVSwitches(java.util.List<CacheClusterVSwitches> vSwitches) {
        this.vSwitches = vSwitches;
        return this;
    }
    public java.util.List<CacheClusterVSwitches> getVSwitches() {
        return this.vSwitches;
    }

    public CacheCluster setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

    public static class CacheClusterVSwitches extends TeaModel {
        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1thxw8sgypzj2j*****</p>
         */
        @NameInMap("vSwitchId")
        public String vSwitchId;

        /**
         * <p>The zone of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-e</p>
         */
        @NameInMap("zone")
        public String zone;

        public static CacheClusterVSwitches build(java.util.Map<String, ?> map) throws Exception {
            CacheClusterVSwitches self = new CacheClusterVSwitches();
            return TeaModel.build(map, self);
        }

        public CacheClusterVSwitches setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public CacheClusterVSwitches setZone(String zone) {
            this.zone = zone;
            return this;
        }
        public String getZone() {
            return this.zone;
        }

    }

}
