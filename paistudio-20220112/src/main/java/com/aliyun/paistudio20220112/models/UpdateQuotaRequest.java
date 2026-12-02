// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.paistudio20220112.models;

import com.aliyun.tea.*;

public class UpdateQuotaRequest extends TeaModel {
    /**
     * <p>The configuration of the compute cluster (RNQ Ray cluster) bound to the quota. This parameter is only available for RNQ quotas and will be rejected for common quotas. Modifications are allowed only when no operations are in progress on the quota. Unprovided subfields retain their currently effective configurations.</p>
     */
    @NameInMap("ClusterSpec")
    public UpdateQuotaRequestClusterSpec clusterSpec;

    /**
     * <p>The description of the resource quota.</p>
     * 
     * <strong>example:</strong>
     * <p>this is a test quota</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>Specifies whether to execute the current ClusterSpec change as a rolling upgrade (draining and migrating nodes one by one to the new cluster) instead of the default stop-and-rebuild approach.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("EnableGracefulUpgrade")
    public Boolean enableGracefulUpgrade;

    /**
     * <p>The tuning parameters for the migration process. These parameters are allowed only when EnableGracefulUpgrade is set to true.</p>
     */
    @NameInMap("GracefulUpgradeConfig")
    public UpdateQuotaRequestGracefulUpgradeConfig gracefulUpgradeConfig;

    /**
     * <p>The list of user-defined labels. This is a full update.</p>
     */
    @NameInMap("Labels")
    public java.util.List<Label> labels;

    /**
     * <p>Specifies whether to propagate the default GPU driver configuration to child quotas.</p>
     */
    @NameInMap("PropagateDefaultGPUDriver")
    public Boolean propagateDefaultGPUDriver;

    /**
     * <p>The queuing strategy for tasks in the quota.</p>
     * 
     * <strong>example:</strong>
     * <p>PaiStrategyIntelligent</p>
     */
    @NameInMap("QueueStrategy")
    public String queueStrategy;

    /**
     * <p>The resource quota configuration.</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("QuotaConfig")
    public QuotaConfig quotaConfig;

    /**
     * <p>The name of the resource quota.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("QuotaName")
    public String quotaName;

    public static UpdateQuotaRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateQuotaRequest self = new UpdateQuotaRequest();
        return TeaModel.build(map, self);
    }

    public UpdateQuotaRequest setClusterSpec(UpdateQuotaRequestClusterSpec clusterSpec) {
        this.clusterSpec = clusterSpec;
        return this;
    }
    public UpdateQuotaRequestClusterSpec getClusterSpec() {
        return this.clusterSpec;
    }

    public UpdateQuotaRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateQuotaRequest setEnableGracefulUpgrade(Boolean enableGracefulUpgrade) {
        this.enableGracefulUpgrade = enableGracefulUpgrade;
        return this;
    }
    public Boolean getEnableGracefulUpgrade() {
        return this.enableGracefulUpgrade;
    }

    public UpdateQuotaRequest setGracefulUpgradeConfig(UpdateQuotaRequestGracefulUpgradeConfig gracefulUpgradeConfig) {
        this.gracefulUpgradeConfig = gracefulUpgradeConfig;
        return this;
    }
    public UpdateQuotaRequestGracefulUpgradeConfig getGracefulUpgradeConfig() {
        return this.gracefulUpgradeConfig;
    }

    public UpdateQuotaRequest setLabels(java.util.List<Label> labels) {
        this.labels = labels;
        return this;
    }
    public java.util.List<Label> getLabels() {
        return this.labels;
    }

    public UpdateQuotaRequest setPropagateDefaultGPUDriver(Boolean propagateDefaultGPUDriver) {
        this.propagateDefaultGPUDriver = propagateDefaultGPUDriver;
        return this;
    }
    public Boolean getPropagateDefaultGPUDriver() {
        return this.propagateDefaultGPUDriver;
    }

    public UpdateQuotaRequest setQueueStrategy(String queueStrategy) {
        this.queueStrategy = queueStrategy;
        return this;
    }
    public String getQueueStrategy() {
        return this.queueStrategy;
    }

    public UpdateQuotaRequest setQuotaConfig(QuotaConfig quotaConfig) {
        this.quotaConfig = quotaConfig;
        return this;
    }
    public QuotaConfig getQuotaConfig() {
        return this.quotaConfig;
    }

    public UpdateQuotaRequest setQuotaName(String quotaName) {
        this.quotaName = quotaName;
        return this;
    }
    public String getQuotaName() {
        return this.quotaName;
    }

    public static class UpdateQuotaRequestClusterSpec extends TeaModel {
        /**
         * <p>The cluster type. Currently, only RayCluster is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>RayCluster</p>
         */
        @NameInMap("ClusterType")
        public String clusterType;

