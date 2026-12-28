// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class CreateUserCloudAccessRequest extends TeaModel {
    /**
     * <p>The description of the third-party cloud access record. The description must not contain an AccessKey ID or AccessKey Secret.</p>
     * 
     * <strong>example:</strong>
     * <p>AWS business monitoring access</p>
     */
    @NameInMap("CloudAccessDesc")
    public String cloudAccessDesc;

    /**
     * <p>The AccessKey ID issued by the third-party cloud, paired with CloudAccessSecret.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>AKIAIOSFODNN****MPLE</p>
     */
    @NameInMap("CloudAccessKey")
    public String cloudAccessKey;

    /**
     * <p>The AccessKey Secret of the third-party cloud, paired with CloudAccessKey.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>wJalrXUtnFEMI/K7MD****bPxRfiCYEXAMPLEKEY</p>
     */
    @NameInMap("CloudAccessSecret")
    public String cloudAccessSecret;

    /**
     * <p>The identifier of the third-party cloud vendor. <code>aws</code> indicates Amazon Web Services.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>aws</p>
     */
    @NameInMap("CloudType")
    public String cloudType;

    /**
     * <p>The identifier of the third-party cloud user, used to distinguish different access identities.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("CloudUserId")
    public String cloudUserId;

    /**
     * <p>The region ID of the Alibaba Cloud KMS master key. The CloudMonitor monitoring service invokes KMS in this region to generate a data key (DK).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("KmsKeyRegion")
    public String kmsKeyRegion;

    /**
     * <p>The key ID of the Alibaba Cloud KMS master key used to protect the data key (DK). The data key (DK) is used to encrypt the third-party cloud access keys.</p>
     * 
     * <strong>example:</strong>
     * <p>d2083c5a-4b76-4a9e-****-8a21f26fe930</p>
     */
    @NameInMap("KmsMainKeyId")
    public String kmsMainKeyId;

    public static CreateUserCloudAccessRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateUserCloudAccessRequest self = new CreateUserCloudAccessRequest();
        return TeaModel.build(map, self);
    }

    public CreateUserCloudAccessRequest setCloudAccessDesc(String cloudAccessDesc) {
        this.cloudAccessDesc = cloudAccessDesc;
        return this;
    }
    public String getCloudAccessDesc() {
        return this.cloudAccessDesc;
    }

    public CreateUserCloudAccessRequest setCloudAccessKey(String cloudAccessKey) {
        this.cloudAccessKey = cloudAccessKey;
        return this;
    }
    public String getCloudAccessKey() {
        return this.cloudAccessKey;
    }

    public CreateUserCloudAccessRequest setCloudAccessSecret(String cloudAccessSecret) {
        this.cloudAccessSecret = cloudAccessSecret;
        return this;
    }
    public String getCloudAccessSecret() {
        return this.cloudAccessSecret;
    }

    public CreateUserCloudAccessRequest setCloudType(String cloudType) {
        this.cloudType = cloudType;
        return this;
    }
    public String getCloudType() {
        return this.cloudType;
    }

    public CreateUserCloudAccessRequest setCloudUserId(String cloudUserId) {
        this.cloudUserId = cloudUserId;
        return this;
    }
    public String getCloudUserId() {
        return this.cloudUserId;
    }

    public CreateUserCloudAccessRequest setKmsKeyRegion(String kmsKeyRegion) {
        this.kmsKeyRegion = kmsKeyRegion;
        return this;
    }
    public String getKmsKeyRegion() {
        return this.kmsKeyRegion;
    }

    public CreateUserCloudAccessRequest setKmsMainKeyId(String kmsMainKeyId) {
        this.kmsMainKeyId = kmsMainKeyId;
        return this;
    }
    public String getKmsMainKeyId() {
        return this.kmsMainKeyId;
    }

}
