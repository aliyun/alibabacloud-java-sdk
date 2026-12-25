// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateBatchUploadUrlRequest extends TeaModel {
    /**
     * <p>The list of file MD5 hashes.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Md5List")
    public java.util.List<String> md5List;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to retrieve this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The file type. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: unknown file type</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Type")
    public Integer type;

    public static CreateBatchUploadUrlRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateBatchUploadUrlRequest self = new CreateBatchUploadUrlRequest();
        return TeaModel.build(map, self);
    }

    public CreateBatchUploadUrlRequest setMd5List(java.util.List<String> md5List) {
        this.md5List = md5List;
        return this;
    }
    public java.util.List<String> getMd5List() {
        return this.md5List;
    }

    public CreateBatchUploadUrlRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public CreateBatchUploadUrlRequest setType(Integer type) {
        this.type = type;
        return this;
    }
    public Integer getType() {
        return this.type;
    }

}