        /**
         * <p>The list of data sources mounted to the cluster. This parameter uses full replacement semantics: omitting it keeps the current state, while passing an empty array clears the list. Each element is a JSON object string containing either DataSourceId or Uri (one is required and they are mutually exclusive) and an optional MountPath.</p>
         */
        @NameInMap("DataSources")
        public java.util.List<String> dataSources;

        /**
         * <p>The container image used by the Ray cluster. If explicitly provided, the cluster switches to this image. If left empty and the data source remains unchanged, and if GetQuota returns UpgradeAvailable=true, this update is considered an upgrade to the platform default image. To keep the current image, explicitly pass the current value.</p>
         * 
         * <strong>example:</strong>
         * <p>dsw-registry-vpc.ap-southeast-1.cr.aliyuncs.com/pai-common/ray-runtime</p>
         */
        @NameInMap("Image")
        public String image;

        public static UpdateQuotaRequestClusterSpec build(java.util.Map<String, ?> map) throws Exception {
            UpdateQuotaRequestClusterSpec self = new UpdateQuotaRequestClusterSpec();
            return TeaModel.build(map, self);
        }

        public UpdateQuotaRequestClusterSpec setClusterType(String clusterType) {
            this.clusterType = clusterType;
            return this;
        }
        public String getClusterType() {
            return this.clusterType;
        }

        public UpdateQuotaRequestClusterSpec setDataSources(java.util.List<String> dataSources) {
            this.dataSources = dataSources;
            return this;
        }
        public java.util.List<String> getDataSources() {
            return this.dataSources;
        }

        public UpdateQuotaRequestClusterSpec setImage(String image) {
            this.image = image;
            return this;
        }
        public String getImage() {
            return this.image;
        }

    }

    public static class UpdateQuotaRequestGracefulUpgradeConfig extends TeaModel {
        /**
         * <p>The maximum timeout for draining a single Ray node. After the timeout, the node is directly scaled down, which does not cause the upgrade to fail.</p>
         * 
         * <strong>example:</strong>
         * <p>3600</p>
         */
        @NameInMap("DrainTimeoutSeconds")
        public Long drainTimeoutSeconds;

        /**
         * <p>The migration window width, which is the maximum number of workers in the old cluster that can be in an unavailable state (draining or drained and pending removal) simultaneously. This represents the number of nodes migrated in parallel.</p>
         * 
         * <strong>example:</strong>
         * <p>25%</p>
         */
        @NameInMap("MaxUnavailable")
        public String maxUnavailable;

        /**
         * <p>The number of workers in the old cluster kept in a schedulable state while waiting for residual Ray tasks in the old cluster to complete.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("TaskDrainReserveWorkers")
        public Long taskDrainReserveWorkers;

        public static UpdateQuotaRequestGracefulUpgradeConfig build(java.util.Map<String, ?> map) throws Exception {
            UpdateQuotaRequestGracefulUpgradeConfig self = new UpdateQuotaRequestGracefulUpgradeConfig();
            return TeaModel.build(map, self);
        }

        public UpdateQuotaRequestGracefulUpgradeConfig setDrainTimeoutSeconds(Long drainTimeoutSeconds) {
            this.drainTimeoutSeconds = drainTimeoutSeconds;
            return this;
        }
        public Long getDrainTimeoutSeconds() {
            return this.drainTimeoutSeconds;
        }

        public UpdateQuotaRequestGracefulUpgradeConfig setMaxUnavailable(String maxUnavailable) {
            this.maxUnavailable = maxUnavailable;
            return this;
        }
        public String getMaxUnavailable() {
            return this.maxUnavailable;
        }

        public UpdateQuotaRequestGracefulUpgradeConfig setTaskDrainReserveWorkers(Long taskDrainReserveWorkers) {
            this.taskDrainReserveWorkers = taskDrainReserveWorkers;
            return this;
        }
        public Long getTaskDrainReserveWorkers() {
            return this.taskDrainReserveWorkers;
        }

    }

}
