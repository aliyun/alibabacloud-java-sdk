// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class ShardingPolicy extends TeaModel {
    /**
     * <p>The enablement status. Default value: true. If you set the value to false, the shardingPolicy feature is disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("enabled")
    public Boolean enabled;

    /**
     * <p>The effective period of the query. The value is a UNIX timestamp.</p>
     * 
     * <strong>example:</strong>
     * <p>1764659409</p>
     */
    @NameInMap("queryActiveTime")
    public Long queryActiveTime;

    /**
     * <p>The ShardGroup configuration. The hash range of the entire Logstore is evenly split into multiple ShardGroups of the same size. The system calculates the first-level hash of the data to be written and writes the data to the corresponding ShardGroup.</p>
     */
    @NameInMap("shardGroup")
    public ShardingPolicyShardGroup shardGroup;

    /**
     * <p>The ShardHash configuration. This configuration is the second-level hash and is used to select a shard within a ShardGroup for writing.</p>
     */
    @NameInMap("shardHash")
    public ShardingPolicyShardHash shardHash;

    public static ShardingPolicy build(java.util.Map<String, ?> map) throws Exception {
        ShardingPolicy self = new ShardingPolicy();
        return TeaModel.build(map, self);
    }

    public ShardingPolicy setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public ShardingPolicy setQueryActiveTime(Long queryActiveTime) {
        this.queryActiveTime = queryActiveTime;
        return this;
    }
    public Long getQueryActiveTime() {
        return this.queryActiveTime;
    }

    public ShardingPolicy setShardGroup(ShardingPolicyShardGroup shardGroup) {
        this.shardGroup = shardGroup;
        return this;
    }
    public ShardingPolicyShardGroup getShardGroup() {
        return this.shardGroup;
    }

    public ShardingPolicy setShardHash(ShardingPolicyShardHash shardHash) {
        this.shardHash = shardHash;
        return this;
    }
    public ShardingPolicyShardHash getShardHash() {
        return this.shardHash;
    }

    public static class ShardingPolicyShardGroup extends TeaModel {
        /**
         * <p>The number of ShardGroups. The value must be a power of 2 and must be less than the number of shards. The value is typically in the range of 4 to 32.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("groupCount")
        public Integer groupCount;

        /**
         * <p>The keys used to calculate hashes. The keys are case-sensitive and order-sensitive. The keys must be unique.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("keys")
        public java.util.List<String> keys;

        public static ShardingPolicyShardGroup build(java.util.Map<String, ?> map) throws Exception {
            ShardingPolicyShardGroup self = new ShardingPolicyShardGroup();
            return TeaModel.build(map, self);
        }

        public ShardingPolicyShardGroup setGroupCount(Integer groupCount) {
            this.groupCount = groupCount;
            return this;
        }
        public Integer getGroupCount() {
            return this.groupCount;
        }

        public ShardingPolicyShardGroup setKeys(java.util.List<String> keys) {
            this.keys = keys;
            return this;
        }
        public java.util.List<String> getKeys() {
            return this.keys;
        }

    }

    public static class ShardingPolicyShardHash extends TeaModel {
        /**
         * <p>The keys used to calculate hashes. The keys are case-sensitive and order-sensitive. The keys must be unique.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("keys")
        public java.util.List<String> keys;

        /**
         * <p>The number of hash retries. If a write fails, the system switches to another hash value to retry the write. Valid values: 1, 2, and 4. The value 1 indicates no retry. The value 2 indicates a maximum of one retry. The value 4 indicates a maximum of three retries.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("maxHashCount")
        public Integer maxHashCount;

        public static ShardingPolicyShardHash build(java.util.Map<String, ?> map) throws Exception {
            ShardingPolicyShardHash self = new ShardingPolicyShardHash();
            return TeaModel.build(map, self);
        }

        public ShardingPolicyShardHash setKeys(java.util.List<String> keys) {
            this.keys = keys;
            return this;
        }
        public java.util.List<String> getKeys() {
            return this.keys;
        }

        public ShardingPolicyShardHash setMaxHashCount(Integer maxHashCount) {
            this.maxHashCount = maxHashCount;
            return this;
        }
        public Integer getMaxHashCount() {
            return this.maxHashCount;
        }

    }

}
