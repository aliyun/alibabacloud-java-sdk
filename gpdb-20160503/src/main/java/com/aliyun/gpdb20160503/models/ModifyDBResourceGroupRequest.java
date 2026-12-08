// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class ModifyDBResourceGroupRequest extends TeaModel {
    /**
     * <p>The ID of the instance.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/86911.html">DescribeDBInstances</a> operation to query the details of all AnalyticDB for PostgreSQL instances in a specified region, including instance IDs.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gp-xxxxxxxxx</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The details of the resource groups.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("ResourceGroupItems")
    public java.util.List<ModifyDBResourceGroupRequestResourceGroupItems> resourceGroupItems;

    public static ModifyDBResourceGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyDBResourceGroupRequest self = new ModifyDBResourceGroupRequest();
        return TeaModel.build(map, self);
    }

    public ModifyDBResourceGroupRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public ModifyDBResourceGroupRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public ModifyDBResourceGroupRequest setResourceGroupItems(java.util.List<ModifyDBResourceGroupRequestResourceGroupItems> resourceGroupItems) {
        this.resourceGroupItems = resourceGroupItems;
        return this;
    }
    public java.util.List<ModifyDBResourceGroupRequestResourceGroupItems> getResourceGroupItems() {
        return this.resourceGroupItems;
    }

    public static class ModifyDBResourceGroupRequestResourceGroupItems extends TeaModel {
        /**
         * <p>The configuration of the resource group.</p>
         * <blockquote>
         * <ol>
         * <li>CpuRateLimit: the percentage of CPU resources available to the resource group. Unit: %.</li>
         * <li>MemoryLimit: the percentage of memory resources available to the resource group. Unit: %.</li>
         * <li>MemorySharedQuota: the percentage of memory resources shared among transactions submitted to the resource group. Unit: %. Default value: 80.</li>
         * <li>MemorySpillRatio: the memory usage threshold for memory-intensive transactions. When a transaction reaches this threshold, it spills to disk. Unit: %. Default value: 0.</li>
         * <li>Concurrency: the maximum concurrency allowed for the resource group. Default value: 20.</li>
         * </ol>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;CpuRateLimit&quot;:10,&quot;MemoryLimit&quot;:12,&quot;MemorySharedQuota&quot;:20,&quot;MemorySpillRatio&quot;:75,&quot;Concurrency&quot;:3}</p>
         */
        @NameInMap("ResourceGroupConfig")
        public String resourceGroupConfig;

        /**
         * <p>The name of the resource group.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>testgroup</p>
         */
        @NameInMap("ResourceGroupName")
        public String resourceGroupName;

        public static ModifyDBResourceGroupRequestResourceGroupItems build(java.util.Map<String, ?> map) throws Exception {
            ModifyDBResourceGroupRequestResourceGroupItems self = new ModifyDBResourceGroupRequestResourceGroupItems();
            return TeaModel.build(map, self);
        }

        public ModifyDBResourceGroupRequestResourceGroupItems setResourceGroupConfig(String resourceGroupConfig) {
            this.resourceGroupConfig = resourceGroupConfig;
            return this;
        }
        public String getResourceGroupConfig() {
            return this.resourceGroupConfig;
        }

        public ModifyDBResourceGroupRequestResourceGroupItems setResourceGroupName(String resourceGroupName) {
            this.resourceGroupName = resourceGroupName;
            return this;
        }
        public String getResourceGroupName() {
            return this.resourceGroupName;
        }

    }

}
