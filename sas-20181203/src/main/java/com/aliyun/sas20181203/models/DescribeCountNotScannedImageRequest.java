// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeCountNotScannedImageRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DescribeCountNotScannedImageRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeCountNotScannedImageRequest self = new DescribeCountNotScannedImageRequest();
        return TeaModel.build(map, self);
    }

    public DescribeCountNotScannedImageRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
