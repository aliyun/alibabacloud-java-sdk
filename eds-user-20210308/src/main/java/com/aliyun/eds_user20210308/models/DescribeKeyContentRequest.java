// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DescribeKeyContentRequest extends TeaModel {
    /**
     * <p>The ID of the API key to query.</p>
     * 
     * <strong>example:</strong>
     * <p>ak-xxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("KeyId")
    public String keyId;

    public static DescribeKeyContentRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeKeyContentRequest self = new DescribeKeyContentRequest();
        return TeaModel.build(map, self);
    }

    public DescribeKeyContentRequest setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }
    public String getKeyId() {
        return this.keyId;
    }

}
