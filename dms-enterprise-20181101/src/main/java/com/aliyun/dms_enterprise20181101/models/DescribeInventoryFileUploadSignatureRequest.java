// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class DescribeInventoryFileUploadSignatureRequest extends TeaModel {
    /**
     * <p>The idempotency token for the upload directory. You can pass an inventory task draft ID or a client-generated UUID. If not specified, the server generates a random directory.</p>
     * 
     * <strong>example:</strong>
     * <p>inventory-draft-20260613</p>
     */
    @NameInMap("JobToken")
    public String jobToken;

    public static DescribeInventoryFileUploadSignatureRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeInventoryFileUploadSignatureRequest self = new DescribeInventoryFileUploadSignatureRequest();
        return TeaModel.build(map, self);
    }

    public DescribeInventoryFileUploadSignatureRequest setJobToken(String jobToken) {
        this.jobToken = jobToken;
        return this;
    }
    public String getJobToken() {
        return this.jobToken;
    }

}
