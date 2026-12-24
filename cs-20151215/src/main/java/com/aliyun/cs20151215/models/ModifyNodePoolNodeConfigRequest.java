// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cs20151215.models;

import com.aliyun.tea.*;

public class ModifyNodePoolNodeConfigRequest extends TeaModel {
    /**
     * <p>The containerd runtime configuration.</p>
     */
    @NameInMap("containerd_config")
    public ContainerdConfig containerdConfig;

    /**
     * <p>The kubelet parameter settings.</p>
     */
    @NameInMap("kubelet_config")
    public KubeletConfig kubeletConfig;

    /**
     * <p>The list of specified nodes to upgrade.</p>
     */
    @NameInMap("node_names")
    public java.util.List<String> nodeNames;

    /**
     * <p>The operating system parameter settings.</p>
     */
    @NameInMap("os_config")
    public ModifyNodePoolNodeConfigRequestOsConfig osConfig;

    /**
     * <p>The rolling update configuration.</p>
     */
    @NameInMap("rolling_policy")
    public ModifyNodePoolNodeConfigRequestRollingPolicy rollingPolicy;

    public static ModifyNodePoolNodeConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyNodePoolNodeConfigRequest self = new ModifyNodePoolNodeConfigRequest();
        return TeaModel.build(map, self);
    }

    public ModifyNodePoolNodeConfigRequest setContainerdConfig(ContainerdConfig containerdConfig) {
        this.containerdConfig = containerdConfig;
        return this;
    }
    public ContainerdConfig getContainerdConfig() {
        return this.containerdConfig;
    }

    public ModifyNodePoolNodeConfigRequest setKubeletConfig(KubeletConfig kubeletConfig) {
        this.kubeletConfig = kubeletConfig;
        return this;
    }
    public KubeletConfig getKubeletConfig() {
        return this.kubeletConfig;
    }

    public ModifyNodePoolNodeConfigRequest setNodeNames(java.util.List<String> nodeNames) {
        this.nodeNames = nodeNames;
        return this;
    }
    public java.util.List<String> getNodeNames() {
        return this.nodeNames;
    }

    public ModifyNodePoolNodeConfigRequest setOsConfig(ModifyNodePoolNodeConfigRequestOsConfig osConfig) {
        this.osConfig = osConfig;
        return this;
    }
    public ModifyNodePoolNodeConfigRequestOsConfig getOsConfig() {
        return this.osConfig;
    }

    public ModifyNodePoolNodeConfigRequest setRollingPolicy(ModifyNodePoolNodeConfigRequestRollingPolicy rollingPolicy) {
        this.rollingPolicy = rollingPolicy;
        return this;
    }
    public ModifyNodePoolNodeConfigRequestRollingPolicy getRollingPolicy() {
        return this.rollingPolicy;
    }

    public static class ModifyNodePoolNodeConfigRequestOsConfig extends TeaModel {
        /**
         * <p>The hugepage configuration.</p>
         */
        @NameInMap("hugepage")
        public Hugepage hugepage;

        /**
         * <p>The custom sysctl parameter settings.</p>
         */
        @NameInMap("sysctl")
        public java.util.Map<String, ?> sysctl;

        public static ModifyNodePoolNodeConfigRequestOsConfig build(java.util.Map<String, ?> map) throws Exception {
            ModifyNodePoolNodeConfigRequestOsConfig self = new ModifyNodePoolNodeConfigRequestOsConfig();
            return TeaModel.build(map, self);
        }

        public ModifyNodePoolNodeConfigRequestOsConfig setHugepage(Hugepage hugepage) {
            this.hugepage = hugepage;
            return this;
        }
        public Hugepage getHugepage() {
            return this.hugepage;
        }

        public ModifyNodePoolNodeConfigRequestOsConfig setSysctl(java.util.Map<String, ?> sysctl) {
            this.sysctl = sysctl;
            return this;
        }
        public java.util.Map<String, ?> getSysctl() {
            return this.sysctl;
        }

    }

    public static class ModifyNodePoolNodeConfigRequestRollingPolicy extends TeaModel {
        /**
         * <p>The maximum number of nodes that are allowed to fail during a rolling update. Default value: 0. A value of 0 indicates that the task fails if any node fails. A value greater than 0 indicates that the task fails and stops if the cumulative number of failed nodes exceeds this value.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("max_failed_nodes")
        public Long maxFailedNodes;

        /**
         * <p>Node updates in the node pool are performed in batches. This parameter specifies the maximum number of nodes that can be updated in parallel in each batch.</p>
         * <p>Valid values: 1 to 10.</p>
         * <p>Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("max_parallelism")
        public Long maxParallelism;

        public static ModifyNodePoolNodeConfigRequestRollingPolicy build(java.util.Map<String, ?> map) throws Exception {
            ModifyNodePoolNodeConfigRequestRollingPolicy self = new ModifyNodePoolNodeConfigRequestRollingPolicy();
            return TeaModel.build(map, self);
        }

        public ModifyNodePoolNodeConfigRequestRollingPolicy setMaxFailedNodes(Long maxFailedNodes) {
            this.maxFailedNodes = maxFailedNodes;
            return this;
        }
        public Long getMaxFailedNodes() {
            return this.maxFailedNodes;
        }

        public ModifyNodePoolNodeConfigRequestRollingPolicy setMaxParallelism(Long maxParallelism) {
            this.maxParallelism = maxParallelism;
            return this;
        }
        public Long getMaxParallelism() {
            return this.maxParallelism;
        }

    }

}
