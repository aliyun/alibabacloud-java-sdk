// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeExpressSyncsRequest extends TeaModel {
    /**
     * <p>The name of the bucket. If this parameter is not specified, all express synchronization groups under the user are queried by default.</p>
     * 
     * <strong>example:</strong>
     * <p>sgw****</p>
     */
    @NameInMap("BucketName")
    public String bucketName;

    /**
     * <p>The subdirectory of the bucket. If this parameter is not specified, the express synchronization groups of the bucket are queried. If an empty string is passed, the express synchronization groups in the root directory of the bucket are queried by default.</p>
     * <blockquote>
     * <p>Scenarios where the bucket name is empty and only the bucket subdirectory is queried are not supported.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>test****</p>
     */
    @NameInMap("BucketPrefix")
    public String bucketPrefix;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static DescribeExpressSyncsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeExpressSyncsRequest self = new DescribeExpressSyncsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeExpressSyncsRequest setBucketName(String bucketName) {
        this.bucketName = bucketName;
        return this;
    }
    public String getBucketName() {
        return this.bucketName;
    }

    public DescribeExpressSyncsRequest setBucketPrefix(String bucketPrefix) {
        this.bucketPrefix = bucketPrefix;
        return this;
    }
    public String getBucketPrefix() {
        return this.bucketPrefix;
    }

    public DescribeExpressSyncsRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}
