// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListAssetSelectionSelectedTargetRequest extends TeaModel {
    /**
     * <p>The ID of the member account in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The unique identifier for this asset selection.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2e6ab33d-4e00-4581-ac16-0dd1f9ad****</p>
     */
    @NameInMap("SelectionKey")
    public String selectionKey;

    /**
     * <p>The query list.</p>
     */
    @NameInMap("TargetList")
    public java.util.List<String> targetList;

    public static ListAssetSelectionSelectedTargetRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAssetSelectionSelectedTargetRequest self = new ListAssetSelectionSelectedTargetRequest();
        return TeaModel.build(map, self);
    }

    public ListAssetSelectionSelectedTargetRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ListAssetSelectionSelectedTargetRequest setSelectionKey(String selectionKey) {
        this.selectionKey = selectionKey;
        return this;
    }
    public String getSelectionKey() {
        return this.selectionKey;
    }

    public ListAssetSelectionSelectedTargetRequest setTargetList(java.util.List<String> targetList) {
        this.targetList = targetList;
        return this;
    }
    public java.util.List<String> getTargetList() {
        return this.targetList;
    }

}
