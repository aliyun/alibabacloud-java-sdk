// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class SyncNotifyTargetFromV1Request extends TeaModel {
    /**
     * <p>The merge strategy used when synchronizing notification recipients. Valid values:</p>
     * <ul>
     * <li><code>MERGE_BY_ID</code>: Merges by identifier. Webhooks are merged by a combination of identifier and type.</li>
     * <li><code>MERGE_BY_NAME</code>: Merges by the preceding rules first, and then by name.</li>
     * </ul>
     * <p>Default value: <code>MERGE_BY_ID</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>MERGE_BY_ID</p>
     */
    @NameInMap("mergeStrategy")
    public String mergeStrategy;

    public static SyncNotifyTargetFromV1Request build(java.util.Map<String, ?> map) throws Exception {
        SyncNotifyTargetFromV1Request self = new SyncNotifyTargetFromV1Request();
        return TeaModel.build(map, self);
    }

    public SyncNotifyTargetFromV1Request setMergeStrategy(String mergeStrategy) {
        this.mergeStrategy = mergeStrategy;
        return this;
    }
    public String getMergeStrategy() {
        return this.mergeStrategy;
    }

}
