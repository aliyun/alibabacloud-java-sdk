// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class CreateUserCloudAccessRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>AWS 业务监控接入</p>
     */
    @NameInMap("CloudAccessDesc")
    public String cloudAccessDesc;

    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>AKIAIOSFODNN****MPLE</p>
     */
    @NameInMap("CloudAccessKey")
    public String cloudAccessKey;

    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>wJalrXUtnFEMI/K7MD****bPxRfiCYEXAMPLEKEY</p>
     */
    @NameInMap("CloudAccessSecret")
    public String cloudAccessSecret;

    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>aws</p>
     */
    @NameInMap("CloudType")
    public String cloudType;

    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("CloudUserId")
    public String cloudUserId;

    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("KmsKeyRegion")
    public String kmsKeyRegion;

    /**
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
