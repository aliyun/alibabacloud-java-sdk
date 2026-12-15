// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class MergeShardRequest extends TeaModel {
    /**
     * <p>The number of shards to merge. Valid values: 2 to 16. The merge operation starts from the specified shard and merges the specified number of consecutive adjacent read/write shards. If the preceding conditions are not met, an error is reported.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("shardCount")
    public Integer shardCount;

    public static MergeShardRequest build(java.util.Map<String, ?> map) throws Exception {
        MergeShardRequest self = new MergeShardRequest();
        return TeaModel.build(map, self);
    }

    public MergeShardRequest setShardCount(Integer shardCount) {
        this.shardCount = shardCount;
        return this;
    }
    public Integer getShardCount() {
        return this.shardCount;
    }

}
