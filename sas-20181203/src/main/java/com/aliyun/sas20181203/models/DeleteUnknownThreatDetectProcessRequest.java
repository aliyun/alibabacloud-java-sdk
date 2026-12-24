// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteUnknownThreatDetectProcessRequest extends TeaModel {
    /**
     * <p>The list of process IDs. This parameter is required. If it is not provided, the service returns InvalidId (HTTP 400) with the error message: Id must not be null idList must not be null!</p>
     */
    @NameInMap("ProcessIdList")
    public java.util.List<String> processIdList;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DeleteUnknownThreatDetectProcessRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteUnknownThreatDetectProcessRequest self = new DeleteUnknownThreatDetectProcessRequest();
        return TeaModel.build(map, self);
    }

    public DeleteUnknownThreatDetectProcessRequest setProcessIdList(java.util.List<String> processIdList) {
        this.processIdList = processIdList;
        return this;
    }
    public java.util.List<String> getProcessIdList() {
        return this.processIdList;
    }

    public DeleteUnknownThreatDetectProcessRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
