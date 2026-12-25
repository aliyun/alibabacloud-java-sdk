// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateRdDefaultSyncListRequest extends TeaModel {
    /**
     * <p>The list of folder IDs in the resource directory.</p>
     * <blockquote>
     * <p>You can call <a href="~~GetRdTree~~">GetRdTree</a> to obtain folder IDs. Separate multiple folder IDs with commas (,). If you do not specify this parameter, the existing configuration list is cleared.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>fd-BwoXuf****,fd-CFamY7****</p>
     */
    @NameInMap("FolderIds")
    public String folderIds;

    /**
     * <p>The ID of the member accounts (Alibaba Cloud account) in the resource folder.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static CreateRdDefaultSyncListRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateRdDefaultSyncListRequest self = new CreateRdDefaultSyncListRequest();
        return TeaModel.build(map, self);
    }

    public CreateRdDefaultSyncListRequest setFolderIds(String folderIds) {
        this.folderIds = folderIds;
        return this;
    }
    public String getFolderIds() {
        return this.folderIds;
    }

    public CreateRdDefaultSyncListRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
