// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cs20151215.models;

import com.aliyun.tea.*;

public class AttachInstancesRequest extends TeaModel {
    /**
     * <p>The CPU management policy for the node. The following two policies are supported when the cluster version is 1.12.6 or later:</p>
     * <ul>
     * <li><code>static</code>: Allows you to enhance CPU affinity and exclusivity for pods with specific resource characteristics on the node.</li>
     * <li><code>none</code>: Enables the existing default CPU affinity scheme.</li>
     * </ul>
     * <p>Default value: <code>none</code>.</p>
     * <blockquote>
     * <p>This parameter is not supported if <code>nodepool_id</code> is specified.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>none</p>
     */
    @NameInMap("cpu_policy")
    public String cpuPolicy;

    /**
     * <p><strong>[Deprecated]</strong> Use <code>format_disk_option</code> instead.</p>
     * <ul>
     * <li><code>true</code>: Equivalent to setting <code>format_disk_option</code> to <code>DataDisk</code>.</li>
     * <li><code>false</code>: Equivalent to setting <code>format_disk_option</code> to <code>SystemDisk</code>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("format_disk")
    @Deprecated
    public Boolean formatDisk;

    /**
     * <p>The disk formatting method. This parameter is mutually exclusive with <code>format_disk</code> set to <code>true</code>. Valid values:</p>
     * <ul>
     * <li><code>SystemDisk</code>: No additional initialization is performed. Container runtime data is stored on the system cloud disk or any disk that is already mounted to the relevant directory during import.</li>
     * <li><code>DataDisk</code>: If a data cloud disk or local disk is mounted, the last disk is formatted and mounted to store container runtime data.</li>
     * <li><code>NodePoolDiskConfig</code>: Initializes data cloud disks based on the configuration of the imported node pool. Cloud disks and elastic ephemeral disks are matched based on the <code>disk_name</code> field of the node pool and the <code>DiskName</code> field of the block storage. Local disks are matched sequentially based on the PCI address order. Node pool configurations that do not match any disk are ignored. You must specify <code>nodepool_id</code> when you use this option.</li>
     * </ul>
     * <blockquote>
     * <p>Warning: The <code>DataDisk</code> option is retained only for historical compatibility and is strongly discouraged.
     * This option uses the last disk in lexicographical order of device names under <code>/dev</code> (NVMe is preferred). Note that nvme9 takes precedence over nvme10. Operating systems with newer kernels such as Alinux 4 cannot guarantee a stable device order.</p>
     * </blockquote>
     * <p>Disks with recognizable file systems during import skip the formatting step and are directly mounted.</p>
     * 
     * <strong>example:</strong>
     * <p>NodePoolDiskConfig</p>
     */
    @NameInMap("format_disk_option")
    public String formatDiskOption;

    /**
     * <p>The custom image ID.</p>
     * <ul>
     * <li><p>If you specify a custom image ID, the system cloud disk image of the instance is replaced with the custom image.</p>
     * </li>
     * <li><p>If you do not specify this parameter, the default system image is used.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p>This parameter is not supported if <code>nodepool_id</code> is specified.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>aliyun_2_1903_x64_20G_alibase_20200529.vhd</p>
     */
    @NameInMap("image_id")
    public String imageId;

    /**
     * <p>The list of ECS instances to be added.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("instances")
    public java.util.List<String> instances;

    /**
     * <p>Specifies whether the node to be added is an edge node, which is an ENS node. Valid values:</p>
     * <ul>
     * <li><p><code>true</code>: The node to be added is an edge node.</p>
     * </li>
     * <li><p><code>false</code>: The node to be added is not an edge node.</p>
     * </li>
     * </ul>
     * <p>Default value: <code>false</code>.</p>
     * <blockquote>
     * <p>If the node is an edge node, you must set this parameter to <code>true</code> to identify the node type as an ENS node.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("is_edge_worker")
    public Boolean isEdgeWorker;

    /**
     * <p>Specifies whether to retain the original instance name. Valid values:</p>
     * <ul>
     * <li><p><code>true</code>: Retains the instance name.</p>
     * </li>
     * <li><p><code>false</code>: Does not retain the instance name.</p>
     * </li>
     * </ul>
     * <p>Default value: <code>false</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("keep_instance_name")
    public Boolean keepInstanceName;

    /**
     * <p>The name of the key pair for the instances to be added. You can specify either the key_pair or password parameter, or leave both empty.</p>
     * <blockquote>
     * <p>This parameter is not supported if <code>nodepool_id</code> is specified.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>security-key</p>
     */
    @NameInMap("key_pair")
    public String keyPair;

    /**
     * <p>The node pool ID. If you do not specify this parameter, the node is added to the default node pool.</p>
     * 
     * <strong>example:</strong>
     * <p>np615c0e0966124216a0412e10afe0****</p>
     */
    @NameInMap("nodepool_id")
    public String nodepoolId;

    /**
     * <p>The SSH logon password for the instances to be added. You can specify either the key_pair or password parameter, or leave both empty.</p>
     * <p>The password must meet the following requirements:</p>
     * <ul>
     * <li>The password is 8 to 30 characters in length.</li>
     * <li>The password contains uppercase letters, lowercase letters, digits, and special characters.</li>
     * <li>The password does not contain backslashes () or double quotation marks (&quot;).</li>
     * </ul>
     * <p>For security purposes, the password is encrypted during transmission.</p>
     * 
     * <strong>example:</strong>
     * <p>Hello1234</p>
     */
    @NameInMap("password")
    public String password;

