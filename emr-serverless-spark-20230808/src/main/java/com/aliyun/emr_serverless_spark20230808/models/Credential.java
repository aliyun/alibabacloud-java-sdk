// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr_serverless_spark20230808.models;

import com.aliyun.tea.*;

public class Credential extends TeaModel {
    /**
     * <p>sts ak</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>STS.NTdbdgE5****</p>
     */
    @NameInMap("accessId")
    public String accessId;

    /**
     * <p>The OSS path.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>uploads/spark/</p>
     */
    @NameInMap("dir")
    public String dir;

    /**
     * <p>The timeout period.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1893456000000</p>
     */
    @NameInMap("expire")
    public String expire;

    /**
     * <p>The OSS domain name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example-bucket.oss-cn-hangzhou.aliyuncs.com</p>
     */
    @NameInMap("host")
    public String host;

    /**
     * <p>The OSS access policy.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJleHBpcmF0aW9uIjoiMjAzMC0wMS0wMVQwMDowMDowMFoiLCJjb25kaXRpb25zIjpbWyJzdGFydHMtd2l0aCIsIiRrZXkiLCJ1cGxvYWRzL3NwYXJrLyJdXX0=</p>
     */
    @NameInMap("policy")
    public String policy;

    /**
     * <p>sts token</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>CAIS7AF1q6Ft5B2y****</p>
     */
    @NameInMap("securityToken")
    public String securityToken;

    /**
     * <p>The OSS access signature.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>d6Hf7Gq4WnE2****</p>
     */
    @NameInMap("signature")
    public String signature;

    public static Credential build(java.util.Map<String, ?> map) throws Exception {
        Credential self = new Credential();
        return TeaModel.build(map, self);
    }

    public Credential setAccessId(String accessId) {
        this.accessId = accessId;
        return this;
    }
    public String getAccessId() {
        return this.accessId;
    }

    public Credential setDir(String dir) {
        this.dir = dir;
        return this;
    }
    public String getDir() {
        return this.dir;
    }

    public Credential setExpire(String expire) {
        this.expire = expire;
        return this;
    }
    public String getExpire() {
        return this.expire;
    }

    public Credential setHost(String host) {
        this.host = host;
        return this;
    }
    public String getHost() {
        return this.host;
    }

    public Credential setPolicy(String policy) {
        this.policy = policy;
        return this;
    }
    public String getPolicy() {
        return this.policy;
    }

    public Credential setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public Credential setSignature(String signature) {
        this.signature = signature;
        return this;
    }
    public String getSignature() {
        return this.signature;
    }

}
