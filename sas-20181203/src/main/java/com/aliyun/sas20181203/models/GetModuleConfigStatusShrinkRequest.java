// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetModuleConfigStatusShrinkRequest extends TeaModel {
    /**
     * <p>The list of product modules to query.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("ModuleNames")
    public String moduleNamesShrink;

    /**
     * <p>The ID of the member account in the resource directory (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>Call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static GetModuleConfigStatusShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        GetModuleConfigStatusShrinkRequest self = new GetModuleConfigStatusShrinkRequest();
        return TeaModel.build(map, self);
    }

    public GetModuleConfigStatusShrinkRequest setModuleNamesShrink(String moduleNamesShrink) {
        this.moduleNamesShrink = moduleNamesShrink;
        return this;
    }
    public String getModuleNamesShrink() {
        return this.moduleNamesShrink;
    }

    public GetModuleConfigStatusShrinkRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
