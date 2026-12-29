// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cas20200407.models;

import com.aliyun.tea.*;

public class UpdateUploadInstanceTrusteeRequest extends TeaModel {
    /**
     * <p>The ID of the certificate. You must specify either CertificateId or OrderId. They cannot both be empty.</p>
     * 
     * <strong>example:</strong>
     * <p>18594156</p>
     */
    @NameInMap("CertificateId")
    public Long certificateId;

    /**
     * <p>The ID of the instance. You can obtain the instance ID by purchasing a subscription instance in the Alibaba Cloud Management Console. The format is cas_dv-cn-XXX.</p>
     * 
     * <strong>example:</strong>
     * <p>cas-ivauto-hqito6</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The custom certificate name. The name can be up to 128 characters in length and can contain all types of characters, including letters, digits, and underscores.</p>
     * <blockquote>
     * <p>Certificate names must be unique within the same account.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cert-1</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>Specifies whether hosting is enabled. Valid values:</p>
     * <ul>
     * <li>1: Yes.</li>
     * <li>0: No.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TrusteeFlag")
    public Integer trusteeFlag;

    public static UpdateUploadInstanceTrusteeRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateUploadInstanceTrusteeRequest self = new UpdateUploadInstanceTrusteeRequest();
        return TeaModel.build(map, self);
    }

    public UpdateUploadInstanceTrusteeRequest setCertificateId(Long certificateId) {
        this.certificateId = certificateId;
        return this;
    }
    public Long getCertificateId() {
        return this.certificateId;
    }

    public UpdateUploadInstanceTrusteeRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public UpdateUploadInstanceTrusteeRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateUploadInstanceTrusteeRequest setTrusteeFlag(Integer trusteeFlag) {
        this.trusteeFlag = trusteeFlag;
        return this;
    }
    public Integer getTrusteeFlag() {
        return this.trusteeFlag;
    }

}