    /**
     * <p>The list of RDS instances.</p>
     */
    @NameInMap("rds_instances")
    public java.util.List<String> rdsInstances;

    /**
     * <p>The container runtime.</p>
     * <blockquote>
     * <p>This parameter is not supported if <code>nodepool_id</code> is specified.</p>
     * </blockquote>
     * <p>name: The name of the container runtime. ACK supports the following three container runtimes:</p>
     * <ul>
     * <li>containerd: Recommended. Supported by all cluster versions.</li>
     * <li>Sandboxed-Container.runv: Sandboxed containers that provide higher isolation. Supported by clusters runtime version 1.24 and earlier.</li>
     * <li>docker: Supported by clusters runtime version 1.22 and earlier.</li>
     * </ul>
     * <p>Default value: containerd.</p>
     * <p>version: The version of the container runtime. The default value is the latest version.</p>
     * <p>For more information about the changes to the sandboxed container runtime, see <a href="https://help.aliyun.com/document_detail/160312.html">Sandboxed container runtime release notes</a>.</p>
     */
    @NameInMap("runtime")
    public Runtime runtime;

    /**
     * <p>The node labels. Label definition rules:</p>
     * <ul>
     * <li>A label is a case-sensitive key-value pair. You can configure up to 20 labels.</li>
     * <li>Label keys must be unique and can be up to 64 characters in length.</li>
     * <li>Label values can be empty and can be up to 128 characters in length.</li>
     * <li>Label keys and values cannot start with <code>aliyun</code>, <code>acs:</code>, <code>https://</code>, or <code>http://</code>.</li>
     * </ul>
     * <p>For more information, see <a href="https://kubernetes.io/docs/concepts/overview/working-with-objects/labels/#syntax-and-character-set">Labels and Selectors</a>.</p>
     * <blockquote>
     * <p>This parameter is not supported if <code>nodepool_id</code> is specified.</p>
     * </blockquote>
     */
    @NameInMap("tags")
    public java.util.List<Tag> tags;

    /**
     * <p>The custom data for the node. For more information, see <a href="https://help.aliyun.com/document_detail/49121.html">Generate instance user data</a>.</p>
     * <blockquote>
     * <p>This parameter is not supported if <code>nodepool_id</code> is specified.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>IyEvdXNyL2Jpbi9iYXNoCmVjaG8gIkhlbGxvIEFDSyEi</p>
     */
    @NameInMap("user_data")
    public String userData;

    public static AttachInstancesRequest build(java.util.Map<String, ?> map) throws Exception {
        AttachInstancesRequest self = new AttachInstancesRequest();
        return TeaModel.build(map, self);
    }

    public AttachInstancesRequest setCpuPolicy(String cpuPolicy) {
        this.cpuPolicy = cpuPolicy;
        return this;
    }
    public String getCpuPolicy() {
        return this.cpuPolicy;
    }

    @Deprecated
    public AttachInstancesRequest setFormatDisk(Boolean formatDisk) {
        this.formatDisk = formatDisk;
        return this;
    }
    public Boolean getFormatDisk() {
        return this.formatDisk;
    }

    public AttachInstancesRequest setFormatDiskOption(String formatDiskOption) {
        this.formatDiskOption = formatDiskOption;
        return this;
    }
    public String getFormatDiskOption() {
        return this.formatDiskOption;
    }

    public AttachInstancesRequest setImageId(String imageId) {
        this.imageId = imageId;
        return this;
    }
    public String getImageId() {
        return this.imageId;
    }

    public AttachInstancesRequest setInstances(java.util.List<String> instances) {
        this.instances = instances;
        return this;
    }
    public java.util.List<String> getInstances() {
        return this.instances;
    }

    public AttachInstancesRequest setIsEdgeWorker(Boolean isEdgeWorker) {
        this.isEdgeWorker = isEdgeWorker;
        return this;
    }
    public Boolean getIsEdgeWorker() {
        return this.isEdgeWorker;
    }

    public AttachInstancesRequest setKeepInstanceName(Boolean keepInstanceName) {
        this.keepInstanceName = keepInstanceName;
        return this;
    }
    public Boolean getKeepInstanceName() {
        return this.keepInstanceName;
    }

    public AttachInstancesRequest setKeyPair(String keyPair) {
        this.keyPair = keyPair;
        return this;
    }
    public String getKeyPair() {
        return this.keyPair;
    }

    public AttachInstancesRequest setNodepoolId(String nodepoolId) {
        this.nodepoolId = nodepoolId;
        return this;
    }
    public String getNodepoolId() {
        return this.nodepoolId;
    }

    public AttachInstancesRequest setPassword(String password) {
        this.password = password;
        return this;
    }
    public String getPassword() {
        return this.password;
    }

    public AttachInstancesRequest setRdsInstances(java.util.List<String> rdsInstances) {
        this.rdsInstances = rdsInstances;
        return this;
    }
    public java.util.List<String> getRdsInstances() {
        return this.rdsInstances;
    }

    public AttachInstancesRequest setRuntime(Runtime runtime) {
        this.runtime = runtime;
        return this;
    }
    public Runtime getRuntime() {
        return this.runtime;
    }

    public AttachInstancesRequest setTags(java.util.List<Tag> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.List<Tag> getTags() {
        return this.tags;
    }

    public AttachInstancesRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

}
