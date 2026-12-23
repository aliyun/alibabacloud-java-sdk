// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class TableConsumer extends TeaModel {
    @NameInMap("consumerId")
    public String consumerId;

    @NameInMap("lastModifiedTime")
    public Long lastModifiedTime;

    @NameInMap("nextSnapshot")
    public Long nextSnapshot;

    public static TableConsumer build(java.util.Map<String, ?> map) throws Exception {
        TableConsumer self = new TableConsumer();
        return TeaModel.build(map, self);
    }

    public TableConsumer setConsumerId(String consumerId) {
        this.consumerId = consumerId;
        return this;
    }
    public String getConsumerId() {
        return this.consumerId;
    }

    public TableConsumer setLastModifiedTime(Long lastModifiedTime) {
        this.lastModifiedTime = lastModifiedTime;
        return this;
    }
    public Long getLastModifiedTime() {
        return this.lastModifiedTime;
    }

    public TableConsumer setNextSnapshot(Long nextSnapshot) {
        this.nextSnapshot = nextSnapshot;
        return this;
    }
    public Long getNextSnapshot() {
        return this.nextSnapshot;
    }

}
