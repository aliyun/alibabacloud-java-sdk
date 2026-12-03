// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListContainerDefenseRuleClustersRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static ListContainerDefenseRuleClustersRequest build(java.util.Map<String, ?> map) throws Exception {
        ListContainerDefenseRuleClustersRequest self = new ListContainerDefenseRuleClustersRequest();
        return TeaModel.build(map, self);
    }

    public ListContainerDefenseRuleClustersRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
