// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyAssetImportantRequest extends TeaModel {
    /**
     * <p>The importance level. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Test.</li>
     * <li><strong>1</strong>: Normal.</li>
     * <li><strong>2</strong>: Important.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("ImportantCode")
    public Integer importantCode;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The list of server UUIDs. Separate multiple UUIDs with commas (,).</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>076a446d-df7d-424c-bdc5-bb5dc7f1****</p>
     */
    @NameInMap("UuidList")
    public String uuidList;

    public static ModifyAssetImportantRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyAssetImportantRequest self = new ModifyAssetImportantRequest();
        return TeaModel.build(map, self);
    }

    public ModifyAssetImportantRequest setImportantCode(Integer importantCode) {
        this.importantCode = importantCode;
        return this;
    }
    public Integer getImportantCode() {
        return this.importantCode;
    }

    public ModifyAssetImportantRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ModifyAssetImportantRequest setUuidList(String uuidList) {
        this.uuidList = uuidList;
        return this;
    }
    public String getUuidList() {
        return this.uuidList;
    }

}
